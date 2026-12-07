package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdry implements zzdrn {
    private final zzdrq zza;
    private final zzbla zzb;
    private final WatchApi zzc;
    private String zzd;

    public zzdry(zzdrq telephonyInterface, zzbla messageClientSender, WatchApi watchApi) {
        Intrinsics.checkNotNullParameter(telephonyInterface, "telephonyInterface");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        this.zza = telephonyInterface;
        this.zzb = messageClientSender;
        this.zzc = watchApi;
        this.zzd = "";
    }

    public static /* synthetic */ Object zzc(zzdry zzdryVar, String str, Continuation continuation) {
        zzdryVar.zzd = str;
        String str2 = zzdrz.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked("createIncomingCall, incomingNumber: ".concat(str), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        zzgx zzgxVar = str.length() > 0 ? zzgx.PRESENTATION_ALLOWED : zzgx.PRESENTATION_UNDEFINED;
        zzga zzgaVarZza = zzga.zza.zza(zzfr.zza());
        zzgaVarZza.zzb(zzhg.STATE_RINGING);
        zzgaVarZza.zzc(zzdryVar.zzd);
        zzgaVarZza.zzl(Calendar.getInstance().getTimeInMillis());
        zzgaVarZza.zzn(true);
        zzgaVarZza.zzd(str);
        zzgaVarZza.zzm(zzfy.DIRECTION_INCOMING);
        zzgaVarZza.zze(zzgxVar);
        zzgaVarZza.zzf(zzgxVar);
        zzfr zzfrVarZza = zzgaVarZza.zza();
        String str3 = zzdrz.zza;
        if (Log.isLoggable(str3, 4)) {
            new StringBuilder(String.valueOf(zzfrVarZza).length() + 26);
            Objects.toString(zzfrVarZza);
            Iterator<String> it2 = StringsKt.chunked("createIncomingCall, call: ".concat(String.valueOf(zzfrVarZza)), 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str3, it2.next());
            }
        }
        Result<List<Watch>, WatchApi.PairedWatchesError> currentValue = zzdryVar.zzc.getPairedWatches().getCurrentValue();
        if (currentValue != null) {
            Object zza = currentValue.getZza();
            if (true == (zza instanceof com.google.android.libraries.wear.common.result.zza)) {
                zza = null;
            }
            List list = (List) zza;
            if (list != null) {
                List list2 = list;
                ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((Watch) it3.next()).getPeerId());
                }
                for (String str4 : arrayList) {
                    zzbla zzblaVar = zzdryVar.zzb;
                    String strZza = zzfs.zzb.zza();
                    Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
                    byte[] bArrZzah = zzfrVarZza.zzah();
                    Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
                    zzbla.zzb(zzblaVar, str4, strZza, bArrZzah, null, 8, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object zzd(zzdry zzdryVar, Continuation continuation) {
        String str = zzdrz.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("deleteIncomingCall, currentCallId: ".concat(String.valueOf(zzdryVar.zzd)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzga zzgaVarZza = zzga.zza.zza(zzfr.zza());
        zzgaVarZza.zzb(zzhg.STATE_DISCONNECTED);
        zzgl zzglVarZza = zzgl.zza.zza(zzgj.zza());
        zzglVarZza.zzb(zzgo.DISCONNECT_CODE_CALL_PULLED);
        zzgaVarZza.zzi(zzglVarZza.zza());
        zzgaVarZza.zzc(zzdryVar.zzd);
        zzgaVarZza.zzn(true);
        zzgaVarZza.zzm(zzfy.DIRECTION_INCOMING);
        zzfr zzfrVarZza = zzgaVarZza.zza();
        String str2 = zzdrz.zza;
        if (Log.isLoggable(str2, 4)) {
            new StringBuilder(String.valueOf(zzfrVarZza).length() + 26);
            Objects.toString(zzfrVarZza);
            Iterator<String> it2 = StringsKt.chunked("deleteIncomingCall, call: ".concat(String.valueOf(zzfrVarZza)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        Result<List<Watch>, WatchApi.PairedWatchesError> currentValue = zzdryVar.zzc.getPairedWatches().getCurrentValue();
        if (currentValue != null) {
            Object zza = currentValue.getZza();
            if (true == (zza instanceof com.google.android.libraries.wear.common.result.zza)) {
                zza = null;
            }
            List list = (List) zza;
            if (list != null) {
                List list2 = list;
                ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((Watch) it3.next()).getPeerId());
                }
                for (String str3 : arrayList) {
                    zzbla zzblaVar = zzdryVar.zzb;
                    String strZza = zzfs.zzb.zza();
                    Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
                    byte[] bArrZzah = zzfrVarZza.zzah();
                    Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
                    zzbla.zzb(zzblaVar, str3, strZza, bArrZzah, null, 8, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdrn
    public final Object zza(String str, Continuation continuation) {
        throw null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdrn
    public final Object zzb(Continuation continuation) {
        throw null;
    }
}
