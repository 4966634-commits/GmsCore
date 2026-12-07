package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.esim.EsimProfile;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzdga extends SuspendLambda implements Function3 {
    int zza;
    /* synthetic */ Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzdgc zzd;
    final /* synthetic */ Watch zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdga(zzdgc zzdgcVar, Watch watch, Continuation continuation) {
        super(3, continuation);
        this.zzd = zzdgcVar;
        this.zze = watch;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzdga zzdgaVar = new zzdga(this.zzd, this.zze, (Continuation) obj3);
        zzdgaVar.zzb = (Map) obj;
        zzdgaVar.zzc = (List) obj2;
        return zzdgaVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            list = (List) this.zzc;
            map = (Map) this.zzb;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            map = (Map) this.zzb;
            List list2 = (List) this.zzc;
            String[] strArr = zzdgc.zzl;
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(map).length() + 53 + String.valueOf(list2).length() + 1);
                sb.append("Received new device info map: ");
                sb.append(map);
                sb.append(" & installed profiles: ");
                sb.append(list2);
                sb.append(" ");
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.d(strArr[0], sb2.toString());
                }
            }
            zzdmf zzdmfVar = this.zzd.zzd;
            List list3 = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((EsimProfile) it.next()).getWatchInfo().getIccid());
            }
            Set set = CollectionsKt.toSet(arrayList);
            this.zzb = map;
            this.zzc = list2;
            this.zza = 1;
            if (zzdmfVar.zzc(set, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = list2;
        }
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) map.get(this.zze.getPeerId());
        String internalModelCode = esimDeviceInfo != null ? esimDeviceInfo.getInternalModelCode() : null;
        zzdgc zzdgcVar = this.zzd;
        return new Pair(list, com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(internalModelCode, zzdgcVar.zzg.getZza(), zzdgcVar.zzg.getZzb()));
    }
}
