export const FieldState = {
    EMPTY: 1,
    WALLED: 2,
    MARKED: 4
};

export class Field {
    coordX = -1;
    coordY = -1;
    state = FieldState.EMPTY;
    estateSize = 0;
    hasHouse = false;
    hasError = false;
    checked = false;
}