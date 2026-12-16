var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":21,"id":2421,"methods":[{"el":20,"sc":5,"sl":18}],"name":"VoteResultView","sl":11}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_281":{"methods":[{"sl":18}],"name":"aggregateResultHasDefaultValues","pass":true,"statements":[{"sl":19}]},"test_314":{"methods":[{"sl":18}],"name":"aggregateResultReadsGatheringInformationProperly","pass":true,"statements":[{"sl":19}]},"test_440":{"methods":[{"sl":18}],"name":"aggregateProperlyWithoutAnyOptions","pass":true,"statements":[{"sl":19}]},"test_591":{"methods":[{"sl":18}],"name":"aggregateResultReadsVoteProposalInformationProperly","pass":true,"statements":[{"sl":19}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [591, 440, 281, 314], [591, 440, 281, 314], [], []]
