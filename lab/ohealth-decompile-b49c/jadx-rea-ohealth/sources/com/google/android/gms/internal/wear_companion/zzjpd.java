package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import java.util.function.Function;

/* loaded from: classes3.dex */
final /* synthetic */ class zzjpd implements Function {
    static final /* synthetic */ zzjpd zza = new zzjpd();

    private /* synthetic */ zzjpd() {
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        boolean z = ((zzjqz) obj).zzb;
        return Double.valueOf(new zzjql(24.0d, 24.0d, 29.0d, 34.0d).zza(AudioStats.AUDIO_AMPLITUDE_NONE));
    }
}
