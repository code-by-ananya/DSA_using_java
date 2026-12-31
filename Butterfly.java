import java.util.Scanner;

public class Butterfly {

    public static void pattern_butterfly(){
        System.out.print("enter the number of rows: ");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

            for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++){
                System.out.print("* ");
            } 
            for (int j = 1; j <= 2 * (n - i); j++){
                System.out.print("  ");
            } 
            for (int j = 1; j <= i; j++) System.out.print("* ");{
                System.out.println();
            }
            
        }

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++){
                 System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        pattern_butterfly();
    }
    
}
