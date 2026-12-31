import java.util.Scanner;

public class Hollow_rhombus {

    public static void pattern_hollow_rhombus(){
        System.out.print("enter the number of rows: ");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        for(int i = i; i <= n; i++){
        for(int j = 1; j <= n-1; j++){
            System.out.print("  ");
        }
        
        }
    }
    
public static void main(String args[]){
    pattern_hollow_rhombus();
}
}
