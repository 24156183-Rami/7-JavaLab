import java.io.*;
import java.util.Scanner;

public class FileCopy {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter source file name: ");
        String source = sc.nextLine();

        System.out.print("Enter destination file name: ");
        String dest = sc.nextLine();

        FileReader fr = new FileReader(source);
        FileWriter fw = new FileWriter(dest);

        int ch;

        while ((ch = fr.read()) != -1) {
            fw.write(ch);
        }

        fr.close();
        fw.close();

        System.out.println("File Copied");
    }
}