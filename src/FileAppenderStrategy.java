public class FileAppenderStrategy implements AppenderStrategy {
    @Override
    public void append(String message) {
        System.out.println("Appended to file : " + message);
    }
}
