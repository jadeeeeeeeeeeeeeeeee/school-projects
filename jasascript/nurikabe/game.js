import { Field, FieldState } from "./field.js";

export const Stage = {
    NOT_PLAYING: 1,
    PLAYING: 2,
    SOLVED: 4
};

export class GameState {
    rows = 0;
    cols = 0;
    board = [];
    stage = Stage.PLAYING;
    time = 0;
    puzzleData = {};
    saveID = 0;

    init(rows, cols, board, time = 0, puzzleData = {}) {
        this.rows = rows;
        this.cols = cols;
        this.board = board;
        this.stage = Stage.PLAYING;
        this.time = time;
        this.puzzleData = puzzleData;
    }

    toggleState(x, y, newState) {
        this.board[x][y].state = newState;
    }

    static generateNewBoard(rows, cols, houses) {
        board = []
        for (let x = 0; x < rows; x++) {
            board[x] = [];
            for (let y = 0; y < cols; y++) {
                board[x][y] = new Field();
                board[x][y].coordX = x;
                board[x][y].coordY = y;
            }
        }
        for (const house of houses) {
            board[house[0]][house[1]].hasHouse = true;
            board[house[0]][house[1]].estateSize = house[2];
        }
        return board;
    }

    checkForErrors() {
        let hasError = false;
        // resetting all the errors
        for (const row of this.board) {
            for (const field of row) {
                field.hasError = false;
                field.checked = false;
            }
        }
        // checking if all houses' areas are correct
        for (const row of this.board) {
            for (const field of row) {
                if (field.hasHouse && !field.checked) hasError |= this.checkArea(field.coordX, field.coordY);
            }
        }
        // checking for 2x2 walled areas
        for (let x = 0; x < this.rows - 1; x++) {
            for (let y = 0; y < this.cols - 1; y++) {
                const checkedArea = [this.board[x][y], this.board[x+1][y], this.board[x][y+1], this.board[x+1][y+1]];
                if (checkedArea.every(field => field.state === FieldState.WALLED)) {
                    checkedArea.forEach(field => field.hasError = true);
                    hasError = true;
                }
            }
        }
        if (hasError) return;
        // checking if there are any empty tiles not belonging to a house
        for (const row of this.board) {
            for (const field of row) {
                if (!field.checked && field.state !== FieldState.WALLED) {
                    field.hasError = true;
                    hasError = true;
                }
            }
        }
        if (hasError) return;
        // checking if walls are interconnected
        for (const row of this.board) {
            let y = 0;
            while (y < this.cols && row[y].state !== FieldState.WALLED) {
                y++;
            }
            if (y < this.cols) {
                this.checkWalls(row[y]);
                break;
            }
        }
        for (const row of this.board) {
            for (const field of row) {
                if (field.state === FieldState.WALLED && !field.checked) hasError = true;
            }
        }
        if (hasError) {
            for (const row of this.board) {
                for (const field of row) {
                    if (field.state === FieldState.WALLED) field.hasError = true;
                }
            }
            return;
        }

        this.stage = Stage.SOLVED;
    }

    checkArea(x, y) {
        let hasMultipleHouses = false;
        const checkedFields = [];
        const requiredSize = this.board[x][y].estateSize;

        const queue = [];
        this.board[x][y].checked = true;
        this.checkFieldInArea(x-1,y,queue,hasMultipleHouses);
        this.checkFieldInArea(x+1,y,queue,hasMultipleHouses);
        this.checkFieldInArea(x,y-1,queue,hasMultipleHouses);
        this.checkFieldInArea(x,y+1,queue,hasMultipleHouses);
        checkedFields.push(this.board[x][y]);
        
        while (queue.length > 0) {
            const currentField = queue.shift();
            const X = currentField.coordX;
            const Y = currentField.coordY;
            this.checkFieldInArea(X-1,Y,queue,hasMultipleHouses);
            this.checkFieldInArea(X+1,Y,queue,hasMultipleHouses);
            this.checkFieldInArea(X,Y-1,queue,hasMultipleHouses);
            this.checkFieldInArea(X,Y+1,queue,hasMultipleHouses);

            if (this.board[X][Y].hasHouse) hasMultipleHouses = true;
            checkedFields.push(this.board[X][Y]);
        }

        if (!hasMultipleHouses && checkedFields.length !== requiredSize) {
            checkedFields.forEach(field => field.hasError = true);
        }
        return hasMultipleHouses || checkedFields.length !== requiredSize;
    }

    checkFieldInArea(x, y, queue) {
        if (this.board[x] && this.board[x][y] && !this.board[x][y].checked && this.board[x][y].state !== FieldState.WALLED) {
            queue.push(this.board[x][y]);
            this.board[x][y].checked = true;
        }
    }

    checkWalls(field) {
        const queue = [];
        let x = field.coordX;
        let y = field.coordY;
        this.checkIfPushable(x-1,y,queue);
        this.checkIfPushable(x+1,y,queue);
        this.checkIfPushable(x,y-1,queue);
        this.checkIfPushable(x,y+1,queue);

        while (queue.length > 0) {
            const currentField = queue.shift();
            x = currentField.coordX;
            y = currentField.coordY;
            this.checkIfPushable(x-1,y,queue);
            this.checkIfPushable(x+1,y,queue);
            this.checkIfPushable(x,y-1,queue);
            this.checkIfPushable(x,y+1,queue);
        }
    }

    checkIfPushable(x, y, queue) {
        if (this.board[x] && this.board[x][y] && !this.board[x][y].checked) {
            queue.push(this,board[x][y]);
            this.board[x][y].checked = true;
        }
    }
}