var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":42,"id":2536,"methods":[{"el":41,"sc":3,"sl":21}],"name":"ReadinessFailureITests","sl":16}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_420":{"methods":[{"sl":21}],"name":"databaseFailureStopsReadinessWithoutLeakingDetailsOrFailingLiveness","pass":true,"statements":[{"sl":23},{"sl":24},{"sl":25},{"sl":27},{"sl":31},{"sl":34},{"sl":38},{"sl":39}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [420], [], [420], [420], [420], [], [420], [], [], [], [420], [], [], [420], [], [], [], [420], [420], [], [], []]
