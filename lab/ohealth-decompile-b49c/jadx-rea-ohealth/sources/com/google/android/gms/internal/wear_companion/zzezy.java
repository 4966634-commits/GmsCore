package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle;
import com.google.android.libraries.wear.companion.notification.parser.Message;
import com.google.android.libraries.wear.companion.notification.parser.MessagingStyle;
import com.google.android.libraries.wear.companion.notification.parser.NotificationStyle;
import com.google.android.libraries.wear.companion.notification.parser.ParsedChannel;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzezy implements zzezr {
    private final zzbpj zza;
    private final zzezv zzb;
    private final zzezo zzc;

    public zzezy(zzbpj eventLogger, zzezv ronNotificationDataCache, zzezo notificationHistogramLogger) {
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(ronNotificationDataCache, "ronNotificationDataCache");
        Intrinsics.checkNotNullParameter(notificationHistogramLogger, "notificationHistogramLogger");
        this.zza = eventLogger;
        this.zzb = ronNotificationDataCache;
        this.zzc = notificationHistogramLogger;
    }

    public static /* synthetic */ void zze(zzezy zzezyVar, zzfbl zzfblVar, int i, List list, int i2, Object obj) {
        zzezyVar.zzf(zzfblVar, i, CollectionsKt.emptyList());
    }

    private final void zzf(zzfbl zzfblVar, int i, List list) {
        List listEmptyList;
        ParsedChannel channel = zzfblVar.getChannel();
        if (channel != null) {
            int i2 = zzezk.zza;
            Intrinsics.checkNotNullParameter(channel, "<this>");
            listEmptyList = new ArrayList();
            if (channel.getHasSound()) {
                listEmptyList.add(zziwm.ALERT_SOUND);
            }
            if (channel.getShouldVibrate()) {
                listEmptyList.add(zziwm.ALERT_VIBRATION);
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        zzixb zzixbVarZza = zzezk.zza(zzfblVar);
        String str = zzezz.zza;
        if (Log.isLoggable(str, 3)) {
            String key = zzfblVar.getKey();
            int length = String.valueOf(key).length() + 19 + String.valueOf(zzixbVarZza).length() + 2;
            String string$ar$edu$d9d10e3b_0 = AbstractJsonLexerKt.NULL;
            StringBuilder sb = new StringBuilder(length + String.valueOf(i != 0 ? zziwy.toString$ar$edu$d9d10e3b_0(i) : AbstractJsonLexerKt.NULL).length() + 2 + String.valueOf(list).length());
            sb.append("logNotification: ");
            sb.append(key);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(zzixbVarZza);
            sb.append(Consistents.SPLIT_DOS);
            if (i != 0) {
                string$ar$edu$d9d10e3b_0 = zziwy.toString$ar$edu$d9d10e3b_0(i);
            }
            sb.append((Object) string$ar$edu$d9d10e3b_0);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(list);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zziwj zziwjVarZza = zzixc.zza();
        zziwjVarZza.zza(zzfblVar.getPackageName());
        zziwjVarZza.zzj(i);
        zziwjVarZza.zzd(zzfblVar.zze());
        zziwjVarZza.zze(zzfblVar.zzf());
        zziwjVarZza.zzc(zzixbVarZza);
        zziwjVarZza.zzf(listEmptyList);
        zziwjVarZza.zzg(list);
        zziwjVarZza.zzh((zzfblVar.getFlags() & 2) != 0);
        Intrinsics.checkNotNullExpressionValue(zziwjVarZza, "setIsOngoing(...)");
        zzbpj zzbpjVar = this.zza;
        zzcoc zzcocVar = zzcoc.zzi;
        zziun zziunVarZzc = zziys.zzc();
        zziunVarZzc.zza((zzixc) zziwjVarZza.zzR());
        zzbpj.zzb(zzbpjVar, zzcocVar, (zziys) zziunVarZzc.zzR(), 0L, 4, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzezr
    public final void zza(ParsedNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        zziwj zziwjVarZza = zzixc.zza();
        zziwjVarZza.zzi(zziwv.zzc);
        zziwjVarZza.zzc(zzezk.zza(notification));
        Intrinsics.checkNotNullExpressionValue(zziwjVarZza, "setNotificationStyle(...)");
        String appName = notification.getAppName();
        if (appName != null) {
            zziwjVarZza.zzb(appName);
        }
        zziwjVarZza.zzR();
        zzbpj zzbpjVar = this.zza;
        zzcoc zzcocVar = zzcoc.zza;
        zziun zziunVarZzc = zziys.zzc();
        zziunVarZzc.zzb(zziwjVarZza);
        zzbpj.zzb(zzbpjVar, zzcocVar, (zziys) zziunVarZzc.zzR(), 0L, 4, null);
        NotificationStyle style = notification.getStyle();
        if (!(style instanceof BigPictureStyle)) {
            if (!(style instanceof MessagingStyle)) {
                return;
            }
            NotificationStyle style2 = notification.getStyle();
            Intrinsics.checkNotNull(style2, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.notification.parser.MessagingStyle");
            int i = 0;
            for (Message message : ((MessagingStyle) style2).getMessages()) {
                int i2 = 1;
                int i3 = message.getImage() != null ? 1 : 0;
                if (message.getSenderAvatar() == null) {
                    i2 = 0;
                }
                i = i + i3 + i2;
            }
            if (i <= 0) {
                return;
            }
        }
        zzcoc zzcocVar2 = zzcoc.zzb;
        zziun zziunVarZzc2 = zziys.zzc();
        zziunVarZzc2.zzb(zziwjVarZza);
        zzbpj.zzb(zzbpjVar, zzcocVar2, (zziys) zziunVarZzc2.zzR(), 0L, 4, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzezr
    public final void zzb(ParsedNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        zziwj zziwjVarZza = zzixc.zza();
        zziwjVarZza.zzi(zziwv.zzc);
        zziwjVarZza.zzc(zzezk.zza(notification));
        Intrinsics.checkNotNullExpressionValue(zziwjVarZza, "setNotificationStyle(...)");
        String appName = notification.getAppName();
        if (appName != null) {
            zziwjVarZza.zzb(appName);
        }
        zziwjVarZza.zzR();
        zzbpj zzbpjVar = this.zza;
        zzcoc zzcocVar = zzcoc.zzg;
        zziun zziunVarZzc = zziys.zzc();
        zziunVarZzc.zzb(zziwjVarZza);
        zzbpj.zzb(zzbpjVar, zzcocVar, (zziys) zziunVarZzc.zzR(), 0L, 4, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzezr
    public final void zzc(zzfbl newNotification) {
        Intrinsics.checkNotNullParameter(newNotification, "parsedNotification");
        this.zzc.zza(newNotification);
        zzezv zzezvVar = this.zzb;
        Intrinsics.checkNotNullParameter(zzezvVar, "<this>");
        Intrinsics.checkNotNullParameter(newNotification, "newNotification");
        zzezu zzezuVarZzb = zzezvVar.zzb(newNotification.getKey());
        zzezvVar.zza(newNotification);
        zzezu zzezuVarZzb2 = zzezvVar.zzb(newNotification.getKey());
        Intrinsics.checkNotNull(zzezuVarZzb2);
        List listZzb = zzezuVarZzb != null ? zzezk.zzb(zzezuVarZzb, zzezuVarZzb2) : null;
        if (listZzb == null) {
            zze(this, newNotification, zziwy.zzb, null, 4, null);
        } else {
            zzf(newNotification, zziwy.zzc, listZzb);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzezr
    public final void zzd(zzfbl parsedNotification) {
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        this.zzc.zzb(parsedNotification);
        this.zzb.zzc(parsedNotification.getKey());
        zze(this, parsedNotification, zziwy.zzd, null, 4, null);
    }
}
