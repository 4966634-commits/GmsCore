package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import java.util.List;
import java.util.Map;

@WorkerThread
/* loaded from: classes3.dex */
public final class lnr implements Runnable {
    public final vmr i;
    public final int j;
    public final Throwable k;
    public final byte[] l;
    public final String m;
    public final Map<String, List<String>> n;

    @Override // java.lang.Runnable
    public final void run() {
        this.i.a(this.m, this.j, this.k, this.l, this.n);
    }

    public lnr(String str, vmr vmrVar, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        ise.l(vmrVar);
        this.i = vmrVar;
        this.j = i;
        this.k = th;
        this.l = bArr;
        this.m = str;
        this.n = map;
    }
}
