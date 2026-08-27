
/**
    * @typedef ResponseJson
    * @property { String } title
    */
fetch("https://jsonplaceholder.typicode.com/todos/1")
    .then(( /** @type { Response } */ res) => {
        return res.json();
    })
    .then(( /** @type { ResponseJson } */ jsonResponse) => {
        console.log(jsonResponse);
    })
    .catch(error => console.error(error))
    .finally(() => console.log("finall"));


const processEven = (/** @type { Number } */ i) => new Promise((resolve, reject) => {
    if (i % 2 === 0) {
        resolve(i);
    } else {
        reject(i);
    }
});

(async () => {
    await fetch("https://jsonplaceholder.typicode.com/todos/1")
        .then(( /** @type { Response } */ res) => {
            return res.json();
        })
        .then(( /** @type { ResponseJson } */ jsonResponse) => {
            console.log(jsonResponse);
        })
        .catch(error => console.error(error))
        .finally(() => console.log("finall"));

})()

