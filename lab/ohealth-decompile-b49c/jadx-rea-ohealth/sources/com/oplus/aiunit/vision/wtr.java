package com.oplus.aiunit.vision;

import java.lang.Thread;

/* loaded from: classes3.dex */
public final class wtr implements Thread.UncaughtExceptionHandler {
    public final String i;
    public final /* synthetic */ ntr j;

    public wtr(ntr ntrVar, String str) {
        this.j = ntrVar;
        ise.l(str);
        this.i = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.j.zzj().B().b(this.i, th);
    }
}
