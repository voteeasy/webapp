# Deletion behaviour

This document describes the deletion rules for organisations, meetings, voting
proposals and options, including the corrections associated with
[issue #37](https://github.com/voteeasy/webapp/issues/37).

## Ownership and cascade direction

A proposal owns the lifecycle of its options:

- `VoteProposal.options` retains `CascadeType.ALL` and `orphanRemoval = true`.
  Removing a proposal therefore removes its options.
- `Option.voteProposal` is a `@ManyToOne` reference without a removal cascade.
  Removing an option must not remove its proposal or its sibling options.

Previously, `CascadeType.REMOVE` on `Option.voteProposal` propagated deletion
back up to the parent. Deleting an unused option could remove the entire
proposal when no votes existed, or fail with a foreign-key violation when
another option was referenced by a vote. Removing that upward cascade fixes
both cases without changing the database schema.

An option which is itself referenced by a vote remains protected by the
`vote_chosen_options` foreign key. Direct repository deletion of that option
is rejected and rolled back; the proposal, votes and other options remain
unchanged. This does not add a new option-deletion UI or HTTP endpoint.

## Deletion paths

| Operation | Removed | Preserved |
| --- | --- | --- |
| Unused option | That option only | Parent proposal, sibling options and existing votes |
| Proposal | Its votes, chosen-option links, options and the proposal | Its meeting and other proposals, including their votes |
| Meeting | Its participations, proposals and their dependent voting data, then the meeting | Other meetings in the organisation and their voting data |
| Organisation | Its invitations, settings, meetings and dependent data, users and role links, then the organisation | Other organisations and their data; shared role definitions |

Organisation deletion also works for deactivated organisations. Organisation
administrators remain restricted to their own organisation's deletion paths.
Superadmin organisation cleanup uses the separately authorised
`deleteProposalByIdAsTenantAdmin` path rather than bypassing ownership checks
for ordinary callers.

`VoteService` deletes votes and flushes their chosen-option link removals before
deleting a proposal. This prevents options from being deleted while vote links
still reference them. The flush is not a commit: the outer transaction still
controls the entire operation.

## Atomicity and verification

A database failure during a proposal, meeting or organisation deletion rolls back
the entire operation, including earlier flushed changes. The regression tests
commit their fixtures before making HTTP requests, inject a PostgreSQL failure
during proposal deletion and compare the stored rows and links afterwards.
This exercises real transaction completion rather than relying solely on a
transaction surrounding the test method.

`VotingSecurityRegressionITests` additionally covers multiple meetings, multiple
votes selecting the same option, redeemed and unused invitations, settings,
deactivated organisations and preservation of foreign data. These tests extend
`AbstractIT` and use its Testcontainers database, not the running application's
database. Temporary triggers and committed fixtures are removed in `finally`
blocks.

## Deployment

The option-cascade correction is a Java persistence-mapping change. Existing
Liquibase foreign keys remain correct and unchanged; no changeset, data rewrite
or database reset is needed. Deploy or restart the application with the rebuilt
code for the corrected mapping to take effect.
