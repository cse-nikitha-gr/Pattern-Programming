public class pattern20 {
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
            // for(int j=1;j<=i;j++){ -- we can do like this also
                // if(i==j || i==5 || j==1 || i>j){ -- we can do like this also
                if(i>=j){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
