package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes3.dex */
public final class zzagc {
    final DataMap zza;

    public zzagc(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzagb zzb() {
        return new zzagb(null);
    }

    public static zzagc zzc(byte[] bArr) {
        return new zzagc(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzagc) {
            return this.zza.equals(((zzagc) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final byte[] zza() {
        return this.zza.toByteArray();
    }

    public final boolean zzd() {
        return this.zza.containsKey(Constants.EXTRA_INTENT_ACTION);
    }

    public final String zze() {
        return this.zza.getString(Constants.EXTRA_INTENT_ACTION, "");
    }

    public final boolean zzf() {
        return this.zza.containsKey("uri_data");
    }

    public final String zzg() {
        return this.zza.getString("uri_data", "");
    }

    public final boolean zzh() {
        return this.zza.containsKey(DBTableConstants.DisturbSleep.PACKAGE_NAME);
    }

    public final String zzi() {
        return this.zza.getString(DBTableConstants.DisturbSleep.PACKAGE_NAME, "");
    }

    public final boolean zzj() {
        return this.zza.containsKey("mime_type");
    }

    public final String zzk() {
        return this.zza.getString("mime_type", "");
    }

    public final String zzl() {
        return this.zza.getString("com.google.android.clockwork.actions.RpcWithCallback.invocation_id", "");
    }

    public final boolean zzm() {
        return this.zza.containsKey("extras");
    }

    public final zzaga zzn() {
        return new zzaga(this.zza.getDataMap("extras"));
    }

    public final zzafx zzo() {
        return new zzafx(this.zza.getDataMap("activity_options"));
    }

    public final zzagh zzp() {
        int i = this.zza.getInt("start_mode", 0);
        zzagh zzaghVar = zzagh.ACTIVITY;
        zzagh zzaghVar2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : zzagh.ACTIVITY_THIRD_PARTY : zzagh.WEBVIEW : zzagh.SERVICE : zzagh.BROADCAST : zzagh.ACTIVITY;
        return zzaghVar2 != null ? zzaghVar2 : zzagh.ACTIVITY;
    }
}
