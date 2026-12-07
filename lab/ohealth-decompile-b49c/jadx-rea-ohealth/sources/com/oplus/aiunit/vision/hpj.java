package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class hpj implements zoj {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSnoreOsaSummarize> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSnoreOsaSummarize> c = new b();

    public class a extends EntityInsertAdapter<DBSnoreOsaSummarize> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSnoreOsaSummarize dBSnoreOsaSummarize) {
            if (dBSnoreOsaSummarize.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreOsaSummarize.getSsoid());
            }
            if (dBSnoreOsaSummarize.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSnoreOsaSummarize.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(3, dBSnoreOsaSummarize.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBSnoreOsaSummarize.getRecordStartTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBSnoreOsaSummarize.getRecordEndTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBSnoreOsaSummarize.getResultCode());
            sQLiteStatement.mo4744bindDouble(7, dBSnoreOsaSummarize.getAi());
            sQLiteStatement.mo4744bindDouble(8, dBSnoreOsaSummarize.getRei());
            sQLiteStatement.mo4745bindLong(9, dBSnoreOsaSummarize.getSnoreNum());
            sQLiteStatement.mo4745bindLong(10, dBSnoreOsaSummarize.getValidSignalLen());
            sQLiteStatement.mo4744bindDouble(11, dBSnoreOsaSummarize.getSnoreFreq());
            sQLiteStatement.mo4745bindLong(12, dBSnoreOsaSummarize.getTotalSignalLen());
            sQLiteStatement.mo4744bindDouble(13, dBSnoreOsaSummarize.getMeanRespRate());
            if (dBSnoreOsaSummarize.getSnoreFeats() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBSnoreOsaSummarize.getSnoreFeats());
            }
            sQLiteStatement.mo4745bindLong(15, dBSnoreOsaSummarize.getSilencedRatio());
            sQLiteStatement.mo4745bindLong(16, dBSnoreOsaSummarize.getSilencedTime());
            sQLiteStatement.mo4745bindLong(17, dBSnoreOsaSummarize.getAudioStates());
            sQLiteStatement.mo4745bindLong(18, dBSnoreOsaSummarize.getSyncStatus());
            sQLiteStatement.mo4745bindLong(19, dBSnoreOsaSummarize.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(20, dBSnoreOsaSummarize.getDisplay());
            sQLiteStatement.mo4745bindLong(21, dBSnoreOsaSummarize.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSnoreOsaSummarize` (`ssoid`,`data_client`,`data_created_timestamp`,`record_start_timestamp`,`record_end_timestamp`,`result_code`,`ai`,`rei`,`snore_num`,`valid_signal_len`,`snore_freq`,`total_signal_len`,`mean_resp_rate`,`snore_features`,`silenced_ratio`,`silenced_time`,`audio_states`,`sync_status`,`modified_timestamp`,`display`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSnoreOsaSummarize> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSnoreOsaSummarize dBSnoreOsaSummarize) {
            if (dBSnoreOsaSummarize.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreOsaSummarize.getSsoid());
            }
            if (dBSnoreOsaSummarize.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSnoreOsaSummarize.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(3, dBSnoreOsaSummarize.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBSnoreOsaSummarize.getRecordStartTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBSnoreOsaSummarize.getRecordEndTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBSnoreOsaSummarize.getResultCode());
            sQLiteStatement.mo4744bindDouble(7, dBSnoreOsaSummarize.getAi());
            sQLiteStatement.mo4744bindDouble(8, dBSnoreOsaSummarize.getRei());
            sQLiteStatement.mo4745bindLong(9, dBSnoreOsaSummarize.getSnoreNum());
            sQLiteStatement.mo4745bindLong(10, dBSnoreOsaSummarize.getValidSignalLen());
            sQLiteStatement.mo4744bindDouble(11, dBSnoreOsaSummarize.getSnoreFreq());
            sQLiteStatement.mo4745bindLong(12, dBSnoreOsaSummarize.getTotalSignalLen());
            sQLiteStatement.mo4744bindDouble(13, dBSnoreOsaSummarize.getMeanRespRate());
            if (dBSnoreOsaSummarize.getSnoreFeats() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBSnoreOsaSummarize.getSnoreFeats());
            }
            sQLiteStatement.mo4745bindLong(15, dBSnoreOsaSummarize.getSilencedRatio());
            sQLiteStatement.mo4745bindLong(16, dBSnoreOsaSummarize.getSilencedTime());
            sQLiteStatement.mo4745bindLong(17, dBSnoreOsaSummarize.getAudioStates());
            sQLiteStatement.mo4745bindLong(18, dBSnoreOsaSummarize.getSyncStatus());
            sQLiteStatement.mo4745bindLong(19, dBSnoreOsaSummarize.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(20, dBSnoreOsaSummarize.getDisplay());
            sQLiteStatement.mo4745bindLong(21, dBSnoreOsaSummarize.getUpdated());
            if (dBSnoreOsaSummarize.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBSnoreOsaSummarize.getSsoid());
            }
            if (dBSnoreOsaSummarize.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBSnoreOsaSummarize.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(24, dBSnoreOsaSummarize.getDataCreatedTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSnoreOsaSummarize` SET `ssoid` = ?,`data_client` = ?,`data_created_timestamp` = ?,`record_start_timestamp` = ?,`record_end_timestamp` = ?,`result_code` = ?,`ai` = ?,`rei` = ?,`snore_num` = ?,`valid_signal_len` = ?,`snore_freq` = ?,`total_signal_len` = ?,`mean_resp_rate` = ?,`snore_features` = ?,`silenced_ratio` = ?,`silenced_time` = ?,`audio_states` = ?,`sync_status` = ?,`modified_timestamp` = ?,`display` = ?,`updated` = ? WHERE `ssoid` = ? AND `data_client` = ? AND `data_created_timestamp` = ?";
        }
    }

    public hpj(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List d(String str, long j, long j2, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreOsaSummarize where ssoid = ? and data_created_timestamp between ? and ? and display = ? order by  case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            long j3 = i2;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            sQLiteStatementPrepare.mo4745bindLong(7, i3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "result_code");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.AI);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.REI);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_NUM);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.VALID_SIGNAL_LEN);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_FREQ);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_signal_len");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.MEAN_RESP_RATE);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_FEATURES);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_RATIO);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_TIME);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.AUDIO_STATES);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                long j4 = sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                long j5 = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                long j6 = sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                int i8 = columnIndexOrThrow5;
                int i9 = columnIndexOrThrow16;
                int i10 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i9;
                int i11 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i10;
                int i12 = columnIndexOrThrow;
                int i13 = columnIndexOrThrow20;
                int i14 = columnIndexOrThrow21;
                arrayList.add(new DBSnoreOsaSummarize(text, text2, j4, j5, j6, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow7), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow13), sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14), (int) sQLiteStatementPrepare.getLong(i6), (int) sQLiteStatementPrepare.getLong(i9), (int) sQLiteStatementPrepare.getLong(i10), (int) sQLiteStatementPrepare.getLong(i11), sQLiteStatementPrepare.getLong(columnIndexOrThrow19), (int) sQLiteStatementPrepare.getLong(i13), (int) sQLiteStatementPrepare.getLong(i14)));
                columnIndexOrThrow = i12;
                columnIndexOrThrow18 = i11;
                columnIndexOrThrow20 = i13;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow21 = i14;
                columnIndexOrThrow5 = i8;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow3 = i5;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List g(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, data_client, data_created_timestamp, record_start_timestamp, record_end_timestamp, result_code, ai, rei, snore_num, valid_signal_len, snore_freq, total_signal_len, mean_resp_rate, snore_features, silenced_ratio, silenced_time, audio_states, sync_status, modified_timestamp, display, updated from DBSnoreOsaSummarize where ssoid = ? and (sync_status = 0 or updated = 1) and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
        int i3 = 1;
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            int i4 = 3;
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            long j3 = i;
            int i5 = 4;
            sQLiteStatementPrepare.mo4745bindLong(4, j3);
            int i6 = 5;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            int i7 = 6;
            sQLiteStatementPrepare.mo4745bindLong(6, i2);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBSnoreOsaSummarize(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3), sQLiteStatementPrepare.getLong(2), sQLiteStatementPrepare.getLong(i4), sQLiteStatementPrepare.getLong(i5), (int) sQLiteStatementPrepare.getLong(i6), (float) sQLiteStatementPrepare.getDouble(i7), (float) sQLiteStatementPrepare.getDouble(7), (int) sQLiteStatementPrepare.getLong(8), (int) sQLiteStatementPrepare.getLong(9), (float) sQLiteStatementPrepare.getDouble(10), (int) sQLiteStatementPrepare.getLong(11), (float) sQLiteStatementPrepare.getDouble(12), sQLiteStatementPrepare.isNull(13) ? null : sQLiteStatementPrepare.getText(13), (int) sQLiteStatementPrepare.getLong(14), (int) sQLiteStatementPrepare.getLong(15), (int) sQLiteStatementPrepare.getLong(16), (int) sQLiteStatementPrepare.getLong(17), sQLiteStatementPrepare.getLong(18), (int) sQLiteStatementPrepare.getLong(19), (int) sQLiteStatementPrepare.getLong(20)));
                i3 = 1;
                i4 = 3;
                i5 = 4;
                i6 = 5;
                i7 = 6;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List i(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreOsaSummarize where ssoid = ? and data_created_timestamp between ? and ? and display = ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            long j3 = i2;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "result_code");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.AI);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.REI);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_NUM);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.VALID_SIGNAL_LEN);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_FREQ);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_signal_len");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.MEAN_RESP_RATE);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_FEATURES);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_RATIO);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_TIME);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.AUDIO_STATES);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                long j4 = sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                long j5 = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                long j6 = sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                int i5 = columnIndexOrThrow15;
                int i6 = columnIndexOrThrow4;
                int i7 = columnIndexOrThrow5;
                int i8 = columnIndexOrThrow16;
                int i9 = columnIndexOrThrow17;
                int i10 = columnIndexOrThrow18;
                int i11 = columnIndexOrThrow19;
                int i12 = columnIndexOrThrow;
                int i13 = columnIndexOrThrow20;
                int i14 = columnIndexOrThrow21;
                arrayList.add(new DBSnoreOsaSummarize(text, text2, j4, j5, j6, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow7), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow13), sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14), (int) sQLiteStatementPrepare.getLong(i5), (int) sQLiteStatementPrepare.getLong(i8), (int) sQLiteStatementPrepare.getLong(i9), (int) sQLiteStatementPrepare.getLong(i10), sQLiteStatementPrepare.getLong(i11), (int) sQLiteStatementPrepare.getLong(i13), (int) sQLiteStatementPrepare.getLong(i14)));
                columnIndexOrThrow = i12;
                columnIndexOrThrow19 = i11;
                columnIndexOrThrow20 = i13;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow18 = i10;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow21 = i14;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow5 = i7;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long k(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSnoreOsaSummarize where ssoid = ? and modified_timestamp between ? and ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List m(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreOsaSummarize where ssoid = ? and data_created_timestamp >= ? and ? order by data_created_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "result_code");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.AI);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.REI);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_NUM);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.VALID_SIGNAL_LEN);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_FREQ);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_signal_len");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.MEAN_RESP_RATE);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_FEATURES);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_RATIO);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_TIME);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.AUDIO_STATES);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                long j3 = sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                long j4 = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                long j5 = sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                int i3 = columnIndexOrThrow15;
                int i4 = columnIndexOrThrow4;
                int i5 = columnIndexOrThrow5;
                int i6 = columnIndexOrThrow16;
                int i7 = columnIndexOrThrow17;
                int i8 = columnIndexOrThrow18;
                int i9 = columnIndexOrThrow19;
                int i10 = columnIndexOrThrow;
                int i11 = columnIndexOrThrow20;
                int i12 = columnIndexOrThrow21;
                arrayList.add(new DBSnoreOsaSummarize(text, text2, j3, j4, j5, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow7), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow13), sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14), (int) sQLiteStatementPrepare.getLong(i3), (int) sQLiteStatementPrepare.getLong(i6), (int) sQLiteStatementPrepare.getLong(i7), (int) sQLiteStatementPrepare.getLong(i8), sQLiteStatementPrepare.getLong(i9), (int) sQLiteStatementPrepare.getLong(i11), (int) sQLiteStatementPrepare.getLong(i12)));
                columnIndexOrThrow = i10;
                columnIndexOrThrow19 = i9;
                columnIndexOrThrow20 = i11;
                columnIndexOrThrow4 = i4;
                columnIndexOrThrow15 = i3;
                columnIndexOrThrow16 = i6;
                columnIndexOrThrow17 = i7;
                columnIndexOrThrow18 = i8;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow5 = i5;
                columnIndexOrThrow21 = i12;
                columnIndexOrThrow3 = i2;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> o() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.zoj
    public List<Long> a(final List<DBSnoreOsaSummarize> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.dpj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.zoj
    public int b(final List<DBSnoreOsaSummarize> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.cpj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.zoj
    public List<DBSnoreOsaSummarize> c(final String str, final long j, final long j2, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.apj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hpj.d(str, j, j2, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.zoj
    public List<DBSnoreOsaSummarize> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.epj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hpj.g(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.zoj
    public List<DBSnoreOsaSummarize> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fpj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hpj.m(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.zoj
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gpj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hpj.k(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.zoj
    public List<DBSnoreOsaSummarize> l(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bpj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hpj.i(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List p(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer q(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }
}
