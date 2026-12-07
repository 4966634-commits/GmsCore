package com.google.android.libraries.wear.companion.watch.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbkz;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzhxg;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzln;
import com.google.android.gms.internal.wear_companion.zzlp;
import com.google.android.gms.internal.wear_companion.zzlq;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.UnpairError;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes4.dex */
public final class zzp implements zzhxg {
    public static final zzi zza = new zzi(null);
    private static final String zzd;
    private static final long zze;
    private static final long zzf;
    private final zzbkz zzb;
    private final zzbla zzc;

    static {
        String strZzb = zzbne.zzb("FactoryResetController");
        zzbni.zzb(strZzb);
        zzd = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        zze = DurationKt.toDuration(10, durationUnit);
        zzf = DurationKt.toDuration(60, durationUnit);
    }

    public zzp(zzbkz messageClientReceiver, zzbla messageClientSender) {
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        this.zzb = messageClientReceiver;
        this.zzc = messageClientSender;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(String str, boolean z, boolean z2, boolean z3, Continuation continuation) {
        zzj zzjVar;
        if (continuation instanceof zzj) {
            zzjVar = (zzj) continuation;
            int i = zzjVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzjVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzjVar = new zzj(this, continuation);
            }
        }
        Object result = zzjVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzjVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(result);
            zzjVar.zzd = str;
            zzjVar.zzc = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(zzjVar), 1);
            cancellableContinuationImpl.initCancellability();
            zzm zzmVar = new zzm(str, this, cancellableContinuationImpl);
            this.zzb.zza("companion_unpaired", zzmVar);
            zzlp zzlpVarZza = zzlq.zza();
            zzlpVarZza.zza(z);
            zzlpVarZza.zzb(z2);
            zzlpVarZza.zzc(z3);
            zzjjo zzjjoVarZzR = zzlpVarZza.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzbla zzblaVar = this.zzc;
            String strZza = zzln.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = ((zzlq) zzjjoVarZzR).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzbla.zzb(zzblaVar, str, strZza, bArrZzah, null, 8, null);
            String str2 = zzd;
            if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45 + String.valueOf(z).length() + 25);
                sb.append("Factory reset RPC sent to ");
                sb.append(str);
                sb.append(", eraseEsim set to ");
                sb.append(z);
                sb.append(". Awaiting acknowledgment");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str2, it.next());
                }
            }
            cancellableContinuationImpl.invokeOnCancellation(new zzk(this, zzmVar));
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(zzjVar);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(result);
        }
        return ((Result) result).getZza();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // com.google.android.gms.internal.wear_companion.zzhxg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, boolean z, boolean z2, boolean z3, Continuation continuation) {
        zzn zznVar;
        if (continuation instanceof zzn) {
            zznVar = (zzn) continuation;
            int i = zznVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zznVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zznVar = new zzn(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zznVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zznVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            String str2 = zzd;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("Factory resetting ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            long j = z3 ? zzf : zze;
            zzo zzoVar = new zzo(this, str, z, z2, z3, null);
            zznVar.zzc = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzoVar, zznVar);
            if (objM6363withTimeoutOrNullKLykuaI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
        }
        Result result = (Result) objM6363withTimeoutOrNullKLykuaI;
        return result != null ? result.getZza() : Result.INSTANCE.createFailure(UnpairError.UNKNOWN);
    }
}
