package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Node;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzeuc extends SuspendLambda implements Function3 {
    /* synthetic */ Object zza;
    /* synthetic */ Object zzb;

    public zzeuc(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzeuc zzeucVar = new zzeuc((Continuation) obj3);
        zzeucVar.zza = (Set) obj;
        zzeucVar.zzb = (Map) obj2;
        return zzeucVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Set set = (Set) this.zza;
        Map map = (Map) this.zzb;
        Set<Node> set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
        for (Node node : set2) {
            String id = node.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            boolean zIsNearby = node.isNearby();
            Boolean bool = (Boolean) map.get(node.getId());
            arrayList.add(new zzeub(id, zIsNearby, bool != null ? bool.booleanValue() : true));
        }
        return arrayList;
    }
}
