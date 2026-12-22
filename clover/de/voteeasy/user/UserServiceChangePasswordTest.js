var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":94,"id":4839,"methods":[{"el":47,"sc":3,"sl":30},{"el":53,"sc":3,"sl":49},{"el":67,"sc":3,"sl":55},{"el":78,"sc":3,"sl":69},{"el":93,"sc":3,"sl":80}],"name":"UserServiceChangePasswordTest","sl":20}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_137":{"methods":[{"sl":30},{"sl":49}],"name":"updateChangeUserPasswordWithSecurityCheckSuccessCase","pass":true,"statements":[{"sl":32},{"sl":33},{"sl":42},{"sl":43},{"sl":44},{"sl":46},{"sl":50},{"sl":51},{"sl":52}]},"test_255":{"methods":[{"sl":49},{"sl":69}],"name":"updateFailsIFormDoesNotHaveAUserId","pass":true,"statements":[{"sl":50},{"sl":51},{"sl":52},{"sl":71},{"sl":72},{"sl":75},{"sl":76},{"sl":77}]},"test_312":{"methods":[{"sl":49},{"sl":80}],"name":"updateFailsIFormUserIdDoesNotMatchLoggedInUser","pass":true,"statements":[{"sl":50},{"sl":51},{"sl":52},{"sl":82},{"sl":83},{"sl":90},{"sl":91},{"sl":92}]},"test_658":{"methods":[{"sl":55}],"name":"updateFailsIfNoUserIsLoggedIn","pass":true,"statements":[{"sl":57},{"sl":64},{"sl":65},{"sl":66}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [137], [], [137], [137], [], [], [], [], [], [], [], [], [137], [137], [137], [], [137], [], [], [255, 137, 312], [255, 137, 312], [255, 137, 312], [255, 137, 312], [], [], [658], [], [658], [], [], [], [], [], [], [658], [658], [658], [], [], [255], [], [255], [255], [], [], [255], [255], [255], [], [], [312], [], [312], [312], [], [], [], [], [], [], [312], [312], [312], [], []]
