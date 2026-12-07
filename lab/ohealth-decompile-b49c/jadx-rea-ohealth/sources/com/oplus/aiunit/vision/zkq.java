package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.maps.zzap;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.TileOverlayOptions;

/* loaded from: classes3.dex */
public final class zkq implements tcn {
    public final zzap a;
    public final /* synthetic */ TileOverlayOptions b;

    public zkq(TileOverlayOptions tileOverlayOptions) {
        this.b = tileOverlayOptions;
        this.a = tileOverlayOptions.zza;
    }

    @Override // com.oplus.aiunit.vision.tcn
    @Nullable
    public final Tile a(int i, int i2, int i3) {
        try {
            return this.a.zzb(i, i2, i3);
        } catch (RemoteException unused) {
            return null;
        }
    }
}
