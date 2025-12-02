import java.util.Scanner;
public class TicTacToe{
public static void main(String[] args){
    Scanner in = new Scanner(System.in);
    String[][] grid = new String [3][3];
    boolean contd = true;
    while(contd){
        while(hasEmpty(grid)&& !hasWon(grid)){ 
        displayGrid(grid);
        ScannerInput(grid);
        if(hasWon(grid)) break;
    }
    displayGrid(grid);
    if(hasWon(grid)){
        System.out.println("YOU WON!");
        
    }
    System.out.println("Play agian? Y/N");
    String str = in.nextLine();
    
    
        while(!(str.equals("Y")) && !(str.equals("N"))){
        System.out.println("Plase enter Y or N");
        str = in.nextLine(); 
    }
    
    if(str.equals("Y")){
        for(int row = 0; row<grid.length; row++){
            for(int col = 0; col< grid[row].length;col++){
               grid[row][col] = null; 
            }
        }
        }
    
        else if(str.equals("N")){
        contd = false; 
        }
}
    
       
}
public static void displayGrid(String[][] arr){
    for (int row = 0; row < arr.length; row++){
        for(int col = 0; col < arr[row].length; col++){
            
            if (arr[row][col] == null) {
                System.out.print("[ ] ");
            } else {
                System.out.print("[" + arr[row][col] + "] ");
            }
        }
        System.out.println();
    }
    System.out.println();
}
public static void ScannerInput(String[][] arr){
    Scanner in = new Scanner(System.in);
    System.out.println("X, make your move(row, column): ");
    String ansX = in.nextLine();
    int rowX = Integer.parseInt(ansX.substring(0,1));
    int columnX = Integer.parseInt(ansX.substring(ansX.length()-1));
    
    while(arr[rowX][columnX] != null){
        System.out.println("This spot is filled. Please enter another coordinate:");
        ansX = in.nextLine();
        rowX = Integer.parseInt(ansX.substring(0,1));
        columnX = Integer.parseInt(ansX.substring(ansX.length()-1));
        
    }
    arr[rowX][columnX] = "X";
    displayGrid(arr);

    System.out.println("O, make your move(row, column): ");
    String ansO = in.nextLine();
    int rowO = Integer.parseInt(ansO.substring(0,1));
    int columnO = Integer.parseInt(ansO.substring(ansO.length()-1));
    
    while(arr[rowO][columnO] != null){
        System.out.println("This spot is filled. Please enter another coordinate:");
        ansO = in.nextLine();
        rowO = Integer.parseInt(ansO.substring(0,1));
        columnO = Integer.parseInt(ansO.substring(ansO.length()-1));
    }
    arr[rowO][columnO] = "O";
    displayGrid(arr);
    
    
    

    
    
}
public static boolean hasEmpty(String[][] arr) {
    for (int row = 0; row < arr.length; row++) {
        for (int col = 0; col < arr[row].length; col++) {
            if (arr[row][col] == null) {
                return true;   
            }
        }
    }
    return false;
}

public static boolean hasWon(String[][] arr){
    for(int i = 0; i<arr.length;i++){
       if(arr[i][0] != null && arr[i][1] != null && arr[i][2] != null){
           if(arr[i][0].equals(arr[i][1]) && arr[i][1].equals(arr[i][2])) return true;
       }
       if(arr[0][i] != null && arr[1][i] != null && arr[2][i] != null){
           if(arr[0][i].equals(arr[1][i])&& arr[1][i].equals(arr[2][i])) return true;
       }
    }
    if(arr[0][0] != null && arr[1][1] != null && arr[2][2] != null){
       if(arr[0][0].equals(arr[1][1])&& arr[1][1].equals(arr[2][2])) return true; 
    }
    if(arr[0][2] != null && arr[1][1] != null && arr[2][0] != null){
        if (arr[0][2].equals(arr[1][1])&& arr[1][1].equals(arr[2][0])) return true;
         
     }
    
    
    return false;
    
}

    
}
