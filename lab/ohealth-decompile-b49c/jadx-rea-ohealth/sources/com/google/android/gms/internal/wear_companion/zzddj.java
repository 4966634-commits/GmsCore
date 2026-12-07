package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigsProvider;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.android.libraries.wear.companion.init.configuration.EsimConfiguration;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes3.dex */
public final class zzddj implements zzdcx {
    public static final zzdcy zza = new zzdcy(null);
    private final zzdco zzb;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzc;
    private final zzdmf zzd;
    private final Map zze;
    private zzdey zzf;
    private EsimConfiguration zzg;
    private final CoroutineScope zzh;
    private final Map zzi;
    private final Executor zzj;
    private final CoroutineDispatcher zzk;
    private final CoroutineScope zzl;
    private final zzdql zzm;

    public zzddj(zzdco esimProfileCacheDao, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfig, zzdmf nonPrimaryIccidsEventChannelProvider, CoroutineDispatcher ioCoroutineDispatcher, zzdql deviceInfoMapStreamProvider) {
        Intrinsics.checkNotNullParameter(esimProfileCacheDao, "esimProfileCacheDao");
        Intrinsics.checkNotNullParameter(carrierConfig, "carrierConfig");
        Intrinsics.checkNotNullParameter(nonPrimaryIccidsEventChannelProvider, "nonPrimaryIccidsEventChannelProvider");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(deviceInfoMapStreamProvider, "deviceInfoMapStreamProvider");
        this.zzb = esimProfileCacheDao;
        this.zzc = carrierConfig;
        this.zzd = nonPrimaryIccidsEventChannelProvider;
        this.zzm = deviceInfoMapStreamProvider;
        this.zze = new LinkedHashMap();
        this.zzh = CoroutineScopeKt.CoroutineScope(ioCoroutineDispatcher);
        this.zzi = new LinkedHashMap();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.zzj = executorServiceNewSingleThreadExecutor;
        CoroutineDispatcher coroutineDispatcherFrom = ExecutorsKt.from((Executor) executorServiceNewSingleThreadExecutor);
        this.zzk = coroutineDispatcherFrom;
        this.zzl = CoroutineScopeKt.CoroutineScope(coroutineDispatcherFrom.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    public static final /* synthetic */ WatchProfileInfo zzl(zzddj zzddjVar, zzdcn zzdcnVar) {
        return new WatchProfileInfo(zzdcnVar.zzb, zzdcnVar.zzc, zzdcnVar.zzd, zzdcnVar.zze, zzdcnVar.zzf, zzdcnVar.zzg == 1);
    }

    public static final /* synthetic */ void zzm(zzddj zzddjVar, String str) {
        Map map = zzddjVar.zzi;
        if (map.get(str) == null) {
            map.put(str, new ArrayList());
        }
    }

    public static final /* synthetic */ WatchProfileInfo zzn(zzddj zzddjVar, String str, String str2) {
        Configuration next;
        Boolean zzb;
        EsimDeviceInfo esimDeviceInfo;
        Object obj = null;
        if (str == null) {
            return null;
        }
        Map map = (Map) zzddjVar.zzm.zza().getCurrentValue();
        String internalModelCode = (map == null || (esimDeviceInfo = (EsimDeviceInfo) map.get(str2)) == null) ? null : esimDeviceInfo.getInternalModelCode();
        EsimConfiguration esimConfiguration = zzddjVar.zzg;
        CarrierConfigsProvider zza2 = esimConfiguration != null ? esimConfiguration.getZza() : null;
        boolean zBooleanValue = false;
        if (esimConfiguration != null && (zzb = esimConfiguration.getZzb()) != null) {
            zBooleanValue = zzb.booleanValue();
        }
        ImmutableList<Configuration> configs = com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(internalModelCode, zza2, Boolean.valueOf(zBooleanValue)).getConfigs();
        Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
        Iterator<Configuration> it = configs.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.getMccmncTuples().contains(str)) {
                break;
            }
        }
        Configuration configuration = next;
        ImmutableList<String> mccmncTuples = configuration != null ? configuration.getMccmncTuples() : null;
        List listZzd = zzddjVar.zzc.zzd();
        ArrayList arrayList = new ArrayList();
        if (mccmncTuples != null) {
            arrayList.addAll(mccmncTuples);
        }
        arrayList.addAll(listZzd);
        List list = (List) zzddjVar.zzi.get(str2);
        if (list == null) {
            return null;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (arrayList.contains(((WatchProfileInfo) next2).getMccMnc())) {
                obj = next2;
                break;
            }
        }
        return (WatchProfileInfo) obj;
    }

