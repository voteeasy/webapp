var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":14,"id":902,"methods":[{"el":13,"sc":5,"sl":11}],"name":"SeedRole","sl":6}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_251":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWithoutPersistenceMocks","pass":true,"statements":[{"sl":12}]},"test_262":{"methods":[{"sl":11}],"name":"roleDefinitionsPreserveAuthorityNames","pass":true,"statements":[{"sl":12}]},"test_266":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedDataUserAlreadyExists","pass":true,"statements":[{"sl":12}]},"test_282":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWitPartialDataExistence","pass":true,"statements":[{"sl":12}]},"test_311":{"methods":[{"sl":11}],"name":"bootstrapRoleDataKeepsAllExistingRoles","pass":true,"statements":[{"sl":12}]},"test_345":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWithoutAnyDataExistingToCreateAllRoles","pass":true,"statements":[{"sl":12}]},"test_404":{"methods":[{"sl":11}],"name":"newlyCreatedTenantsPreserveEnabledFlags","pass":true,"statements":[{"sl":12}]},"test_417":{"methods":[{"sl":11}],"name":"bootstrapExampleAndBaseData","pass":false,"statements":[{"sl":12}]},"test_436":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedDataWithoutRolesExisting","pass":false,"statements":[{"sl":12}]},"test_466":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedData","pass":true,"statements":[{"sl":12}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [251, 266, 262, 436, 282, 311, 404, 417, 466, 345], [251, 266, 262, 436, 282, 311, 404, 417, 466, 345], [], []]
