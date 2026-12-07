package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Node;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
final class zzeba extends SuspendLambda implements Function3 {
    public static final /* synthetic */ int zzc = 0;
    /* synthetic */ Object zza;
    /* synthetic */ Object zzb;

    public zzeba(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzeba zzebaVar = new zzeba((Continuation) obj3);
        zzebaVar.zza = (Set) obj;
        zzebaVar.zzb = (Set) obj2;
        return zzebaVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Set set = (Set) this.zza;
        Set set2 = (Set) this.zzb;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : set) {
            Node node = (Node) obj2;
            if (node.isNearby()) {
                Set set3 = set2;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    Iterator it = set3.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(node.getId(), ((Node) it.next()).getId())) {
                            break;
                        }
                    }
                }
                arrayList.add(obj2);
            }
        }
        Set set4 = set2;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : set4) {
            if (((Node) obj3).isNearby()) {
                arrayList2.add(obj3);
            }
        }
        if (set.isEmpty() && set2.isEmpty()) {
            string = "No reachable devices";
        } else {
            String strJoinToString$default = CollectionsKt.joinToString$default(set, null, null, null, 0, null, zzeaz.zza, 31, null);
            String strJoinToString$default2 = CollectionsKt.joinToString$default(set4, null, null, null, 0, null, zzeay.zza, 31, null);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoinToString$default).length() + 24 + String.valueOf(strJoinToString$default2).length() + 1);
            sb.append("capable: [");
            sb.append(strJoinToString$default);
            sb.append("]; adaptive: [");
            sb.append(strJoinToString$default2);
            sb.append("]");
            string = sb.toString();
        }
        return new zzeau(arrayList, arrayList2, string);
    }
}
