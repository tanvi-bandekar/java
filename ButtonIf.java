import java.util.*;

class ButtonIf{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter button number: ");
        int button = sc.nextInt();
        if(button==1){
            System.out.println("Hello");
        }
        else if(button==2){
            System.out.println("Namaste");
        }
        else if(button==3){
             System.out.println("Bonjour");
        }
        else{
             System.out.println("Button number doesn't exists");
        }
        sc.close();
    }
    
}