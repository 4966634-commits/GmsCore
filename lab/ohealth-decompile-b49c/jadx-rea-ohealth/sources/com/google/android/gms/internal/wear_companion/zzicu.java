package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzicu extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzidf zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzicu(zzidf zzidfVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzidfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzicu zzicuVar = new zzicu(this.zzb, continuation);
        zzicuVar.zza = obj;
        return zzicuVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzicu) create((zziby) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zziby zzibyVar = (zziby) this.zza;
        zzidf zzidfVar = this.zzb;
        String[] strArr = zzidfVar.zzj;
        StringBuilder sb = new StringBuilder(String.valueOf(zzibyVar).length() + 2);
        sb.append("[");
        sb.append(zzibyVar);
        sb.append("]");
        zzbng.zzb(strArr, sb.toString());
        String[] strArr2 = zzidfVar.zzj;
        if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            zziby zzibyVar2 = zzidfVar.zzi;
            StringBuilder sb2 = new StringBuilder(String.valueOf(zzibyVar2).length() + 27 + String.valueOf(zzibyVar).length());
            sb2.append("Session state changed: ");
            sb2.append(zzibyVar2);
            sb2.append(" -> ");
            sb2.append(zzibyVar);
            for (String str : StringsKt.chunked(sb2.toString(), length)) {
                String str2 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb3.append(str2);
                sb3.append(" ");
                sb3.append(str);
                Log.d(strArr2[0], sb3.toString());
            }
        }
        zzidfVar.zzi = zzibyVar;
        if (zzibyVar.zzb()) {
            zzidfVar.zzx();
        }
        return Unit.INSTANCE;
    }
}
