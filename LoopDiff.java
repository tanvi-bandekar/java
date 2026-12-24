class LoopDiff{
    public static void main(String args[]){
        int t = 12;
        while(t<11)
        {
            System.out.println(t);
        }

        do{
            System.out.println(t); //output noticeable because of do-while loop 
        }while(t<11);
    }
}