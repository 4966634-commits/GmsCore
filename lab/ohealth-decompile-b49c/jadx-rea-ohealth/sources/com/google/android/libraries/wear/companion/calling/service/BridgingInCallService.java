package com.google.android.libraries.wear.companion.calling.service;

import android.bluetooth.BluetoothDevice;
import android.content.ContentResolver;
import android.content.Intent;
import android.os.Bundle;
import android.telecom.Call;
import android.telecom.CallAudioState;
import android.telecom.InCallService;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.gms.internal.wear_companion.zzbmi;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzcec;
import com.google.android.gms.internal.wear_companion.zzcee;
import com.google.android.gms.internal.wear_companion.zzcej;
import com.google.android.gms.internal.wear_companion.zzcgg;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzgcu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0002UX\u0018\u00002\u00020\u0001:\u0002vwB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010Q\u001a\u00020R*\u00020=H\u0082@¢\u0006\u0002\u0010SJ\b\u0010Z\u001a\u00020RH\u0016J\"\u0010[\u001a\u00020\\2\b\u0010]\u001a\u0004\u0018\u00010^2\u0006\u0010_\u001a\u00020\\2\u0006\u0010`\u001a\u00020\\H\u0016J\u0010\u0010a\u001a\u00020R2\u0006\u0010b\u001a\u00020<H\u0016J\u0010\u0010c\u001a\u00020R2\u0006\u0010b\u001a\u00020<H\u0016J\b\u0010d\u001a\u00020RH\u0016J\u0010\u0010e\u001a\u00020J2\u0006\u0010b\u001a\u00020fH\u0002J\u0010\u0010g\u001a\u00020R2\u0006\u0010h\u001a\u00020JH\u0016J\b\u0010i\u001a\u00020RH\u0016J\u0010\u0010j\u001a\u00020R2\u0006\u0010k\u001a\u00020lH\u0016J\u0018\u0010m\u001a\u00020R2\u0006\u0010n\u001a\u00020o2\u0006\u0010b\u001a\u00020<H\u0002J\b\u0010p\u001a\u00020RH\u0002J\u0012\u0010q\u001a\u0004\u0018\u00010C2\u0006\u0010r\u001a\u00020sH\u0002J\u001a\u0010t\u001a\u00020s2\u0006\u0010u\u001a\u00020s2\b\u0010]\u001a\u0004\u0018\u00010^H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00104\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010:\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020=0;8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b>\u0010\u0003\u001a\u0004\b?\u0010@R*\u0010A\u001a\b\u0012\u0004\u0012\u00020C0B8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bD\u0010\u0003\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u000e\u0010I\u001a\u00020JX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010K\u001a\u00020J8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bL\u0010\u0003\u001a\u0004\bK\u0010M\"\u0004\bN\u0010OR\u000e\u0010P\u001a\u00020JX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010T\u001a\u00020UX\u0082\u0004¢\u0006\u0004\n\u0002\u0010VR\u0010\u0010W\u001a\u00020XX\u0082\u0004¢\u0006\u0004\n\u0002\u0010Y¨\u0006x"}, d2 = {"Lcom/google/android/libraries/wear/companion/calling/service/BridgingInCallService;", "Landroid/telecom/InCallService;", "<init>", "()V", "appsModel", "Lcom/google/android/libraries/wear/companion/settings/notifications/internal/AppsModel;", "getAppsModel", "()Lcom/google/android/libraries/wear/companion/settings/notifications/internal/AppsModel;", "setAppsModel", "(Lcom/google/android/libraries/wear/companion/settings/notifications/internal/AppsModel;)V", "callClient", "Lcom/google/android/libraries/wear/companion/calling/CallClient;", "getCallClient", "()Lcom/google/android/libraries/wear/companion/calling/CallClient;", "setCallClient", "(Lcom/google/android/libraries/wear/companion/calling/CallClient;)V", "callWrapperFactory", "Lcom/google/android/libraries/wear/companion/calling/service/CallWrapperFactory;", "getCallWrapperFactory", "()Lcom/google/android/libraries/wear/companion/calling/service/CallWrapperFactory;", "setCallWrapperFactory", "(Lcom/google/android/libraries/wear/companion/calling/service/CallWrapperFactory;)V", "callBridgingConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;", "getCallBridgingConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;", "setCallBridgingConfiguration", "(Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;)V", "queryContentResolver", "Landroid/content/ContentResolver;", "getQueryContentResolver", "()Landroid/content/ContentResolver;", "setQueryContentResolver", "(Landroid/content/ContentResolver;)V", "contactLookUpQuery", "Lcom/google/android/libraries/wear/companion/calling/ContactLookUpQuery;", "getContactLookUpQuery", "()Lcom/google/android/libraries/wear/companion/calling/ContactLookUpQuery;", "setContactLookUpQuery", "(Lcom/google/android/libraries/wear/companion/calling/ContactLookUpQuery;)V", "mainCoroutineDispatcher", "Lcom/google/android/libraries/wear/common/coroutine/MainCoroutineDispatcher;", "getMainCoroutineDispatcher", "()Lcom/google/android/libraries/wear/common/coroutine/MainCoroutineDispatcher;", "setMainCoroutineDispatcher", "(Lcom/google/android/libraries/wear/common/coroutine/MainCoroutineDispatcher;)V", "settingManager", "Lcom/google/android/libraries/wear/protogen/manager/SettingManager;", "getSettingManager", "()Lcom/google/android/libraries/wear/protogen/manager/SettingManager;", "setSettingManager", "(Lcom/google/android/libraries/wear/protogen/manager/SettingManager;)V", "trackedCallProvider", "Lcom/google/android/libraries/wear/companion/calling/provider/TrackedCallProvider;", "getTrackedCallProvider", "()Lcom/google/android/libraries/wear/companion/calling/provider/TrackedCallProvider;", "setTrackedCallProvider", "(Lcom/google/android/libraries/wear/companion/calling/provider/TrackedCallProvider;)V", "callMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Landroid/telecom/Call;", "Lcom/google/android/libraries/wear/companion/calling/service/TelecomCall;", "getCallMap$annotations", "getCallMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "supportedBluetoothDevices", "", "Landroid/bluetooth/BluetoothDevice;", "getSupportedBluetoothDevices$annotations", "getSupportedBluetoothDevices", "()Ljava/util/List;", "setSupportedBluetoothDevices", "(Ljava/util/List;)V", "isSyncEnabled", "", "isComponentInitialized", "isComponentInitialized$annotations", "()Z", "setComponentInitialized", "(Z)V", "prevIsMutedState", "awaitActiveState", "", "(Lcom/google/android/libraries/wear/companion/calling/service/TelecomCall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callUpdateCallback", "com/google/android/libraries/wear/companion/calling/service/BridgingInCallService$callUpdateCallback$1", "Lcom/google/android/libraries/wear/companion/calling/service/BridgingInCallService$callUpdateCallback$1;", "callSuppressCallback", "com/google/android/libraries/wear/companion/calling/service/BridgingInCallService$callSuppressCallback$1", "Lcom/google/android/libraries/wear/companion/calling/service/BridgingInCallService$callSuppressCallback$1;", "onCreate", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "onCallAdded", NotificationCompat.CATEGORY_CALL, "onCallRemoved", "onDestroy", "ringingSuppressedByDoNotDisturb", "Lcom/google/android/libraries/wear/companion/calling/service/CallWrapper;", "onMuteStateChanged", "isMuted", "onSilenceRinger", "onCallAudioStateChanged", "audioState", "Landroid/telecom/CallAudioState;", "startContactLookupQuery", "result", "Lcom/google/android/libraries/wear/companion/calling/service/BridgingInCallService$Result;", "initSupportedBluetoothDevices", "getSupportedBtDevicesWithWatchMacAddress", "watchMacAddress", "", "getStringIntentExtra", "key", "Result", "ServiceSubcomponent", "java.com.google.android.libraries.wear.companion.calling.service_service"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class BridgingInCallService extends InCallService {
    public zzgcu zza;
    public zzcec zzb;
    public zzl zzc;
    public CallBridgingConfiguration zzd;
    public ContentResolver zze;
    public zzcej zzf;
    public zzbmi zzg;
    public a zzh;
    public zzcgg zzi;
    private boolean zzm;
    private boolean zzn;
    private final ConcurrentHashMap zzj = new ConcurrentHashMap();
    private List zzk = CollectionsKt.emptyList();
    private boolean zzl = true;
    private final zzg zzo = new zzg(this);
    private final zzf zzp = new zzf(this);

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzk(zzo zzoVar, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        zzk zzkVarZzm = zzoVar.zzm();
        zzkVarZzm.zzc(new zze(zzkVarZzm, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzl(zzk zzkVar) {
        Bundle bundleZzm;
        return zzkVar.zza() == 2 && (bundleZzm = zzkVar.zzm()) != null && bundleZzm.getBoolean("android.telecom.extra.IS_SUPPRESSED_BY_DO_NOT_DISTURB");
    }

    private final void zzm() {
        if (getCallAudioState() == null || getCallAudioState().getSupportedBluetoothDevices() == null) {
            String str = zzj.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Failed to fetch supportedBluetoothDevices.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
                return;
            }
            return;
        }
        Collection<BluetoothDevice> supportedBluetoothDevices = getCallAudioState().getSupportedBluetoothDevices();
        Intrinsics.checkNotNullExpressionValue(supportedBluetoothDevices, "getSupportedBluetoothDevices(...)");
        this.zzk = CollectionsKt.toList(supportedBluetoothDevices);
        String str2 = zzj.zza;
        if (Log.isLoggable(str2, 4)) {
            List list = this.zzk;
            new StringBuilder(String.valueOf(list).length() + 33);
            Objects.toString(list);
            Iterator<String> it2 = StringsKt.chunked("Set supportedBluetoothDevices to ".concat(String.valueOf(list)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
    }

    private final String zzn(String str, Intent intent) {
        Bundle extras;
        String string;
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString(str)) == null) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzo(BridgingInCallService bridgingInCallService, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Boolean bool = (Boolean) it.getValue();
        bridgingInCallService.zzl = bool != null ? bool.booleanValue() : true;
        String str = zzj.zza;
        if (Log.isLoggable(str, 4)) {
            boolean z = bridgingInCallService.zzl;
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 37);
            sb.append("Setting updated: call sync enabled = ");
            sb.append(z);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str, it2.next());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // android.telecom.InCallService
    public final void onCallAdded(Call call) {
        String string;
        zzgcu zzgcuVar;
        Intrinsics.checkNotNullParameter(call, "call");
        String str = zzj.zza;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("onCallAdded", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (zzc().getCallBridgingEnabled() && this.zzl) {
            zzk zzkVarZza = zzb().zza(call);
            if (zzl(zzkVarZza)) {
                String str2 = zzj.zza;
                if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Call is suppressed by Do Not Disturb", 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.d(str2, it2.next());
                    }
                }
                zzkVarZza.zzc(this.zzp);
                return;
            }
            zzb zzbVar = new zzb(null, null);
            zzbVar.zzb(zzd().zzb());
            Bundle bundleZzm = zzkVarZza.zzm();
            if (bundleZzm == null || (string = bundleZzm.getString("com.android.companion.datatransfer.contextsync.extra.CALL_ID")) == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            String str3 = string;
            String str4 = zzj.zza;
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                Iterator<String> it3 = StringsKt.chunked("onCallAdded, Synthetic id: ".concat(String.valueOf(str3)), 4064 - str4.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(str4, it3.next());
                }
            }
            zzgcu zzgcuVar2 = this.zza;
            if (zzgcuVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appsModel");
                zzgcuVar = null;
            } else {
                zzgcuVar = zzgcuVar2;
            }
            zzo zzoVar = new zzo(true, zzbVar, zzkVarZza, zzgcuVar, this, zze().zza(), str3);
            zzoVar.zzp(str3);
            this.zzj.put(call, zzoVar);
            zza().zza(zzoVar);
            zzoVar.zzo();
            zzkVarZza.zzc(this.zzo);
            zzcee zzceeVarZza = zzbVar.zza();
            if (zzceeVarZza == null || !zzceeVarZza.zza()) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zze().zza()), null, null, new zzi(this, call, zzbVar, null), 3, null);
        }
    }

    @Override // android.telecom.InCallService
    public final void onCallAudioStateChanged(CallAudioState audioState) {
        Intrinsics.checkNotNullParameter(audioState, "audioState");
        if (this.zzn != audioState.isMuted() && zzc().getCallBridgingEnabled() && this.zzl) {
            String str = zzj.zza;
            if (Log.isLoggable(str, 4)) {
                boolean zIsMuted = audioState.isMuted();
                StringBuilder sb = new StringBuilder(String.valueOf(zIsMuted).length() + 44);
                sb.append("Call audio state has been changed, isMuted: ");
                sb.append(zIsMuted);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zza().zzg(audioState.isMuted());
            this.zzn = audioState.isMuted();
            String str2 = zzj.zza;
            if (Log.isLoggable(str2, 4)) {
                Collection<BluetoothDevice> supportedBluetoothDevices = audioState.getSupportedBluetoothDevices();
                new StringBuilder(String.valueOf(supportedBluetoothDevices).length() + 50);
                Objects.toString(supportedBluetoothDevices);
                Iterator<String> it2 = StringsKt.chunked("Supported bluetooth devices have been changed to: ".concat(String.valueOf(supportedBluetoothDevices)), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            Collection<BluetoothDevice> supportedBluetoothDevices2 = audioState.getSupportedBluetoothDevices();
            Intrinsics.checkNotNullExpressionValue(supportedBluetoothDevices2, "getSupportedBluetoothDevices(...)");
            this.zzk = CollectionsKt.toList(supportedBluetoothDevices2);
        }
    }

    @Override // android.telecom.InCallService
    public final void onCallRemoved(Call call) {
        zzo zzoVar;
        Intrinsics.checkNotNullParameter(call, "call");
        String str = zzj.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("onCallRemoved", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (zzc().getCallBridgingEnabled() && (zzoVar = (zzo) this.zzj.remove(call)) != null) {
            zzk zzkVarZza = zzb().zza(call);
            zzkVarZza.zzd(this.zzo);
            zzoVar.zzn(zzkVarZza);
            zzoVar.zzk(false);
            zzoVar.zzs();
            zza().zzb(zzoVar);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        zzdss zzdssVar;
        super.onCreate();
        try {
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(BridgingInCallService.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(this);
            this.zzm = true;
            if (zzc().getCallBridgingEnabled()) {
                a aVar = this.zzh;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingManager");
                    aVar = null;
                }
                SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
                Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
                aVar.zzc(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.calling.service.zza
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj) {
                        return BridgingInCallService.zzo(this.zza, (SettingResult) obj);
                    }
                });
                if (this.zzl) {
                    zza().zze();
                }
            }
        } catch (IllegalArgumentException e) {
            String str = zzj.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to inject BridgingInCallService", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        zza().zze();
        super.onDestroy();
    }

    @Override // android.telecom.InCallService
    public final void onMuteStateChanged(boolean isMuted) {
        if (zzc().getCallBridgingEnabled() && this.zzl) {
            String str = zzj.zza;
            if (Log.isLoggable(str, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(isMuted).length() + 44);
                sb.append("Call audio state has been changed, isMuted: ");
                sb.append(isMuted);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zza().zzg(isMuted);
        }
    }

    @Override // android.telecom.InCallService
    public final void onSilenceRinger() {
        if (zzc().getCallBridgingEnabled() && this.zzl) {
            Collection<zzo> collectionValues = this.zzj.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            boolean z = false;
            for (zzo zzoVar : collectionValues) {
                if (!zzoVar.zzq()) {
                    zzoVar.zzr();
                    z = true;
                }
            }
            if (z) {
                String str = zzj.zza;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("Local ringer silenced, start silencing the remote ringer", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
                zza().zzh();
                return;
            }
            String str2 = zzj.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Remote calls' ringer is already silenced", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int flags, int startId) {
        Object next;
        if (!this.zzm) {
            String str = zzj.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Service wasn't initialized. Stopping service.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            stopSelf();
        }
        if (StringsKt.equals$default(intent != null ? intent.getAction() : null, "change_audio_route_to_watch", false, 2, null)) {
            String str2 = zzj.zza;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Got endpoint change request to Watch", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
            zzm();
            String strZzn = zzn("watch_mac_address", intent);
            String strZzn2 = zzn("call_id", intent);
            Iterator it3 = this.zzk.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                if (Intrinsics.areEqual(((BluetoothDevice) next).getAddress(), strZzn)) {
                    break;
                }
            }
            BluetoothDevice bluetoothDevice = (BluetoothDevice) next;
            if (bluetoothDevice != null) {
                String str3 = zzj.zza;
                if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                    Iterator<String> it4 = StringsKt.chunked("Request bluetooth audio change to the watch with mac address", 4064 - str3.length()).iterator();
                    while (it4.hasNext()) {
                        Log.d(str3, it4.next());
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zze().zza()), null, null, new zzh(this, strZzn2, bluetoothDevice, null), 3, null);
            } else {
                String str4 = zzj.zza;
                if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                    Iterator<String> it5 = StringsKt.chunked("Not able to find watchMacAddress from supportedBluetoothDevice list", 4064 - str4.length()).iterator();
                    while (it5.hasNext()) {
                        Log.d(str4, it5.next());
                    }
                }
            }
        }
        return super.onStartCommand(intent, flags, startId);
    }

    public final zzcec zza() {
        zzcec zzcecVar = this.zzb;
        if (zzcecVar != null) {
            return zzcecVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("callClient");
        return null;
    }

    public final zzl zzb() {
        zzl zzlVar = this.zzc;
        if (zzlVar != null) {
            return zzlVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("callWrapperFactory");
        return null;
    }

    public final CallBridgingConfiguration zzc() {
        CallBridgingConfiguration callBridgingConfiguration = this.zzd;
        if (callBridgingConfiguration != null) {
            return callBridgingConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("callBridgingConfiguration");
        return null;
    }

    public final zzcej zzd() {
        zzcej zzcejVar = this.zzf;
        if (zzcejVar != null) {
            return zzcejVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactLookUpQuery");
        return null;
    }

    public final zzbmi zze() {
        zzbmi zzbmiVar = this.zzg;
        if (zzbmiVar != null) {
            return zzbmiVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
        return null;
    }

    public final zzcgg zzf() {
        zzcgg zzcggVar = this.zzi;
        if (zzcggVar != null) {
            return zzcggVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("trackedCallProvider");
        return null;
    }

    /* renamed from: zzg, reason: from getter */
    public final ConcurrentHashMap getZzj() {
        return this.zzj;
    }
}
