package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageOptions;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes3.dex */
public final class zzcfb implements zzcec {
    public static final zzcew zza = new zzcew(null);
    private final CallBridgingConfiguration zzb;
    private final zzbla zzc;
    private final zzhxi zzd;
    private final zzcgg zze;
    private final CompletableJob zzf;
    private final CoroutineScope zzg;

    public zzcfb(CallBridgingConfiguration callBridgingConfiguration, zzbla messageClientSender, zzhxi watchApi, CoroutineDispatcher mainCoroutineDispatcher, zzcgg trackedCallProvider) {
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(trackedCallProvider, "trackedCallProvider");
        this.zzb = callBridgingConfiguration;
        this.zzc = messageClientSender;
        this.zzd = watchApi;
        this.zze = trackedCallProvider;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.zzf = completableJobSupervisorJob$default;
        this.zzg = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.plus(completableJobSupervisorJob$default));
    }

    private final void zzl(zzced zzcedVar, boolean z) {
        zzfr zzfrVarZzj = zzcedVar.zzj(z);
        String str = zzcfc.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(zzfrVarZzj).length() + 25);
            Objects.toString(zzfrVarZzj);
            Iterator<String> it = StringsKt.chunked("createCallMessage, call: ".concat(String.valueOf(zzfrVarZzj)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (!zzcedVar.zzc() || zzcedVar.zzb() == zzhg.STATE_DISCONNECTED) {
            byte[] bArrZzah = zzfrVarZzj.zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            String strZza = zzfs.zzb.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzm(bArrZzah, strZza);
            return;
        }
        String str2 = zzcfc.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("User has ended call on watch already, stop sending invalid call status. ", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
    }

    private final void zzm(byte[] bArr, String str) {
        BuildersKt__Builders_commonKt.launch$default(this.zzg, null, null, new zzcfa(this, str, bArr, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzn(final String str, final String str2, final byte[] bArr, final int i, int i2) {
        if (i != 3) {
            final int i3 = 3;
            this.zzc.zza(str, str2, bArr, new MessageOptions(1)).subscribe(new Function1(str, str2, bArr, i, i3) { // from class: com.google.android.gms.internal.wear_companion.zzcev
                private final /* synthetic */ String zzb;
                private final /* synthetic */ String zzc;
                private final /* synthetic */ byte[] zzd;
                private final /* synthetic */ int zze;

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzcfb.zzo(this.zza, this.zzb, this.zzc, this.zzd, this.zze, 3, (SuccessOrFailure) obj);
                }
            });
            return;
        }
        String str3 = zzcfc.zza;
        if (Log.isLoggable(str3, 5)) {
            Iterator<String> it = StringsKt.chunked("Failed to send message after 3 retries.", 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.w(str3, it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzo(zzcfb zzcfbVar, String str, String str2, byte[] bArr, int i, int i2, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccess()) {
            String str3 = zzcfc.zza;
            if (Log.isLoggable(str3, 4)) {
                int i3 = i + 1;
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 42);
                sb.append("Successfully sent message after ");
                sb.append(i3);
                sb.append(" attempts.");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
            }
        } else {
            zzcfbVar.zzn(str, str2, bArr, i + 1, 3);
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcec
    public final void zza(zzced call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.zzb.getCallBridgingEnabled()) {
            zzcgg zzcggVar = this.zze;
            zzcggVar.zzd(call);
            zzl(call, true);
            if ((call.zzb() == zzhg.STATE_CONNECTING || call.zzb() == zzhg.STATE_DIALING) && zzcggVar.zzi(false)) {
                String str = zzcfc.zza;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("disconnect the call immediately after added, user has ended it on watch side", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
                call.zze();
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcec
    public final void zzb(zzced call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (Result.m4803isSuccessimpl(this.zze.zzf(call.zza()))) {
            zzl(call, false);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcec
    public final void zzc(zzced call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.zze.zze(call).isSuccess()) {
            zzl(call, false);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcec
    public final void zzd() {
        String str = zzcfc.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("sendCallStateToWatch", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        String strZza = zzfs.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzm(new byte[0], strZza);
        Iterator it2 = this.zze.zza().iterator();
        while (it2.hasNext()) {
            zzl((zzced) it2.next(), true);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcec
    public final void zze() {
        String str = zzcfc.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("resetCallState", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        String strZza = zzfs.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzm(new byte[0], strZza);
        this.zze.zzg();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcec
    public final void zzf(String callId, char c) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        String str = zzcfc.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("sendDtmf", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (StringsKt.indexOf$default((CharSequence) "0123456789ABCD*#", c, 0, false, 6, (Object) null) != -1) {
            Object objZzb = this.zze.zzb(callId);
            if (true == (objZzb instanceof com.google.android.libraries.wear.common.result.zza)) {
                objZzb = null;
            }
            zzced zzcedVar = (zzced) objZzb;
            if (zzcedVar != null) {
                zzcedVar.zzh(c);
                return;
            }
            return;
        }
        String str2 = zzcfc.zza;
        if (Log.isLoggable(str2, 5)) {
            StringBuilder sb = new StringBuilder(String.valueOf(c).length() + 29);
            sb.append("sendDtmf with invalid code: ");
            sb.append(c);
            sb.append(".");
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str2, it2.next());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcec
    public final void zzg(boolean z) {
        zzfu zzfuVarZza = zzfv.zza();
        zzfuVarZza.zza(z);
        zzjjo zzjjoVarZzR = zzfuVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzfv zzfvVar = (zzfv) zzjjoVarZzR;
        String str = zzcfc.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(zzfvVar).length() + 37);
            Objects.toString(zzfvVar);
            Iterator<String> it = StringsKt.chunked("createAudioStateMessage, audioState: ".concat(String.valueOf(zzfvVar)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        byte[] bArrZzah = zzfvVar.zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        String strZza = zzfs.zzg.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzm(bArrZzah, strZza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcec
    public final void zzh() {
        String str = zzcfc.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("createSilenceRingerMessage", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        String strZza = zzfs.zzh.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzm(new byte[0], strZza);
    }
}
