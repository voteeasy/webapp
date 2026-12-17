var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":18,"id":813,"methods":[{"el":17,"sc":3,"sl":8}],"name":"CredentialsPrinter","sl":5}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_313":{"methods":[{"sl":8}],"name":"mainWithoutParamsNoError","pass":true,"statements":[{"sl":10}]},"test_410":{"methods":[{"sl":8}],"name":"mainWithParamsNoError","pass":true,"statements":[{"sl":10},{"sl":11},{"sl":12},{"sl":15}]},"test_536":{"methods":[{"sl":8}],"name":"mainWithEmptyParamsNoError","pass":true,"statements":[{"sl":10}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [313, 536, 410], [], [313, 536, 410], [410], [410], [], [], [410], [], [], []]
