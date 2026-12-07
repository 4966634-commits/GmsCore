package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.esim.EsimProfile;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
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
final class zzdib extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdic zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzbpe zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdib(zzdic zzdicVar, String str, String str2, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdicVar;
        this.zzc = str;
        this.zzd = str2;
        this.zze = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdib(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdib) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            this.zze.zzb(SuccessOrFailure.SUCCESS);
        } else {
            zzdic zzdicVar = this.zzb;
            List<EsimProfile> currentValue = zzdicVar.getInstalledProfiles().getCurrentValue();
            Object obj2 = null;
            if (currentValue != null) {
                List<EsimProfile> list = currentValue;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((EsimProfile) it.next()).getWatchInfo());
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                String str = this.zzc;
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.areEqual(((WatchProfileInfo) next).getIccid(), str)) {
                        obj2 = next;
                        break;
                    }
                }
                obj2 = (WatchProfileInfo) obj2;
            }
            if (obj2 != null) {
                zzdicVar.zzO.zza(this.zzc, this.zzd);
                this.zza = 1;
                if (zzdicVar.zzV(arrayList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.zze.zzb(SuccessOrFailure.SUCCESS);
            } else {
                String str2 = this.zzc;
                String[] strArr = zzdic.zzM;
                if (Log.isLoggable(strArr[0], 6)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 62);
                    sb.append("no profile with iccid ");
                    sb.append(str2);
                    sb.append(", ignore profile nickname update request");
                    for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                        String str4 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.e(strArr[0], sb2.toString());
                    }
                }
                this.zze.zzb(SuccessOrFailure.FAILURE);
            }
        }
        return Unit.INSTANCE;
    }
}
