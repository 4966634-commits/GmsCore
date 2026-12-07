package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzehv {
    private zzehv() {
        throw null;
    }

    public final boolean zza(zzehw zzehwVar, zzehw zzehwVar2) {
        if (zzehwVar == zzehwVar2) {
            return true;
        }
        return zzehwVar != null && zzehwVar2 != null && Intrinsics.areEqual(zzehw.zzs(zzehwVar), zzehw.zzs(zzehwVar2)) && zzehw.zzz(zzehwVar, zzehwVar2) && zzehwVar.zzB(zzehwVar2);
    }

    public /* synthetic */ zzehv(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
