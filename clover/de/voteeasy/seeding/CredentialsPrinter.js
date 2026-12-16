var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":17,"id":815,"methods":[{"el":15,"sc":5,"sl":7}],"name":"CredentialsPrinter","sl":5}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_261":{"methods":[{"sl":7}],"name":"mainWithParamsNoError","pass":true,"statements":[{"sl":9},{"sl":10},{"sl":11},{"sl":13}]},"test_366":{"methods":[{"sl":7}],"name":"mainWithoutParamsNoError","pass":true,"statements":[{"sl":9}]},"test_678":{"methods":[{"sl":7}],"name":"mainWithEmptyParamsNoError","pass":true,"statements":[{"sl":9}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [261, 366, 678], [], [261, 366, 678], [261], [261], [], [261], [], [], [], []]
