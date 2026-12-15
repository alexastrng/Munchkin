package it.unibo.munchkin;

/**
 * Main entry point for the Munchkin application.
 */
public final class App {

    private App() {
    }

    /**
     * Returns a sample greeting message.
     *
     * @return greeting string
     */
    public static String getGreeting() {
        return "Hello Munchkin!";
    }

    /**
     * Application entry point.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        assert getGreeting() != null;
    }
}
