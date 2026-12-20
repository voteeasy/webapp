var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":24,"id":3678,"methods":[{"el":12,"sc":3,"sl":9},{"el":17,"sc":3,"sl":14},{"el":23,"sc":3,"sl":19}],"name":"CredentialsPrinterTest","sl":7}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_133":{"methods":[{"sl":9}],"name":"mainWithoutParamsNoError","pass":true,"statements":[{"sl":11}]},"test_140":{"methods":[{"sl":19}],"name":"mainWithParamsNoError","pass":true,"statements":[{"sl":21}]},"test_56":{"methods":[{"sl":14}],"name":"mainWithEmptyParamsNoError","pass":true,"statements":[{"sl":16}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [133], [], [133], [], [], [56], [], [56], [], [], [140], [], [140], [], [], []]
