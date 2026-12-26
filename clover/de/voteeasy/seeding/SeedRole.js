var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":14,"id":900,"methods":[{"el":13,"sc":3,"sl":11}],"name":"SeedRole","sl":6}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_128":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWitPartialDataExistence","pass":true,"statements":[{"sl":12}]},"test_245":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWithoutAnyDataExistingToCreateAllRoles","pass":true,"statements":[{"sl":12}]},"test_307":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedDataUserAlreadyExists","pass":true,"statements":[{"sl":12}]},"test_330":{"methods":[{"sl":11}],"name":"bootstrapRoleDataWithoutPersistenceMocks","pass":true,"statements":[{"sl":12}]},"test_392":{"methods":[{"sl":11}],"name":"newlyCreatedTenantsPreserveEnabledFlags","pass":true,"statements":[{"sl":12}]},"test_510":{"methods":[{"sl":11}],"name":"bootstrapExampleAndBaseData","pass":false,"statements":[{"sl":12}]},"test_557":{"methods":[{"sl":11}],"name":"bootstrapRoleDataKeepsAllExistingRoles","pass":true,"statements":[{"sl":12}]},"test_581":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedDataWithoutRolesExisting","pass":false,"statements":[{"sl":12}]},"test_632":{"methods":[{"sl":11}],"name":"roleDefinitionsPreserveAuthorityNames","pass":true,"statements":[{"sl":12}]},"test_651":{"methods":[{"sl":11}],"name":"bootstrapUserRelatedData","pass":true,"statements":[{"sl":12}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [392, 245, 581, 128, 557, 510, 632, 330, 651, 307], [392, 245, 581, 128, 557, 510, 632, 330, 651, 307], [], []]
