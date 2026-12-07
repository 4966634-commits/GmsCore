package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes3.dex */
public final class zzfcs implements zzfcn {
    private final RoomDatabase zza;
    private final EntityInsertAdapter zzb = new zzfco(this);

    public zzfcs(@NonNull RoomDatabase roomDatabase) {
        this.zza = roomDatabase;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfcn
    public final void zza(final zzfcm zzfcmVar) {
        DBUtil.performBlocking(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfcr
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) throws Exception {
                this.zza.zzd(zzfcmVar, (SQLiteConnection) obj);
                return null;
            }
        });
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfcn
    public final Flow zzb() {
        zzfcp zzfcpVar = zzfcp.zza;
        return FlowUtil.createFlow(this.zza, false, new String[]{"AppEntry"}, zzfcpVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfcn
    public final zzfcm zzc(final String str, final boolean z) {
        return (zzfcm) DBUtil.performBlocking(this.zza, true, false, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfcq
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                zzfcm zzfcmVar;
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * FROM AppEntry WHERE package_name == ? AND is_work_profile == ?");
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.mo4745bindLong(2, z ? 1L : 0L);
                    int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.PACKAGE_NAME);
                    int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "is_work_profile");
                    int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_notified_time");
                    int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "t_count");
                    int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "t_minus_1_count");
                    int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "t_minus_2_count");
                    int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "t_minus_3_count");
                    int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "t_minus_4_count");
                    int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "t_minus_5_count");
                    int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "t_minus_6_count");
                    if (sQLiteStatementPrepare.step()) {
                        zzfcmVar = new zzfcm(sQLiteStatementPrepare.getText(columnIndexOrThrow), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2)) != 0, sQLiteStatementPrepare.getLong(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                    } else {
                        zzfcmVar = null;
                    }
                    return zzfcmVar;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        });
    }

    public final /* synthetic */ Object zzd(zzfcm zzfcmVar, SQLiteConnection sQLiteConnection) throws Exception {
        this.zzb.insert(sQLiteConnection, (SQLiteConnection) zzfcmVar);
        return null;
    }
}
