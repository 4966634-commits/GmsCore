package com.google.android.gms.internal.wear_companion;

import java.util.Objects;
import java.util.logging.Level;

/* loaded from: classes3.dex */
final class zziqn extends zziph implements zziqk {
    final /* synthetic */ zziqo zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zziqn(zziqo zziqoVar, Level level, boolean z, byte[] bArr) {
        super(level, false);
        Objects.requireNonNull(zziqoVar);
        this.zza = zziqoVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipn
    public final /* bridge */ /* synthetic */ zzipw zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipn
    public final /* synthetic */ zzipb zzd() {
        return this.zza;
    }
}
