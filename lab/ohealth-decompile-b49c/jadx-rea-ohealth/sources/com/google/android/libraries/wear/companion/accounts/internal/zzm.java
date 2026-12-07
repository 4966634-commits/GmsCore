package com.google.android.libraries.wear.companion.accounts.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzm extends zzo {
    private final byte[] zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(byte[] bytes) {
        super(null);
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.zza = bytes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzm) && Intrinsics.areEqual(this.zza, ((zzm) obj).zza);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zza);
    }

    public final String toString() {
        String string = Arrays.toString(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 20);
        sb.append("BytesPayload(bytes=");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }

    public final byte[] zza() {
        return this.zza;
    }
}
