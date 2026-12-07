package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.common.stream.ValueStream;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbun implements zzbul, MessageClient.OnMessageReceivedListener {
    public static final zzbum zza = new zzbum(null);
    private static final String zzf;
    private static final String zzg;
    private final zzbkz zzb;
    private final zzbla zzc;
    private final zzbpg zzd;
    private final ValueStream zze;

    static {
        String strZzb = zzbne.zzb("AssistantActivationApi");
        zzbni.zzb(strZzb);
        zzf = strZzb;
        zzg = zzla.zza.zza();
    }

    public zzbun(zzbkz messageClientReceiver, zzbla messageClientSender) {
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        this.zzb = messageClientReceiver;
        this.zzc = messageClientSender;
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzd = zzbpgVar;
        this.zze = zzbpgVar.zzc();
        String DEEP_LINK_RPC_PATH = zzg;
        Intrinsics.checkNotNullExpressionValue(DEEP_LINK_RPC_PATH, "DEEP_LINK_RPC_PATH");
        messageClientReceiver.zza(DEEP_LINK_RPC_PATH, this);
        String str = zzf;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Registered", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (!Intrinsics.areEqual(messageEvent.getPath(), zzg)) {
            String str = zzf;
            if (Log.isLoggable(str, 5)) {
                String path = messageEvent.getPath();
                StringBuilder sb = new StringBuilder(String.valueOf(path).length() + 50);
                sb.append("Message path not recognized: ");
                sb.append(path);
                sb.append(". Skipping deep link.");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzf;
        if (Log.isLoggable(str2, 2)) {
            Iterator<String> it2 = StringsKt.chunked("Received deep link message.", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.v(str2, it2.next());
            }
        }
        try {
            zzld zzldVarZze = zzld.zze(messageEvent.getData());
            Intrinsics.checkNotNull(zzldVarZze);
            if (zzldVarZze.zzh() == zzlg.zzc) {
                String str3 = zzf;
                if (Log.isLoggable(str3, zzbne.zza() ? 3 : 4)) {
                    Iterator<String> it3 = StringsKt.chunked("Received Assistant activation deep link message.", 4064 - str3.length()).iterator();
                    while (it3.hasNext()) {
                        Log.d(str3, it3.next());
                    }
                }
                byte[] bArrZzah = zzldVarZze.zza() ? zzldVarZze.zzb().zzah() : null;
                byte[] bArrZzah2 = zzldVarZze.zzc() ? zzldVarZze.zzd().zzah() : null;
                zzbpg zzbpgVar = this.zzd;
                String sourceNodeId = messageEvent.getSourceNodeId();
                Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
                zzbpgVar.zzb(new zzbuk(sourceNodeId, bArrZzah, bArrZzah2));
            }
        } catch (zzjkj e) {
            String str4 = zzf;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it4 = StringsKt.chunked("Unable to parse proto.", 4064 - str4.length()).iterator();
                while (it4.hasNext()) {
                    Log.e(str4, it4.next(), e);
                }
            }
        }
    }
}
