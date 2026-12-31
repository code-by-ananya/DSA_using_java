import java.util.Scanner;

public class Floyd_triangle {

    public static void floyd_pattern(){
        System.out.print("enter the number of rows: ");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int count = 1;

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(count + " ");
                count++;
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        floyd_pattern();
    }
    
}
