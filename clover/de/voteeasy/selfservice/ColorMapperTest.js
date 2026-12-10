var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":43,"id":3798,"methods":[{"el":15,"sc":5,"sl":12},{"el":20,"sc":5,"sl":17},{"el":26,"sc":5,"sl":22},{"el":35,"sc":5,"sl":28},{"el":41,"sc":5,"sl":37}],"name":"ColorMapperTest","sl":10}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_433":{"methods":[{"sl":28}],"name":"stringColorMatches","pass":true,"statements":[{"sl":30},{"sl":31},{"sl":32},{"sl":33},{"sl":34}]},"test_459":{"methods":[{"sl":37}],"name":"rgbColorMatches","pass":true,"statements":[{"sl":39},{"sl":40}]},"test_534":{"methods":[{"sl":12}],"name":"getInkColorDefault","pass":true,"statements":[{"sl":14}]},"test_551":{"methods":[{"sl":22}],"name":"invalidColorCodeReturnsFallback","pass":true,"statements":[{"sl":24},{"sl":25}]},"test_669":{"methods":[{"sl":17}],"name":"getPaperColorDefault","pass":true,"statements":[{"sl":19}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [534], [], [534], [], [], [669], [], [669], [], [], [551], [], [551], [551], [], [], [433], [], [433], [433], [433], [433], [433], [], [], [459], [], [459], [459], [], [], []]
