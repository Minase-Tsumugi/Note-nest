package input;

/** Linear congruential generator for test data. CHECK these constants against the course guide. */
public final class Generator {
    private static final long A = 1103515245L, C = 12345L, M = 1L << 31;
    private long state;

    public Generator(long seed) { state = seed; }

    /** A value in 0..bound-1. */
    public int next(int bound) {
        state = (A * state + C) % M;
        return (int) ((state >>> 16) % bound);
    }
}
