package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.selects.OnTimeoutKt;
import kotlinx.coroutines.selects.SelectImplementation;

/* loaded from: classes3.dex */
final class zzikw extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zziky zzc;
    final /* synthetic */ CoroutineScope zzd;
    final /* synthetic */ zzrk zze;
    final /* synthetic */ String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzikw(zziky zzikyVar, CoroutineScope coroutineScope, zzrk zzrkVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzikyVar;
        this.zzd = coroutineScope;
        this.zze = zzrkVar;
        this.zzf = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzikw zzikwVar = new zzikw(this.zzc, this.zzd, this.zze, this.zzf, continuation);
        zzikwVar.zzb = obj;
        return zzikwVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzikw) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Object objZzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzbjb zzbjbVar = (zzbjb) this.zzb;
            if (zzbjbVar != null) {
                String[] strArr = this.zzc.zzf;
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str : StringsKt.chunked("Licenses data item already present", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.i(strArr[0], sb.toString());
                    }
                }
                return Result.m4794boximpl(zzbjbVar);
            }
            zziky zzikyVar = this.zzc;
            String[] strArr2 = zzikyVar.zzf;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str3 : StringsKt.chunked("Data item not found, requesting licenses from watch ", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.i(strArr2[0], sb2.toString());
                }
            }
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(this.zzd, null, null, new zzikv(zzikyVar, this.zzf, null), 3, null);
            zzbla zzblaVar = zzikyVar.zzc;
            if (zzblaVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageClient");
                zzblaVar = null;
            }
            String str5 = zzikyVar.zze;
            String strZza = zzrb.zzd.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = this.zze.zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            this.zzb = deferredAsync$default;
            this.zza = 1;
            objZzd = zzbla.zzd(zzblaVar, str5, strZza, bArrZzah, null, this, 8, null);
            if (objZzd != coroutine_suspended) {
            }
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        Deferred deferred = (Deferred) this.zzb;
        ResultKt.throwOnFailure(obj);
        deferredAsync$default = deferred;
        objZzd = obj;
        byte[] bArr = (byte[]) objZzd;
        if (bArr != null) {
            zziky zzikyVar2 = this.zzc;
            try {
                zzrn zzrnVarZzb = zzrn.zzb(bArr);
                Intrinsics.checkNotNullExpressionValue(zzrnVarZzb, "parseFrom(...)");
                String[] strArr3 = zzikyVar2.zzf;
                if (Log.isLoggable(strArr3[0], 4)) {
                    int length = (4063 - strArr3[1].length()) - strArr3[0].length();
                    boolean zZza = zzrnVarZzb.zza();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(zZza).length() + 17);
                    sb3.append("Response result: ");
                    sb3.append(zZza);
                    for (String str6 : StringsKt.chunked(sb3.toString(), length)) {
                        String str7 = strArr3[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb4.append(str7);
                        sb4.append(" ");
                        sb4.append(str6);
                        Log.i(strArr3[0], sb4.toString());
                    }
                }
                if (zzrnVarZzb.zza()) {
                    SelectImplementation selectImplementation = new SelectImplementation(getContext());
                    OnTimeoutKt.onTimeout(selectImplementation, Duration.m6252toLongimpl(zziky.zzg, DurationUnit.MILLISECONDS), new zzikt(zzikyVar2, deferredAsync$default, null));
                    selectImplementation.invoke(deferredAsync$default.getOnAwait(), new zziku(null));
                    this.zzb = null;
                    this.zza = 2;
                    Object objDoSelect = selectImplementation.doSelect(this);
                    return objDoSelect == coroutine_suspended ? coroutine_suspended : objDoSelect;
                }
            } catch (zzjkj unused) {
                String[] strArr4 = zzikyVar2.zzf;
                if (Log.isLoggable(strArr4[0], 6)) {
                    for (String str8 : StringsKt.chunked("Failed to parse response", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                        String str9 = strArr4[1];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                        sb5.append(str9);
                        sb5.append(" ");
                        sb5.append(str8);
                        Log.e(strArr4[0], sb5.toString());
                    }
                }
            }
        } else {
            String[] strArr5 = this.zzc.zzf;
            if (Log.isLoggable(strArr5[0], 6)) {
                for (String str10 : StringsKt.chunked("No response received", (4063 - strArr5[1].length()) - strArr5[0].length())) {
                    String str11 = strArr5[1];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                    sb6.append(str11);
                    sb6.append(" ");
                    sb6.append(str10);
                    Log.e(strArr5[0], sb6.toString());
                }
            }
        }
        Job.DefaultImpls.cancel$default((Job) deferredAsync$default, (CancellationException) null, 1, (Object) null);
        return Result.m4794boximpl(Result.INSTANCE.createFailure(Unit.INSTANCE));
    }
}
