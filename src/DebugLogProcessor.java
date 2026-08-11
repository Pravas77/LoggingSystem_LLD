public class DebugLogProcessor extends LogProcessor{

    public DebugLogProcessor(LogProcessor logProcessor, AppenderStrategy appenderStrategy) {
        super(logProcessor,appenderStrategy);
    }

    @Override
    public void log(LogType logType, String message) {
        if (logType == LogType.DEBUG) super.append(message);
        else super.log(logType, message);
    }
}
