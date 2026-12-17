import java.util.Scanner;
public class GridBoard {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int row;
        
        int[][] arr = createBoard(3, 4, 2);
        do{
                System.out.println("Enter a row number");
                row = input.nextInt();
                if(row>2||row<0){
                    System.out.println("Invalid row!");
                }
        }while(row<0||row>2);
        
        setCell(arr, row, 1, 9);
        setCell(arr, 5, 1, 9);
        setCell(arr, 0, -1, 9);
        
        printBoard(arr);
        
        System.out.println("Total: " + sum(arr) + " -> " + describe(sum(arr)));
        System.out.println("Row " + row + " sum: " + sum(arr,row));
        System.out.println("Sign: " + sign(sum(arr)-30));
    }
    
    public static int[][] createBoard(int rows,int cols,int value){
        int[][] arr = new int[rows][cols];
        for(int i = 0;i<arr.length;i++){
            for(int j = 0;j<arr[0].length;j++){
                arr[i][j]=value;
            }
        }
        return arr;
    }
    
    public static void setCell(int[][] board,int row,int col,int value){
        if(row>=board.length||row<=-1||col>=board[0].length||col<=-1){
            System.out.println("Out of range!");
        }else{
            board[row][col] = value;
        }
    }
    
    public static int sum(int [][] board){
        int total = 0;
        for(int i = 0;i<board.length;i++){
            for(int j = 0;j<board[0].length;j++){
                total+=board[i][j];
            }
        }
        return  total;
    }
    
    public static int sum(int[][] board, int row){
        int totalRow=0;
        for(int i = 0;i<board[row].length;i++){
            totalRow+=board[row][i];
        }
        return totalRow;
    }
    
    public static void printBoard(int[][] board){
        for(int i = 0;i<board.length;i++){
            for(int j = 0;j<board[0].length;j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println(" ");
        }
    }
    public static String describe(int total){
        switch(total/10){
            case 0:
            case 1:
                return "LOW";
            case 2:
                return "MEDIUM";
            default:
                return "HIGH";
        }
    }
    public static String sign(int value){
        return value>0?"POSITIVE":(value==0?"ZERO":"NEGATIVE");
    }
    
}
