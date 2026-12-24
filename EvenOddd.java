import java.util.*;

class EvenOddd{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        if(num%2==0){
            System.out.println("The number you entered is an even number");
        }
        else{
            System.out.println("The number you entered is an odd number");
        }
        sc.close();
    }
    
}