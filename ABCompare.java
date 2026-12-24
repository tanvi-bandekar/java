import java.util.*;

class ABCompare{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(a==b){
            System.out.println("Both the numbers are equal i.e a = b");
        }
        else if(a>b){
            System.out.println("The first number is greater than the second one i.e a > b");
        }
        else{
            System.out.println("The first number is smaller than the second one i.e a < b");
        }
        sc.close();
    }
    
}