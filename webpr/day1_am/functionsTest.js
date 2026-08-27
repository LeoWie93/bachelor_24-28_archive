
/** @param {Boolean} expr */
function report(expr) {
    document.writeln(String(expr));
}

report(1 === 1);

function fun1() { return 1; }

report(fun1() === 1);
report(fun1(42) === 1);

function fun2() { return 1; }
function fun2(arg) { return arg; }

report(fun2() !== 1);
report(fun2() === undefined);
report(fun2(42) === 42);

function noReturn() { 1; }
const noReturn2 = () => { 1; };
const noReturn3 = () => 1;

document.writeln(noReturn() !== 1);
document.writeln(noReturn2() !== 1);
document.writeln(noReturn3() === 1);

const myfun = fun1;
const funs = [null, undefined, fun1, fun2];

document.writeln(myfun() === 1);
document.writeln(funs[2]() === 1);

function doit(whatToDo) {
    return function bla(arg) { return whatToDo(arg); }
}

//const doit = whatToDo => arg => whatToDo(arg);

document.writeln(doit(fun2)(10) === 10);
document.writeln(doit(fun1)(10) === 1);

// Currying variant => haskell like
const doit2 = a => b => a(b);

document.writeln(doit2(fun1)(10) === 1);

const doFun2 = doit2(fun1);

document.writeln(doFun2(10) === 1);
document.writeln(doFun2() === 1);

