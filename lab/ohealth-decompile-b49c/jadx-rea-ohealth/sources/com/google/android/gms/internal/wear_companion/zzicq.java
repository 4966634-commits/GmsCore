package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.ActorKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzicq implements zziba {
    private static final zzibz zza = new zzibz(null);
    private static final long zzx;
    private final String zzb;
    private final zzcow zzc;
    private final CoroutineDispatcher zzd;
    private final CoroutineDispatcher zze;
    private final zzbgf zzf;
    private final String[] zzg;
    private final CoroutineScope zzh;
    private final CoroutineScope zzi;
    private CompletableDeferred zzj;
    private String zzk;
    private StreamDisposable zzl;
    private int zzm;
    private final MutableStateFlow zzn;
    private zzasm zzo;
    private boolean zzp;
    private zzcoy zzq;
    private zzcoz zzr;
    private Job zzs;
    private SendChannel zzt;
    private final MutableSharedFlow zzu;
    private final MutableSharedFlow zzv;
    private final MutableSharedFlow zzw;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzx = DurationKt.toDuration(30, DurationUnit.SECONDS);
    }

    public zzicq(String nodeId, zzcow ioProvider, CoroutineDispatcher mainDispatcher, CoroutineDispatcher backgroundDispatcher, zzbgf crossStackLogger) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(ioProvider, "ioProvider");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(crossStackLogger, "crossStackLogger");
        this.zzb = nodeId;
        this.zzc = ioProvider;
        this.zzd = mainDispatcher;
        this.zze = backgroundDispatcher;
        this.zzf = crossStackLogger;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzg = zzbnfVar.zza("WFChannelController", sb.toString());
        this.zzh = CoroutineScopeKt.CoroutineScope(backgroundDispatcher);
        this.zzi = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        this.zzn = StateFlowKt.MutableStateFlow(0);
        this.zzu = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.zzv = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.zzw = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzs(zzaqz zzaqzVar, Continuation continuation) {
        if (zzaqzVar.zzb()) {
            zzasm zzasmVarZzc = zzaqzVar.zzc();
            Intrinsics.checkNotNull(zzasmVarZzc);
            if (zzasmVarZzc.zzd().zzb() != zzaqw.END_STATUS_ABORTED_PREEMPTED || Intrinsics.areEqual(zzasmVarZzc.zzd().zza().zzc(), this.zzk)) {
                if (zzasmVarZzc.zza() && zzasmVarZzc.zzb().zzb() == zzarb.START_SESSION_SUCCESS) {
                    this.zzk = zzasmVarZzc.zzb().zza().zzc();
                } else if (zzasmVarZzc.zzg() && zzasmVarZzc.zzh().zzb() == zzard.START_TRANSFERRED_SESSION_SUCCESS) {
                    this.zzk = zzasmVarZzc.zzh().zza().zzc();
                }
                CompletableDeferred completableDeferred = this.zzj;
                if (completableDeferred != null) {
                    Boxing.boxBoolean(completableDeferred.complete(zzasmVarZzc));
                }
                if (zzasmVarZzc.zzc()) {
                    String[] strArr = this.zzg;
                    String str = strArr[0];
                    if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                        for (String str2 : StringsKt.chunked("Received end for session ".concat(String.valueOf(zzasmVarZzc.zzd().zza().zzc())), (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str3 = strArr[1];
                            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                            sb.append(str3);
                            sb.append(" ");
                            sb.append(str2);
                            Log.d(strArr[0], sb.toString());
                        }
                    }
                    this.zzp = zzasmVarZzc.zzd().zzb().equals(zzaqw.END_STATUS_COMMITTED);
                    MutableSharedFlow mutableSharedFlow = this.zzw;
                    zzaqw zzaqwVarZzb = zzasmVarZzc.zzd().zzb();
                    Intrinsics.checkNotNullExpressionValue(zzaqwVarZzb, "getStatusCode(...)");
                    Object objEmit = mutableSharedFlow.emit(zzaqwVarZzb, continuation);
                    if (objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objEmit;
                    }
                }
            } else {
                String[] strArr2 = this.zzg;
                String str4 = strArr2[0];
                if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                    for (String str5 : StringsKt.chunked("Ignoring abort response for old session", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str6 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb2.append(str6);
                        sb2.append(" ");
                        sb2.append(str5);
                        Log.d(strArr2[0], sb2.toString());
                    }
                }
            }
        } else if (zzaqzVar.zzd()) {
            MutableSharedFlow mutableSharedFlow2 = this.zzv;
            zzasa zzasaVarZze = zzaqzVar.zze();
            Intrinsics.checkNotNullExpressionValue(zzasaVarZze, "getMetadata(...)");
            Object objEmit2 = mutableSharedFlow2.emit(zzasaVarZze, continuation);
            return objEmit2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit2 : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzt(final zzicq zzicqVar, CompletableDeferred completableDeferred, Result result) {
        CompletableJob completableJob;
        Object zza2 = result.getZza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza2);
        if (objM4798errorOrNullimpl != null) {
            String[] strArr = zzicqVar.zzg;
            zzcou zzcouVar = (zzcou) objM4798errorOrNullimpl;
            if (Log.isLoggable(strArr[0], 6)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(zzcouVar.toString().length() + 46);
                sb.append("error during Channel communication: ");
                sb.append(zzcouVar);
                sb.append(". Stopping");
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.e(strArr[0], sb2.toString());
                }
            }
            zzbgf zzbgfVar = zzicqVar.zzf;
            zzifh zzifhVar = zzifh.zzy;
            String str3 = zzicqVar.zzk;
            String str4 = zzicqVar.zzb;
            StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 27 + zzcouVar.toString().length());
            sb3.append("nodeId=");
            sb3.append(str4);
            sb3.append(",error=ChannelError.");
            sb3.append(zzcouVar);
            zzbgfVar.zza(zzifhVar, str3, sb3.toString());
            completableDeferred.complete(SuccessOrFailure.FAILURE);
            BuildersKt__Builders_commonKt.launch$default(zzicqVar.zzi, null, null, new zzico(zzicqVar, null), 3, null);
        }
        if (Result.m4803isSuccessimpl(zza2)) {
            zzcov zzcovVar = (zzcov) zza2;
            String[] strArr2 = zzicqVar.zzg;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str5 : StringsKt.chunked("connected", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str6 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb4.append(str6);
                    sb4.append(" ");
                    sb4.append(str5);
                    Log.i(strArr2[0], sb4.toString());
                }
            }
            zzbgf zzbgfVar2 = zzicqVar.zzf;
            zzifh zzifhVar2 = zzifh.zzx;
            String str7 = zzicqVar.zzk;
            String str8 = zzicqVar.zzb;
            zzbgfVar2.zza(zzifhVar2, str7, "nodeId=".concat(String.valueOf(str8)));
            zzicqVar.zzq = zzcovVar.zza();
            zzicqVar.zzr = zzcovVar.zzb();
            zzcoy zzcoyVar = zzicqVar.zzq;
            if (zzcoyVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("protoReader");
                zzcoyVar = null;
            }
            zzcoyVar.zza().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzicb
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzicq.zzu(this.zza, (zzaqz) obj);
                }
            });
            zzbgfVar2.zza(zzifh.zzz, zzicqVar.zzk, "nodeId=".concat(String.valueOf(str8)));
            CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
            zzicqVar.zzs = completableJobJob$default;
            CoroutineScope coroutineScope = zzicqVar.zzh;
            if (completableJobJob$default == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestsJob");
                completableJob = null;
            } else {
                completableJob = completableJobJob$default;
            }
            zzicqVar.zzt = ActorKt.actor$default(coroutineScope, completableJob, 0, null, null, new zzice(zzicqVar, null), 14, null);
            completableDeferred.complete(SuccessOrFailure.SUCCESS);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzu(zzicq zzicqVar, zzaqz msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String[] strArr = zzicqVar.zzg;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("onMessage: type = ".concat(msg.zzd() ? "metadata" : msg.zza() ? "request" : msg.zzb() ? "response" : "unknown"), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(zzicqVar.zzi, null, null, new zzicp(zzicqVar, msg, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziba
    public final /* synthetic */ Flow zza() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziba
    public final /* synthetic */ Flow zzb() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziba
    public final /* synthetic */ Flow zzc() {
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziba
    public final Object zzd(Continuation continuation) {
        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        zzifh zzifhVar = zzifh.zzw;
        String str = this.zzb;
        this.zzf.zza(zzifhVar, this.zzk, "nodeId=".concat(String.valueOf(str)));
        this.zzl = this.zzc.zza(str).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzicc
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzicq.zzt(this.zza, completableDeferredCompletableDeferred$default, (Result) obj);
            }
        });
        return completableDeferredCompletableDeferred$default.await(continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x019f, code lost:
    
        if (r0 == r9) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0125 A[Catch: CancellationException -> 0x0219, TryCatch #4 {CancellationException -> 0x0219, blocks: (B:59:0x01a1, B:61:0x01b6, B:64:0x01c3, B:65:0x01e0, B:67:0x01e6, B:62:0x01bc, B:45:0x011b, B:47:0x0125, B:50:0x0132, B:51:0x014f, B:53:0x0155, B:54:0x0187, B:56:0x018b, B:57:0x018f, B:48:0x012b), top: B:96:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012b A[Catch: CancellationException -> 0x0219, TryCatch #4 {CancellationException -> 0x0219, blocks: (B:59:0x01a1, B:61:0x01b6, B:64:0x01c3, B:65:0x01e0, B:67:0x01e6, B:62:0x01bc, B:45:0x011b, B:47:0x0125, B:50:0x0132, B:51:0x014f, B:53:0x0155, B:54:0x0187, B:56:0x018b, B:57:0x018f, B:48:0x012b), top: B:96:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0132 A[Catch: CancellationException -> 0x0219, TryCatch #4 {CancellationException -> 0x0219, blocks: (B:59:0x01a1, B:61:0x01b6, B:64:0x01c3, B:65:0x01e0, B:67:0x01e6, B:62:0x01bc, B:45:0x011b, B:47:0x0125, B:50:0x0132, B:51:0x014f, B:53:0x0155, B:54:0x0187, B:56:0x018b, B:57:0x018f, B:48:0x012b), top: B:96:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x018b A[Catch: CancellationException -> 0x0219, TryCatch #4 {CancellationException -> 0x0219, blocks: (B:59:0x01a1, B:61:0x01b6, B:64:0x01c3, B:65:0x01e0, B:67:0x01e6, B:62:0x01bc, B:45:0x011b, B:47:0x0125, B:50:0x0132, B:51:0x014f, B:53:0x0155, B:54:0x0187, B:56:0x018b, B:57:0x018f, B:48:0x012b), top: B:96:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // com.google.android.gms.internal.wear_companion.zziba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(zzash zzashVar, Continuation continuation) {
        zzicl zziclVar;
        int i;
        String str;
        int i2;
        Job job;
        CompletableDeferred completableDeferred;
        String[] strArr;
        String str2;
        Job job2;
        String[] strArr2;
        if (continuation instanceof zzicl) {
            zziclVar = (zzicl) continuation;
            int i3 = zziclVar.zze;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zziclVar.zze = i3 - Integer.MIN_VALUE;
            } else {
                zziclVar = new zzicl(this, continuation);
            }
        }
        zzicl zziclVar2 = zziclVar;
        Object objWithContext = zziclVar2.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zziclVar2.zze;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            i = this.zzm;
            this.zzm = i + 1;
            String[] strArr3 = this.zzg;
            String str3 = strArr3[0];
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                int length = (4063 - strArr3[1].length()) - strArr3[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 17);
                sb.append("Sending request: ");
                sb.append(i);
                for (String str4 : StringsKt.chunked(sb.toString(), length)) {
                    String str5 = strArr3[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.d(strArr3[0], sb2.toString());
                }
            }
            CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            try {
                Job job3 = this.zzs;
                if (job3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("requestsJob");
                    job = null;
                } else {
                    job = job3;
                }
                try {
                    str = " ";
                    i2 = 1;
                } catch (CancellationException unused) {
                    i2 = 1;
                    str = " ";
                }
                try {
                    zzicm zzicmVar = new zzicm(this, i, zzashVar, completableDeferredCompletableDeferred$default, null);
                    zziclVar2.zzb = completableDeferredCompletableDeferred$default;
                    zziclVar2.zza = i;
                    zziclVar2.zze = 1;
                    if (BuildersKt.withContext(job, zzicmVar, zziclVar2) != coroutine_suspended) {
                        completableDeferred = completableDeferredCompletableDeferred$default;
                        String[] strArr4 = this.zzg;
                        str2 = strArr4[0];
                        if (!zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                        }
                        job2 = this.zzs;
                        if (job2 == null) {
                        }
                        zzicn zzicnVar = new zzicn(completableDeferred, null);
                        zziclVar2.zzb = null;
                        zziclVar2.zza = i;
                        zziclVar2.zze = 2;
                        objWithContext = BuildersKt.withContext(job2, zzicnVar, zziclVar2);
                    }
                    return coroutine_suspended;
                } catch (CancellationException unused2) {
                    strArr = this.zzg;
                    if (Log.isLoggable(strArr[0], 6)) {
                        int length2 = (4063 - strArr[i2].length()) - strArr[0].length();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(i).length() + 66);
                        sb3.append("Job cancelled while waiting for send. Returning null response for ");
                        sb3.append(i);
                        for (String str6 : StringsKt.chunked(sb3.toString(), length2)) {
                            String str7 = strArr[i2];
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + i2 + String.valueOf(str6).length());
                            sb4.append(str7);
                            sb4.append(str);
                            sb4.append(str6);
                            Log.e(strArr[0], sb4.toString());
                        }
                    }
                    return null;
                }
            } catch (CancellationException unused3) {
                str = " ";
                i2 = 1;
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = zziclVar2.zza;
                try {
                    ResultKt.throwOnFailure(objWithContext);
                    i2 = 1;
                    str = " ";
                    zzasm zzasmVar = (zzasm) objWithContext;
                    this.zzn.setValue(Boxing.boxInt(i));
                    String[] strArr5 = this.zzg;
                    String str8 = strArr5[0];
                    if (zzbne.zza() ? Log.isLoggable(str8, 3) : Log.isLoggable(str8, 4)) {
                        for (String str9 : StringsKt.chunked(zzibz.zza((byte) 34, i, "Got response from GMS channel for "), (4063 - strArr5[i2].length()) - strArr5[0].length())) {
                            String str10 = strArr5[i2];
                            StringBuilder sb5 = new StringBuilder(String.valueOf(str10).length() + i2 + String.valueOf(str9).length());
                            sb5.append(str10);
                            sb5.append(str);
                            sb5.append(str9);
                            Log.d(strArr5[0], sb5.toString());
                        }
                    }
                    return zzasmVar;
                } catch (CancellationException unused4) {
                    i2 = 1;
                    str = " ";
                    strArr2 = this.zzg;
                    if (Log.isLoggable(strArr2[0], 6)) {
                    }
                    return null;
                }
            }
            i = zziclVar2.zza;
            completableDeferred = (CompletableDeferred) zziclVar2.zzb;
            try {
                ResultKt.throwOnFailure(objWithContext);
                i2 = 1;
                str = " ";
                try {
                    String[] strArr42 = this.zzg;
                    str2 = strArr42[0];
                    if (!zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                        for (String str11 : StringsKt.chunked(zzibz.zza((byte) 42, i, "Awaiting on response from GMS channel for "), (4063 - strArr42[i2].length()) - strArr42[0].length())) {
                            String str12 = strArr42[i2];
                            StringBuilder sb6 = new StringBuilder(String.valueOf(str12).length() + i2 + String.valueOf(str11).length());
                            sb6.append(str12);
                            sb6.append(str);
                            sb6.append(str11);
                            Log.d(strArr42[0], sb6.toString());
                        }
                    }
                    job2 = this.zzs;
                    if (job2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("requestsJob");
                        job2 = null;
                    }
                    zzicn zzicnVar2 = new zzicn(completableDeferred, null);
                    zziclVar2.zzb = null;
                    zziclVar2.zza = i;
                    zziclVar2.zze = 2;
                    objWithContext = BuildersKt.withContext(job2, zzicnVar2, zziclVar2);
                } catch (CancellationException unused5) {
                    strArr2 = this.zzg;
                    if (Log.isLoggable(strArr2[0], 6)) {
                        int length3 = (4063 - strArr2[i2].length()) - strArr2[0].length();
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i).length() + 70);
                        sb7.append("Job cancelled while waiting for response. Returning null response for ");
                        sb7.append(i);
                        for (String str13 : StringsKt.chunked(sb7.toString(), length3)) {
                            String str14 = strArr2[i2];
                            StringBuilder sb8 = new StringBuilder(String.valueOf(str14).length() + i2 + String.valueOf(str13).length());
                            sb8.append(str14);
                            sb8.append(str);
                            sb8.append(str13);
                            Log.e(strArr2[0], sb8.toString());
                        }
                    }
                    return null;
                }
            } catch (CancellationException unused6) {
                i2 = 1;
                str = " ";
                strArr = this.zzg;
                if (Log.isLoggable(strArr[0], 6)) {
                }
                return null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0146 A[Catch: CancellationException -> 0x014b, TryCatch #3 {CancellationException -> 0x014b, blocks: (B:43:0x0142, B:45:0x0146, B:49:0x0152), top: B:130:0x0142 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0176 A[Catch: CancellationException -> 0x017c, TryCatch #4 {CancellationException -> 0x017c, blocks: (B:54:0x016c, B:56:0x0176, B:60:0x0187, B:61:0x01a4, B:63:0x01aa, B:58:0x0180), top: B:132:0x016c }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0180 A[Catch: CancellationException -> 0x017c, TryCatch #4 {CancellationException -> 0x017c, blocks: (B:54:0x016c, B:56:0x0176, B:60:0x0187, B:61:0x01a4, B:63:0x01aa, B:58:0x0180), top: B:132:0x016c }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0187 A[Catch: CancellationException -> 0x017c, TryCatch #4 {CancellationException -> 0x017c, blocks: (B:54:0x016c, B:56:0x0176, B:60:0x0187, B:61:0x01a4, B:63:0x01aa, B:58:0x0180), top: B:132:0x016c }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e7 A[Catch: CancellationException -> 0x02e3, TryCatch #7 {CancellationException -> 0x02e3, blocks: (B:65:0x01c7, B:66:0x01e1, B:68:0x01e7, B:69:0x01eb), top: B:138:0x01c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0206 A[Catch: CancellationException -> 0x02e4, TryCatch #8 {CancellationException -> 0x02e4, blocks: (B:72:0x0201, B:74:0x0206, B:76:0x0210, B:79:0x021d, B:80:0x023a, B:82:0x0240, B:77:0x0216, B:83:0x0273, B:85:0x027d, B:88:0x028a, B:89:0x02a7, B:91:0x02ad, B:86:0x0283), top: B:140:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0273 A[Catch: CancellationException -> 0x02e4, TryCatch #8 {CancellationException -> 0x02e4, blocks: (B:72:0x0201, B:74:0x0206, B:76:0x0210, B:79:0x021d, B:80:0x023a, B:82:0x0240, B:77:0x0216, B:83:0x0273, B:85:0x027d, B:88:0x028a, B:89:0x02a7, B:91:0x02ad, B:86:0x0283), top: B:140:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ef  */
    /* JADX WARN: Type inference failed for: r3v17, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37, types: [com.google.android.gms.internal.wear_companion.zzasm] */
    /* JADX WARN: Type inference failed for: r3v39, types: [com.google.android.gms.internal.wear_companion.zzasm] */
    /* JADX WARN: Type inference failed for: r3v52 */
    @Override // com.google.android.gms.internal.wear_companion.zziba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(zzash zzashVar, Continuation continuation) {
        zzicf zzicfVar;
        int i;
        Object obj;
        String str;
        char c;
        long j;
        zzici zziciVar;
        int i2;
        zzash zzashVar2;
        String[] strArr;
        CompletableDeferred completableDeferredCompletableDeferred$default;
        Continuation continuation2;
        String str2;
        int i3;
        Job job;
        Job job2;
        zzicj zzicjVar;
        CompletableDeferred completableDeferred;
        String[] strArr2;
        int i4;
        zzicq zzicqVar;
        String str3;
        Job job3;
        zzicq zzicqVar2;
        String[] strArr3;
        ?? r3;
        if (continuation instanceof zzicf) {
            zzicfVar = (zzicf) continuation;
            int i5 = zzicfVar.zze;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zzicfVar.zze = i5 - Integer.MIN_VALUE;
            } else {
                zzicfVar = new zzicf(this, continuation);
            }
        }
        zzicf zzicfVar2 = zzicfVar;
        Object objWithContext = zzicfVar2.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = zzicfVar2.zze;
        int i7 = 1;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            i = this.zzm;
            this.zzm = i + 1;
            String[] strArr4 = this.zzg;
            String str4 = strArr4[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                int length = (4063 - strArr4[1].length()) - strArr4[0].length();
                Object value = this.zzn.getValue();
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 47 + String.valueOf(value).length());
                sb.append("Requesting end session: ");
                sb.append(i);
                sb.append(", lastResponseReceived=");
                sb.append(value);
                for (String str5 : StringsKt.chunked(sb.toString(), length)) {
                    String str6 = strArr4[i7];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + i7 + String.valueOf(str5).length());
                    sb2.append(str6);
                    sb2.append(" ");
                    sb2.append(str5);
                    Log.d(strArr4[0], sb2.toString());
                    i7 = 1;
                }
            }
            try {
                j = zzx;
                zziciVar = new zzici(this, i, null);
                zzicfVar2.zza = zzashVar;
                zzicfVar2.zzb = i;
                i2 = 1;
            } catch (TimeoutCancellationException unused) {
                obj = null;
                str = " ";
                c = 1;
            }
            try {
                zzicfVar2.zze = 1;
                if (TimeoutKt.m6362withTimeoutKLykuaI(j, zziciVar, zzicfVar2) != coroutine_suspended) {
                    zzashVar2 = zzashVar;
                    completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, i2, null);
                    job = this.zzs;
                    if (job != null) {
                    }
                    str2 = " ";
                    zzash zzashVar3 = zzashVar2;
                    continuation2 = null;
                    zzicjVar = new zzicj(this, i, zzashVar3, completableDeferredCompletableDeferred$default, null);
                    zzicfVar2.zza = completableDeferredCompletableDeferred$default;
                    zzicfVar2.zzb = i;
                    zzicfVar2.zze = 2;
                    if (BuildersKt.withContext(job2, zzicjVar, zzicfVar2) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            } catch (TimeoutCancellationException unused2) {
                obj = null;
                str = " ";
                c = 1;
                strArr = this.zzg;
                if (Log.isLoggable(strArr[0], 6)) {
                }
                return obj;
            }
        }
        if (i6 == 1) {
            i = zzicfVar2.zzb;
            zzashVar2 = (zzash) zzicfVar2.zza;
            try {
                ResultKt.throwOnFailure(objWithContext);
                i2 = 1;
                completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, i2, null);
                try {
                    job = this.zzs;
                    if (job != null) {
                        Intrinsics.throwUninitializedPropertyAccessException("requestsJob");
                        job2 = null;
                    } else {
                        job2 = job;
                    }
                    str2 = " ";
                    zzash zzashVar32 = zzashVar2;
                    continuation2 = null;
                } catch (CancellationException unused3) {
                    continuation2 = null;
                    str2 = " ";
                }
                try {
                    zzicjVar = new zzicj(this, i, zzashVar32, completableDeferredCompletableDeferred$default, null);
                    zzicfVar2.zza = completableDeferredCompletableDeferred$default;
                    zzicfVar2.zzb = i;
                    zzicfVar2.zze = 2;
                    if (BuildersKt.withContext(job2, zzicjVar, zzicfVar2) != coroutine_suspended) {
                        completableDeferred = completableDeferredCompletableDeferred$default;
                        String[] strArr5 = this.zzg;
                        str3 = strArr5[0];
                        if (!zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                        }
                        i4 = i2;
                        job3 = this.zzs;
                        ?? r32 = job3;
                        if (job3 == null) {
                        }
                        zzick zzickVar = new zzick(completableDeferred, continuation2);
                        zzicfVar2.zza = this;
                        zzicfVar2.zzf = this;
                        zzicfVar2.zzb = i;
                        zzicfVar2.zze = 3;
                        objWithContext = BuildersKt.withContext(r32, zzickVar, zzicfVar2);
                        if (objWithContext != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                } catch (CancellationException unused4) {
                    i3 = i2;
                    strArr2 = this.zzg;
                    if (Log.isLoggable(strArr2[0], 6)) {
                    }
                    return continuation2;
                }
            } catch (TimeoutCancellationException unused5) {
                obj = null;
                c = 1;
                str = " ";
                strArr = this.zzg;
                if (Log.isLoggable(strArr[0], 6)) {
                    for (String str7 : StringsKt.chunked("Pending requests from screenshots never received, end session not requested", (4063 - strArr[c].length()) - strArr[0].length())) {
                        String str8 = strArr[c];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb3.append(str8);
                        sb3.append(str);
                        sb3.append(str7);
                        Log.e(strArr[0], sb3.toString());
                    }
                }
                return obj;
            }
        }
        if (i6 == 2) {
            i = zzicfVar2.zzb;
            completableDeferred = (CompletableDeferred) zzicfVar2.zza;
            try {
                ResultKt.throwOnFailure(objWithContext);
                continuation2 = null;
                i2 = 1;
                str2 = " ";
                try {
                    String[] strArr52 = this.zzg;
                    str3 = strArr52[0];
                    if (!zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                        for (String str9 : StringsKt.chunked(zzibz.zza((byte) 54, i, "Awaiting on end session response from GMS channel for "), (4063 - strArr52[i2].length()) - strArr52[0].length())) {
                            String str10 = strArr52[i2];
                            i4 = i2;
                            try {
                                StringBuilder sb4 = new StringBuilder(String.valueOf(str10).length() + i2 + String.valueOf(str9).length());
                                sb4.append(str10);
                                sb4.append(str2);
                                sb4.append(str9);
                                Log.d(strArr52[0], sb4.toString());
                                i2 = i4;
                            } catch (CancellationException unused6) {
                                zzicqVar = this;
                                strArr3 = this.zzg;
                                if (Log.isLoggable(strArr3[0], 6)) {
                                }
                                zzicqVar2 = zzicqVar;
                                r3 = continuation2;
                                zzicqVar2.zzo = r3;
                                return this.zzo;
                            }
                        }
                    }
                    i4 = i2;
                    job3 = this.zzs;
                    ?? r322 = job3;
                    if (job3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("requestsJob");
                        r322 = continuation2;
                    }
                    zzick zzickVar2 = new zzick(completableDeferred, continuation2);
                    zzicfVar2.zza = this;
                    zzicfVar2.zzf = this;
                    zzicfVar2.zzb = i;
                    zzicfVar2.zze = 3;
                    objWithContext = BuildersKt.withContext(r322, zzickVar2, zzicfVar2);
                    if (objWithContext != coroutine_suspended) {
                        zzicqVar2 = this;
                        zzicqVar = zzicqVar2;
                        r3 = (zzasm) objWithContext;
                        if (r3 == 0) {
                        }
                    }
                    return coroutine_suspended;
                } catch (CancellationException unused7) {
                    i4 = i2;
                }
            } catch (CancellationException unused8) {
                continuation2 = null;
                i3 = 1;
                str2 = " ";
                strArr2 = this.zzg;
                if (Log.isLoggable(strArr2[0], 6)) {
                    int length2 = (4063 - strArr2[i3].length()) - strArr2[0].length();
                    StringBuilder sb5 = new StringBuilder(String.valueOf(i).length() + 66);
                    sb5.append("Job cancelled while waiting for send. Returning null response for ");
                    sb5.append(i);
                    for (String str11 : StringsKt.chunked(sb5.toString(), length2)) {
                        String str12 = strArr2[i3];
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                        sb6.append(str12);
                        sb6.append(str2);
                        sb6.append(str11);
                        Log.e(strArr2[0], sb6.toString());
                    }
                }
                return continuation2;
            }
        } else {
            if (i6 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = zzicfVar2.zzb;
            zzicqVar2 = zzicfVar2.zzf;
            zzicqVar = (zzicq) zzicfVar2.zza;
            try {
                ResultKt.throwOnFailure(objWithContext);
                continuation2 = null;
                i4 = 1;
                str2 = " ";
            } catch (CancellationException unused9) {
                continuation2 = null;
                i4 = 1;
                str2 = " ";
                strArr3 = this.zzg;
                if (Log.isLoggable(strArr3[0], 6)) {
                    int length3 = (4063 - strArr3[i4].length()) - strArr3[0].length();
                    StringBuilder sb7 = new StringBuilder(String.valueOf(i).length() + 82);
                    sb7.append("Job cancelled while waiting for end session response. Returning null response for ");
                    sb7.append(i);
                    for (String str13 : StringsKt.chunked(sb7.toString(), length3)) {
                        String str14 = strArr3[i4];
                        StringBuilder sb8 = new StringBuilder(String.valueOf(str14).length() + 1 + String.valueOf(str13).length());
                        sb8.append(str14);
                        sb8.append(str2);
                        sb8.append(str13);
                        Log.e(strArr3[0], sb8.toString());
                    }
                }
                zzicqVar2 = zzicqVar;
                r3 = continuation2;
                zzicqVar2.zzo = r3;
                return this.zzo;
            }
            try {
                r3 = (zzasm) objWithContext;
            } catch (CancellationException unused10) {
                strArr3 = this.zzg;
                if (Log.isLoggable(strArr3[0], 6)) {
                }
                zzicqVar2 = zzicqVar;
                r3 = continuation2;
                zzicqVar2.zzo = r3;
                return this.zzo;
            }
            if (r3 == 0) {
                String[] strArr6 = this.zzg;
                String str15 = strArr6[0];
                if (zzbne.zza() ? Log.isLoggable(str15, 3) : Log.isLoggable(str15, 4)) {
                    for (String str16 : StringsKt.chunked(zzibz.zza((byte) 46, i, "Got end session response from GMS channel for "), (4063 - strArr6[i4].length()) - strArr6[0].length())) {
                        String str17 = strArr6[i4];
                        StringBuilder sb9 = new StringBuilder(String.valueOf(str17).length() + 1 + String.valueOf(str16).length());
                        sb9.append(str17);
                        sb9.append(str2);
                        sb9.append(str16);
                        Log.d(strArr6[0], sb9.toString());
                    }
                }
            } else {
                String[] strArr7 = this.zzg;
                String str18 = strArr7[0];
                if (zzbne.zza() ? Log.isLoggable(str18, 3) : Log.isLoggable(str18, 4)) {
                    for (String str19 : StringsKt.chunked(zzibz.zza((byte) 43, i, "Timed out waiting for end session response "), (4063 - strArr7[i4].length()) - strArr7[0].length())) {
                        String str20 = strArr7[i4];
                        StringBuilder sb10 = new StringBuilder(String.valueOf(str20).length() + 1 + String.valueOf(str19).length());
                        sb10.append(str20);
                        sb10.append(str2);
                        sb10.append(str19);
                        Log.d(strArr7[0], sb10.toString());
                    }
                }
                r3 = continuation2;
            }
        }
        zzicqVar2.zzo = r3;
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziba
    public final void zzg() {
        if (this.zzp && this.zzo == null) {
            String[] strArr = this.zzg;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("Attempt to close WF editing channel while end request still in progress", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        this.zzf.zza(zzifh.zzA, this.zzk, "nodeId=".concat(String.valueOf(this.zzb)));
        this.zzk = null;
        String[] strArr2 = this.zzg;
        String str4 = strArr2[0];
        if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
            for (String str5 : StringsKt.chunked("Closing WF editing channel", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str6 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb2.append(str6);
                sb2.append(" ");
                sb2.append(str5);
                Log.d(strArr2[0], sb2.toString());
            }
        }
        Job job = this.zzs;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzc.zzb();
        StreamDisposable streamDisposable = this.zzl;
        if (streamDisposable != null) {
            streamDisposable.dispose();
        }
    }

    public final MutableSharedFlow zzh() {
        return this.zzu;
    }
}
