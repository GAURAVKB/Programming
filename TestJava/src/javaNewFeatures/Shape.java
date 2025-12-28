package javaNewFeatures;

sealed public class Shape permits Circle {
    public void Area(){
        System.out.println("Shape area");
    }
}
