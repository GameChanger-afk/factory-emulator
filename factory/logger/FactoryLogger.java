package factory.logger;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FactoryLogger {
    private PrintWriter writer;
    private boolean enabled;

    public FactoryLogger(String filename, boolean enabled) throws IOException {
        this.enabled = enabled;
        if (enabled) {
            this.writer = new PrintWriter(new FileWriter(filename, true));
        }
    }

    public void log(String message) {
        if (enabled) {
            String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
            writer.println(time + ": " + message);
            writer.flush(); 
        }
    }

    public void close() {
        if (writer != null) {
            writer.close();
        }
    }
}
