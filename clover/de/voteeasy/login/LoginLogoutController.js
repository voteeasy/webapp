var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":22,"id":625,"methods":[{"el":16,"sc":5,"sl":12},{"el":21,"sc":5,"sl":18}],"name":"LoginLogoutController","sl":11}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_135":{"methods":[{"sl":18}],"name":"loginMessagesWithoutLanguageParameterDefaultToGerman","pass":true,"statements":[{"sl":20}]},"test_250":{"methods":[{"sl":12}],"name":"welcomeViewsResolveFromAJarRatherThanAnExplodedSourceDirectory","pass":true,"statements":[{"sl":15}]},"test_4":{"methods":[{"sl":18}],"name":"loginWorksWithoutAuthentication","pass":true,"statements":[{"sl":20}]},"test_470":{"methods":[{"sl":12}],"name":"welcomePage","pass":true,"statements":[{"sl":15}]},"test_503":{"methods":[{"sl":18}],"name":"loginCanStillBeSelectedInEnglish","pass":true,"statements":[{"sl":20}]},"test_69":{"methods":[{"sl":18}],"name":"loginAfterSecurityRedirectDefaultsToGerman","pass":true,"statements":[{"sl":20}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [250, 470], [], [], [250, 470], [], [], [503, 4, 69, 135], [], [503, 4, 69, 135], [], []]
