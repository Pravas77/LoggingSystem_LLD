public class ErrorLogProcessor extends LogProcessor {

    public ErrorLogProcessor(LogProcessor nextLogProcessor, AppenderStrategy appenderStrategy) {
        super(nextLogProcessor, appenderStrategy);
    }

    @Override
    public void log(LogType logType, String message) {
        if (logType == LogType.ERROR) super.append(message);
        else super.log(logType, message);
    }
}
