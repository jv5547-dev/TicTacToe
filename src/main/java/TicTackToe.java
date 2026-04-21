import java.util.Random;
class  TicTackToe {
    static char[][] board = new char[3][3];
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;
    public static void main(String[] args){
        tossAndAssignSymbols();
        displayTossResult();

    }
    static void tossAndAssignSymbols() {
        Random ob = new Random();
        int toss = ob.nextInt(2);
        if (toss == 0) {
            humanSymbol = 'X';
            computerSymbol = 'O';
            isHumanTurn = true;
        } else {
            humanSymbol = 'O';
            computerSymbol = 'X';
            isHumanTurn = false;
        }

    }
    static void displayTossResult(){
        System.out.println("--------------------------------");
        System.out.println("HUMAN: " + humanSymbol
        + "\nCOMPUTER: " + computerSymbol
        );
    if(isHumanTurn==true){
        System.out.println("PLAYER 1 : HUMAN\nPLAYER 2 : COMPUTER");
    }
    else {
        System.out.println("PLAYER 1 : COMPUTER\nPLAYER 2 : HUMAN");
    }
    }
}