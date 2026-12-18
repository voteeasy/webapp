var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":52,"id":5986,"methods":[{"el":26,"sc":3,"sl":23},{"el":39,"sc":3,"sl":28},{"el":44,"sc":3,"sl":41},{"el":51,"sc":3,"sl":46}],"name":"VotingServiceTest","sl":18}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_314":{"methods":[{"sl":46}],"name":"someoneTriesToRetrieveVoteProposalsFromADifferentTenantsGathering_returnsEmptyResult","pass":true,"statements":[{"sl":48},{"sl":49},{"sl":50}]},"test_405":{"methods":[{"sl":41}],"name":"getGatheringWithUnknownUUID_returnsEmptyResult","pass":true,"statements":[{"sl":43}]},"test_601":{"methods":[{"sl":28}],"name":"doVoteWithUnknownGatheringId","pass":true,"statements":[{"sl":30},{"sl":37},{"sl":38}]},"test_644":{"methods":[{"sl":23}],"name":"canBeProperlyWired","pass":true,"statements":[{"sl":25}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [644], [], [644], [], [], [601], [], [601], [], [], [], [], [], [], [601], [601], [], [], [405], [], [405], [], [], [314], [], [314], [314], [314], [], []]
