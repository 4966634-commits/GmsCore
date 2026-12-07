package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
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
final class zzddb extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzddj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzddb(zzddj zzddjVar, String str, String str2, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzddjVar;
        this.zzc = str;
        this.zzd = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzddb(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzddb) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzddj zzddjVar = this.zzb;
            String str = this.zzc;
            List listZzt = zzddj.zzt(zzddjVar, str);
            String str2 = this.zzd;
            Iterator it = listZzt.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((WatchProfileInfo) next).getIccid(), str2)) {
                    break;
                }
            }
            WatchProfileInfo watchProfileInfo = (WatchProfileInfo) next;
            String strZzd = zzdgx.zzd();
            if (Log.isLoggable(strZzd, 4)) {
                new StringBuilder(String.valueOf(watchProfileInfo).length() + 23);
                Objects.toString(watchProfileInfo);
                Iterator<String> it2 = StringsKt.chunked("Deleting profile cache ".concat(String.valueOf(watchProfileInfo)), 4064 - strZzd.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(strZzd, it2.next());
                }
            }
            if (watchProfileInfo != null) {
                Boxing.boxBoolean(zzddj.zzt(zzddjVar, str).remove(watchProfileInfo));
            }
            zzddjVar.zzv(str);
            zzdco zzdcoVar = zzddjVar.zzb;
            this.zza = 1;
            if (zzdcoVar.zzd(str2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
