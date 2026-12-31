import java.util.Scanner;

public class Diamond {

    public static void diamond_pattern(){
        System.out.print("enter the rows: ");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n-i; j++){
                System.out.print("  ");
            }
            for(int j = 0; j <= 1+2*n; j++){
                System.out.print("* ");
            }
            
            System.out.println();
        }
    } 

public static void main(String args[]){
    diamond_pattern();
}
    
}
