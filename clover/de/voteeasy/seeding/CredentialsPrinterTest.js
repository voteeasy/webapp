var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":23,"id":3665,"methods":[{"el":12,"sc":5,"sl":9},{"el":17,"sc":5,"sl":14},{"el":22,"sc":5,"sl":19}],"name":"CredentialsPrinterTest","sl":7}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_419":{"methods":[{"sl":19}],"name":"mainWithParamsNoError","pass":true,"statements":[{"sl":21}]},"test_450":{"methods":[{"sl":14}],"name":"mainWithEmptyParamsNoError","pass":true,"statements":[{"sl":16}]},"test_656":{"methods":[{"sl":9}],"name":"mainWithoutParamsNoError","pass":true,"statements":[{"sl":11}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [656], [], [656], [], [], [450], [], [450], [], [], [419], [], [419], [], []]
