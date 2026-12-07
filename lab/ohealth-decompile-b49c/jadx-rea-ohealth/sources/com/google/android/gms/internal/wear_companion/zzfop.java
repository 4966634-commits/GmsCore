package com.google.android.gms.internal.wear_companion;

import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.nkm;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfop {
    private final zzfor zza;

    public zzfop(zzfor googlePayIntentProvider) {
        Intrinsics.checkNotNullParameter(googlePayIntentProvider, "googlePayIntentProvider");
        this.zza = googlePayIntentProvider;
    }

    @MainThread
    public final nkm zza(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        return this.zza.zza(peerId, 21, null);
    }

    @MainThread
    public final nkm zzb(String peerId, String str) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        return this.zza.zza(peerId, 20, str);
    }
}
