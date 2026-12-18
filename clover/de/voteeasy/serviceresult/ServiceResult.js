var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":34,"id":1134,"methods":[{"el":29,"sc":3,"sl":27},{"el":33,"sc":3,"sl":31}],"name":"ServiceResult","sl":21}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_238":{"methods":[{"sl":27}],"name":"reactivationAllowsExactlyOneSuccessfulRedemption","pass":true,"statements":[{"sl":28}]},"test_333":{"methods":[{"sl":27},{"sl":31}],"name":"add","pass":true,"statements":[{"sl":28},{"sl":32}]},"test_371":{"methods":[{"sl":31}],"name":"postSubmitFormOkayWithNoUserLoggedIn","pass":true,"statements":[{"sl":32}]},"test_466":{"methods":[{"sl":31}],"name":"get","pass":true,"statements":[{"sl":32}]},"test_503":{"methods":[{"sl":27},{"sl":31}],"name":"processRegisterForm","pass":true,"statements":[{"sl":28},{"sl":32}]},"test_619":{"methods":[{"sl":31}],"name":"postSubmitFormOkayWithUserLoggedIn","pass":true,"statements":[{"sl":32}]},"test_83":{"methods":[{"sl":27},{"sl":31}],"name":"createUserFromToken","pass":true,"statements":[{"sl":28},{"sl":32}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [238, 333, 503, 83], [238, 333, 503, 83], [], [], [619, 333, 503, 371, 83, 466], [619, 333, 503, 371, 83, 466], [], []]
