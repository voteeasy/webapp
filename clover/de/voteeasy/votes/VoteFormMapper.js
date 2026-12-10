var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":20,"id":1921,"methods":[{"el":18,"sc":5,"sl":10}],"name":"VoteFormMapper","sl":8}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_137":{"methods":[{"sl":10}],"name":"voteSuccessUseCase","pass":true,"statements":[{"sl":11},{"sl":15},{"sl":16},{"sl":17}]},"test_161":{"methods":[{"sl":10}],"name":"emptyListDuringConversion","pass":true,"statements":[{"sl":11},{"sl":15},{"sl":16},{"sl":17}]},"test_179":{"methods":[{"sl":10}],"name":"nullValuesAreSafe","pass":true,"statements":[{"sl":11},{"sl":12}]},"test_224":{"methods":[{"sl":10}],"name":"deactivationMustPreventAnAlreadyAuthenticatedParticipantFromVoting","pass":true,"statements":[{"sl":11},{"sl":15},{"sl":16},{"sl":17}]},"test_288":{"methods":[{"sl":10}],"name":"doVotePostWithFormErrors","pass":true,"statements":[{"sl":11},{"sl":15},{"sl":16},{"sl":17}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [224, 161, 288, 137, 179], [224, 161, 288, 137, 179], [179], [], [], [224, 161, 288, 137], [224, 161, 288, 137], [224, 161, 288, 137], [], [], []]
