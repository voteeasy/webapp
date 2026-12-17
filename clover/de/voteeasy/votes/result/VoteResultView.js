var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":21,"id":2421,"methods":[{"el":20,"sc":5,"sl":18}],"name":"VoteResultView","sl":11}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_302":{"methods":[{"sl":18}],"name":"aggregateResultReadsGatheringInformationProperly","pass":true,"statements":[{"sl":19}]},"test_352":{"methods":[{"sl":18}],"name":"aggregateProperlyWithoutAnyOptions","pass":true,"statements":[{"sl":19}]},"test_450":{"methods":[{"sl":18}],"name":"aggregateResultHasDefaultValues","pass":true,"statements":[{"sl":19}]},"test_63":{"methods":[{"sl":18}],"name":"aggregateResultReadsVoteProposalInformationProperly","pass":true,"statements":[{"sl":19}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [63, 450, 302, 352], [63, 450, 302, 352], [], []]
