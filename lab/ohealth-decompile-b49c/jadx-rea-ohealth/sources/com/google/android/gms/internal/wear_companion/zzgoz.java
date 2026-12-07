package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.sqlite.SQLiteStatement;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzgoz extends EntityInsertAdapter {
    final /* synthetic */ zzgpe zza;

    public zzgoz(zzgpe zzgpeVar) {
        Objects.requireNonNull(zzgpeVar);
        this.zza = zzgpeVar;
    }

    @Override // androidx.room.EntityInsertAdapter
    public final /* synthetic */ void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull Object obj) {
        String str;
        zzgpf zzgpfVar = (zzgpf) obj;
        sQLiteStatement.mo4747bindText(1, zzgpfVar.zza);
        ConnectionType connectionType = zzgpfVar.zzb;
        int i = zzgpa.zza[connectionType.ordinal()];
        if (i == 1) {
            str = "TETHERED";
        } else if (i == 2) {
            str = "UNTETHERED";
        } else {
            if (i != 3) {
                throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: ".concat(String.valueOf(connectionType)));
            }
            str = "RESTRICTED";
        }
        sQLiteStatement.mo4747bindText(2, str);
    }

    @Override // androidx.room.EntityInsertAdapter
    @NonNull
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `connection_type` (`address`,`connection_type`) VALUES (?,?)";
    }
}
