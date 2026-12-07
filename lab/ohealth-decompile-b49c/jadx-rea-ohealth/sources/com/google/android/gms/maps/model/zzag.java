package com.google.android.gms.maps.model;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.maps.zzao;
import com.oplus.aiunit.vision.tcn;

/* loaded from: classes3.dex */
final class zzag extends zzao {
    final /* synthetic */ tcn zza;

    public zzag(TileOverlayOptions tileOverlayOptions, tcn tcnVar) {
        this.zza = tcnVar;
    }

    @Override // com.google.android.gms.internal.maps.zzap
    @Nullable
    public final Tile zzb(int i, int i2, int i3) {
        return this.zza.a(i, i2, i3);
    }
}
