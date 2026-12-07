package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.companion.notification.handler.ExtraNotificationData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfbk {
    private zzfbk() {
        throw null;
    }

    public final zzfbd zza(zzfbd notificationDataItem, ExtraNotificationData extraNotificationData) {
        Intrinsics.checkNotNullParameter(notificationDataItem, "notificationDataItem");
        Intrinsics.checkNotNullParameter(extraNotificationData, "extraNotificationData");
        zzacn zzacnVarZzc = notificationDataItem.zze().zzc();
        Map<String, byte[]> byteArrays = extraNotificationData.getByteArrays();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(byteArrays.size()));
        Iterator<T> it = byteArrays.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            zzjhx zzjhxVar = zzjhx.zzb;
            linkedHashMap.put(key, zzjhx.zzp(bArr, 0, bArr.length));
        }
        zzadp zzadpVarZza = zzadr.zza();
        zzadpVarZza.zza(linkedHashMap);
        zzjjo zzjjoVarZzR = zzadpVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzacnVarZzc.zzV(Asset.createFromBytes(((zzadr) zzjjoVarZzR).zzah()));
        DataMap dataMap = new DataMap();
        Map<String, Bitmap> bitmaps = extraNotificationData.getBitmaps();
        ArrayList arrayList = new ArrayList(bitmaps.size());
        for (Map.Entry<String, Bitmap> entry2 : bitmaps.entrySet()) {
            dataMap.putAsset(entry2.getKey(), zzche.zza.zzc(entry2.getValue(), 100));
            arrayList.add(Unit.INSTANCE);
        }
        zzadm zzadmVarZza = zzadn.zza();
        zzadmVarZza.zzb(dataMap);
        zzacnVarZzc.zzad(zzadmVarZza.zza());
        int iZza = notificationDataItem.zza();
        String strZzb = notificationDataItem.zzb();
        String strZzc = notificationDataItem.zzc();
        String strZzd = notificationDataItem.zzd();
        zzaco zzacoVarZza = zzacnVarZzc.zza();
        Intrinsics.checkNotNullExpressionValue(zzacoVarZza, "build(...)");
        return new zzfbd(iZza, strZzb, strZzc, strZzd, zzacoVarZza);
    }

    public /* synthetic */ zzfbk(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
