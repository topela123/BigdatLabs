import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus2 {
    public static void main(String[] args) {
        // Check if we have the required arguments
        if (args.length != 3) {
            System.err.println("Usage: HadoopFileStatus <chemin_fichier> <nom_fichier> <nouveau_nom_fichier>");
            System.err.println("Example: hadoop jar HadoopFileStatus.jar /user/root/input purchases.txt achats.txt");
            System.exit(1);
        }

        // Get arguments from command line
        String cheminFichier = args[0];      // /user/root/input
        String nomFichier = args[1];         // purchases.txt
        String nouveauNomFichier = args[2];  // achats.txt

        Configuration conf = new Configuration();
        FileSystem fs;
        try {
            fs = FileSystem.get(conf);
            Path filepath = new Path(cheminFichier, nomFichier);

            if(!fs.exists(filepath)){
                System.out.println("File does not exist: " + filepath);
                System.exit(1);
            }

            FileStatus infos = fs.getFileStatus(filepath);

            System.out.println(Long.toString(infos.getLen())+" bytes");
            System.out.println("File Name: "+filepath.getName());
            System.out.println("File Size: "+infos.getLen());
            System.out.println("File owner: "+infos.getOwner());
            System.out.println("File permission: "+infos.getPermission());
            System.out.println("File Replication: "+infos.getReplication());
            System.out.println("File Block Size: "+infos.getBlockSize());

            BlockLocation[] blockLocations = fs.getFileBlockLocations(infos, 0, infos.getLen());
            for(BlockLocation blockLocation : blockLocations) {
                String[] hosts = blockLocation.getHosts();
                System.out.println("Block offset: " + blockLocation.getOffset());
                System.out.println("Block length: " + blockLocation.getLength());
                System.out.print("Block hosts: ");
                for (String host : hosts) {
                    System.out.print(host + " ");
                }
                System.out.println();
            }

            // Rename the file using the new name from arguments
            Path newFilepath = new Path(cheminFichier, nouveauNomFichier);
            boolean renamed = fs.rename(filepath, newFilepath);

            if (renamed) {
                System.out.println("\nFile renamed successfully from " + nomFichier + " to " + nouveauNomFichier);
            } else {
                System.out.println("\nFailed to rename file");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}