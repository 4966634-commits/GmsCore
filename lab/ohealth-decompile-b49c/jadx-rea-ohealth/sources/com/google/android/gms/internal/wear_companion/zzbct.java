package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.jse;

/* loaded from: classes3.dex */
public final class zzbct {
    private final String zza;

    public zzbct(String str) {
        this.zza = (String) jse.s(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzbct.class != obj.getClass()) {
            return false;
        }
        return this.zza.equals(((zzbct) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}
