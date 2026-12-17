var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":44,"id":1596,"methods":[{"el":23,"sc":5,"sl":19},{"el":27,"sc":5,"sl":25},{"el":31,"sc":5,"sl":29},{"el":35,"sc":5,"sl":33},{"el":39,"sc":5,"sl":37},{"el":43,"sc":5,"sl":41}],"name":"TenantStatisticsService","sl":15}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_120":{"methods":[{"sl":25}],"name":"getUserTokenCount","pass":true,"statements":[{"sl":26}]},"test_200":{"methods":[{"sl":41}],"name":"getAlreadyRedeemedUserTokenCount","pass":true,"statements":[{"sl":42}]},"test_250":{"methods":[{"sl":33}],"name":"getAvailableUserTokenCount","pass":true,"statements":[{"sl":34}]},"test_365":{"methods":[{"sl":37}],"name":"getDisabledUserTokenCount","pass":true,"statements":[{"sl":38}]},"test_387":{"methods":[{"sl":29}],"name":"getActiveUserCount","pass":true,"statements":[{"sl":30}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [120], [120], [], [], [387], [387], [], [], [250], [250], [], [], [365], [365], [], [], [200], [200], [], []]
