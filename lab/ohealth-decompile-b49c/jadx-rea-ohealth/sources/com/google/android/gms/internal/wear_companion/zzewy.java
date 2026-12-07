package com.google.android.gms.internal.wear_companion;

import android.app.ActivityOptions;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.RemoteInput;
import com.google.android.clockwork.api.common.settings.NotificationSettingsApi;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
public final class zzewy implements MessageClient.OnMessageReceivedListener, com.google.android.libraries.wear.companion.notification.handler.zza, com.google.android.libraries.wear.companion.notification.handler.zzb {
    public static final zzewx zza = new zzewx(null);
    private static final String zzl;
    private static final int zzm;
    private static final long zzn;
    private final zzetg zzb;
    private final zzesr zzc;
    private final zzbkz zzd;
    private final zzbla zze;
    private final Context zzf;
    private final zzbmi zzg;
    private final zzbgf zzh;
    private boolean zzi;
    private Job zzj;
    private final StateFlow zzk;

    static {
        String strZzb = zzbne.zzb("NotifActionHandler");
        zzbni.zzb(strZzb);
        zzl = strZzb;
        zzm = 3;
        Duration.Companion companion = Duration.INSTANCE;
        zzn = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
    }

    public zzewy(zzetg communicator, zzesr notificationActionCache, zzbkz messageClientReceiver, zzbla messageClientSender, Context context, zzbmi mainCoroutineDispatcher, a settingManager, zzbgf notificationDebugLogger) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(notificationActionCache, "notificationActionCache");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(notificationDebugLogger, "notificationDebugLogger");
        this.zzb = communicator;
        this.zzc = notificationActionCache;
        this.zzd = messageClientReceiver;
        this.zze = messageClientSender;
        this.zzf = context;
        this.zzg = mainCoroutineDispatcher;
        this.zzh = notificationDebugLogger;
        SharedSetting<Boolean> SETTING_VIBRATE_ON_ACTION = NotificationSettingsApi.SETTING_VIBRATE_ON_ACTION;
        Intrinsics.checkNotNullExpressionValue(SETTING_VIBRATE_ON_ACTION, "SETTING_VIBRATE_ON_ACTION");
        this.zzk = zzfsc.zza(settingManager, SETTING_VIBRATE_ON_ACTION).zza(Boolean.TRUE).zza(CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza()), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null));
    }

    private final boolean zzf(String str, Bundle bundle) {
        if (str == null) {
            String str2 = zzl;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it = StringsKt.chunked("Intent ID missing in bridged notification action.", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str2, it.next());
                }
            }
            return false;
        }
        if (!this.zzc.zzb(str)) {
            String str3 = zzl;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it2 = StringsKt.chunked("No Action or ContentIntent found for: ".concat(str), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str3, it2.next());
                }
            }
            this.zzh.zzc(zzezs.zzs, zzbge.zza, "Intent id: ".concat(str));
            return false;
        }
        boolean z = zzg(str, bundle) || zzh(str);
        if (!z) {
            String str4 = zzl;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Couldn't handle action request with id: ".concat(str), 4064 - str4.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str4, it3.next());
                }
            }
        } else if (((Boolean) this.zzk.getValue()).booleanValue()) {
            Integer numZzf = this.zzb.zzf();
            if ((zzm & (numZzf != null ? numZzf.intValue() : 0)) == 0) {
                Context context = this.zzf;
                long j = zzn;
                Intrinsics.checkNotNullParameter(context, "context");
                ((Vibrator) context.getSystemService(Vibrator.class)).vibrate(VibrationEffect.createOneShot(Duration.m6224getInWholeMillisecondsimpl(j), -1));
                return true;
            }
        }
        return z;
    }

    private final boolean zzg(String str, Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        zzeso zzesoVarZze = this.zzc.zze(str);
        if (zzesoVarZze == null) {
            return false;
        }
        List listZzb = zzesoVarZze.zzb();
        String str2 = (String) CollectionsKt.firstOrNull(zzesoVarZze.zzc());
        if (bundle != null) {
            try {
                List list = listZzb;
                if (!list.isEmpty()) {
                    Intent intent = new Intent();
                    RemoteInput.addResultsToIntent((RemoteInput[]) list.toArray(new RemoteInput[0]), intent, bundle);
                    String str3 = zzl;
                    if (Log.isLoggable(str3, 3)) {
                        StringBuilder sb = new StringBuilder(str.length() + 57);
                        sb.append("Sending action ");
                        sb.append(str);
                        sb.append(" pending intent with remote input results.");
                        Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                        while (it.hasNext()) {
                            Log.d(str3, it.next());
                        }
                    }
                    zzbgf zzbgfVar = this.zzh;
                    zzezs zzezsVar = zzezs.zzt;
                    zzbgh zzbghVar = new zzbgh(str2, "-1");
                    StringBuilder sb2 = new StringBuilder(str.length() + 11);
                    sb2.append("Intent id: ");
                    sb2.append(str);
                    zzbgfVar.zzc(zzezsVar, zzbghVar, sb2.toString());
                    zzi(zzesoVarZze.zza(), intent);
                    return true;
                }
            } catch (PendingIntent.CanceledException unused) {
                String str4 = zzl;
                if (Log.isLoggable(str4, 5)) {
                    Iterator<String> it2 = StringsKt.chunked("Action failed: pending intent was cancelled.", 4064 - str4.length()).iterator();
                    while (it2.hasNext()) {
                        Log.w(str4, it2.next());
                    }
                }
                zzciw.zza.zzc(this.zzh, zzezs.zzv, str2, null, null);
                return false;
            }
        }
        String str5 = zzl;
        if (Log.isLoggable(str5, 3)) {
            StringBuilder sb3 = new StringBuilder(str.length() + 31);
            sb3.append("Sending action ");
            sb3.append(str);
            sb3.append(" pending intent.");
            Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str5.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str5, it3.next());
            }
        }
        zzciw.zza.zzc(this.zzh, zzezs.zzu, str2, null, null);
        zzi(zzesoVarZze.zza(), null);
        return true;
    }

    private final boolean zzh(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        StatusBarNotification statusBarNotification;
        zzesp zzespVarZzf = this.zzc.zzf(str);
        if (zzespVarZzf == null) {
            return false;
        }
        String str2 = (String) CollectionsKt.first(zzespVarZzf.zzc());
        zzetg zzetgVar = this.zzb;
        StatusBarNotification[] statusBarNotificationArrZza = zzetgVar.zza();
        int length = statusBarNotificationArrZza.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                statusBarNotification = null;
                break;
            }
            statusBarNotification = statusBarNotificationArrZza[i];
            if (Intrinsics.areEqual(statusBarNotification.getKey(), str2)) {
                break;
            }
            i++;
        }
        if (statusBarNotification == null) {
            String str3 = zzl;
            if (Log.isLoggable(str3, 5)) {
                StringBuilder sb = new StringBuilder(str.length() + 54);
                sb.append("Notification for content intent: ");
                sb.append(str);
                sb.append(" is no longer active.");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str3, it.next());
                }
            }
            return false;
        }
        try {
            String str4 = zzl;
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                StringBuilder sb2 = new StringBuilder(str.length() + 28);
                sb2.append("Sending pending intent for ");
                sb2.append(str);
                sb2.append(".");
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str4, it2.next());
                }
            }
            zzi(zzespVarZzf.zza(), null);
            zzbgf zzbgfVar = this.zzh;
            zzezs zzezsVar = zzezs.zzw;
            zzbgh zzbghVar = new zzbgh(str2, "-1");
            StringBuilder sb3 = new StringBuilder(str.length() + 11);
            sb3.append("Intent id: ");
            sb3.append(str);
            zzbgfVar.zzc(zzezsVar, zzbghVar, sb3.toString());
            Notification notification = statusBarNotification.getNotification();
            Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
            if ((notification.flags & 16) != 0) {
                Intrinsics.checkNotNull(str2);
                zzetgVar.zzc(str2);
                zzciw.zza.zzc(zzbgfVar, zzezs.zzx, str2, null, null);
            }
            zzcos.zza.zza(this.zzf, "NotifActionHandler");
            return true;
        } catch (PendingIntent.CanceledException unused) {
            zzciw.zza.zzc(this.zzh, zzezs.zzy, str2, null, null);
            String str5 = zzl;
            if (Log.isLoggable(str5, 5)) {
                Iterator<String> it3 = StringsKt.chunked("Failed: pending intent was cancelled.", 4064 - str5.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str5, it3.next());
                }
            }
            return false;
        }
    }

    private final void zzi(PendingIntent pendingIntent, Intent intent) throws IllegalAccessException, NoSuchMethodException, PendingIntent.CanceledException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT < 34) {
            if (intent == null) {
                pendingIntent.send();
                return;
            } else {
                pendingIntent.send(this.zzf, 0, intent);
                return;
            }
        }
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        Method method = activityOptionsMakeBasic.getClass().getMethod("setPendingIntentBackgroundActivityStartMode", Integer.TYPE);
        Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
        Object objInvoke = method.invoke(activityOptionsMakeBasic, 1);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.app.ActivityOptions");
        pendingIntent.send(intent != null ? this.zzf : null, 0, intent, null, null, null, ((ActivityOptions) objInvoke).toBundle());
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (!Intrinsics.areEqual(messageEvent.getPath(), "/bridger/rpc")) {
            String str = zzl;
            if (Log.isLoggable(str, 6)) {
                String path = messageEvent.getPath();
                StringBuilder sb = new StringBuilder(String.valueOf(path).length() + 28);
                sb.append("Unknown message event path ");
                sb.append(path);
                sb.append(".");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            this.zzh.zzc(zzezs.zzr, zzbge.zza, "Path: ".concat(String.valueOf(messageEvent.getPath())));
            return;
        }
        zzabz requestData = zzabz.zza(messageEvent.getData());
        if (!Intrinsics.areEqual(requestData.zzc(), "bridged_action")) {
            String str2 = zzl;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it2 = StringsKt.chunked("Unknown bridged action encountered.", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next());
                }
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(requestData);
        boolean zZze = zze(requestData);
        String sourceNodeId = messageEvent.getSourceNodeId();
        Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
        Intrinsics.checkNotNullParameter(sourceNodeId, "sourceNodeId");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        zzaca zzacaVarZzb = zzacb.zzb();
        zzacaVarZzb.zzb(requestData.zzb());
        zzacc zzaccVarZza = zzacd.zza();
        zzaccVarZza.zzb(zZze);
        zzaccVarZza.zzc(1);
        zzacaVarZzb.zzc(zzaccVarZza.zza());
        zzacb zzacbVarZza = zzacaVarZzb.zza();
        zzbla zzblaVar = this.zze;
        byte[] bArrZza = zzacbVarZza.zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        zzbla.zzb(zzblaVar, sourceNodeId, "/bridger/result", bArrZza, null, 8, null);
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.zza
    public final boolean zza() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.zza
    public final void zzb() {
        this.zzj = FlowKt.launchIn(this.zzk, CoroutineScopeKt.CoroutineScope(this.zzg.zza()));
        this.zzd.zza("/bridger/rpc", this);
        this.zzi = true;
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.zza
    public final void zzc() {
        Job job = this.zzj;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzj = null;
        this.zzd.zzb("/bridger/rpc", this);
        this.zzi = false;
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.zzb
    public final boolean zzd(String intentId, List replies) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(intentId, "intentId");
        Intrinsics.checkNotNullParameter(replies, "replies");
        String str = zzl;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("trigger notification action: ".concat(String.valueOf(intentId)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (replies.isEmpty()) {
            bundle = null;
        } else {
            Bundle bundle2 = new Bundle();
            Iterator it2 = replies.iterator();
            while (it2.hasNext()) {
                NotificationProcessor.WatchReply watchReply = (NotificationProcessor.WatchReply) it2.next();
                bundle2.putCharSequence(watchReply.getKey(), watchReply.getReply());
            }
            bundle = bundle2;
        }
        return zzf(intentId, bundle);
    }

    @VisibleForTesting
    public final boolean zze(zzabz requestData) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        String str = zzl;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("handle bridged action: ".concat(String.valueOf(requestData.zzd())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        String strZzd = requestData.zzd();
        if (requestData.zze()) {
            zzadj zzadjVarZzf = requestData.zzf();
            Bundle bundle2 = new Bundle();
            DataMap dataMap = new DataMap();
            zzadjVarZzf.zza(dataMap);
            for (String str2 : dataMap.keySet()) {
                DataMap dataMap2 = dataMap.getDataMap(str2);
                zzadw zzadwVarZza = zzadx.zza();
                zzadwVarZza.zza(dataMap2);
                if (zzadwVarZza.zzd()) {
                    bundle2.putCharSequence(str2, zzadwVarZza.zze());
                } else if (zzadwVarZza.zzb()) {
                    zzetd zzetdVar = zzetd.zza;
                    String strZzc = zzadwVarZza.zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc, "getCharSequenceHtml(...)");
                    bundle2.putCharSequence(str2, zzetdVar.zzc(strZzc));
                }
            }
            bundle = bundle2;
        } else {
            bundle = null;
        }
        return zzf(strZzd, bundle);
    }
}
