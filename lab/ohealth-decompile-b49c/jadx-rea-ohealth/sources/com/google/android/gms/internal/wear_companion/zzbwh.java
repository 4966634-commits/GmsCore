package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbwh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbwq zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbwh(zzbwq zzbwqVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbwqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbwh(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbwh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZza = ((Result) obj).getZza();
        } else {
            zzhws zzhwsVar = this.zzb.zzd;
            this.zza = 1;
            objZza = zzhwsVar.zza(this);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (true == (objZza instanceof com.google.android.libraries.wear.common.result.zza)) {
            objZza = null;
        }
        List list = (List) objZza;
        if (list == null) {
            return MapsKt.emptyMap();
        }
        List<ConnectionConfiguration> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (ConnectionConfiguration connectionConfiguration : list2) {
            Pair pair = TuplesKt.to(connectionConfiguration.getNodeId(), connectionConfiguration.getConnectionDelayFilters());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
