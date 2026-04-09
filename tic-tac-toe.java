

import java.util.Scanner;



public class tic_tac_toe{
    // do your own personal input validation here.
    public static void main(String[] args){
        // declare and initialize board array.
        char[][] board = new char[3][3];
        // for loop to initialize the board
        for(int row = 0; row < board.length; row++) {
            // inner loop for column, row changes after 
            for(int col = 0; col < board[row].length; col++){
                // initialize the board
                board[row][col] = ' ';
            }
        }
        char player = 'X';
        boolean gameover = false;
        Scanner scanner = new Scanner(System.in);
        while(!gameover){
            printboard(board);
            // ask player to input the rows and columns
            System.out.println("player " + player + " enter");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            if (board[row][col] == ' '){
                board[row][col] = player;
                // declare what makes the game over
                gameover = havewon(board, player);
                if(gameover){
                    System.out.println("player " + player + " has won");
                }
                else{
                if (player == 'X'){
                    player = 'O';
                }
                else{
                    player = 'X';
                }
                /*else{
                    System.out.println("Invalid move");*/
                }
            }
            // When the space is already filled up
            else{
                    System.out.println("Invalid move"); 
            }
        }      
    }
    // write the function to print the board    
    // a for loop to loop through the board
        public static void printboard(char[][] board) {
            for(int row = 0; row < board.length; row++){
                for (int col = 0; col < board[row].length; col++){
                    System.out.print(board[row][col] + " | ");
                }
                System.out.println();   
            }
           // System.out.println();   
            }
    // write function to check for a winner
    public static boolean havewon(char[][] board, char player){
        // use a for loop to check all the rows
        for(int row = 0; row < board.length; row++){
                if(board[row][0] == player && board[row][1] == player && board[row][2] == player){
                    return true;
                }
        }
        // check for the column
        for(int col = 0; col < board.length; col++){
            if(board[0][col] == player && board[1][col] == player && board[2][col] == player){
                    return true;
                }      
        }
        // check for the diagonal
         if(board[0][0] == player && board[1][1] == player && board[2][2] == player){
                    return true;
                }
        // check for the second diagonal
        if(board[0][2] == player && board[1][1] == player && board[2][0] == player){
                    return true;
                }
    return false;
    }
}
