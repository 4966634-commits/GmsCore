package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfod implements zzdsr {
    private final zzbib zza;
    private final zzbkz zzb;
    private final CallBridgingConfiguration zzc;
    private final zzfnv zzd;
    private final zzfny zze;
    private final a zzf;
    private final zzbmi zzg;
    private Boolean zzh;
    private Boolean zzi;
    private final zzfob zzj;

    public zzfod(zzbib capabilityManager, zzbkz messageClientReceiver, CallBridgingConfiguration callBridgingConfiguration, zzfnv appProcessCallDialRequestListener, zzfny outgoingCallMessageListener, a settingManager, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(appProcessCallDialRequestListener, "appProcessCallDialRequestListener");
        Intrinsics.checkNotNullParameter(outgoingCallMessageListener, "outgoingCallMessageListener");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = capabilityManager;
        this.zzb = messageClientReceiver;
        this.zzc = callBridgingConfiguration;
        this.zzd = appProcessCallDialRequestListener;
        this.zze = outgoingCallMessageListener;
        this.zzf = settingManager;
        this.zzg = mainCoroutineDispatcher;
        this.zzj = new zzfob(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh() {
        Boolean bool = this.zzh;
        Boolean bool2 = this.zzi;
        String str = zzfoe.zza;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(bool).length() + 64 + String.valueOf(bool2).length());
            sb.append("onSettingAndCapabilityChange, isCallSyncEnabled: ");
            sb.append(bool);
            sb.append(", v2Supported: ");
            sb.append(bool2);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (bool == null || bool2 == null) {
            String str2 = zzfoe.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Input not ready", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
                return;
            }
            return;
        }
        boolean z = false;
        if (bool.booleanValue() && bool2.booleanValue()) {
            z = true;
        }
        if (!bool.booleanValue() || bool2.booleanValue()) {
            zzk();
        } else {
            zzl();
        }
        if (z) {
            zzj();
        } else {
            zzi();
        }
    }

    private final void zzi() {
        String str = zzfoe.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("unregistering V2", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zzb;
        String strZza = zzfs.zze.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zzb(strZza, this.zzd);
    }

    private final void zzj() {
        String str = zzfoe.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("registering V2", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zzb;
        String strZza = zzfs.zze.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zza(strZza, this.zzd);
    }

    private final void zzk() {
        String str = zzfoe.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("unregistering V1", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzb.zzb("/phone", this.zze);
    }

    private final void zzl() {
        String str = zzfoe.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("registering V1", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzb.zza("/phone", this.zze);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit zzm(zzfod zzfodVar, SettingResult it) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isAbsent() || it.getIsError()) {
            Boolean bool = (Boolean) it.getValue();
            zBooleanValue = bool != null ? bool.booleanValue() : false;
        } else {
            SharedSetting<Boolean> sharedSetting = SyncApi.SETTING_CALL_SYNC;
            if (sharedSetting.getFallbackValue() != null) {
                String str = zzfoe.zza;
                if (Log.isLoggable(str, 4)) {
                    Boolean fallbackValue = sharedSetting.getFallbackValue();
                    new StringBuilder(String.valueOf(fallbackValue).length() + 39);
                    Objects.toString(fallbackValue);
                    Iterator<String> it2 = StringsKt.chunked("Setting SETTING_CALL_SYNC to fallback: ".concat(String.valueOf(fallbackValue)), 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str, it2.next());
                    }
                }
                a aVar = zzfodVar.zzf;
                SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
                Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
                aVar.zza(SETTING_CALL_SYNC, SETTING_CALL_SYNC.getFallbackValue());
                Boolean fallbackValue2 = SETTING_CALL_SYNC.getFallbackValue();
                Intrinsics.checkNotNull(fallbackValue2);
                zBooleanValue = fallbackValue2.booleanValue();
            }
        }
        if (!Intrinsics.areEqual(zzfodVar.zzh, Boolean.valueOf(zBooleanValue))) {
            String str2 = zzfoe.zza;
            if (Log.isLoggable(str2, 4)) {
                Boolean bool2 = zzfodVar.zzh;
                StringBuilder sb = new StringBuilder(String.valueOf(bool2).length() + 29 + String.valueOf(zBooleanValue).length());
                sb.append("Setting changed, old: ");
                sb.append(bool2);
                sb.append(", new: ");
                sb.append(zBooleanValue);
                Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str2, it3.next());
                }
            }
            zzfodVar.zzh = Boolean.valueOf(zBooleanValue);
            zzfodVar.zzh();
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        CallBridgingConfiguration callBridgingConfiguration = this.zzc;
        if (callBridgingConfiguration.getCallBridgingEnabled()) {
            a aVar = this.zzf;
            SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
            Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
            aVar.zzc(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfoa
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzfod.zzm(this.zza, (SettingResult) obj);
                }
            });
            zzbib zzbibVar = this.zza;
            String strZza = zzfs.zzi.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            zzbibVar.zze(strZza, this.zzj);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzg.zza()), null, null, new zzfoc(this, null), 3, null);
            return;
        }
        String str = zzfoe.zza;
        if (Log.isLoggable(str, 4)) {
            boolean callBridgingEnabled = callBridgingConfiguration.getCallBridgingEnabled();
            StringBuilder sb = new StringBuilder(String.valueOf(callBridgingEnabled).length() + 38);
            sb.append("early returned, outgoingCallsEnabled: ");
            sb.append(callBridgingEnabled);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
    }
}
