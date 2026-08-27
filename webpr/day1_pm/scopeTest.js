const test = x => document.writeln(String(x));

const x = 0;
function foo() {
    const x = 1;
    document.writeln(String(x));
}
foo();
document.writeln(String(x));

const id = x => x;
const Konst = x => y => x
//const Kite = x => y => y
//const Kite = x => y => id(y)
//const Kite = x => id
// Konst (id) (y) => x
const Kite = Konst(id);

test(id(id) === id);
test(Konst(id)(undefined) === id);
test(Kite(undefined)(id) === id);
test(Kite(undefined)(2) === 2);

