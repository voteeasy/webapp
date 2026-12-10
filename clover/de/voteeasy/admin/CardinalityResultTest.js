var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":28,"id":2652,"methods":[{"el":12,"sc":5,"sl":9},{"el":17,"sc":5,"sl":14},{"el":27,"sc":5,"sl":19}],"name":"CardinalityResultTest","sl":7}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_202":{"methods":[{"sl":19}],"name":"createResultAndCalculateTotalAndVerifyChart","pass":true,"statements":[{"sl":21},{"sl":22},{"sl":23},{"sl":24},{"sl":25},{"sl":26}]},"test_280":{"methods":[{"sl":14}],"name":"newResultHasCountOfZero","pass":true,"statements":[{"sl":16}]},"test_586":{"methods":[{"sl":9}],"name":"newResultIsEmptyAndNullSafe","pass":true,"statements":[{"sl":11}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [586], [], [586], [], [], [280], [], [280], [], [], [202], [], [202], [202], [202], [202], [202], [202], [], []]
