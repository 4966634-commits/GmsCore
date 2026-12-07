package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.u58;
import com.oplus.aiunit.vision.ztj;
import java.io.IOException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjyx extends u58 {
    final /* synthetic */ zzjyy zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzjyx(zzjyy zzjyyVar, ztj ztjVar) {
        super(ztjVar);
        Objects.requireNonNull(zzjyyVar);
        this.zza = zzjyyVar;
    }

    public final long zza(l22 l22Var, long j) throws IOException {
        try {
            return super.read(l22Var, j);
        } catch (IOException unused) {
            throw null;
        }
    }
}
