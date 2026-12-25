var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":19,"id":3827,"methods":[{"el":12,"sc":3,"sl":9},{"el":18,"sc":3,"sl":14}],"name":"CredentialsGeneratorTest","sl":7}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_219":{"methods":[{"sl":9}],"name":"generateSecureRandomString","pass":true,"statements":[{"sl":11}]},"test_407":{"methods":[{"sl":14}],"name":"asBcryptHashAddsPrefixCorrectly","pass":true,"statements":[{"sl":16},{"sl":17}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [219], [], [219], [], [], [407], [], [407], [407], [], []]
