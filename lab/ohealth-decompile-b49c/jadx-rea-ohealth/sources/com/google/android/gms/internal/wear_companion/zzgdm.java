package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.ConnectionConfiguration;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzgdm extends SuspendLambda implements Function3 {
    /* synthetic */ Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzgdn zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgdm(zzgdn zzgdnVar, Continuation continuation) {
        super(3, continuation);
        this.zzc = zzgdnVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzgdm zzgdmVar = new zzgdm(this.zzc, (Continuation) obj3);
        zzgdmVar.zza = (List) obj;
        zzgdmVar.zzb = (Set) obj2;
        return zzgdmVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        List list = (List) this.zza;
        Set set = (Set) this.zzb;
        String[] strArr = this.zzc.zza;
        boolean z = false;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(set).length() + 17);
            Objects.toString(set);
            for (String str : StringsKt.chunked("Supported nodes: ".concat(String.valueOf(set)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z = true;
        } else {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (!CollectionsKt.contains(set, ((ConnectionConfiguration) it.next()).getNodeId())) {
                    break;
                }
            }
            z = true;
        }
        return Boxing.boxBoolean(z);
    }
}
