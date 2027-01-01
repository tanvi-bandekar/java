import java.util.Scanner;

class Tan{
    public static void main(String args[]){
         Scanner sc = new Scanner(System.in);
    
        System.out.println("Enter the number of rows: ");           
        int r = sc.nextInt();
        // System.out.println("Enter the number of coulmns: ");
        // int c = sc.nextInt();
        
        for(int i=1; i<=r;i++)
        {
            int spaces = 2*(r-i);
            for(int j=1;j<=spaces;j++){   

                System.out.print(" ");

            
                }
                for(int j=1;j<=i;j++){   

                System.out.print(" *");
                
            
                }
                System.out.println();
               
            }

            sc.close();
        }

    
    
    }
