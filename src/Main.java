import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final Scanner SCANNER = new Scanner(System.in);
        final String START_WIDTH = "||";
        final String END_WIDTH = "||\n";
        final String LENGTH_SYMBOL = "==";
        final String ENTER = "  \n";
        final String SPACE = "  ";
        final int LENGTH = requireInt(SCANNER, "Enter rectangle's length: ");
        final int WIDTH = requireInt(SCANNER, "Enter rectangle's width: ");

        SCANNER.close();

        String horizontalLine = createHorizontalLine(LENGTH, LENGTH_SYMBOL, ENTER, SPACE);
        String verticalLines = createVerticalLines(LENGTH, WIDTH, START_WIDTH, END_WIDTH, SPACE);

        printRectangle(horizontalLine, verticalLines);
    }

    static int requireInt(Scanner SCANNER, String requiringMessage) {
        System.out.print(requiringMessage);

        return SCANNER.nextInt();
    }

    static void printRectangle(String horizontalLine, String verticalLines) {
        System.out.print(horizontalLine + verticalLines + horizontalLine);
    }

    static String createHorizontalLine(int LENGTH, String LENGTH_SYMBOL, String ENTER, String SPACE) {
        String horizontalLine = SPACE;

        for (int i = 0; i < LENGTH; i++) {
            horizontalLine += LENGTH_SYMBOL;
        }

        horizontalLine += ENTER;

        return horizontalLine;
    }

    static String createVerticalLines(int LENGTH, int WIDTH, String START_WIDTH, String END_WIDTH, String SPACE) {
        String verticalLinesUnit = getVerticalLinesUnit(LENGTH, START_WIDTH, END_WIDTH, SPACE);

        String verticalLines = "";

        for (int i = 0; i < WIDTH; i++) {
            verticalLines += verticalLinesUnit;
        }
        return verticalLines;
    }

    static String getVerticalLinesUnit(int LENGTH, String START_WIDTH, String END_WIDTH, String SPACE) {
        String verticalLinesUnit = START_WIDTH;

        for (int i = 0; i < LENGTH; i++) {
            verticalLinesUnit += SPACE;
        }

        verticalLinesUnit += END_WIDTH;
        return verticalLinesUnit;
    }
}