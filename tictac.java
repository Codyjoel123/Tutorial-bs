import java.util.Random;
import java.util.Scanner;

public class tictac{
    static char board[][] = {{'1','2','3'},
                             {'4','5','6'},
                             {'7','8','9'}};
    public static void main(String[] args)throws InterruptedException{
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();
        boolean start = rand.nextBoolean();
        char win = ' ';
        int moves = 0;
        System.out.println("TIC TAC TOE!");                   
        int choice, row, col;
        xo();
        // loop
        while(moves<9){
            if(start){
                System.out.println("User moves!");
                Thread.sleep(2000);
                System.out.print("Choose your X: ");
                choice = scan.nextInt();
                if(choice <= 9 && choice >0){
                    row = (choice-1)/3;
                    col = (choice-1)%3;
                    if(board[row][col] == 'X' || board[row][col] == 'O'){
                    System.out.println("Position is already taken");continue;}
                    board[row][col] = 'X';
                    moves++;
                    start = !start;
                }
                else{System.out.println("Enter an appropriate value between 1 and 9!"); continue;}
            }
            else{ 
                
                Thread.sleep(2000);
                choice = rand.nextInt(1,10);
                row = (choice-1)/3;
                col = (choice-1)%3;
                if(board[row][col] == 'X' || board[row][col] == 'O'){continue;}
                board[row][col] = 'O';
                System.out.println("Computer moves!");
                moves++;
                start = !start;
            }
            System.out.println();
            xo();
            if(moves>4){win = winner(); if(win != ' '){break;}}
        }
        if(win == 'X'){System.out.println("User has won the game!!!");}
        else if(win == 'O'){System.out.println("Loser over here lost to a computer :)");}
        else{System.out.println("Its a draw :/");}
        scan.close();
    }

    public static char winner(){
        for(int i=0;i<3;i++){if(board[i][0] == board[i][1] && board[i][1] == board[i][2]){
            return board[i][0];}}

        for(int i=0;i<3;i++){if(board[0][i] == board[1][i] && board[1][i] == board[2][i]){
            return board[0][i];}}

        if(board[0][0] == board[1][1] && board[1][1] == board[2][2]){
            return board[1][1];}
        if(board[0][2] == board[1][1] && board[1][1] == board[2][0]){
            return board[1][1];}
        
        return ' ';
    }

    public static void xo(){
        for(char[] row: board){
            for(char val: row){System.out.print(val + " ");}
            System.out.println();
        }
        System.out.println();
    }
}
