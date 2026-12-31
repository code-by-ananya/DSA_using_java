import java.util.Scanner;
public class Binary_triangle {

    public static void patternBinary(){
        System.out.print("enter the number of rows: ");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                if((i+j) % 2 == 0){
                    System.out.print("1 ");
                }else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        patternBinary();
    }
    
}
