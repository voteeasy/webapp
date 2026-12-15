var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":14,"id":902,"methods":[{"el":13,"sc":5,"sl":11}],"name":"SeedRole","sl":6}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_116":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWithoutAnyDataExistingToCreateAllRoles","pass":true,"statements":[{"sl":12}]},"test_123":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedDataWithoutRolesExisting","pass":false,"statements":[{"sl":12}]},"test_150":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWitPartialDataExistence","pass":true,"statements":[{"sl":12}]},"test_156":{"methods":[{"sl":11}],"name":"roleDefinitionsPreserveAuthorityNames","pass":true,"statements":[{"sl":12}]},"test_281":{"methods":[{"sl":11}],"name":"newlyCreatedTenantsPreserveEnabledFlags","pass":true,"statements":[{"sl":12}]},"test_290":{"methods":[{"sl":11}],"name":"bootstrapExampleAndBaseData","pass":false,"statements":[{"sl":12}]},"test_303":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedData","pass":true,"statements":[{"sl":12}]},"test_316":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedDataUserAlreadyExists","pass":true,"statements":[{"sl":12}]},"test_451":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWithoutPersistenceMocks","pass":true,"statements":[{"sl":12}]},"test_560":{"methods":[{"sl":11}],"name":"bootstrapRoleDataKeepsAllExistingRoles","pass":true,"statements":[{"sl":12}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [281, 150, 290, 123, 116, 303, 156, 451, 316, 560], [281, 150, 290, 123, 116, 303, 156, 451, 316, 560], [], []]
