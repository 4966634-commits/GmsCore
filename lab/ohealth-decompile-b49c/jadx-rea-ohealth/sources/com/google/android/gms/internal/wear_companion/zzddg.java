package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import java.util.Arrays;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
final class zzddg extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzddj zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzddg(zzddj zzddjVar, int i, String str, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzddjVar;
        this.zzc = i;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzddg(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzddg) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WatchProfileInfo watchProfileInfo;
        WatchProfileInfo watchProfileInfo2;
        Object next;
        Object next2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzddj zzddjVar = this.zzb;
            String str = (String) CollectionsKt.firstOrNull(zzddjVar.zzc.zzd());
            if (str == null) {
                return Unit.INSTANCE;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format("temp_iccid_%s", Arrays.copyOf(new Object[]{Boxing.boxInt(zzddjVar.zzc.zzc())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            int iZzc = zzddjVar.zzc.zzc();
            String strZzf = zzddjVar.zzc.zzf();
            int i2 = this.zzc;
            String str3 = this.zzd;
            zzdcn zzdcnVar = new zzdcn(str2, iZzc, strZzf, str, false, i2, str3);
            WatchProfileInfo watchProfileInfoZzl = zzddj.zzl(zzddjVar, zzdcnVar);
            zzddj.zzm(zzddjVar, str3);
            WatchProfileInfo watchProfileInfoZzn = zzddj.zzn(zzddjVar, zzdcnVar.zze, str3);
            boolean z = false;
            boolean downloaded = watchProfileInfoZzn != null ? watchProfileInfoZzn.getDownloaded() : false;
            List list = (List) zzddjVar.zzj().get(str3);
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    WatchProfileInfo watchProfileInfo3 = (WatchProfileInfo) next2;
                    if (Intrinsics.areEqual(watchProfileInfo3.getIccid(), zzdcnVar.zzb) && !watchProfileInfo3.getDownloaded()) {
                        break;
                    }
                }
                watchProfileInfo = (WatchProfileInfo) next2;
            } else {
                watchProfileInfo = null;
            }
            if (watchProfileInfo != null && i2 == 2) {
                z = true;
            }
            if (downloaded || z) {
                String strZzd = zzdgx.zzd();
                if (Log.isLoggable(strZzd, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 81 + String.valueOf(z).length() + 30 + String.valueOf(downloaded).length());
                    sb.append("Skipping saving pending download cache with ");
                    sb.append(i2);
                    sb.append(" because profile downloading already ");
                    sb.append(z);
                    sb.append(" , profile downloaded already ");
                    sb.append(downloaded);
                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - strZzd.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(strZzd, it2.next());
                    }
                }
                return Unit.INSTANCE;
            }
            List list2 = (List) zzddjVar.zzj().get(str3);
            if (list2 != null) {
                Iterator it3 = list2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                    if (Intrinsics.areEqual(((WatchProfileInfo) next).getIccid(), watchProfileInfoZzl.getIccid())) {
                        break;
                    }
                }
                watchProfileInfo2 = (WatchProfileInfo) next;
            } else {
                watchProfileInfo2 = null;
            }
            if (watchProfileInfo2 == null) {
                List list3 = (List) zzddjVar.zzj().get(str3);
                if (list3 != null) {
                    Boxing.boxBoolean(list3.add(watchProfileInfoZzl));
                }
                BuildersKt__Builders_commonKt.launch$default(zzddjVar.zzh, null, null, new zzddf(zzddjVar, watchProfileInfoZzl, null), 3, null);
            } else {
                String strZzd2 = zzdgx.zzd();
                if (Log.isLoggable(strZzd2, 4)) {
                    StringBuilder sb2 = new StringBuilder(watchProfileInfo2.toString().length() + 39 + watchProfileInfoZzl.toString().length());
                    sb2.append("Updating a temp profile cache from ");
                    sb2.append(watchProfileInfo2);
                    sb2.append(" to ");
                    sb2.append(watchProfileInfoZzl);
                    Iterator<String> it4 = StringsKt.chunked(sb2.toString(), 4064 - strZzd2.length()).iterator();
                    while (it4.hasNext()) {
                        Log.i(strZzd2, it4.next());
                    }
                }
                List list4 = (List) zzddjVar.zzj().get(str3);
                if (list4 != null) {
                    Boxing.boxBoolean(list4.remove(watchProfileInfo2));
                }
                List list5 = (List) zzddjVar.zzj().get(str3);
                if (list5 != null) {
                    Boxing.boxBoolean(list5.add(watchProfileInfoZzl));
                }
            }
            zzddjVar.zzv(str3);
            zzdco zzdcoVar = zzddjVar.zzb;
            this.zza = 1;
            if (zzdcoVar.zza(zzdcnVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
