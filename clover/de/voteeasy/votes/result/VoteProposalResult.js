var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":45,"id":2357,"methods":[{"el":30,"sc":3,"sl":24},{"el":44,"sc":3,"sl":32}],"name":"VoteProposalResult","sl":13}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_241":{"methods":[{"sl":32}],"name":"verifyComparisonWithItemOfAgendaAgainstWithout","pass":true,"statements":[{"sl":34},{"sl":35}]},"test_289":{"methods":[{"sl":24}],"name":"resultOverviewExplainsWhyCastVotesAreHiddenUntilClosing","pass":true,"statements":[{"sl":25},{"sl":26},{"sl":27},{"sl":29}]},"test_355":{"methods":[{"sl":24}],"name":"verifyResultAggregationWithExampleData","pass":true,"statements":[{"sl":25},{"sl":26},{"sl":27},{"sl":29}]},"test_433":{"methods":[{"sl":32}],"name":"verifyComparisonByStoppingTime","pass":true,"statements":[{"sl":34},{"sl":40}]},"test_494":{"methods":[{"sl":24}],"name":"verifyResultAggregationIsNullSafeOnEmptyObjects","pass":true,"statements":[{"sl":25},{"sl":26},{"sl":27},{"sl":29}]},"test_498":{"methods":[{"sl":24}],"name":"resultOverviewExplainsWhyCastVotesAreHiddenUntilClosing","pass":true,"statements":[{"sl":25},{"sl":26},{"sl":27},{"sl":29}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [289, 498, 494, 355], [289, 498, 494, 355], [289, 498, 494, 355], [289, 498, 494, 355], [], [289, 498, 494, 355], [], [], [241, 433], [], [241, 433], [241], [], [], [], [], [433], [], [], [], [], []]
