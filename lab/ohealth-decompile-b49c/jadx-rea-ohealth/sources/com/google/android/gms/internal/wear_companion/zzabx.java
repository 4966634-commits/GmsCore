package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class zzabx {
    private final DataMap zza = new DataMap();

    private zzabx() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzaby zza() {
        return new zzaby(this.zza);
    }

    public final zzabx zzb(String str) {
        this.zza.putString("title_html", str);
        return this;
    }

    public final zzabx zzc(String str) {
        this.zza.putString("intent_id", str);
        return this;
    }

    public final zzabx zzd(boolean z) {
        this.zza.putBoolean("allow_generated_replies", z);
        return this;
    }

    public final zzabx zze(boolean z) {
        this.zza.putBoolean("action_inline", z);
        return this;
    }

    public final zzabx zzf(boolean z) {
        this.zza.putBoolean("remote_content_intent", z);
        return this;
    }

    public final zzabx zzg(zzadt zzadtVar) {
        this.zza.putDataMap("remote_intent", zzadtVar.zza);
        return this;
    }

    public final zzabx zzh(Iterable iterable) {
        ArrayList<DataMap> arrayList = new ArrayList<>();
        DataMap dataMap = this.zza;
        if (dataMap.containsKey("remote_inputs") && dataMap.getDataMapArrayList("remote_inputs").size() > 0) {
            arrayList.addAll(dataMap.getDataMapArrayList("remote_inputs"));
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzadi) it.next()).zza);
        }
        dataMap.putDataMapArrayList("remote_inputs", arrayList);
        return this;
    }

    public /* synthetic */ zzabx(byte[] bArr) {
    }
}
