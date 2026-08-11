
public class Main {
    public static void main(String[] args) {

        System.out.println("Hello");

        LogProcessor logProcessor = new ErrorLogProcessor(
                new DebugLogProcessor(
                        new InfoLogProcessor(
                                null,
                                new FileAppenderStrategy()),
                        new DatabaseAppenderStrategy()),
                new KafkaAppenderStrategy());

        logProcessor.log(LogType.INFO,"this is info log");
        logProcessor.log(LogType.DEBUG,"this is debug log");
        logProcessor.log(LogType.ERROR,"this is error log");

    }
}