var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":34,"id":1136,"methods":[{"el":28,"sc":5,"sl":26},{"el":32,"sc":5,"sl":30}],"name":"ServiceResult","sl":19}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_162":{"methods":[{"sl":30}],"name":"get","pass":true,"statements":[{"sl":31}]},"test_209":{"methods":[{"sl":26},{"sl":30}],"name":"createUserFromToken","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_281":{"methods":[{"sl":26},{"sl":30}],"name":"add","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_31":{"methods":[{"sl":30}],"name":"postSubmitFormOkayWithUserLoggedIn","pass":true,"statements":[{"sl":31}]},"test_487":{"methods":[{"sl":26},{"sl":30}],"name":"processRegisterForm","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_57":{"methods":[{"sl":30}],"name":"postSubmitFormOkayWithNoUserLoggedIn","pass":true,"statements":[{"sl":31}]},"test_79":{"methods":[{"sl":26}],"name":"reactivationAllowsExactlyOneSuccessfulRedemption","pass":true,"statements":[{"sl":27}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [209, 487, 281, 79], [209, 487, 281, 79], [], [], [57, 209, 162, 487, 31, 281], [57, 209, 162, 487, 31, 281], [], [], []]
