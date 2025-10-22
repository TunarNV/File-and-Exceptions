import java.io.*;

public class Main {
    public static void main(String[] args) throws FileNotFoundException,  IOException{
        File read = new File("read.txt");
        File write = new File("write.txt");

        try (BufferedReader reader1 = new BufferedReader(new FileReader(read))) {

            int lineCount = 0;
            while (reader1.readLine() != null) {
                lineCount++;
            }

            String[] lines = new String[lineCount];
            int index = 0;
            int wordCount = 0;

            try (BufferedReader reader2 = new BufferedReader(new FileReader(read));
                 BufferedWriter writer = new BufferedWriter(new FileWriter(write))) {

                String line;
                while ((line = reader2.readLine()) != null) {
                    lines[index++] = line;
                    wordCount += line.split("\\s+").length;
                }

                for (int i = lines.length - 1; i >= 0; i--) {
                    writer.write(lines[i]);
                    writer.newLine();
                }

                System.out.println("Total line count: " + lineCount);
                System.out.println("Total word count: " + wordCount);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}