import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class ReadHDFS2 {
    public static void main(String[] args) throws IOException {

        // Check if filename argument is provided
        if (args.length != 1) {
            System.err.println("Usage: ReadHDFS2 <filename>");
            System.err.println("Example: hadoop jar ReadHDFS2.jar ./purchases.txt");
            System.exit(1);
        }

        // Get filename from command line argument
        String filename = args[0];

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        Path nomcomplet = new Path(filename);

        // Check if file exists
        if (!fs.exists(nomcomplet)) {
            System.err.println("File does not exist: " + filename);
            fs.close();
            System.exit(1);
        }

        FSDataInputStream inStream = fs.open(nomcomplet);
        InputStreamReader isr = new InputStreamReader(inStream);
        BufferedReader br = new BufferedReader(isr);
        String line = null;

        System.out.println("Reading file: " + filename);
        System.out.println("----------------------------------------");

        while((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
        inStream.close();
        fs.close();

        System.out.println("----------------------------------------");
        System.out.println("File read successfully");
    }
}