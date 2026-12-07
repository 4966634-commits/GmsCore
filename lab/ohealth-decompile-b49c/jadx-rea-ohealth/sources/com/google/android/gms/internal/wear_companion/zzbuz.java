package com.google.android.gms.internal.wear_companion;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbuz {
    public static final boolean zza(zzbuv zzbuvVar) {
        Intrinsics.checkNotNullParameter(zzbuvVar, "<this>");
        int i = zzbuy.zza[zzbuvVar.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        if (i == 3) {
            return false;
        }
        if (i == 4) {
            return true;
        }
        if (i == 5) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
