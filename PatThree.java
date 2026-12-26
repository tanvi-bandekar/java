import java.util.Scanner;

class PatThree{
    public static void main(String args[]){
         Scanner sc = new Scanner(System.in);
        //  System.out.println("Enter the number of rows: ");  this is the simplest approach for a basic half pyramid and avoid unnecessary checking
        //  int r = sc.nextInt();
        //  for(int i=1;i<=r;i++)
        //  {
        //     for(int j=1;j<=i;j++){
        //          System.out.print("*");
        //     }
        //       System.out.println();

        //  }
        System.out.println("Enter the number of rows: ");           
        int r = sc.nextInt();
        System.out.println("Enter the number of coulmns: ");
        int c = sc.nextInt();
    
        for(int i=1; i<=r;i++)
        {
            for(int j=1;j<=c;j++){
                if(i>=j){                       
                    System.out.print("*");
                }
                
            }
        
            System.out.println();
        }
    sc.close();

    
    }
}