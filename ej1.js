let a =2
let b =4
let c=6
function mayorMenor(a,b,c){
    let mayor =a
    let menor =a
    if (b>mayor) mayor=b
    if (c>mayor) mayor=c
    if (b <menor) menor=b
    if(c <menor) menor =c
    return "El mas pequeño es " + menor +  "El mas grande es " + mayor
}
console.log(mayorMenor(a,b,c))