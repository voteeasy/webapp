var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":33,"id":2357,"methods":[{"el":26,"sc":5,"sl":23},{"el":32,"sc":5,"sl":28}],"name":"VoteResultController","sl":20}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_384":{"methods":[{"sl":28}],"name":"showResultsForGathering","pass":true,"statements":[{"sl":30},{"sl":31}]},"test_590":{"methods":[{"sl":28}],"name":"resultOverviewExplainsWhyCastVotesAreHiddenUntilClosing","pass":true,"statements":[{"sl":30},{"sl":31}]},"test_596":{"methods":[{"sl":28}],"name":"resultOverviewExplainsWhyCastVotesAreHiddenUntilClosing","pass":true,"statements":[{"sl":30},{"sl":31}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [384, 596, 590], [], [384, 596, 590], [384, 596, 590], [], []]
