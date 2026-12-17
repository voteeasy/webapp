var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":36,"id":1136,"methods":[{"el":30,"sc":5,"sl":28},{"el":34,"sc":5,"sl":32}],"name":"ServiceResult","sl":21}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_214":{"methods":[{"sl":28},{"sl":32}],"name":"createUserFromToken","pass":true,"statements":[{"sl":29},{"sl":33}]},"test_344":{"methods":[{"sl":32}],"name":"get","pass":true,"statements":[{"sl":33}]},"test_539":{"methods":[{"sl":28},{"sl":32}],"name":"processRegisterForm","pass":true,"statements":[{"sl":29},{"sl":33}]},"test_54":{"methods":[{"sl":32}],"name":"postSubmitFormOkayWithNoUserLoggedIn","pass":true,"statements":[{"sl":33}]},"test_545":{"methods":[{"sl":28}],"name":"reactivationAllowsExactlyOneSuccessfulRedemption","pass":true,"statements":[{"sl":29}]},"test_631":{"methods":[{"sl":28},{"sl":32}],"name":"add","pass":true,"statements":[{"sl":29},{"sl":33}]},"test_634":{"methods":[{"sl":32}],"name":"postSubmitFormOkayWithUserLoggedIn","pass":true,"statements":[{"sl":33}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [214, 545, 631, 539], [214, 545, 631, 539], [], [], [214, 634, 344, 631, 54, 539], [214, 634, 344, 631, 54, 539], [], [], []]
