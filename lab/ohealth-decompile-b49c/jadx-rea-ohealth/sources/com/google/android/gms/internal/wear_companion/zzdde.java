package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzdde extends SuspendLambda implements Function1 {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    final /* synthetic */ zzddj zze;
    final /* synthetic */ String zzf;
    final /* synthetic */ List zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdde(zzddj zzddjVar, String str, List list, Continuation continuation) {
        super(1, continuation);
        this.zze = zzddjVar;
        this.zzf = str;
        this.zzg = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzdde(this.zze, this.zzf, this.zzg, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzdde) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ad  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzc;
        List arrayList;
        List list;
        List list2;
        zzddj zzddjVar;
        Iterator it;
        zzddj zzddjVar2;
        Iterator it2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzd;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzddj zzddjVar3 = this.zze;
            zzddjVar3.zzj().clear();
            String str = this.zzf;
            zzddj.zzm(zzddjVar3, str);
            zzdco zzdcoVar = zzddjVar3.zzb;
            this.zzd = 1;
            objZzc = zzdcoVar.zzc(str, this);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
                list = (List) this.zzb;
                arrayList = (List) this.zza;
                ResultKt.throwOnFailure(obj);
                list2 = arrayList;
                zzddjVar = this.zze;
                it = list.iterator();
                while (it.hasNext()) {
                }
                zzddjVar2 = this.zze;
                it2 = list2.iterator();
                while (it2.hasNext()) {
                }
                return Unit.INSTANCE;
            }
            if (i != 3) {
                it2 = (Iterator) this.zzb;
                zzddjVar2 = (zzddj) this.zza;
                ResultKt.throwOnFailure(obj);
                while (it2.hasNext()) {
                    zzdcn zzdcnVar = (zzdcn) it2.next();
                    zzdco zzdcoVar2 = zzddjVar2.zzb;
                    this.zza = zzddjVar2;
                    this.zzb = it2;
                    this.zzc = null;
                    this.zzd = 4;
                    if (zzdcoVar2.zza(zzdcnVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            it = (Iterator) this.zzc;
            zzddjVar = (zzddj) this.zzb;
            list2 = (List) this.zza;
            ResultKt.throwOnFailure(obj);
            while (it.hasNext()) {
                zzdcn zzdcnVar2 = (zzdcn) it.next();
                zzdco zzdcoVar3 = zzddjVar.zzb;
                this.zza = list2;
                this.zzb = zzddjVar;
                this.zzc = it;
                this.zzd = 3;
                if (zzdcoVar3.zza(zzdcnVar2, this) == coroutine_suspended) {
                    break;
                }
            }
            zzddjVar2 = this.zze;
            it2 = list2.iterator();
            while (it2.hasNext()) {
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        objZzc = obj;
        arrayList = new ArrayList();
        for (Object obj2 : (Iterable) objZzc) {
            if (((zzdcn) obj2).zzg == 2) {
                arrayList.add(obj2);
            }
        }
        List list3 = this.zzg;
        String str2 = this.zzf;
        List<WatchProfileInfo> list4 = list3;
        int i2 = 10;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        for (WatchProfileInfo watchProfileInfo : list4) {
            int i3 = i2;
            arrayList2.add(new zzdcn(watchProfileInfo.getIccid(), watchProfileInfo.getCarrierId(), watchProfileInfo.getCarrierName(), watchProfileInfo.getMccMnc(), watchProfileInfo.getEnabled(), 1, str2));
            i2 = i3;
        }
        zzddj zzddjVar4 = this.zze;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, i2));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(zzddj.zzl(zzddjVar4, (zzdcn) it3.next()));
        }
        String strZzd = zzdgx.zzd();
        if (Log.isLoggable(strZzd, 4)) {
            int size = arrayList3.size();
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 57);
            sb.append("Refreshing profile cache with pending download item size ");
            sb.append(size);
            Iterator<String> it4 = StringsKt.chunked(sb.toString(), 4064 - strZzd.length()).iterator();
            while (it4.hasNext()) {
                Log.i(strZzd, it4.next());
            }
        }
        List list5 = (List) zzddjVar4.zzj().get(str2);
        if (list5 != null) {
            Boxing.boxBoolean(list5.addAll(arrayList3));
        }
        List list6 = (List) zzddjVar4.zzj().get(str2);
        if (list6 != null) {
            Boxing.boxBoolean(list6.addAll(list3));
        }
        zzddjVar4.zzv(str2);
        zzdco zzdcoVar4 = zzddjVar4.zzb;
        this.zza = arrayList;
        this.zzb = arrayList2;
        this.zzd = 2;
        if (zzdcoVar4.zzb(str2, this) != coroutine_suspended) {
            list = arrayList2;
            list2 = arrayList;
            zzddjVar = this.zze;
            it = list.iterator();
            while (it.hasNext()) {
            }
            zzddjVar2 = this.zze;
            it2 = list2.iterator();
            while (it2.hasNext()) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
