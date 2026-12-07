package com.google.android.gms.internal.wear_companion;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.android.libraries.wear.common.result.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes3.dex */
public final class zzggv implements zzgfy {
    public static final zzgga zzb = new zzgga(null);
    private zzggd zzA;
    private boolean zzB;
    private zzakd zzC;
    private boolean zzD;
    private final Object zzE;

    @GuardedBy("writeTasksLock")
    private final ArrayDeque zzF;
    private final Handler zzG;
    private String zzH;
    private final Runnable zzI;
    private boolean zzJ;
    private final CoroutineScope zzK;
    private final zzdrl zzL;
    private final zzbhg zzM;
    public AtomicLong zzc;
    public CompletableDeferred zzd;
    public CompletableDeferred zze;
    public CompletableDeferred zzf;
    public CompletableDeferred zzg;
    private final zzgfs zzh;
    private final zzcow zzi;
    private final zzhrv zzj;
    private final CoroutineDispatcher zzk;
    private final String[] zzl;
    private String zzm;
    private zzgfz zzn;
    private zzcoy zzo;
    private zzcoz zzp;
    private final ConcurrentHashMap zzq;
    private final Object zzr;

    @GuardedBy("deferredEventsLock")
    private final List zzs;
    private long zzt;
    private final MutableSharedFlow zzu;
    private final MutableSharedFlow zzv;
    private final MutableSharedFlow zzw;
    private final MutableSharedFlow zzx;
    private final MutableSharedFlow zzy;
    private final MutableSharedFlow zzz;

