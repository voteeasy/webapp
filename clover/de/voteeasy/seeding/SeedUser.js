var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":36,"id":908,"methods":[{"el":26,"sc":5,"sl":21},{"el":35,"sc":5,"sl":28}],"name":"SeedUser","sl":10}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_158":{"methods":[{"sl":28}],"name":"adminUsersReceiveTenantAdminOnlyInMasterTenant","pass":true,"statements":[{"sl":29},{"sl":30},{"sl":32},{"sl":33},{"sl":34}]},"test_195":{"methods":[{"sl":28}],"name":"regularUsersNeverReceiveAdministrativeRoles","pass":true,"statements":[{"sl":29},{"sl":30}]},"test_271":{"methods":[{"sl":21}],"name":"bootstrapUserRelatedDataUserAlreadyExists","pass":true,"statements":[{"sl":22},{"sl":23},{"sl":24},{"sl":25}]},"test_313":{"methods":[{"sl":28}],"name":"roleListsCannotBeModifiedOrAccumulateTenantAdminPrivileges","pass":true,"statements":[{"sl":29},{"sl":30},{"sl":32},{"sl":33},{"sl":34}]},"test_326":{"methods":[{"sl":28}],"name":"newlyCreatedTenantsPreserveEnabledFlags","pass":true,"statements":[{"sl":29},{"sl":30},{"sl":32},{"sl":33},{"sl":34}]},"test_41":{"methods":[{"sl":28}],"name":"regularUsersNeverReceiveAdministrativeRoles","pass":true,"statements":[{"sl":29},{"sl":30}]},"test_436":{"methods":[{"sl":28}],"name":"bootstrapUserRelatedData","pass":true,"statements":[{"sl":29},{"sl":30},{"sl":32},{"sl":33},{"sl":34}]},"test_551":{"methods":[{"sl":28}],"name":"adminUsersReceiveTenantAdminOnlyInMasterTenant","pass":true,"statements":[{"sl":29},{"sl":30}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [271], [271], [271], [271], [271], [], [], [41, 326, 436, 551, 158, 313, 195], [41, 326, 436, 551, 158, 313, 195], [41, 326, 436, 551, 158, 313, 195], [], [326, 436, 158, 313], [326, 436, 158, 313], [326, 436, 158, 313], [], []]
