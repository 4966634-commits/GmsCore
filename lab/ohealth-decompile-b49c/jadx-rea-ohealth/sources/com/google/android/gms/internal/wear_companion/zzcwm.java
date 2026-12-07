package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.OpenForTesting;
import com.google.android.clockwork.api.common.settings.LocationApi;
import com.google.android.gms.wearable.ConsentClient;
import com.google.android.gms.wearable.ConsentInfo;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.consent.PrivacyConsentApi;
import com.google.android.libraries.wear.companion.featurestates.Feature;
import com.google.android.libraries.wear.companion.featurestates.FeatureState;
import com.google.android.libraries.wear.companion.featurestates.Status;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@OpenForTesting
/* loaded from: classes3.dex */
public final class zzcwm implements PrivacyConsentApi {
    public static final zzcvv zza = new zzcvv(null);
    private static final String zzn;
    private final CoroutineDispatcher zzb;
    private final zzdsw zzc;
    private final zzcwp zzd;
    private final WatchApi zze;
    private final zzfyj zzf;
    private final zzfld zzg;
    private final zzbjd zzh;
    private final zzdrd zzi;
    private final com.google.android.libraries.wear.companion.experience.zzk zzj;
    private final zzbpg zzk;
    private final ConsentClient.OnConsentChangedListener zzl;
    private final ValueStream zzm;
    private final zzdrl zzo;

    static {
        String strZza = zzaw.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzn = strZza;
    }

