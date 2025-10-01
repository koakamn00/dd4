package metrics;

public class PerformanceTracker {
    private long comparisons, writes, reads, allocs;
    public void incComparisons(long d){comparisons+=d;}
    public void incWrites(long d){writes+=d;}
    public void incReads(long d){reads+=d;}
    public void incAllocs(long d){allocs+=d;}
    public long getComparisons(){return comparisons;}
    public long getWrites(){return writes;}
    public long getReads(){return reads;}
    public long getAllocs(){return allocs;}
    public void reset(){comparisons=writes=reads=allocs=0;}
    public String toString(){return "comparisons="+comparisons+
            ", reads="+reads+", writes="+writes+", allocs="+allocs;}
}