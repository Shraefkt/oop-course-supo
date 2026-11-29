package Supervision3;

public class Logger {
    private static final Logger instance = new Logger();
    private String debugMode = "INFO";
    private Logger() {
    }
    static Logger getInstance() {
        return instance;
    }
    public void setDebugMode(String debugMode) {
        this.debugMode = debugMode;
    }
    public void printDebugMode() {
        IO.println(debugMode);
    }
}
