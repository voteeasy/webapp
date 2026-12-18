var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":30,"id":2530,"methods":[{"el":20,"sc":3,"sl":15},{"el":29,"sc":3,"sl":22}],"name":"PostgreSQLVersionITests","sl":12}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_124":{"methods":[{"sl":22}],"name":"composeUsesTheSameImageAndTheVersionedDataLayout","pass":true,"statements":[{"sl":24},{"sl":25}]},"test_664":{"methods":[{"sl":15}],"name":"integrationDatabaseRunsPostgreSQL19","pass":true,"statements":[{"sl":17},{"sl":19}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [664], [], [664], [], [664], [], [], [124], [], [124], [124], [], [], [], [], []]
