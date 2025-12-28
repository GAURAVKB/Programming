package test;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TestFiles {
    public static void main(String[] args) {
        String content = getJsonFile("C:\\Users\\E02816\\IdeaProjects\\TestJava\\src\\test\\config.json.gmlc");
        /*File file = new File("config.json");
        System.out.println("Absolute path: " + file.getAbsolutePath());

        String content = getJsonFile(file.getAbsolutePath());*/
        System.out.println(content);

    }
    public static String getJsonFile(String path) {
        String data = null;
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            StringBuilder sb = new StringBuilder();
            String line = br.readLine();

            while (line != null) {
                sb.append(line);
                sb.append(System.lineSeparator());
                line = br.readLine();
            }
            data = sb.toString();
        } catch (IOException e) {
            System.out.println("File not found");
        }
        return data;
    }
}
