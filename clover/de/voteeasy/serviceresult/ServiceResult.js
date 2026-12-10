var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":34,"id":1129,"methods":[{"el":28,"sc":5,"sl":26},{"el":32,"sc":5,"sl":30}],"name":"ServiceResult","sl":19}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_101":{"methods":[{"sl":26},{"sl":30}],"name":"createUserFromToken","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_294":{"methods":[{"sl":30}],"name":"postSubmitFormOkayWithNoUserLoggedIn","pass":true,"statements":[{"sl":31}]},"test_32":{"methods":[{"sl":30}],"name":"postSubmitFormOkayWithUserLoggedIn","pass":true,"statements":[{"sl":31}]},"test_370":{"methods":[{"sl":30}],"name":"get","pass":true,"statements":[{"sl":31}]},"test_462":{"methods":[{"sl":26}],"name":"reactivationAllowsExactlyOneSuccessfulRedemption","pass":true,"statements":[{"sl":27}]},"test_536":{"methods":[{"sl":26},{"sl":30}],"name":"add","pass":true,"statements":[{"sl":27},{"sl":31}]},"test_655":{"methods":[{"sl":26},{"sl":30}],"name":"processRegisterForm","pass":true,"statements":[{"sl":27},{"sl":31}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [655, 462, 101, 536], [655, 462, 101, 536], [], [], [655, 32, 101, 370, 294, 536], [655, 32, 101, 370, 294, 536], [], [], []]
