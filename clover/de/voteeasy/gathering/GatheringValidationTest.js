var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":30,"id":3030,"methods":[{"el":20,"sc":3,"sl":16},{"el":29,"sc":3,"sl":22}],"name":"GatheringValidationTest","sl":12}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_344":{"methods":[{"sl":16}],"name":"whenNameIsMissing_thenExceptionIsThrown","pass":true,"statements":[{"sl":18}]},"test_447":{"methods":[{"sl":22}],"name":"whenNameIsTooLong_thenExceptionIsThrown","pass":true,"statements":[{"sl":24}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [344], [], [344], [], [], [], [447], [], [447], [], [], [], [], [], []]
