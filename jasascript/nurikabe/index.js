import { GameState, Stage } from "./game.js";
import { BoardEasy, BoardMedium, BoardHard, BoardChallenging } from "./boards.js";
import { renderBoard, renderLeaderboard, renderSavedStates } from "./render.js";
import { FieldState } from "./field.js";

const game = new GameState();
let isMouseDown = false;
let newState;
let timer;

const leaderboardButton = document.querySelector("#leaderboard-button");
const rulesButton = document.querySelector("#rules-button");
const loadButton = document.querySelector("#load-button");
const leaderboard = document.querySelector("#leaderboard");
const leaderboardSelect = document.querySelector("#leaderboard-select");
const leaderboardText = document.querySelector("#leaderboard-content");
const rules = document.querySelector("#rules");
const loadWindow = document.querySelector("#load-window");

const nameInput = document.querySelector("#name-input");
const difficultySelect = document.querySelector("#difficulty-select");
const newGameButton = document.querySelector("#new-game-button");

const playerNameText = document.querySelector("#player-name");
const puzzleNameText = document.querySelector("#puzzle-name");
const difficultyText = document.querySelector("#difficulty");
const timeText = document.querySelector("#time");
const saveButton = document.querySelector("#save-button");
const menuButton = document.querySelector("#menu-button");
const victoryText = document.querySelector("#status");

const boardTable = document.querySelector("#board");
const menuDiv = document.querySelector("#menu");
const gameDiv = document.querySelector("#game");
const gameMenuDiv = document.querySelector("#game-menu");

// utility functions
function tick() {
    game.time++;
    timeText.innerHTML = displayTime();
}

function displayTime() {
    const seconds = game.time % 60;
    const minutes = Math.floor(game.time / 60);
    const hours = Math.floor(game.time / 3600);
    const secondDisplay = seconds >= 10 ? seconds : `0${seconds}`;
    const minuteDisplay = minutes > 10 ? `${minutes}:` : `0${minutes}:`
    const hourDisplay = hours > 0 ? `${hours}:` : "";
    return `${hourDisplay}${minuteDisplay}${secondDisplay}`;
}

function selectInitialBoard(puzzleName) {
    switch (puzzleName) {
        case "Puzzle 1":
            makeInitialBoard(6,6,BoardEasy);
            break;
        case "Puzzle 2":
            makeInitialBoard(8,8,BoardMedium);
            break;
        case "Puzzle 3":
            makeInitialBoard(10,10,BoardHard);
            break;
        case "Puzzle 4":
            makeInitialBoard(12,12,BoardChallenging);
            break;
    }
}

function makeInitialBoard(rows, cols, houses) {
    const startingBoard = GameState.generateNewBoard(rows, cols, houses);
    game.init(rows, cols, startingBoard);
}

function victory() {
    clearInterval(timer);
    isMouseDown = false;
    gameMenuDiv.classList.add("hidden");
    menuDiv.classList.remove("hidden");
    victoryText.innerHTML = `Congratulations! You have finished the puzzle with a time of ${displayTime()}!`
    
    let savedSolves = JSON.parse(localStorage.getItem('savedSolves'));
    if (savedSolves === null) savedSolves = [];
    savedSolves.push(game);
    localStorage.setItem('savedSolves', JSON.stringify(savedSolves));
}

// menu event handlers
function onLeaderboardButtonClick(e) {
    rules.open = false;
    loadWindow.open = false;
    leaderboard.open = !leaderboard.open;
    const savedSolves = JSON.parse(localStorage.getItem('savedSolves'));
    leaderboardText.innerHTML = renderLeaderboard(savedSolves, leaderboardSelect.value);

    function onLeaderboardSelect(e) {
        console.log(savedSolves);
        console.log(savedSolves[0].puzzleData.puzzleName === leaderboardSelect.value);
        leaderboardText.innerHTML = renderLeaderboard(savedSolves, leaderboardSelect.value);
    }
    leaderboardSelect.addEventListener("change", onLeaderboardSelect);
}
leaderboardButton.addEventListener("click", onLeaderboardButtonClick);

function onRulesButtonClick(e) {
    leaderboard.open = false;
    loadWindow.open = false;
    rules.open = !rules.open;
}
rulesButton.addEventListener("click", onRulesButtonClick);

