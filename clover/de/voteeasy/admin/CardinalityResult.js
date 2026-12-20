var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":43,"id":78,"methods":[{"el":22,"sc":3,"sl":20},{"el":26,"sc":3,"sl":24},{"el":42,"sc":3,"sl":28}],"name":"CardinalityResult","sl":16}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_152":{"methods":[{"sl":20}],"name":"cardinalityCalculationHappensForAllRepositoriesWiredInForATentant","pass":true,"statements":[{"sl":21}]},"test_176":{"methods":[{"sl":24},{"sl":28}],"name":"showCardinality","pass":true,"statements":[{"sl":25},{"sl":29},{"sl":30}]},"test_274":{"methods":[{"sl":20}],"name":"verifyNativeQueriesForAllTenants","pass":true,"statements":[{"sl":21}]},"test_302":{"methods":[{"sl":20},{"sl":24},{"sl":28}],"name":"createResultAndCalculateTotalAndVerifyChart","pass":true,"statements":[{"sl":21},{"sl":25},{"sl":29},{"sl":33},{"sl":34},{"sl":35},{"sl":39},{"sl":41}]},"test_347":{"methods":[{"sl":20}],"name":"verifyNativeQueriesWithSpecificTenant","pass":true,"statements":[{"sl":21}]},"test_61":{"methods":[{"sl":20}],"name":"cardinalityCalculationHappensForAllRepositoriesWiredIn","pass":true,"statements":[{"sl":21}]},"test_80":{"methods":[{"sl":24}],"name":"newResultHasCountOfZero","pass":true,"statements":[{"sl":25}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [347, 302, 274, 61, 152], [347, 302, 274, 61, 152], [], [], [80, 302, 176], [80, 302, 176], [], [], [302, 176], [302, 176], [176], [], [], [302], [302], [302], [], [], [], [302], [], [302], [], []]
