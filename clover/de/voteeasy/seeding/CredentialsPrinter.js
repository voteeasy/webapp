var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":18,"id":813,"methods":[{"el":17,"sc":3,"sl":8}],"name":"CredentialsPrinter","sl":5}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_116":{"methods":[{"sl":8}],"name":"mainWithoutParamsNoError","pass":true,"statements":[{"sl":10}]},"test_282":{"methods":[{"sl":8}],"name":"mainWithEmptyParamsNoError","pass":true,"statements":[{"sl":10}]},"test_391":{"methods":[{"sl":8}],"name":"mainWithParamsNoError","pass":true,"statements":[{"sl":10},{"sl":11},{"sl":12},{"sl":15}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [282, 391, 116], [], [282, 391, 116], [391], [391], [], [], [391], [], [], []]
