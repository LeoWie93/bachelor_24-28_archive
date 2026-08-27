/**
* @type { (arg:number | string) => number | string}
*/
const foo = arg => {
    if (typeof arg === 'string') {
        return arg + "1";
    }

    return (arg + 1);
};

//document.writeln(String(foo(null)));
document.writeln(String(foo(41)));
document.writeln(String(foo("41")));

/**
    * @typedef PersonType
    * @property { String } firstname
    * @property { Boolean } tennis
    */


/**
    * @pure
    * @param { String } firstname
    * @param { Boolean } tennis
    * @return { PersonType }
    */
const MKPerson = (firstname, tennis) => {
    return { firstname: firstname, tennis: tennis };
}

/** @type { PersonType } */
const person = MKPerson("Roger", true);




