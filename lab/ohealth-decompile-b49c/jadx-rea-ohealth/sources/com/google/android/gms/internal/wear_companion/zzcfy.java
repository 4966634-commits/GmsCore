package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import android.util.Log;
import com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzcfy implements zzdsr {
    private final zzbib zza;
    private final zzbkz zzb;
    private final CallBridgingConfiguration zzc;
    private final zzcfn zzd;
    private final zzcfp zze;
    private final zzcfs zzf;
    private final zzbmi zzg;
    private final zzcec zzh;
    private final zzcga zzi;
    private final zzbhy zzj;

    public zzcfy(zzbib capabilityManager, zzbkz messageClientReceiver, CallBridgingConfiguration callBridgingConfiguration, zzcfn callActionRequestListener, zzcfp callDtmfRequestListener, zzcfs callRejectRequestListener, zzbmi mainCoroutineDispatcher, zzcec callClient, zzcga persistentProcessCallDialRequestListener) {
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(callActionRequestListener, "callActionRequestListener");
        Intrinsics.checkNotNullParameter(callDtmfRequestListener, "callDtmfRequestListener");
        Intrinsics.checkNotNullParameter(callRejectRequestListener, "callRejectRequestListener");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(callClient, "callClient");
        Intrinsics.checkNotNullParameter(persistentProcessCallDialRequestListener, "persistentProcessCallDialRequestListener");
        this.zza = capabilityManager;
        this.zzb = messageClientReceiver;
        this.zzc = callBridgingConfiguration;
        this.zzd = callActionRequestListener;
        this.zze = callDtmfRequestListener;
        this.zzf = callRejectRequestListener;
        this.zzg = mainCoroutineDispatcher;
        this.zzh = callClient;
        this.zzi = persistentProcessCallDialRequestListener;
        this.zzj = new zzcfu(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzf() {
        String str = zzcfz.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("registering V2", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zzb;
        String strZza = zzfs.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zza(strZza, this.zzd);
        String strZza2 = zzfs.zzd.zza();
        Intrinsics.checkNotNullExpressionValue(strZza2, "getPath(...)");
        zzbkzVar.zza(strZza2, this.zzf);
        String strZza3 = zzfs.zzf.zza();
        Intrinsics.checkNotNullExpressionValue(strZza3, "getPath(...)");
        zzbkzVar.zza(strZza3, this.zze);
        String strZza4 = zzfs.zze.zza();
        Intrinsics.checkNotNullExpressionValue(strZza4, "getPath(...)");
        zzbkzVar.zza(strZza4, this.zzi);
        this.zzh.zzd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg() {
        String str = zzcfz.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("unregistering V2", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zzb;
        String strZza = zzfs.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zzb(strZza, this.zzd);
        String strZza2 = zzfs.zzd.zza();
        Intrinsics.checkNotNullExpressionValue(strZza2, "getPath(...)");
        zzbkzVar.zzb(strZza2, this.zzf);
        String strZza3 = zzfs.zzf.zza();
        Intrinsics.checkNotNullExpressionValue(strZza3, "getPath(...)");
        zzbkzVar.zzb(strZza3, this.zze);
        String strZza4 = zzfs.zze.zza();
        Intrinsics.checkNotNullExpressionValue(strZza4, "getPath(...)");
        zzbkzVar.zzb(strZza4, this.zzi);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        CallBridgingConfiguration callBridgingConfiguration = this.zzc;
        if (!callBridgingConfiguration.getCallBridgingEnabled() || Build.VERSION.SDK_INT < 31) {
            String str = zzcfz.zza;
            if (Log.isLoggable(str, 4)) {
                boolean callBridgingEnabled = callBridgingConfiguration.getCallBridgingEnabled();
                StringBuilder sb = new StringBuilder(String.valueOf(callBridgingEnabled).length() + 38);
                sb.append("early returned, incomingCallsEnabled: ");
                sb.append(callBridgingEnabled);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzcfz.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Adding full call control capability.", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        zzbmi zzbmiVar = this.zzg;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmiVar.zza()), null, null, new zzcfw(this, null), 3, null);
        String str3 = zzcfz.zza;
        if (Log.isLoggable(str3, 4)) {
            Iterator<String> it3 = StringsKt.chunked("Registering incoming call listeners", 4064 - str3.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str3, it3.next());
            }
        }
        zzbib zzbibVar = this.zza;
        String strZza = zzfs.zzi.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
        zzbibVar.zze(strZza, this.zzj);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmiVar.zza()), null, null, new zzcfx(this, null), 3, null);
    }

    public final zzbhy zzb() {
        return this.zzj;
    }
}
