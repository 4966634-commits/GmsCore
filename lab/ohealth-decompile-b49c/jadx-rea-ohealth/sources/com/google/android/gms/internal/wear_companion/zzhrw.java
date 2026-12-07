package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.sqlite.SQLiteStatement;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzhrw extends EntityInsertAdapter {
    final /* synthetic */ zzhsj zza;

    public zzhrw(zzhsj zzhsjVar) {
        Objects.requireNonNull(zzhsjVar);
        this.zza = zzhsjVar;
    }

    @Override // androidx.room.EntityInsertAdapter
    public final /* synthetic */ void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull Object obj) {
        zzhru zzhruVar = (zzhru) obj;
        sQLiteStatement.mo4747bindText(1, zzhruVar.zza);
        WatchSetupStatus watchSetupStatus = zzhruVar.zzb;
        zzhsj zzhsjVar = this.zza;
        sQLiteStatement.mo4747bindText(2, zzhsjVar.zzn(watchSetupStatus));
        sQLiteStatement.mo4747bindText(3, zzhsjVar.zzo(zzhruVar.zzc));
        sQLiteStatement.mo4747bindText(4, zzhsjVar.zzo(zzhruVar.zzd));
    }

    @Override // androidx.room.EntityInsertAdapter
    @NonNull
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `watch_setup_status` (`address`,`setup_status`,`last_sent_status`,`last_received_status`) VALUES (?,?,?,?)";
    }
}
