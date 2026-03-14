import java.util.Scanner;

public class Main {
    public static void arrow(int n) {
        int star=0;
        if (n%2==1){
            star=n/2+1; 
        }
        for (int i=0;i<=n/2;i++) {
            for (int j=0;j<=i;j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i=n/2;i>0;i--) {
            for (int j=1;j<=i;j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner run = new Scanner(System.in);
        int n = run.nextInt();
        arrow(n);
    }
}
 