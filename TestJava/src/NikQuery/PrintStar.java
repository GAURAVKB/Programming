package NikQuery;

public class PrintStar {
    public static void main(String[] args) {
        /*
        *****
        *****
        *****
        *****
        * */
//        for(int j=1;j<=4;j++) {
//            for (int i = 0; i < 5; i++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
/*
        *****
        *   *
        *   *
        *****
        * */

        for(int i=1;i<=4;i++){
            for(int j =1; j<=5 ;j++){
                if(i==1 || i == 4 || j ==1 || j== 5){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
