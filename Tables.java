import java.util.*;

class Tables{
        public static void main(String args[]){
            Scanner sc = new Scanner(System.in);
            System.out.println("Program to display the table of a number\n");
            System.out.println("Enter the number: ");
            int num = sc.nextInt();
            int mul;
            for(int i=1;i<=10;i++){
                mul=num*i;
                System.out.println(num+" * "+i+ " = "+mul);
                    
            }
           


        }
}