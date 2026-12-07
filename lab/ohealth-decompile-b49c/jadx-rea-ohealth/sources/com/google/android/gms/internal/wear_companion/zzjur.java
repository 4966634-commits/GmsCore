package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjur implements zzjtz {
    @Override // com.google.android.gms.internal.wear_companion.zzjtz
    public final /* synthetic */ void zza(Object obj) throws Exception {
        Throwable th = (Throwable) obj;
        zzjwz.zza(new zzjtr("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | ".concat(String.valueOf(th)), th));
    }
}
