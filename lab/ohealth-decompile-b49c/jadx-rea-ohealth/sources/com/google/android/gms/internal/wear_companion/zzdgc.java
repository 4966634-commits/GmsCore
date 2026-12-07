package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.esim.EsimProfile;
import com.google.android.libraries.wear.companion.esim.PhoneSubscription;
import com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations;
import com.google.android.libraries.wear.companion.esim.service.EsimProfileHandlingService;
import com.google.android.libraries.wear.companion.init.configuration.EsimConfiguration;
import com.google.android.libraries.wear.companion.optin.permissions.PermissionApi;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzdgc implements zzdsr {
    public static final zzdfv zza = new zzdfv(null);
    private static final String[] zzl = zzbni.zza(zzdgx.zza(), "[EsimStartupListener]");
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzb;
    private final zzdks zzc;
    private final zzdmf zzd;
    private final WatchApi zze;
    private final Context zzf;
    private final EsimConfiguration zzg;
    private final PermissionApi zzh;
    private final zzdjm zzi;
    private final CompletableJob zzj;
    private final CoroutineScope zzk;
    private final zzdmg zzm;

    public zzdgc(com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfig, zzdks odsaManager, zzdmg activationEventChannelProvider, zzdmf nonPrimaryIccidsEventChannelProvider, WatchApi watchApi, CoroutineDispatcher mainDispatcher, Context context, EsimConfiguration esimConfiguration, PermissionApi permissionApi, zzdjm esimSetupHelper) {
        Intrinsics.checkNotNullParameter(carrierConfig, "carrierConfig");
        Intrinsics.checkNotNullParameter(odsaManager, "odsaManager");
        Intrinsics.checkNotNullParameter(activationEventChannelProvider, "activationEventChannelProvider");
        Intrinsics.checkNotNullParameter(nonPrimaryIccidsEventChannelProvider, "nonPrimaryIccidsEventChannelProvider");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(permissionApi, "permissionApi");
        Intrinsics.checkNotNullParameter(esimSetupHelper, "esimSetupHelper");
        this.zzb = carrierConfig;
        this.zzc = odsaManager;
        this.zzm = activationEventChannelProvider;
        this.zzd = nonPrimaryIccidsEventChannelProvider;
        this.zze = watchApi;
        this.zzf = context;
        this.zzg = esimConfiguration;
        this.zzh = permissionApi;
        this.zzi = esimSetupHelper;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.zzj = completableJobSupervisorJob$default;
        this.zzk = CoroutineScopeKt.CoroutineScope(mainDispatcher.plus(completableJobSupervisorJob$default));
    }

    public static /* synthetic */ Unit zzg(zzdgc zzdgcVar, Result result) {
        Object zza2 = result.getZza();
        if (Result.m4803isSuccessimpl(zza2)) {
            JobKt__JobKt.cancelChildren$default((Job) zzdgcVar.zzj, (CancellationException) null, 1, (Object) null);
            BuildersKt__Builders_commonKt.launch$default(zzdgcVar.zzk, null, null, new zzdfy(zzdgcVar, (List) zza2, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(List list, Continuation continuation) {
        zzdfz zzdfzVar;
        Iterator it;
        if (continuation instanceof zzdfz) {
            zzdfzVar = (zzdfz) continuation;
            int i = zzdfzVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdfzVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdfzVar = new zzdfz(this, continuation);
            }
        }
        Object obj = zzdfzVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdfzVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.zzh.isPermissionGranted(PermissionApi.PermissionType.PHONE)) {
                String[] strArr = zzl;
                if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                    for (String str : StringsKt.chunked("Active subscription info not available!", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.d(strArr[0], sb.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            it = list.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) zzdfzVar.zza;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            Watch watch = (Watch) it.next();
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(watch.getEsimModel().getDeviceInfoPeerIdMap().toFlow(), watch.getEsimModel().getInstalledProfiles().toFlow(), new zzdga(this, watch, null)));
            zzdgb zzdgbVar = new zzdgb(this, watch);
            zzdfzVar.zza = it;
            zzdfzVar.zzd = 1;
            if (flowDistinctUntilChanged.collect(zzdgbVar, zzdfzVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0086 -> B:27:0x0099). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(List list, CarrierConfigurations carrierConfigurations, String str, Continuation continuation) {
        zzdfx zzdfxVar;
        List listEmptyList;
        Iterator it;
        zzdfx zzdfxVar2;
        CarrierConfigurations carrierConfigurations2;
        String str2;
        zzdfx zzdfxVar3;
        if (continuation instanceof zzdfx) {
            zzdfxVar = (zzdfx) continuation;
            int i = zzdfxVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdfxVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzdfxVar = new zzdfx(this, continuation);
            }
        }
        Object obj = zzdfxVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdfxVar.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (list != null) {
                listEmptyList = new ArrayList();
                for (Object obj2 : list) {
                    if (this.zzi.zzn((EsimProfile) obj2)) {
                        listEmptyList.add(obj2);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            it = listEmptyList.iterator();
            zzdfxVar2 = zzdfxVar;
            carrierConfigurations2 = carrierConfigurations;
            str2 = str;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterator it2 = (Iterator) zzdfxVar.zzc;
            EsimProfile esimProfile = zzdfxVar.zzh;
            it = (Iterator) zzdfxVar.zzb;
            String str3 = zzdfxVar.zzg;
            CarrierConfigurations carrierConfigurations3 = (CarrierConfigurations) zzdfxVar.zza;
            ResultKt.throwOnFailure(obj);
            String str4 = str3;
            carrierConfigurations2 = carrierConfigurations3;
            while (it2.hasNext()) {
                PhoneSubscription phoneSubscription = (PhoneSubscription) it2.next();
                if (this.zzi.zzm(esimProfile, phoneSubscription, carrierConfigurations2)) {
                    this.zzb.zzF(carrierConfigurations2, phoneSubscription);
                    String[] strArr = zzl;
                    boolean z = false;
                    if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                        int length = (4063 - strArr[1].length()) - strArr[0].length();
                        String iccid = esimProfile.getWatchInfo().getIccid();
                        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 39 + String.valueOf(iccid).length());
                        sb.append("Check activation for watch: ");
                        sb.append(str4);
                        sb.append(", profile: ");
                        sb.append(iccid);
                        for (String str5 : StringsKt.chunked(sb.toString(), length)) {
                            String str6 = strArr[1];
                            boolean z2 = z;
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                            sb2.append(str6);
                            sb2.append(" ");
                            sb2.append(str5);
                            Log.d(strArr[z2 ? 1 : 0], sb2.toString());
                            z = z2 ? 1 : 0;
                        }
                    }
                    zzdks zzdksVar = this.zzc;
                    Channel channelZza = this.zzm.zza();
                    String iccid2 = esimProfile.getWatchInfo().getIccid();
                    zzdfxVar.zza = carrierConfigurations2;
                    zzdfxVar.zzg = str4;
                    zzdfxVar.zzb = it;
                    zzdfxVar.zzh = esimProfile;
                    zzdfxVar.zzc = it2;
                    zzdfxVar.zzf = 1;
                    zzdfxVar3 = zzdfxVar;
                    if (zzdks.zzi(zzdksVar, str4, channelZza, null, iccid2, null, null, zzdfxVar3, 52, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    zzdfxVar3 = zzdfxVar;
                }
                zzdfxVar = zzdfxVar3;
            }
            zzdfx zzdfxVar4 = zzdfxVar;
            str2 = str4;
            zzdfxVar2 = zzdfxVar4;
            if (it.hasNext()) {
                esimProfile = (EsimProfile) it.next();
                str4 = str2;
                zzdfxVar = zzdfxVar2;
                it2 = this.zzi.zzg(carrierConfigurations2).iterator();
                while (it2.hasNext()) {
                }
                zzdfx zzdfxVar42 = zzdfxVar;
                str2 = str4;
                zzdfxVar2 = zzdfxVar42;
                if (it.hasNext()) {
                    return Unit.INSTANCE;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String[] strArr = zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("eSIM Initialization", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        EsimProfileHandlingService.zza.zza(this.zzf);
        this.zze.getPairedWatches().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdfw
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzdgc.zzg(this.zza, (Result) obj);
            }
        });
    }
}
