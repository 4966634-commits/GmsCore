package com.google.android.libraries.wear.companion.accounts.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzg extends zzj {
    private final byte[] zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzg(byte[] smartSetupBytes) {
        super(null);
        Intrinsics.checkNotNullParameter(smartSetupBytes, "smartSetupBytes");
        this.zza = smartSetupBytes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzg) && Intrinsics.areEqual(this.zza, ((zzg) obj).zza);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zza);
    }

    public final String toString() {
        String string = Arrays.toString(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 30);
        sb.append("BytesPayload(smartSetupBytes=");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }

    public final byte[] zza() {
        return this.zza;
    }
}
