public class KafkaAppenderStrategy implements AppenderStrategy {
    @Override
    public void append(String message) {
        System.out.println("Appended to kafka : " + message);
    }
}
