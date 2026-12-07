package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class r5n implements Comparable<r5n> {
    public final long i;
    public final Runnable j;
    public final long k;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(r5n r5nVar) {
        long j = this.i;
        long j2 = r5nVar.i;
        return j == j2 ? Long.compare(this.k, r5nVar.k) : Long.compare(j, j2);
    }

    public String toString() {
        return String.format("TimedRunnable(time = %d, run = %s)", Long.valueOf(this.i), this.j.toString());
    }
}
