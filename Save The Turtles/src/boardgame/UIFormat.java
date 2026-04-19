
/**
 * 
 */
package boardgame;

/**
 * This class represents the UIFormat object
 */
public class UIFormat {

		// Bold text
	    public static final String RESET = "\033[0m";
	    public static final String BOLD = "\033[1m";

	    // Applies bold to text
	    public static String bold(Object text) {
	        return BOLD + String.valueOf(text) + RESET;
	    }
	    
	 // UI Presentation
		public static final int UI_WIDTH = 41;

	    // Delays - good for game flow
	    public static void pause(int delayMillis) {
	        try {
	            Thread.sleep(delayMillis);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }
	    }
	    
	    /**
	     * Prints a multicoloured header
	     * @param text
	     */
	    public static void printRainbowHeader(String text) {
	        final int HEADER_WIDTH = 41;

	        String[] colours = {
	            "\u001B[31m",         // red
	            "\u001B[34m",         // blue
	            "\u001B[32m",         // green
	            "\u001B[38;5;208m",   // orange
	            "\u001B[38;5;213m",   // pink
	            "\u001B[33m",         // yellow
	            "\u001B[35m",         // purple
	            "\u001B[36m",         // cyan
	            "\u001B[38;5;94m",    // brown
	            "\u001B[95m"          // bright magenta
	        };

	        int padding = Math.max(0, (HEADER_WIDTH - text.length()) / 2);

	        System.out.println("=========================================");
	        pause(300);
	        System.out.print(" ".repeat(padding));

	        for (int i = 0; i < text.length(); i++) {
	            String colour = colours[i % colours.length];
	            System.out.print("\u001B[1m" + colour + text.charAt(i));
	            System.out.flush();   // force character onto screen immediately
	            pause(8);             // 5–15 usually feels best
	        }

	        System.out.print("\u001B[0m");
	        System.out.println();
	        pause(300);
	        System.out.println("=========================================");
	    }
	    
	    /**
	     * Prints a normal divider (=====)
	     */
		public static void printDivider() {
		    System.out.println("=".repeat(UI_WIDTH));
		}
		
		/**
		 * Prints a thin divider (-----)
		 */
		public static void printThinDivider() {
		    System.out.println("-".repeat(UI_WIDTH));
		}

		/**
		 * Prompt for the user
		 * @param text
		 */
		public static void prompt(String text) {
		    System.out.print("> " + text);
		}
		
		/**
		 * Removes ANSI colour codes from text
		 * @param text
		 * @return
		 */
		public static String stripAnsi(String text) {
		    return text.replaceAll("\\u001B\\[[;\\d]*m", "");
		}
		
		/**
		 * Prints facts by sentence
		 * @param fact
		 */
		public static void printFactBySentence(String fact) {
		    if (fact == null || fact.isBlank()) {
		        return;
		    }

		    String[] sentences = fact.split("(?<=[.!?])\\s+");

		    for (String sentence : sentences) {
		    	pause(200);
		        System.out.println(sentence.trim());
		    }
		}
		
		/**
		 * Prints text in centre
		 * @param text
		 * @param width
		 */
		public static void printCentered(String text) {

		    String plainText = stripAnsi(text);
		    int totalPadding = UI_WIDTH - plainText.length();

		    int leftPadding = totalPadding / 2;
		    int rightPadding = totalPadding - leftPadding;

		    if (leftPadding < 0) leftPadding = 0;
		    if (rightPadding < 0) rightPadding = 0;

		    System.out.println(" ".repeat(leftPadding) + text + " ".repeat(rightPadding));
		}
		
		/**
		 * Prints turn counter
		 * @param current
		 * @param max
		 */
		public static void printTurnCounter(int current, int max) {
			printCentered("(Turn " + bold(current) + " of " + bold(max) + ")");
		}
		
		
		/**
		 * QR Code for Passport feature
		 * @param speciesName
		 */
		public static void printPassportStamp(String speciesName) {
		    System.out.println("       _\\/_");
		    System.out.println("      (\\/( )\\/)     [ DISCOVERY STAMP ]");
		    System.out.println("       \\ || /");
		    System.out.println("     ___||||___     Species: " + speciesName);
		    System.out.println("    |  █▀▀▀▀▀█  |    Habitat Protected!");
		    System.out.println("    |  █ ███ █  | ");
		    System.out.println("    |  █ ▀▀▀ █  |    {  SCAN TO  }");
		    System.out.println("    |  ▀▀▀▀▀▀▀  |    {  COLLECT  }");
		    System.out.println("    |  █▀▀▀▀▀█  | ");
		    System.out.println("    |__█_███_█__|");
		    System.out.println("       ||  ||");
		    System.out.println("      /  \\/  \\");
		}
		
	}

