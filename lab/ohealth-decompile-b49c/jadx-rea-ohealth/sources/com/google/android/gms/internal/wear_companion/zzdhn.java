package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.EsimProfile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdhn extends SuspendLambda implements Function2 {
    final /* synthetic */ zzdic zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdhn(zzdic zzdicVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzdicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdhn(this.zza, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdhn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzdic zzdicVar = this.zza;
        zzdey zzdeyVar = zzdicVar.zzb;
        String str = zzdicVar.zzD;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeId");
            str = null;
        }
        zzdeyVar.zzb(str, zzdicVar.zzn);
        String[] strArr = zzdic.zzM;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str2 : StringsKt.chunked("Start listening to carrier mismatched & watch profiles change, refresh enabled profile", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
        List<EsimProfile> currentValue = zzdicVar.getInstalledProfiles().getCurrentValue();
        if (currentValue != null) {
            List<EsimProfile> list = currentValue;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((EsimProfile) it.next()).getWatchInfo());
            }
            zzdicVar.zzZ(arrayList);
        }
        return Unit.INSTANCE;
    }
}
