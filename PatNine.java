import java.util.Scanner;

class PatNine{
    public static void main(String args[]){
         Scanner sc = new Scanner(System.in);
    
        System.out.println("Enter the number of rows: ");           
        int r = sc.nextInt();
        // System.out.println("Enter the number of coulmns: ");
        // int c = sc.nextInt();
       
        for(int i=1; i<=r;i++)
        {
            
            for(int j=1;j<=i;j++){     
              if(i%2!=0 && j%2!=0)           
        System.out.print("1 ");
        if(i%2==0 && j%2!=0)           
        System.out.print("0 ");
    if(i%2==0 && j%2==0)           
        System.out.print("1 ");
    if(i%2!=0 && j%2==0)           
        System.out.print("0 ");
                }
                System.out.println();
            
            }

            sc.close();
        }

    
    
    }