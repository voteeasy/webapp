var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":30,"id":2665,"methods":[{"el":12,"sc":3,"sl":9},{"el":17,"sc":3,"sl":14},{"el":29,"sc":3,"sl":19}],"name":"CardinalityResultTest","sl":7}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_268":{"methods":[{"sl":9}],"name":"newResultIsEmptyAndNullSafe","pass":true,"statements":[{"sl":11}]},"test_377":{"methods":[{"sl":14}],"name":"newResultHasCountOfZero","pass":true,"statements":[{"sl":16}]},"test_378":{"methods":[{"sl":19}],"name":"createResultAndCalculateTotalAndVerifyChart","pass":true,"statements":[{"sl":21},{"sl":22},{"sl":23},{"sl":24},{"sl":27},{"sl":28}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [268], [], [268], [], [], [377], [], [377], [], [], [378], [], [378], [378], [378], [378], [], [], [378], [378], [], []]
