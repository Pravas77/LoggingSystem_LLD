public abstract class LogProcessor {
    private LogProcessor nextLogProcessor;
    private AppenderStrategy appenderStrategy;

    public LogProcessor(LogProcessor nextLogProcessor, AppenderStrategy appenderStrategy) {
        this.nextLogProcessor = nextLogProcessor;
        this.appenderStrategy = appenderStrategy;
    }

    public void log(LogType logType, String message) {
        if (nextLogProcessor != null) nextLogProcessor.log(logType, message);
        else throw new RuntimeException("Invalid log type");
    }

    public void append(String message) {
        appenderStrategy.append(message);
    }
}