function onLoadButtonClick(e) {
    rules.open = false;
    leaderboard.open = false;
    loadWindow.open = !loadWindow.open;
    let savedStates = JSON.parse(localStorage.getItem('savedStates'));
    if (savedStates === null) savedStates = [];
    loadWindow.innerHTML = renderSavedStates(savedStates);

    function loadGame(e) {
        if (!e.target.matches("button")) return;

        const loadedGame = savedStates.find(game => game.saveID === parseInt(e.target.name));
        game.init(loadedGame.rows, loadedGame.cols, loadedGame.board, loadedGame.time, loadedGame.puzzleData);
        console.log(game);

        playerNameText.innerHTML = game.puzzleData.name;
        puzzleNameText.innerHTML = game.puzzleData.puzzleName;
        difficultyText.innerHTML = game.puzzleData.difficulty;
        victoryText.innerHTML = "";
        boardTable.innerHTML = renderBoard(game);

        timeText.innerHTML = displayTime();
        loadWindow.open = false;
        menuDiv.classList.add("hidden");
        gameDiv.classList.remove("hidden");
        gameMenuDiv.classList.remove("hidden");
        timer = setInterval(tick, 1000);
    }
    loadWindow.addEventListener("click", loadGame);
}
loadButton.addEventListener("click", onLoadButtonClick);

function onNewGameClick(e) {
    playerNameText.innerHTML = nameInput.value;
    puzzleNameText.innerHTML = difficultySelect.value;
    difficultyText.innerHTML = difficultySelect.selectedOptions[0].innerHTML;
    victoryText.innerHTML = "";

    selectInitialBoard(difficultySelect.value);
    boardTable.innerHTML = renderBoard(game);

    game.puzzleData.name = nameInput.value;
    game.puzzleData.puzzleName = difficultySelect.value;
    game.puzzleData.difficulty = difficultySelect.selectedOptions[0].innerHTML;
    
    timeText.innerHTML = displayTime();
    rules.open = false;
    leaderboard.open = false;
    loadWindow.open = false;
    menuDiv.classList.add("hidden");
    gameDiv.classList.remove("hidden");
    gameMenuDiv.classList.remove("hidden");
    timer = setInterval(tick, 1000);
}
newGameButton.addEventListener("click", onNewGameClick);

// game menu event handlers
function onMenuClick(e) {
    gameDiv.classList.add("hidden");
    menuDiv.classList.remove("hidden");
    clearInterval(timer);
    game.stage = Stage.NOT_PLAYING;
}
menuButton.addEventListener("click", onMenuClick);

function onSaveButtonClick(e) {
    let savedStates = JSON.parse(localStorage.getItem('savedStates'));
    if (savedStates === null) savedStates = [];
    if (savedStates.length === 0) game.saveID = 1;
    else game.saveID = savedStates[savedStates.length - 1].saveID + 1;
    savedStates.push(game);
    localStorage.setItem('savedStates', JSON.stringify(savedStates));

    gameDiv.classList.add("hidden");
    menuDiv.classList.remove("hidden");
    clearInterval(timer);
    game.stage = Stage.NOT_PLAYING;
}
saveButton.addEventListener("click", onSaveButtonClick);

// game event handlers
function leftMouseDown(x,y) {
    newState = game.board[x][y].state === FieldState.WALLED ? FieldState.EMPTY : FieldState.WALLED;
    game.toggleState(x,y,newState);
    game.checkForErrors();
    boardTable.innerHTML = renderBoard(game);
    if (game.stage === Stage.SOLVED) victory();
}
function rightMouseDown(x,y) {
    newState = game.board[x][y].state === FieldState.MARKED ? FieldState.EMPTY : FieldState.MARKED;
    game.toggleState(x,y,newState);
    game.checkForErrors();
    boardTable.innerHTML = renderBoard(game);
    if (game.stage === Stage.SOLVED) victory();
}
function onMouseDown(e) {
    if (!e.target.matches("td")) return;
    if (game.stage !== Stage.PLAYING) return;

    const td = e.target;
    const tr = td.parentNode;
    const y = td.cellIndex;
    const x = tr.rowIndex;
    if (game.board[x][y].hasHouse) return;

    isMouseDown = true;
    if (e.button === 0) leftMouseDown(x,y);
    if (e.button === 2) rightMouseDown(x,y);    
}
boardTable.addEventListener("mousedown", onMouseDown);

function onCellEnter(e) {
    if (!isMouseDown) return;
    if (!e.target.matches("td")) return;
    if (game.stage !== Stage.PLAYING) return;

    const td = e.target;
    const tr = td.parentNode;
    const y = td.cellIndex;
    const x = tr.rowIndex;
    if (game.board[x][y].hasHouse) return;

    game.toggleState(x,y,newState);
    game.checkForErrors();
    boardTable.innerHTML = renderBoard(game);
    if (game.stage === Stage.SOLVED) victory();
}
boardTable.addEventListener("mouseover", onCellEnter);

document.addEventListener("mouseup", (e) => {
    if (game.stage !== Stage.PLAYING) return;
    isMouseDown = e.buttons > 0;
});
document.addEventListener("contextmenu", (e) => e.preventDefault());

// manual testing
