


//Is semanticly similar to the "for" loop
const repeat = (startVal, whileFn, incFn) => ({
    [Symbol.iterator]: () => ({
        next: () => ({ value: startVal = incFn(startVal), done: !whileFn(startVal) })
    })
});

// for (const x of repeat(1, it => it < 42, it => it + 1)) {
//     console.log(x);
// }


// Iter function
const inc = it => it + 1;
const forever = _it => true;

const iter = (startVal, whileFn = forever, incFn = inc) => ({
    [Symbol.iterator]: () => ({
        next: () => ({ value: startVal = incFn(startVal), done: !whileFn(startVal) })
    })
});

//Iterator.from(iter(1, it => it < 42, it => it + 1)).forEach(console.log);


Iterator.from(iter(1))
    .drop(10)
    .filter(it => it % 3 === 0)
    .take(10)
    .forEach((elm, idx) => console.log(elm));

// for (const x of iter(1, it => it < 42, it => it + 1)) {
//     console.log(x);
// }



const collect = n => oddNumbers => {
    let i = 0;
    let sum = 0;
    for (const x of oddNumbers) {
        sum += x;
        i++;
        if (i >= n) return sum;
    }
};
