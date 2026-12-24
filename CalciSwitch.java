import java.util.*;

class CalciSwitch{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("CALCULATOR!");
        System.out.println("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Select Opertation: ");
        System.out.println("Addition : 1");
        System.out.println("Subtraction : 2");
        System.out.println("Multiplication : 3");
        System.out.println("Division : 4"); 
        System.out.println("Remainder : 5");
        int operation = sc.nextInt(); // as integers are being accepted floating point numbers are not taken into consideration hence if a<b a/b will be 0
        switch(operation){
            case 1: 
                    System.out.println(a+" + "+b+" = "+ (a+b)); 
                    break;
            case 2: System.out.println(a+" - "+b+" = "+ (a-b)); 
                    break;
            case 3: System.out.println(a+" * "+b+" = "+ (a*b)); 
                    break;
            case 4: if(b==0){
                        System.out.println("Division not possible");
                     }
                    else{
                        System.out.println(a+" / "+b+" = "+ (a/b)); 
                    }
                    break;
             case 5: System.out.println(a+" % "+b+" = "+ (a%b)); 
                    break;
            default: System.out.println("Invalid Operation Number Entered");
        }
        sc.close();
    }
    
}