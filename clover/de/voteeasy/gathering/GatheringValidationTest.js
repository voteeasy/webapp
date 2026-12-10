var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":30,"id":3018,"methods":[{"el":22,"sc":5,"sl":18},{"el":28,"sc":5,"sl":24}],"name":"GatheringValidationTest","sl":13}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_312":{"methods":[{"sl":24}],"name":"whenNameIsTooLong_thenExceptionIsThrown","pass":true,"statements":[{"sl":26}]},"test_565":{"methods":[{"sl":18}],"name":"whenNameIsMissing_thenExceptionIsThrown","pass":true,"statements":[{"sl":20}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [565], [], [565], [], [], [], [312], [], [312], [], [], [], []]
