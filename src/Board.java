package src;
public class Board {

    private final char[][] grid;

    public Board() {
        grid = new char[3][3];
        // Подготовка игрового поля - ячейки нужно заполнить пустыми значениями
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = ' ';
            }
        }
    }


    public void displayBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(grid[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");

        }
    }

    public boolean isCellEmpty(int row, int col) {
        return grid[row][col] == ' ';
    }

    public void placeMark(int row, int col, char mark) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3) {
            grid[row][col] = mark;
        }
    }

    // Проверка, заполнено ли поле (для ничьей)
    public boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] == ' ') {
                    return false; // Нашли пустую ячейку, поле не заполнено
                }
            }
        }
        return true; // Пустых ячеек нет
    }

    public boolean checkWin(char mark) {
        // Проверка по строкам
        for (int i = 0; i < 3; i++) {
            if (grid[i][0] == mark && grid[i][1] == mark && grid[i][2] == mark) {
                return true;
            }
        }
        // Проверка по столбцам
        for (int j = 0; j < 3; j++) {
            if (grid[0][j] == mark && grid[1][j] == mark && grid[2][j] == mark) {
                return true;
            }
        }
        // Проверка по диагоналям
        if (grid[0][0] == mark && grid[1][1] == mark && grid[2][2] == mark) {
            return true;
        }
        if (grid[0][2] == mark && grid[1][1] == mark && grid[2][0] == mark) {
            return true;
        }
        return false;
    }

}
