package com.google.android.gms.internal.wear_companion;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbpu {
    public static final zzbpt zza = new zzbpt(null);
    private static final zzbpu zzc = new zzbpu(new byte[0]);
    private final byte[] zzb;

    public zzbpu(byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.zzb = array;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbpu) {
            return Arrays.equals(this.zzb, ((zzbpu) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzb);
    }

    public final String toString() {
        byte[] bArr = this.zzb;
        new StringBuilder(String.valueOf(bArr).length() + 2);
        return "CA".concat(String.valueOf(bArr));
    }

    public final byte[] zza() {
        return this.zzb;
    }
}
