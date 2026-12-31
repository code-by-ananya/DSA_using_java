import java.util.Scanner;

public class Hollow_rectangle{

    public static void hollow_rect(){
        System.out.print("enter the number of rows: ");
        Scanner input = new Scanner(System.in);
        int rows = input.nextInt();

        System.out.print("enter the number of rows: ");
        Scanner scann = new Scanner(System.in);
        int cols = scann.nextInt();

        for(int i = 1; i <= rows; i++){
            for(int j = 1; j <= cols; j++){
                if(i == 1 || i == rows || j == 1 || j == cols){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        hollow_rect();
    }
}    
