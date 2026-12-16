var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":31,"id":2917,"methods":[{"el":19,"sc":5,"sl":16},{"el":24,"sc":5,"sl":21},{"el":29,"sc":5,"sl":26}],"name":"GatheringServiceTests","sl":11}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_258":{"methods":[{"sl":21}],"name":"deleteWithUnknownIdDoesNotThrowException","pass":true,"statements":[{"sl":23}]},"test_344":{"methods":[{"sl":26}],"name":"getWithUnknownIdDoesNotThrowException","pass":true,"statements":[{"sl":28}]},"test_524":{"methods":[{"sl":16}],"name":"ensureGatheringTableIsEmptyAfterBootup","pass":true,"statements":[{"sl":18}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [524], [], [524], [], [], [258], [], [258], [], [], [344], [], [344], [], [], []]
