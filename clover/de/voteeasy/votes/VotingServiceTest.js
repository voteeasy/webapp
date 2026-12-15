var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":49,"id":5988,"methods":[{"el":29,"sc":5,"sl":26},{"el":36,"sc":5,"sl":31},{"el":41,"sc":5,"sl":38},{"el":48,"sc":5,"sl":43}],"name":"VotingServiceTest","sl":19}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_121":{"methods":[{"sl":26}],"name":"canBeProperlyWired","pass":true,"statements":[{"sl":28}]},"test_185":{"methods":[{"sl":43}],"name":"someoneTriesToRetrieveVoteProposalsFromADifferentTenantsGathering_returnsEmptyResult","pass":true,"statements":[{"sl":45},{"sl":46},{"sl":47}]},"test_186":{"methods":[{"sl":31}],"name":"doVoteWithUnknownGatheringId","pass":true,"statements":[{"sl":33},{"sl":34},{"sl":35}]},"test_688":{"methods":[{"sl":38}],"name":"getGatheringWithUnknownUUID_returnsEmptyResult","pass":true,"statements":[{"sl":40}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [121], [], [121], [], [], [186], [], [186], [186], [186], [], [], [688], [], [688], [], [], [185], [], [185], [185], [185], [], []]
