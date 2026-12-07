package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.sqlite.SQLiteStatement;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzdcp extends EntityInsertAdapter {
    public zzdcp(zzdcw zzdcwVar) {
        Objects.requireNonNull(zzdcwVar);
    }

    @Override // androidx.room.EntityInsertAdapter
    public final /* synthetic */ void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull Object obj) {
        zzdcn zzdcnVar = (zzdcn) obj;
        sQLiteStatement.mo4747bindText(1, zzdcnVar.zzb);
        sQLiteStatement.mo4745bindLong(2, zzdcnVar.zzc);
        sQLiteStatement.mo4747bindText(3, zzdcnVar.zzd);
        sQLiteStatement.mo4747bindText(4, zzdcnVar.zze);
        sQLiteStatement.mo4745bindLong(5, zzdcnVar.zzf ? 1L : 0L);
        sQLiteStatement.mo4745bindLong(6, zzdcnVar.zzg);
        sQLiteStatement.mo4747bindText(7, zzdcnVar.zzh);
    }

    @Override // androidx.room.EntityInsertAdapter
    @NonNull
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `EsimProfileCache` (`iccid`,`carrier_id`,`carrier_name`,`mcc_mnc`,`enabled`,`downloadStatus`,`peer_id`) VALUES (?,?,?,?,?,?,?)";
    }
}
