package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.telecom.Call;
import android.telecom.TelecomManager;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.calling.service.BridgingInCallService;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
public final class zzcet implements zzcek {
    private static final zzcel zza = new zzcel(null);
    private static final String zzk;
    private final Context zzb;
    private final TelecomManager zzc;
    private final zzcgg zzd;
    private final zzcrp zze;
    private final WatchApi zzf;
    private final zzcga zzg;
    private final CompletableJob zzh;
    private final CoroutineScope zzi;
    private Job zzj;

    static {
        String strZzb = zzbne.zzb("CallActionManager");
        zzbni.zzb(strZzb);
        zzk = strZzb;
    }

    public zzcet(Context context, TelecomManager telecomManager, zzcgg trackedCallProvider, CoroutineDispatcher mainCoroutineDispatcher, zzcrp telephonyClient, WatchApi watchApi, zzcga persistentProcessCallDialRequestListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(telecomManager, "telecomManager");
        Intrinsics.checkNotNullParameter(trackedCallProvider, "trackedCallProvider");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(telephonyClient, "telephonyClient");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(persistentProcessCallDialRequestListener, "persistentProcessCallDialRequestListener");
        this.zzb = context;
        this.zzc = telecomManager;
        this.zzd = trackedCallProvider;
        this.zze = telephonyClient;
        this.zzf = watchApi;
        this.zzg = persistentProcessCallDialRequestListener;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.zzh = completableJobSupervisorJob$default;
        this.zzi = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.plus(completableJobSupervisorJob$default));
    }

    private final void zzj(String str) {
        String str2 = zzk;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked("answerCall", 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        if (str == null || str.length() == 0) {
            zzu();
            return;
        }
        Object objZzb = this.zzd.zzb(str);
        if (true == (objZzb instanceof com.google.android.libraries.wear.common.result.zza)) {
            objZzb = null;
        }
        zzced zzcedVar = (zzced) objZzb;
        if (zzcedVar != null) {
            zzcedVar.zzd();
        }
    }

    private final void zzk(String str, String str2) {
        String str3 = zzk;
        if (Log.isLoggable(str3, 4)) {
            Iterator<String> it = StringsKt.chunked("answerFromWatch", 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.i(str3, it.next());
            }
        }
        zzj(str);
        zzp(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzl(String str, String str2) {
        String str3 = zzk;
        if (Log.isLoggable(str3, 4)) {
            Iterator<String> it = StringsKt.chunked("routeAudioToWatch", 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.i(str3, it.next());
            }
        }
        if (str == null) {
            com.google.android.libraries.wear.companion.calling.service.zzo zzoVarZzm = zzm();
            str = zzoVarZzm != null ? zzoVarZzm.zza() : null;
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
            }
        }
        if (str != null && str.length() > 0) {
            zzp(str, str2);
            return;
        }
        if (Log.isLoggable(str3, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Call does not exist, wait until telecom to create a call", 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str3, it2.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzi, null, null, new zzceq(this, str2, null), 3, null);
    }

    private final com.google.android.libraries.wear.companion.calling.service.zzo zzm() {
        Object next;
        List listZza = this.zzd.zza();
        ArrayList<zzced> arrayList = new ArrayList();
        for (Object obj : listZza) {
            if (zzn((zzced) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (zzced zzcedVar : arrayList) {
            Intrinsics.checkNotNull(zzcedVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.calling.service.TelecomCall");
            arrayList2.add((com.google.android.libraries.wear.companion.calling.service.zzo) zzcedVar);
        }
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (zzo((com.google.android.libraries.wear.companion.calling.service.zzo) next)) {
                break;
            }
        }
        return (com.google.android.libraries.wear.companion.calling.service.zzo) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzn(zzced zzcedVar) {
        return zzcedVar.zzb() == zzhg.STATE_CONNECTING || zzcedVar.zzb() == zzhg.STATE_DIALING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzo(com.google.android.libraries.wear.companion.calling.service.zzo zzoVar) {
        Uri handle;
        Call.Details detailsZzb = zzoVar.zzm().zzb();
        String schemeSpecificPart = null;
        if (detailsZzb != null && (handle = detailsZzb.getHandle()) != null) {
            schemeSpecificPart = handle.getSchemeSpecificPart();
        }
        return Intrinsics.areEqual(schemeSpecificPart, this.zzg.zza());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzp(String str, String str2) {
        String str3 = zzk;
        if (Log.isLoggable(str3, 4)) {
            Iterator<String> it = StringsKt.chunked("sendAudioRoutingRequestToWatch", 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.i(str3, it.next());
            }
        }
        Context context = this.zzb;
        Intent intent = new Intent(context, (Class<?>) BridgingInCallService.class);
        intent.setAction("change_audio_route_to_watch");
        intent.putExtra("watch_mac_address", zzw(str2));
        intent.putExtra("call_id", str);
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zzcjn.zza.zza(context, intent));
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it2 = StringsKt.chunked("Failed to start service", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str3, it2.next(), exc);
                }
            }
        }
    }

    private final void zzq(String str) {
        String str2 = zzk;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked("disconnectCall", 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        if (str == null || StringsKt.isBlank(str)) {
            zzc();
            return;
        }
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("found tracked call to disconnect ".concat(str), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        Object objZzb = this.zzd.zzb(str);
        if (true == (objZzb instanceof com.google.android.libraries.wear.common.result.zza)) {
            objZzb = null;
        }
        zzced zzcedVar = (zzced) objZzb;
        if (zzcedVar != null) {
            zzcedVar.zze();
        }
    }

    private final void zzr(String str) {
        String str2 = zzk;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked("silenceRinger", 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        if (str != null && !this.zzd.zzc(str) && Log.isLoggable(str2, 5)) {
            Iterator<String> it2 = StringsKt.chunked("trackedCalls does not contain id: ".concat(str), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str2, it2.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzi, null, null, new zzcer(this, null), 3, null);
    }

    private final void zzs(boolean z, String str) {
        String str2 = zzk;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 6);
            sb.append("mute: ");
            sb.append(z);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        Object objZzb = this.zzd.zzb(str);
        if (true == (objZzb instanceof com.google.android.libraries.wear.common.result.zza)) {
            objZzb = null;
        }
        zzced zzcedVar = (zzced) objZzb;
        if (zzcedVar != null) {
            zzcedVar.zzf(z);
        }
    }

    private final void zzt(boolean z, String str) {
        String str2 = zzk;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 6);
            sb.append("hold: ");
            sb.append(z);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        Object objZzb = this.zzd.zzb(str);
        if (true == (objZzb instanceof com.google.android.libraries.wear.common.result.zza)) {
            objZzb = null;
        }
        zzced zzcedVar = (zzced) objZzb;
        if (zzcedVar != null) {
            zzcedVar.zzg(z);
        }
    }

    @SuppressLint({"MissingPermission"})
    private final void zzu() {
        String str = zzk;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("answerForegroundCall", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (Build.VERSION.SDK_INT < 31) {
            this.zzc.acceptRingingCall();
            Unit unit = Unit.INSTANCE;
            if (Log.isLoggable(str, 4)) {
                new StringBuilder(String.valueOf(unit).length() + 27);
                Objects.toString(unit);
                Iterator<String> it2 = StringsKt.chunked("acceptRingingCall success: ".concat(String.valueOf(unit)), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str, it2.next());
                }
                return;
            }
            return;
        }
        List listZza = this.zzd.zza();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZza) {
            if (((zzced) obj).zzb() == zzhg.STATE_RINGING) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it3 = StringsKt.chunked("More than one tracked ringing call, cannot answer call safely.", 4064 - str.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str, it3.next());
                }
                return;
            }
            return;
        }
        zzced zzcedVar = (zzced) CollectionsKt.firstOrNull((List) arrayList);
        if (zzcedVar != null) {
            zzcedVar.zzd();
            if (Log.isLoggable(str, 4)) {
                String strZza = zzcedVar.zza();
                StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 71);
                sb.append("TelecomManager acceptRingingCall not available, accepted tracked call ");
                sb.append(strZza);
                sb.append(".");
                Iterator<String> it4 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it4.hasNext()) {
                    Log.i(str, it4.next());
                }
            }
        }
    }

    private final void zzv() {
        this.zzd.zzh(true);
        Job job = this.zzj;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzj = BuildersKt__Builders_commonKt.launch$default(this.zzi, null, null, new zzces(this, null), 3, null);
    }

    private final String zzw(String str) {
        Watch watchByPeerId;
        Optional<String> macAddress;
        String str2;
        return (str == null || StringsKt.isBlank(str) || (watchByPeerId = this.zzf.getWatchByPeerId(str)) == null || (macAddress = watchByPeerId.getMacAddress()) == null || (str2 = macAddress.get()) == null) ? "" : str2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcek
    public final void zza(String callId, zzha rejectReason, String str) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(rejectReason, "rejectReason");
        String str2 = zzk;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked("rejectCall", 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        Object objZzb = this.zzd.zzb(callId);
        if (true == (objZzb instanceof com.google.android.libraries.wear.common.result.zza)) {
            objZzb = null;
        }
        zzced zzcedVar = (zzced) objZzb;
        if (zzcedVar != null) {
            zzcedVar.zzi(rejectReason, str);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcek
    public final void zzb(String str, zzfi action, String str2) {
        Intrinsics.checkNotNullParameter(action, "action");
        String str3 = zzk;
        if (Log.isLoggable(str3, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Got call action: ".concat(String.valueOf(action.name())), 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.d(str3, it.next());
            }
        }
        switch (zzcem.zza[action.ordinal()]) {
            case 1:
            case 2:
                zzj(str);
                break;
            case 3:
                zzk(str, str2);
                break;
            case 4:
                zzq(str);
                break;
            case 5:
                zzr(str);
                break;
            case 6:
                zzs(true, str);
                break;
            case 7:
                zzs(false, str);
                break;
            case 8:
                zzt(true, str);
                break;
            case 9:
                zzt(false, str);
                break;
            case 10:
                zzl(str, str2);
                break;
            default:
                if (Log.isLoggable(str3, 5)) {
                    Iterator<String> it2 = StringsKt.chunked("action not supported: ".concat(String.valueOf(action.name())), 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.w(str3, it2.next());
                    }
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcek
    @SuppressLint({"MissingPermission"})
    public final void zzc() {
        String str = zzk;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("endForegroundCall", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (Build.VERSION.SDK_INT < 31) {
            boolean zEndCall = this.zzc.endCall();
            if (!zEndCall) {
                zzv();
            }
            if (Log.isLoggable(str, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(zEndCall).length() + 17);
                sb.append("endCall success: ");
                sb.append(zEndCall);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str, it2.next());
                }
                return;
            }
            return;
        }
        List listZza = this.zzd.zza();
        if (listZza.size() > 1) {
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it3 = StringsKt.chunked("More than one tracked call, cannot end call safely.", 4064 - str.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str, it3.next());
                }
                return;
            }
            return;
        }
        zzced zzcedVar = (zzced) CollectionsKt.firstOrNull(listZza);
        if (zzcedVar == null) {
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it4 = StringsKt.chunked("No tracked call to end, ending the next call.", 4064 - str.length()).iterator();
                while (it4.hasNext()) {
                    Log.w(str, it4.next());
                }
            }
            zzv();
            return;
        }
        zzcedVar.zze();
        if (Log.isLoggable(str, 4)) {
            String strZza = zzcedVar.zza();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZza).length() + 58);
            sb2.append("TelecomManager endCall not available, ended tracked call ");
            sb2.append(strZza);
            sb2.append(".");
            Iterator<String> it5 = StringsKt.chunked(sb2.toString(), 4064 - str.length()).iterator();
            while (it5.hasNext()) {
                Log.i(str, it5.next());
            }
        }
    }
}
