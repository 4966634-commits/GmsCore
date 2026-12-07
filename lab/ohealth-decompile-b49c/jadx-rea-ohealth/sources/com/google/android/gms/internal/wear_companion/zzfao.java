package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.notification.handler.ExtraNotificationData;
import com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingHandler;
import com.google.common.base.Optional;
import com.oplus.aiunit.vision.axa;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzfao implements zzept {
    public static final zzfai zza = new zzfai(null);
    private static final String zzg;
    private final CoroutineDispatcher zzb;
    private final axa zzc;
    private final zzetg zzd;
    private final MutableStateFlow zze;
    private final ValueStream zzf;

    static {
        String strZzb = zzbne.zzb("NotificationOffloading");
        zzbni.zzb(strZzb);
        zzg = strZzb;
    }

    public zzfao(CoroutineDispatcher dispatcher, axa backgroundExecutor, zzetg communicator) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.zzb = dispatcher;
        this.zzc = backgroundExecutor;
        this.zzd = communicator;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.zze = MutableStateFlow;
        this.zzf = zzcjo.zzc(new zzfan(MutableStateFlow), SharingStarted.INSTANCE.getEagerly(), dispatcher);
    }

    public static /* synthetic */ void zzd(zzfao zzfaoVar, NotificationOffloadingHandler notificationOffloadingHandler, zzbpe zzbpeVar) {
        MutableStateFlow mutableStateFlow = zzfaoVar.zze;
        NotificationOffloadingHandler notificationOffloadingHandler2 = (NotificationOffloadingHandler) mutableStateFlow.getValue();
        mutableStateFlow.setValue(notificationOffloadingHandler);
        zzbpeVar.zzb(zzioz.zza(notificationOffloadingHandler2));
    }

    private final SingleValueStream zze(final NotificationOffloadingHandler notificationOffloadingHandler) {
        final zzbpe zzbpeVar = new zzbpe(null);
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzfaj
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfao.zzd(this.zza, notificationOffloadingHandler, zzbpeVar);
            }
        });
        return zzbpeVar.zzc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzf(zzfao zzfaoVar, zzbpe zzbpeVar) {
        if (zzfaoVar.zze.getValue() != null) {
            zzbpeVar.zzb(zzfaoVar.zzd.zzg());
            return;
        }
        String str = zzg;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Can't refresh notifications: offloading is disabled.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        zzbpeVar.zzb(SuccessOrFailure.FAILURE);
    }

    @Override // com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingModel
    public final SingleValueStream<Optional<NotificationOffloadingHandler>> attachHandler(NotificationOffloadingHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return zze(handler);
    }

    @Override // com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingModel
    public final SingleValueStream<Optional<NotificationOffloadingHandler>> detachHandler() {
        return zze(null);
    }

    @Override // com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingModel
    public final ValueStream<Boolean> isOffloading() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingModel
    public final SingleValueStream<SuccessOrFailure> refreshActiveNotifications() {
        final zzbpe zzbpeVar = new zzbpe(null);
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzfak
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfao.zzf(this.zza, zzbpeVar);
            }
        });
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    @WorkerThread
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("NotificationOffloadingModel");
        writer.zzb(writer.zza() + 1);
        try {
            Object currentValue = this.zzf.getCurrentValue();
            StringBuilder sb = new StringBuilder(String.valueOf(currentValue).length() + 14);
            sb.append("isOffloading: ");
            sb.append(currentValue);
            writer.println(sb.toString());
            Object value = this.zze.getValue();
            StringBuilder sb2 = new StringBuilder(String.valueOf(value).length() + 9);
            sb2.append("handler: ");
            sb2.append(value);
            writer.println(sb2.toString());
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzepm
    public final void zzb(zzfbl notification, boolean z, ExtraNotificationData extraNotificationData) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        String str = zzg;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            int id = notification.getId();
            StringBuilder sb = new StringBuilder(String.valueOf(id).length() + 34);
            sb.append("Offloading ParsedNotification(id=");
            sb.append(id);
            sb.append(")");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        NotificationOffloadingHandler notificationOffloadingHandler = (NotificationOffloadingHandler) this.zze.getValue();
        if (notificationOffloadingHandler != null) {
            notificationOffloadingHandler.onNotificationParsed(notification);
        } else if (Log.isLoggable(str, 5)) {
            Iterator<String> it2 = StringsKt.chunked("Offloading failed: Hander is null.", 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str, it2.next());
            }
        }
    }
}
