package com.google.android.libraries.wear.companion.timesync.impl;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.Log;
import androidx.datastore.core.DataStore;
import com.google.android.clockwork.api.common.settings.zzck;
import com.google.android.gms.internal.wear_companion.zzbiy;
import com.google.android.gms.internal.wear_companion.zzbmi;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzcib;
import com.google.android.gms.internal.wear_companion.zzcic;
import com.google.android.gms.internal.wear_companion.zzcii;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.internal.wear_companion.zzhwh;
import com.google.android.gms.internal.wear_companion.zzhwi;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.NodeClient;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import com.oplus.aiunit.vision.nkm;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes4.dex */
public final class zzr implements zzhwh {
    private final zzz zza;
    private final zzhwi zzb;
    private final zzbmi zzc;
    private final NodeClient zzd;
    private final Context zze;
    private final a zzf;
    private final DataStore zzg;
    private final Mutex zzh;
    private final zzag zzi;
    private final zzdrl zzj;

    public zzr(zzz timeSyncMessageListener, zzhwi timeSyncMessageClient, zzag timeZoneMessageClient, zzbmi mainCoroutineDispatcher, NodeClient nodeClient, Context context, a settingManager, DataStore timeSyncStateMap, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(timeSyncMessageListener, "timeSyncMessageListener");
        Intrinsics.checkNotNullParameter(timeSyncMessageClient, "timeSyncMessageClient");
        Intrinsics.checkNotNullParameter(timeZoneMessageClient, "timeZoneMessageClient");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(nodeClient, "nodeClient");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(timeSyncStateMap, "timeSyncStateMap");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zza = timeSyncMessageListener;
        this.zzb = timeSyncMessageClient;
        this.zzi = timeZoneMessageClient;
        this.zzc = mainCoroutineDispatcher;
        this.zzd = nodeClient;
        this.zze = context;
        this.zzf = settingManager;
        this.zzg = timeSyncStateMap;
        this.zzj = featureFlags;
        this.zzh = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzk(Continuation continuation) {
        zzl zzlVar;
        Object objZzc;
        if (continuation instanceof zzl) {
            zzlVar = (zzl) continuation;
            int i = zzlVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzlVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzlVar = new zzl(this, continuation);
            }
        }
        Object obj = zzlVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzlVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<List<Node>> connectedNodes = this.zzd.getConnectedNodes();
            Intrinsics.checkNotNullExpressionValue(connectedNodes, "getConnectedNodes(...)");
            zzlVar.zzc = 1;
            objZzc = zzbiy.zzc(connectedNodes, zzlVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        if (objZzc == null) {
            objZzc = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str = zzs.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to get connected nodes", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), exc);
                }
            }
            return CollectionsKt.emptyList();
        }
        List list = (List) objZzc;
        String str2 = zzs.zza;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it2 = StringsKt.chunked("Got connected nodes", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList.add(((Node) it3.next()).getId());
        }
        return arrayList;
    }

    private final zzcic zzl() {
        zzcib zzcibVarZzc = zzcic.zzc();
        zzcibVarZzc.zza(true);
        zzcibVarZzc.zzb(true);
        zzjjo zzjjoVarZzR = zzcibVarZzc.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzcic) zzjjoVarZzR;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhwh
    public final void zza(WatchSetupStatus watchSetupStatus) {
        Intrinsics.checkNotNullParameter(watchSetupStatus, "watchSetupStatus");
        String str = zzs.zza;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("initialize", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zza.zza();
        String str2 = zzs.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Initiates time sync between phone and all connected nodes", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        zzb();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhwh
    public final Job zzb() {
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza()), null, null, new zzq(this, null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhwh
    public final Object zzc(String str, Continuation continuation) {
        String str2 = zzs.zza;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("updateTimeForNode for ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.d(str2, it.next());
            }
        }
        this.zzb.zzb(str);
        this.zzi.zza(str);
        Object objZzg = zzg(continuation);
        return objZzg == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzg : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
    
        if (r13 != r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014f A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:15:0x0034, B:73:0x0145, B:75:0x014f, B:76:0x015f, B:78:0x0165, B:79:0x016f), top: B:84:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0122 A[EXC_TOP_SPLITTER, PHI: r2 r4 r12
  0x0122: PHI (r2v6 com.google.android.gms.internal.wear_companion.zzcic) = 
  (r2v5 com.google.android.gms.internal.wear_companion.zzcic)
  (r2v19 com.google.android.gms.internal.wear_companion.zzcic)
 binds: [B:61:0x011f, B:23:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x0122: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v6 java.lang.String) binds: [B:61:0x011f, B:23:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x0122: PHI (r12v6 kotlinx.coroutines.sync.Mutex) = (r12v4 kotlinx.coroutines.sync.Mutex), (r12v16 kotlinx.coroutines.sync.Mutex) binds: [B:61:0x011f, B:23:0x0047] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.google.android.libraries.wear.companion.timesync.impl.zzr] */
    /* JADX WARN: Type inference failed for: r11v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v4 */
    @Override // com.google.android.gms.internal.wear_companion.zzhwh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(String str, Continuation continuation) throws Throwable {
        zzm zzmVar;
        zzcic zzcicVarZzl;
        String str2;
        zzcic zzcicVar;
        Mutex mutex;
        IOException e;
        Mutex mutex2;
        DataStore dataStore;
        zzn zznVar;
        String str3;
        if (continuation instanceof zzm) {
            zzmVar = (zzm) continuation;
            int i = zzmVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzmVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzmVar = new zzm(this, continuation);
            }
        }
        Object objFirst = zzmVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzmVar.zze;
        try {
            try {
            } catch (Throwable th) {
                th = th;
                this.unlock(null);
                throw th;
            }
        } catch (IOException e2) {
            String str4 = zzs.zza;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it = StringsKt.chunked("Exception while reading datastore", 4064 - str4.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str4, it.next(), e2);
                }
            }
            zzcicVarZzl = zzl();
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFirst);
            String str5 = zzs.zza;
            if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                Iterator<String> it2 = StringsKt.chunked("readTimeChangeEvent for ".concat(String.valueOf(str)), 4064 - str5.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str5, it2.next());
                }
            }
            Flow data = this.zzg.getData();
            zzmVar.zza = str;
            zzmVar.zze = 1;
            objFirst = FlowKt.first(data, zzmVar);
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    zzcic zzcicVar2 = zzmVar.zzf;
                    String str6 = (String) zzmVar.zza;
                    ResultKt.throwOnFailure(objFirst);
                    str2 = str6;
                    zzcicVar = zzcicVar2;
                    mutex = this.zzh;
                    zzmVar.zza = str2;
                    zzmVar.zzf = zzcicVar;
                    zzmVar.zzb = mutex;
                    zzmVar.zze = 3;
                    if (mutex.lock(null, zzmVar) != coroutine_suspended) {
                        dataStore = this.zzg;
                        zznVar = new zzn(zzcicVar, str2, null);
                        zzmVar.zza = mutex;
                        zzmVar.zzf = null;
                        zzmVar.zzb = null;
                        zzmVar.zze = 4;
                        if (dataStore.updateData(zznVar, zzmVar) != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) zzmVar.zza;
                    try {
                        ResultKt.throwOnFailure(objFirst);
                    } catch (IOException e3) {
                        e = e3;
                        str3 = zzs.zza;
                        if (Log.isLoggable(str3, 6)) {
                            Iterator<String> it3 = StringsKt.chunked("Exception while writing to datastore", 4064 - str3.length()).iterator();
                            while (it3.hasNext()) {
                                Log.e(str3, it3.next(), e);
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    }
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                }
                mutex = (Mutex) zzmVar.zzb;
                zzcicVar = zzmVar.zzf;
                str2 = (String) zzmVar.zza;
                ResultKt.throwOnFailure(objFirst);
                try {
                    dataStore = this.zzg;
                    zznVar = new zzn(zzcicVar, str2, null);
                    zzmVar.zza = mutex;
                    zzmVar.zzf = null;
                    zzmVar.zzb = null;
                    zzmVar.zze = 4;
                } catch (IOException e4) {
                    Mutex mutex3 = mutex;
                    e = e4;
                    mutex2 = mutex3;
                    str3 = zzs.zza;
                    if (Log.isLoggable(str3, 6)) {
                    }
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    Mutex mutex4 = mutex;
                    th = th2;
                    this = mutex4;
                    this.unlock(null);
                    throw th;
                }
                if (dataStore.updateData(zznVar, zzmVar) != coroutine_suspended) {
                    mutex2 = mutex;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            str = (String) zzmVar.zza;
            ResultKt.throwOnFailure(objFirst);
        }
        zzcicVarZzl = ((zzcii) objFirst).zzb(str, zzl());
        if (zzcicVarZzl != null && !zzcicVarZzl.zza()) {
            return Unit.INSTANCE;
        }
        zzmVar.zza = str;
        zzmVar.zzf = zzcicVarZzl;
        zzmVar.zze = 2;
        if (zzc(str, zzmVar) != coroutine_suspended) {
            str2 = str;
            zzcicVar = zzcicVarZzl;
            mutex = this.zzh;
            zzmVar.zza = str2;
            zzmVar.zzf = zzcicVar;
            zzmVar.zzb = mutex;
            zzmVar.zze = 3;
            if (mutex.lock(null, zzmVar) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ea A[EXC_TOP_SPLITTER, PHI: r2 r3 r11
  0x00ea: PHI (r2v14 com.google.android.gms.internal.wear_companion.zzcic) = 
  (r2v13 com.google.android.gms.internal.wear_companion.zzcic)
  (r2v18 com.google.android.gms.internal.wear_companion.zzcic)
 binds: [B:45:0x00e7, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x00ea: PHI (r3v3 java.lang.String) = (r3v2 java.lang.String), (r3v6 java.lang.String) binds: [B:45:0x00e7, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x00ea: PHI (r11v3 kotlinx.coroutines.sync.Mutex) = (r11v2 kotlinx.coroutines.sync.Mutex), (r11v11 kotlinx.coroutines.sync.Mutex) binds: [B:45:0x00e7, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzhwh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(String str, Continuation continuation) throws Throwable {
        zzo zzoVar;
        String str2;
        zzcic zzcicVar;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof zzo) {
            zzoVar = (zzo) continuation;
            int i = zzoVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzoVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzoVar = new zzo(this, continuation);
            }
        }
        Object objFirst = zzoVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzoVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFirst);
            String str3 = zzs.zza;
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                Iterator<String> it = StringsKt.chunked("readTimeZoneChangeEvent for ".concat(String.valueOf(str)), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str3, it.next());
                }
            }
            Flow data = this.zzg.getData();
            zzoVar.zza = str;
            zzoVar.zze = 1;
            objFirst = FlowKt.first(data, zzoVar);
            if (objFirst != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                zzcic zzcicVar2 = zzoVar.zzf;
                String str4 = (String) zzoVar.zza;
                ResultKt.throwOnFailure(objFirst);
                str2 = str4;
                zzcicVar = zzcicVar2;
                mutex = this.zzh;
                zzoVar.zza = str2;
                zzoVar.zzf = zzcicVar;
                zzoVar.zzb = mutex;
                zzoVar.zze = 3;
                if (mutex.lock(null, zzoVar) != coroutine_suspended) {
                    DataStore dataStore = this.zzg;
                    zzp zzpVar = new zzp(zzcicVar, str2, null);
                    zzoVar.zza = mutex;
                    zzoVar.zzf = null;
                    zzoVar.zzb = null;
                    zzoVar.zze = 4;
                    objFirst = dataStore.updateData(zzpVar, zzoVar);
                    if (objFirst != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) zzoVar.zza;
                try {
                    ResultKt.throwOnFailure(objFirst);
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            mutex = (Mutex) zzoVar.zzb;
            zzcicVar = zzoVar.zzf;
            str2 = (String) zzoVar.zza;
            ResultKt.throwOnFailure(objFirst);
            try {
                DataStore dataStore2 = this.zzg;
                zzp zzpVar2 = new zzp(zzcicVar, str2, null);
                zzoVar.zza = mutex;
                zzoVar.zzf = null;
                zzoVar.zzb = null;
                zzoVar.zze = 4;
                objFirst = dataStore2.updateData(zzpVar2, zzoVar);
                if (objFirst != coroutine_suspended) {
                    mutex2 = mutex;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                Mutex mutex3 = mutex;
                th = th3;
                mutex2 = mutex3;
                mutex2.unlock(null);
                throw th;
            }
        }
        str = (String) zzoVar.zza;
        ResultKt.throwOnFailure(objFirst);
        zzcic zzcicVarZzb = ((zzcii) objFirst).zzb(str, zzl());
        if (zzcicVarZzb == null || zzcicVarZzb.zzb()) {
            zzoVar.zza = str;
            zzoVar.zzf = zzcicVarZzb;
            zzoVar.zze = 2;
            if (zzf(str, zzoVar) != coroutine_suspended) {
                str2 = str;
                zzcicVar = zzcicVarZzb;
                mutex = this.zzh;
                zzoVar.zza = str2;
                zzoVar.zzf = zzcicVar;
                zzoVar.zzb = mutex;
                zzoVar.zze = 3;
                if (mutex.lock(null, zzoVar) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object zzf(String str, Continuation continuation) {
        String str2 = zzs.zza;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("updateTimeZoneForNode for ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.d(str2, it.next());
            }
        }
        this.zzi.zza(str);
        return Unit.INSTANCE;
    }

    public final Object zzg(Continuation continuation) {
        boolean zIs24HourFormat = DateFormat.is24HourFormat(this.zze);
        String str = zzs.zza;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(zIs24HourFormat).length() + 44);
            sb.append("Setting time format for watches, is24Hour = ");
            sb.append(zIs24HourFormat);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        a aVar = this.zzf;
        SharedSetting SETTING_IS_24_HOUR_FORMAT = zzck.zza;
        Intrinsics.checkNotNullExpressionValue(SETTING_IS_24_HOUR_FORMAT, "SETTING_IS_24_HOUR_FORMAT");
        Object objAwait = aVar.zza(SETTING_IS_24_HOUR_FORMAT, Boxing.boxBoolean(zIs24HourFormat)).await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }
}
