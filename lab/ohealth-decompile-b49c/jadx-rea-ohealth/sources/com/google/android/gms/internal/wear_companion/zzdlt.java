package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzfdr;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.esim.ProfileActivation;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.android.libraries.wear.companion.init.configuration.EsimConfiguration;
import com.google.android.libraries.wear.companion.optin.permissions.PermissionApi;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzdlt implements zzdks, zzdlv {
    public static final zzdkt zza = new zzdkt(null);
    private final Context zzb;
    private final zzfdb zzc;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzd;
    private final zzdey zze;
    private final TelephonyManager zzf;
    private final zzbmi zzg;
    private final zzdcx zzh;
    private final zzbzb zzi;
    private final EsimConfiguration zzj;
    private final SubscriptionManager zzk;
    private final PermissionApi zzl;
    private final CoroutineDispatcher zzm;
    private final zzdmf zzn;
    private final CoroutineScope zzo;
    private final CoroutineScope zzp;
    private final com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzq zzq;
    private final zzdme zzr;
    private final Semaphore zzs;
    private zzdly zzt;

    public zzdlt(Context appContext, zzfdb odsaUiMediator, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfig, zzdey esimCommunicator, TelephonyManager telephonyManager, zzbmi mainCoroutineDispatcher, zzdcx profileCacheManager, zzbzb bluetoothStatusMonitor, EsimConfiguration esimConfiguration, SubscriptionManager subscriptionManager, PermissionApi permissionApi, CoroutineDispatcher backgroundDispatcher, zzdmf nonPrimaryIccidsEventChannelProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(odsaUiMediator, "odsaUiMediator");
        Intrinsics.checkNotNullParameter(carrierConfig, "carrierConfig");
        Intrinsics.checkNotNullParameter(esimCommunicator, "esimCommunicator");
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(profileCacheManager, "profileCacheManager");
        Intrinsics.checkNotNullParameter(bluetoothStatusMonitor, "bluetoothStatusMonitor");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(subscriptionManager, "subscriptionManager");
        Intrinsics.checkNotNullParameter(permissionApi, "permissionApi");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(nonPrimaryIccidsEventChannelProvider, "nonPrimaryIccidsEventChannelProvider");
        this.zzb = appContext;
        this.zzc = odsaUiMediator;
        this.zzd = carrierConfig;
        this.zze = esimCommunicator;
        this.zzf = telephonyManager;
        this.zzg = mainCoroutineDispatcher;
        this.zzh = profileCacheManager;
        this.zzi = bluetoothStatusMonitor;
        this.zzj = esimConfiguration;
        this.zzk = subscriptionManager;
        this.zzl = permissionApi;
        this.zzm = backgroundDispatcher;
        this.zzn = nonPrimaryIccidsEventChannelProvider;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(backgroundDispatcher);
        this.zzo = CoroutineScope;
        this.zzp = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza());
        this.zzq = new com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzq(CoroutineScope);
        this.zzr = new zzdme(this);
        this.zzs = new Semaphore(1);
    }

    public static final /* synthetic */ boolean zzC(zzdlt zzdltVar) {
        return zzdltVar.zzd.zzu() == com.google.android.libraries.wear.companion.esim.carrier.zzg.zzb;
    }

    public static final /* synthetic */ zzdkr zzF(zzdlt zzdltVar, Integer num) {
        return ((num != null && num.intValue() == 4001) || (num != null && num.intValue() == 2002) || ((num != null && num.intValue() == 2001) || (num != null && num.intValue() == 5000))) ? zzdkm.zza : (num != null && num.intValue() == 3001) ? new zzdkc(null) : (num != null && num.intValue() == 9000) ? zzdkb.zza : zzdki.zza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzU(String str, zzfee zzfeeVar, int i, Continuation continuation) {
        String simOperator;
        zzfei zzfeiVar;
        if (this.zzl.isPermissionGranted(PermissionApi.PermissionType.PHONE)) {
            SubscriptionInfo activeSubscriptionInfoForSimSlotIndex = this.zzk.getActiveSubscriptionInfoForSimSlotIndex(i);
            if (activeSubscriptionInfoForSimSlotIndex == null) {
                String strZzb = zzdgx.zzb();
                if (zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                    Iterator<String> it = StringsKt.chunked("subInfo is not available, use telephonyManager to fetch mccmnc", 4064 - strZzb.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(strZzb, it.next());
                    }
                }
                simOperator = this.zzf.getSimOperator();
            } else {
                simOperator = String.valueOf(activeSubscriptionInfoForSimSlotIndex.getMccString()).concat(String.valueOf(activeSubscriptionInfoForSimSlotIndex.getMncString()));
            }
        } else {
            String strZzb2 = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Get mccMnc values from telephonyManager.", 4064 - strZzb2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(strZzb2, it2.next());
                }
            }
            simOperator = this.zzf.getSimOperator();
        }
        zzfdr.zza zzaVarZza = zzfdr.zza();
        zzaVarZza.zza(zzfeo.FAIL);
        zzfdr zzfdrVarZzd = zzaVarZza.zzd();
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zzd;
        if (!zzfVar.zzd().isEmpty()) {
            zzfeq zzfeqVar = new zzfeq();
            if (simOperator != null) {
                zzfeqVar.zzc(simOperator);
            }
            zzfeqVar.zzd(i);
            zzfek zzfekVar = new zzfek();
            List listZzr = zzfVar.zzr();
            ArrayList arrayList = new ArrayList();
            Iterator it3 = listZzr.iterator();
            while (it3.hasNext()) {
                int i2 = zzdky.zza[((Configuration.AuthenticationMechanism) it3.next()).ordinal()];
                if (i2 == 1) {
                    zzfeiVar = new zzfei();
                    zzfeiVar.zzc("EAP-AKA");
                    zzfeiVar.zzd(true);
                } else if (i2 != 2) {
                    zzfeiVar = null;
                } else {
                    zzfeiVar = new zzfei();
                    zzfeiVar.zzc("OpenID Connect");
                    zzfeiVar.zzd(true);
                }
                if (zzfeiVar != null) {
                    arrayList.add(zzfeiVar);
                }
            }
            zzfekVar.zzj(arrayList);
            int i3 = zzdky.zzb[zzfVar.zzu().ordinal()];
            if (i3 == 1) {
                zzfekVar.zzg(3);
                zzfekVar.zzi(zzfVar.zzJ());
            } else if (i3 == 2) {
                zzfekVar.zzg(4);
            } else if (i3 == 3) {
                zzfekVar.zzg(2);
            } else if (i3 != 4) {
                String strZzb3 = zzdgx.zzb();
                if (Log.isLoggable(strZzb3, 6)) {
                    Iterator<String> it4 = StringsKt.chunked("Entitlement spec not supported: ".concat(String.valueOf(zzfVar.zzu().name())), 4064 - strZzb3.length()).iterator();
                    while (it4.hasNext()) {
                        Log.e(strZzb3, it4.next());
                    }
                }
            } else {
                zzfekVar.zzg(1);
                zzfekVar.zzi("1.13");
            }
            zzfekVar.zzh(zzfVar.zzn());
            zzfekVar.zzl(zzfVar.zzv());
            ArrayList arrayList2 = new ArrayList();
            if (!TextUtils.isEmpty(zzfVar.zzx())) {
                zzfej zzfejVar = new zzfej();
                zzfejVar.zzc(zzfis.zzz);
                zzfejVar.zzd(zzfVar.zzx());
                arrayList2.add(zzfejVar);
            }
            zzfej zzfejVar2 = new zzfej();
            zzfejVar2.zzc(zzfis.zzB);
            zzfejVar2.zzd(String.valueOf(zzfVar.zzp()));
            arrayList2.add(zzfejVar2);
            zzfej zzfejVar3 = new zzfej();
            zzfejVar3.zzc(zzfis.zzv);
            zzfejVar3.zzd(String.valueOf(zzfVar.zzq()));
            arrayList2.add(zzfejVar3);
            zzfekVar.zzk(arrayList2);
            zzfep zzfepVar = new zzfep();
            zzfepVar.zze(zzfekVar);
            zzfepVar.zzg(zzfVar.zzC());
            zzfen zzfenVar = new zzfen();
            zzfenVar.zzd(zzfVar.zzs());
            zzfenVar.zze(zzfVar.zzt());
            zzfepVar.zzf(zzfenVar);
            zzfed zzfedVar = new zzfed();
            zzfedVar.zzc("WearOS");
            zzfedVar.zzd("3.0");
            zzfdq zzfdqVar = new zzfdq(zzfeqVar, zzfepVar, zzfedVar, zzfeeVar);
            zzdlx zzdlxVarZzV = zzV(str, zzfeeVar);
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            cancellableContinuationImpl.invokeOnCancellation(new zzdlj(atomicBoolean, str));
            this.zzc.zzb(zzfdqVar, new zzdlk(atomicBoolean, this, zzdlxVarZzV, cancellableContinuationImpl));
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        }
        String strZzb4 = zzdgx.zzb();
        if (Log.isLoggable(strZzb4, 6)) {
            Iterator<String> it5 = StringsKt.chunked("Carrier config contains no MCCMNC", 4064 - strZzb4.length()).iterator();
            while (it5.hasNext()) {
                Log.e(strZzb4, it5.next());
            }
        }
        return zzfdrVarZzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzdlx zzV(String str, zzfee zzfeeVar) {
        List<String> listZzb = zzfeeVar.zzb();
        Intrinsics.checkNotNullExpressionValue(listZzb, "getIccidList(...)");
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zzd;
        return new zzdlx(str, listZzb, zzfVar.zzc(), zzfVar.zzD());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzW(String str, Continuation continuation) {
        zzdlm zzdlmVar;
        Collection collectionEmptyList;
        if (continuation instanceof zzdlm) {
            zzdlmVar = (zzdlm) continuation;
            int i = zzdlmVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdlmVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdlmVar = new zzdlm(this, continuation);
            }
        }
        Object objZzf = zzdlmVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdlmVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            zzdey zzdeyVar = this.zze;
            zzdlmVar.zzd = str;
            zzdlmVar.zzc = 1;
            objZzf = zzdeyVar.zzf(str, zzdlmVar);
            if (objZzf == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzdlmVar.zzd;
            ResultKt.throwOnFailure(objZzf);
        }
        List list = (List) objZzf;
        if (list != null) {
            collectionEmptyList = new ArrayList();
            for (Object obj : list) {
                if (this.zzd.zzd().contains(((WatchProfileInfo) obj).getMccMnc())) {
                    collectionEmptyList.add(obj);
                }
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        Collection collection = collectionEmptyList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((WatchProfileInfo) it.next()).getIccid());
        }
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zzd;
        return new zzdlx(str, arrayList, zzfVar.zzc(), zzfVar.zzD());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzX(zzfeb zzfebVar, zzfef zzfefVar, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (zzfebVar == null) {
            zzfebVar = new zzfeb();
        }
        this.zzc.zzc(new zzfdv(zzfebVar, zzfefVar), new zzdku(this, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzY(String str, zzfeb zzfebVar, zzfef zzfefVar, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (zzfebVar == null) {
            zzfebVar = new zzfeb();
        }
        this.zzc.zzg(new zzfdg(zzfebVar, zzfec.CHANGE_SUBSCRIPTION, str, zzfefVar), new zzdku(this, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzZ(zzfee zzfeeVar, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        this.zzc.zzd(new zzfdm(new zzfeb(), zzfeeVar), new zzdku(this, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzaa(zzfee zzfeeVar, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        this.zzc.zze(new zzfdi(new zzfeb(), zzfeeVar), new zzdku(this, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0151, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r7, r0, r2) == r3) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzab(zzfea zzfeaVar, SendChannel sendChannel, Continuation continuation) {
        zzdls zzdlsVar;
        ProfileActivation.Status status;
        Object objZzp;
        String str;
        zzfea zzfeaVar2;
        SendChannel sendChannel2;
        int i;
        String str2;
        SendChannel sendChannel3;
        zzfea zzfeaVar3;
        if (continuation instanceof zzdls) {
            zzdlsVar = (zzdls) continuation;
            int i2 = zzdlsVar.zzf;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzdlsVar.zzf = i2 - Integer.MIN_VALUE;
            } else {
                zzdlsVar = new zzdls(this, continuation);
            }
        }
        Object obj = zzdlsVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzdlsVar.zzf;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String strZzh = zzfeaVar.zzh();
            if (strZzh == null || StringsKt.isBlank(strZzh)) {
                String strZzb = zzdgx.zzb();
                if (Log.isLoggable(strZzb, 6)) {
                    Iterator<String> it = StringsKt.chunked("Invalid profile ICCID in activation data", 4064 - strZzb.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(strZzb, it.next());
                    }
                }
                return Unit.INSTANCE;
            }
            zzfet zzfetVarZzj = zzfeaVar.zzj();
            if (zzfetVarZzj != null) {
                int i4 = zzdky.zzc[zzfetVarZzj.ordinal()];
                if (i4 == 1) {
                    status = ProfileActivation.Status.ACTIVATED;
                } else if (i4 == 2) {
                    status = ProfileActivation.Status.ACTIVATING;
                } else if (i4 == 3) {
                    status = zzfeaVar.zzi() == zzfev.NO_REUSE ? ProfileActivation.Status.DEACTIVATED_NO_REUSE : ProfileActivation.Status.DEACTIVATED;
                }
                zzdey zzdeyVar = this.zze;
                zzdlsVar.zza = zzfeaVar;
                zzdlsVar.zzb = sendChannel;
                zzdlsVar.zzg = strZzh;
                zzdlsVar.zzh = status;
                zzdlsVar.zzf = 1;
                objZzp = zzdeyVar.zzp(strZzh, zzdlsVar);
                if (objZzp != coroutine_suspended) {
                    str = strZzh;
                    obj = objZzp;
                    zzfeaVar2 = zzfeaVar;
                    sendChannel2 = sendChannel;
                }
                return coroutine_suspended;
            }
            status = ProfileActivation.Status.NONE;
            zzdey zzdeyVar2 = this.zze;
            zzdlsVar.zza = zzfeaVar;
            zzdlsVar.zzb = sendChannel;
            zzdlsVar.zzg = strZzh;
            zzdlsVar.zzh = status;
            zzdlsVar.zzf = 1;
            objZzp = zzdeyVar2.zzp(strZzh, zzdlsVar);
            if (objZzp != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            i = zzdlsVar.zzc;
            str2 = zzdlsVar.zzg;
            sendChannel3 = (SendChannel) zzdlsVar.zzb;
            zzfeaVar3 = (zzfea) zzdlsVar.zza;
            ResultKt.throwOnFailure(obj);
            if (((SuccessOrFailure) obj).isSuccess()) {
                String strZzb2 = zzdgx.zzb();
                if (Log.isLoggable(strZzb2, 6)) {
                    Iterator<String> it2 = StringsKt.chunked("Failed to update profile activation data for ".concat(String.valueOf(zzfeaVar3.zzh())), 4064 - strZzb2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(strZzb2, it2.next());
                    }
                }
            } else if (i != 0) {
                zzdka zzdkaVar = new zzdka(str2);
                zzdlsVar.zza = null;
                zzdlsVar.zzb = null;
                zzdlsVar.zzg = null;
                zzdlsVar.zzf = 3;
            }
            return Unit.INSTANCE;
        }
        status = zzdlsVar.zzh;
        str = zzdlsVar.zzg;
        sendChannel2 = (SendChannel) zzdlsVar.zzb;
        zzfeaVar2 = (zzfea) zzdlsVar.zza;
        ResultKt.throwOnFailure(obj);
        ProfileActivation profileActivation = (ProfileActivation) obj;
        int i5 = (profileActivation != null ? profileActivation.getStatus() : null) != status ? 1 : 0;
        zzdey zzdeyVar3 = this.zze;
        zzfeu zzfeuVarZzk = zzfeaVar2.zzk();
        zzfeu zzfeuVar = zzfeu.SUPPORT;
        ProfileActivation profileActivation2 = new ProfileActivation(status, zzfeuVarZzk == zzfeuVar, zzfeaVar2.zzl() == zzfeuVar);
        zzdlsVar.zza = zzfeaVar2;
        zzdlsVar.zzb = sendChannel2;
        zzdlsVar.zzg = str;
        zzdlsVar.zzh = null;
        zzdlsVar.zzc = i5;
        zzdlsVar.zzf = 2;
        Object objZzo = zzdeyVar3.zzo(str, profileActivation2, zzdlsVar);
        if (objZzo != coroutine_suspended) {
            int i6 = i5;
            obj = objZzo;
            i = i6;
            str2 = str;
            sendChannel3 = sendChannel2;
            zzfeaVar3 = zzfeaVar2;
            if (((SuccessOrFailure) obj).isSuccess()) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzac(Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        this.zzc.zzh(new zzfdo(), new zzfdx() { // from class: com.google.android.gms.internal.wear_companion.zzdkv
            @Override // com.google.android.gms.internal.wear_companion.zzfdx
            public final /* synthetic */ void zza(zzfdz zzfdzVar) {
                cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(zzfdzVar));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzad(String str, String str2, Continuation continuation) {
        zzdlc zzdlcVar;
        if (continuation instanceof zzdlc) {
            zzdlcVar = (zzdlc) continuation;
            int i = zzdlcVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdlcVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdlcVar = new zzdlc(this, continuation);
            }
        }
        Object objZze = zzdlcVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdlcVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZze);
            zzdey zzdeyVar = this.zze;
            zzdlcVar.zzd = str2;
            zzdlcVar.zzc = 1;
            objZze = zzdeyVar.zze(str, zzdlcVar);
            if (objZze == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = zzdlcVar.zzd;
            ResultKt.throwOnFailure(objZze);
        }
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) objZze;
        if (esimDeviceInfo != null && zzaj(esimDeviceInfo)) {
            return esimDeviceInfo;
        }
        String strZzb = zzdgx.zzb();
        if (Log.isLoggable(strZzb, 6)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 44 + String.valueOf(esimDeviceInfo).length());
            sb.append("Cannot perform ");
            sb.append(str2);
            sb.append(" due to missing device info: ");
            sb.append(esimDeviceInfo);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb.length()).iterator();
            while (it.hasNext()) {
                Log.e(strZzb, it.next());
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzae(zzfee zzfeeVar, Continuation continuation) {
        zzfdt zzfdtVar = new zzfdt(new zzfeb(), zzfeeVar);
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        this.zzc.zzi(zzfdtVar, new zzdku(this, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        if (r10.zzo(r11, r4, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaf(String str, Continuation continuation) {
        zzdlo zzdloVar;
        if (continuation instanceof zzdlo) {
            zzdloVar = (zzdlo) continuation;
            int i = zzdloVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdloVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdloVar = new zzdlo(this, continuation);
            }
        }
        Object objZzp = zzdloVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdloVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzp);
            zzdey zzdeyVar = this.zze;
            zzdloVar.zzd = str;
            zzdloVar.zzc = 1;
            objZzp = zzdeyVar.zzp(str, zzdloVar);
            if (objZzp != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzp);
            return Unit.INSTANCE;
        }
        str = zzdloVar.zzd;
        ResultKt.throwOnFailure(objZzp);
        if (objZzp == null) {
            zzdey zzdeyVar2 = this.zze;
            ProfileActivation profileActivation = new ProfileActivation(ProfileActivation.Status.ACTIVATING, false, false, 6, null);
            zzdloVar.zzd = null;
            zzdloVar.zzc = 2;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzfee zzag(EsimDeviceInfo esimDeviceInfo, List list) {
        boolean z = this.zzj instanceof zzdsh;
        String model = esimDeviceInfo.getModel();
        zzfee zzfeeVar = new zzfee();
        zzfeeVar.zzj(esimDeviceInfo.getEid());
        zzfeeVar.zzm(esimDeviceInfo.getImei());
        zzfeeVar.zzk(list);
        zzfeeVar.zzl("");
        zzfeeVar.zzn(model);
        zzfeeVar.zzo(esimDeviceInfo.getManufacturer());
        zzfeeVar.zzp("1.0");
        zzfeeVar.zzq(model);
        zzfeeVar.zzr("Google");
        return zzfeeVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzah(zzfew zzfewVar, int i) {
        ImmutableSet immutableSetOf;
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzh zzfVar;
        if (zzfewVar == null) {
            return null;
        }
        if (this.zzj.getZzc()) {
            String strZzb = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                Iterator<String> it = StringsKt.chunked("URL allowlist enforcement is Enabled", 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.d(strZzb, it.next());
                }
            }
            List listZzo = this.zzd.zzo();
            Intrinsics.checkNotNullParameter(listZzo, "<this>");
            immutableSetOf = ImmutableSet.copyOf((Collection) listZzo);
            Intrinsics.checkNotNullExpressionValue(immutableSetOf, "copyOf(...)");
        } else {
            String strZzb2 = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("URL allowlist enforcement is Disabled", 4064 - strZzb2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(strZzb2, it2.next());
                }
            }
            immutableSetOf = ImmutableSet.of("(.*)");
            Intrinsics.checkNotNull(immutableSetOf);
        }
        if (i == 1001) {
            zzfVar = new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzf(Settings.Global.getInt(this.zzb.getContentResolver(), "cw_esim_debug_keep_cookies", 0) == 1, this.zzd.zzn());
        } else {
            if (i != 1003 && i != 3001 && i != 3010) {
                return null;
            }
            zzfVar = new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzg(immutableSetOf);
        }
        return new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw(zzfVar, zzfewVar, new zzdkx(this, i == 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r10 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008f, code lost:
    
        if (r10 == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d8, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a3, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008f -> B:28:0x0092). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzai(String str, Continuation continuation) {
        zzdlg zzdlgVar;
        Collection arrayList;
        Iterator it;
        if (continuation instanceof zzdlg) {
            zzdlgVar = (zzdlg) continuation;
            int i = zzdlgVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdlgVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzdlgVar = new zzdlg(this, continuation);
            }
        }
        Object objZzf = zzdlgVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdlgVar.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            zzdey zzdeyVar = this.zze;
            zzdlgVar.zzf = 1;
            objZzf = zzdeyVar.zzf(str, zzdlgVar);
        } else if (i2 == 1) {
            ResultKt.throwOnFailure(objZzf);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object next = zzdlgVar.zzc;
            it = (Iterator) zzdlgVar.zzb;
            arrayList = (Collection) zzdlgVar.zza;
            ResultKt.throwOnFailure(objZzf);
            ProfileActivation profileActivation = (ProfileActivation) objZzf;
            boolean z = (profileActivation != null ? profileActivation.getStatus() : null) != ProfileActivation.Status.DEACTIVATED_NO_REUSE;
            if (z) {
                arrayList.add(next);
            }
            if (it.hasNext()) {
                List list = (List) arrayList;
                if (list != null) {
                    List list2 = list;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((WatchProfileInfo) it2.next()).getIccid());
                    }
                    return arrayList2;
                }
                return CollectionsKt.emptyList();
            }
            next = it.next();
            WatchProfileInfo watchProfileInfo = (WatchProfileInfo) next;
            if (this.zzd.zzd().contains(watchProfileInfo.getMccMnc())) {
                zzdey zzdeyVar2 = this.zze;
                String iccid = watchProfileInfo.getIccid();
                zzdlgVar.zza = arrayList;
                zzdlgVar.zzb = it;
                zzdlgVar.zzc = next;
                zzdlgVar.zzf = 2;
                objZzf = zzdeyVar2.zzp(iccid, zzdlgVar);
            }
        }
        List list3 = (List) objZzf;
        if (list3 != null) {
            arrayList = new ArrayList();
            it = list3.iterator();
            if (it.hasNext()) {
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzaj(EsimDeviceInfo esimDeviceInfo) {
        return (!EsimDeviceInfo.INSTANCE.zza(esimDeviceInfo) || StringsKt.isBlank(esimDeviceInfo.getModel()) || StringsKt.isBlank(esimDeviceInfo.getManufacturer())) ? false : true;
    }

    private final Object zzak(Continuation continuation) {
        zzfdk zzfdkVar = new zzfdk(new zzfeb());
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        this.zzc.zzf(zzfdkVar, new zzdku(this, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzal(zzdlt zzdltVar, CancellableContinuation cancellableContinuation, zzfdz zzfdzVar) {
        zzdltVar.zzr.zzb();
        if (cancellableContinuation.isActive()) {
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(zzfdzVar));
            return;
        }
        String strZzb = zzdgx.zzb();
        if (Log.isLoggable(strZzb, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(String.valueOf(zzfdzVar).length() + 38);
            Objects.toString(zzfdzVar);
            Iterator<String> it = StringsKt.chunked("Cannot resume continuation, response: ".concat(String.valueOf(zzfdzVar)), 4064 - strZzb.length()).iterator();
            while (it.hasNext()) {
                Log.d(strZzb, it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzam(String str, zzfee zzfeeVar, zzdly zzdlyVar, String str2, Continuation continuation) {
        zzdlq zzdlqVar;
        if (continuation instanceof zzdlq) {
            zzdlqVar = (zzdlq) continuation;
            int i = zzdlqVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdlqVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdlqVar = new zzdlq(this, continuation);
            }
        }
        Object objZzh = zzdlqVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdlqVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzh);
            zzdlx zzdlxVarZzV = zzV(str, zzfeeVar);
            zzdme zzdmeVar = this.zzr;
            zzdlqVar.zzd = str2;
            zzdlqVar.zzc = 1;
            objZzh = zzdmeVar.zzh(zzdlxVarZzV, zzdlyVar, zzdlqVar);
            if (objZzh == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = zzdlqVar.zzd;
            ResultKt.throwOnFailure(objZzh);
        }
        if (!(objZzh instanceof zzdki)) {
            return Boxing.boxBoolean(true);
        }
        String strZzb = zzdgx.zzb();
        if (Log.isLoggable(strZzb, 6)) {
            Iterator<String> it = StringsKt.chunked(String.valueOf(str2).concat(" aborted due to ODSA failure."), 4064 - strZzb.length()).iterator();
            while (it.hasNext()) {
                Log.e(strZzb, it.next());
            }
        }
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        if (com.google.android.gms.internal.wear_companion.zzdks.zzi(r12, r3, r4, null, r6, r7, null, r9, 36, null) != r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ce, code lost:
    
        if (com.google.android.gms.internal.wear_companion.zzdks.zzi(r12, r13, r15, null, null, r16, null, r9, 44, null) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0127, code lost:
    
        if (r15.send(r12, r9) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x013f, code lost:
    
        if (r15.send(r12, r9) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x018f, code lost:
    
        if (r15.send(r12, r9) == r1) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzan(String str, zzdex zzdexVar, SendChannel sendChannel, zzdly zzdlyVar, Continuation continuation) {
        zzdlh zzdlhVar;
        zzdly zzdlyVar2;
        String str2;
        if (continuation instanceof zzdlh) {
            zzdlhVar = (zzdlh) continuation;
            int i = zzdlhVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdlhVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzdlhVar = new zzdlh(this, continuation);
            }
        }
        zzdlh zzdlhVar2 = zzdlhVar;
        Object obj = zzdlhVar2.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (zzdlhVar2.zze) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (zzdexVar instanceof zzdep) {
                    String strZza = ((zzdep) zzdexVar).zza();
                    zzdlhVar2.zzf = str;
                    zzdlhVar2.zza = zzdexVar;
                    zzdlhVar2.zzb = sendChannel;
                    zzdlyVar2 = zzdlyVar;
                    zzdlhVar2.zzg = zzdlyVar2;
                    zzdlhVar2.zze = 1;
                    if (zzaf(strZza, zzdlhVar2) != coroutine_suspended) {
                        str2 = str;
                        SendChannel sendChannel2 = sendChannel;
                        String strZza2 = ((zzdep) zzdexVar).zza();
                        zzdlhVar2.zzf = null;
                        zzdlhVar2.zza = null;
                        zzdlhVar2.zzb = null;
                        zzdlhVar2.zzg = null;
                        zzdlhVar2.zze = 2;
                        break;
                    }
                } else {
                    if (!(zzdexVar instanceof zzdek)) {
                        if (!(zzdexVar instanceof zzdes)) {
                            if (!(zzdexVar instanceof zzdeu)) {
                                if (!(zzdexVar instanceof zzdeq)) {
                                    String strZzb = zzdgx.zzb();
                                    if (Log.isLoggable(strZzb, 6)) {
                                        new StringBuilder(String.valueOf(zzdexVar).length() + 37);
                                        Objects.toString(zzdexVar);
                                        Iterator<String> it = StringsKt.chunked("Download profile failed with reason: ".concat(String.valueOf(zzdexVar)), 4064 - strZzb.length()).iterator();
                                        while (it.hasNext()) {
                                            Log.e(strZzb, it.next());
                                        }
                                    }
                                    zzdki zzdkiVar = zzdki.zza;
                                    zzdlhVar2.zze = 6;
                                    break;
                                } else {
                                    zzdkh zzdkhVar = new zzdkh(((zzdeq) zzdexVar).zza());
                                    zzdlhVar2.zze = 5;
                                    break;
                                }
                            } else {
                                zzdkl zzdklVar = zzdkl.zza;
                                zzdlhVar2.zze = 4;
                                break;
                            }
                        } else {
                            String strZzb2 = zzdgx.zzb();
                            if (Log.isLoggable(strZzb2, 5)) {
                                new StringBuilder(String.valueOf(zzdexVar).length() + 26);
                                Objects.toString(zzdexVar);
                                Iterator<String> it2 = StringsKt.chunked("Ignoring download result: ".concat(String.valueOf(zzdexVar)), 4064 - strZzb2.length()).iterator();
                                while (it2.hasNext()) {
                                    Log.w(strZzb2, it2.next());
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    String strZzb3 = zzdgx.zzb();
                    if (Log.isLoggable(strZzb3, 5)) {
                        Iterator<String> it3 = StringsKt.chunked("Profile already downloaded", 4064 - strZzb3.length()).iterator();
                        while (it3.hasNext()) {
                            Log.w(strZzb3, it3.next());
                        }
                    }
                    zzdlhVar2.zze = 3;
                    break;
                }
                return coroutine_suspended;
            case 1:
                zzdly zzdlyVar3 = zzdlhVar2.zzg;
                sendChannel = (SendChannel) zzdlhVar2.zzb;
                zzdexVar = (zzdex) zzdlhVar2.zza;
                String str3 = zzdlhVar2.zzf;
                ResultKt.throwOnFailure(obj);
                zzdlyVar2 = zzdlyVar3;
                str2 = str3;
                SendChannel sendChannel22 = sendChannel;
                String strZza22 = ((zzdep) zzdexVar).zza();
                zzdlhVar2.zzf = null;
                zzdlhVar2.zza = null;
                zzdlhVar2.zzb = null;
                zzdlhVar2.zzg = null;
                zzdlhVar2.zze = 2;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzao(String str, zzfeg zzfegVar, SendChannel sendChannel, zzdly zzdlyVar, Continuation continuation) {
        if (zzfegVar == null) {
            String strZzb = zzdgx.zzb();
            if (Log.isLoggable(strZzb, 6)) {
                Iterator<String> it = StringsKt.chunked("Download Info is empty", 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.e(strZzb, it.next());
                }
            }
        } else {
            String strZzb2 = zzfegVar.zzb();
            if (strZzb2 != null && !StringsKt.isBlank(strZzb2)) {
                String strZzb3 = zzfegVar.zzb();
                Intrinsics.checkNotNullExpressionValue(strZzb3, "getActivationCode(...)");
                return zzj(str, strZzb3, sendChannel, zzdlyVar, continuation);
            }
            String strZza = zzfegVar.zza();
            if (strZza != null && !StringsKt.isBlank(strZza)) {
                String strZza2 = zzfegVar.zza();
                Intrinsics.checkNotNullExpressionValue(strZza2, "getProfileSmdpAddress(...)");
                return zzk(str, strZza2, sendChannel, zzdlyVar, continuation);
            }
            String strZzb4 = zzdgx.zzb();
            if (Log.isLoggable(strZzb4, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Download Info has no activation code or smdp address", 4064 - strZzb4.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(strZzb4, it2.next());
                }
            }
        }
        return zzdkf.zza;
    }

    public static final /* synthetic */ zzfef zzw(zzdlt zzdltVar, Configuration.CompanionService companionService) {
        if (companionService != null) {
            int i = zzdky.zzd[companionService.ordinal()];
            if (i == 1) {
                return zzfef.ONE_NUMBER;
            }
            if (i == 2) {
                return zzfef.STANDALONE;
            }
        }
        return zzfef.ONE_NUMBER;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzdks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, Continuation continuation) {
        zzdll zzdllVar;
        zzdme zzdmeVar;
        zzdlt zzdltVar;
        zzdlt zzdltVar2;
        if (continuation instanceof zzdll) {
            zzdllVar = (zzdll) continuation;
            int i = zzdllVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdllVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdllVar = new zzdll(this, continuation);
            }
        }
        Object objZzc = zzdllVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdllVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzdme zzdmeVar2 = this.zzr;
            zzdllVar.zzd = this;
            zzdllVar.zze = zzdmeVar2;
            zzdllVar.zzc = 1;
            Object objZzW = zzW(str, zzdllVar);
            if (objZzW != coroutine_suspended) {
                objZzc = objZzW;
                zzdmeVar = zzdmeVar2;
                zzdltVar = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzdltVar2 = zzdllVar.zzd;
            ResultKt.throwOnFailure(objZzc);
            zzdltVar2.zzt = (zzdly) objZzc;
            return this.zzt;
        }
        zzdmeVar = zzdllVar.zze;
        zzdltVar = zzdllVar.zzd;
        ResultKt.throwOnFailure(objZzc);
        zzdllVar.zzd = zzdltVar;
        zzdllVar.zze = null;
        zzdllVar.zzc = 2;
        objZzc = zzdmeVar.zzc((zzdlx) objZzc, zzdllVar);
        if (objZzc != coroutine_suspended) {
            zzdltVar2 = zzdltVar;
            zzdltVar2.zzt = (zzdly) objZzc;
            return this.zzt;
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdks
    public final void zzb() {
        zzdly zzdlyVar = this.zzt;
        if (zzdlyVar != null) {
            zze(zzdlyVar);
            String strZzb = zzdgx.zzb();
            if (Log.isLoggable(strZzb, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("ODSA flow is still locked due to previous setup. Release it before initPeer.", 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.d(strZzb, it.next());
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdks
    public final Object zzc(Continuation continuation) throws InterruptedException {
        String strZzb = zzdgx.zzb();
        if (zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
            Iterator<String> it = StringsKt.chunked("Waiting for active download completion", 4064 - strZzb.length()).iterator();
            while (it.hasNext()) {
                Log.d(strZzb, it.next());
            }
        }
        Semaphore semaphore = this.zzs;
        semaphore.acquire();
        semaphore.release();
        String strZzb2 = zzdgx.zzb();
        if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Done waiting for active download completion", 4064 - strZzb2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(strZzb2, it2.next());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdks
    public final Object zzd(Continuation continuation) {
        return BuildersKt.withContext(this.zzm, new zzdld(this, null), continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdks
    public final void zze(zzdly lock) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        zzdme zzdmeVar = this.zzr;
        zzdmeVar.zzi(lock);
        zzdmeVar.zzd();
        this.zzt = null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdks
    public final Object zzf(String str, SendChannel sendChannel, String str2, zzdly zzdlyVar, Continuation continuation) {
        return BuildersKt.withContext(this.zzm, new zzdlr(this, str, zzdlyVar, str2, sendChannel, null), continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdks
    public final Object zzg(String str, String str2, String str3, zzdly zzdlyVar, Continuation continuation) {
        return BuildersKt.withContext(this.zzm, new zzdln(this, str, zzdlyVar, str2, str3, null), continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdks
    @SuppressLint({"MissingPermission"})
    public final Object zzh(String str, SendChannel sendChannel, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zztVar, String str2, zzdly zzdlyVar, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher == null ? this.zzm : coroutineDispatcher;
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zzd;
        Object objZzE = zzfVar.zzE();
        Object objM4798errorOrNullimpl = com.google.android.libraries.wear.common.result.Result.m4798errorOrNullimpl(objZzE);
        if (objM4798errorOrNullimpl != null) {
            String strZzb = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                int iZzc = zzfVar.zzc();
                StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 45);
                sb.append("Failed to get subscription id for carrierId: ");
                sb.append(iZzc);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.d(strZzb, it.next());
                }
            }
            objZzE = "-1";
        }
        String str3 = (String) objZzE;
        String strZzb2 = zzdgx.zzb();
        if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
            int iZzc2 = zzfVar.zzc();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 44 + String.valueOf(iZzc2).length());
            sb2.append("Set targetSubscriptionId as ");
            sb2.append(str3);
            sb2.append(" for carrierId: ");
            sb2.append(iZzc2);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - strZzb2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(strZzb2, it2.next());
            }
        }
        Object objWithContext = BuildersKt.withContext(coroutineDispatcher2, new zzdlb(this, str, sendChannel, zztVar, str2, zzdlyVar, str3, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.google.android.gms.internal.wear_companion.zzdks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(String str, String str2, SendChannel sendChannel, zzdly zzdlyVar, Continuation continuation) {
        zzdle zzdleVar;
        SendChannel sendChannel2;
        zzdly zzdlyVar2;
        Object obj;
        String str3;
        zzdex zzdexVar;
        String strZzb;
        zzdex zzdexVar2;
        if (continuation instanceof zzdle) {
            zzdleVar = (zzdle) continuation;
            int i = zzdleVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdleVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzdleVar = new zzdle(this, continuation);
            }
        }
        zzdle zzdleVar2 = zzdleVar;
        Object obj2 = zzdleVar2.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdleVar2.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            String strZzb2 = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
                Iterator<String> it = StringsKt.chunked("Download profile with activation code: ".concat(String.valueOf(str2)), 4064 - strZzb2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(strZzb2, it.next());
                }
            }
            if (!this.zzs.tryAcquire()) {
                return zzdki.zza;
            }
            zzdey zzdeyVar = this.zze;
            boolean zZzw = this.zzd.zzw();
            zzdleVar2.zza = str;
            zzdleVar2.zzb = sendChannel;
            zzdleVar2.zzf = zzdlyVar;
            zzdleVar2.zze = 1;
            Object objZzg = zzdeyVar.zzg(str, str2, null, zZzw, false, zzdleVar2);
            zzdleVar2 = zzdleVar2;
            if (objZzg != coroutine_suspended) {
                sendChannel2 = sendChannel;
                zzdlyVar2 = zzdlyVar;
                obj = objZzg;
                str3 = str;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzdexVar2 = (zzdex) zzdleVar2.zza;
                ResultKt.throwOnFailure(obj2);
                return new zzdkg(((zzdep) zzdexVar2).zza());
            }
            zzdexVar = (zzdex) zzdleVar2.zza;
            ResultKt.throwOnFailure(obj2);
            strZzb = zzdgx.zzb();
            if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Release download semaphore (Activation Code)", 4064 - strZzb.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(strZzb, it2.next());
                }
            }
            this.zzs.release();
            if (zzdexVar instanceof zzdep) {
                return zzdki.zza;
            }
            String strZza = ((zzdep) zzdexVar).zza();
            zzdleVar2.zza = zzdexVar;
            zzdleVar2.zze = 3;
            if (zzaf(strZza, zzdleVar2) != coroutine_suspended) {
                zzdexVar2 = zzdexVar;
                return new zzdkg(((zzdep) zzdexVar2).zza());
            }
            return coroutine_suspended;
        }
        zzdly zzdlyVar3 = zzdleVar2.zzf;
        sendChannel2 = (SendChannel) zzdleVar2.zzb;
        String str4 = (String) zzdleVar2.zza;
        ResultKt.throwOnFailure(obj2);
        obj = obj2;
        str3 = str4;
        zzdlyVar2 = zzdlyVar3;
        zzdexVar = (zzdex) obj;
        zzdleVar2.zza = zzdexVar;
        zzdleVar2.zzb = null;
        zzdleVar2.zzf = null;
        zzdleVar2.zze = 2;
        if (zzan(str3, zzdexVar, sendChannel2, zzdlyVar2, zzdleVar2) != coroutine_suspended) {
            strZzb = zzdgx.zzb();
            if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
            }
            this.zzs.release();
            if (zzdexVar instanceof zzdep) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // com.google.android.gms.internal.wear_companion.zzdks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzk(String str, String str2, SendChannel sendChannel, zzdly zzdlyVar, Continuation continuation) {
        zzdlf zzdlfVar;
        String str3;
        SendChannel sendChannel2;
        zzdly zzdlyVar2;
        zzdex zzdexVar;
        String strZzb;
        zzdex zzdexVar2;
        if (continuation instanceof zzdlf) {
            zzdlfVar = (zzdlf) continuation;
            int i = zzdlfVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdlfVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzdlfVar = new zzdlf(this, continuation);
            }
        }
        zzdlf zzdlfVar2 = zzdlfVar;
        Object objZzh = zzdlfVar2.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdlfVar2.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzh);
            String strZzb2 = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
                Iterator<String> it = StringsKt.chunked("Download profile with SM-DP address: ".concat(String.valueOf(str2)), 4064 - strZzb2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(strZzb2, it.next());
                }
            }
            if (!this.zzs.tryAcquire()) {
                return zzdki.zza;
            }
            zzdey zzdeyVar = this.zze;
            boolean zZzw = this.zzd.zzw();
            zzdlfVar2.zza = str;
            zzdlfVar2.zzb = sendChannel;
            zzdlfVar2.zzf = zzdlyVar;
            zzdlfVar2.zze = 1;
            objZzh = zzdeyVar.zzh(str, str2, zZzw, false, zzdlfVar2);
            if (objZzh != coroutine_suspended) {
                str3 = str;
                sendChannel2 = sendChannel;
                zzdlyVar2 = zzdlyVar;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzdexVar2 = (zzdex) zzdlfVar2.zza;
                ResultKt.throwOnFailure(objZzh);
                return new zzdkg(((zzdep) zzdexVar2).zza());
            }
            zzdex zzdexVar3 = (zzdex) zzdlfVar2.zza;
            ResultKt.throwOnFailure(objZzh);
            zzdexVar = zzdexVar3;
            strZzb = zzdgx.zzb();
            if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Release download semaphore (SMDP)", 4064 - strZzb.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(strZzb, it2.next());
                }
            }
            this.zzs.release();
            if (zzdexVar instanceof zzdep) {
                return zzdki.zza;
            }
            String strZza = ((zzdep) zzdexVar).zza();
            zzdlfVar2.zza = zzdexVar;
            zzdlfVar2.zze = 3;
            if (zzaf(strZza, zzdlfVar2) != coroutine_suspended) {
                zzdexVar2 = zzdexVar;
                return new zzdkg(((zzdep) zzdexVar2).zza());
            }
            return coroutine_suspended;
        }
        zzdly zzdlyVar3 = zzdlfVar2.zzf;
        SendChannel sendChannel3 = (SendChannel) zzdlfVar2.zzb;
        String str4 = (String) zzdlfVar2.zza;
        ResultKt.throwOnFailure(objZzh);
        zzdlyVar2 = zzdlyVar3;
        sendChannel2 = sendChannel3;
        str3 = str4;
        zzdexVar = (zzdex) objZzh;
        zzdlfVar2.zza = zzdexVar;
        zzdlfVar2.zzb = null;
        zzdlfVar2.zzf = null;
        zzdlfVar2.zze = 2;
        if (zzan(str3, zzdexVar, sendChannel2, zzdlyVar2, zzdlfVar2) != coroutine_suspended) {
            strZzb = zzdgx.zzb();
            if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
            }
            this.zzs.release();
            if (zzdexVar instanceof zzdep) {
            }
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdks
    public final void zzl(String peerId, zzdly zzdlyVar) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        BuildersKt__Builders_commonKt.launch$default(this.zzo, null, null, new zzdlp(this, peerId, null, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.google.android.gms.internal.wear_companion.zzdks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(String str, Configuration.CompanionService companionService, zzdly zzdlyVar, Continuation continuation) {
        zzdkz zzdkzVar;
        String str2;
        zzdly zzdlyVar2;
        String str3;
        EsimDeviceInfo esimDeviceInfo;
        String str4;
        String str5;
        zzfdl zzfdlVar;
        String strZzb;
        String str6 = str;
        if (continuation instanceof zzdkz) {
            zzdkzVar = (zzdkz) continuation;
            int i = zzdkzVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdkzVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdkzVar = new zzdkz(this, continuation);
            }
        }
        zzdkz zzdkzVar2 = zzdkzVar;
        Object objZzam = zzdkzVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdkzVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzam);
            zzdkzVar2.zze = str6;
            zzdkzVar2.zza = null;
            zzdkzVar2.zzf = "checkEligibilityOnly";
            zzdkzVar2.zzd = 1;
            Object objZzad = zzad(str6, "checkEligibilityOnly", zzdkzVar2);
            if (objZzad != coroutine_suspended) {
                str2 = "checkEligibilityOnly";
                objZzam = objZzad;
                zzdlyVar2 = null;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                esimDeviceInfo = zzdkzVar2.zzg;
                str2 = zzdkzVar2.zzf;
                zzdly zzdlyVar3 = (zzdly) zzdkzVar2.zza;
                String str7 = zzdkzVar2.zze;
                ResultKt.throwOnFailure(objZzam);
                zzdlyVar2 = zzdlyVar3;
                str3 = str7;
                String str8 = str2;
                zzfee zzfeeVarZzag = zzag(esimDeviceInfo, (List) objZzam);
                zzdkzVar2.zze = str3;
                zzdkzVar2.zza = str8;
                zzdkzVar2.zzf = null;
                zzdkzVar2.zzg = null;
                zzdkzVar2.zzd = 3;
                objZzam = zzam(str3, zzfeeVarZzag, zzdlyVar2, str8, zzdkzVar2);
                if (objZzam != coroutine_suspended) {
                    str4 = str8;
                    if (((Boolean) objZzam).booleanValue()) {
                    }
                    return zzdki.zza;
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                str4 = (String) zzdkzVar2.zza;
                String str9 = zzdkzVar2.zze;
                ResultKt.throwOnFailure(objZzam);
                str3 = str9;
                if (((Boolean) objZzam).booleanValue()) {
                    String strZzb2 = zzdgx.zzb();
                    if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
                        int iZzc = this.zzd.zzc();
                        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 15 + String.valueOf(str3).length() + 14 + String.valueOf(iZzc).length() + 1);
                        sb.append(str4);
                        sb.append(" for [peerId = ");
                        sb.append(str3);
                        sb.append(", carrierId = ");
                        sb.append(iZzc);
                        sb.append("]");
                        Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb2.length()).iterator();
                        while (it.hasNext()) {
                            Log.d(strZzb2, it.next());
                        }
                    }
                    zzdkzVar2.zze = str3;
                    zzdkzVar2.zza = str4;
                    zzdkzVar2.zzd = 4;
                    objZzam = zzak(zzdkzVar2);
                    if (objZzam != coroutine_suspended) {
                        str5 = str3;
                        zzfdlVar = (zzfdl) objZzam;
                        if (zzfdlVar == null) {
                        }
                        strZzb = zzdgx.zzb();
                        if (Log.isLoggable(strZzb, 6)) {
                        }
                    }
                    return coroutine_suspended;
                }
                return zzdki.zza;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) zzdkzVar2.zza;
            str5 = zzdkzVar2.zze;
            ResultKt.throwOnFailure(objZzam);
            zzfdlVar = (zzfdl) objZzam;
            if (zzfdlVar == null && zzfdlVar.zzg() == 3011) {
                String strZzb3 = zzdgx.zzb();
                if (zzbne.zza() ? Log.isLoggable(strZzb3, 3) : Log.isLoggable(strZzb3, 4)) {
                    int iZzc2 = this.zzd.zzc();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 26 + String.valueOf(str5).length() + 14 + String.valueOf(iZzc2).length() + 1);
                    sb2.append(str4);
                    sb2.append(" is successful: [peerId = ");
                    sb2.append(str5);
                    sb2.append(", carrierId = ");
                    sb2.append(iZzc2);
                    sb2.append("]");
                    Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - strZzb3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.d(strZzb3, it2.next());
                    }
                }
                return zzdko.zza;
            }
            strZzb = zzdgx.zzb();
            if (Log.isLoggable(strZzb, 6)) {
                int iZzc3 = this.zzd.zzc();
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 28 + String.valueOf(str5).length() + 14 + String.valueOf(iZzc3).length() + 1);
                sb3.append(str4);
                sb3.append(" is not eligible: [peerId = ");
                sb3.append(str5);
                sb3.append(", carrierId = ");
                sb3.append(iZzc3);
                sb3.append("]");
                Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - strZzb.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(strZzb, it3.next());
                }
            }
            return zzdki.zza;
        }
        String str10 = zzdkzVar2.zzf;
        zzdly zzdlyVar4 = (zzdly) zzdkzVar2.zza;
        String str11 = zzdkzVar2.zze;
        ResultKt.throwOnFailure(objZzam);
        str2 = str10;
        str6 = str11;
        zzdlyVar2 = zzdlyVar4;
        EsimDeviceInfo esimDeviceInfo2 = (EsimDeviceInfo) objZzam;
        if (esimDeviceInfo2 != null) {
            zzdkzVar2.zze = str6;
            zzdkzVar2.zza = zzdlyVar2;
            zzdkzVar2.zzf = str2;
            zzdkzVar2.zzg = esimDeviceInfo2;
            zzdkzVar2.zzd = 2;
            Object objZzai = zzai(str6, zzdkzVar2);
            if (objZzai != coroutine_suspended) {
                str3 = str6;
                esimDeviceInfo = esimDeviceInfo2;
                objZzam = objZzai;
                String str82 = str2;
                zzfee zzfeeVarZzag2 = zzag(esimDeviceInfo, (List) objZzam);
                zzdkzVar2.zze = str3;
                zzdkzVar2.zza = str82;
                zzdkzVar2.zzf = null;
                zzdkzVar2.zzg = null;
                zzdkzVar2.zzd = 3;
                objZzam = zzam(str3, zzfeeVarZzag2, zzdlyVar2, str82, zzdkzVar2);
                if (objZzam != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        return zzdki.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdlv
    public final Object zzn(String str, int i, Continuation continuation) {
        return BuildersKt.withContext(this.zzm, new zzdli(this, str, i, null), continuation);
    }
}
