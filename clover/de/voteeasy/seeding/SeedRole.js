var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":14,"id":900,"methods":[{"el":13,"sc":3,"sl":11}],"name":"SeedRole","sl":6}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_215":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWitPartialDataExistence","pass":true,"statements":[{"sl":12}]},"test_219":{"methods":[{"sl":11}],"name":"roleDefinitionsPreserveAuthorityNames","pass":true,"statements":[{"sl":12}]},"test_236":{"methods":[{"sl":11}],"name":"newlyCreatedTenantsPreserveEnabledFlags","pass":true,"statements":[{"sl":12}]},"test_249":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedData","pass":true,"statements":[{"sl":12}]},"test_34":{"methods":[{"sl":11}],"name":"bootstrapExampleAndBaseData","pass":false,"statements":[{"sl":12}]},"test_4":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedDataWithoutRolesExisting","pass":false,"statements":[{"sl":12}]},"test_401":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWithoutPersistenceMocks","pass":true,"statements":[{"sl":12}]},"test_5":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedDataUserAlreadyExists","pass":true,"statements":[{"sl":12}]},"test_603":{"methods":[{"sl":11}],"name":"bootstrapRoleDataKeepsAllExistingRoles","pass":true,"statements":[{"sl":12}]},"test_669":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWithoutAnyDataExistingToCreateAllRoles","pass":true,"statements":[{"sl":12}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [4, 236, 34, 215, 219, 5, 249, 669, 401, 603], [4, 236, 34, 215, 219, 5, 249, 669, 401, 603], [], []]
