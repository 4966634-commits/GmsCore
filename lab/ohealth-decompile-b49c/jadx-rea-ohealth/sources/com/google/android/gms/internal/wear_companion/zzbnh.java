package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbnh {
    private zzbnh() {
        throw null;
    }

    public final String zza(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "class");
        if (StringsKt.isBlank(cls.getSimpleName())) {
            throw new IllegalArgumentException("Class must have a name");
        }
        String simpleName = cls.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        String strZzb = zzbne.zzb(simpleName);
        zzbni.zzb(strZzb);
        return strZzb;
    }

    public /* synthetic */ zzbnh(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
