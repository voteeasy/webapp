var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":30,"id":1704,"methods":[{"el":22,"sc":3,"sl":19},{"el":29,"sc":3,"sl":24}],"name":"RoleService","sl":15}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_101":{"methods":[{"sl":24}],"name":"getByNameWithoutPrefixWithEmptyNames","pass":true,"statements":[{"sl":25},{"sl":28}]},"test_205":{"methods":[{"sl":24}],"name":"getByNameWithoutPrefixWithEmptyNames","pass":true,"statements":[{"sl":25},{"sl":28}]},"test_319":{"methods":[{"sl":24}],"name":"getByNameWithoutPrefix","pass":true,"statements":[{"sl":25},{"sl":28}]},"test_365":{"methods":[{"sl":24}],"name":"getByNameWithoutPrefixWithEmptyNames","pass":true,"statements":[{"sl":25},{"sl":26}]},"test_555":{"methods":[{"sl":24}],"name":"getByNameWithoutPrefixWithEmptyNames","pass":true,"statements":[{"sl":25},{"sl":26}]},"test_615":{"methods":[{"sl":24}],"name":"getByNameWithoutPrefixWithEmptyNames","pass":true,"statements":[{"sl":25},{"sl":28}]},"test_76":{"methods":[{"sl":24}],"name":"getByNameWithoutPrefixWithEmptyNames","pass":true,"statements":[{"sl":25},{"sl":26}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [615, 319, 101, 555, 76, 205, 365], [615, 319, 101, 555, 76, 205, 365], [555, 76, 365], [], [615, 319, 101, 205], [], []]
