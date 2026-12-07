package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.batching.BatchingManagerApi;
import com.google.android.libraries.wear.companion.notification.handler.ExtraNotificationData;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
public final class zzewo implements zzepm {
    private final zzbjd zza;
    private final zzbji zzb;
    private final zzblv zzc;
    private final zzbgf zzd;
    private final BatchingManagerApi zze;
    private final zzdsj zzf;
    private final zzete zzg;
    private final CoroutineScope zzh;
    private final StateFlow zzi;
    private Job zzj;
    private final zzdrl zzk;

    public zzewo(zzbjd dataClientReader, zzbji dataClientWriter, zzblv localNodeIdProvider, zzbgf notificationDebugLogger, BatchingManagerApi batchingManager, zzdsj config, zzdrl featureFlags, zzete notificationImageProcessor, CoroutineDispatcher dispatcher, zzhxe connectedWatches) {
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(localNodeIdProvider, "localNodeIdProvider");
        Intrinsics.checkNotNullParameter(notificationDebugLogger, "notificationDebugLogger");
        Intrinsics.checkNotNullParameter(batchingManager, "batchingManager");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(connectedWatches, "connectedWatches");
        this.zza = dataClientReader;
        this.zzb = dataClientWriter;
        this.zzc = localNodeIdProvider;
        this.zzd = notificationDebugLogger;
        this.zze = batchingManager;
        this.zzf = config;
        this.zzk = featureFlags;
        this.zzg = notificationImageProcessor;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(dispatcher);
        this.zzh = CoroutineScope;
        this.zzi = FlowKt.stateIn(connectedWatches.zza(), CoroutineScope, SharingStarted.INSTANCE.getEagerly(), SetsKt.emptySet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(zzfbd zzfbdVar, boolean z, Continuation continuation) {
        zzewm zzewmVar;
        zzfbd zzfbdVar2;
        boolean z2;
        Object objZza;
        String strZzf;
        String str;
        zzfbd zzfbdVar3;
        String str2;
        String str3;
        zzfbd zzfbdVar4;
        if (continuation instanceof zzewm) {
            zzewmVar = (zzewm) continuation;
            int i = zzewmVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzewmVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzewmVar = new zzewm(this, continuation);
            }
        }
        Object objZzc = zzewmVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzewmVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzblv zzblvVar = this.zzc;
            zzfbdVar2 = zzfbdVar;
            zzewmVar.zze = zzfbdVar2;
            z2 = z;
            zzewmVar.zza = z2;
            zzewmVar.zzd = 1;
            objZza = zzblvVar.zza(zzewmVar);
            if (objZza != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzfbdVar4 = zzewmVar.zze;
                ResultKt.throwOnFailure(objZzc);
                if (((SuccessOrFailure) objZzc).isSuccess()) {
                    zzciw.zza.zzc(this.zzd, zzezs.zzc, zzfbdVar4.zzd(), null, null);
                    String str4 = zzewp.zza;
                    if (Log.isLoggable(str4, 6)) {
                        Iterator<String> it = StringsKt.chunked("Failed to put notification data item", 4064 - str4.length()).iterator();
                        while (it.hasNext()) {
                            Log.e(str4, it.next());
                        }
                    }
                } else if (this.zzf.getAutoflushPackages().contains(zzfbdVar4.zzc())) {
                    Job job = this.zzj;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.zzj = BuildersKt__Builders_commonKt.launch$default(this.zzh, null, null, new zzewn(this, null), 3, null);
                }
                return Unit.INSTANCE;
            }
            str = zzewmVar.zzf;
            zzfbdVar3 = zzewmVar.zze;
            ResultKt.throwOnFailure(objZzc);
            if (!((Boolean) objZzc).booleanValue()) {
                String str5 = zzewp.zza;
                if (Log.isLoggable(str5, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Notification received on start and data item not changed, skipping: ".concat(String.valueOf(str)), 4064 - str5.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str5, it2.next());
                    }
                }
                return Unit.INSTANCE;
            }
            strZzf = str;
            zzfbdVar2 = zzfbdVar3;
            str2 = zzewp.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it3 = StringsKt.chunked("Putting notification data item ".concat(String.valueOf(strZzf)), 4064 - str2.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str2, it3.next());
                }
            }
            str3 = zzewp.zza;
            if (Log.isLoggable(str3, 3)) {
                new StringBuilder(String.valueOf(zzfbdVar2).length() + 24);
                Objects.toString(zzfbdVar2);
                Iterator<String> it4 = StringsKt.chunked("Notification data item: ".concat(String.valueOf(zzfbdVar2)), 4064 - str3.length()).iterator();
                while (it4.hasNext()) {
                    Log.d(str3, it4.next());
                }
            }
            zzciw.zza.zzc(this.zzd, zzezs.zzg, zzfbdVar2.zzd(), null, null);
            DataMap dataMap = new DataMap();
            zzfbdVar2.zze().zzb(dataMap);
            zzbji zzbjiVar = this.zzb;
            boolean z3 = this.zzf.getZzf() || zzfbdVar2.zze().zzd() != 0;
            zzewmVar.zze = zzfbdVar2;
            zzewmVar.zzf = null;
            zzewmVar.zzd = 3;
            objZzc = zzbjiVar.zzc(strZzf, dataMap, z3, zzewmVar);
            if (objZzc != coroutine_suspended) {
                zzfbdVar4 = zzfbdVar2;
                if (((SuccessOrFailure) objZzc).isSuccess()) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        boolean z4 = zzewmVar.zza;
        zzfbd zzfbdVar5 = zzewmVar.zze;
        ResultKt.throwOnFailure(objZzc);
        objZza = ((Result) objZzc).getZza();
        z2 = z4;
        zzfbdVar2 = zzfbdVar5;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            zzciw.zza.zzc(this.zzd, zzezs.zzb, zzfbdVar2.zzd(), null, null);
            String str6 = zzewp.zza;
            if (Log.isLoggable(str6, 6)) {
                Iterator<String> it5 = StringsKt.chunked("Node ID not available. Not sending notification to watch.", 4064 - str6.length()).iterator();
                while (it5.hasNext()) {
                    Log.e(str6, it5.next(), exc);
                }
            }
            return Unit.INSTANCE;
        }
        strZzf = zzfbdVar2.zzf((String) objZza);
        if (z2) {
            zzewmVar.zze = zzfbdVar2;
            zzewmVar.zzf = strZzf;
            zzewmVar.zzd = 2;
            Object objZzi = zzi(zzfbdVar2, strZzf, zzewmVar);
            if (objZzi != coroutine_suspended) {
                zzfbd zzfbdVar6 = zzfbdVar2;
                str = strZzf;
                objZzc = objZzi;
                zzfbdVar3 = zzfbdVar6;
                if (!((Boolean) objZzc).booleanValue()) {
                }
            }
        } else {
            str2 = zzewp.zza;
            if (Log.isLoggable(str2, 4)) {
            }
            str3 = zzewp.zza;
            if (Log.isLoggable(str3, 3)) {
            }
            zzciw.zza.zzc(this.zzd, zzezs.zzg, zzfbdVar2.zzd(), null, null);
            DataMap dataMap2 = new DataMap();
            zzfbdVar2.zze().zzb(dataMap2);
            zzbji zzbjiVar2 = this.zzb;
            if (this.zzf.getZzf()) {
            }
            zzewmVar.zze = zzfbdVar2;
            zzewmVar.zzf = null;
            zzewmVar.zzd = 3;
            objZzc = zzbjiVar2.zzc(strZzf, dataMap2, z3, zzewmVar);
            if (objZzc != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
    
        if (r8 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(Continuation continuation) {
        zzewi zzewiVar;
        if (continuation instanceof zzewi) {
            zzewiVar = (zzewi) continuation;
            int i = zzewiVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzewiVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzewiVar = new zzewi(this, continuation);
            }
        }
        Object objZza = zzewiVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzewiVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZza);
            long jZza = this.zzf.zza();
            zzewiVar.zzc = 1;
            if (DelayKt.m6353delayVtjQ1oo(jZza, zzewiVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZza);
            for (Map.Entry entry : ((Map) objZza).entrySet()) {
                String str = (String) entry.getKey();
                if (!((SuccessOrFailure) entry.getValue()).isSuccess()) {
                    String str2 = zzewp.zza;
                    if (Log.isLoggable(str2, 5)) {
                        Iterator<String> it = StringsKt.chunked("Failed to flush batched messages for ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                        while (it.hasNext()) {
                            Log.w(str2, it.next());
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objZza);
        BatchingManagerApi batchingManagerApi = this.zze;
        StateFlow stateFlow = this.zzi;
        zzbwu zzbwuVar = zzbwu.zza;
        Iterable iterable = (Iterable) stateFlow.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList.add(((Watch) it2.next()).getPeerId());
        }
        zzewiVar.zzc = 2;
        objZza = zzbwuVar.zza(batchingManagerApi, arrayList, zzewiVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(zzfbd zzfbdVar, String str, Continuation continuation) {
        zzewj zzewjVar;
        zzfbd zzfbdVar2;
        DataMap dataMap;
        if (continuation instanceof zzewj) {
            zzewjVar = (zzewj) continuation;
            int i = zzewjVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzewjVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzewjVar = new zzewj(this, continuation);
            }
        }
        Object objZzg = zzewjVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzewjVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzg);
            zzbjd zzbjdVar = this.zza;
            zzewjVar.zzd = zzfbdVar;
            zzewjVar.zzc = 1;
            objZzg = zzbjdVar.zzg(str, zzewjVar);
            if (objZzg != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzfbd zzfbdVar3 = zzewjVar.zzd;
            ResultKt.throwOnFailure(objZzg);
            zzfbdVar2 = zzfbdVar3;
            dataMap = (DataMap) objZzg;
            if (dataMap != null) {
                return Boxing.boxBoolean(false);
            }
            zzacn zzacnVarZza = zzaco.zza();
            zzacnVarZza.zzb(dataMap);
            zzaco zzacoVarZza = zzacnVarZza.zza();
            Intrinsics.checkNotNull(zzacoVarZza);
            return Boxing.boxBoolean(zzfbdVar2.zzg(zzfbd.zzh(zzfbdVar2, 0, null, null, null, zzacoVarZza, 15, null)));
        }
        zzfbdVar = zzewjVar.zzd;
        ResultKt.throwOnFailure(objZzg);
        zzewk zzewkVar = new zzewk(this, null);
        zzewjVar.zzd = zzfbdVar;
        zzewjVar.zzc = 2;
        objZzg = ((zzbja) objZzg).zze(zzewkVar, zzewjVar);
        if (objZzg != coroutine_suspended) {
            zzfbdVar2 = zzfbdVar;
            dataMap = (DataMap) objZzg;
            if (dataMap != null) {
            }
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzepm
    @WorkerThread
    public final void zzb(zzfbl notification, boolean z, ExtraNotificationData extraNotificationData) throws InterruptedException {
        Intrinsics.checkNotNullParameter(notification, "notification");
        BuildersKt__BuildersKt.runBlocking$default(null, new zzewl(notification, this, extraNotificationData, z, null), 1, null);
    }
}
