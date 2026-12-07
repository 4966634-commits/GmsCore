package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcll {
    public static final String zza(zzbpo state, zzbpp zzbppVar) {
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = new StringBuilder(state.zza());
        if (zzbppVar != null && state == zzbpo.zzb) {
            sb.append("-".concat(String.valueOf(zzbppVar.zza())));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String zzb(zzbpo state, zzbpp zzbppVar) {
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = new StringBuilder();
        if (zzbppVar != null && !StringsKt.isBlank(zza(state, zzbppVar))) {
            sb.append(" with ");
            sb.append(zzbppVar.zzb());
        }
        sb.append(".");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
