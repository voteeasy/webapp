var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":34,"id":1136,"methods":[{"el":28,"sc":5,"sl":26},{"el":32,"sc":5,"sl":30}],"name":"ServiceResult","sl":19}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_106":{"methods":[{"sl":26},{"sl":30}],"name":"createUserFromToken","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_21":{"methods":[{"sl":26},{"sl":30}],"name":"processRegisterForm","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_367":{"methods":[{"sl":30}],"name":"postSubmitFormOkayWithNoUserLoggedIn","pass":true,"statements":[{"sl":31}]},"test_413":{"methods":[{"sl":26},{"sl":30}],"name":"add","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_50":{"methods":[{"sl":30}],"name":"get","pass":true,"statements":[{"sl":31}]},"test_601":{"methods":[{"sl":26}],"name":"reactivationAllowsExactlyOneSuccessfulRedemption","pass":true,"statements":[{"sl":27}]},"test_606":{"methods":[{"sl":30}],"name":"postSubmitFormOkayWithUserLoggedIn","pass":true,"statements":[{"sl":31}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [21, 601, 106, 413], [21, 601, 106, 413], [], [], [21, 606, 106, 367, 413, 50], [21, 606, 106, 367, 413, 50], [], [], []]
