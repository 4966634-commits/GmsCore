package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class vnq implements ioq {
    @Override // com.oplus.aiunit.vision.ioq
    public final ioq a(String str, krr krrVar, List<ioq> list) {
        throw new IllegalStateException(String.format("null has no function %s", str));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof vnq;
    }

    public final int hashCode() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq zzc() {
        return ioq.S;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Boolean zzd() {
        return Boolean.FALSE;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Double zze() {
        return Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final String zzf() {
        return AbstractJsonLexerKt.NULL;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Iterator<ioq> zzh() {
        return null;
    }
}
