var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":45,"id":78,"methods":[{"el":22,"sc":5,"sl":20},{"el":26,"sc":5,"sl":24},{"el":43,"sc":5,"sl":28}],"name":"CardinalityResult","sl":17}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_140":{"methods":[{"sl":20}],"name":"verifyNativeQueriesForAllTenants","pass":true,"statements":[{"sl":21}]},"test_178":{"methods":[{"sl":24},{"sl":28}],"name":"showCardinality","pass":true,"statements":[{"sl":25},{"sl":29},{"sl":30}]},"test_202":{"methods":[{"sl":20},{"sl":24},{"sl":28}],"name":"createResultAndCalculateTotalAndVerifyChart","pass":true,"statements":[{"sl":21},{"sl":25},{"sl":29},{"sl":33},{"sl":34},{"sl":35},{"sl":39},{"sl":41}]},"test_280":{"methods":[{"sl":24}],"name":"newResultHasCountOfZero","pass":true,"statements":[{"sl":25}]},"test_350":{"methods":[{"sl":20}],"name":"cardinalityCalculationHappensForAllRepositoriesWiredIn","pass":true,"statements":[{"sl":21}]},"test_598":{"methods":[{"sl":20}],"name":"verifyNativeQueriesWithSpecificTenant","pass":true,"statements":[{"sl":21}]},"test_656":{"methods":[{"sl":20}],"name":"cardinalityCalculationHappensForAllRepositoriesWiredInForATentant","pass":true,"statements":[{"sl":21}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [350, 140, 598, 202, 656], [350, 140, 598, 202, 656], [], [], [280, 202, 178], [280, 202, 178], [], [], [202, 178], [202, 178], [178], [], [], [202], [202], [202], [], [], [], [202], [], [202], [], [], [], []]
