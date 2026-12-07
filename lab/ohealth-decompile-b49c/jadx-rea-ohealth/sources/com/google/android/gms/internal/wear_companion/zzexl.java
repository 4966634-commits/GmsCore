package com.google.android.gms.internal.wear_companion;

import android.service.notification.StatusBarNotification;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzexl extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzexn zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzexl(zzexn zzexnVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzexnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzexl(this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzexl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if (r7 != r0) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Map map;
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzbjd zzbjdVar = this.zzd.zzf;
            this.zzc = 1;
            obj = zzbjdVar.zzd("/bridger/", this);
        } else {
            if (i != 1) {
                it = (Iterator) this.zzb;
                map = (Map) this.zza;
                ResultKt.throwOnFailure(obj);
                while (it.hasNext()) {
                    String str = (String) map.get((String) it.next());
                    zzbjf zzbjfVarZza = zzbjh.zza.zza();
                    Intrinsics.checkNotNull(str);
                    zzbjh zzbjhVarZzd = zzbjfVarZza.zzd(str);
                    zzbji zzbjiVar = this.zzd.zzc;
                    this.zza = map;
                    this.zzb = it;
                    this.zzc = 2;
                    if (zzbjiVar.zzd(zzbjhVarZzd, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        List listZzb = ((zzbja) obj).zzb();
        if (listZzb == null) {
            return Unit.INSTANCE;
        }
        List<zzbjb> list = listZzb;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (zzbjb zzbjbVar : list) {
            zzfbc zzfbcVar = zzfbd.zza;
            String strZzd = zzbjbVar.zzd();
            Intrinsics.checkNotNull(strZzd);
            arrayList.add(TuplesKt.to(zzfbcVar.zza(strZzd), zzbjbVar.zzd()));
        }
        map = MapsKt.toMap(arrayList);
        StatusBarNotification[] statusBarNotificationArrZza = this.zzd.zzb.zza();
        ArrayList arrayList2 = new ArrayList(statusBarNotificationArrZza.length);
        for (StatusBarNotification statusBarNotification : statusBarNotificationArrZza) {
            arrayList2.add(statusBarNotification.getKey());
        }
        Set setMinus = SetsKt.minus(map.keySet(), (Iterable) arrayList2);
        String str2 = zzexo.zza;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(String.valueOf(setMinus).length() + 43);
            Objects.toString(setMinus);
            Iterator<String> it2 = StringsKt.chunked("Removing orphaned notification data items: ".concat(String.valueOf(setMinus)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        it = setMinus.iterator();
        while (it.hasNext()) {
        }
        return Unit.INSTANCE;
    }
}
