var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":52,"id":5986,"methods":[{"el":26,"sc":3,"sl":23},{"el":39,"sc":3,"sl":28},{"el":44,"sc":3,"sl":41},{"el":51,"sc":3,"sl":46}],"name":"VotingServiceTest","sl":18}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_184":{"methods":[{"sl":46}],"name":"someoneTriesToRetrieveVoteProposalsFromADifferentTenantsGathering_returnsEmptyResult","pass":true,"statements":[{"sl":48},{"sl":49},{"sl":50}]},"test_309":{"methods":[{"sl":28}],"name":"doVoteWithUnknownGatheringId","pass":true,"statements":[{"sl":30},{"sl":37},{"sl":38}]},"test_653":{"methods":[{"sl":23}],"name":"canBeProperlyWired","pass":true,"statements":[{"sl":25}]},"test_702":{"methods":[{"sl":41}],"name":"getGatheringWithUnknownUUID_returnsEmptyResult","pass":true,"statements":[{"sl":43}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [653], [], [653], [], [], [309], [], [309], [], [], [], [], [], [], [309], [309], [], [], [702], [], [702], [], [], [184], [], [184], [184], [184], [], []]
