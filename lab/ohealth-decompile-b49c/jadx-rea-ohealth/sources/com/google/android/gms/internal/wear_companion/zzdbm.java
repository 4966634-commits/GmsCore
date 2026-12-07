package com.google.android.gms.internal.wear_companion;

import androidx.annotation.Size;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdbm {
    private zzdbm() {
        throw null;
    }

    public final zzdbp zza(@Size(max = 23, min = 1) String tag, String prefix) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return new zzdbp(tag, prefix);
    }

    public /* synthetic */ zzdbm(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
