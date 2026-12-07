package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.util.Log;
import com.google.android.gms.wearable.ConsentClient;
import com.google.android.gms.wearable.ConsentInfo;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.optin.logging.LoggingConsentApi;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public final class zzflr implements LoggingConsentApi {
    private final zzcwp zza;
    private final zzbjd zzb;
    private final zzbji zzc;
    private final zzbuo zzd;
    private final zzbmi zze;
    private final boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private final zzboq zzj;
    private final ConsentClient.OnConsentChangedListener zzk;

    public zzflr(zzcwp consentManager, zzfyj rowLe, zzbjd dataClientReader, zzbji dataClientWriter, zzbuo auditRecording, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(consentManager, "consentManager");
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(auditRecording, "auditRecording");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = consentManager;
        this.zzb = dataClientReader;
        this.zzc = dataClientWriter;
        this.zzd = auditRecording;
        this.zze = mainCoroutineDispatcher;
        this.zzf = rowLe.zza();
        this.zzg = true;
        this.zzj = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfli
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzflr.zzp(this.zza);
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzflg
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzflr.zzq(this.zza);
            }
        }, Boolean.FALSE);
        this.zzk = new ConsentClient.OnConsentChangedListener() { // from class: com.google.android.gms.internal.wear_companion.zzflh
            @Override // com.google.android.gms.wearable.ConsentClient.OnConsentChangedListener
            public final /* synthetic */ void onConsentChanged(ConsentInfo consentInfo) {
                zzflr.zzr(this.zza, consentInfo);
            }
        };
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null))), null, null, new zzflf(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzA(boolean z, Continuation continuation) {
        zzfll zzfllVar;
        if (continuation instanceof zzfll) {
            zzfllVar = (zzfll) continuation;
            int i = zzfllVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfllVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzfllVar = new zzfll(this, continuation);
            }
        }
        Object obj = zzfllVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfllVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzbuo zzbuoVar = this.zzd;
            zzco zzcoVar = zzco.DIAGNOSTIC_LOGGING;
            zzck zzckVar = z ? zzck.ADDED : zzck.REMOVED;
            zzfllVar.zza = z;
            zzfllVar.zzd = 1;
            if (zzbuoVar.zzb(zzcoVar, zzckVar, null, zzfllVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = zzfllVar.zza;
            ResultKt.throwOnFailure(obj);
        }
        this.zzj.zzb(Boxing.boxBoolean(z));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzp(zzflr zzflrVar) {
        zzflrVar.zzt(true);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzq(zzflr zzflrVar) {
        zzflrVar.zzt(false);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void zzr(zzflr zzflrVar, ConsentInfo consentInfo) {
        Intrinsics.checkNotNull(consentInfo);
        zzflrVar.zzv(consentInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzs(boolean z) {
        String str = zzfls.zza;
        if (Log.isLoggable(str, 4)) {
            boolean z2 = this.zzg;
            StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 21 + String.valueOf(z).length());
            sb.append("Gms consent mode ");
            sb.append(z2);
            sb.append(" -> ");
            sb.append(z);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzg = z;
        zzw();
    }

    private final void zzt(boolean z) {
        String str = zzfls.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            boolean z2 = this.zzh;
            StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 22 + String.valueOf(z).length());
            sb.append("Stream subscribed ");
            sb.append(z2);
            sb.append(" -> ");
            sb.append(z);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zzh = z;
        zzw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzu(boolean z) {
        String str = zzfls.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            boolean z2 = this.zzi;
            StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 24 + String.valueOf(z).length());
            sb.append("Listener registered ");
            sb.append(z2);
            sb.append(" -> ");
            sb.append(z);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zzi = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzv(ConsentInfo consentInfo) {
        boolean zHasOptIn = consentInfo.hasOptIn(1);
        String str = zzfls.zza;
        if (Log.isLoggable(str, 4)) {
            Object objZza = this.zzj.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(objZza).length() + 21 + String.valueOf(zHasOptIn).length());
            sb.append("Consents changed ");
            sb.append(objZza);
            sb.append(" -> ");
            sb.append(zHasOptIn);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzj.zzb(Boolean.valueOf(zHasOptIn));
    }

    @SuppressLint({"RestrictedApi"})
    private final void zzw() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze.zza()), null, null, new zzflp(this, null), 3, null);
    }

    private final SingleValueStream zzx(boolean z) {
        zzs(false);
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze.zza().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null))), null, null, new zzflo(this, z, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzy(Function1 function1, Continuation continuation) {
        zzflq zzflqVar;
        if (continuation instanceof zzflq) {
            zzflqVar = (zzflq) continuation;
            int i = zzflqVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzflqVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzflqVar = new zzflq(this, continuation);
            }
        }
        zzflq zzflqVar2 = zzflqVar;
        Object objZzz = zzflqVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzflqVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzz);
            zzflqVar2.zza = function1;
            zzflqVar2.zzd = 1;
            objZzz = zzz(zzflqVar2);
            if (objZzz != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzz);
            return objZzz;
        }
        function1 = (Function1) zzflqVar2.zza;
        ResultKt.throwOnFailure(objZzz);
        zzanl zzanlVarZza = ((zzank) function1.invoke(objZzz)).zza();
        String str = zzfls.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(zzanlVarZza.toString().length() + 18);
            zzanlVarZza.toString();
            Iterator<String> it = StringsKt.chunked("Setting consents: ".concat(zzanlVarZza.toString()), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzbji zzbjiVar = this.zzc;
        byte[] bArrZza = zzanlVarZza.zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        zzflqVar2.zza = null;
        zzflqVar2.zzd = 2;
        Object objZzb = zzbji.zzb(zzbjiVar, "/system_logging/settings", bArrZza, null, false, zzflqVar2, 12, null);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r6 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzz(Continuation continuation) {
        zzflj zzfljVar;
        if (continuation instanceof zzflj) {
            zzfljVar = (zzflj) continuation;
            int i = zzfljVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfljVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzfljVar = new zzflj(this, continuation);
            }
        }
        Object objZzg = zzfljVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfljVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzg);
            zzbjd zzbjdVar = this.zzb;
            zzfljVar.zzc = 1;
            objZzg = zzbjdVar.zzg("/system_logging/settings", zzfljVar);
            if (objZzg != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzg);
            Intrinsics.checkNotNullExpressionValue(objZzg, "consumeOnly(...)");
            return objZzg;
        }
        ResultKt.throwOnFailure(objZzg);
        zzflk zzflkVar = new zzflk(null);
        zzfljVar.zzc = 2;
        objZzg = ((zzbja) objZzg).zzf(zzflkVar, zzfljVar);
    }

    @Override // com.google.android.libraries.wear.companion.optin.logging.LoggingConsentApi
    public final ValueStream<Boolean> hasReportingConsent() {
        return this.zzj.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.optin.logging.LoggingConsentApi
    public final SingleValueStream<SuccessOrFailure> requestReportingConsentOptIn() {
        return zzx(true);
    }

    @Override // com.google.android.libraries.wear.companion.optin.logging.LoggingConsentApi
    public final SingleValueStream<SuccessOrFailure> requestReportingConsentOptOut() {
        return zzx(false);
    }

    public final boolean zza() {
        return this.zzg;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Continuation continuation) {
        zzflm zzflmVar;
        zzbjh zzbjhVarZzd;
        SuccessOrFailure successOrFailure;
        if (continuation instanceof zzflm) {
            zzflmVar = (zzflm) continuation;
            int i = zzflmVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzflmVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzflmVar = new zzflm(this, continuation);
            }
        }
        Object objZzc = zzflmVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzflmVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzs(true);
            zzbjhVarZzd = zzbjh.zza.zza().zzd("/system_logging/settings");
            zzbuo zzbuoVar = this.zzd;
            zzco zzcoVar = zzco.DIAGNOSTIC_LOGGING;
            zzflmVar.zza = zzbjhVarZzd;
            zzflmVar.zzd = 1;
            objZzc = zzbuoVar.zzc(zzcoVar, zzflmVar);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            successOrFailure = (SuccessOrFailure) zzflmVar.zza;
            ResultKt.throwOnFailure(objZzc);
            return successOrFailure.and((SuccessOrFailure) objZzc);
        }
        zzbjhVarZzd = (zzbjh) zzflmVar.zza;
        ResultKt.throwOnFailure(objZzc);
        zzbji zzbjiVar = this.zzc;
        SuccessOrFailure successOrFailure2 = (SuccessOrFailure) objZzc;
        zzflmVar.zza = successOrFailure2;
        zzflmVar.zzd = 2;
        Object objZzd = zzbjiVar.zzd(zzbjhVarZzd, zzflmVar);
        if (objZzd != coroutine_suspended) {
            objZzc = objZzd;
            successOrFailure = successOrFailure2;
            return successOrFailure.and((SuccessOrFailure) objZzc);
        }
        return coroutine_suspended;
    }
}
