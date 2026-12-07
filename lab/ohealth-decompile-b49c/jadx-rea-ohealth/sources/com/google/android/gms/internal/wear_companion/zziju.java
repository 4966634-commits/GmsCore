package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zziju {
    public static final zzijf zza = new zzijf(null);
    private static final long zzo;
    private static final zzcox zzp;
    private final String zzb;
    private final zzcow zzc;
    private final CoroutineDispatcher zzd;
    private final String[] zze;
    private final MutableSharedFlow zzf;
    private final MutableStateFlow zzg;
    private CompletableDeferred zzh;
    private final AtomicBoolean zzi;
    private StreamDisposable zzj;
    private zzcoy zzk;
    private zzcoz zzl;
    private Job zzm;
    private Channel zzn;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzo = DurationKt.toDuration(30, DurationUnit.SECONDS);
        zzp = new zzije();
    }

    public zziju(String nodeId, zzcow ioProvider, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(ioProvider, "ioProvider");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zzb = nodeId;
        this.zzc = ioProvider;
        this.zzd = mainDispatcher;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zze = zzbnfVar.zza("PhotoSyncChannel", sb.toString());
        this.zzf = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.zzg = StateFlowKt.MutableStateFlow(zzijk.zza);
        this.zzi = new AtomicBoolean(true);
    }

    public static final /* synthetic */ void zzn(zziju zzijuVar, zzaup zzaupVar) {
        if (zzaupVar.zza()) {
            zzaux zzauxVarZzb = zzaupVar.zzb();
            CompletableDeferred completableDeferred = zzijuVar.zzh;
            if (completableDeferred != null) {
                Intrinsics.checkNotNull(zzauxVarZzb);
                completableDeferred.complete(zzauxVarZzb);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzq(final zziju zzijuVar, CompletableDeferred completableDeferred, Result result) {
        Object zza2 = result.getZza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza2);
        if (objM4798errorOrNullimpl != null) {
            String[] strArr = zzijuVar.zze;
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
            completableDeferred.complete(SuccessOrFailure.FAILURE);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzijuVar.zzd), null, null, new zzijq(zzijuVar, null), 3, null);
        }
        if (Result.m4803isSuccessimpl(zza2)) {
            zzcov zzcovVar = (zzcov) zza2;
            String[] strArr2 = zzijuVar.zze;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str3 : StringsKt.chunked("connected", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.i(strArr2[0], sb3.toString());
                }
            }
            zzijuVar.zzk = zzcovVar.zza();
            zzijuVar.zzl = zzcovVar.zzb();
            zzijuVar.zzn = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
            zzijuVar.zzi.set(false);
            zzcoy zzcoyVar = zzijuVar.zzk;
            if (zzcoyVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("protoReader");
                zzcoyVar = null;
            }
            zzcoyVar.zza().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzijg
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zziju.zzr(this.zza, (zzaup) obj);
                }
            });
            zzijuVar.zzm = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzijuVar.zzd), null, null, new zzijt(zzijuVar, null), 3, null);
            completableDeferred.complete(SuccessOrFailure.SUCCESS);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzr(zziju zzijuVar, zzaup message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String[] strArr = zzijuVar.zze;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int iZzau = message.zzau();
            StringBuilder sb = new StringBuilder(String.valueOf(iZzau).length() + 11);
            sb.append("onMessage: ");
            sb.append(iZzau);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzijuVar.zzd), null, null, new zzijr(zzijuVar, message, null), 3, null);
        return Unit.INSTANCE;
    }

    public final MutableSharedFlow zza() {
        return this.zzf;
    }

    public final Object zzb(Continuation continuation) {
        zzcow zzcowVar = this.zzc;
        String str = this.zzb;
        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.zzj = zzcowVar.zza(str).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzijh
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zziju.zzq(this.zza, completableDeferredCompletableDeferred$default, (Result) obj);
            }
        });
        this.zzg.setValue(zzijk.zza);
        return completableDeferredCompletableDeferred$default.await(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(zzaus zzausVar, Continuation continuation) {
        zzijn zzijnVar;
        int iZzc;
        Job job;
        if (continuation instanceof zzijn) {
            zzijnVar = (zzijn) continuation;
            int i = zzijnVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzijnVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzijnVar = new zzijn(this, continuation);
            }
        }
        Object objAwait = zzijnVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzijnVar.zze;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                if (!Intrinsics.areEqual(this.zzg.getValue(), zzijk.zza)) {
                    String[] strArr = this.zze;
                    if (Log.isLoggable(strArr[0], 5)) {
                        for (String str : StringsKt.chunked("Sync in progress, cannot request another one.", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str2 = strArr[1];
                            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                            sb.append(str2);
                            sb.append(" ");
                            sb.append(str);
                            Log.w(strArr[0], sb.toString());
                        }
                    }
                    return null;
                }
                iZzc = zzausVar.zza().zza().zzc();
                String[] strArr2 = this.zze;
                if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
                    int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iZzc).length() + 40);
                    sb2.append("Sending photo sync request for favorite ");
                    sb2.append(iZzc);
                    for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                        String str4 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb3.append(str4);
                        sb3.append(" ");
                        sb3.append(str3);
                        Log.d(strArr2[0], sb3.toString());
                    }
                }
                Job job2 = this.zzm;
                if (job2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoSyncJob");
                    job2 = null;
                }
                zzijo zzijoVar = new zzijo(this, zzausVar, null);
                zzijnVar.zza = iZzc;
                zzijnVar.zze = 1;
                if (BuildersKt.withContext(job2, zzijoVar, zzijnVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                job = (Job) zzijnVar.zzb;
                ResultKt.throwOnFailure(objAwait);
                zzaux zzauxVar = (zzaux) objAwait;
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                this.zzg.setValue(zzijk.zza);
                return zzauxVar;
            }
            iZzc = zzijnVar.zza;
            ResultKt.throwOnFailure(objAwait);
            CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            Job jobLaunchIn = FlowKt.launchIn(FlowKt.onEach(this.zzg, new zzijp(this, completableDeferredCompletableDeferred$default, iZzc, null)), CoroutineScopeKt.CoroutineScope(this.zzd));
            zzijnVar.zzb = jobLaunchIn;
            zzijnVar.zze = 2;
            objAwait = completableDeferredCompletableDeferred$default.await(zzijnVar);
            if (objAwait != coroutine_suspended) {
                job = jobLaunchIn;
                zzaux zzauxVar2 = (zzaux) objAwait;
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                this.zzg.setValue(zzijk.zza);
                return zzauxVar2;
            }
            return coroutine_suspended;
        } catch (CancellationException unused) {
            String[] strArr3 = this.zze;
            if (Log.isLoggable(strArr3[0], 6)) {
                int length2 = (4063 - strArr3[1].length()) - strArr3[0].length();
                StringBuilder sb4 = new StringBuilder(String.valueOf(i2).length() + 75);
                sb4.append("Job cancelled while waiting for send. Returning null response for favorite ");
                sb4.append(i2);
                for (String str5 : StringsKt.chunked(sb4.toString(), length2)) {
                    String str6 = strArr3[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb5.append(str6);
                    sb5.append(" ");
                    sb5.append(str5);
                    Log.e(strArr3[0], sb5.toString());
                }
            }
            return null;
        }
    }

    public final Object zzd(Continuation continuation) {
        String[] strArr = this.zze;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Closing photo sync channel", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        Job job = this.zzm;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzc.zzb();
        this.zzi.set(true);
        StreamDisposable streamDisposable = this.zzj;
        if (streamDisposable != null) {
            streamDisposable.dispose();
        }
        return Unit.INSTANCE;
    }
}
