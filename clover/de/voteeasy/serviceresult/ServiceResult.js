var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":34,"id":1134,"methods":[{"el":29,"sc":3,"sl":27},{"el":33,"sc":3,"sl":31}],"name":"ServiceResult","sl":21}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_129":{"methods":[{"sl":27},{"sl":31}],"name":"processRegisterForm","pass":true,"statements":[{"sl":28},{"sl":32}]},"test_13":{"methods":[{"sl":31}],"name":"get","pass":true,"statements":[{"sl":32}]},"test_154":{"methods":[{"sl":27},{"sl":31}],"name":"createUserFromToken","pass":true,"statements":[{"sl":28},{"sl":32}]},"test_329":{"methods":[{"sl":27}],"name":"reactivationAllowsExactlyOneSuccessfulRedemption","pass":true,"statements":[{"sl":28}]},"test_595":{"methods":[{"sl":31}],"name":"postSubmitFormOkayWithNoUserLoggedIn","pass":true,"statements":[{"sl":32}]},"test_60":{"methods":[{"sl":31}],"name":"postSubmitFormOkayWithUserLoggedIn","pass":true,"statements":[{"sl":32}]},"test_636":{"methods":[{"sl":27},{"sl":31}],"name":"add","pass":true,"statements":[{"sl":28},{"sl":32}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [636, 154, 329, 129], [636, 154, 329, 129], [], [], [636, 60, 154, 595, 13, 129], [636, 60, 154, 595, 13, 129], [], []]
