package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzipu extends Exception {
    public zzipu(Throwable th, zziqj zziqjVar, StackTraceElement[] stackTraceElementArr) {
        super(zziqjVar.toString(), th);
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
