package com.google.android.libraries.wear.companion.accounts.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzi extends zzj {
    private final List zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzi(List accountsTransferred) {
        super(null);
        Intrinsics.checkNotNullParameter(accountsTransferred, "accountsTransferred");
        this.zza = accountsTransferred;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzi) && Intrinsics.areEqual(this.zza, ((zzi) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        List list = this.zza;
        StringBuilder sb = new StringBuilder(list.toString().length() + 29);
        sb.append("Success(accountsTransferred=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public final List zza() {
        return this.zza;
    }
}
