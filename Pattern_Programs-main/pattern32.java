public class pattern32 {
public static void main(String[] args) {
        // Upper triangle
        for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= 5 - i; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= i; k++){
                System.out.print(i%2+" ");
            }
            System.out.println();
        }

        // Lower triangle
        for(int i = 5 - 1; i >= 1; i--){
            for(int j = 1; j <= 5 - i; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= i; k++){
                System.out.print(i%2+" ");
            }
            System.out.println();
        }
    }
}
