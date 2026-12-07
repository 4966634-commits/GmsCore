package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzdti extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;

    public zzdti(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdti zzdtiVar = new zzdti(continuation);
        zzdtiVar.zza = obj;
        return zzdtiVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdti) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbjb zzbjbVar = (zzbjb) this.zza;
        if (zzbjbVar == null) {
            String str = zzdtq.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Could not find supported lock screens data item", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            return Boxing.boxBoolean(false);
        }
        try {
            com.google.android.clockwork.api.common.settings.zzcj zzcjVarZzb = com.google.android.clockwork.api.common.settings.zzcj.zzb(zzbjbVar.zzb());
            Intrinsics.checkNotNullExpressionValue(zzcjVarZzb, "parseFrom(...)");
            List listZza = zzcjVarZzb.zza();
            Intrinsics.checkNotNullExpressionValue(listZza, "getSupportedLockScreenTypesList(...)");
            boolean z = !listZza.isEmpty();
            String str2 = zzdtq.zza;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 28);
                sb.append("Is configuration supported: ");
                sb.append(z);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            return Boxing.boxBoolean(z);
        } catch (zzjkj unused) {
            String str3 = zzdtq.zza;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Could not parse lock screens data item", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str3, it3.next());
                }
            }
            return Boxing.boxBoolean(false);
        }
    }
}
