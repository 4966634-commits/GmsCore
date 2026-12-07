package com.google.android.gms.internal.wear_companion;

import android.util.Base64;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzecm extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzedm zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzecm(zzedm zzedmVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzedmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzecm zzecmVar = new zzecm(this.zzc, continuation);
        zzecmVar.zzb = obj;
        return zzecmVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzecm) create((zzwd) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzwd zzwdVar;
        Object zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            zzwdVar = (zzwd) this.zzb;
            ResultKt.throwOnFailure(obj);
            zza = ((Result) obj).getZza();
        } else {
            ResultKt.throwOnFailure(obj);
            zzwd zzwdVar2 = (zzwd) this.zzb;
            zzedm zzedmVar = this.zzc;
            String str = zzedm.zzn;
            if (Log.isLoggable(str, 4)) {
                String strZza = zzwdVar2.zza();
                String id = zzedmVar.zzb.getId();
                StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 34 + String.valueOf(id).length());
                sb.append("Sending update for token=");
                sb.append(strZza);
                sb.append(" to node ");
                sb.append(id);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            nkm<Integer> nkmVarSendMessage = zzedmVar.zzc.sendMessage(zzedmVar.zzb.getId(), zzsi.zza.zza(), zzwdVar2.zzah());
            Intrinsics.checkNotNullExpressionValue(nkmVarSendMessage, "sendMessage(...)");
            this.zzb = zzwdVar2;
            this.zza = 1;
            Object objZzc = zzbiy.zzc(nkmVarSendMessage, this);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzwdVar = zzwdVar2;
            zza = objZzc;
        }
        zzedm zzedmVar2 = this.zzc;
        if (Result.m4803isSuccessimpl(zza)) {
            Integer num = (Integer) zza;
            zzeke zzekeVar = zzedmVar2.zzh;
            zzwb zzwbVar = (zzwb) zzwdVar.zzas();
            zzwbVar.zzc();
            Map mapZzd = zzwbVar.zzd();
            Intrinsics.checkNotNullExpressionValue(mapZzd, "getMediaAssetsMap(...)");
            Iterator it2 = mapZzd.entrySet().iterator();
            while (it2.hasNext()) {
                zzwbVar.zze((String) ((Map.Entry) it2.next()).getKey(), zzjhx.zzb);
            }
            zzjjo zzjjoVarZzR = zzwbVar.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            byte[] bArrZzah = ((zzwd) zzjjoVarZzR).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            String strEncodeToString = Base64.encodeToString(bArrZzah, 2);
            StringBuilder sb2 = new StringBuilder(String.valueOf(num).length() + 31 + String.valueOf(strEncodeToString).length());
            sb2.append("Sent MediaUpdate (messageId=");
            sb2.append(num);
            sb2.append("):\n");
            sb2.append(strEncodeToString);
            zzekeVar.zza(sb2.toString());
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str2 = zzedm.zzn;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Failed to send MediaUpdate to node ".concat(String.valueOf(zzedmVar2.zzb.getId())), 4064 - str2.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str2, it3.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
