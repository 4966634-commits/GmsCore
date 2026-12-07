package com.google.android.libraries.wear.companion.incomingcall.listener;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbhy;
import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.android.gms.internal.wear_companion.zzbkz;
import com.google.android.gms.internal.wear_companion.zzbmi;
import com.google.android.gms.internal.wear_companion.zzdsr;
import com.google.android.gms.internal.wear_companion.zzfs;
import com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes4.dex */
public final class zzp implements zzdsr {
    private final zzbib zza;
    private final zzbkz zzb;
    private final CallBridgingConfiguration zzc;
    private final zzl zzd;
    private final zzg zze;
    private final zzd zzf;
    private final zzi zzg;
    private final zzbmi zzh;
    private final zzbhy zzi;

    public zzp(zzbib capabilityManager, zzbkz messageClientReceiver, CallBridgingConfiguration callBridgingConfiguration, zzl incomingCallMessageListener, zzg callControlMessageListener, zzd callActionRequestListener, zzi callRejectRequestListener, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(incomingCallMessageListener, "incomingCallMessageListener");
        Intrinsics.checkNotNullParameter(callControlMessageListener, "callControlMessageListener");
        Intrinsics.checkNotNullParameter(callActionRequestListener, "callActionRequestListener");
        Intrinsics.checkNotNullParameter(callRejectRequestListener, "callRejectRequestListener");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = capabilityManager;
        this.zzb = messageClientReceiver;
        this.zzc = callBridgingConfiguration;
        this.zzd = incomingCallMessageListener;
        this.zze = callControlMessageListener;
        this.zzf = callActionRequestListener;
        this.zzg = callRejectRequestListener;
        this.zzh = mainCoroutineDispatcher;
        this.zzi = new zzn(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh() {
        String str = zzq.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("registering V1", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zzb;
        zzbkzVar.zza("/incomingcall", this.zzd);
        zzbkzVar.zza("/incomingcall", this.zze);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi() {
        String str = zzq.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("unregistering V1", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zzb;
        zzbkzVar.zzb("/incomingcall", this.zzd);
        zzbkzVar.zzb("/incomingcall", this.zze);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj() {
        String str = zzq.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("registering V2", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zzb;
        String strZza = zzfs.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zza(strZza, this.zzf);
        String strZza2 = zzfs.zzd.zza();
        Intrinsics.checkNotNullExpressionValue(strZza2, "getPath(...)");
        zzbkzVar.zza(strZza2, this.zzg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzk() {
        String str = zzq.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("unregistering V2", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zzb;
        String strZza = zzfs.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zzb(strZza, this.zzf);
        String strZza2 = zzfs.zzd.zza();
        Intrinsics.checkNotNullExpressionValue(strZza2, "getPath(...)");
        zzbkzVar.zzb(strZza2, this.zzg);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        CallBridgingConfiguration callBridgingConfiguration = this.zzc;
        if (callBridgingConfiguration.getCallBridgingEnabled()) {
            String str = zzq.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Registering incoming call listeners", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzbib zzbibVar = this.zza;
            String strZza = zzfs.zzi.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            zzbibVar.zze(strZza, this.zzi);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzh.zza()), null, null, new zzo(this, null), 3, null);
            return;
        }
        String str2 = zzq.zza;
        if (Log.isLoggable(str2, 4)) {
            boolean callBridgingEnabled = callBridgingConfiguration.getCallBridgingEnabled();
            StringBuilder sb = new StringBuilder(String.valueOf(callBridgingEnabled).length() + 38);
            sb.append("early returned, incomingCallsEnabled: ");
            sb.append(callBridgingEnabled);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
    }

    public final zzbhy zzb() {
        return this.zzi;
    }
}
