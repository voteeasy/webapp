var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":42,"id":2344,"methods":[{"el":32,"sc":5,"sl":26},{"el":41,"sc":5,"sl":34}],"name":"VoteProposalResult","sl":14}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_209":{"methods":[{"sl":34}],"name":"verifyComparisonWithItemOfAgendaAgainstWithout","pass":true,"statements":[{"sl":36},{"sl":37}]},"test_249":{"methods":[{"sl":26}],"name":"verifyResultAggregationWithExampleData","pass":true,"statements":[{"sl":27},{"sl":28},{"sl":29},{"sl":31}]},"test_291":{"methods":[{"sl":34}],"name":"verifyComparisonByStoppingTime","pass":true,"statements":[{"sl":36},{"sl":40}]},"test_351":{"methods":[{"sl":26}],"name":"verifyResultAggregationIsNullSafeOnEmptyObjects","pass":true,"statements":[{"sl":27},{"sl":28},{"sl":29},{"sl":31}]},"test_433":{"methods":[{"sl":26}],"name":"resultOverviewExplainsWhyCastVotesAreHiddenUntilClosing","pass":true,"statements":[{"sl":27},{"sl":28},{"sl":29},{"sl":31}]},"test_646":{"methods":[{"sl":26}],"name":"resultOverviewExplainsWhyCastVotesAreHiddenUntilClosing","pass":true,"statements":[{"sl":27},{"sl":28},{"sl":29},{"sl":31}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [646, 351, 433, 249], [646, 351, 433, 249], [646, 351, 433, 249], [646, 351, 433, 249], [], [646, 351, 433, 249], [], [], [291, 209], [], [291, 209], [209], [], [], [291], [], []]
