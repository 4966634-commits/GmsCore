package com.google.android.gms.internal.wear_companion;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* loaded from: classes3.dex */
public final class zzegu implements Comparator {
    final /* synthetic */ Comparator zza;

    public zzegu(Comparator comparator) {
        this.zza = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.zza.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        zzegc zzegcVar = (zzegc) obj;
        zzwr zzwrVarZzk = zzegcVar.zzk();
        zzwr zzwrVar = zzwr.STATE_READY;
        zzegc zzegcVar2 = (zzegc) obj2;
        return ComparisonsKt.compareValues(Boolean.valueOf(zzwrVarZzk == zzwrVar || zzegcVar.zzk() == zzwr.STATE_BUFFERING), Boolean.valueOf(zzegcVar2.zzk() == zzwrVar || zzegcVar2.zzk() == zzwr.STATE_BUFFERING));
    }
}
