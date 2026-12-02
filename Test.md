░▒▓    ~/Documents/Projet_JalistE4  on   main ▓▒░──────────────────────────────────────────────────────────────────────────────────░▒▓ took 4s   at 16:09:03  ▓▒░─╮
❯ cd "$(mktemp -d)" ─╯
~/.jdks/openjdk-27.0.1.1/bin/java -jar /home/Styxie/Documents/Projet_JalistE4/jalist/target/jalist.jar
==========================================
   JaList REPL v1.0 - List & String Shell 
   Commands: /help  |  Exit: /quit        
==========================================
>$a = empty_list
$a = ListValue{val=[]}
>$b = append $a "b" "a" "b"
$b = ListValue{val=[b, a, b]}
>len $b
$tmp0 = IntValue{val=3}
>concat $b ["x y"]
$tmp1 = ListValue{val=[b, a, b, x y]}
>sort $b
$tmp2 = ListValue{val=[a, b, b]}
>shuffle $b
$tmp3 = ListValue{val=[b, b, a]}
>repeat ["a", "b"] 2
$tmp4 = ListValue{val=[a, b, a, b]}
>swap $b 0 1
$tmp5 = ListValue{val=[a, b, b]}
>sub $b 0 2
$tmp6 = ListValue{val=[b, a]}
>rotate $b 1
$tmp7 = ListValue{val=[a, b, b]}
>find $b "a"
$tmp8 = IntValue{val=1}
>uniq $b
$tmp9 = ListValue{val=[b, a]}
>lcp ["a", "b"] ["a", "c"]
$tmp10 = IntValue{val=1}
>intersect ["b", "a", "c"] ["c", "b"]
$tmp11 = ListValue{val=[b, c]}
>append "a" "bc"
$tmp12 = StringValue{val='abc'}
>len "a=b"
$tmp13 = IntValue{val=3}
>concat "ab" "cd"
$tmp14 = StringValue{val='abcd'}
>sort "cba"
$tmp15 = StringValue{val='abc'}
>shuffle "abc"
$tmp16 = StringValue{val='acb'}
>repeat "ab" 2
$tmp17 = StringValue{val='abab'}
>swap "abc" 0 2
$tmp18 = StringValue{val='cba'}
>sub "abcd" 1 3
$tmp19 = StringValue{val='bc'}
>rotate "abc" 1
$tmp20 = StringValue{val='bca'}
>find "bonjour" "jour"
$tmp21 = IntValue{val=3}
>uniq "ababa"
$tmp22 = StringValue{val='ab'}
>lcp "chat" "chien"
$tmp23 = IntValue{val=2}
>intersect "cab" "bc"
$tmp24 = StringValue{val='cb'}
>/help
/save : saves all variables to a file
/quit : Quit REPL terminal
/vars : displays all local variables
/help : displays available commands and metacommands
/load : replaces the current variables with the saved variables
sub extracts elements from start up to end (excluded)
rotate shifts elements to the left
intersect keeps shared elements in the first argument's order
swap exchanges two elements
empty_list creates a new empty list
concat joins lists or strings in order
sort puts the elements in Unicode order
len returns the number of elements of a list (or characters of a string)
find returns the first matching index, or -1
repeat repeats a list or string
uniq removes duplicates and keeps the first occurrence
lcp returns the length of the longest common prefix
shuffle puts the elements in random order
append adds strings to a list or string
>/help sort
sort puts the elements in Unicode order
Usage: sort <list or string>
>$test = append [] "avant"   
$test = ListValue{val=[avant]}
>/save test-jalist.properties
>$test = append [] "après"
$test = ListValue{val=[après]}
>/vars
$test = ListValue{val=[après]}
$tmp4 = ListValue{val=[a, b, a, b]}
$tmp12 = StringValue{val='abc'}
$tmp3 = ListValue{val=[b, b, a]}
$tmp13 = IntValue{val=3}
$tmp6 = ListValue{val=[b, a]}
$tmp14 = StringValue{val='abcd'}
$tmp5 = ListValue{val=[a, b, b]}
$tmp15 = StringValue{val='abc'}
$tmp8 = IntValue{val=1}
$tmp7 = ListValue{val=[a, b, b]}
$tmp10 = IntValue{val=1}
$tmp9 = ListValue{val=[b, a]}
$tmp11 = ListValue{val=[b, c]}
$tmp16 = StringValue{val='acb'}
$tmp17 = StringValue{val='abab'}
$tmp18 = StringValue{val='cba'}
$tmp19 = StringValue{val='bc'}
$tmp0 = IntValue{val=3}
$tmp2 = ListValue{val=[a, b, b]}
$tmp1 = ListValue{val=[b, a, b, x y]}
$tmp23 = IntValue{val=2}
$tmp24 = StringValue{val='cb'}
$tmp20 = StringValue{val='bca'}
$tmp21 = IntValue{val=3}
$tmp22 = StringValue{val='ab'}
$a = ListValue{val=[]}
$b = ListValue{val=[b, a, b]}
>/load test-jalist.properties
>/vars
$test = ListValue{val=[avant]}
$tmp4 = ListValue{val=[a, b, a, b]}
$tmp12 = StringValue{val='abc'}
$tmp3 = ListValue{val=[b, b, a]}
$tmp13 = IntValue{val=3}
$tmp6 = ListValue{val=[b, a]}
$tmp14 = StringValue{val='abcd'}
$tmp5 = ListValue{val=[a, b, b]}
$tmp15 = StringValue{val='abc'}
$tmp8 = IntValue{val=1}
$tmp7 = ListValue{val=[a, b, b]}
$tmp10 = IntValue{val=1}
$tmp9 = ListValue{val=[b, a]}
$tmp11 = ListValue{val=[b, c]}
$tmp16 = StringValue{val='acb'}
$tmp17 = StringValue{val='abab'}
$tmp18 = StringValue{val='cba'}
$tmp19 = StringValue{val='bc'}
$tmp0 = IntValue{val=3}
$tmp2 = ListValue{val=[a, b, b]}
$tmp1 = ListValue{val=[b, a, b, x y]}
$tmp23 = IntValue{val=2}
$tmp24 = StringValue{val='cb'}
$tmp20 = StringValue{val='bca'}
$tmp21 = IntValue{val=3}
$tmp22 = StringValue{val='ab'}
$a = ListValue{val=[]}
$b = ListValue{val=[b, a, b]}
>len $inconnue
Error: Unknown variable $inconnue
>swap ["a"] 0 3
Error: swap indices are out of range
>repeat "ab" -1
Error: repeat count must be non-negative
>concat [] "abc"
Error: Expected arguments of the same type
>/load absent.properties
Error: /load: /tmp/tmp.sRS6Gc9vNR/absent.properties
>len "ok"
$tmp25 = IntValue{val=2}
>/quit
