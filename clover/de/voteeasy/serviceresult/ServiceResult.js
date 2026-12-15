var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":34,"id":1136,"methods":[{"el":28,"sc":5,"sl":26},{"el":32,"sc":5,"sl":30}],"name":"ServiceResult","sl":19}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_10":{"methods":[{"sl":26},{"sl":30}],"name":"createUserFromToken","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_174":{"methods":[{"sl":30}],"name":"get","pass":true,"statements":[{"sl":31}]},"test_356":{"methods":[{"sl":30}],"name":"postSubmitFormOkayWithNoUserLoggedIn","pass":true,"statements":[{"sl":31}]},"test_473":{"methods":[{"sl":26},{"sl":30}],"name":"add","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_557":{"methods":[{"sl":26}],"name":"reactivationAllowsExactlyOneSuccessfulRedemption","pass":true,"statements":[{"sl":27}]},"test_586":{"methods":[{"sl":30}],"name":"postSubmitFormOkayWithUserLoggedIn","pass":true,"statements":[{"sl":31}]},"test_667":{"methods":[{"sl":26},{"sl":30}],"name":"processRegisterForm","pass":true,"statements":[{"sl":27},{"sl":31}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [667, 557, 10, 473], [667, 557, 10, 473], [], [], [667, 586, 356, 174, 10, 473], [667, 586, 356, 174, 10, 473], [], [], []]
