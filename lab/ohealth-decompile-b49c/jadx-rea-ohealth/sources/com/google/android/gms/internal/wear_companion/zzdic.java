package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.ActivationError;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.esim.EsimProfile;
import com.google.android.libraries.wear.companion.esim.PhoneSubscription;
import com.google.android.libraries.wear.companion.esim.ProfileActivation;
import com.google.android.libraries.wear.companion.esim.UserInfo;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.android.libraries.wear.companion.esim.model.EsimModel;
import com.google.android.libraries.wear.companion.esim.provisioning.CreateSetupFlowError;
import com.google.android.libraries.wear.companion.esim.provisioning.ProvisioningMethod;
import com.google.android.libraries.wear.companion.init.configuration.EsimConfiguration;
import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.watch.version.VersionInfo;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.v1o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzdic implements EsimModel {
    private final zzbpg zzA;
    private final zzbpg zzB;

    @GuardedBy("lock")
    private final zzboq zzC;
    private String zzD;
    private ValueStream zzE;
    private final ValueStream zzF;
    private final ValueStream zzG;
    private final ValueStream zzH;
    private final ValueStream zzI;
    private final ValueStream zzJ;
    private final ValueStream zzK;
    private final ValueStream zzL;
    private final zzdmg zzN;
    private final zzdjr zzO;
    private final zzdql zzP;
    private final zzdey zzb;
    private final zzdix zzc;
    private final zzdmf zzd;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zze;
    private final CoroutineDispatcher zzf;
    private final zzdcx zzg;
    private final EsimConfiguration zzh;
    private final zzdks zzi;
    private final zzdjm zzj;
    private final Function1 zzk;
    private final Function2 zzl;
    private final Function1 zzm;
    private final Function1 zzn;
    private final zzdhy zzo;
    private final Object zzp;
    private final CoroutineScope zzq;
    private zzdiw zzr;
    private final AtomicBoolean zzs;
    private zzdiw zzt;
    private WatchProfileInfo zzu;
    private final zzbpg zzv;
    private final zzbpg zzw;
    private final zzbpg zzx;
    private final zzbpg zzy;
    private final zzbpg zzz;
    private static final zzdgy zza = new zzdgy(null);
    private static final String[] zzM = zzbni.zza(zzdgx.zza(), "[EsimModel]");

    public zzdic(zzdey esimCommunicator, zzdix provisioningFlowFactory, zzdmg activationEventChannelProvider, zzdmf nonPrimaryIccidsEventChannelProvider, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfig, CoroutineDispatcher mainDispatcher, CoroutineDispatcher blockingDispatcher, zzdjr esimProfileNicknameManager, zzdcx esimProfileCacheManager, EsimConfiguration esimConfiguration, zzdql deviceInfoMapStreamProvider, zzdks odsaManager, zzdjm esimHelper) {
        Intrinsics.checkNotNullParameter(esimCommunicator, "esimCommunicator");
        Intrinsics.checkNotNullParameter(provisioningFlowFactory, "provisioningFlowFactory");
        Intrinsics.checkNotNullParameter(activationEventChannelProvider, "activationEventChannelProvider");
        Intrinsics.checkNotNullParameter(nonPrimaryIccidsEventChannelProvider, "nonPrimaryIccidsEventChannelProvider");
        Intrinsics.checkNotNullParameter(carrierConfig, "carrierConfig");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(esimProfileNicknameManager, "esimProfileNicknameManager");
        Intrinsics.checkNotNullParameter(esimProfileCacheManager, "esimProfileCacheManager");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(deviceInfoMapStreamProvider, "deviceInfoMapStreamProvider");
        Intrinsics.checkNotNullParameter(odsaManager, "odsaManager");
        Intrinsics.checkNotNullParameter(esimHelper, "esimHelper");
        this.zzb = esimCommunicator;
        this.zzc = provisioningFlowFactory;
        this.zzN = activationEventChannelProvider;
        this.zzd = nonPrimaryIccidsEventChannelProvider;
        this.zze = carrierConfig;
        this.zzf = blockingDispatcher;
        this.zzO = esimProfileNicknameManager;
        this.zzg = esimProfileCacheManager;
        this.zzh = esimConfiguration;
        this.zzP = deviceInfoMapStreamProvider;
        this.zzi = odsaManager;
        this.zzj = esimHelper;
        this.zzk = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdhf
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzdic.zzH(this.zza, (EsimDeviceInfo) obj);
            }
        };
        this.zzl = new Function2() { // from class: com.google.android.gms.internal.wear_companion.zzdgz
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(Object obj, Object obj2) {
                return zzdic.zzag(this.zza, (String) obj, (ProfileActivation) obj2);
            }
        };
        this.zzm = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdha
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzdic.zzJ(this.zza, (List) obj);
            }
        };
        this.zzn = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdhb
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzdic.zzah(this.zza, (List) obj);
            }
        };
        this.zzo = new zzdhy(this);
        this.zzp = new Object();
        this.zzq = CoroutineScopeKt.CoroutineScope(mainDispatcher.plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)));
        this.zzs = new AtomicBoolean(false);
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzv = zzbpgVar;
        zzbpg zzbpgVar2 = new zzbpg(null);
        this.zzw = zzbpgVar2;
        zzbpg zzbpgVar3 = new zzbpg(null);
        this.zzx = zzbpgVar3;
        zzbpg zzbpgVar4 = new zzbpg(null);
        this.zzy = zzbpgVar4;
        this.zzz = new zzbpg(MapsKt.emptyMap());
        zzbpg zzbpgVar5 = new zzbpg(null);
        this.zzA = zzbpgVar5;
        this.zzB = new zzbpg(Boolean.FALSE);
        zzboq zzboqVar = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdhc
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzdic.zzL(this.zza);
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdhd
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzdic.zzM(this.zza);
            }
        }, null);
        this.zzC = zzboqVar;
        this.zzF = zzbpgVar.zzc();
        this.zzG = zzbpgVar2.zzc();
        this.zzH = deviceInfoMapStreamProvider.zza();
        this.zzI = zzbpgVar3.zzc();
        this.zzJ = zzbpgVar4.zzc();
        this.zzK = zzboqVar.zzc();
        this.zzL = zzbpgVar5.zzc();
    }

    public static /* synthetic */ Unit zzH(zzdic zzdicVar, EsimDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        zzdicVar.zzW(deviceInfo);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzJ(zzdic zzdicVar, List profiles) {
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        BuildersKt__Builders_commonKt.launch$default(zzdicVar.zzq, null, null, new zzdhw(zzdicVar, profiles, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzL(zzdic zzdicVar) {
        BuildersKt__Builders_commonKt.launch$default(zzdicVar.zzq, null, null, new zzdhn(zzdicVar, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzM(zzdic zzdicVar) {
        zzdicVar.zzad();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean zzN(zzdic zzdicVar, boolean z, boolean z2) {
        List list;
        if (z2) {
            ValueStream valueStream = zzdicVar.zzI;
            List list2 = (List) valueStream.getCurrentValue();
            if (list2 != null && list2.size() == 1 && (list = (List) valueStream.getCurrentValue()) != null && list.contains(ProvisioningMethod.QR_CODE) && !z) {
                return false;
            }
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzQ(String str, boolean z, Continuation continuation) {
        zzdhx zzdhxVar;
        EsimProfile esimProfile;
        Object next;
        if (continuation instanceof zzdhx) {
            zzdhxVar = (zzdhx) continuation;
            int i = zzdhxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdhxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdhxVar = new zzdhx(this, continuation);
            }
        }
        Object objZzm = zzdhxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdhxVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzm);
            List list = (List) this.zzG.getCurrentValue();
            String str2 = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((EsimProfile) next).getWatchInfo().getIccid(), str)) {
                        break;
                    }
                }
                esimProfile = (EsimProfile) next;
            } else {
                esimProfile = null;
            }
            if (esimProfile == null) {
                String[] strArr = zzM;
                if (Log.isLoggable(strArr[0], 6)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 29);
                    sb.append("Profile with ICCID ");
                    sb.append(str);
                    sb.append(" not found");
                    for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                        String str4 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.e(strArr[0], sb2.toString());
                    }
                }
                return SuccessOrFailure.FAILURE;
            }
            if (esimProfile.getWatchInfo().getEnabled() == z) {
                String[] strArr2 = zzM;
                if (Log.isLoggable(strArr2[0], 5)) {
                    for (String str5 : StringsKt.chunked("Profile already ".concat(true != z ? "disabled" : "enabled"), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str6 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb3.append(str6);
                        sb3.append(" ");
                        sb3.append(str5);
                        Log.w(strArr2[0], sb3.toString());
                    }
                }
                return SuccessOrFailure.SUCCESS;
            }
            if (z && esimProfile.getActivation().getStatus() != ProfileActivation.Status.NONE && esimProfile.getActivation().getStatus() != ProfileActivation.Status.ACTIVATED) {
                String[] strArr3 = zzM;
                if (Log.isLoggable(strArr3[0], 6)) {
                    for (String str7 : StringsKt.chunked("Cannot enable non-activated profile with ICCID ".concat(String.valueOf(str)), (4063 - strArr3[1].length()) - strArr3[0].length())) {
                        String str8 = strArr3[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb4.append(str8);
                        sb4.append(" ");
                        sb4.append(str7);
                        Log.e(strArr3[0], sb4.toString());
                    }
                }
                return SuccessOrFailure.FAILURE;
            }
            zzdey zzdeyVar = this.zzb;
            String str9 = this.zzD;
            if (str9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nodeId");
            } else {
                str2 = str9;
            }
            zzdhxVar.zzc = 1;
            objZzm = zzdeyVar.zzm(str2, str, z, zzdhxVar);
            if (objZzm == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzm);
        }
        return Intrinsics.areEqual(objZzm, zzdew.zza) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
    }

    private final void zzR(String str) {
        EsimProfile esimProfile;
        Object next;
        List list = (List) this.zzG.getCurrentValue();
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((EsimProfile) next).getWatchInfo().getIccid(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            esimProfile = (EsimProfile) next;
        } else {
            esimProfile = null;
        }
        if (esimProfile == null) {
            String[] strArr = zzM;
            String str2 = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 58);
                sb.append("Profile with IccId ");
                sb.append(str);
                sb.append(" not found. Cannot manage subscription.");
                for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.d(strArr[0], sb2.toString());
                }
                return;
            }
            return;
        }
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) this.zzF.getCurrentValue();
        String internalModelCode = esimDeviceInfo != null ? esimDeviceInfo.getInternalModelCode() : null;
        EsimConfiguration esimConfiguration = this.zzh;
        CarrierConfigurations carrierConfigurationsZzb = com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(internalModelCode, esimConfiguration.getZza(), esimConfiguration.getZzb());
        zzdjm zzdjmVar = this.zzj;
        Iterator it2 = zzdjmVar.zzg(carrierConfigurationsZzb).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (zzdjmVar.zzj(esimProfile.getWatchInfo(), (PhoneSubscription) next2, carrierConfigurationsZzb, (Map) this.zzz.zza())) {
                obj = next2;
                break;
            }
        }
        PhoneSubscription phoneSubscription = (PhoneSubscription) obj;
        if (phoneSubscription != null) {
            setSubscriptionForProvisioning(phoneSubscription);
            return;
        }
        String[] strArr2 = zzM;
        String str5 = strArr2[0];
        if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
            int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
            int carrierId = esimProfile.getWatchInfo().getCarrierId();
            StringBuilder sb3 = new StringBuilder(String.valueOf(carrierId).length() + 115);
            sb3.append("No matching phone subscription found for profile's carrier (carrierId = ");
            sb3.append(carrierId);
            sb3.append("). Subscription management is not supported");
            for (String str6 : StringsKt.chunked(sb3.toString(), length2)) {
                String str7 = strArr2[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                sb4.append(str7);
                sb4.append(" ");
                sb4.append(str6);
                Log.d(strArr2[0], sb4.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzS() {
        List list = (List) this.zzI.getCurrentValue();
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            String[] strArr = zzM;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("No provisioning methods available. Esim provisioning should not allowed", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            return false;
        }
        String[] strArr2 = zzM;
        if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            int size = list.size();
            StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 33 + String.valueOf(list).length());
            sb2.append(size);
            sb2.append(" provisioning methods available: ");
            sb2.append(list);
            for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                String str4 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.d(strArr2[0], sb3.toString());
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List zzT(List list, List list2) {
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) this.zzF.getCurrentValue();
        String internalModelCode = esimDeviceInfo != null ? esimDeviceInfo.getInternalModelCode() : null;
        EsimConfiguration esimConfiguration = this.zzh;
        CarrierConfigurations carrierConfigurationsZzb = com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(internalModelCode, esimConfiguration.getZza(), esimConfiguration.getZzb());
        if (this.zze.zzH()) {
            String[] strArr = zzM;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Using test config, return first active subscriptions", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            return this.zzj.zzg(carrierConfigurationsZzb);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            PhoneSubscription phoneSubscription = (PhoneSubscription) obj;
            ImmutableList<Configuration> configs = carrierConfigurationsZzb.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            if (configs == null || !configs.isEmpty()) {
                Iterator<Configuration> it = configs.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Configuration next = it.next();
                        zzdjm zzdjmVar = this.zzj;
                        Intrinsics.checkNotNull(next);
                        if (zzdjmVar.zzp(next, phoneSubscription)) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            PhoneSubscription phoneSubscription2 = (PhoneSubscription) obj2;
            List list3 = list2;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    if (this.zzj.zzj(((EsimProfile) it2.next()).getWatchInfo(), phoneSubscription2, carrierConfigurationsZzb, (Map) this.zzz.zza())) {
                        break;
                    }
                }
            }
            arrayList2.add(obj2);
        }
        return arrayList2;
    }

    private final void zzU() {
        String[] strArr = zzM;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Register subscription changed listener", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        this.zzj.zzh(this.zzo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0084 -> B:20:0x0087). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzV(List list, Continuation continuation) {
        zzdia zzdiaVar;
        ArrayList arrayList;
        Iterator it;
        int i;
        if (continuation instanceof zzdia) {
            zzdiaVar = (zzdia) continuation;
            int i2 = zzdiaVar.zzf;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzdiaVar.zzf = i2 - Integer.MIN_VALUE;
            } else {
                zzdiaVar = new zzdia(this, continuation);
            }
        }
        Object objZzp = zzdiaVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzdiaVar.zzf;
        int i4 = 1;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objZzp);
            List list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            it = list2.iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r4 = (Collection) zzdiaVar.zzc;
            WatchProfileInfo watchProfileInfo = zzdiaVar.zzg;
            Iterator it2 = (Iterator) zzdiaVar.zzb;
            ?? r8 = (Collection) zzdiaVar.zza;
            ResultKt.throwOnFailure(objZzp);
            ArrayList arrayList2 = r4;
            arrayList = r8;
            Iterator it3 = it2;
            WatchProfileInfo watchProfileInfo2 = watchProfileInfo;
            ProfileActivation profileActivation = (ProfileActivation) objZzp;
            String[] strArr = zzM;
            if (Log.isLoggable(strArr[0], 4)) {
                i = i4;
            } else {
                int length = (4063 - strArr[i4].length()) - strArr[0].length();
                String iccid = watchProfileInfo2.getIccid();
                boolean enabled = watchProfileInfo2.getEnabled();
                int length2 = String.valueOf(iccid).length();
                i = i4;
                StringBuilder sb = new StringBuilder(length2 + 47 + String.valueOf(profileActivation).length() + 14 + String.valueOf(enabled).length());
                sb.append("Got eSIM profile info for ");
                sb.append(iccid);
                sb.append(" with service state: ");
                sb.append(profileActivation);
                sb.append(", is enabled: ");
                sb.append(enabled);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[i];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.i(strArr[0], sb2.toString());
                }
            }
            if (profileActivation == null) {
                profileActivation = new ProfileActivation(null, false, false, 7, null);
            }
            arrayList2.add(new EsimProfile(watchProfileInfo2, profileActivation, new UserInfo(this.zzO.zzb(watchProfileInfo2.getIccid()))));
            i4 = i;
            it = it3;
            if (it.hasNext()) {
                WatchProfileInfo watchProfileInfo3 = (WatchProfileInfo) it.next();
                zzdey zzdeyVar = this.zzb;
                String iccid2 = watchProfileInfo3.getIccid();
                zzdiaVar.zza = arrayList;
                zzdiaVar.zzb = it;
                zzdiaVar.zzg = watchProfileInfo3;
                zzdiaVar.zzc = arrayList;
                zzdiaVar.zzf = i4;
                objZzp = zzdeyVar.zzp(iccid2, zzdiaVar);
                if (objZzp == coroutine_suspended) {
                    return coroutine_suspended;
                }
                it3 = it;
                watchProfileInfo2 = watchProfileInfo3;
                arrayList2 = arrayList;
                ProfileActivation profileActivation2 = (ProfileActivation) objZzp;
                String[] strArr2 = zzM;
                if (Log.isLoggable(strArr2[0], 4)) {
                }
                if (profileActivation2 == null) {
                }
                arrayList2.add(new EsimProfile(watchProfileInfo2, profileActivation2, new UserInfo(this.zzO.zzb(watchProfileInfo2.getIccid()))));
                i4 = i;
                it = it3;
                if (it.hasNext()) {
                    zzX(arrayList);
                    return Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzW(EsimDeviceInfo esimDeviceInfo) {
        String[] strArr = zzM;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("EID = ".concat(String.valueOf(esimDeviceInfo.getEid())), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzv.zzb(esimDeviceInfo);
        zzdql zzdqlVar = this.zzP;
        String str3 = this.zzD;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeId");
            str3 = null;
        }
        zzdqlVar.zzb(str3, esimDeviceInfo);
        updateSupportedFlowsValueStream();
    }

    private final void zzX(List list) {
        String[] strArr = zzM;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(list).length() + 41);
            Objects.toString(list);
            for (String str : StringsKt.chunked("Update install profile value stream with ".concat(String.valueOf(list)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        this.zzw.zzb(list);
        zzaa(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    private final List zzY() {
        ?? r16;
        ?? r17;
        Object next;
        EsimProfile esimProfile;
        String str;
        Collection collectionValues;
        List listFlatten;
        Object next2;
        List list = (List) this.zzG.getCurrentValue();
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) this.zzF.getCurrentValue();
        Map map = (Map) this.zzz.zza();
        boolean z = true;
        boolean z2 = false;
        if (esimDeviceInfo == null || !EsimDeviceInfo.INSTANCE.zza(esimDeviceInfo)) {
            String[] strArr = zzM;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str2 : StringsKt.chunked("no eSIM device information, either the watch is not an eSIM supported watch or data items have not been synced yet.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.w(strArr[0], sb.toString());
                }
            }
            return CollectionsKt.emptyList();
        }
        if (list == null) {
            String[] strArr2 = zzM;
            if (Log.isLoggable(strArr2[0], 5)) {
                for (String str4 : StringsKt.chunked("installed profiles data is not ready yet.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str5 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.w(strArr2[0], sb2.toString());
                }
            }
            return CollectionsKt.emptyList();
        }
        String[] strArr3 = zzM;
        if (Log.isLoggable(strArr3[0], 4)) {
            int length = (4063 - strArr3[1].length()) - strArr3[0].length();
            int iZzc = this.zze.zzc();
            StringBuilder sb3 = new StringBuilder(String.valueOf(iZzc).length() + 28);
            sb3.append("Getting supported flows for ");
            sb3.append(iZzc);
            for (String str6 : StringsKt.chunked(sb3.toString(), length)) {
                String str7 = strArr3[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                sb4.append(str7);
                sb4.append(" ");
                sb4.append(str6);
                Log.i(strArr3[0], sb4.toString());
            }
        }
        ArrayList arrayList = new ArrayList();
        List list2 = list;
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                r16 = z;
                r17 = z2;
                next = null;
                break;
            }
            next = it.next();
            EsimProfile esimProfile2 = (EsimProfile) next;
            r16 = z;
            r17 = z2;
            if (this.zzj.zze(esimProfile2.getWatchInfo(), this.zze) && esimProfile2.getActivation().getStatus() != ProfileActivation.Status.ACTIVATING && esimProfile2.getActivation().getStatus() != ProfileActivation.Status.DEACTIVATED_NO_REUSE) {
                break;
            }
            z = r16 == true ? 1 : 0;
            z2 = r17 == true ? 1 : 0;
        }
        ?? r5 = ((EsimProfile) next) == null ? r16 : r17;
        if (r5 != false) {
            com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zze;
            if (zzfVar.zzc() == 1989) {
                arrayList.add(ProvisioningMethod.FI);
                if (Log.isLoggable(strArr3[r17], 4)) {
                    for (String str8 : StringsKt.chunked("allowing eSIM setup for Fi.", (4063 - strArr3[r16].length()) - strArr3[r17].length())) {
                        String str9 = strArr3[r16];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                        sb5.append(str9);
                        sb5.append(" ");
                        sb5.append(str8);
                        Log.i(strArr3[r17], sb5.toString());
                    }
                }
            }
            if (zzfVar.zzk() || zzfVar.zzl()) {
                arrayList.add(ProvisioningMethod.DEFAULT_SMDP_SMDS);
                if (Log.isLoggable(strArr3[r17], 4)) {
                    for (String str10 : StringsKt.chunked("allowing eSIM setup by default SM-DP/DS.", (4063 - strArr3[r16].length()) - strArr3[r17].length())) {
                        String str11 = strArr3[r16];
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                        sb6.append(str11);
                        sb6.append(" ");
                        sb6.append(str10);
                        Log.i(strArr3[r17], sb6.toString());
                    }
                }
            }
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                esimProfile = null;
                break;
            }
            ?? next3 = it2.next();
            EsimProfile esimProfile3 = (EsimProfile) next3;
            if (map == null || (collectionValues = map.values()) == null || (listFlatten = CollectionsKt.flatten(collectionValues)) == null) {
                str = null;
            } else {
                Iterator it3 = listFlatten.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                    if (Intrinsics.areEqual((String) next2, esimProfile3.getWatchInfo().getIccid())) {
                        break;
                    }
                }
                str = (String) next2;
            }
            if (str != null && this.zzj.zze(esimProfile3.getWatchInfo(), this.zze) && esimProfile3.getActivation().getStatus() != ProfileActivation.Status.ACTIVATING && esimProfile3.getActivation().getStatus() != ProfileActivation.Status.DEACTIVATED_NO_REUSE) {
                esimProfile = next3;
                break;
            }
        }
        if (esimProfile == null) {
            if (this.zze.zzj()) {
                if (!StringsKt.isBlank(esimDeviceInfo.getModel()) && !StringsKt.isBlank(esimDeviceInfo.getManufacturer())) {
                    arrayList.add(ProvisioningMethod.ODSA);
                    if (Log.isLoggable(strArr3[r17], 4)) {
                        for (String str12 : StringsKt.chunked("allowing eSIM setup by ODSA.", (4063 - strArr3[r16].length()) - strArr3[r17].length())) {
                            String str13 = strArr3[r16];
                            StringBuilder sb7 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str12).length());
                            sb7.append(str13);
                            sb7.append(" ");
                            sb7.append(str12);
                            Log.i(strArr3[r17], sb7.toString());
                        }
                    }
                } else if (Log.isLoggable(strArr3[r17], 5)) {
                    for (String str14 : StringsKt.chunked("Carrier supports ODSA but missing model and manufacturer info.", (4063 - strArr3[r16].length()) - strArr3[r17].length())) {
                        String str15 = strArr3[r16];
                        StringBuilder sb8 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                        sb8.append(str15);
                        sb8.append(" ");
                        sb8.append(str14);
                        Log.w(strArr3[r17], sb8.toString());
                    }
                }
            }
        } else if (Log.isLoggable(strArr3[r17], 4)) {
            for (String str16 : StringsKt.chunked("watch already has a matched profile installed.", (4063 - strArr3[r16].length()) - strArr3[r17].length())) {
                String str17 = strArr3[r16];
                StringBuilder sb9 = new StringBuilder(String.valueOf(str17).length() + 1 + String.valueOf(str16).length());
                sb9.append(str17);
                sb9.append(" ");
                sb9.append(str16);
                Log.i(strArr3[r17], sb9.toString());
            }
        }
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar2 = this.zze;
        boolean zZzi = zzfVar2.zzi();
        if (r5 != false && zzfVar2.zzi()) {
            if (Log.isLoggable(strArr3[r17], 4)) {
                int length2 = (4063 - strArr3[r16].length()) - strArr3[r17].length();
                StringBuilder sb10 = new StringBuilder(String.valueOf(zZzi).length() + 90);
                sb10.append("device is allowing eSIM setup by Qrcode. not subscribed : true, carrier support qr code: ");
                sb10.append(zZzi);
                sb10.append(" ");
                for (String str18 : StringsKt.chunked(sb10.toString(), length2)) {
                    String str19 = strArr3[r16];
                    StringBuilder sb11 = new StringBuilder(String.valueOf(str19).length() + 1 + String.valueOf(str18).length());
                    sb11.append(str19);
                    sb11.append(" ");
                    sb11.append(str18);
                    Log.i(strArr3[r17], sb11.toString());
                }
            }
            arrayList.add(ProvisioningMethod.QR_CODE);
        }
        if (arrayList.isEmpty() && Log.isLoggable(strArr3[r17], 4)) {
            int length3 = (4063 - strArr3[r16].length()) - strArr3[r17].length();
            int iZzc2 = zzfVar2.zzc();
            StringBuilder sb12 = new StringBuilder(String.valueOf(iZzc2).length() + 32);
            sb12.append("No supported setup methods for ");
            sb12.append(iZzc2);
            sb12.append(".");
            for (String str20 : StringsKt.chunked(sb12.toString(), length3)) {
                String str21 = strArr3[r16];
                StringBuilder sb13 = new StringBuilder(String.valueOf(str21).length() + 1 + String.valueOf(str20).length());
                sb13.append(str21);
                sb13.append(" ");
                sb13.append(str20);
                Log.i(strArr3[r17], sb13.toString());
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzZ(List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((WatchProfileInfo) next).getEnabled()) {
                    break;
                }
            }
        }
        WatchProfileInfo watchProfileInfo = (WatchProfileInfo) next;
        this.zzu = watchProfileInfo;
        zzab(watchProfileInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0482 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03d9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01e0 -> B:82:0x0390). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x021f -> B:82:0x0390). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0272 -> B:82:0x0390). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x02bd -> B:82:0x0390). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x030c -> B:82:0x0390). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x035b -> B:82:0x0390). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x03d1 -> B:91:0x03d5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zza(zzdic zzdicVar, EsimModel.CompanionServiceType companionServiceType, Continuation continuation) {
        zzdho zzdhoVar;
        boolean z;
        Iterator it;
        CarrierConfigurations carrierConfigurations;
        List list;
        EsimModel.CompanionServiceType companionServiceType2;
        int i;
        Configuration next;
        zzdic zzdicVar2 = zzdicVar;
        if (continuation instanceof zzdho) {
            zzdhoVar = (zzdho) continuation;
            int i2 = zzdhoVar.zzf;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzdhoVar.zzf = i2 - Integer.MIN_VALUE;
            } else {
                zzdhoVar = new zzdho(zzdicVar2, continuation);
            }
        }
        Object obj = zzdhoVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzdhoVar.zzf;
        int i4 = 4;
        int i5 = 3;
        boolean z2 = false;
        int i6 = 1;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr = zzM;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(String.valueOf(companionServiceType).length() + 54);
                Objects.toString(companionServiceType);
                for (String str2 : StringsKt.chunked("getEligiblePhoneSubscriptionList - companionService = ".concat(String.valueOf(companionServiceType)), length)) {
                    String str3 = strArr[1];
                    boolean z3 = z2;
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[z3 ? 1 : 0], sb.toString());
                    z2 = z3 ? 1 : 0;
                }
            }
            z = z2;
            EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) zzdicVar2.zzF.getCurrentValue();
            String internalModelCode = esimDeviceInfo != null ? esimDeviceInfo.getInternalModelCode() : null;
            EsimConfiguration esimConfiguration = zzdicVar2.zzh;
            CarrierConfigurations carrierConfigurationsZzb = com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(internalModelCode, esimConfiguration.getZza(), esimConfiguration.getZzb());
            List listZzg = zzdicVar2.zzj.zzg(carrierConfigurationsZzb);
            ArrayList arrayList = new ArrayList();
            it = listZzg.iterator();
            carrierConfigurations = carrierConfigurationsZzb;
            list = arrayList;
            companionServiceType2 = companionServiceType;
            if (it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            PhoneSubscription phoneSubscription = zzdhoVar.zzi;
            it = (Iterator) zzdhoVar.zzc;
            list = (List) zzdhoVar.zzb;
            carrierConfigurations = (CarrierConfigurations) zzdhoVar.zza;
            EsimModel.CompanionServiceType companionServiceType3 = zzdhoVar.zzh;
            zzdic zzdicVar3 = zzdhoVar.zzg;
            ResultKt.throwOnFailure(obj);
            z = false;
            if (obj instanceof zzdko) {
                String[] strArr2 = zzM;
                String str4 = strArr2[z ? 1 : 0];
                if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                    int length2 = (4063 - strArr2[1].length()) - strArr2[z ? 1 : 0].length();
                    int carrierId = phoneSubscription.getCarrierId();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(carrierId).length() + 74);
                    sb2.append("getEligiblePhoneSubscriptionList - Carrier ");
                    sb2.append(carrierId);
                    sb2.append(" does not support this device. ");
                    for (String str5 : StringsKt.chunked(sb2.toString(), length2)) {
                        String str6 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb3.append(str6);
                        sb3.append(" ");
                        sb3.append(str5);
                        Log.d(strArr2[z ? 1 : 0], sb3.toString());
                    }
                }
                i = 1;
                zzdicVar3.zze.zzI();
                companionServiceType2 = companionServiceType3;
                zzdicVar2 = zzdicVar3;
            } else {
                i = 1;
                PhoneSubscription phoneSubscription2 = phoneSubscription;
                companionServiceType2 = companionServiceType3;
                zzdicVar2 = zzdicVar3;
                list.add(phoneSubscription2);
            }
            i6 = i;
            i4 = 4;
            i5 = 3;
            if (it.hasNext()) {
                PhoneSubscription phoneSubscription3 = (PhoneSubscription) it.next();
                String[] strArr3 = zzM;
                String str7 = strArr3[z ? 1 : 0];
                if (zzbne.zza() ? Log.isLoggable(str7, i5) : Log.isLoggable(str7, i4)) {
                    int length3 = (4063 - strArr3[i6].length()) - strArr3[z ? 1 : 0].length();
                    String serviceProviderName = phoneSubscription3.getServiceProviderName();
                    i = i6;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(serviceProviderName).length() + 47);
                    sb4.append("getEligiblePhoneSubscriptionList - Checking ");
                    sb4.append(serviceProviderName);
                    sb4.append("...");
                    for (String str8 : StringsKt.chunked(sb4.toString(), length3)) {
                        String str9 = strArr3[i];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                        sb5.append(str9);
                        sb5.append(" ");
                        sb5.append(str8);
                        Log.d(strArr3[z ? 1 : 0], sb5.toString());
                    }
                } else {
                    i = i6;
                }
                v1o<Configuration> it2 = carrierConfigurations.getConfigs().iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    zzdjm zzdjmVar = zzdicVar2.zzj;
                    Intrinsics.checkNotNull(next);
                    if (zzdjmVar.zzp(next, phoneSubscription3)) {
                        break;
                    }
                }
                if (next == null) {
                    if (Log.isLoggable(strArr3[z ? 1 : 0], zzbne.zza() ? 3 : 4)) {
                        int length4 = (4063 - strArr3[i].length()) - strArr3[z ? 1 : 0].length();
                        int carrierId2 = phoneSubscription3.getCarrierId();
                        StringBuilder sb6 = new StringBuilder(String.valueOf(carrierId2).length() + 82);
                        sb6.append("getEligiblePhoneSubscriptionList - Carrier ");
                        sb6.append(carrierId2);
                        sb6.append(" is not supported. Config is not found.");
                        for (String str10 : StringsKt.chunked(sb6.toString(), length4)) {
                            String str11 = strArr3[i];
                            StringBuilder sb7 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                            sb7.append(str11);
                            sb7.append(" ");
                            sb7.append(str10);
                            Log.d(strArr3[z ? 1 : 0], sb7.toString());
                        }
                    }
                } else if (!next.getCompanionServices().contains(zzdicVar2.zzae(companionServiceType2))) {
                    if (Log.isLoggable(strArr3[z ? 1 : 0], zzbne.zza() ? 3 : 4)) {
                        int length5 = (4063 - strArr3[i].length()) - strArr3[z ? 1 : 0].length();
                        int carrierId3 = phoneSubscription3.getCarrierId();
                        StringBuilder sb8 = new StringBuilder(String.valueOf(carrierId3).length() + 61 + String.valueOf(companionServiceType2).length());
                        sb8.append("getEligiblePhoneSubscriptionList - Carrier ");
                        sb8.append(carrierId3);
                        sb8.append(" does not support ");
                        sb8.append(companionServiceType2);
                        for (String str12 : StringsKt.chunked(sb8.toString(), length5)) {
                            String str13 = strArr3[i];
                            StringBuilder sb9 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str12).length());
                            sb9.append(str13);
                            sb9.append(" ");
                            sb9.append(str12);
                            Log.d(strArr3[z ? 1 : 0], sb9.toString());
                        }
                    }
                } else if (!next.getSetupMechanisms().isEmpty()) {
                    phoneSubscription3.zzh(zzdicVar2.zzaf(phoneSubscription3, carrierConfigurations));
                    if (zzdicVar2.zzj.zzk(carrierConfigurations, phoneSubscription3)) {
                        zzdicVar2.zze.zzF(carrierConfigurations, phoneSubscription3);
                        zzdks zzdksVar = zzdicVar2.zzi;
                        String str14 = zzdicVar2.zzD;
                        if (str14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("nodeId");
                            str14 = null;
                        }
                        Configuration.CompanionService companionServiceZzae = zzdicVar2.zzae(companionServiceType2);
                        zzdhoVar.zzg = zzdicVar2;
                        zzdhoVar.zzh = companionServiceType2;
                        zzdhoVar.zza = carrierConfigurations;
                        zzdhoVar.zzb = list;
                        zzdhoVar.zzc = it;
                        zzdhoVar.zzi = phoneSubscription3;
                        zzdhoVar.zzf = i;
                        Object objZzm = zzdksVar.zzm(str14, companionServiceZzae, null, zzdhoVar);
                        if (objZzm == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        zzdicVar3 = zzdicVar2;
                        companionServiceType3 = companionServiceType2;
                        obj = objZzm;
                        phoneSubscription = phoneSubscription3;
                        if (obj instanceof zzdko) {
                        }
                    } else {
                        list.add(phoneSubscription3);
                    }
                } else if (Log.isLoggable(strArr3[z ? 1 : 0], zzbne.zza() ? 3 : 4)) {
                    int length6 = (4063 - strArr3[i].length()) - strArr3[z ? 1 : 0].length();
                    int carrierId4 = phoneSubscription3.getCarrierId();
                    ImmutableList<Configuration.SetupMechanism> setupMechanisms = next.getSetupMechanisms();
                    StringBuilder sb10 = new StringBuilder(String.valueOf(carrierId4).length() + 106 + String.valueOf(setupMechanisms).length());
                    sb10.append("getEligiblePhoneSubscriptionList - Carrier ");
                    sb10.append(carrierId4);
                    sb10.append(" does not have a valid provisioning method. supported methods: ");
                    sb10.append(setupMechanisms);
                    for (String str15 : StringsKt.chunked(sb10.toString(), length6)) {
                        String str16 = strArr3[i];
                        StringBuilder sb11 = new StringBuilder(String.valueOf(str16).length() + 1 + String.valueOf(str15).length());
                        sb11.append(str16);
                        sb11.append(" ");
                        sb11.append(str15);
                        Log.d(strArr3[z ? 1 : 0], sb11.toString());
                    }
                }
                i6 = i;
                i4 = 4;
                i5 = 3;
                if (it.hasNext()) {
                    return list;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaa(List list) {
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) this.zzF.getCurrentValue();
        String internalModelCode = esimDeviceInfo != null ? esimDeviceInfo.getInternalModelCode() : null;
        EsimConfiguration esimConfiguration = this.zzh;
        List listZzT = zzT(this.zzj.zzg(com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(internalModelCode, esimConfiguration.getZza(), esimConfiguration.getZzb())), list == null ? CollectionsKt.emptyList() : list);
        String[] strArr = zzM;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int size = listZzT.size();
            WatchProfileInfo watchProfileInfo = this.zzu;
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 70 + String.valueOf(watchProfileInfo).length() + 22 + String.valueOf(list).length());
            sb.append("Active subscriptions excluding installed profiles: ");
            sb.append(size);
            sb.append(", enabled profile: ");
            sb.append(watchProfileInfo);
            sb.append(", installed profiles: ");
            sb.append(list);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        this.zzA.zzb(listZzT);
        BuildersKt__Builders_commonKt.launch$default(this.zzq, null, null, new zzdhz(this, listZzT, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzab(WatchProfileInfo watchProfileInfo) {
        List list;
        if (watchProfileInfo != null) {
            synchronized (this.zzp) {
                try {
                    zzboq zzboqVar = this.zzC;
                    boolean z = false;
                    if (!doesWatchProfileExistOnPhone(watchProfileInfo) && (list = (List) this.zzL.getCurrentValue()) != null && !list.isEmpty()) {
                        z = true;
                    }
                    zzboqVar.zzb(Boolean.valueOf(z));
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final void zzac(List list, CarrierConfigurations carrierConfigurations, String str, CoroutineDispatcher coroutineDispatcher) {
        List<EsimProfile> listEmptyList;
        String str2;
        zzdic zzdicVar = this;
        if (list != null) {
            listEmptyList = new ArrayList();
            for (Object obj : list) {
                if (zzdicVar.zzj.zzn((EsimProfile) obj)) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        for (EsimProfile esimProfile : listEmptyList) {
            zzdjm zzdjmVar = zzdicVar.zzj;
            for (PhoneSubscription phoneSubscription : zzdjmVar.zzg(carrierConfigurations)) {
                if (zzdjmVar.zzm(esimProfile, phoneSubscription, carrierConfigurations)) {
                    zzdicVar.zze.zzF(carrierConfigurations, phoneSubscription);
                    String[] strArr = zzM;
                    if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                        int length = (4063 - strArr[1].length()) - strArr[0].length();
                        String iccid = esimProfile.getWatchInfo().getIccid();
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 39 + String.valueOf(iccid).length());
                        sb.append("Check activation for watch: ");
                        str2 = str;
                        sb.append(str2);
                        sb.append(", profile: ");
                        sb.append(iccid);
                        for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                            String str4 = strArr[1];
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                            sb2.append(str4);
                            sb2.append(" ");
                            sb2.append(str3);
                            Log.d(strArr[0], sb2.toString());
                        }
                    } else {
                        str2 = str;
                    }
                    BuildersKt__Builders_commonKt.launch$default(zzdicVar.zzq, null, null, new zzdhh(zzdicVar, str2, esimProfile, coroutineDispatcher, null), 3, null);
                }
                zzdicVar = this;
            }
            zzdicVar = this;
        }
    }

    private final void zzad() {
        String[] strArr = zzM;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("Unregister carrier mismatch handlers", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzdey zzdeyVar = this.zzb;
        String str3 = this.zzD;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeId");
            str3 = null;
        }
        zzdeyVar.zzc(str3, this.zzn);
    }

    private final Configuration.CompanionService zzae(EsimModel.CompanionServiceType companionServiceType) {
        int i = zzdhg.zza[companionServiceType.ordinal()];
        if (i == 1) {
            return Configuration.CompanionService.SHARED_NUMBER;
        }
        if (i == 2) {
            return Configuration.CompanionService.FAMILY_NUMBER;
        }
        if (i == 3) {
            return Configuration.CompanionService.DIFF_NUMBER;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final EsimProfile zzaf(PhoneSubscription phoneSubscription, CarrierConfigurations carrierConfigurations) {
        List<EsimProfile> list = (List) this.zzG.getCurrentValue();
        if (list == null) {
            return null;
        }
        for (EsimProfile esimProfile : list) {
            if (this.zzj.zzj(esimProfile.getWatchInfo(), phoneSubscription, carrierConfigurations, (Map) this.zzz.zza())) {
                String[] strArr = zzM;
                if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    int carrierId = phoneSubscription.getCarrierId();
                    WatchProfileInfo watchInfo = esimProfile.getWatchInfo();
                    StringBuilder sb = new StringBuilder(String.valueOf(carrierId).length() + 95 + String.valueOf(watchInfo).length());
                    sb.append("getEligiblePhoneSubscriptionList - Carrier ");
                    sb.append(carrierId);
                    sb.append(" is already installed on the watch. Watch profile = ");
                    sb.append(watchInfo);
                    for (String str : StringsKt.chunked(sb.toString(), length)) {
                        String str2 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb2.append(str2);
                        sb2.append(" ");
                        sb2.append(str);
                        Log.d(strArr[0], sb2.toString());
                    }
                }
                return esimProfile;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzag(zzdic zzdicVar, String iccid, ProfileActivation activation) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        Intrinsics.checkNotNullParameter(activation, "activation");
        List list = (List) zzdicVar.zzG.getCurrentValue();
        if (list != null) {
            List<EsimProfile> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (EsimProfile esimProfile : list2) {
                arrayList.add(new EsimProfile(esimProfile.getWatchInfo(), Intrinsics.areEqual(iccid, esimProfile.getWatchInfo().getIccid()) ? activation : esimProfile.getActivation(), esimProfile.getUserInfo()));
            }
            zzdicVar.zzX(arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzah(zzdic zzdicVar, List profiles) {
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        String[] strArr = zzM;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("profile mismatch handler triggered, refresh enabled profile", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzdicVar.zzZ(profiles);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzb(zzdic zzdicVar, String str, String str2, boolean z, boolean z2, Continuation continuation) {
        zzdhl zzdhlVar;
        if (continuation instanceof zzdhl) {
            zzdhlVar = (zzdhl) continuation;
            int i = zzdhlVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdhlVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdhlVar = new zzdhl(zzdicVar, continuation);
            }
        }
        zzdhl zzdhlVar2 = zzdhlVar;
        Object objZzg = zzdhlVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdhlVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzg);
            zzdey zzdeyVar = zzdicVar.zzb;
            String str3 = zzdicVar.zzD;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nodeId");
                str3 = null;
            }
            zzdhlVar2.zzd = zzdicVar;
            zzdhlVar2.zzc = 1;
            objZzg = zzdeyVar.zzg(str3, str, str2, z, z2, zzdhlVar2);
            if (objZzg == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzg);
        }
        zzdex zzdexVar = (zzdex) objZzg;
        Intrinsics.checkNotNullParameter(zzdexVar, "<this>");
        if (!(zzdexVar instanceof zzdep)) {
            return zzdexVar instanceof zzdek ? com.google.android.libraries.wear.companion.esim.model.zza.zza : zzdexVar instanceof zzden ? com.google.android.libraries.wear.companion.esim.model.zzb.zza : zzdexVar instanceof zzdeq ? new com.google.android.libraries.wear.companion.esim.model.zzd(((zzdeq) zzdexVar).zza()) : com.google.android.libraries.wear.companion.esim.model.zze.zza;
        }
        zzdep zzdepVar = (zzdep) zzdexVar;
        return new com.google.android.libraries.wear.companion.esim.model.zzc(zzdepVar.zza(), zzdepVar.zzb(), zzdepVar.zzc(), zzdepVar.zzd(), zzdepVar.zze());
    }

    public static final /* synthetic */ boolean zzc(zzdic zzdicVar, EsimModel.CompanionServiceType companionServiceType) {
        Configuration.CompanionService companionService;
        int i = zzdhg.zza[companionServiceType.ordinal()];
        if (i == 1) {
            companionService = Configuration.CompanionService.SHARED_NUMBER;
        } else if (i == 2) {
            companionService = Configuration.CompanionService.FAMILY_NUMBER;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            companionService = Configuration.CompanionService.DIFF_NUMBER;
        }
        return Result.m4803isSuccessimpl(zzdicVar.zze.zzK(companionService));
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final void checkInstalledProfilesStatusSynchronous() {
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) this.zzF.getCurrentValue();
        String str = null;
        String internalModelCode = esimDeviceInfo != null ? esimDeviceInfo.getInternalModelCode() : null;
        EsimConfiguration esimConfiguration = this.zzh;
        CarrierConfigurations carrierConfigurationsZzb = com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(internalModelCode, esimConfiguration.getZza(), esimConfiguration.getZzb());
        List list = (List) this.zzw.zza();
        String str2 = this.zzD;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeId");
        } else {
            str = str2;
        }
        zzac(list, carrierConfigurationsZzb, str, this.zzf);
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final void cleanUpEsimModel() {
        String[] strArr = zzM;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("cleanUpEsimModel", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        this.zzj.zzi(this.zzo);
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    @Deprecated(level = DeprecationLevel.WARNING, message = "This API is deprecated.", replaceWith = @ReplaceWith(expression = "createSetupFlow(method, entryPoint)", imports = {}))
    public final SingleValueStream<Result<SetupEngine, CreateSetupFlowError>> createSetupFlow(ProvisioningMethod method) {
        Intrinsics.checkNotNullParameter(method, "method");
        EsimModel.CompanionServiceType companionServiceType = EsimModel.CompanionServiceType.SHARED_NUMBER;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(companionServiceType, "companionServiceType");
        if (!this.zzs.compareAndSet(false, true)) {
            throw new IllegalStateException("Another setup flow is still being created");
        }
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzq, null, null, new zzdhi(this, null, zzbpeVar, method, companionServiceType, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final SingleValueStream<SuccessOrFailure> deleteProfile(String iccid) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzq, null, null, new zzdhj(this, iccid, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final SingleValueStream<SuccessOrFailure> disableProfile(String iccid) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzq, null, null, new zzdhk(zzbpeVar, this, iccid, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final boolean doesActivePhoneSubscriptionsExist() {
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) this.zzF.getCurrentValue();
        String internalModelCode = esimDeviceInfo != null ? esimDeviceInfo.getInternalModelCode() : null;
        EsimConfiguration esimConfiguration = this.zzh;
        return CollectionsKt.any(this.zzj.zzg(com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(internalModelCode, esimConfiguration.getZza(), esimConfiguration.getZzb())));
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final boolean doesWatchProfileExistOnPhone(WatchProfileInfo watchProfileInfo) {
        if (watchProfileInfo == null) {
            return false;
        }
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) this.zzv.zza();
        String internalModelCode = esimDeviceInfo != null ? esimDeviceInfo.getInternalModelCode() : null;
        EsimConfiguration esimConfiguration = this.zzh;
        CarrierConfigurations carrierConfigurationsZzb = com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(internalModelCode, esimConfiguration.getZza(), esimConfiguration.getZzb());
        zzdjm zzdjmVar = this.zzj;
        List listZzg = zzdjmVar.zzg(carrierConfigurationsZzb);
        if ((listZzg instanceof Collection) && listZzg.isEmpty()) {
            return false;
        }
        Iterator it = listZzg.iterator();
        while (it.hasNext()) {
            if (zzdjmVar.zzj(watchProfileInfo, (PhoneSubscription) it.next(), carrierConfigurationsZzb, (Map) this.zzz.zza())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final Object downloadProfile(String str, String str2, boolean z, boolean z2, Continuation<? super EsimModel.DownloadResult> continuation) {
        return zzb(this, str, str2, z, z2, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final SingleValueStream<SuccessOrFailure> enableProfile(String iccid) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzq, null, null, new zzdhm(zzbpeVar, this, iccid, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final ValueStream<Result<EsimProfile, ActivationError>> getActivationResult() {
        return this.zzJ;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final ValueStream<List<PhoneSubscription>> getActiveSubscriptionsForProvisioning() {
        return this.zzL;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final int getCarrierId() {
        return this.zze.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final String getCarrierName() {
        return this.zze.zzf();
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final ValueStream<Map<String, EsimDeviceInfo>> getDeviceInfoPeerIdMap() {
        return this.zzH;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final Object getEligiblePhoneSubscriptionList(EsimModel.CompanionServiceType companionServiceType, Continuation<? super List<PhoneSubscription>> continuation) {
        return zza(this, companionServiceType, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final EsimConfiguration getEsimConfiguration() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final ValueStream<EsimDeviceInfo> getEsimDeviceInfo() {
        return this.zzF;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final boolean getHasEnabledProfile() {
        return this.zzu != null;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final ValueStream<List<EsimProfile>> getInstalledProfiles() {
        return this.zzG;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final ValueStream<List<ProvisioningMethod>> getSupportedSetupFlows() {
        return this.zzI;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final void initialize(String peerId, ValueStream<VersionInfo> watchVersionInfoStream) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(watchVersionInfoStream, "watchVersionInfoStream");
        this.zzD = peerId;
        this.zzE = watchVersionInfoStream;
        zzdhq zzdhqVar = new zzdhq(this, null);
        CoroutineScope coroutineScope = this.zzq;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, zzdhqVar, 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzdhp(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzdhr(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzdht(this, null), 3, null);
        zzU();
        ValueStream valueStream = this.zzL;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.combine(this.zzF.toFlow(), this.zzG.toFlow(), valueStream.toFlow(), new zzdhu(this, null))), new zzdhv(this, null)), coroutineScope);
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final ValueStream<Boolean> isCarrierMismatched() {
        return this.zzK;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final boolean isEnabledProfileMatchedPhoneSubscriptions() {
        return doesWatchProfileExistOnPhone(this.zzu);
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final ValueStream<Boolean> isEsimProvisioningAvailable(final boolean z) {
        return this.zzB.zzc().map(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdhe
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return new Boolean(zzdic.zzN(this.zza, z, ((Boolean) obj).booleanValue()));
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final boolean isManageSubscriptionSupported(String iccid) {
        EsimProfile esimProfile;
        Iterable configs;
        Object next;
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        List list = (List) this.zzG.getCurrentValue();
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((EsimProfile) next).getWatchInfo().getIccid(), iccid)) {
                    break;
                }
            }
            esimProfile = (EsimProfile) next;
        } else {
            esimProfile = null;
        }
        if (esimProfile == null) {
            String[] strArr = zzM;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(iccid).length() + 58);
                sb.append("Profile with IccId ");
                sb.append(iccid);
                sb.append(" not found. Cannot manage subscription.");
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb2.append(str3);
                    sb2.append(" ");
                    sb2.append(str2);
                    Log.d(strArr[0], sb2.toString());
                }
            }
            return false;
        }
        if (esimProfile.getActivation().getStatus() == ProfileActivation.Status.DEACTIVATED_NO_REUSE) {
            String[] strArr2 = zzM;
            String str4 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                for (String str5 : StringsKt.chunked("Cannot manage subscription for deactivated no reuse profile.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str6 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.d(strArr2[0], sb3.toString());
                }
            }
            return false;
        }
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zze;
        if (zzfVar.zzH()) {
            configs = CollectionsKt.listOfNotNull(zzfVar.zzb());
        } else {
            EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) this.zzF.getCurrentValue();
            String internalModelCode = esimDeviceInfo != null ? esimDeviceInfo.getInternalModelCode() : null;
            EsimConfiguration esimConfiguration = this.zzh;
            configs = com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(internalModelCode, esimConfiguration.getZza(), esimConfiguration.getZzb()).getConfigs();
        }
        Intrinsics.checkNotNull(configs);
        Iterator it2 = configs.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            Configuration configuration = (Configuration) next2;
            zzdjm zzdjmVar = this.zzj;
            int carrierId = configuration.getCarrierId();
            ImmutableList<String> serviceProviderNames = configuration.getServiceProviderNames();
            Intrinsics.checkNotNullExpressionValue(serviceProviderNames, "getServiceProviderNames(...)");
            ImmutableList<String> mccmncTuples = configuration.getMccmncTuples();
            Intrinsics.checkNotNullExpressionValue(mccmncTuples, "getMccmncTuples(...)");
            if (zzdjmVar.zzl(carrierId, serviceProviderNames, mccmncTuples, esimProfile.getWatchInfo().getCarrierId(), esimProfile.getWatchInfo().getCarrierName(), esimProfile.getWatchInfo().getMccMnc())) {
                obj = next2;
                break;
            }
        }
        Configuration configuration2 = (Configuration) obj;
        if (configuration2 == null) {
            String[] strArr3 = zzM;
            String str7 = strArr3[0];
            if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                int length2 = (4063 - strArr3[1].length()) - strArr3[0].length();
                int carrierId2 = esimProfile.getWatchInfo().getCarrierId();
                StringBuilder sb4 = new StringBuilder(String.valueOf(carrierId2).length() + 110);
                sb4.append("No matching configuration found for profile's carrier (carrierId = ");
                sb4.append(carrierId2);
                sb4.append("). Subscription management is not supported");
                for (String str8 : StringsKt.chunked(sb4.toString(), length2)) {
                    String str9 = strArr3[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb5.append(str9);
                    sb5.append(" ");
                    sb5.append(str8);
                    Log.d(strArr3[0], sb5.toString());
                }
            }
            return false;
        }
        if (configuration2.getManageSubscriptionSupported()) {
            String[] strArr4 = zzM;
            String str10 = strArr4[0];
            if (zzbne.zza() ? Log.isLoggable(str10, 3) : Log.isLoggable(str10, 4)) {
                for (String str11 : StringsKt.chunked("Subscription management is supported for carrier: ".concat(String.valueOf(esimProfile.getWatchInfo().getCarrierName())), (4063 - strArr4[1].length()) - strArr4[0].length())) {
                    String str12 = strArr4[1];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                    sb6.append(str12);
                    sb6.append(" ");
                    sb6.append(str11);
                    Log.d(strArr4[0], sb6.toString());
                }
            }
            return true;
        }
        String[] strArr5 = zzM;
        String str13 = strArr5[0];
        if (zzbne.zza() ? Log.isLoggable(str13, 3) : Log.isLoggable(str13, 4)) {
            int length3 = (4063 - strArr5[1].length()) - strArr5[0].length();
            new StringBuilder(configuration2.toString().length() + 66);
            configuration2.toString();
            for (String str14 : StringsKt.chunked("In-life subscription management not supported by current carrier: ".concat(configuration2.toString()), length3)) {
                String str15 = strArr5[1];
                StringBuilder sb7 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                sb7.append(str15);
                sb7.append(" ");
                sb7.append(str14);
                Log.d(strArr5[0], sb7.toString());
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final boolean isProfileCarrierMatching(String iccid) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        List list = (List) this.zzG.getCurrentValue();
        EsimProfile esimProfile = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((EsimProfile) next).getWatchInfo().getIccid(), iccid)) {
                    esimProfile = next;
                    break;
                }
            }
            esimProfile = esimProfile;
        }
        if (esimProfile != null) {
            return this.zzj.zze(esimProfile.getWatchInfo(), this.zze);
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final SetupEngine manageSubscription(String iccid) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        if (isManageSubscriptionSupported(iccid)) {
            zzR(iccid);
            zzdiw zzdiwVar = this.zzt;
            if (zzdiwVar != null) {
                zzdiwVar.zza().abort("Abort previous eSIM manage flow before starting new flow", false);
            }
            zzdix zzdixVar = this.zzc;
            String str = this.zzD;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nodeId");
                str = null;
            }
            zzdiw zzdiwVarZzb = zzdixVar.zzb(str, iccid, zzivl.MOBILE_NETWORK);
            this.zzt = zzdiwVarZzb;
            if (zzdiwVarZzb != null) {
                return zzdiwVarZzb.zza();
            }
        }
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final void setSubscriptionForProvisioning(PhoneSubscription phoneSubscription) {
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) this.zzF.getCurrentValue();
        String internalModelCode = esimDeviceInfo != null ? esimDeviceInfo.getInternalModelCode() : null;
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zze;
        EsimConfiguration esimConfiguration = this.zzh;
        zzfVar.zzF(com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(internalModelCode, esimConfiguration.getZza(), esimConfiguration.getZzb()), phoneSubscription);
        updateSupportedFlowsValueStream();
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final SingleValueStream<SuccessOrFailure> updateProfileNickname(String iccid, String nickName) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzq, null, null, new zzdib(this, iccid, nickName, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final void updateSupportedFlowsValueStream() {
        this.zzx.zzb(zzY());
    }

    @Override // com.google.android.libraries.wear.companion.esim.model.EsimModel
    public final SingleValueStream<Result<SetupEngine, CreateSetupFlowError>> createSetupFlow(ProvisioningMethod method, EsimModel.EntryPoint entryPoint, EsimModel.CompanionServiceType companionServiceType) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(companionServiceType, "companionServiceType");
        if (this.zzs.compareAndSet(false, true)) {
            zzbpe zzbpeVar = new zzbpe(null);
            BuildersKt__Builders_commonKt.launch$default(this.zzq, null, null, new zzdhi(this, entryPoint, zzbpeVar, method, companionServiceType, null), 3, null);
            return zzbpeVar.zzc();
        }
        throw new IllegalStateException("Another setup flow is still being created");
    }
}
