package TicTacToe;

import java.util.Scanner;

class TikTakToe {

    private static Scanner input = new Scanner(System.in);
    private static char[][] arr = new char[3][3];
    private static boolean round = true;
    // true - X
    // false - O

    private static int[][] checkArr = {
            {0,0}, {0,1}, {0,2},
            {1,0}, {1,1}, {1,2},
            {2,0}, {2,1}, {2,2}
    };

    /*
        1 - 0 0
        2 - 0 1
        3 - 0 2

        4 - 1 0
        5 - 1 1
        6 - 1 2

        7 - 2 0
        8 - 2 1
        9 - 2 2
    */

    public static void main(String[] args) {

        while (true) {

            boardPrint();
            getInputs();

            if (checkWin()) {
                boardPrint();

                if (!round) {
                    System.out.println("\nX is Win");
                } else {
                    System.out.println("\nO is Win");
                }
                break;
            }

            if (isBoardFull()) {
                boardPrint();
                System.out.println("\nGame is Draw");
                break;
            }
        }
    }

    private static void getInputs() {

        try {

            System.out.print("\nEnter your Input ex(1-9): ");
            byte inputNumb = input.nextByte();

            if (inputNumb < 1 || inputNumb > 9) {
                System.out.println("INVALID INPUT");
                getInputs();
            }else{
            validateInput(inputNumb);
            }

        } catch (Exception e) {

            System.out.println("Something went wrong....");
            input.nextLine();
        }
    }

    private static void validateInput(byte x) {

        int[] checkingArr = checkArr[x - 1];

        if (arr[checkingArr[0]][checkingArr[1]] == '\0') {

            if (round) {
                arr[checkingArr[0]][checkingArr[1]] = 'X';
                round = false;
            } else {
                arr[checkingArr[0]][checkingArr[1]] = 'O';
                round = true;
            }

        } else {
            System.out.println("Already added the piece");
        }
    }

    private static boolean checkWin() {

        // harahata
        for (int i = 0; i < 3; i++) {
            if (arr[i][0] != '\0' && arr[i][0] == arr[i][1] && arr[i][1] == arr[i][2]) {
                return true;
            }
        }

        // pahalata
        for (int i = 0; i < 3; i++) {
            if (arr[0][i] != '\0' && arr[0][i] == arr[1][i] && arr[1][i] == arr[2][i]) {
                return true;
            }
        }

        // X -> \
        if (arr[0][0] != '\0' && arr[0][0] == arr[1][1] && arr[1][1] == arr[2][2]) {
            return true;
        }

        // X -> /
        if (arr[0][2] != '\0' && arr[0][2] == arr[1][1] && arr[1][1] == arr[2][0]) {
            return true;
        }

        return false;
    }

    private static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (arr[i][j] == '\0') {
                    return false;
                }
            }
        }

        return true;
    }

    public static void boardPrint() {

        System.out.println(" ==========");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" | " + arr[i][j]);
            }
            System.out.println(" |");
        }

        System.out.println(" ==========");
    }
}