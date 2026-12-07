package com.google.android.gms.internal.wear_companion;

import androidx.annotation.Size;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbnf {
    private zzbnf() {
        throw null;
    }

    public final String[] zza(@Size(max = 23, min = 1) String tag, String prefix) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        String[] strArr = {zzbne.zzb(tag), prefix};
        zzbng.zzc(strArr);
        return strArr;
    }

    public /* synthetic */ zzbnf(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
