const id = x => x;
const konst = x => y => x;
const snd = konst(id);
const T = konst;
const F = snd;

//const and = first => second => first(second(T)(F))(second(F)(F))
//const and = first => second => first(second)(F)
const and = a => b => a(b)(a);

const or = a => b => a(a)(b);
const flip = f => a => b => f(b)(a);
const not = a => a(F)(T);
const beq = a => b => a(b)(not(b));

const firstname = konst;
const lastname = snd;
const Pair = a => b => f => f(a)(b);

const Left = value => lh => rh => lh(value)
const Right = value => lh => rh => rh(value)
//const either = e => lh => rh => e(lh)(rh);
const either = id;

//TODO implement Maybe
const Nothing = Left();
const Just = Right;
const maybe = either;

// ----- special -----

const Tuple = n => [
    parmStore(n + 1)([])(parms => parms.reduce((accu, it) => accu(it), parms.pop())), // ctor
    ...Array.from({ length: n }, (it, idx) => iOfN(n)(idx)())                    // selectors
];

const iOfN = n => i => value => // from n curried params, take argument at position i,
    n === 0
        ? value
        : x => iOfN(n - 1)(i - 1)(i === 0 ? x : value);


const parmStore = n => args => onDone =>  // n args to come
    n === 0
        ? onDone(args)
        : arg => parmStore(n - 1)([...args, arg])(onDone); // store parms in array

const Choice = n => [
    ...Array.from({ length: n }, (it, idx) => parmStore(n + 1)([])(parms => parms[idx + 1](parms[0]))), // ctors
    id
];




