var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":18,"id":2419,"methods":[{"el":17,"sc":3,"sl":15}],"name":"VoteResultView","sl":10}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_15":{"methods":[{"sl":15}],"name":"aggregateResultReadsGatheringInformationProperly","pass":true,"statements":[{"sl":16}]},"test_153":{"methods":[{"sl":15}],"name":"aggregateResultReadsVoteProposalInformationProperly","pass":true,"statements":[{"sl":16}]},"test_238":{"methods":[{"sl":15}],"name":"aggregateResultHasDefaultValues","pass":true,"statements":[{"sl":16}]},"test_670":{"methods":[{"sl":15}],"name":"aggregateProperlyWithoutAnyOptions","pass":true,"statements":[{"sl":16}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [153, 238, 15, 670], [153, 238, 15, 670], [], []]
