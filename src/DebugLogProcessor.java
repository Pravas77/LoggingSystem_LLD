public class DebugLogProcessor extends LogProcessor {

    public DebugLogProcessor(LogProcessor nextLogProcessor, AppenderStrategy appenderStrategy) {
        super(nextLogProcessor, appenderStrategy);
    }

    @Override
    public void log(LogType logType, String message) {
        if (logType == LogType.DEBUG) super.append(message);
        else super.log(logType, message);
    }
}
