import java.util.Scanner;

public class Solid_rhombus {

    public static void pattern_solid_rhombus(){
        System.out.print("enter the number of rows: ");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n-i; j++){
                System.out.print("  ");
            }
            for(int j = 1; j <= n; j++){
                System.out.print("* ");
            }
            for(int j = 1; j <= n-1; j++){
                System.out.print("  ");
            }
            System.out.println();
        }
    }
    

        public static void main(String args []){
            pattern_solid_rhombus();
        }
}
