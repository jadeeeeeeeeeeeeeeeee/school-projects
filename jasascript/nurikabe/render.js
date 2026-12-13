import { FieldState } from "./field.js";

let saveno;

export function renderBoard(state) {
    return renderTable(state.board);
}

function renderTable(board) {
    return `<table>${board.map(renderRow).join("")}</table>`;
}

function renderRow(row) {
    return `<tr>${row.map(renderField).join("")}</tr>`;
}

function renderField(field) {
    if (field.state === FieldState.EMPTY) {
        return `<td ${field.hasError ? "class=\"error\"" : ""}>${field.hasHouse ? field.estateSize : ""}</td>`;
    } else {
        return `<td ${field.state === FieldState.WALLED 
                ? `class=\"wall${field.hasError ? " error" : ""}\">` 
                : `${field.hasError ? "class=\"error\"" : ""}>•`}
            </td>`;
    }
}

export function renderSavedStates(savedStates) {
    return `<p id="#load-header"><strong>Your saved states:</strong></p>
        ${savedStates.map(renderSave).join("")}
    `;
}

function renderSave(save) {
    const seconds = save.time % 60;
    const minutes = Math.floor(save.time / 60);
    const hours = Math.floor(save.time / 3600);
    const secondDisplay = seconds >= 10 ? seconds : `0${seconds}`;
    const minuteDisplay = minutes > 10 ? `${minutes}:` : `0${minutes}:`
    const hourDisplay = hours > 0 ? `${hours}:` : "";
    const timeDisplay = `${hourDisplay}${minuteDisplay}${secondDisplay}`;

    return `<br><div>
        <p><strong>Name: </strong>${save.puzzleData.name}</p>
        <p><strong>Puzzle: </strong>${save.puzzleData.puzzleName}</p>
        <p><strong>Difficulty: </strong>${save.puzzleData.difficulty}</p>
        <p><strong>Time: </strong>${timeDisplay}</p>
        <button name=\"${save.saveID}\">Load</button>
    </div>`;
}

export function renderLeaderboard(savedSolves, puzzleName) {
    let placement = 1;
    const solvesToDisplay = [];
    for (const solve of savedSolves) {
        if (solve.puzzleData.puzzleName === puzzleName) solvesToDisplay.push(solve);
    }
    solvesToDisplay.sort((a,b) => a.time - b.time);
    return `<p><strong>Leaderboard (${puzzleName})</strong></p>
        ${solvesToDisplay.map(solve => renderPlacement(solve, placement++)).join("")}
    `;
}

function renderPlacement(solve, placement) {
    const seconds = solve.time % 60;
    const minutes = Math.floor(solve.time / 60);
    const hours = Math.floor(solve.time / 3600);
    const secondDisplay = seconds >= 10 ? seconds : `0${seconds}`;
    const minuteDisplay = minutes > 10 ? `${minutes}:` : `0${minutes}:`
    const hourDisplay = hours > 0 ? `${hours}:` : "";
    const timeDisplay = `${hourDisplay}${minuteDisplay}${secondDisplay}`;

    return `<p><strong>${placement}</strong>.  ${solve.puzzleData.name} (${timeDisplay})</p>`
}