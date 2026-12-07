package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdby extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdbz zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdby(zzdbz zzdbzVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdbzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdby(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdby) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzb = obj;
        } else {
            ArrayList arrayList = new ArrayList();
            zzdbz zzdbzVar = this.zzb;
            zzdbv zzdbvVar = (zzdbv) zzdbzVar.zzb.get("telephony");
            zzdbv zzdbvVar2 = (zzdbv) zzdbzVar.zzb.get("fallback");
            if (zzdbvVar != null && zzdbvVar.zzb()) {
                String str = zzdbz.zze;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("Use telephony source for emergency number", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
                arrayList.addAll(zzdbvVar.zza());
            } else if (zzdbvVar2 != null && zzdbvVar2.zzb()) {
                String str2 = zzdbz.zze;
                if (Log.isLoggable(str2, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Use fallback source for emergency number", 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str2, it2.next());
                    }
                }
                arrayList.addAll(zzdbvVar2.zza());
            }
            if (arrayList.isEmpty()) {
                String str3 = zzdbz.zze;
                if (Log.isLoggable(str3, 5)) {
                    Iterator<String> it3 = StringsKt.chunked("no emergency data available", 4064 - str3.length()).iterator();
                    while (it3.hasNext()) {
                        Log.w(str3, it3.next());
                    }
                }
                return Unit.INSTANCE;
            }
            zzanq zzanqVarZza = zzant.zza();
            zzanqVarZza.zza(arrayList);
            zzjjo zzjjoVarZzR = zzanqVarZza.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzant zzantVar = (zzant) zzjjoVarZzR;
            String str4 = zzdbz.zze;
            if (Log.isLoggable(str4, 4)) {
                new StringBuilder(String.valueOf(zzantVar).length() + 31);
                Objects.toString(zzantVar);
                Iterator<String> it4 = StringsKt.chunked("Sending emergency number data: ".concat(String.valueOf(zzantVar)), 4064 - str4.length()).iterator();
                while (it4.hasNext()) {
                    Log.i(str4, it4.next());
                }
            }
            zzbji zzbjiVar = zzdbzVar.zzc;
            String strZza = zzano.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = zzantVar.zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            this.zza = 1;
            objZzb = zzbji.zzb(zzbjiVar, strZza, bArrZzah, null, false, this, 12, null);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((SuccessOrFailure) objZzb).isSuccess()) {
            String str5 = zzdbz.zze;
            if (Log.isLoggable(str5, 4)) {
                Iterator<String> it5 = StringsKt.chunked("Successfully sync emergency number data to companion devices", 4064 - str5.length()).iterator();
                while (it5.hasNext()) {
                    Log.i(str5, it5.next());
                }
            }
        } else {
            String str6 = zzdbz.zze;
            if (Log.isLoggable(str6, 5)) {
                Iterator<String> it6 = StringsKt.chunked("Failed to sync emergency number data to companion devices", 4064 - str6.length()).iterator();
                while (it6.hasNext()) {
                    Log.w(str6, it6.next());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
