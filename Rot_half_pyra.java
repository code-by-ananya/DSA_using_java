import java.util.Scanner;
public class Rot_half_pyra {

    public static void inverted_rotated_half_pyramid(){
    System.out.print("enter the number of rows: ");
    Scanner input = new Scanner(System.in);
    int n = input.nextInt();

    for(int i = 1; i <= n; i++){

        for(int j = 1; j <= n-i; j++){
            System.out.print("  ");    
        }
        for(int k = 1; k <= i; k++){
            System.out.print(" *");
        }
        System.out.println(); 
    }
    System.out.println();
    }

public static void main(String args[]){
    inverted_rotated_half_pyramid();
}
}
