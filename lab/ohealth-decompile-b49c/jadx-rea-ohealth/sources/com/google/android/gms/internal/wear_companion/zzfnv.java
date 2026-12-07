package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.telecom.TelecomManager;
import android.util.Log;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfnv implements MessageClient.OnMessageReceivedListener {
    private final Context zza;
    private final a zzb;
    private final zzbla zzc;
    private final WatchApi zzd;
    private final TelecomManager zze;
    private final zzdrl zzf;

    public zzfnv(Context context, a settingManager, zzbla messageClientSender, WatchApi watchApi, TelecomManager telecomManager, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(telecomManager, "telecomManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zza = context;
        this.zzb = settingManager;
        this.zzc = messageClientSender;
        this.zzd = watchApi;
        this.zze = telecomManager;
        this.zzf = featureFlags;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(String str, zzfnv zzfnvVar, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getValue(), Boolean.TRUE)) {
            String str2 = zzfnw.zza;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it2 = StringsKt.chunked("SETTING_CALL_SYNC disabled", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        if (str == null || str.length() == 0) {
            String str3 = zzfnw.zza;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it3 = StringsKt.chunked("null or empty phone number: ".concat(String.valueOf(str)), 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str3, it3.next());
                }
            }
            return Unit.INSTANCE;
        }
        String str4 = zzfnw.zza;
        if (Log.isLoggable(str4, 4)) {
            Iterator<String> it4 = StringsKt.chunked("starting call activity, phoneNumber: ".concat(String.valueOf(str)), 4064 - str4.length()).iterator();
            while (it4.hasNext()) {
                Log.i(str4, it4.next());
            }
        }
        Uri uriFromParts = Uri.fromParts("tel", str, null);
        String str5 = zzfnw.zza;
        if (Log.isLoggable(str5, 4)) {
            Iterator<String> it5 = StringsKt.chunked("Using TelecomManager.placeCall to place outgoing call", 4064 - str5.length()).iterator();
            while (it5.hasNext()) {
                Log.i(str5, it5.next());
            }
        }
        zzfnvVar.zze.placeCall(uriFromParts, null);
        if (Build.VERSION.SDK_INT < 31) {
            zzga zzgaVarZza = zzga.zza.zza(zzfr.zza());
            zzgaVarZza.zzb(zzhg.STATE_DISCONNECTED);
            zzgl zzglVarZza = zzgl.zza.zza(zzgj.zza());
            zzglVarZza.zzb(zzgo.DISCONNECT_CODE_CALL_PULLED);
            zzgaVarZza.zzi(zzglVarZza.zza());
            zzgaVarZza.zzc(str);
            zzgaVarZza.zzd(str);
            zzgaVarZza.zzm(zzfy.DIRECTION_OUTGOING);
            zzfr zzfrVarZza = zzgaVarZza.zza();
            String str6 = zzfnw.zza;
            if (Log.isLoggable(str6, 4)) {
                new StringBuilder(String.valueOf(zzfrVarZza).length() + 30);
                Objects.toString(zzfrVarZza);
                Iterator<String> it6 = StringsKt.chunked("deleting outgoing call, call: ".concat(String.valueOf(zzfrVarZza)), 4064 - str6.length()).iterator();
                while (it6.hasNext()) {
                    Log.i(str6, it6.next());
                }
            }
            Result<List<Watch>, WatchApi.PairedWatchesError> currentValue = zzfnvVar.zzd.getPairedWatches().getCurrentValue();
            if (currentValue != null) {
                Object zza = currentValue.getZza();
                List list = (List) (true != (zza instanceof com.google.android.libraries.wear.common.result.zza) ? zza : null);
                if (list != null) {
                    List list2 = list;
                    ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator it7 = list2.iterator();
                    while (it7.hasNext()) {
                        arrayList.add(((Watch) it7.next()).getPeerId());
                    }
                    for (String str7 : arrayList) {
                        zzbla zzblaVar = zzfnvVar.zzc;
                        String strZza = zzfs.zzb.zza();
                        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
                        byte[] bArrZzah = zzfrVarZza.zzah();
                        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
                        zzbla.zzb(zzblaVar, str7, strZza, bArrZzah, null, 8, null);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) throws zzjkj {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = zzfnw.zza;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(messageEvent).length() + 48);
            Objects.toString(messageEvent);
            Iterator<String> it = StringsKt.chunked("onMessageReceived() called with: messageEvent = ".concat(String.valueOf(messageEvent)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzgg zzggVarZzb = zzgg.zzb(messageEvent.getData());
        Intrinsics.checkNotNullExpressionValue(zzggVarZzb, "parseFrom(...)");
        final String strZza = zzggVarZzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getNumber(...)");
        String str2 = zzfnw.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("onMessageReceived() called with: number = ".concat(String.valueOf(strZza)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        if (this.zza.checkSelfPermission("android.permission.CALL_PHONE") == 0) {
            a aVar = this.zzb;
            SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
            Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
            aVar.zzb(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfnu
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzfnv.zzb(strZza, this, (SettingResult) obj);
                }
            });
            return;
        }
        String str3 = zzfnw.zza;
        if (Log.isLoggable(str3, 5)) {
            Iterator<String> it3 = StringsKt.chunked("Need CALL_PHONE permission to make calls.", 4064 - str3.length()).iterator();
            while (it3.hasNext()) {
                Log.w(str3, it3.next());
            }
        }
    }
}
