var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":14,"id":895,"methods":[{"el":13,"sc":5,"sl":11}],"name":"SeedRole","sl":6}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_136":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedDataWithoutRolesExisting","pass":false,"statements":[{"sl":12}]},"test_139":{"methods":[{"sl":11}],"name":"bootstrapExampleAndBaseData","pass":false,"statements":[{"sl":12}]},"test_156":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedDataUserAlreadyExists","pass":true,"statements":[{"sl":12}]},"test_178":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWithoutPersistenceMocks","pass":true,"statements":[{"sl":12}]},"test_179":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedData","pass":true,"statements":[{"sl":12}]},"test_193":{"methods":[{"sl":11}],"name":"newlyCreatedTenantsPreserveEnabledFlags","pass":true,"statements":[{"sl":12}]},"test_283":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWitPartialDataExistence","pass":true,"statements":[{"sl":12}]},"test_397":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWithoutAnyDataExistingToCreateAllRoles","pass":true,"statements":[{"sl":12}]},"test_527":{"methods":[{"sl":11}],"name":"bootstrapRoleDataKeepsAllExistingRoles","pass":true,"statements":[{"sl":12}]},"test_612":{"methods":[{"sl":11}],"name":"roleDefinitionsPreserveAuthorityNames","pass":true,"statements":[{"sl":12}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [139, 179, 397, 283, 612, 178, 193, 156, 136, 527], [139, 179, 397, 283, 612, 178, 193, 156, 136, 527], [], []]
