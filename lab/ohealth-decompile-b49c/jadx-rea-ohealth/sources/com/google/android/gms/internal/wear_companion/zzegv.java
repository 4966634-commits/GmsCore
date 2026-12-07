package com.google.android.gms.internal.wear_companion;

import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class zzegv implements Comparator {
    final /* synthetic */ Comparator zza;
    final /* synthetic */ Ref.ObjectRef zzb;

    public zzegv(Comparator comparator, Ref.ObjectRef objectRef) {
        this.zza = comparator;
        this.zzb = objectRef;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.zza.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        Ref.ObjectRef objectRef = this.zzb;
        return ComparisonsKt.compareValues((Comparable) ((Map) objectRef.element).get((zzegc) obj), (Comparable) ((Map) objectRef.element).get((zzegc) obj2));
    }
}
