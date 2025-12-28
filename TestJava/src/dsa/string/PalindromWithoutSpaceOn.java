package dsa.string;

public class PalindromWithoutSpaceOn {
    public static void main(String args[]){
        String in = "dalaad";
        boolean flag = true;
        for(int i=0;i<in.length()/2;i++){
            if(in.charAt(i) != in.charAt(in.length()-1-i)){
                flag = false;
                break;
            }
        }
        if(flag){
            System.out.println("Palindrom");
        }else{
            System.out.println("Not palindrom");
        }
    }
}