    public static final /* synthetic */ List zzt(zzddj zzddjVar, String str) {
        List list = (List) zzddjVar.zzi.get(str);
        return list == null ? new ArrayList() : list;
    }

    public static final /* synthetic */ WatchProfileInfo zzu(zzddj zzddjVar, WatchProfileInfo watchProfileInfo, boolean z) {
        return new WatchProfileInfo(watchProfileInfo.getIccid(), watchProfileInfo.getCarrierId(), watchProfileInfo.getCarrierName(), watchProfileInfo.getMccMnc(), z, watchProfileInfo.getDownloaded());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzv(String str) {
        Set<Function1> set;
        Collection collectionEmptyList;
        Pair pair = (Pair) this.zze.get(str);
        if (pair == null || (set = (Set) pair.getFirst()) == null) {
            return;
        }
        for (Function1 function1 : set) {
            List list = (List) this.zzi.get(str);
            if (list == null || (collectionEmptyList = zzipa.zza(list)) == null) {
                collectionEmptyList = CollectionsKt.emptyList();
            }
            function1.invoke(collectionEmptyList);
        }
    }

    private final void zzw(String str, Function1 function1) {
        BuildersKt__Builders_commonKt.launch$default(this.zzl, null, null, new zzddd(function1, str, null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdcx
    public final void zza(zzdep esimProfile, String peerId) {
        Intrinsics.checkNotNullParameter(esimProfile, "esimProfile");
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        zzw("SaveProfilesIntoCache", new zzddh(esimProfile, peerId, this, null));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdcx
    public final void zzb(String peerId, int i) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        zzw("SavePendingDownloadIntoCache", new zzddg(this, i, peerId, null));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdcx
    public final void zzc(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        zzw("ClearPendingDownloadCache", new zzdda(this, peerId, null));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdcx
    public final void zzd(String iccid, String peerId) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        zzw("DeleteProfileCache", new zzddb(this, peerId, iccid, null));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdcx
    public final void zze(String iccid, String peerId, boolean z) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        zzw("UpdateEnabledStatus", new zzddi(this, peerId, z, iccid, null));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdcx
    public final void zzf(String peerId, Function1 listener) {
        Set set;
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Map map = this.zze;
        if (map.get(peerId) == null) {
            zzdcz zzdczVar = new zzdcz(this, peerId);
            map.put(peerId, new Pair(new LinkedHashSet(), zzdczVar));
            zzdey zzdeyVar = this.zzf;
            if (zzdeyVar != null) {
                zzdeyVar.zzb(peerId, zzdczVar);
            }
        }
        Pair pair = (Pair) map.get(peerId);
        if (pair == null || (set = (Set) pair.getFirst()) == null) {
            return;
        }
        set.add(listener);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdcx
    public final void zzg(zzdey esimCommunicator) {
        Intrinsics.checkNotNullParameter(esimCommunicator, "esimCommunicator");
        this.zzf = esimCommunicator;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdcx
    public final void zzh(EsimConfiguration esimConfiguration) {
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        this.zzg = esimConfiguration;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzdcx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(String str, Continuation continuation) {
        zzddc zzddcVar;
        if (continuation instanceof zzddc) {
            zzddcVar = (zzddc) continuation;
            int i = zzddcVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzddcVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzddcVar = new zzddc(this, continuation);
            }
        }
        Object objZzf = zzddcVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzddcVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            zzdey zzdeyVar = this.zzf;
            if (zzdeyVar != null) {
                zzddcVar.zzd = str;
                zzddcVar.zzc = 1;
                objZzf = zzdeyVar.zzf(str, zzddcVar);
                if (objZzf == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = zzddcVar.zzd;
        ResultKt.throwOnFailure(objZzf);
        List list = (List) objZzf;
        if (list != null) {
            zzk(list, str);
        }
        return Unit.INSTANCE;
    }

    public final Map zzj() {
        return this.zzi;
    }

    public final void zzk(List esimProfiles, String peerId) {
        Intrinsics.checkNotNullParameter(esimProfiles, "esimProfiles");
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        zzw("RefreshProfileCache", new zzdde(this, peerId, esimProfiles, null));
    }
}
