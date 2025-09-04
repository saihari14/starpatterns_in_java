import java.util.Scanner;
    public class example1try{
public static void main(String[] args) {
        Scanner abc= new Scanner(System.in);
        int n =abc.nextInt();
        for (int row =1; row <=n; row++){
            for (int col=1; col<=2*row-1; col++)
            
           
            System.out.print("*");
            System.out.println();
        }
    
}
}