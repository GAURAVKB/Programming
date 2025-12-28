package tricky;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class TryWithFinally {
    public static void main(String[] args) throws IOException {
        System.out.println(tryWithFinally());

    }

    public static int tryWithFinally(){
        try {
            System.out.println("try block");
            return 1;
        }finally {
            System.out.println("finally block");
            return 2;
        }
    }

    public static void ttyWithResource() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader("test.txt"))) {
            System.out.println(br.readLine());
        }
    }

}
