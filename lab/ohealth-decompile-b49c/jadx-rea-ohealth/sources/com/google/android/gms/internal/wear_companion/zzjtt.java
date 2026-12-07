package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjtt extends IllegalStateException {
    public zzjtt(Throwable th) {
        super("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | ".concat(th.toString()), th);
    }
}
