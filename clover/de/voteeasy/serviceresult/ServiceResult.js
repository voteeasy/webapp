var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":34,"id":1136,"methods":[{"el":28,"sc":5,"sl":26},{"el":32,"sc":5,"sl":30}],"name":"ServiceResult","sl":19}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_147":{"methods":[{"sl":30}],"name":"postSubmitFormOkayWithNoUserLoggedIn","pass":true,"statements":[{"sl":31}]},"test_181":{"methods":[{"sl":30}],"name":"postSubmitFormOkayWithUserLoggedIn","pass":true,"statements":[{"sl":31}]},"test_318":{"methods":[{"sl":30}],"name":"get","pass":true,"statements":[{"sl":31}]},"test_350":{"methods":[{"sl":26},{"sl":30}],"name":"createUserFromToken","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_499":{"methods":[{"sl":26},{"sl":30}],"name":"add","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_532":{"methods":[{"sl":26},{"sl":30}],"name":"processRegisterForm","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_558":{"methods":[{"sl":26}],"name":"reactivationAllowsExactlyOneSuccessfulRedemption","pass":true,"statements":[{"sl":27}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [558, 350, 532, 499], [558, 350, 532, 499], [], [], [181, 318, 350, 532, 147, 499], [181, 318, 350, 532, 147, 499], [], [], []]
