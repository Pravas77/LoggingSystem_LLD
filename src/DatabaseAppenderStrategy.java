public class DatabaseAppenderStrategy implements AppenderStrategy {
    @Override
    public void append(String message) {
        System.out.println("Appended to database : " + message);
    }
}
