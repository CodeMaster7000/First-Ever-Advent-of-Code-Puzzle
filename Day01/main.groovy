s=new File('input.in').text.trim()
println"Part 1 solution: ${s.count('(')-s.count(')')}" // Final floor
f=0
println"Part 2 solution: ${s.findIndexOf{(f+=it=='('?1:-1)==-1}+1}" //First basement position
