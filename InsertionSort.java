package algorithms;

import java.util.Comparator;
import metrics.PerformanceTracker;

public final class InsertionSort {
    private InsertionSort(){}

    public static <T extends Comparable<? super T>> void sort(T[] a, PerformanceTracker pt){
        sort(a, Comparator.naturalOrder(), pt);
    }
    public static <T> void sort(T[] a, Comparator<? super T> cmp, PerformanceTracker pt){
        if(a==null||a.length<2) return;
        if(isSorted(a, cmp, pt)) return;
        moveMinToFront(a, cmp, pt);
        for(int i=2;i<a.length;i++){
            T key = r(a,i,pt);
            if(c(cmp, r(a,i-1,pt), key, pt) <= 0) continue;
            int loHi = range(a, cmp, key, i, pt);
            int lo = loHi>>>16, hi = loHi&0xFFFF;
            int pos = binLeft(a, cmp, key, lo, hi, pt);
            shiftIns(a, pos, i, key, pt);
        }
    }
    public static void sort(int[] a, PerformanceTracker pt){
        if(a==null||a.length<2) return;
        if(isSorted(a, pt)) return;
        moveMinToFront(a, pt);
        for(int i=2;i<a.length;i++){
            int key = r(a,i,pt);
            if(r(a,i-1,pt) <= key) continue;
            int loHi = range(a, key, i, pt);
            int lo = loHi>>>16, hi = loHi&0xFFFF;
            int pos = binLeft(a, key, lo, hi, pt);
            shiftIns(a, pos, i, key, pt);
        }
    }

    private static <T> boolean isSorted(T[] a, Comparator<? super T> cmp, PerformanceTracker pt){
        for(int i=1;i<a.length;i++) if(c(cmp, r(a,i,pt), r(a,i-1,pt), pt) < 0) return false;
        return true;
    }
    private static boolean isSorted(int[] a, PerformanceTracker pt){
        for(int i=1;i<a.length;i++) if(r(a,i,pt) < r(a,i-1,pt)) return false;
        return true;
    }
    private static <T> void moveMinToFront(T[] a, Comparator<? super T> cmp, PerformanceTracker pt){
        int m=0;
        for(int i=1;i<a.length;i++) if(c(cmp, r(a,i,pt), r(a,m,pt), pt) < 0) m=i;
        swap(a,0,m,pt);
    }
    private static void moveMinToFront(int[] a, PerformanceTracker pt){
        int m=0, mv=r(a,0,pt);
        for(int i=1;i<a.length;i++){ int v=r(a,i,pt); if(v<mv){mv=v; m=i;}}
        swap(a,0,m,pt);
    }
    private static <T> int range(T[] a, Comparator<? super T> cmp, T key, int hi, PerformanceTracker pt){
        int step=1, lo=hi-1;
        while(lo>0 && c(cmp, r(a,lo,pt), key, pt) > 0){ hi=lo; lo=Math.max(1, lo-step); step<<=1; }
        return (lo<<16)|hi;
    }
    private static int range(int[] a, int key, int hi, PerformanceTracker pt){
        int step=1, lo=hi-1;
        while(lo>0 && r(a,lo,pt) > key){ hi=lo; lo=Math.max(1, lo-step); step<<=1; }
        return (lo<<16)|hi;
    }
    private static <T> int binLeft(T[] a, Comparator<? super T> cmp, T key, int lo, int hi, PerformanceTracker pt){
        while(lo<hi){ int m=(lo+hi)>>>1; if(c(cmp, r(a,m,pt), key, pt) > 0) hi=m; else lo=m+1; }
        return lo;
    }
    private static int binLeft(int[] a, int key, int lo, int hi, PerformanceTracker pt){
        while(lo<hi){ int m=(lo+hi)>>>1; if(r(a,m,pt) > key) hi=m; else lo=m+1; }
        return lo;
    }
    private static <T> void shiftIns(T[] a, int pos, int i, T key, PerformanceTracker pt){
        for(int j=i;j>pos;j--) w(a,j, r(a,j-1,pt), pt);
        w(a,pos,key,pt);
    }
    private static void shiftIns(int[] a, int pos, int i, int key, PerformanceTracker pt){
        for(int j=i;j>pos;j--) w(a,j, r(a,j-1,pt), pt);
        w(a,pos,key,pt);
    }
    private static <T> T r(T[] a,int i,PerformanceTracker pt){ pt.incReads(1); return a[i]; }
    private static int r(int[] a,int i,PerformanceTracker pt){ pt.incReads(1); return a[i]; }
    private static <T> void w(T[] a,int i,T v,PerformanceTracker pt){ a[i]=v; pt.incWrites(1); }
    private static void w(int[] a,int i,int v,PerformanceTracker pt){ a[i]=v; pt.incWrites(1); }
    private static <T> void swap(T[] a,int i,int j,PerformanceTracker pt){
        if(i==j) return; T t=r(a,i,pt); w(a,i, r(a,j,pt), pt); w(a,j,t,pt);
    }
    private static void swap(int[] a,int i,int j,PerformanceTracker pt){
        if(i==j) return; int t=r(a,i,pt); w(a,i, r(a,j,pt), pt); w(a,j,t,pt);
    }
    private static <T> int c(Comparator<? super T> cmp, T x, T y, PerformanceTracker pt){
        pt.incComparisons(1); return cmp.compare(x,y);
    }
}