var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":18,"id":813,"methods":[{"el":17,"sc":3,"sl":8}],"name":"CredentialsPrinter","sl":5}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_223":{"methods":[{"sl":8}],"name":"mainWithParamsNoError","pass":true,"statements":[{"sl":10},{"sl":11},{"sl":12},{"sl":15}]},"test_310":{"methods":[{"sl":8}],"name":"mainWithEmptyParamsNoError","pass":true,"statements":[{"sl":10}]},"test_590":{"methods":[{"sl":8}],"name":"mainWithoutParamsNoError","pass":true,"statements":[{"sl":10}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [590, 310, 223], [], [590, 310, 223], [223], [223], [], [], [223], [], [], []]
