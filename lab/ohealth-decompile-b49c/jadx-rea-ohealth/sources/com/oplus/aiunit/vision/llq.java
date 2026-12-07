package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class llq implements ioq {
    public final boolean i;

    public llq(Boolean bool) {
        if (bool == null) {
            this.i = false;
        } else {
            this.i = bool.booleanValue();
        }
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq a(String str, krr krrVar, List<ioq> list) {
        if ("toString".equals(str)) {
            return new woq(Boolean.toString(this.i));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.i), str));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof llq) && this.i == ((llq) obj).i;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.i).hashCode();
    }

    public final String toString() {
        return String.valueOf(this.i);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq zzc() {
        return new llq(Boolean.valueOf(this.i));
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Boolean zzd() {
        return Boolean.valueOf(this.i);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Double zze() {
        return Double.valueOf(this.i ? 1.0d : AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final String zzf() {
        return Boolean.toString(this.i);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Iterator<ioq> zzh() {
        return null;
    }
}
