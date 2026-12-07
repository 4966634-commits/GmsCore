package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import java.util.function.Function;

/* loaded from: classes3.dex */
final /* synthetic */ class zzjpf implements Function {
    static final /* synthetic */ zzjpf zza = new zzjpf();

    private /* synthetic */ zzjpf() {
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        boolean z = ((zzjqz) obj).zzb;
        return Double.valueOf(new zzjql(17.0d, 17.0d, 21.0d, 25.0d).zza(AudioStats.AUDIO_AMPLITUDE_NONE));
    }
}
