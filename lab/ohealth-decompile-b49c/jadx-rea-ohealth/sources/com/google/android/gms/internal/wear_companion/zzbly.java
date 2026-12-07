package com.google.android.gms.internal.wear_companion;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzbly implements Function1 {
    final /* synthetic */ Ref.ObjectRef zza;
    final /* synthetic */ Closeable zzb;

    public zzbly(Ref.ObjectRef objectRef, Closeable closeable) {
        this.zza = objectRef;
        this.zzb = closeable;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) throws IOException {
        this.zza.element = (Throwable) obj;
        this.zzb.close();
        return Unit.INSTANCE;
    }
}
