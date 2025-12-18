package io.oliverj.pig.ui;

public class ProgressBar {
    private static final char BLANK = '-';
    private static final char FILL = '#';

    private int total;
    private int current = 0;
    private int binWidth;

    public ProgressBar() {
        this(100);
    }

    public ProgressBar(int total) {
        this(total, 2);
    }

    public ProgressBar(int total, int binWidth) {
        this.total = total;
        this.binWidth = binWidth;
    }

    public int getCurrent() {
        return current;
    }

    public void setCurrent(int current) {
        this.current = current;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        builder.append('[');

        int boxes = total / binWidth;
        int filled = current / binWidth;

        int empty = boxes - filled;

        for (int i = 0; i < filled; i++)
            builder.append(FILL);

        for (int i = 0; i < empty; i++)
            builder.append(BLANK);

        builder.append(']');
        builder.append(' ');

        builder.append(current);

        return builder.toString();
    }
}
