var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":49,"id":5988,"methods":[{"el":29,"sc":5,"sl":26},{"el":36,"sc":5,"sl":31},{"el":41,"sc":5,"sl":38},{"el":48,"sc":5,"sl":43}],"name":"VotingServiceTest","sl":19}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_254":{"methods":[{"sl":31}],"name":"doVoteWithUnknownGatheringId","pass":true,"statements":[{"sl":33},{"sl":34},{"sl":35}]},"test_287":{"methods":[{"sl":38}],"name":"getGatheringWithUnknownUUID_returnsEmptyResult","pass":true,"statements":[{"sl":40}]},"test_586":{"methods":[{"sl":43}],"name":"someoneTriesToRetrieveVoteProposalsFromADifferentTenantsGathering_returnsEmptyResult","pass":true,"statements":[{"sl":45},{"sl":46},{"sl":47}]},"test_702":{"methods":[{"sl":26}],"name":"canBeProperlyWired","pass":true,"statements":[{"sl":28}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [702], [], [702], [], [], [254], [], [254], [254], [254], [], [], [287], [], [287], [], [], [586], [], [586], [586], [586], [], []]