    public zzggv(zzgfs connectionInfoProvider, zzcow ioProvider, zzhrv watchSetupStatusEntityDao, CoroutineDispatcher backgroundDispatcher, zzdrl featureFlags, zzbhg clock) {
        Intrinsics.checkNotNullParameter(connectionInfoProvider, "connectionInfoProvider");
        Intrinsics.checkNotNullParameter(ioProvider, "ioProvider");
        Intrinsics.checkNotNullParameter(watchSetupStatusEntityDao, "watchSetupStatusEntityDao");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zzh = connectionInfoProvider;
        this.zzi = ioProvider;
        this.zzj = watchSetupStatusEntityDao;
        this.zzk = backgroundDispatcher;
        this.zzL = featureFlags;
        this.zzM = clock;
        this.zzl = zzbng.zza.zza("SetupChannel", "");
        this.zzq = new ConcurrentHashMap();
        this.zzr = new Object();
        this.zzs = new ArrayList();
        BufferOverflow bufferOverflow = BufferOverflow.DROP_OLDEST;
        this.zzu = SharedFlowKt.MutableSharedFlow$default(1, 0, bufferOverflow, 2, null);
        this.zzv = SharedFlowKt.MutableSharedFlow$default(1, 0, bufferOverflow, 2, null);
        this.zzw = SharedFlowKt.MutableSharedFlow$default(1, 0, bufferOverflow, 2, null);
        this.zzx = SharedFlowKt.MutableSharedFlow$default(1, 0, bufferOverflow, 2, null);
        this.zzy = SharedFlowKt.MutableSharedFlow$default(1, 0, bufferOverflow, 2, null);
        this.zzz = SharedFlowKt.MutableSharedFlow$default(1, 0, bufferOverflow, 2, null);
        this.zzC = zzakd.STATE_UNKNOWN;
        this.zzE = new Object();
        this.zzF = new ArrayDeque();
        this.zzG = new Handler(Looper.getMainLooper());
        this.zzI = new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzggj
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzggv.zzJ(this.zza);
            }
        };
        this.zzK = CoroutineScopeKt.CoroutineScope(backgroundDispatcher);
    }

    public static /* synthetic */ void zzJ(zzggv zzggvVar) {
        String str = zzggvVar.zzm;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("peerId");
            str = null;
        }
        zzggvVar.zzP(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzO(zzakd zzakdVar, Continuation continuation) {
        zzggp zzggpVar;
        if (continuation instanceof zzggp) {
            zzggpVar = (zzggp) continuation;
            int i = zzggpVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzggpVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzggpVar = new zzggp(this, continuation);
            }
        }
        Object obj = zzggpVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzggpVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzgfz zzgfzVar = this.zzn;
            if (zzgfzVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startParams");
                zzgfzVar = null;
            }
            if (!zzgfzVar.zzc()) {
                String[] strArr = this.zzl;
                IllegalStateException illegalStateException = new IllegalStateException("Sending resumable OOBE status is forbidden by start params");
                if (Log.isLoggable(strArr[0], 6)) {
                    for (String str : StringsKt.chunked("Sending resumable OOBE status is forbidden by start params", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.e(strArr[0], sb.toString(), illegalStateException);
                    }
                }
                return Unit.INSTANCE;
            }
            String[] strArr2 = this.zzl;
            if (Log.isLoggable(strArr2[0], 4)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                int iZza = zzakdVar.zza();
                StringBuilder sb2 = new StringBuilder(String.valueOf(iZza).length() + 31);
                sb2.append("Sending resumable OOBE status: ");
                sb2.append(iZza);
                for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                    String str4 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.i(strArr2[0], sb3.toString());
                }
            }
            zzggy zzggyVar = new zzggy("send_resumable_oobe_status_tag", zzZ(zzakdVar));
            this.zzC = zzakdVar;
            zzae(zzggyVar);
            zzggpVar.zzd = zzakdVar;
            zzggpVar.zzc = 1;
            if (zzggyVar.zzd(zzggpVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzakdVar = zzggpVar.zzd;
            ResultKt.throwOnFailure(obj);
        }
        String str5 = this.zzH;
        String strZzag = str5 != null ? zzag(str5) : null;
        if (strZzag == null) {
            String[] strArr3 = this.zzl;
            if (Log.isLoggable(strArr3[0], 5)) {
                for (String str6 : StringsKt.chunked("Not persisting sent resumable OOBE status as channel controller's address is null", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str7 = strArr3[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb4.append(str7);
                    sb4.append(" ");
                    sb4.append(str6);
                    Log.w(strArr3[0], sb4.toString());
                }
            }
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.zzK, null, null, new zzggq(this, strZzag, zzakdVar, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    private final void zzP(String str) {
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str2 : StringsKt.chunked("connect", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzG.removeCallbacks(this.zzI);
        this.zzi.zza(str).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgge
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzggv.zzah(this.zza, (Result) obj);
            }
        });
    }

    private final void zzQ(zzajw zzajwVar) {
        zzake zzakeVarZzd = zzajwVar.zzd();
        Intrinsics.checkNotNullExpressionValue(zzakeVarZzd, "getStatus(...)");
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String strName = zzakeVarZzd.zza().name();
            int iZza = zzakeVarZzd.zza().zza();
            StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 14 + String.valueOf(iZza).length() + 1);
            sb.append(" -> status: ");
            sb.append(strName);
            sb.append(" (");
            sb.append(iZza);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        String str3 = this.zzH;
        String strZzag = str3 != null ? zzag(str3) : null;
        if (strZzag != null) {
            BuildersKt__Builders_commonKt.launch$default(this.zzK, null, null, new zzggm(this, strZzag, zzakeVarZzd, null), 3, null);
        } else if (Log.isLoggable(strArr[0], 5)) {
            for (String str4 : StringsKt.chunked("Not persisting received status message, as channel controller's address is null", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str5 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb3.append(str5);
                sb3.append(" ");
                sb3.append(str4);
                Log.w(strArr[0], sb3.toString());
            }
        }
        switch (zzggk.zzd[zzakeVarZzd.zza().ordinal()]) {
            case 1:
                zzt().complete(Unit.INSTANCE);
                break;
            case 2:
                zzT(zzakeVarZzd);
                break;
            case 3:
                zzU(zzakeVarZzd);
                break;
            case 4:
                zzR(zzakeVarZzd);
                break;
            case 5:
                zzS(zzakeVarZzd);
                break;
            case 6:
                zzV(zzakeVarZzd);
                break;
            case 7:
                zzW(zzakeVarZzd);
                break;
            default:
                String str6 = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str6, 3) : Log.isLoggable(str6, 4)) {
                    int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                    String strName2 = zzakeVarZzd.zza().name();
                    int iZza2 = zzakeVarZzd.zza().zza();
                    StringBuilder sb4 = new StringBuilder(String.valueOf(strName2).length() + 18 + String.valueOf(iZza2).length() + 1);
                    sb4.append("status dropped: ");
                    sb4.append(strName2);
                    sb4.append(" (");
                    sb4.append(iZza2);
                    sb4.append(")");
                    for (String str7 : StringsKt.chunked(sb4.toString(), length2)) {
                        String str8 = strArr[1];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb5.append(str8);
                        sb5.append(" ");
                        sb5.append(str7);
                        Log.d(strArr[0], sb5.toString());
                    }
                    break;
                }
                break;
        }
    }

    private final void zzR(zzake zzakeVar) {
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Watch supports resumable OOBE.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzJ = true;
        this.zzC = zzakd.STATUS_READY_RESUMABLE_OOBE;
        MutableSharedFlow mutableSharedFlow = this.zzu;
        int i = zzggw.zza;
        mutableSharedFlow.tryEmit(zzakeVar);
    }

    private final void zzS(zzake zzakeVar) {
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Watch completes critical phase.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        if (!zzt().isCompleted()) {
            zzt().complete(Unit.INSTANCE);
        }
        this.zzC = zzakd.STATUS_CRITICAL_PHASE_COMPLETE;
        MutableSharedFlow mutableSharedFlow = this.zzv;
        int i = zzggw.zza;
        mutableSharedFlow.tryEmit(zzakeVar);
    }

    private final void zzT(zzake zzakeVar) {
        zzu().complete(Unit.INSTANCE);
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Watch completing OOBE.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        MutableSharedFlow mutableSharedFlow = this.zzw;
        int i = zzggw.zza;
        mutableSharedFlow.tryEmit(zzakeVar);
    }

    private final void zzU(zzake zzakeVar) {
        zzv().complete(Unit.INSTANCE);
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Watch completed OOBE.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        MutableSharedFlow mutableSharedFlow = this.zzx;
        int i = zzggw.zza;
        mutableSharedFlow.tryEmit(zzakeVar);
    }

    private final void zzV(zzake zzakeVar) {
        if (this.zzJ) {
            this.zzC = zzakd.STATUS_EXITING_TO_WATCHFACE;
            MutableSharedFlow mutableSharedFlow = this.zzy;
            int i = zzggw.zza;
            mutableSharedFlow.tryEmit(zzakeVar);
            return;
        }
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str : StringsKt.chunked("Watch sending a resumable OOBE status, but it didn't claim to support it", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString());
            }
        }
    }

    private final void zzW(zzake zzakeVar) {
        if (this.zzJ) {
            this.zzC = zzakd.STATUS_WATCH_FAILURE;
            MutableSharedFlow mutableSharedFlow = this.zzz;
            int i = zzggw.zza;
            mutableSharedFlow.tryEmit(zzakeVar);
            return;
        }
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str : StringsKt.chunked("Watch sending a resumable OOBE status, but it didn't claim to support it", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString());
            }
        }
    }

    private final void zzX(final zzahq zzahqVar) {
        Long lValueOf = Long.valueOf(zzahqVar.zzb());
        ConcurrentHashMap concurrentHashMap = this.zzq;
        CompletableDeferred completableDeferred = (CompletableDeferred) concurrentHashMap.remove(lValueOf);
        if (completableDeferred == null) {
            String[] strArr = this.zzl;
            if (Log.isLoggable(strArr[0], 5)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                long jZzb = zzahqVar.zzb();
                StringBuilder sb = new StringBuilder(String.valueOf(jZzb).length() + 53);
                sb.append("[HB] Received heartbeat response for unrecognized id ");
                sb.append(jZzb);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.w(strArr[0], sb2.toString());
                }
                return;
            }
            return;
        }
        Set setEntrySet = concurrentHashMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        CollectionsKt.removeAll(setEntrySet, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzggg
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return new Boolean(zzggv.zzaj(zzahqVar, this, (Map.Entry) obj));
            }
        });
        String[] strArr2 = this.zzl;
        if (Log.isLoggable(strArr2[0], 4)) {
            int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
            long jZzb2 = zzahqVar.zzb();
            StringBuilder sb3 = new StringBuilder(String.valueOf(jZzb2).length() + 40);
            sb3.append("[HB] Received heartbeat response for id ");
            sb3.append(jZzb2);
            for (String str3 : StringsKt.chunked(sb3.toString(), length2)) {
                String str4 = strArr2[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb4.append(str4);
                sb4.append(" ");
                sb4.append(str3);
                Log.i(strArr2[0], sb4.toString());
            }
        }
        completableDeferred.complete(zzahqVar);
    }

    private final void zzY(zzagq zzagqVar) {
        String[] strArr = this.zzl;
        boolean z = this.zzB;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 48);
            sb.append("[HB] Received heartbeat request, will respond: ");
            sb.append(z);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        if (z) {
            zzajy zzajyVarZza = zzajy.zza.zza(zzajw.zzh());
            zzajyVarZza.zzb(zzajv.EVENT);
            zzahm builder = zzahq.zzc();
            Intrinsics.checkNotNullParameter(builder, "builder");
            zzahp value = zzahp.HEARTBEAT_RESPONSE;
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zza(value);
            builder.zzb(zzagqVar.zzb());
            zzjjo zzjjoVarZzR = builder.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzajyVarZza.zzd((zzahq) zzjjoVarZzR);
            zzajw zzajwVarZza = zzajyVarZza.zza();
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                long jZzb = zzagqVar.zzb();
                StringBuilder sb3 = new StringBuilder(String.valueOf(jZzb).length() + 48);
                sb3.append("[HB] Writing heartbeat response message with id ");
                sb3.append(jZzb);
                for (String str3 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str4 = strArr[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb4.append(str4);
                    sb4.append(" ");
                    sb4.append(str3);
                    Log.d(strArr[0], sb4.toString());
                }
            }
            zzae(new zzggy("send_heartbeat_response_tag", zzajwVarZza));
        }
    }

    private final zzajw zzZ(zzakd zzakdVar) {
        zzajs zzajsVarZzh = zzajw.zzh();
        zzajsVarZzh.zza(zzajv.STATUS);
        zzaka zzakaVarZzb = zzake.zzb();
        zzakaVarZzb.zza(zzakdVar);
        zzajsVarZzh.zze(zzakaVarZzb);
        zzjjo zzjjoVarZzR = zzajsVarZzh.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzajw) zzjjoVarZzR;
    }

    private final void zzaa(String str, zzajw zzajwVar) {
        synchronized (this.zzE) {
            try {
                ArrayDeque arrayDeque = this.zzF;
                if (arrayDeque == null || !arrayDeque.isEmpty()) {
                    Iterator<E> it = arrayDeque.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((zzggy) it.next()).zza(), str)) {
                            break;
                        }
                    }
                }
                zzae(new zzggy(str, zzajwVar));
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzab() {
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("sendCurrentTime", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzaa("send_current_time_tag", zzac());
    }

    private final zzajw zzac() {
        zzajs zzajsVarZzh = zzajw.zzh();
        zzajsVarZzh.zza(zzajv.TIME);
        zzags zzagsVarZza = zzagt.zza();
        zzagsVarZza.zza(System.currentTimeMillis());
        zzagsVarZza.zzb(TimeZone.getDefault().getID());
        zzajsVarZzh.zzf(zzagsVarZza);
        zzjjo zzjjoVarZzR = zzajsVarZzh.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzajw) zzjjoVarZzR;
    }

    private final void zzad() {
        zzagw zzagwVarZza = this.zzh.zza();
        if (zzagwVarZza == null) {
            String[] strArr = this.zzl;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("cannot get connection info", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        zzajs zzajsVarZzh = zzajw.zzh();
        zzajsVarZzh.zza(zzajv.CONNECTION_INFO);
        zzajsVarZzh.zzg(zzagwVarZza);
        zzjjo zzjjoVarZzR = zzajsVarZzh.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzajw zzajwVar = (zzajw) zzjjoVarZzR;
        String[] strArr2 = this.zzl;
        if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
            for (String str3 : StringsKt.chunked("writing connection info message", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.d(strArr2[0], sb2.toString());
            }
        }
        zzae(new zzggy("send_connection_info", zzajwVar));
    }

    private final void zzae(zzggy zzggyVar) {
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("addTask: ".concat(zzggyVar.zza()), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        synchronized (this.zzE) {
            this.zzF.add(zzggyVar);
        }
        zzaf();
    }

    private final void zzaf() {
        final zzggy zzggyVar;
        Object obj = this.zzE;
        synchronized (obj) {
            try {
                String[] strArr = this.zzl;
                if (Log.isLoggable(strArr[0], 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    ArrayDeque arrayDeque = this.zzF;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayDeque, 10));
                    Iterator<E> it = arrayDeque.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((zzggy) it.next()).zza());
                    }
                    StringBuilder sb = new StringBuilder(arrayList.toString().length() + 28);
                    sb.append("processTasks, current tasks ");
                    sb.append(arrayList);
                    for (String str : StringsKt.chunked(sb.toString(), length)) {
                        String str2 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb2.append(str2);
                        sb2.append(" ");
                        sb2.append(str);
                        Log.i(strArr[0], sb2.toString());
                    }
                }
                ArrayDeque arrayDeque2 = this.zzF;
                if (arrayDeque2.isEmpty()) {
                    return;
                }
                Unit unit = Unit.INSTANCE;
                if (this.zzD) {
                    if (Log.isLoggable(strArr[0], 5)) {
                        for (String str3 : StringsKt.chunked("already executing task", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str4 = strArr[1];
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                            sb3.append(str4);
                            sb3.append(" ");
                            sb3.append(str3);
                            Log.w(strArr[0], sb3.toString());
                        }
                        return;
                    }
                    return;
                }
                if (this.zzp == null) {
                    if (Log.isLoggable(strArr[0], 4)) {
                        for (String str5 : StringsKt.chunked("protoWriter is null. waiting for reconnection", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str6 = strArr[1];
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                            sb4.append(str6);
                            sb4.append(" ");
                            sb4.append(str5);
                            Log.i(strArr[0], sb4.toString());
                        }
                        return;
                    }
                    return;
                }
                this.zzD = true;
                synchronized (obj) {
                    zzggyVar = (zzggy) arrayDeque2.get(0);
                }
                String[] strArr2 = this.zzl;
                if (Log.isLoggable(strArr2[0], 4)) {
                    for (String str7 : StringsKt.chunked("current task: ".concat(zzggyVar.zza()), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str8 = strArr2[1];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb5.append(str8);
                        sb5.append(" ");
                        sb5.append(str7);
                        Log.i(strArr2[0], sb5.toString());
                    }
                }
                zzcoz zzcozVar = this.zzp;
                Intrinsics.checkNotNull(zzcozVar);
                zzcozVar.zza(zzggyVar.zzb()).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzggh
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj2) {
                        return zzggv.zzak(this.zza, zzggyVar, ((Boolean) obj2).booleanValue());
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String zzag(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzah(final zzggv zzggvVar, Result result) {
        zzgfz zzgfzVar;
        Object zza = result.getZza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
        if (objM4798errorOrNullimpl != null) {
            zzcou zzcouVar = (zzcou) objM4798errorOrNullimpl;
            zzggvVar.zzo = null;
            zzggvVar.zzp = null;
            String[] strArr = zzggvVar.zzl;
            if (Log.isLoggable(strArr[0], 5)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(zzcouVar.toString().length() + 36);
                sb.append("error: ");
                sb.append(zzcouVar);
                sb.append(". retrying connection in 2000");
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.w(strArr[0], sb2.toString());
                }
            }
            zzggvVar.zzG.postDelayed(zzggvVar.zzI, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
        if (Result.m4803isSuccessimpl(zza)) {
            zzcov zzcovVar = (zzcov) zza;
            String[] strArr2 = zzggvVar.zzl;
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
            zzggvVar.zzo = zzcovVar.zza();
            zzggvVar.zzp = zzcovVar.zzb();
            zzcoy zzcoyVar = zzggvVar.zzo;
            Intrinsics.checkNotNull(zzcoyVar);
            zzcoyVar.zza().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzggf
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzggv.zzai(this.zza, (zzajw) obj);
                }
            });
            if (zzggvVar.zzv().isCompleted()) {
                zzggvVar.zzaf();
            } else {
                String str5 = strArr2[0];
                if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                    for (String str6 : StringsKt.chunked("Adding get status tasks", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str7 = strArr2[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb4.append(str7);
                        sb4.append(" ");
                        sb4.append(str6);
                        Log.d(strArr2[0], sb4.toString());
                    }
                }
                zzajs zzajsVarZzh = zzajw.zzh();
                zzajv zzajvVar = zzajv.COMMAND;
                zzajsVarZzh.zza(zzajvVar);
                zzagm zzagmVarZzc = zzagq.zzc();
                zzagmVarZzc.zza(zzagp.GET_STATUS);
                zzagmVarZzc.zzb(zzggvVar.zzs().incrementAndGet());
                zzajsVarZzh.zzc(zzagmVarZzc);
                zzjjo zzjjoVarZzR = zzajsVarZzh.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                zzggvVar.zzaa("get_status", (zzajw) zzjjoVarZzR);
                zzgfz zzgfzVar2 = zzggvVar.zzn;
                if (zzgfzVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("startParams");
                    zzgfzVar2 = null;
                }
                if (zzgfzVar2.zza() && !zzggvVar.zzt().isCompleted()) {
                    String str8 = strArr2[0];
                    if (zzbne.zza() ? Log.isLoggable(str8, 3) : Log.isLoggable(str8, 4)) {
                        for (String str9 : StringsKt.chunked("Adding send current time task", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str10 = strArr2[1];
                            StringBuilder sb5 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                            sb5.append(str10);
                            sb5.append(" ");
                            sb5.append(str9);
                            Log.d(strArr2[0], sb5.toString());
                        }
                    }
                    zzggvVar.zzab();
                }
                zzgfz zzgfzVar3 = zzggvVar.zzn;
                if (zzgfzVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("startParams");
                    zzgfzVar = null;
                } else {
                    zzgfzVar = zzgfzVar3;
                }
                if (zzgfzVar.zzb() && !zzggvVar.zzw().isCompleted()) {
                    String str11 = strArr2[0];
                    if (zzbne.zza() ? Log.isLoggable(str11, 3) : Log.isLoggable(str11, 4)) {
                        for (String str12 : StringsKt.chunked("Adding system info task", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str13 = strArr2[1];
                            StringBuilder sb6 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str12).length());
                            sb6.append(str13);
                            sb6.append(" ");
                            sb6.append(str12);
                            Log.d(strArr2[0], sb6.toString());
                        }
                    }
                    zzajs zzajsVarZzh2 = zzajw.zzh();
                    zzajsVarZzh2.zza(zzajvVar);
                    zzagm zzagmVarZzc2 = zzagq.zzc();
                    zzagmVarZzc2.zza(zzagp.GET_SYSTEM_INFO);
                    zzajsVarZzh2.zzc(zzagmVarZzc2);
                    zzjjo zzjjoVarZzR2 = zzajsVarZzh2.zzR();
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
                    zzggvVar.zzaa("get_system_info", (zzajw) zzjjoVarZzR2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzai(zzggv zzggvVar, zzajw msg) {
        char c;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String[] strArr = zzggvVar.zzl;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String strName = msg.zza().name();
            int iZza = msg.zza().zza();
            StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 16 + String.valueOf(iZza).length() + 1);
            sb.append("read message: ");
            sb.append(strName);
            sb.append(" (");
            sb.append(iZza);
            sb.append(")");
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.d(strArr[0], sb2.toString());
            }
        }
        int i = zzggk.zzc[msg.zza().ordinal()];
        if (i == 1) {
            zzggvVar.zzQ(msg);
        } else if (i == 2) {
            zzagq zzagqVarZzb = msg.zzb();
            Intrinsics.checkNotNullExpressionValue(zzagqVarZzb, "getCommand(...)");
            if (Log.isLoggable(strArr[0], 4)) {
                int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                String strName2 = zzagqVarZzb.zza().name();
                int iZza2 = zzagqVarZzb.zza().zza();
                StringBuilder sb3 = new StringBuilder(String.valueOf(strName2).length() + 15 + String.valueOf(iZza2).length() + 1);
                sb3.append(" -> command: ");
                sb3.append(strName2);
                sb3.append(" (");
                sb3.append(iZza2);
                sb3.append(")");
                for (String str4 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str5 = strArr[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb4.append(str5);
                    sb4.append(" ");
                    sb4.append(str4);
                    Log.i(strArr[0], sb4.toString());
                }
            }
            int i2 = zzggk.zza[zzagqVarZzb.zza().ordinal()];
            if (i2 == 1) {
                zzggvVar.zzad();
            } else if (i2 != 2) {
                String str6 = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str6, 3) : Log.isLoggable(str6, 4)) {
                    int length3 = (4063 - strArr[1].length()) - strArr[0].length();
                    String strName3 = zzagqVarZzb.zza().name();
                    int iZza3 = zzagqVarZzb.zza().zza();
                    StringBuilder sb5 = new StringBuilder(String.valueOf(strName3).length() + 19 + String.valueOf(iZza3).length() + 1);
                    sb5.append("command dropped: ");
                    sb5.append(strName3);
                    sb5.append(" (");
                    sb5.append(iZza3);
                    sb5.append(")");
                    for (String str7 : StringsKt.chunked(sb5.toString(), length3)) {
                        String str8 = strArr[1];
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb6.append(str8);
                        sb6.append(" ");
                        sb6.append(str7);
                        Log.d(strArr[0], sb6.toString());
                    }
                }
            } else {
                zzggvVar.zzY(zzagqVarZzb);
            }
        } else if (i == 3) {
            zzaky zzakyVarZze = msg.zze();
            Intrinsics.checkNotNullExpressionValue(zzakyVarZze, "getInfo(...)");
            if (Log.isLoggable(strArr[0], 4)) {
                int length4 = (4063 - strArr[1].length()) - strArr[0].length();
                int iZzd = zzakyVarZze.zzd();
                String strZza = zzakx.zza(iZzd);
                if (iZzd == 0) {
                    throw null;
                }
                int iZzb = zzakx.zzb(zzakyVarZze.zzd());
                StringBuilder sb7 = new StringBuilder(String.valueOf(strZza).length() + 26 + String.valueOf(iZzb).length() + 1);
                sb7.append(" -> systemInfo version: ");
                sb7.append(strZza);
                sb7.append(" (");
                sb7.append(iZzb);
                sb7.append(")");
                for (String str9 : StringsKt.chunked(sb7.toString(), length4)) {
                    String str10 = strArr[1];
                    StringBuilder sb8 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                    sb8.append(str10);
                    sb8.append(" ");
                    sb8.append(str9);
                    Log.i(strArr[0], sb8.toString());
                }
            }
            if (Log.isLoggable(strArr[0], 4)) {
                int length5 = (4063 - strArr[1].length()) - strArr[0].length();
                int iZze = zzakyVarZze.zze();
                String strZza2 = zzaku.zza(iZze);
                if (iZze == 0) {
                    throw null;
                }
                int iZzb2 = zzaku.zzb(zzakyVarZze.zze());
                StringBuilder sb9 = new StringBuilder(String.valueOf(strZza2).length() + 28 + String.valueOf(iZzb2).length() + 1);
                sb9.append("Setup capability version: ");
                sb9.append(strZza2);
                sb9.append(" (");
                sb9.append(iZzb2);
                sb9.append(")");
                for (String str11 : StringsKt.chunked(sb9.toString(), length5)) {
                    String str12 = strArr[1];
                    StringBuilder sb10 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                    sb10.append(str12);
                    sb10.append(" ");
                    sb10.append(str11);
                    Log.i(strArr[0], sb10.toString());
                }
            }
            if (zzakyVarZze.zze() == zzaku.zza) {
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str13 : StringsKt.chunked("No setup capabilities available", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str14 = strArr[1];
                        StringBuilder sb11 = new StringBuilder(String.valueOf(str14).length() + 1 + String.valueOf(str13).length());
                        sb11.append(str14);
                        sb11.append(" ");
                        sb11.append(str13);
                        Log.i(strArr[0], sb11.toString());
                    }
                }
                zzggvVar.zzw().complete(CollectionsKt.emptyList());
            } else {
                if (Log.isLoggable(strArr[0], 4)) {
                    int length6 = (4063 - strArr[1].length()) - strArr[0].length();
                    List listZza = zzakyVarZze.zza();
                    Intrinsics.checkNotNullExpressionValue(listZza, "getSetupCapabilitiesList(...)");
                    for (String str15 : StringsKt.chunked("Setup capabilities: ".concat(String.valueOf(CollectionsKt.joinToString$default(listZza, null, null, null, 0, null, zzggi.zza, 31, null))), length6)) {
                        String str16 = strArr[1];
                        StringBuilder sb12 = new StringBuilder(String.valueOf(str16).length() + 1 + String.valueOf(str15).length());
                        sb12.append(str16);
                        sb12.append(" ");
                        sb12.append(str15);
                        Log.i(strArr[0], sb12.toString());
                    }
                }
                CompletableDeferred completableDeferredZzw = zzggvVar.zzw();
                List listZza2 = zzakyVarZze.zza();
                Intrinsics.checkNotNullExpressionValue(listZza2, "getSetupCapabilitiesList(...)");
                completableDeferredZzw.complete(listZza2);
            }
        } else if (i != 4) {
            String str17 = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str17, 3) : Log.isLoggable(str17, 4)) {
                int length7 = (4063 - strArr[1].length()) - strArr[0].length();
                String strName4 = msg.zza().name();
                int iZza4 = msg.zza().zza();
                StringBuilder sb13 = new StringBuilder(String.valueOf(strName4).length() + 23 + String.valueOf(iZza4).length() + 1);
                sb13.append("system info dropped: ");
                sb13.append(strName4);
                sb13.append(" (");
                sb13.append(iZza4);
                sb13.append(")");
                for (String str18 : StringsKt.chunked(sb13.toString(), length7)) {
                    String str19 = strArr[1];
                    StringBuilder sb14 = new StringBuilder(String.valueOf(str19).length() + 1 + String.valueOf(str18).length());
                    sb14.append(str19);
                    sb14.append(" ");
                    sb14.append(str18);
                    Log.d(strArr[0], sb14.toString());
                }
            }
        } else {
            zzahq zzahqVarZzc = msg.zzc();
            Intrinsics.checkNotNullExpressionValue(zzahqVarZzc, "getEvent(...)");
            if (Log.isLoggable(strArr[0], 4)) {
                int length8 = (4063 - strArr[1].length()) - strArr[0].length();
                String strName5 = zzahqVarZzc.zza().name();
                int iZza5 = zzahqVarZzc.zza().zza();
                long jZzb = zzahqVarZzc.zzb();
                c = 0;
                StringBuilder sb15 = new StringBuilder(String.valueOf(strName5).length() + 13 + String.valueOf(iZza5).length() + 14 + String.valueOf(jZzb).length());
                sb15.append(" -> event: ");
                sb15.append(strName5);
                sb15.append(" (");
                sb15.append(iZza5);
                sb15.append("), commandId: ");
                sb15.append(jZzb);
                for (String str20 : StringsKt.chunked(sb15.toString(), length8)) {
                    String str21 = strArr[1];
                    StringBuilder sb16 = new StringBuilder(String.valueOf(str21).length() + 1 + String.valueOf(str20).length());
                    sb16.append(str21);
                    sb16.append(" ");
                    sb16.append(str20);
                    Log.i(strArr[0], sb16.toString());
                }
            } else {
                c = 0;
            }
            if (zzggk.zzb[zzahqVarZzc.zza().ordinal()] == 1) {
                zzggvVar.zzX(zzahqVarZzc);
            } else {
                String str22 = strArr[c];
                if (zzbne.zza() ? Log.isLoggable(str22, 3) : Log.isLoggable(str22, 4)) {
                    int length9 = (4063 - strArr[1].length()) - strArr[c].length();
                    String strName6 = zzahqVarZzc.zza().name();
                    int iZza6 = zzahqVarZzc.zza().zza();
                    StringBuilder sb17 = new StringBuilder(String.valueOf(strName6).length() + 17 + String.valueOf(iZza6).length() + 1);
                    sb17.append("Event dropped: ");
                    sb17.append(strName6);
                    sb17.append(" (");
                    sb17.append(iZza6);
                    sb17.append(")");
                    for (String str23 : StringsKt.chunked(sb17.toString(), length9)) {
                        String str24 = strArr[1];
                        StringBuilder sb18 = new StringBuilder(String.valueOf(str24).length() + 1 + String.valueOf(str23).length());
                        sb18.append(str24);
                        sb18.append(" ");
                        sb18.append(str23);
                        Log.d(strArr[c], sb18.toString());
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzaj(zzahq zzahqVar, zzggv zzggvVar, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getKey()).longValue() >= zzahqVar.zzb()) {
            return false;
        }
        String[] strArr = zzggvVar.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            Object key = it.getKey();
            long jZzb = zzahqVar.zzb();
            StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 85 + String.valueOf(jZzb).length());
            sb.append("[HB] Completing outdated heartbeat for commandId ");
            sb.append(key);
            sb.append(" because we received a response for ");
            sb.append(jZzb);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        ((CompletableDeferred) it.getValue()).complete(zzahqVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzak(zzggv zzggvVar, zzggy zzggyVar, boolean z) {
        if (z) {
            String[] strArr = zzggvVar.zzl;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("successfully executed task: ".concat(zzggyVar.zza()), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzggyVar.zzc().complete(Unit.INSTANCE);
            synchronized (zzggvVar.zzE) {
                zzggvVar.zzF.remove(zzggyVar);
            }
            zzggvVar.zzD = false;
            zzggvVar.zzaf();
        } else {
            String[] strArr2 = zzggvVar.zzl;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str3 : StringsKt.chunked("error while executing task: ".concat(zzggyVar.zza()), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.e(strArr2[0], sb2.toString());
                }
            }
            zzggvVar.zzD = false;
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final /* synthetic */ SharedFlow zza() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final /* synthetic */ Flow zzb() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final /* synthetic */ Flow zzc() {
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final /* synthetic */ Flow zzd() {
        return this.zzx;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final /* synthetic */ SharedFlow zze() {
        return this.zzz;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final /* synthetic */ SharedFlow zzf() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final void zzg(String peerId, String str, zzgfz startParams) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(startParams, "startParams");
        StringBuilder sb = new StringBuilder(String.valueOf(peerId).length() + 2);
        sb.append("[");
        sb.append(peerId);
        sb.append("]");
        String string = sb.toString();
        String[] strArr = this.zzl;
        zzbng.zzb(strArr, string);
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            boolean zZza = startParams.zza();
            boolean zZzb = startParams.zzb();
            StringBuilder sb2 = new StringBuilder(String.valueOf(zZza).length() + 54 + String.valueOf(zZzb).length());
            sb2.append("start with param, send_current_time=");
            sb2.append(zZza);
            sb2.append(", get_system_info=");
            sb2.append(zZzb);
            for (String str2 : StringsKt.chunked(sb2.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb3.append(str3);
                sb3.append(" ");
                sb3.append(str2);
                Log.i(strArr[0], sb3.toString());
            }
        }
        this.zzm = peerId;
        this.zzJ = startParams.zzd();
        this.zzn = startParams;
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        Intrinsics.checkNotNullParameter(completableDeferredCompletableDeferred$default, "<set-?>");
        this.zzd = completableDeferredCompletableDeferred$default;
        CompletableDeferred completableDeferredCompletableDeferred$default2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        Intrinsics.checkNotNullParameter(completableDeferredCompletableDeferred$default2, "<set-?>");
        this.zze = completableDeferredCompletableDeferred$default2;
        CompletableDeferred completableDeferredCompletableDeferred$default3 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        Intrinsics.checkNotNullParameter(completableDeferredCompletableDeferred$default3, "<set-?>");
        this.zzf = completableDeferredCompletableDeferred$default3;
        CompletableDeferred completableDeferredCompletableDeferred$default4 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        Intrinsics.checkNotNullParameter(completableDeferredCompletableDeferred$default4, "<set-?>");
        this.zzg = completableDeferredCompletableDeferred$default4;
        AtomicLong atomicLong = new AtomicLong(0L);
        Intrinsics.checkNotNullParameter(atomicLong, "<set-?>");
        this.zzc = atomicLong;
        this.zzH = str;
        this.zzB = true;
        this.zzG.post(this.zzI);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final void zzh() {
        this.zzu.resetReplayCache();
        this.zzv.resetReplayCache();
        this.zzw.resetReplayCache();
        this.zzx.resetReplayCache();
        this.zzy.resetReplayCache();
        this.zzz.resetReplayCache();
        zzx();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final Object zzi(Continuation continuation) {
        Object objAwait = zzt().await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(Continuation continuation) {
        zzggt zzggtVar;
        if (continuation instanceof zzggt) {
            zzggtVar = (zzggt) continuation;
            int i = zzggtVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzggtVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzggtVar = new zzggt(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzggtVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzggtVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            long j = zzggw.zzc;
            zzggu zzgguVar = new zzggu(this, null);
            zzggtVar.zzc = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzgguVar, zzggtVar);
            if (objM6363withTimeoutOrNullKLykuaI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
        }
        if (((Unit) objM6363withTimeoutOrNullKLykuaI) == null) {
            String[] strArr = this.zzl;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Timed out waiting for watch to go past OOBE", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final Object zzk(Continuation continuation) {
        return zzw().await(continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x01dc, code lost:
    
        if (kotlinx.coroutines.TimeoutKt.m6362withTimeoutKLykuaI(r14, r1, r2) != r3) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x032f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x01dc -> B:55:0x01de). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzl(Continuation continuation) {
        zzggr zzggrVar;
        zzajw zzajwVarZzZ;
        int i;
        int i2;
        char c;
        zzajw zzajwVar;
        int i3;
        int i4;
        zzggv zzggvVar = this;
        if (continuation instanceof zzggr) {
            zzggrVar = (zzggr) continuation;
            int i5 = zzggrVar.zzf;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zzggrVar.zzf = i5 - Integer.MIN_VALUE;
            } else {
                zzggrVar = new zzggr(zzggvVar, continuation);
            }
        }
        Object obj = zzggrVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = zzggrVar.zzf;
        int i7 = 2;
        int i8 = 4;
        char c2 = 0;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            if (zzggvVar.zzv().isCompleted()) {
                String[] strArr = zzggvVar.zzl;
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str : StringsKt.chunked("Skipped sending completion message because OOBE is done", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.i(strArr[0], sb.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            if (zzggvVar.zzu().isCompleted()) {
                String[] strArr2 = zzggvVar.zzl;
                if (Log.isLoggable(strArr2[0], 4)) {
                    for (String str3 : StringsKt.chunked("Skipping sending completion message because watch is completing OOBE", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str4 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.i(strArr2[0], sb2.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            if (!zzggvVar.zzt().isCompleted()) {
                throw new IllegalStateException("watch not ready yet");
            }
            zzajwVarZzZ = zzggvVar.zzZ(zzakd.COMPLETE);
            i = 0;
            i2 = 6;
            if (i >= i2) {
                return Unit.INSTANCE;
            }
            String[] strArr3 = zzggvVar.zzl;
            if (Log.isLoggable(strArr3[c2], i8)) {
                for (String str5 : StringsKt.chunked("Sending watch COMPLETE status", (4063 - strArr3[1].length()) - strArr3[c2].length())) {
                    String str6 = strArr3[1];
                    char c3 = c2;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.i(strArr3[c3], sb3.toString());
                    c2 = c3;
                }
            }
            c = c2;
            zzggy zzggyVar = new zzggy("send_setup_complete", zzajwVarZzZ);
            zzggvVar.zzae(zzggyVar);
            zzggrVar.zzg = zzajwVarZzZ;
            zzggrVar.zza = i2;
            zzggrVar.zzb = i;
            zzggrVar.zzc = i;
            zzggrVar.zzf = 1;
            if (zzggyVar.zzd(zzggrVar) != coroutine_suspended) {
                zzajwVar = zzajwVarZzZ;
                i3 = i2;
                i4 = i;
                try {
                } catch (TimeoutCancellationException unused) {
                    int i9 = i4;
                    i2 = i3;
                    zzajwVarZzZ = zzajwVar;
                    if (i >= 5) {
                    }
                    i = i9 + 1;
                    c2 = c;
                    i7 = 2;
                    i8 = 4;
                    if (i >= i2) {
                    }
                }
                long j = zzggw.zzb;
                zzggs zzggsVar = new zzggs(zzggvVar, null);
                zzggrVar.zzg = zzajwVar;
                zzggrVar.zza = i3;
                zzggrVar.zzb = i4;
                zzggrVar.zzc = i;
                zzggrVar.zzf = i7;
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = zzggrVar.zzc;
            i4 = zzggrVar.zzb;
            i3 = zzggrVar.zza;
            zzajwVar = zzggrVar.zzg;
            try {
                ResultKt.throwOnFailure(obj);
                c = 0;
            } catch (TimeoutCancellationException unused2) {
                c = 0;
                int i92 = i4;
                i2 = i3;
                zzajwVarZzZ = zzajwVar;
                if (i >= 5) {
                    String[] strArr4 = zzggvVar.zzl;
                    if (Log.isLoggable(strArr4[c], 5)) {
                        for (String str7 : StringsKt.chunked("No COMPLETE ack received. Retrying...", (4063 - strArr4[1].length()) - strArr4[c].length())) {
                            String str8 = strArr4[1];
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                            sb4.append(str8);
                            sb4.append(" ");
                            sb4.append(str7);
                            Log.w(strArr4[c], sb4.toString());
                        }
                    }
                } else {
                    String[] strArr5 = zzggvVar.zzl;
                    if (Log.isLoggable(strArr5[c], 6)) {
                        int length = (4063 - strArr5[1].length()) - strArr5[c].length();
                        String strM6253toStringimpl = Duration.m6253toStringimpl(Duration.m6244timesUwyO8pc(zzggw.zzb, 6));
                        StringBuilder sb5 = new StringBuilder(String.valueOf(strM6253toStringimpl).length() + 47);
                        sb5.append("Did not receive COMPLETE ack from watch after ");
                        sb5.append(strM6253toStringimpl);
                        sb5.append(".");
                        for (String str9 : StringsKt.chunked(sb5.toString(), length)) {
                            String str10 = strArr5[1];
                            StringBuilder sb6 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                            sb6.append(str10);
                            sb6.append(" ");
                            sb6.append(str9);
                            Log.e(strArr5[c], sb6.toString());
                        }
                    }
                }
                i = i92 + 1;
                c2 = c;
                i7 = 2;
                i8 = 4;
                if (i >= i2) {
                }
            }
            String[] strArr6 = zzggvVar.zzl;
            if (Log.isLoggable(strArr6[c], i8)) {
                for (String str11 : StringsKt.chunked("COMPLETE ack received from watch", (4063 - strArr6[1].length()) - strArr6[c].length())) {
                    String str12 = strArr6[1];
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                    sb7.append(str12);
                    sb7.append(" ");
                    sb7.append(str11);
                    Log.i(strArr6[c], sb7.toString());
                }
            }
            return Unit.INSTANCE;
        }
        i = zzggrVar.zzc;
        i4 = zzggrVar.zzb;
        i3 = zzggrVar.zza;
        zzajwVar = zzggrVar.zzg;
        ResultKt.throwOnFailure(obj);
        c = 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final Object zzm(Continuation continuation) {
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("sendCurrentTime", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzggy zzggyVar = new zzggy("send_current_time_tag", zzac());
        zzae(zzggyVar);
        Object objZzd = zzggyVar.zzd(continuation);
        return objZzd == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzd : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final Object zzn(String str, Continuation continuation) {
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str2 : StringsKt.chunked("sendEnrollmentInfo: ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzajs zzajsVarZzh = zzajw.zzh();
        zzajsVarZzh.zza(zzajv.ENROLLMENT_INFO);
        zzahj zzahjVarZza = zzahk.zza();
        zzahjVarZza.zza(str);
        zzajsVarZzh.zzh(zzahjVarZza);
        zzjjo zzjjoVarZzR = zzajsVarZzh.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzggy zzggyVar = new zzggy("send_enrollment_info", (zzajw) zzjjoVarZzR);
        zzae(zzggyVar);
        Object objZzd = zzggyVar.zzd(continuation);
        return objZzd == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzd : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final Object zzo(Continuation continuation) {
        Object objZzO = zzO(zzakd.STATUS_START_RESUMABLE_OOBE, continuation);
        return objZzO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzO : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final Object zzp(Continuation continuation) {
        Object objZzO = zzO(zzakd.STATUS_CRITICAL_PHASE_COMPLETE, continuation);
        return objZzO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzO : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final Flow zzq(long j, long j2) {
        zzggd zzggdVar = this.zzA;
        if (zzggdVar == null) {
            zzggd zzggdVar2 = new zzggd(this, j, j2);
            this.zzA = zzggdVar2;
            zzggdVar = zzggdVar2;
        }
        return zzggdVar.zza();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgfy
    public final void zzr() {
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("stop", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        synchronized (this.zzE) {
            this.zzF.clear();
            Unit unit = Unit.INSTANCE;
        }
        this.zzD = false;
        this.zzG.removeCallbacksAndMessages(null);
        this.zzo = null;
        this.zzp = null;
        this.zzi.zzb();
        zzx();
        String[] strArr2 = this.zzl;
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str3 : StringsKt.chunked("stopped", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr2[0], sb2.toString());
            }
        }
    }

    public final AtomicLong zzs() {
        AtomicLong atomicLong = this.zzc;
        if (atomicLong != null) {
            return atomicLong;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requestId");
        return null;
    }

    public final CompletableDeferred zzt() {
        CompletableDeferred completableDeferred = this.zzd;
        if (completableDeferred != null) {
            return completableDeferred;
        }
        Intrinsics.throwUninitializedPropertyAccessException("isWatchReady");
        return null;
    }

    public final CompletableDeferred zzu() {
        CompletableDeferred completableDeferred = this.zze;
        if (completableDeferred != null) {
            return completableDeferred;
        }
        Intrinsics.throwUninitializedPropertyAccessException("isWatchComplete");
        return null;
    }

    public final CompletableDeferred zzv() {
        CompletableDeferred completableDeferred = this.zzf;
        if (completableDeferred != null) {
            return completableDeferred;
        }
        Intrinsics.throwUninitializedPropertyAccessException("isWatchPastOobe");
        return null;
    }

    public final CompletableDeferred zzw() {
        CompletableDeferred completableDeferred = this.zzg;
        if (completableDeferred != null) {
            return completableDeferred;
        }
        Intrinsics.throwUninitializedPropertyAccessException("setupCapabilities");
        return null;
    }

    public final void zzx() {
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String str = this.zzH;
            boolean z = this.zzB;
            boolean z2 = this.zzA != null;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61 + String.valueOf(z).length() + 14 + String.valueOf(z2).length());
            sb.append("[HB] Stopping exchanging heartbeats with watch ");
            sb.append(str);
            sb.append(", responding: ");
            sb.append(z);
            sb.append(", requesting: ");
            sb.append(z2);
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zzB = false;
        zzggd zzggdVar = this.zzA;
        if (zzggdVar != null) {
            zzggdVar.zzc(false);
        }
        this.zzA = null;
        synchronized (this.zzr) {
            try {
                Iterator it = this.zzs.iterator();
                while (it.hasNext()) {
                    Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzy(long j, Continuation continuation) {
        zzggn zzggnVar;
        long jIncrementAndGet;
        char c;
        char c2;
        long j2 = j;
        if (continuation instanceof zzggn) {
            zzggnVar = (zzggn) continuation;
            int i = zzggnVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzggnVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzggnVar = new zzggn(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzggnVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzggnVar.zze;
        char c3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            jIncrementAndGet = zzs().incrementAndGet();
            zzajy zzajyVarZza = zzajy.zza.zza(zzajw.zzh());
            zzajyVarZza.zzb(zzajv.COMMAND);
            zzagm builder = zzagq.zzc();
            Intrinsics.checkNotNullParameter(builder, "builder");
            zzagp value = zzagp.HEARTBEAT_REQUEST;
            c = 0;
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zza(value);
            builder.zzb(jIncrementAndGet);
            zzjjo zzjjoVarZzR = builder.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzajyVarZza.zzc((zzagq) zzjjoVarZzR);
            zzajw zzajwVarZza = zzajyVarZza.zza();
            String[] strArr = this.zzl;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(jIncrementAndGet).length() + 21);
                sb.append("[HB]#");
                sb.append(jIncrementAndGet);
                sb.append(" Sending request");
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[c3];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb2.append(str3);
                    sb2.append(" ");
                    sb2.append(str2);
                    Log.d(strArr[0], sb2.toString());
                    c3 = 1;
                }
            }
            CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            this.zzq.put(Boxing.boxLong(jIncrementAndGet), completableDeferredCompletableDeferred$default);
            zzae(new zzggy("send_heartbeat_request_tag", zzajwVarZza));
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb3 = new StringBuilder(String.valueOf(jIncrementAndGet).length() + 23);
                sb3.append("[HB]#");
                sb3.append(jIncrementAndGet);
                sb3.append(" Awaiting response");
                for (String str4 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str5 = strArr[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb4.append(str5);
                    sb4.append(" ");
                    sb4.append(str4);
                    Log.d(strArr[0], sb4.toString());
                }
            }
            zzggo zzggoVar = new zzggo(completableDeferredCompletableDeferred$default, null);
            zzggnVar.zza = j2;
            zzggnVar.zzb = jIncrementAndGet;
            c2 = 1;
            zzggnVar.zze = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j2, zzggoVar, zzggnVar);
            if (objM6363withTimeoutOrNullKLykuaI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = zzggnVar.zzb;
            long j4 = zzggnVar.zza;
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            jIncrementAndGet = j3;
            j2 = j4;
            c2 = 1;
            c = 0;
        }
        zzahq zzahqVar = (zzahq) objM6363withTimeoutOrNullKLykuaI;
        if (zzahqVar == null) {
            String[] strArr2 = this.zzl;
            if (Log.isLoggable(strArr2[c], 5)) {
                int length3 = (4063 - strArr2[c2].length()) - strArr2[c].length();
                String strM6253toStringimpl = Duration.m6253toStringimpl(j2);
                StringBuilder sb5 = new StringBuilder(String.valueOf(jIncrementAndGet).length() + 30 + String.valueOf(strM6253toStringimpl).length());
                sb5.append("[HB]#");
                sb5.append(jIncrementAndGet);
                sb5.append(" Request timed out after ");
                sb5.append(strM6253toStringimpl);
                for (String str6 : StringsKt.chunked(sb5.toString(), length3)) {
                    String str7 = strArr2[1];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb6.append(str7);
                    sb6.append(" ");
                    sb6.append(str6);
                    Log.w(strArr2[c], sb6.toString());
                }
            }
        } else {
            String[] strArr3 = this.zzl;
            if (Log.isLoggable(strArr3[c], zzbne.zza() ? 3 : 4)) {
                int length4 = (4063 - strArr3[1].length()) - strArr3[c].length();
                StringBuilder sb7 = new StringBuilder(String.valueOf(jIncrementAndGet).length() + 23);
                sb7.append("[HB]#");
                sb7.append(jIncrementAndGet);
                sb7.append(" Response received");
                for (String str8 : StringsKt.chunked(sb7.toString(), length4)) {
                    String str9 = strArr3[1];
                    StringBuilder sb8 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb8.append(str9);
                    sb8.append(" ");
                    sb8.append(str8);
                    Log.d(strArr3[c], sb8.toString());
                }
            }
        }
        return zzahqVar;
    }
}
