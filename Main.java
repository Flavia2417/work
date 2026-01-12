public class Main {
    /**
     * Converts milliseconds to seconds.
     *
     * @param milliseconds duration in milliseconds
     * @return duration in seconds
     */
    public static double millisecondsToSeconds(long milliseconds) {
        return milliseconds / 1000.0;
    }

    public static void main(String[] args) {
        long ms = 1500;
        System.out.println(ms + " ms = " + millisecondsToSeconds(ms) + " s");
    }
}

