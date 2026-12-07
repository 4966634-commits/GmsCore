package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes3.dex */
public final class zzagb {
    private final DataMap zza = new DataMap();

    private zzagb() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzagc zza() {
        return new zzagc(this.zza);
    }

    public final zzagb zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public final zzagb zzc(String str) {
        this.zza.putString(Constants.EXTRA_INTENT_ACTION, str);
        return this;
    }

    public final zzagb zzd(String str) {
        this.zza.putString("uri_data", str);
        return this;
    }

    public final zzagb zze(String str) {
        this.zza.putString(DBTableConstants.DisturbSleep.PACKAGE_NAME, str);
        return this;
    }

    public final zzagb zzf(String str) {
        this.zza.putString("mime_type", str);
        return this;
    }

    public final zzagb zzg(zzaga zzagaVar) {
        this.zza.putDataMap("extras", zzagaVar.zza);
        return this;
    }

    public final zzagb zzh(zzagh zzaghVar) {
        this.zza.putInt("start_mode", zzaghVar.zza());
        return this;
    }

    public /* synthetic */ zzagb(byte[] bArr) {
    }
}
