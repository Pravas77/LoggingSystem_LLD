public class InfoLogProcessor extends LogProcessor {

    public InfoLogProcessor(LogProcessor nextLogProcessor, AppenderStrategy appenderStrategy) {
        super(nextLogProcessor, appenderStrategy);
    }

    @Override
    public void log(LogType logType, String message) {
        if (logType == LogType.INFO) super.append(message);
        else super.log(logType, message);
    }
}
