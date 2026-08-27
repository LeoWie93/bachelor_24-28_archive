
// todo: implement the times function

Number.prototype.times = function(callback) {
    // const res = [];
    // for (let i = 0; i < this; i++) {
    //     res.push(callback(i));
    // }
    //
    // return res;

    return Array.from({ length: this }).map((_el, idx) => callback(idx));
};

