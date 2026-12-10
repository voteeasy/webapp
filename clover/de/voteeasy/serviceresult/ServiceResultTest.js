var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":26,"id":3963,"methods":[{"el":18,"sc":5,"sl":10},{"el":25,"sc":5,"sl":20}],"name":"ServiceResultTest","sl":8}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_345":{"methods":[{"sl":20}],"name":"get","pass":true,"statements":[{"sl":22},{"sl":23},{"sl":24}]},"test_658":{"methods":[{"sl":10}],"name":"add","pass":true,"statements":[{"sl":12},{"sl":13},{"sl":15},{"sl":16},{"sl":17}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [658], [], [658], [658], [], [658], [658], [658], [], [], [345], [], [345], [345], [345], [], []]
