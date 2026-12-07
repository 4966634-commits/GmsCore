package com.google.android.gms.internal.wear_companion;

import androidx.tracing.Trace;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzbmv extends zzbnk {
    private final String zza;
    private final int zzb;
    private final AtomicBoolean zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbmv(String name, int i) {
        super(null);
        Intrinsics.checkNotNullParameter(name, "name");
        this.zza = name;
        this.zzb = i;
        this.zzc = new AtomicBoolean(false);
        Trace.beginAsyncSection(name, i);
    }

    public final String toString() {
        int i = this.zzb;
        int length = String.valueOf(i).length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 20 + length + 1);
        sb.append("ActiveTraceSection(");
        sb.append(str);
        sb.append("#");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbnk
    public final void zza() {
        if (this.zzc.getAndSet(true)) {
            return;
        }
        Trace.endAsyncSection(this.zza, this.zzb);
    }
}
