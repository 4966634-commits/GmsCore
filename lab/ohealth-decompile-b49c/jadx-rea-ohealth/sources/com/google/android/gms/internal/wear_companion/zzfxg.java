package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import com.google.android.libraries.wear.companion.remoteevent.AccountDeepLinkRemoteEvent;
import com.google.android.libraries.wear.companion.remoteevent.BatteryFullyChargedRemoteEvent;
import com.google.android.libraries.wear.companion.remoteevent.ChargingErrorRemoteEvent;
import com.google.android.libraries.wear.companion.remoteevent.ChargingErrorType;
import com.google.android.libraries.wear.companion.remoteevent.CompanionAppUpgradeRemoteEvent;
import com.google.android.libraries.wear.companion.remoteevent.DeepLinkRemoteEventRequest;
import com.google.android.libraries.wear.companion.remoteevent.NotificationRemoteEventRequest;
import com.google.android.libraries.wear.companion.remoteevent.OtaNotificationRemoteEvent;
import com.google.android.libraries.wear.companion.remoteevent.RemoteEventHandler;
import com.google.android.libraries.wear.companion.remoteevent.RemoteEventResponse;
import com.google.android.libraries.wear.companion.remoteevent.WatchOffChargerRemoteEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzfxg implements MessageClient.OnMessageReceivedListener {
    public static final zzfxe zza = new zzfxe(null);
    private static final String zzj;
    private final Context zzb;
    private final zzbkz zzc;
    private final RemoteEventHandler zzd;
    private final zzfxv zze;
    private final CoroutineDispatcher zzf;
    private final ISdkConfiguration zzg;
    private final zzbpg zzh;
    private final zzbpg zzi;

    static {
        String strZzb = zzbne.zzb("RemoteEventMessageLstnr");
        zzbni.zzb(strZzb);
        zzj = strZzb;
    }

    public zzfxg(Context context, zzbkz messageClientReceiver, RemoteEventHandler remoteEventHandler, zzfxv smsSender, CoroutineDispatcher mainDispatcher, ISdkConfiguration sdkConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(remoteEventHandler, "remoteEventHandler");
        Intrinsics.checkNotNullParameter(smsSender, "smsSender");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        this.zzb = context;
        this.zzc = messageClientReceiver;
        this.zzd = remoteEventHandler;
        this.zze = smsSender;
        this.zzf = mainDispatcher;
        this.zzg = sdkConfiguration;
        this.zzh = new zzbpg(null);
        this.zzi = new zzbpg(null);
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) throws zzjkj {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String path = messageEvent.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        String strZza = zzafn.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        Object obj = null;
        if (!StringsKt.startsWith$default(path, strZza, false, 2, (Object) null)) {
            String str = zzj;
            if (Log.isLoggable(str, 5)) {
                String path2 = messageEvent.getPath();
                StringBuilder sb = new StringBuilder(String.valueOf(path2).length() + 45);
                sb.append("Message path not recognized: ");
                sb.append(path2);
                sb.append(". Skipping event");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        zzafc zzafcVarZzd = zzafc.zzd(messageEvent.getData());
        Intrinsics.checkNotNullExpressionValue(zzafcVarZzd, "parseFrom(...)");
        String str2 = zzj;
        if (Log.isLoggable(str2, 4)) {
            String path3 = messageEvent.getPath();
            int iZza = zzafcVarZzd.zza();
            StringBuilder sb2 = new StringBuilder(String.valueOf(path3).length() + 45 + String.valueOf(iZza).length());
            sb2.append("Message received from path: ");
            sb2.append(path3);
            sb2.append(" and event type: ");
            sb2.append(iZza);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        int iZza2 = zzafcVarZzd.zza();
        if (iZza2 == zzfxu.zzc.zza()) {
            zzbpg zzbpgVar = this.zzh;
            String sourceNodeId = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
            String strZzc = zzafcVarZzd.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc, "getEventId(...)");
            zzbpgVar.zzb(new DeepLinkRemoteEventRequest(sourceNodeId, strZzc, new AccountDeepLinkRemoteEvent(), this.zzd));
            return;
        }
        if (iZza2 == zzfxu.zzd.zza()) {
            zzbpg zzbpgVar2 = this.zzi;
            String sourceNodeId2 = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId2, "getSourceNodeId(...)");
            String strZzc2 = zzafcVarZzd.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc2, "getEventId(...)");
            zzbpgVar2.zzb(new NotificationRemoteEventRequest(sourceNodeId2, strZzc2, new OtaNotificationRemoteEvent(), this.zzd));
            return;
        }
        if (iZza2 == zzfxu.zzf.zza()) {
            zzbpg zzbpgVar3 = this.zzi;
            String sourceNodeId3 = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId3, "getSourceNodeId(...)");
            String strZzc3 = zzafcVarZzd.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc3, "getEventId(...)");
            zzbpgVar3.zzb(new NotificationRemoteEventRequest(sourceNodeId3, strZzc3, new BatteryFullyChargedRemoteEvent(), this.zzd));
            return;
        }
        if (iZza2 == zzfxu.zzg.zza()) {
            zzbpg zzbpgVar4 = this.zzi;
            String sourceNodeId4 = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId4, "getSourceNodeId(...)");
            String strZzc4 = zzafcVarZzd.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc4, "getEventId(...)");
            zzbpgVar4.zzb(new NotificationRemoteEventRequest(sourceNodeId4, strZzc4, new WatchOffChargerRemoteEvent(), this.zzd));
            return;
        }
        if (iZza2 == zzfxu.zzl.zza()) {
            zzaep zzaepVarZzb = zzaep.zzb(zzafcVarZzd.zzb());
            Intrinsics.checkNotNullExpressionValue(zzaepVarZzb, "parseFrom(...)");
            if (Log.isLoggable(str2, 4)) {
                int iZza3 = zzaepVarZzb.zza();
                int iZzd = zzaepVarZzb.zzd();
                int length = String.valueOf(iZza3).length();
                String string$ar$edu$8640722f_0 = AbstractJsonLexerKt.NULL;
                StringBuilder sb3 = new StringBuilder(length + 31 + String.valueOf(iZzd != 0 ? zzaer.toString$ar$edu$8640722f_0(iZzd) : AbstractJsonLexerKt.NULL).length());
                sb3.append("Received Charging error event ");
                sb3.append(iZza3);
                sb3.append(" ");
                if (iZzd != 0) {
                    string$ar$edu$8640722f_0 = zzaer.toString$ar$edu$8640722f_0(iZzd);
                }
                sb3.append((Object) string$ar$edu$8640722f_0);
                Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str2.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str2, it3.next());
                }
            }
            zzbpg zzbpgVar5 = this.zzi;
            String sourceNodeId5 = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId5, "getSourceNodeId(...)");
            String strZzc5 = zzafcVarZzd.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc5, "getEventId(...)");
            com.google.android.libraries.wear.companion.remoteevent.zzd zzdVar = ChargingErrorType.zza;
            int iZza4 = zzaer.zza(zzaepVarZzb.zzd());
            Iterator<E> it4 = ChargingErrorType.zzb().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next = it4.next();
                if (((ChargingErrorType) next).getZzg() == iZza4) {
                    obj = next;
                    break;
                }
            }
            ChargingErrorType chargingErrorType = (ChargingErrorType) obj;
            if (chargingErrorType == null) {
                chargingErrorType = ChargingErrorType.zzb;
            }
            zzbpgVar5.zzb(new NotificationRemoteEventRequest(sourceNodeId5, strZzc5, new ChargingErrorRemoteEvent(chargingErrorType), this.zzd));
            return;
        }
        if (iZza2 == zzfxu.zzi.zza()) {
            Context context = this.zzb;
            String sourceNodeId6 = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId6, "getSourceNodeId(...)");
            String eventId = zzafcVarZzd.zzc();
            Intrinsics.checkNotNullExpressionValue(eventId, "getEventId(...)");
            RemoteEventHandler remoteEventHandler = this.zzd;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sourceNodeId6, "sourceNodeId");
            Intrinsics.checkNotNullParameter(eventId, "eventId");
            Intrinsics.checkNotNullParameter(remoteEventHandler, "remoteEventHandler");
            zzcos.zza.zza(context, zzfxr.zza);
            Intent intent = new Intent();
            intent.setAction("android.settings.LOCALE_SETTINGS");
            intent.setFlags(268435456);
            context.startActivity(intent);
            remoteEventHandler.sendResponse(sourceNodeId6, new RemoteEventResponse(eventId, true, null, null));
            return;
        }
        if (iZza2 == zzfxu.zzm.zza()) {
            Context context2 = this.zzb;
            String sourceNodeId7 = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId7, "getSourceNodeId(...)");
            String eventId2 = zzafcVarZzd.zzc();
            Intrinsics.checkNotNullExpressionValue(eventId2, "getEventId(...)");
            RemoteEventHandler remoteEventHandler2 = this.zzd;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(sourceNodeId7, "sourceNodeId");
            Intrinsics.checkNotNullParameter(eventId2, "eventId");
            Intrinsics.checkNotNullParameter(remoteEventHandler2, "remoteEventHandler");
            zzcos.zza.zza(context2, zzfxs.zza);
            Intent intent2 = new Intent();
            intent2.setAction("android.settings.MANAGE_ADAPTIVE_NOTIFICATIONS");
            intent2.setFlags(268435456);
            context2.startActivity(intent2);
            remoteEventHandler2.sendResponse(sourceNodeId7, new RemoteEventResponse(eventId2, true, null, null));
            return;
        }
        if (iZza2 == zzfxu.zzh.zza()) {
            zzafq zzafqVarZzc = zzafq.zzc(zzafcVarZzd.zzb());
            Intrinsics.checkNotNullExpressionValue(zzafqVarZzc, "parseFrom(...)");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzf), null, null, new zzfxf(this, zzafqVarZzc, messageEvent, zzafcVarZzd, null), 3, null);
            return;
        }
        if (iZza2 != zzfxu.zzj.zza()) {
            if (Log.isLoggable(str2, 5)) {
                int iZza5 = zzafcVarZzd.zza();
                StringBuilder sb4 = new StringBuilder(String.valueOf(iZza5).length() + 32);
                sb4.append("Remote event ");
                sb4.append(iZza5);
                sb4.append(" not yet supported.");
                Iterator<String> it5 = StringsKt.chunked(sb4.toString(), 4064 - str2.length()).iterator();
                while (it5.hasNext()) {
                    Log.w(str2, it5.next());
                }
                return;
            }
            return;
        }
        if (!this.zzg.getCompanionUpgradeConfiguration().getOpenPlayStoreOnUpgradeRequest()) {
            zzbpg zzbpgVar6 = this.zzh;
            String sourceNodeId8 = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId8, "getSourceNodeId(...)");
            String strZzc6 = zzafcVarZzd.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc6, "getEventId(...)");
            zzbpgVar6.zzb(new DeepLinkRemoteEventRequest(sourceNodeId8, strZzc6, new CompanionAppUpgradeRemoteEvent(), this.zzd));
            return;
        }
        Context context3 = this.zzb;
        zzcos.zza.zza(context3, str2);
        Intent intent3 = new Intent("android.intent.action.VIEW");
        intent3.setData(Uri.parse("https://play.google.com/store/apps/details").buildUpon().appendQueryParameter("id", context3.getPackageName()).build());
        intent3.setPackage("com.android.vending");
        intent3.setFlags(268435456);
        context3.startActivity(intent3);
        RemoteEventHandler remoteEventHandler3 = this.zzd;
        String sourceNodeId9 = messageEvent.getSourceNodeId();
        Intrinsics.checkNotNullExpressionValue(sourceNodeId9, "getSourceNodeId(...)");
        String strZzc7 = zzafcVarZzd.zzc();
        Intrinsics.checkNotNullExpressionValue(strZzc7, "getEventId(...)");
        remoteEventHandler3.sendResponse(sourceNodeId9, new RemoteEventResponse(strZzc7, true, null, null));
    }

    public final zzbpg zza() {
        return this.zzh;
    }

    public final zzbpg zzb() {
        return this.zzi;
    }

    public final void zzc() {
        String strZza = zzafn.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        this.zzc.zza(strZza, this);
    }
}
