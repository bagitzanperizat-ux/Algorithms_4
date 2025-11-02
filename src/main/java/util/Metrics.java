package util;

public class Metrics {
    private long start, end;
    private long operations;

    public void startTimer() { start = System.nanoTime(); }
    public void stopTimer() { end = System.nanoTime(); }
    public long getTimeNs() { return end - start; }

    public void reset() { operations = 0; }

    public void incrementOps() { operations++; }
    public long getOperationCount() { return operations; }
}
