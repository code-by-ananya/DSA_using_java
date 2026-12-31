import java.util.Scanner;
public class inverted_half_pyra {

    public static void inverted_pyramid(){
    System.out.print("enter the number of row: ");
    Scanner input = new Scanner(System.in);
    int n = input.nextInt();

    for(int i = 1; i <= n; i++){
        for(int j = 1; j <= n-i+1; j++){
            System.out.print(j+" " );
        }
        System.out.println();
    }
    }

    public static void main(String args[]){
        inverted_pyramid();
    }
    
}
