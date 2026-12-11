import java.io.*;

class FileCopy {
    public static void main(String[] args) throws Exception {
        FileReader fr = new FileReader("source.txt");
        FileWriter fw = new FileWriter("dest.txt");
        int ch;
        while ((ch = fr.read()) != -1) {
            fw.write(ch);
        }
        fr.close();
        fw.close();
        System.out.println("File copied successfully");
    }
}
