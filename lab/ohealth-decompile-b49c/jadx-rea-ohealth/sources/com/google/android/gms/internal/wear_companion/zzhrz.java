package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.sqlite.SQLiteStatement;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzhrz extends EntityInsertAdapter {
    final /* synthetic */ zzhsj zza;

    public zzhrz(zzhsj zzhsjVar) {
        Objects.requireNonNull(zzhsjVar);
        this.zza = zzhsjVar;
    }

    @Override // androidx.room.EntityInsertAdapter
    public final /* synthetic */ void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull Object obj) {
        zzhrt zzhrtVar = (zzhrt) obj;
        sQLiteStatement.mo4747bindText(1, zzhrtVar.zza);
        sQLiteStatement.mo4747bindText(2, this.zza.zzn(zzhrtVar.zzb));
    }

    @Override // androidx.room.EntityInsertAdapter
    @NonNull
    public final String createQuery() {
        return "INSERT INTO `watch_setup_status` (`address`,`setup_status`) VALUES (?,?)";
    }
}
