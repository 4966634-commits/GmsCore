package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public interface zziiv {
    static /* synthetic */ Object zzm(zziiv zziivVar, String str, Integer num, List list, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return zziivVar.zzc(str, num, CollectionsKt.emptyList(), continuation);
    }

    Object zza(List list, String str, int i, Continuation continuation);

    Object zzb(String str, int i, Continuation continuation);

    Object zzc(String str, Integer num, List list, Continuation continuation);

    Object zzd(String str, Continuation continuation);

    Object zze(String str, int i, Continuation continuation);

    Object zzf(List list, List list2, Continuation continuation);
}
