import java.util.Scanner;

class PatSeven{
    public static void main(String args[]){
         Scanner sc = new Scanner(System.in);
    
        System.out.println("Enter the number of rows: ");           
        int r = sc.nextInt();
        System.out.println("Enter the number of coulmns: ");
        int c = sc.nextInt();
        
        for(int i=1; i<=r;i++)
        {
            int num=0;
            for(int j=1;j<=c;j++){                       
            System.out.print(++num + " ");
                }
                System.out.println();
                c--;
            }

            sc.close();
        }

    
    
    }
