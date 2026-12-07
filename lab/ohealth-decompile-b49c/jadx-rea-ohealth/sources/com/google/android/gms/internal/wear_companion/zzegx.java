package com.google.android.gms.internal.wear_companion;

import java.util.Comparator;
import java.util.List;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class zzegx implements Comparator {
    final /* synthetic */ Comparator zza;
    final /* synthetic */ Ref.ObjectRef zzb;
    final /* synthetic */ List zzc;

    public zzegx(Comparator comparator, Ref.ObjectRef objectRef, List list) {
        this.zza = comparator;
        this.zzb = objectRef;
        this.zzc = list;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.zza.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        Ref.ObjectRef objectRef = this.zzb;
        Integer numValueOf = Integer.valueOf(((List) objectRef.element).indexOf((zzegc) obj));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(this.zzc.size());
        }
        Integer numValueOf2 = Integer.valueOf(((List) objectRef.element).indexOf((zzegc) obj2));
        Integer numValueOf3 = numValueOf2.intValue() >= 0 ? numValueOf2 : null;
        if (numValueOf3 == null) {
            numValueOf3 = Integer.valueOf(this.zzc.size());
        }
        return ComparisonsKt.compareValues(numValueOf, numValueOf3);
    }
}
