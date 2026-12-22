var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":18,"id":2419,"methods":[{"el":17,"sc":3,"sl":15}],"name":"VoteResultView","sl":10}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_177":{"methods":[{"sl":15}],"name":"aggregateProperlyWithoutAnyOptions","pass":true,"statements":[{"sl":16}]},"test_446":{"methods":[{"sl":15}],"name":"aggregateResultHasDefaultValues","pass":true,"statements":[{"sl":16}]},"test_465":{"methods":[{"sl":15}],"name":"aggregateResultReadsVoteProposalInformationProperly","pass":true,"statements":[{"sl":16}]},"test_497":{"methods":[{"sl":15}],"name":"aggregateResultReadsGatheringInformationProperly","pass":true,"statements":[{"sl":16}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [497, 177, 465, 446], [497, 177, 465, 446], [], []]
