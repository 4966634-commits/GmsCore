package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzddh extends SuspendLambda implements Function1 {
    Object zza;
    int zzb;
    final /* synthetic */ zzdep zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzddj zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzddh(zzdep zzdepVar, String str, zzddj zzddjVar, Continuation continuation) {
        super(1, continuation);
        this.zzc = zzdepVar;
        this.zzd = str;
        this.zze = zzddjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzddh(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzddh) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x016c, code lost:
    
        if (r14.zzd(r1, r13) == r0) goto L54;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        WatchProfileInfo watchProfileInfo;
        WatchProfileInfo watchProfileInfo2;
        Object next;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzdep zzdepVar = this.zzc;
            if (StringsKt.isBlank(zzdepVar.zza())) {
                return Unit.INSTANCE;
            }
            String str = this.zzd;
            zzdcn zzdcnVar = new zzdcn(zzdepVar.zza(), zzdepVar.zze(), zzdepVar.zzb(), zzdepVar.zzd(), zzdepVar.zzc(), 1, str);
            zzddj zzddjVar = this.zze;
            WatchProfileInfo watchProfileInfoZzl = zzddj.zzl(zzddjVar, zzdcnVar);
            zzddj.zzm(zzddjVar, str);
            WatchProfileInfo watchProfileInfoZzn = zzddj.zzn(zzddjVar, zzdepVar.zzd(), str);
            if (watchProfileInfoZzn != null && !watchProfileInfoZzn.getDownloaded()) {
                String strZzd = zzdgx.zzd();
                if (Log.isLoggable(strZzd, 4)) {
                    new StringBuilder(watchProfileInfoZzn.toString().length() + 37);
                    watchProfileInfoZzn.toString();
                    Iterator<String> it = StringsKt.chunked("Deleting temp profile cache for ODSA ".concat(watchProfileInfoZzn.toString()), 4064 - strZzd.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(strZzd, it.next());
                    }
                }
                List list = (List) zzddjVar.zzj().get(str);
                if (list != null) {
                    Boxing.boxBoolean(list.remove(watchProfileInfoZzn));
                }
            }
            List list2 = (List) zzddjVar.zzj().get(str);
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (Intrinsics.areEqual(((WatchProfileInfo) next).getIccid(), zzdepVar.zza())) {
                        break;
                    }
                }
                watchProfileInfo = (WatchProfileInfo) next;
            } else {
                watchProfileInfo = null;
            }
            if (watchProfileInfo == null) {
                String strZzd2 = zzdgx.zzd();
                if (Log.isLoggable(strZzd2, 4)) {
                    new StringBuilder(watchProfileInfoZzl.toString().length() + 52);
                    watchProfileInfoZzl.toString();
                    Iterator<String> it3 = StringsKt.chunked("Saving profile cache from download success response ".concat(watchProfileInfoZzl.toString()), 4064 - strZzd2.length()).iterator();
                    while (it3.hasNext()) {
                        Log.i(strZzd2, it3.next());
                    }
                }
                List list3 = (List) zzddjVar.zzj().get(str);
                if (list3 != null) {
                    Boxing.boxBoolean(list3.add(watchProfileInfoZzl));
                }
            }
            zzddjVar.zzv(str);
            zzdco zzdcoVar = zzddjVar.zzb;
            this.zza = watchProfileInfoZzn;
            this.zzb = 1;
            if (zzdcoVar.zza(zzdcnVar, this) != coroutine_suspended) {
                watchProfileInfo2 = watchProfileInfoZzn;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        watchProfileInfo2 = (WatchProfileInfo) this.zza;
        ResultKt.throwOnFailure(obj);
        if (watchProfileInfo2 != null) {
            zzdco zzdcoVar2 = this.zze.zzb;
            String iccid = watchProfileInfo2.getIccid();
            this.zza = null;
            this.zzb = 2;
        }
        return Unit.INSTANCE;
    }
}
