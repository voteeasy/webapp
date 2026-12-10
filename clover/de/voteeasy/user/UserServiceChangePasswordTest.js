var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":78,"id":4826,"methods":[{"el":43,"sc":5,"sl":34},{"el":50,"sc":5,"sl":46},{"el":58,"sc":5,"sl":52},{"el":67,"sc":5,"sl":60},{"el":76,"sc":5,"sl":69}],"name":"UserServiceChangePasswordTest","sl":21}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_127":{"methods":[{"sl":34},{"sl":46}],"name":"updateChangeUserPasswordWithSecurityCheckSuccessCase","pass":true,"statements":[{"sl":36},{"sl":37},{"sl":38},{"sl":39},{"sl":40},{"sl":42},{"sl":47},{"sl":48},{"sl":49}]},"test_206":{"methods":[{"sl":46},{"sl":60}],"name":"updateFailsIFormDoesNotHaveAUserId","pass":true,"statements":[{"sl":47},{"sl":48},{"sl":49},{"sl":62},{"sl":63},{"sl":64},{"sl":65},{"sl":66}]},"test_231":{"methods":[{"sl":52}],"name":"updateFailsIfNoUserIsLoggedIn","pass":true,"statements":[{"sl":54},{"sl":55},{"sl":56},{"sl":57}]},"test_556":{"methods":[{"sl":46},{"sl":69}],"name":"updateFailsIFormUserIdDoesNotMatchLoggedInUser","pass":true,"statements":[{"sl":47},{"sl":48},{"sl":49},{"sl":71},{"sl":72},{"sl":73},{"sl":74},{"sl":75}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [127], [], [127], [127], [127], [127], [127], [], [127], [], [], [], [127, 556, 206], [127, 556, 206], [127, 556, 206], [127, 556, 206], [], [], [231], [], [231], [231], [231], [231], [], [], [206], [], [206], [206], [206], [206], [206], [], [], [556], [], [556], [556], [556], [556], [556], [], [], []]
