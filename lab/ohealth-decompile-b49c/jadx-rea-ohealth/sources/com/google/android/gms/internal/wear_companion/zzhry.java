package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.sqlite.SQLiteStatement;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzhry extends EntityDeleteOrUpdateAdapter {
    final /* synthetic */ zzhsj zza;

    public zzhry(zzhsj zzhsjVar) {
        Objects.requireNonNull(zzhsjVar);
        this.zza = zzhsjVar;
    }

    @Override // androidx.room.EntityDeleteOrUpdateAdapter
    public final /* synthetic */ void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull Object obj) {
        zzhrr zzhrrVar = (zzhrr) obj;
        String str = zzhrrVar.zza;
        sQLiteStatement.mo4747bindText(1, str);
        sQLiteStatement.mo4747bindText(2, this.zza.zzo(zzhrrVar.zzb));
        sQLiteStatement.mo4747bindText(3, str);
    }

    @Override // androidx.room.EntityDeleteOrUpdateAdapter
    @NonNull
    public final String createQuery() {
        return "UPDATE OR ABORT `watch_setup_status` SET `address` = ?,`last_received_status` = ? WHERE `address` = ?";
    }
}
