package com.google.android.libraries.wear.common.result;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zza {
    private final Object zza;

    public zza(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zza) && Intrinsics.areEqual(this.zza, ((zza) obj).zza);
    }

    public final int hashCode() {
        Object obj = this.zza;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        Object obj = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + 9);
        sb.append("Failure(");
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }

    public final Object zza() {
        return this.zza;
    }
}
