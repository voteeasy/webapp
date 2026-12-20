var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":34,"id":1134,"methods":[{"el":29,"sc":3,"sl":27},{"el":33,"sc":3,"sl":31}],"name":"ServiceResult","sl":21}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_138":{"methods":[{"sl":27},{"sl":31}],"name":"processRegisterForm","pass":true,"statements":[{"sl":28},{"sl":32}]},"test_296":{"methods":[{"sl":27}],"name":"reactivationAllowsExactlyOneSuccessfulRedemption","pass":true,"statements":[{"sl":28}]},"test_377":{"methods":[{"sl":31}],"name":"get","pass":true,"statements":[{"sl":32}]},"test_454":{"methods":[{"sl":27},{"sl":31}],"name":"createUserFromToken","pass":true,"statements":[{"sl":28},{"sl":32}]},"test_488":{"methods":[{"sl":31}],"name":"postSubmitFormOkayWithNoUserLoggedIn","pass":true,"statements":[{"sl":32}]},"test_546":{"methods":[{"sl":27},{"sl":31}],"name":"add","pass":true,"statements":[{"sl":28},{"sl":32}]},"test_72":{"methods":[{"sl":31}],"name":"postSubmitFormOkayWithUserLoggedIn","pass":true,"statements":[{"sl":32}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [296, 454, 138, 546], [296, 454, 138, 546], [], [], [488, 377, 454, 72, 138, 546], [488, 377, 454, 72, 138, 546], [], []]
