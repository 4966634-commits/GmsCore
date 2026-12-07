package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.sqlite.SQLiteStatement;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzfco extends EntityInsertAdapter {
    public zzfco(zzfcs zzfcsVar) {
        Objects.requireNonNull(zzfcsVar);
    }

    @Override // androidx.room.EntityInsertAdapter
    public final /* synthetic */ void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull Object obj) {
        zzfcm zzfcmVar = (zzfcm) obj;
        sQLiteStatement.mo4747bindText(1, zzfcmVar.zza);
        sQLiteStatement.mo4745bindLong(2, zzfcmVar.zzb ? 1L : 0L);
        sQLiteStatement.mo4745bindLong(3, zzfcmVar.zzc);
        sQLiteStatement.mo4745bindLong(4, zzfcmVar.zzd);
        sQLiteStatement.mo4745bindLong(5, zzfcmVar.zze);
        sQLiteStatement.mo4745bindLong(6, zzfcmVar.zzf);
        sQLiteStatement.mo4745bindLong(7, zzfcmVar.zzg);
        sQLiteStatement.mo4745bindLong(8, zzfcmVar.zzh);
        sQLiteStatement.mo4745bindLong(9, zzfcmVar.zzi);
        sQLiteStatement.mo4745bindLong(10, zzfcmVar.zzj);
    }

    @Override // androidx.room.EntityInsertAdapter
    @NonNull
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `AppEntry` (`package_name`,`is_work_profile`,`last_notified_time`,`t_count`,`t_minus_1_count`,`t_minus_2_count`,`t_minus_3_count`,`t_minus_4_count`,`t_minus_5_count`,`t_minus_6_count`) VALUES (?,?,?,?,?,?,?,?,?,?)";
    }
}