    public zzcwm(CoroutineDispatcher mainCoroutineDispatcher, zzdsw invisibleActivityProvider, zzcwp consentManager, WatchApi watchApi, zzfyj rowLe, zzfld cloudSyncManager, zzbjd dataClientReader, zzdrl featureFlags, zzdrd featureStatesFactory, com.google.android.libraries.wear.companion.experience.zzk experienceApiInternal) {
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(consentManager, "consentManager");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        Intrinsics.checkNotNullParameter(cloudSyncManager, "cloudSyncManager");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(featureStatesFactory, "featureStatesFactory");
        Intrinsics.checkNotNullParameter(experienceApiInternal, "experienceApiInternal");
        this.zzb = mainCoroutineDispatcher;
        this.zzc = invisibleActivityProvider;
        this.zzd = consentManager;
        this.zze = watchApi;
        this.zzf = rowLe;
        this.zzg = cloudSyncManager;
        this.zzh = dataClientReader;
        this.zzo = featureFlags;
        this.zzi = featureStatesFactory;
        this.zzj = experienceApiInternal;
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzk = zzbpgVar;
        this.zzl = new ConsentClient.OnConsentChangedListener() { // from class: com.google.android.gms.internal.wear_companion.zzcvw
            @Override // com.google.android.gms.wearable.ConsentClient.OnConsentChangedListener
            public final /* synthetic */ void onConsentChanged(ConsentInfo consentInfo) {
                zzcwm.zzA(this.zza, consentInfo);
            }
        };
        this.zzm = zzbpgVar.zzc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzA(zzcwm zzcwmVar, ConsentInfo consentInfo) {
        Intrinsics.checkNotNull(consentInfo);
        com.google.android.libraries.wear.companion.consent.ConsentInfo consentInfoZza = zzcvc.zza(consentInfo);
        String str = zzcwn.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(consentInfoZza.toString().length() + 22);
            consentInfoZza.toString();
            Iterator<String> it = StringsKt.chunked("Consent info changed: ".concat(consentInfoZza.toString()), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzcwmVar.zzb), null, null, new zzcvy(zzcwmVar, consentInfoZza, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzs(Watch watch, Continuation continuation) {
        zzcvx zzcvxVar;
        if (continuation instanceof zzcvx) {
            zzcvxVar = (zzcvx) continuation;
            int i = zzcvxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcvxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcvxVar = new zzcvx(this, continuation);
            }
        }
        Object objZze = zzcvxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcvxVar.zzc;
        boolean z = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZze);
            if (watch.getConnectionType() == ConnectionType.RESTRICTED) {
                zzbjd zzbjdVar = this.zzh;
                String str = zzn;
                String peerId = watch.getPeerId();
                String strValueOf = String.valueOf(str);
                String strValueOf2 = String.valueOf(peerId);
                zzcvxVar.zzc = 1;
                objZze = zzbjdVar.zze(strValueOf.concat(strValueOf2), zzcvxVar);
                if (objZze == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objZze);
        List listZzb = ((zzbja) objZze).zzb();
        if (listZzb != null && !listZzb.isEmpty()) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0109, code lost:
    
        if (r0 == r9) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzt(String str, boolean z, Continuation continuation) {
        zzcwd zzcwdVar;
        boolean z2;
        String str2;
        StyleConfiguration styleConfiguration;
        String str3;
        boolean z3;
        String str4;
        StyleConfiguration styleConfiguration2;
        String str5;
        Object result;
        Iterator it;
        Object next;
        String str6 = str;
        if (continuation instanceof zzcwd) {
            zzcwdVar = (zzcwd) continuation;
            int i = zzcwdVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcwdVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcwdVar = new zzcwd(this, continuation);
            }
        }
        zzcwd zzcwdVar2 = zzcwdVar;
        Object obj = zzcwdVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcwdVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str7 = str6 == null ? "GLOBAL" : str6;
            zzcwdVar2.zze = str6;
            zzcwdVar2.zzf = str7;
            z2 = z;
            zzcwdVar2.zza = z2;
            zzcwdVar2.zzd = 1;
            Object objZzu = zzu(zzcwdVar2);
            if (objZzu != coroutine_suspended) {
                str2 = str7;
                obj = objZzu;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            boolean z4 = zzcwdVar2.zza;
            String str8 = zzcwdVar2.zzf;
            String str9 = zzcwdVar2.zze;
            ResultKt.throwOnFailure(obj);
            z2 = z4;
            str6 = str9;
            str2 = str8;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            z3 = zzcwdVar2.zza;
            styleConfiguration2 = zzcwdVar2.zzg;
            str5 = zzcwdVar2.zzf;
            str4 = zzcwdVar2.zze;
            ResultKt.throwOnFailure(obj);
            it = ((Iterable) obj).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((FeatureState) next).getFeature() == Feature.DEVICE_POLICY_IS_SUPERVISED) {
                    break;
                }
            }
            FeatureState featureState = (FeatureState) next;
            status = featureState != null ? featureState.getStatus() : null;
            styleConfiguration = styleConfiguration2;
            str3 = str4;
            str2 = str5;
            boolean z5 = status == Status.STATUS_ENABLED;
            zzcwdVar2.zze = str3;
            zzcwdVar2.zzf = str2;
            zzcwdVar2.zzg = styleConfiguration;
            zzcwdVar2.zza = z3;
            zzcwdVar2.zzd = 3;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(zzcwdVar2), 1);
            cancellableContinuationImpl.initCancellability();
            this.zzc.zza(new zzcwf(this, styleConfiguration, str3, z3, z5, cancellableContinuationImpl, str2));
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(zzcwdVar2);
            }
        }
        styleConfiguration = (StyleConfiguration) obj;
        if (str6 != null) {
            Flow<List<FeatureState>> flow = this.zzi.zza(str6).zza().getFeatureStates().toFlow();
            zzcwdVar2.zze = str6;
            zzcwdVar2.zzf = str2;
            zzcwdVar2.zzg = styleConfiguration;
            zzcwdVar2.zza = z2;
            zzcwdVar2.zzd = 2;
            Object objFirst = FlowKt.first(flow, zzcwdVar2);
            if (objFirst != coroutine_suspended) {
                String str10 = str2;
                str4 = str6;
                z3 = z2;
                styleConfiguration2 = styleConfiguration;
                obj = objFirst;
                str5 = str10;
                it = ((Iterable) obj).iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                FeatureState featureState2 = (FeatureState) next;
                if (featureState2 != null) {
                }
                styleConfiguration = styleConfiguration2;
                str3 = str4;
                str2 = str5;
                if (status == Status.STATUS_ENABLED) {
                }
                zzcwdVar2.zze = str3;
                zzcwdVar2.zzf = str2;
                zzcwdVar2.zzg = styleConfiguration;
                zzcwdVar2.zza = z3;
                zzcwdVar2.zzd = 3;
                CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(zzcwdVar2), 1);
                cancellableContinuationImpl2.initCancellability();
                this.zzc.zza(new zzcwf(this, styleConfiguration, str3, z3, z5, cancellableContinuationImpl2, str2));
                result = cancellableContinuationImpl2.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                }
            }
            return coroutine_suspended;
        }
        boolean z6 = z2;
        str3 = str6;
        z3 = z6;
        if (status == Status.STATUS_ENABLED) {
        }
        zzcwdVar2.zze = str3;
        zzcwdVar2.zzf = str2;
        zzcwdVar2.zzg = styleConfiguration;
        zzcwdVar2.zza = z3;
        zzcwdVar2.zzd = 3;
        CancellableContinuationImpl cancellableContinuationImpl22 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(zzcwdVar2), 1);
        cancellableContinuationImpl22.initCancellability();
        this.zzc.zza(new zzcwf(this, styleConfiguration, str3, z3, z5, cancellableContinuationImpl22, str2));
        result = cancellableContinuationImpl22.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzu(Continuation continuation) {
        zzcvz zzcvzVar;
        if (continuation instanceof zzcvz) {
            zzcvzVar = (zzcvz) continuation;
            int i = zzcvzVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcvzVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcvzVar = new zzcvz(this, continuation);
            }
        }
        Object objAwait = zzcvzVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcvzVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            SingleValueStream singleValueStreamZza = this.zzj.zza();
            zzcvzVar.zzc = 1;
            objAwait = singleValueStreamZza.await(zzcvzVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        Object value = ((Result) objAwait).getValue();
        return Result.m4892exceptionOrNullimpl(value) == null ? (StyleConfiguration) value : this.zzj.getDefaultAppTheme();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzv(Continuation continuation) {
        zzcwa zzcwaVar;
        Object objZza;
        if (continuation instanceof zzcwa) {
            zzcwaVar = (zzcwa) continuation;
            int i = zzcwaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcwaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcwaVar = new zzcwa(this, continuation);
            }
        }
        Object obj = zzcwaVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcwaVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzcwp zzcwpVar = this.zzd;
            zzcwaVar.zzc = 1;
            objZza = zzcwpVar.zza(zzcwaVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZza = ((com.google.android.libraries.wear.common.result.Result) obj).getZza();
        }
        if (true == (objZza instanceof com.google.android.libraries.wear.common.result.zza)) {
            objZza = null;
        }
        ConsentInfo consentInfo = (ConsentInfo) objZza;
        if (consentInfo != null) {
            return zzcvc.zza(consentInfo);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (zzx(r7, r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzw(com.google.android.libraries.wear.companion.consent.ConsentInfo consentInfo, Continuation continuation) {
        zzcwj zzcwjVar;
        if (continuation instanceof zzcwj) {
            zzcwjVar = (zzcwj) continuation;
            int i = zzcwjVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcwjVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcwjVar = new zzcwj(this, continuation);
            }
        }
        Object obj = zzcwjVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcwjVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String peerId = consentInfo.getPeerId();
            boolean cloudSyncAccepted = consentInfo.getCloudSyncAccepted();
            zzcwjVar.zza = consentInfo;
            zzcwjVar.zzd = 1;
            if (zzz(peerId, cloudSyncAccepted, zzcwjVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        consentInfo = (com.google.android.libraries.wear.companion.consent.ConsentInfo) zzcwjVar.zza;
        ResultKt.throwOnFailure(obj);
        String peerId2 = consentInfo.getPeerId();
        boolean locationAccepted = consentInfo.getLocationAccepted();
        zzcwjVar.zza = null;
        zzcwjVar.zzd = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e3, code lost:
    
        if (zzy(r5, r9, "Watch", r0) == r1) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzx(String str, boolean z, Continuation continuation) {
        zzcwk zzcwkVar;
        List list;
        Iterator it;
        if (continuation instanceof zzcwk) {
            zzcwkVar = (zzcwk) continuation;
            int i = zzcwkVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcwkVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzcwkVar = new zzcwk(this, continuation);
            }
        }
        Object obj = zzcwkVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcwkVar.zze;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = zzcwkVar.zza;
            it = (Iterator) zzcwkVar.zzb;
            ResultKt.throwOnFailure(obj);
            while (it.hasNext()) {
                Watch watch = (Watch) it.next();
                zzcwkVar.zzb = it;
                zzcwkVar.zza = z;
                zzcwkVar.zze = 2;
                if (zzy(watch, z, "Global", zzcwkVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        String str2 = str == null ? "GLOBAL" : str;
        com.google.android.libraries.wear.common.result.Result<List<Watch>, WatchApi.PairedWatchesError> currentValue = this.zze.getPairedWatches().getCurrentValue();
        Object obj2 = null;
        if (currentValue != null) {
            Object zza2 = currentValue.getZza();
            if (true == (zza2 instanceof com.google.android.libraries.wear.common.result.zza)) {
                zza2 = null;
            }
            list = (List) zza2;
        } else {
            list = null;
        }
        if (list == null) {
            String str3 = zzcwn.zza;
            if (Log.isLoggable(str3, 5)) {
                StringBuilder sb = new StringBuilder(str2.length() + 39);
                sb.append("[");
                sb.append(str2);
                sb.append("] Update location -- no paired watches");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str3, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        if (str == null || this.zzf.zza()) {
            it = list.iterator();
            while (it.hasNext()) {
            }
            return Unit.INSTANCE;
        }
        Iterator it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            if (Intrinsics.areEqual(((Watch) next).getPeerId(), str)) {
                obj2 = next;
                break;
            }
        }
        Watch watch2 = (Watch) obj2;
        if (watch2 != null) {
            zzcwkVar.zze = 1;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzy(Watch watch, boolean z, String str, Continuation continuation) {
        zzcwl zzcwlVar;
        String str2;
        if (continuation instanceof zzcwl) {
            zzcwlVar = (zzcwl) continuation;
            int i = zzcwlVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcwlVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzcwlVar = new zzcwl(this, continuation);
            }
        }
        Object obj = zzcwlVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcwlVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String peerId = watch.getPeerId();
            zzcwlVar.zza = watch;
            zzcwlVar.zzf = str;
            zzcwlVar.zzg = peerId;
            zzcwlVar.zzb = z;
            zzcwlVar.zze = 1;
            Object objZzs = zzs(watch, zzcwlVar);
            if (objZzs == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objZzs;
            str2 = peerId;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = zzcwlVar.zzb;
            str2 = zzcwlVar.zzg;
            str = zzcwlVar.zzf;
            watch = (Watch) zzcwlVar.zza;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            String str3 = zzcwn.zza;
            if (Log.isLoggable(str3, 5)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(str).length() + 77 + String.valueOf(z).length() + 1);
                sb.append("[");
                sb.append(str2);
                sb.append("]::");
                sb.append(str);
                sb.append(" Privacy settings are restricted. Location consent change ignored. (Setting: ");
                sb.append(z);
                sb.append(")");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str3, it.next());
                }
            }
            return Unit.INSTANCE;
        }
        String str4 = zzcwn.zza;
        if (Log.isLoggable(str4, 4)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(str).length() + 30 + String.valueOf(z).length());
            sb2.append("[");
            sb2.append(str2);
            sb2.append("]::");
            sb2.append(str);
            sb2.append(" Updating location setting to ");
            sb2.append(z);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str4, it2.next());
            }
        }
        WatchSettingsModel watchSettingsModel = watch.getSettingsModel().getWatchSettingsModel();
        WatchSpecificSetting<Boolean> SETTING_COMBINED_LOCATION = LocationApi.SETTING_COMBINED_LOCATION;
        Intrinsics.checkNotNullExpressionValue(SETTING_COMBINED_LOCATION, "SETTING_COMBINED_LOCATION");
        watchSettingsModel.set(SETTING_COMBINED_LOCATION, Boxing.boxBoolean(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzz(String str, boolean z, Continuation continuation) {
        zzcwb zzcwbVar;
        String str2;
        if (continuation instanceof zzcwb) {
            zzcwbVar = (zzcwb) continuation;
            int i = zzcwbVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcwbVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcwbVar = new zzcwb(this, continuation);
            }
        }
        Object objZzc = zzcwbVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcwbVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            if (str == null) {
                str = "GLOBAL";
            }
            if (!z) {
                String str3 = zzcwn.zza;
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Cannot opt out of cloud sync");
                if (Log.isLoggable(str3, 5)) {
                    StringBuilder sb = new StringBuilder(str.length() + 39);
                    sb.append("[");
                    sb.append(str);
                    sb.append("] Attempting to opt out of cloud sync.");
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str3, it.next(), illegalArgumentException);
                    }
                }
                return Unit.INSTANCE;
            }
            zzfld zzfldVar = this.zzg;
            zzcwbVar.zzd = str;
            zzcwbVar.zzc = 1;
            objZzc = zzfldVar.zzc(zzcwbVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = zzcwbVar.zzd;
            ResultKt.throwOnFailure(objZzc);
        }
        boolean zBooleanValue = ((Boolean) objZzc).booleanValue();
        String str4 = zzcwn.zza;
        if (Log.isLoggable(str4, 4)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 40 + String.valueOf(zBooleanValue).length());
            sb2.append("[");
            sb2.append(str2);
            sb2.append("] Cloud sync opt-in request succeeded: ");
            sb2.append(zBooleanValue);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str4, it2.next());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.consent.PrivacyConsentApi
    public final ValueStream<com.google.android.libraries.wear.common.result.Result<com.google.android.libraries.wear.companion.consent.ConsentInfo, Unit>> getConsentInfo() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.wear.companion.consent.PrivacyConsentApi
    public final SingleValueStream<com.google.android.libraries.wear.common.result.Result<com.google.android.libraries.wear.companion.consent.ConsentInfo, Unit>> requestConsents() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzcwc(this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.consent.PrivacyConsentApi
    public final SingleValueStream<Unit> requestPrivacyConsents() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzcwg(this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.consent.PrivacyConsentApi
    public final SingleValueStream<com.google.android.libraries.wear.common.result.Result<Unit, PrivacyConsentApi.PrivacyConsentsError>> requestPrivacyConsentsPerWatch(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        zzbpe zzbpeVar = new zzbpe(null);
        String str = zzcwn.zza;
        if (Log.isLoggable(str, 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(peerId).length() + 33);
            sb.append("[");
            sb.append(peerId);
            sb.append("] requestPrivacyConsentsPerWatch");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzcwh(this, peerId, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @OpenForTesting
    public final void zza() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzcwi(this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.consent.PrivacyConsentApi
    public final ValueStream<com.google.android.libraries.wear.common.result.Result<com.google.android.libraries.wear.companion.consent.ConsentInfo, Unit>> getConsentInfo(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        return this.zzk.zzc();
    }
}
