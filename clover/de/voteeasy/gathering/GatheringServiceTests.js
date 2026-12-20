var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":28,"id":2915,"methods":[{"el":17,"sc":3,"sl":14},{"el":22,"sc":3,"sl":19},{"el":27,"sc":3,"sl":24}],"name":"GatheringServiceTests","sl":10}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_167":{"methods":[{"sl":19}],"name":"deleteWithUnknownIdDoesNotThrowException","pass":true,"statements":[{"sl":21}]},"test_306":{"methods":[{"sl":24}],"name":"getWithUnknownIdDoesNotThrowException","pass":true,"statements":[{"sl":26}]},"test_516":{"methods":[{"sl":14}],"name":"ensureGatheringTableIsEmptyAfterBootup","pass":true,"statements":[{"sl":16}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [516], [], [516], [], [], [167], [], [167], [], [], [306], [], [306], [], []]
