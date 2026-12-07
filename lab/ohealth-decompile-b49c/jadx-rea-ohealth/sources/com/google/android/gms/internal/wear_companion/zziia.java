package com.google.android.gms.internal.wear_companion;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* loaded from: classes3.dex */
public final class zziia implements Comparator {
    final /* synthetic */ int zza;

    public zziia(int i) {
        this.zza = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zzifg zzifgVar = (zzifg) obj;
        zzifg zzifgVar2 = (zzifg) obj2;
        return ComparisonsKt.compareValues(Integer.valueOf(zzifgVar.zzc() == -1 ? this.zza : zzifgVar.zzc()), Integer.valueOf(zzifgVar2.zzc() == -1 ? this.zza : zzifgVar2.zzc()));
    }
}
