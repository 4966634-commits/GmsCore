package com.google.android.gms.internal.wear_companion;

import android.app.Notification;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.common.result.Result;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzerj implements zzeqn {
    public static final zzeqs zza = new zzeqs(null);
    private static final long zzk;
    private static final long zzl;
    private final zzbjd zzb;
    private final zzbjj zzc;
    private final CoroutineScope zzd;
    private final ConcurrentHashMap zze;
    private Job zzf;
    private String zzg;
    private Deferred zzh;
    private final zzequ zzi;
    private final Flow zzj;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        zzk = DurationKt.toDuration(30, durationUnit);
        zzl = DurationKt.toDuration(1, durationUnit);
    }

    public zzerj(CoroutineDispatcher mainCoroutineDispatcher, zzbjd dataClientReader, zzbjj registerableDataClient, zzhxe connectedWatches) {
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        Intrinsics.checkNotNullParameter(connectedWatches, "connectedWatches");
        this.zzb = dataClientReader;
        this.zzc = registerableDataClient;
        this.zzd = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher);
        this.zze = new ConcurrentHashMap();
        this.zzi = new zzequ(this);
        this.zzj = FlowKt.distinctUntilChanged(new zzerg(connectedWatches.zza()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzs(Continuation continuation) {
        String str = zzerk.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Collect job started", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Object objCollectLatest = FlowKt.collectLatest(this.zzj, new zzeri(this, null), continuation);
        return objCollectLatest == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzt(String str, Continuation continuation) {
        zzerb zzerbVar;
        if (continuation instanceof zzerb) {
            zzerbVar = (zzerb) continuation;
            int i = zzerbVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzerbVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzerbVar = new zzerb(this, continuation);
            }
        }
        Object objCoroutineScope = zzerbVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzerbVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCoroutineScope);
            zzerd zzerdVar = new zzerd(this, str, null);
            zzerbVar.zzc = 1;
            objCoroutineScope = CoroutineScopeKt.coroutineScope(zzerdVar, zzerbVar);
            if (objCoroutineScope == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCoroutineScope);
        }
        return ((Result) objCoroutineScope).getZza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        if (r7.zzd(r6, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzu(String str, Continuation continuation) {
        zzeqx zzeqxVar;
        if (continuation instanceof zzeqx) {
            zzeqxVar = (zzeqx) continuation;
            int i = zzeqxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeqxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzeqxVar = new zzeqx(this, continuation);
            }
        }
        Object objZzc = zzeqxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeqxVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzbjd zzbjdVar = this.zzb;
            zzeqxVar.zzc = 1;
            objZzc = zzbjdVar.zzc(str, "/bridge_mode/bridge_mode/", zzeqxVar);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzc);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objZzc);
        zzbja zzbjaVar = (zzbja) objZzc;
        if (zzbjaVar.zza()) {
            return Result.INSTANCE.createFailure(new IllegalStateException("Error fetching data items during init."));
        }
        zzeqy zzeqyVar = new zzeqy(this, null);
        zzeqxVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzv(String str, DataMap dataMap) {
        Object zzermVar;
        Set setEmptySet;
        zzacf zzacfVarZza = zzacg.zza();
        zzacfVarZza.zzb(dataMap);
        zzacg zzacgVarZza = zzacfVarZza.zza();
        boolean zZzd = zzacgVarZza.zzd();
        boolean zZzb = zzacgVarZza.zzb();
        zzace zzaceVarZze = zzacgVarZza.zze();
        Intrinsics.checkNotNull(zzaceVarZze);
        zzace zzaceVarZzc = zzacgVarZza.zzc();
        Intrinsics.checkNotNull(zzaceVarZzc);
        String str2 = zzerk.zza;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(str.length() + 31 + String.valueOf(zZzd).length() + 11 + String.valueOf(zzaceVarZze).length() + 14 + String.valueOf(zZzb).length() + 10 + String.valueOf(zzaceVarZzc).length());
            sb.append("Processing App: ");
            sb.append(str);
            sb.append(", has dynamic: ");
            sb.append(zZzd);
            sb.append(", dynamic: ");
            sb.append(zzaceVarZze);
            sb.append(", has static: ");
            sb.append(zZzb);
            sb.append(", static: ");
            sb.append(zzaceVarZzc);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        if (zZzd) {
            ArrayList<String> stringArrayList = dataMap.getStringArrayList("bridge_mode_excluded_tags");
            if (stringArrayList == null || (setEmptySet = CollectionsKt.toSet(stringArrayList)) == null) {
                setEmptySet = SetsKt.emptySet();
            }
            int i = zzeqt.zza[zzaceVarZze.ordinal()];
            if (i == 1) {
                zzermVar = new zzerm(setEmptySet);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                zzermVar = new zzero(setEmptySet);
            }
        } else {
            zzermVar = (zZzb && zzaceVarZzc == zzace.BRIDGE_MODE_NO_BRIDGING) ? zzese.zza : zzesd.zza;
        }
        if (Intrinsics.areEqual(zzermVar, zzesd.zza)) {
            zzw(str);
        } else {
            this.zze.put(str, zzermVar);
        }
        String str3 = zzerk.zza;
        if (Log.isLoggable(str3, 4)) {
            StringBuilder sb2 = new StringBuilder(str.length() + 20 + zzermVar.toString().length());
            sb2.append("Bridge config for ");
            sb2.append(str);
            sb2.append(": ");
            sb2.append(zzermVar);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str3, it2.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzw(String str) {
        String str2 = zzerk.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked("Removing bridge mode for App: ".concat(str), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        this.zze.remove(str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Object string;
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("BridgeModeModel");
        writer.zzb(writer.zza() + 1);
        try {
            if (this.zzh == null) {
                writer.println("BridgeModeModel is not started");
            } else {
                Result result = (Result) BuildersKt__BuildersKt.runBlocking$default(null, new zzeqw(this, null), 1, null);
                if (result == null) {
                    writer.println("BridgeModeModel init timeout");
                } else if (Result.m4802isFailureimpl(result.getZza())) {
                    writer.println("BridgeModeModel failed to init");
                } else {
                    String str = this.zzg;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21);
                    sb.append("Applied config from: ");
                    sb.append(str);
                    writer.println(sb.toString());
                    writer.print("Configured apps: [");
                    writer.zzb(writer.zza() + 1);
                    try {
                        ConcurrentHashMap concurrentHashMap = this.zze;
                        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            String str2 = (String) entry.getKey();
                            zzern zzernVar = (zzern) entry.getValue();
                            if (Intrinsics.areEqual(zzernVar, zzese.zza)) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 21);
                                sb2.append(str2);
                                sb2.append(" (Static No Bridging)");
                                string = sb2.toString();
                            } else if (zzernVar instanceof zzero) {
                                String strJoinToString$default = CollectionsKt.joinToString$default(((zzero) zzernVar).zza(), Consistents.SPLIT_DOS, "[", "]", 0, null, null, 56, null);
                                StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 28 + String.valueOf(strJoinToString$default).length() + 1);
                                sb3.append(str2);
                                sb3.append(" NoBridging(Exception tags: ");
                                sb3.append(strJoinToString$default);
                                sb3.append(")");
                                string = sb3.toString();
                            } else if (zzernVar instanceof zzerm) {
                                String strJoinToString$default2 = CollectionsKt.joinToString$default(((zzerm) zzernVar).zza(), Consistents.SPLIT_DOS, "[", "]", 0, null, null, 56, null);
                                StringBuilder sb4 = new StringBuilder(String.valueOf(str2).length() + 26 + String.valueOf(strJoinToString$default2).length() + 1);
                                sb4.append(str2);
                                sb4.append(" Bridging(Exception tags: ");
                                sb4.append(strJoinToString$default2);
                                sb4.append(")");
                                string = sb4.toString();
                            } else {
                                String str3 = zzerk.zza;
                                if (Log.isLoggable(str3, 6)) {
                                    StringBuilder sb5 = new StringBuilder(String.valueOf(zzernVar).length() + 21);
                                    sb5.append("Illegal bridge mode: ");
                                    sb5.append(zzernVar);
                                    Iterator<String> it = StringsKt.chunked(sb5.toString(), 4064 - str3.length()).iterator();
                                    while (it.hasNext()) {
                                        Log.e(str3, it.next());
                                    }
                                }
                                string = Unit.INSTANCE;
                            }
                            arrayList.add(string);
                        }
                        CollectionsKt___CollectionsKt.joinTo(arrayList, writer, (124 & 2) != 0 ? Consistents.SPLIT_DOS : ",\n", (124 & 4) != 0 ? "" : "\n", (124 & 8) == 0 ? "\n" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
                        writer.zzb(writer.zza() - 1);
                        writer.println(AbstractJsonLexerKt.END_LIST);
                    } finally {
                        writer.zzb(writer.zza() - 1);
                    }
                }
            }
        } catch (Throwable th) {
            writer.zzb(writer.zza() - 1);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeqn
    public final void zzb() {
        String str = zzerk.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Start invoked", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (this.zzf == null) {
            this.zzf = BuildersKt__Builders_commonKt.launch$default(this.zzd, null, null, new zzerh(this, null), 3, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeqn
    @WorkerThread
    public final boolean zzc(StatusBarNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Result result = (Result) BuildersKt__BuildersKt.runBlocking$default(null, new zzera(this, null), 1, null);
        if (result == null) {
            String str = zzerk.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Not started, default to bridging", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
            return true;
        }
        if (Result.m4802isFailureimpl(result.getZza())) {
            String str2 = zzerk.zza;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it2 = StringsKt.chunked("Failed to fetch initial data items, default to bridging", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next());
                }
            }
            return true;
        }
        String packageName = notification.getPackageName();
        Notification.WearableExtender wearableExtender = new Notification.WearableExtender(notification.getNotification());
        zzern zzernVar = (zzern) this.zze.get(packageName);
        boolean zZzb = zzernVar != null ? zzernVar.zzb(wearableExtender.getBridgeTag()) : true;
        String str3 = zzerk.zza;
        if (Log.isLoggable(str3, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(zZzb).length() + 21 + String.valueOf(notification).length());
            sb.append("is bridgable: ");
            sb.append(zZzb);
            sb.append(", sbn: ");
            sb.append(notification);
            Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str3, it3.next());
            }
        }
        return zZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeqn
    public final void zzd() {
        String str = zzerk.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Stopping BridgeModeModel", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        Job job = this.zzf;
        if (job != null) {
            JobKt__JobKt.cancel$default(job, "Stopping BridgeModeModel", null, 2, null);
        }
        this.zzf = null;
        this.zzh = null;
    }

    public final Deferred zze() {
        return this.zzh;
    }

    public final void zzf(Deferred deferred) {
        this.zzh = deferred;
    }
}
