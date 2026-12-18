var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":19,"id":1934,"methods":[{"el":18,"sc":3,"sl":10}],"name":"VoteFormMapper","sl":8}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_119":{"methods":[{"sl":10}],"name":"voteSuccessUseCase","pass":true,"statements":[{"sl":11},{"sl":15},{"sl":16},{"sl":17}]},"test_2":{"methods":[{"sl":10}],"name":"doVotePostWithFormErrors","pass":true,"statements":[{"sl":11},{"sl":15},{"sl":16},{"sl":17}]},"test_223":{"methods":[{"sl":10}],"name":"nullValuesAreSafe","pass":true,"statements":[{"sl":11},{"sl":12}]},"test_351":{"methods":[{"sl":10}],"name":"emptyListDuringConversion","pass":true,"statements":[{"sl":11},{"sl":15},{"sl":16},{"sl":17}]},"test_664":{"methods":[{"sl":10}],"name":"deactivationMustPreventAnAlreadyAuthenticatedParticipantFromVoting","pass":true,"statements":[{"sl":11},{"sl":15},{"sl":16},{"sl":17}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [2, 351, 223, 664, 119], [2, 351, 223, 664, 119], [223], [], [], [2, 351, 664, 119], [2, 351, 664, 119], [2, 351, 664, 119], [], []]
