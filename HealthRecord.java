// 680610802 ARRAYA MICHELI

public class HealthRecord {
    private int height;  // person's height in centimeters

    // Constants (static final)
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;
    private static int tallestHeight = MIN_PERMITTED_HEIGHT; // the first person will always has the tallest height
    private static int shortestHeight = MAX_PERMITTED_HEIGHT; // the first person will also always has the shortest height
    private static int counter = 0;      // count number of objects
    private static double averageHeight; // track average height

    public HealthRecord(int height) {
        setHeight(height);
        counter++; // increase after setHeight, so counter is still the number of previous objects inside setHeight
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {

        if (height >= MIN_PERMITTED_HEIGHT && height <= MAX_PERMITTED_HEIGHT) { // check whether height is in the valid range between 30 and 275
            this.height = height;
        } else {
            this.height = DEFAULT_HEIGHT; // if the height is invalid, it will be set to default which is 165
        }

        // update average: y' = (y*n + x)/(n+1), x is the validated height
        averageHeight = (averageHeight * counter + this.height) / (counter + 1);

        if (this.height > tallestHeight) { // check if the height is taller than the previous, to set new tallestHeight
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight) { // check if the height is shorter than the previous, to set new shortestHeight
            shortestHeight = this.height;
        }
    }

    public static int getTallestHeight() {
        return tallestHeight;
    }

    public static int getShortestHeight() {
        return shortestHeight;
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + getAverageHeight();
    }
}