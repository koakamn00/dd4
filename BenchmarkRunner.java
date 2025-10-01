package cli;

import algorithms.InsertionSort;
import metrics.PerformanceTracker;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args){
        int n = (args.length>0)? Integer.parseInt(args[0]) : 300;
        String dist = (args.length>1)? args[1] : "sorted"; // random|sorted|reversed|nearly
        int[] a = gen(n, dist);
        PerformanceTracker pt = new PerformanceTracker();
        long t0 = System.nanoTime();
        InsertionSort.sort(a, pt);
        long t1 = System.nanoTime();
        System.out.println("n="+n+", dist="+dist+", time_ms="+((t1-t0)/1_000_000.0));
        System.out.println(pt);
    }
    private static int[] gen(int n, String dist){
        Random rnd=new Random(42); int[] x=new int[n];
        switch(dist){
            case "sorted": for(int i=0;i<n;i++) x[i]=i; break;
            case "reversed": for(int i=0;i<n;i++) x[i]=n-i; break;
            case "nearly":
                for(int i=0;i<n;i++) x[i]=i;
                for(int k=0;k<Math.max(1,n/50);k++){ int i=1+rnd.nextInt(n-1); int j=Math.max(1,i-rnd.nextInt(5));
                    int t=x[i]; x[i]=x[j]; x[j]=t; }
                break;
            default: for(int i=0;i<n;i++) x[i]=rnd.nextInt(1_000_000);
        }
        return x;
    }
}