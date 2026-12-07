package com.google.android.gms.internal.wear_companion;

import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.google.android.gms.wearable.CapabilityClient;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzduw implements zzdty {
    public static final zzdut zza = new zzdut(null);
    private static final String zzo;
    private final zzdwk zzb;
    private final zzdvn zzc;
    private final CoroutineDispatcher zzd;
    private final zzebb zze;
    private final zzdxb zzf;
    private final zzjsg zzg;
    private final zzekj zzh;
    private final CapabilityClient zzi;
    private final CoroutineScope zzj;
    private final CoroutineScope zzk;
    private final zzeke zzl;
    private final MutableStateFlow zzm;
    private final AtomicBoolean zzn;

    static {
        String strZzb = zzbne.zzb("MediaControlNotifHndlr");
        zzbni.zzb(strZzb);
        zzo = strZzb;
    }

    public zzduw(zzdwk mediaControlProxy, zzdvn mediaControlDataSyncHandler, CoroutineDispatcher mainCoroutineDispatcher, zzebb watchConnectionMonitor, zzdxb mediaMessageListener, zzbhg clock, zzjsg adaptiveBridgingLazy, zzekj mediaNotificationTracker, CapabilityClient capabilityClient) {
        Intrinsics.checkNotNullParameter(mediaControlProxy, "mediaControlProxy");
        Intrinsics.checkNotNullParameter(mediaControlDataSyncHandler, "mediaControlDataSyncHandler");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(watchConnectionMonitor, "watchConnectionMonitor");
        Intrinsics.checkNotNullParameter(mediaMessageListener, "mediaMessageListener");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(adaptiveBridgingLazy, "adaptiveBridgingLazy");
        Intrinsics.checkNotNullParameter(mediaNotificationTracker, "mediaNotificationTracker");
        Intrinsics.checkNotNullParameter(capabilityClient, "capabilityClient");
        this.zzb = mediaControlProxy;
        this.zzc = mediaControlDataSyncHandler;
        this.zzd = mainCoroutineDispatcher;
        this.zze = watchConnectionMonitor;
        this.zzf = mediaMessageListener;
        this.zzg = adaptiveBridgingLazy;
        this.zzh = mediaNotificationTracker;
        this.zzi = capabilityClient;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher);
        this.zzj = CoroutineScope;
        this.zzk = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.zzl = new zzeke(20, clock);
        this.zzm = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.zzn = new AtomicBoolean(false);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new zzdus(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzp() {
        String str = zzo;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Media bridging started.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        CoroutineScope coroutineScope = this.zzk;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzduu(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzduv(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzq() {
        String str = zzo;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Media bridging stopped.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        JobKt__JobKt.cancelChildren$default(this.zzk.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x008c, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x006c, code lost:
    
        r4 = move-exception;
     */
    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("DefaultMediaControlNotificationHandler");
        writer.zzb(writer.zza() + 1);
        try {
            Object value = this.zzm.getValue();
            StringBuilder sb = new StringBuilder(String.valueOf(value).length() + 27);
            sb.append("Is media bridging enabled: ");
            sb.append(value);
            writer.println(sb.toString());
            this.zzb.zza(writer);
            writer.println("Bridging running history:");
            writer.zzb(writer.zza() + 1);
            this.zzl.zzb(writer);
            writer.zzb(writer.zza() - 1);
            if (this.zzn.get()) {
                ((zzebk) this.zzg.zzb()).zza(writer);
            }
        } finally {
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdty
    public final void zzb() {
        String str = zzo;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Media bridging enabled.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzm.setValue(Boolean.TRUE);
        this.zzl.zza("Media bridging enabled.");
        this.zzi.addLocalCapability(zzsi.zzd.zza());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdty
    public final void zzc() {
        String str = zzo;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Media bridging disabled.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzm.setValue(Boolean.FALSE);
        this.zzl.zza("Media bridging disabled.");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdty
    public final void zzd(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        this.zzh.zzb(sbn);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdty
    public final void zze(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        this.zzh.zzc(sbn);
    }
}
