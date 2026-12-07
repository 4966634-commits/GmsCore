package com.google.android.libraries.wear.companion.esim.provisioning.odsa;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzr extends zzt {
    private final List zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(List intervalSeconds) {
        super(null);
        Intrinsics.checkNotNullParameter(intervalSeconds, "intervalSeconds");
        this.zza = intervalSeconds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzr) && Intrinsics.areEqual(this.zza, ((zzr) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        String strJoinToString$default = CollectionsKt.joinToString$default(this.zza, null, null, null, 0, null, null, 63, null);
        StringBuilder sb = new StringBuilder(String.valueOf(strJoinToString$default).length() + 21);
        sb.append("Custom [intervals = ");
        sb.append(strJoinToString$default);
        sb.append("]");
        return sb.toString();
    }

    public final List zza() {
        return this.zza;
    }
}
