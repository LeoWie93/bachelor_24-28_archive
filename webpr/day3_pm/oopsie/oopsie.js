// Todo:

// create a proper Player construction with
// state:
//   fallbackIndex = 0 // place to fall back on oopsie
//   progressIndex = 0 // place having been proceeding to
// and functions:
//   proceed(stride) // proceed so many places
//   fallback()      // "oopsie": go back to last start (fallback position)
//   turn()          // cash in your win, update fallback position for next turn
// 

// const Player = (() => {
//     function Player(name) {
//         this.name = name;
//         this.fallbackIndex = 0;
//         this.progressIndex = 0;
//     }
//
//     Player.prototype.getProgressIndex = function() {
//         return this.progressIndex;
//     };
//
//     Player.prototype.getFallbackIndex = function() {
//         return this.fallbackIndex;
//     };
//
//     Player.prototype.fallback = function() {
//         this.progressIndex = this.fallbackIndex;
//     }
//
//     Player.prototype.proceed = function(stride) {
//         this.progressIndex = this.progressIndex + stride;
//     }
//
//     Player.prototype.turn = function() {
//         this.fallbackIndex = this.progressIndex;
//     }
//
//     return Player;
// })();

const Player = name => {
    const name = name;
    let fallbackIndex = 0;
    let progressIndex = 0;
    return {
        turn: () => fallbackIndex = progressIndex,
        fallback: () => progressIndex = fallbackIndex,
        proceed: (stride) => progressIndex += stride,
        getName: () => name,
        getFallbackIndex: () => fallbackIndex,
        getProgressIndex: () => progressIndex,
    };
}

const display = () => {
    for (let i = 0; i < 100; i++) {
        const field = document.getElementById("FIELD-" + i);
        field.setAttribute("CLASS", "field");
    }

    const fallbackField = document.getElementById("FIELD-" + player.getFallbackIndex());
    fallbackField.classList.add("fallback");
    const progressField = document.getElementById("FIELD-" + player.getProgressIndex());
    progressField.classList.add("progress");
}

const start = () => {
    const fields = document.getElementById('fields');

    for (let i = 0; i < 100; i++) {
        const field = document.createElement("DIV");
        field.setAttribute("ID", "FIELD-" + i);
        field.textContent = " ";
        fields.appendChild(field);
    }
    display();
}

const dice = () => {
    const stride = Math.round(1 + Math.random() * 5);
    document.getElementById('dice').textContent = String(stride);
    if (stride === 3) {
        player.fallback();
    } else {
        player.proceed(stride);
    }
    display();
}

const turn = () => {
    player.turn();
    display();
}

const player = Player("One");

