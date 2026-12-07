package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.GuardedBy;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.wificonnection.ConnectionError;
import com.google.android.libraries.wear.companion.wificonnection.Security;
import com.google.android.libraries.wear.companion.wificonnection.WifiAddingState;
import com.google.android.libraries.wear.companion.wificonnection.WifiNetworkInfo;
import com.google.android.libraries.wear.companion.wificonnection.WifiNetworkListingInfo;
import com.google.android.libraries.wear.companion.wificonnection.WifiScanningFailureReason;
import com.google.android.libraries.wear.companion.wificonnection.WifiScanningState;
import com.google.android.libraries.wear.companion.wificonnection.WifiSyncingState;
import com.google.android.libraries.wear.companion.wificonnection.common.ConnectedWifiSyncingState;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzimv implements zzimw {
    private static final zzime zzg = new zzime(null);
    private static final long zzr;
    private static final long zzs;
    public zzbmi zza;
    public zzbla zzb;
    public zzimx zzc;
    public zzbkz zzd;
    public zzgzz zze;
    public zzbpj zzf;
    private final String zzh;
    private final String[] zzi;
    private final Object zzj;

    @GuardedBy("modelStateChangeLock")
    private boolean zzk;

    @GuardedBy("modelStateChangeLock")
    private final zzboq zzl;
    private final ValueStream zzm;

    @GuardedBy("modelStateChangeLock")
    private final zzbpg zzn;
    private final ValueStream zzo;
    private Job zzp;
    private final MessageClient.OnMessageReceivedListener zzq;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        zzr = DurationKt.toDuration(60, durationUnit);
        zzs = DurationKt.toDuration(1, durationUnit);
    }

    public zzimv(String nodeId) {
        zzdss zzdssVar;
        ValueStream valueStreamZzc;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zzh = nodeId;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzi = zzbnfVar.zza("WifiConnectionModel", sb.toString());
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzimv.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        Object obj = new Object();
        this.zzj = obj;
        zzboq zzboqVar = new zzboq(new zzimt(this), new zzimu(this), WifiScanningState.NotScanning.INSTANCE);
        this.zzl = zzboqVar;
        synchronized (obj) {
            valueStreamZzc = zzboqVar.zzc();
        }
        this.zzm = valueStreamZzc;
        zzbpg zzbpgVar = new zzbpg(WifiAddingState.NotStarted.INSTANCE);
        this.zzn = zzbpgVar;
        this.zzo = zzbpgVar.zzc();
        this.zzq = new zzimr(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzt() {
        synchronized (this.zzj) {
            this.zzl.zzb(WifiScanningState.Scanning.INSTANCE);
            Unit unit = Unit.INSTANCE;
        }
        zzbbi zzbbiVarZza = zzbbj.zza();
        zzbbiVarZza.zza((int) Duration.m6227getInWholeSecondsimpl(zzs));
        zzjjo zzjjoVarZzR = zzbbiVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzbla zzblaVarZzb = zzb();
        String str = this.zzh;
        String strZza = zzbbn.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        byte[] bArrZzah = ((zzbbj) zzjjoVarZzR).zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        zzbla.zzb(zzblaVarZzb, str, strZza, bArrZzah, null, 8, null).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzimi
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzimv.zzx(this.zza, (SuccessOrFailure) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzu() {
        String[] strArr = this.zzi;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Stopping scanning networks.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        synchronized (this.zzj) {
            zzboq zzboqVar = this.zzl;
            WifiScanningState wifiScanningState = (WifiScanningState) zzboqVar.zza();
            WifiScanningState.NotScanning notScanning = WifiScanningState.NotScanning.INSTANCE;
            if (Intrinsics.areEqual(wifiScanningState, notScanning)) {
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str3 : StringsKt.chunked("Scanning state: NotScanning. No action required.", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str4 = strArr[1];
                        Log.w(strArr[0], zzime.zza(String.valueOf(str4).length(), true, str3, " ", str4));
                    }
                }
                return;
            }
            zzboqVar.zzb(notScanning);
            Unit unit = Unit.INSTANCE;
            zzbla zzblaVarZzb = zzb();
            String str5 = this.zzh;
            String strZza = zzbbn.zzb.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzbla.zzb(zzblaVarZzb, str5, strZza, null, null, 12, null).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzimg
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzimv.zzy(this.zza, (SuccessOrFailure) obj);
                }
            });
            zzbkz zzbkzVarZzc = zzc();
            String strZza2 = zzbbn.zzd.zza();
            Intrinsics.checkNotNullExpressionValue(strZza2, "getPath(...)");
            zzbkzVarZzc.zzb(strZza2, this.zzq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzv(WifiNetworkInfo wifiNetworkInfo, String str, Continuation continuation) {
        zzbax zzbaxVar;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        zzimo zzimoVar = new zzimo(this, cancellableContinuationImpl);
        zzbav zzbavVarZzb = zzbaw.zzb();
        zzbavVarZzb.zzd(str);
        zzbavVarZzb.zzb(wifiNetworkInfo.getSsid());
        zzbavVarZzb.zzc(wifiNetworkInfo.isHidden());
        switch (zzimf.zzb[wifiNetworkInfo.getSecurity().ordinal()]) {
            case 1:
                zzbaxVar = zzbax.SECURITY_WEP;
                break;
            case 2:
                zzbaxVar = zzbax.SECURITY_PSK;
                break;
            case 3:
                zzbaxVar = zzbax.SECURITY_EAP;
                break;
            case 4:
                zzbaxVar = zzbax.SECURITY_NONE;
                break;
            case 5:
                zzbaxVar = zzbax.SECURITY_OWE;
                break;
            case 6:
                zzbaxVar = zzbax.SECURITY_SAE;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        zzbavVarZzb.zze(zzbaxVar);
        zzbaw zzbawVarZza = zzbavVarZzb.zza();
        zzbkz zzbkzVarZzc = zzc();
        String strZza = zzbbn.zzg.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVarZzc.zza(strZza, zzimoVar);
        zzbla zzblaVarZzb = zzb();
        String str2 = this.zzh;
        String strZza2 = zzbbn.zzf.zza();
        Intrinsics.checkNotNullExpressionValue(strZza2, "getPath(...)");
        byte[] bArrZza = zzbawVarZza.zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        zzbla.zzb(zzblaVarZzb, str2, strZza2, bArrZza, null, 8, null).subscribe(new zziml(this, zzimoVar, cancellableContinuationImpl));
        cancellableContinuationImpl.invokeOnCancellation(new zzimm(this, zzimoVar));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List zzw(MessageEvent messageEvent) {
        Security security;
        try {
            zzbbg zzbbgVarZzb = zzbbg.zzb(messageEvent.getData());
            Intrinsics.checkNotNullExpressionValue(zzbbgVarZzb, "parseFrom(...)");
            List listZza = zzbbgVarZzb.zza();
            Intrinsics.checkNotNullExpressionValue(listZza, "getAccessPointList(...)");
            ArrayList<zzbbd> arrayList = new ArrayList();
            for (Object obj : listZza) {
                if (((zzbbd) obj).zzb() != zzbbc.SECURITY_EAP) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (zzbbd zzbbdVar : arrayList) {
                switch (zzimf.zza[zzbbdVar.zzb().ordinal()]) {
                    case 1:
                        security = Security.WEP;
                        Security security2 = security;
                        String strZza = zzbbdVar.zza();
                        Intrinsics.checkNotNullExpressionValue(strZza, "getSsid(...)");
                        arrayList2.add(new WifiNetworkListingInfo(new WifiNetworkInfo(strZza, security2, false, 4, null), zzbbdVar.zzd(), zzbbdVar.zze(), zzbbdVar.zzc()));
                    case 2:
                        security = Security.PSK;
                        Security security22 = security;
                        String strZza2 = zzbbdVar.zza();
                        Intrinsics.checkNotNullExpressionValue(strZza2, "getSsid(...)");
                        arrayList2.add(new WifiNetworkListingInfo(new WifiNetworkInfo(strZza2, security22, false, 4, null), zzbbdVar.zzd(), zzbbdVar.zze(), zzbbdVar.zzc()));
                    case 3:
                        security = Security.EAP;
                        Security security222 = security;
                        String strZza22 = zzbbdVar.zza();
                        Intrinsics.checkNotNullExpressionValue(strZza22, "getSsid(...)");
                        arrayList2.add(new WifiNetworkListingInfo(new WifiNetworkInfo(strZza22, security222, false, 4, null), zzbbdVar.zzd(), zzbbdVar.zze(), zzbbdVar.zzc()));
                    case 4:
                        security = Security.NONE;
                        Security security2222 = security;
                        String strZza222 = zzbbdVar.zza();
                        Intrinsics.checkNotNullExpressionValue(strZza222, "getSsid(...)");
                        arrayList2.add(new WifiNetworkListingInfo(new WifiNetworkInfo(strZza222, security2222, false, 4, null), zzbbdVar.zzd(), zzbbdVar.zze(), zzbbdVar.zzc()));
                    case 5:
                        security = Security.OWE;
                        Security security22222 = security;
                        String strZza2222 = zzbbdVar.zza();
                        Intrinsics.checkNotNullExpressionValue(strZza2222, "getSsid(...)");
                        arrayList2.add(new WifiNetworkListingInfo(new WifiNetworkInfo(strZza2222, security22222, false, 4, null), zzbbdVar.zzd(), zzbbdVar.zze(), zzbbdVar.zzc()));
                    case 6:
                        security = Security.SAE;
                        Security security222222 = security;
                        String strZza22222 = zzbbdVar.zza();
                        Intrinsics.checkNotNullExpressionValue(strZza22222, "getSsid(...)");
                        arrayList2.add(new WifiNetworkListingInfo(new WifiNetworkInfo(strZza22222, security222222, false, 4, null), zzbbdVar.zzd(), zzbbdVar.zze(), zzbbdVar.zzc()));
                    case 7:
                        String[] strArr = this.zzi;
                        if (Log.isLoggable(strArr[0], 5)) {
                            int length = (4063 - strArr[1].length()) - strArr[0].length();
                            String strZza3 = zzbbdVar.zza();
                            StringBuilder sb = new StringBuilder(String.valueOf(strZza3).length() + 35);
                            sb.append("Security unknown for access point: ");
                            sb.append(strZza3);
                            for (String str : StringsKt.chunked(sb.toString(), length)) {
                                String str2 = strArr[1];
                                Log.w(strArr[0], zzime.zza(String.valueOf(str2).length(), true, str, " ", str2));
                            }
                        }
                        security = Security.NONE;
                        Security security2222222 = security;
                        String strZza222222 = zzbbdVar.zza();
                        Intrinsics.checkNotNullExpressionValue(strZza222222, "getSsid(...)");
                        arrayList2.add(new WifiNetworkListingInfo(new WifiNetworkInfo(strZza222222, security2222222, false, 4, null), zzbbdVar.zzd(), zzbbdVar.zze(), zzbbdVar.zzc()));
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            return arrayList2;
        } catch (zzjkj unused) {
            String[] strArr2 = this.zzi;
            if (!Log.isLoggable(strArr2[0], 5)) {
                return null;
            }
            for (String str3 : StringsKt.chunked("Unable to parse access point result list proto", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.w(strArr2[0], sb2.toString());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzx(zzimv zzimvVar, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccess()) {
            synchronized (zzimvVar.zzj) {
                try {
                    String[] strArr = zzimvVar.zzi;
                    if (Log.isLoggable(strArr[0], 4)) {
                        for (String str : StringsKt.chunked("Message sent for scanning networks", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str2 = strArr[1];
                            Log.i(strArr[0], zzime.zza(String.valueOf(str2).length(), true, str, " ", str2));
                        }
                    }
                    zzbkz zzbkzVarZzc = zzimvVar.zzc();
                    String strZza = zzbbn.zzd.zza();
                    Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
                    zzbkzVarZzc.zza(strZza, zzimvVar.zzq);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            synchronized (zzimvVar.zzj) {
                try {
                    String[] strArr2 = zzimvVar.zzi;
                    if (Log.isLoggable(strArr2[0], 5)) {
                        for (String str3 : StringsKt.chunked("Failed to start scanning networks", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str4 = strArr2[1];
                            Log.w(strArr2[0], zzime.zza(String.valueOf(str4).length(), true, str3, " ", str4));
                        }
                    }
                    zzimvVar.zzl.zzb(new WifiScanningState.Failure(WifiScanningFailureReason.START_SCAN_FAILED));
                    Unit unit2 = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzy(zzimv zzimvVar, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isSuccess()) {
            String[] strArr = zzimvVar.zzi;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Failed to stop scanning networks", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzz(zzimv zzimvVar, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isSuccess()) {
            String[] strArr = zzimvVar.zzi;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Failed to cancel adding networks", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel
    public final void addWifiNetwork(WifiNetworkInfo networkInfo, String str) {
        Intrinsics.checkNotNullParameter(networkInfo, "networkInfo");
        synchronized (this.zzj) {
            try {
                zzbpg zzbpgVar = this.zzn;
                if (!(((WifiAddingState) zzbpgVar.zza()) instanceof WifiAddingState.Adding)) {
                    zzbpgVar.zzb(new WifiAddingState.Adding(networkInfo));
                    Unit unit = Unit.INSTANCE;
                    this.zzp = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zza().zza()), null, null, new zzimq(this, networkInfo, str, null), 3, null);
                    return;
                }
                String[] strArr = this.zzi;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str2 : StringsKt.chunked("Failed to add network - Existing request in progress", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str3 = strArr[1];
                        Log.w(strArr[0], zzime.zza(String.valueOf(str3).length(), true, str2, " ", str3));
                    }
                }
                zzbpgVar.zzb(new WifiAddingState.Failure(ConnectionError.EXISTING_REQUEST_IN_PROGRESS));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel
    public final void cancelAddingWifiNetwork() {
        synchronized (this.zzj) {
            try {
                zzbpg zzbpgVar = this.zzn;
                if (zzbpgVar.zza() instanceof WifiAddingState.NotStarted) {
                    return;
                }
                if (zzbpgVar.zza() instanceof WifiAddingState.Adding) {
                    Job job = this.zzp;
                    if (job == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("addingJob");
                        job = null;
                    }
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                zzbpgVar.zzb(WifiAddingState.NotStarted.INSTANCE);
                Unit unit = Unit.INSTANCE;
                zzbla zzblaVarZzb = zzb();
                String str = this.zzh;
                String strZza = zzbbn.zze.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
                zzbla.zzb(zzblaVarZzb, str, strZza, null, null, 12, null).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzimh
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj) {
                        return zzimv.zzz(this.zza, (SuccessOrFailure) obj);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel
    public final ValueStream<WifiAddingState> getWifiAddingState() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel
    public final ValueStream<WifiScanningState> getWifiScanningState() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel
    public final void retryScanningNetwork() {
        synchronized (this.zzj) {
            if (!(this.zzl.zza() instanceof WifiScanningState.Failure)) {
                String[] strArr = this.zzi;
                if (Log.isLoggable(strArr[0], 6)) {
                    for (String str : StringsKt.chunked("retryScanningNetwork failed - Wifi scanning state not failure", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        Log.e(strArr[0], zzime.zza(String.valueOf(str2).length(), true, str, " ", str2));
                    }
                }
                return;
            }
            String[] strArr2 = this.zzi;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str3 : StringsKt.chunked("Retrying scanning networks", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    Log.i(strArr2[0], zzime.zza(String.valueOf(str4).length(), true, str3, " ", str4));
                }
            }
            zzt();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel
    public final ValueStream<WifiSyncingState> syncWifiCredential(WifiNetworkInfo wifiNetworkInfo) {
        Intrinsics.checkNotNullParameter(wifiNetworkInfo, "wifiNetworkInfo");
        zzbpg zzbpgVar = new zzbpg(WifiSyncingState.NotStarted.INSTANCE);
        String[] strArr = this.zzi;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Syncing Wifi network: ".concat(String.valueOf(wifiNetworkInfo.getSsid())), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbpgVar.zzb(WifiSyncingState.SyncingSelectedWifi.INSTANCE);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zza().zza()), null, null, new zzims(this, wifiNetworkInfo, zzbpgVar, null), 3, null);
        return zzbpgVar.zzc();
    }

    public final zzbmi zza() {
        zzbmi zzbmiVar = this.zza;
        if (zzbmiVar != null) {
            return zzbmiVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
        return null;
    }

    public final zzbla zzb() {
        zzbla zzblaVar = this.zzb;
        if (zzblaVar != null) {
            return zzblaVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageClientSender");
        return null;
    }

    public final zzbkz zzc() {
        zzbkz zzbkzVar = this.zzd;
        if (zzbkzVar != null) {
            return zzbkzVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageClientReceiver");
        return null;
    }

    public final zzbpj zzd() {
        zzbpj zzbpjVar = this.zzf;
        if (zzbpjVar != null) {
            return zzbpjVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventLogger");
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzimw
    public final boolean zze() {
        boolean z;
        synchronized (this.zzj) {
            try {
                z = true;
                if (!this.zzk) {
                    zzgzz zzgzzVar = this.zze;
                    if (zzgzzVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("setupStateInternal");
                        zzgzzVar = null;
                    }
                    if (zzgzzVar.zzC().getValue() != ConnectedWifiSyncingState.SUCCESS) {
                        z = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
