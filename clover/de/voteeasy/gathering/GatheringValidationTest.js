var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":29,"id":3030,"methods":[{"el":20,"sc":3,"sl":16},{"el":28,"sc":3,"sl":22}],"name":"GatheringValidationTest","sl":12}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_304":{"methods":[{"sl":22}],"name":"whenNameIsTooLong_thenExceptionIsThrown","pass":true,"statements":[{"sl":24}]},"test_408":{"methods":[{"sl":16}],"name":"whenNameIsMissing_thenExceptionIsThrown","pass":true,"statements":[{"sl":18}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [408], [], [408], [], [], [], [304], [], [304], [], [], [], [], []]
