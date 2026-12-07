package com.google.android.gms.internal.wear_companion;

import android.app.PendingIntent;
import android.util.ArraySet;
import android.util.Log;
import com.google.common.collect.HashBiMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzesr implements zzdbl {
    private final Map zza;
    private final WeakHashMap zzb;
    private final HashBiMap zzc;
    private final Object zzd;

    public zzesr() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.zza = mapSynchronizedMap;
        this.zzb = new WeakHashMap();
        HashBiMap hashBiMapCreate = HashBiMap.create();
        Intrinsics.checkNotNullExpressionValue(hashBiMapCreate, "create(...)");
        this.zzc = hashBiMapCreate;
        this.zzd = new Object();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        throw r1;
     */
    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(zzbnc writer) {
        List list;
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("NotificationActionCache:");
        writer.zzb(writer.zza() + 1);
        try {
            writer.print("PendingIntents: ");
            writer.println(this.zzb.size());
            Map map = this.zza;
            synchronized (map) {
                list = MapsKt.toList(map);
            }
            writer.print("Cache size: ");
            writer.println(list.size());
            writer.zzb(writer.zza() + 1);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                writer.println((Pair) it.next());
            }
            writer.zzb(writer.zza() - 1);
        } finally {
        }
    }

    public final boolean zzb(String intentId) {
        Intrinsics.checkNotNullParameter(intentId, "intentId");
        return this.zza.containsKey(intentId);
    }

    public final void zzc(String notificationKey, zzfbj action) {
        Intrinsics.checkNotNullParameter(notificationKey, "notificationKey");
        Intrinsics.checkNotNullParameter(action, "action");
        String str = zzess.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("put action: ".concat(String.valueOf(action.getIntentId())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        String str2 = zzess.zza;
        if (Log.isLoggable(str2, 3)) {
            Iterator<String> it2 = StringsKt.chunked("put action for notification key: ".concat(String.valueOf(notificationKey)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        Map map = this.zza;
        String intentId = action.getIntentId();
        Object zzesoVar = map.get(intentId);
        if (zzesoVar == null) {
            zzesoVar = new zzeso(action.getIntent(), action.getBackingRemoteInputs(), new ArraySet(1));
            map.put(intentId, zzesoVar);
        }
        ((zzesq) zzesoVar).zzc().add(notificationKey);
        this.zzb.put(action.getIntent(), action.getIntentId());
    }

    public final void zzd(String notificationKey, zzfbi contentIntent) {
        Intrinsics.checkNotNullParameter(notificationKey, "notificationKey");
        Intrinsics.checkNotNullParameter(contentIntent, "contentIntent");
        String str = zzess.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("put content intent: ".concat(String.valueOf(contentIntent.getId())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        String str2 = zzess.zza;
        if (Log.isLoggable(str2, 3)) {
            Iterator<String> it2 = StringsKt.chunked("put content intent for notification key: ".concat(String.valueOf(notificationKey)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        Map map = this.zza;
        String id = contentIntent.getId();
        Object zzespVar = map.get(id);
        if (zzespVar == null) {
            zzespVar = new zzesp(contentIntent.zza(), new ArraySet(1));
            map.put(id, zzespVar);
        }
        ((zzesq) zzespVar).zzc().add(notificationKey);
        this.zzb.put(contentIntent.zza(), contentIntent.getId());
    }

    public final zzeso zze(String intentId) {
        Intrinsics.checkNotNullParameter(intentId, "intentId");
        Object obj = this.zza.get(intentId);
        if (obj instanceof zzeso) {
            return (zzeso) obj;
        }
        return null;
    }

    public final zzesp zzf(String intentId) {
        Intrinsics.checkNotNullParameter(intentId, "intentId");
        Object obj = this.zza.get(intentId);
        if (obj instanceof zzesp) {
            return (zzesp) obj;
        }
        return null;
    }

    public final void zzg(String notificationKey) {
        Intrinsics.checkNotNullParameter(notificationKey, "notificationKey");
        String str = zzess.zza;
        if (Log.isLoggable(str, 3)) {
            Iterator<String> it = StringsKt.chunked("Removing items for notification key: ".concat(String.valueOf(notificationKey)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Iterator it2 = this.zza.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            String str2 = (String) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            zzesq zzesqVar = (zzesq) value;
            if (zzesqVar.zzc().contains(notificationKey)) {
                zzesqVar.zzc().remove(notificationKey);
                if (zzesqVar.zzc().isEmpty()) {
                    String str3 = zzess.zza;
                    if (Log.isLoggable(str3, 4)) {
                        Iterator<String> it3 = StringsKt.chunked("remove action ".concat(String.valueOf(str2)), 4064 - str3.length()).iterator();
                        while (it3.hasNext()) {
                            Log.i(str3, it3.next());
                        }
                    }
                    synchronized (this.zzd) {
                    }
                    it2.remove();
                } else {
                    String str4 = zzess.zza;
                    if (Log.isLoggable(str4, 3)) {
                        ArraySet arraySetZzc = zzesqVar.zzc();
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 39 + arraySetZzc.toString().length());
                        sb.append("Not removing action ");
                        sb.append(str2);
                        sb.append(", associated with: ");
                        sb.append(arraySetZzc);
                        Iterator<String> it4 = StringsKt.chunked(sb.toString(), 4064 - str4.length()).iterator();
                        while (it4.hasNext()) {
                            Log.d(str4, it4.next());
                        }
                    }
                }
            }
        }
    }

    public final String zzh(PendingIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return (String) this.zzb.get(intent);
    }
}
