var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":43,"id":78,"methods":[{"el":22,"sc":5,"sl":20},{"el":26,"sc":5,"sl":24},{"el":42,"sc":5,"sl":28}],"name":"CardinalityResult","sl":17}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_189":{"methods":[{"sl":20}],"name":"cardinalityCalculationHappensForAllRepositoriesWiredIn","pass":true,"statements":[{"sl":21}]},"test_312":{"methods":[{"sl":20},{"sl":24},{"sl":28}],"name":"createResultAndCalculateTotalAndVerifyChart","pass":true,"statements":[{"sl":21},{"sl":25},{"sl":29},{"sl":33},{"sl":34},{"sl":35},{"sl":39},{"sl":41}]},"test_334":{"methods":[{"sl":24}],"name":"newResultHasCountOfZero","pass":true,"statements":[{"sl":25}]},"test_454":{"methods":[{"sl":24},{"sl":28}],"name":"showCardinality","pass":true,"statements":[{"sl":25},{"sl":29},{"sl":30}]},"test_480":{"methods":[{"sl":20}],"name":"cardinalityCalculationHappensForAllRepositoriesWiredInForATentant","pass":true,"statements":[{"sl":21}]},"test_490":{"methods":[{"sl":20}],"name":"verifyNativeQueriesWithSpecificTenant","pass":true,"statements":[{"sl":21}]},"test_529":{"methods":[{"sl":20}],"name":"verifyNativeQueriesForAllTenants","pass":true,"statements":[{"sl":21}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [480, 490, 189, 529, 312], [480, 490, 189, 529, 312], [], [], [334, 454, 312], [334, 454, 312], [], [], [454, 312], [454, 312], [454], [], [], [312], [312], [312], [], [], [], [312], [], [312], [], []]
