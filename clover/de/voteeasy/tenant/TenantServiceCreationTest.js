var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":99,"id":4510,"methods":[{"el":47,"sc":3,"sl":45},{"el":52,"sc":3,"sl":49},{"el":59,"sc":3,"sl":54},{"el":87,"sc":3,"sl":61},{"el":98,"sc":3,"sl":89}],"name":"TenantServiceCreationTest","sl":32}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_123":{"methods":[{"sl":45},{"sl":89}],"name":"createTenantNameAlreadyExisting","pass":true,"statements":[{"sl":46},{"sl":91},{"sl":94},{"sl":95},{"sl":96},{"sl":97}]},"test_240":{"methods":[{"sl":45},{"sl":54},{"sl":61}],"name":"createTenantInteractsWithAllRepositories","pass":true,"statements":[{"sl":46},{"sl":55},{"sl":57},{"sl":63},{"sl":65},{"sl":67},{"sl":68},{"sl":69},{"sl":71},{"sl":72},{"sl":73},{"sl":75},{"sl":76},{"sl":77},{"sl":78},{"sl":81},{"sl":82},{"sl":83},{"sl":84},{"sl":85},{"sl":86}]},"test_631":{"methods":[{"sl":49}],"name":"injectionWorkedProperly","pass":true,"statements":[{"sl":51}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [123, 240], [123, 240], [], [], [631], [], [631], [], [], [240], [240], [], [240], [], [], [], [240], [], [240], [], [240], [], [240], [240], [240], [], [240], [240], [240], [], [240], [240], [240], [240], [], [], [240], [240], [240], [240], [240], [240], [], [], [123], [], [123], [], [], [123], [123], [123], [123], [], []]
