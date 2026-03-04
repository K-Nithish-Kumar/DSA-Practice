import java.sql.SQLOutput;
import java.util.*;

class Pattern1
{
     /*  * * * *
         * * * *
         * * * *   */

    public void pattern1(int n) {

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n; j++ ) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

     /*  *
         * *
         * * *
         * * * *    */

    public void pattern2(int n ) {
        for (int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

    /*  1
        1 2
        1 2 3
        1 2 3 4 */

    public void pattern3(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }



    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Pattern1 p = new Pattern1();
        p.pattern1(n);
        p.pattern2(n);
        p.pattern3(n);
    }
}