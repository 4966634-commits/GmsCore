package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class gwl implements uvl {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSunshineStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSunshineStat> c = new b();

    public class a extends EntityInsertAdapter<DBSunshineStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSunshineStat dBSunshineStat) {
            if (dBSunshineStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSunshineStat.getSsoid());
            }
            if (dBSunshineStat.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSunshineStat.getDataClient());
            }
            if (dBSunshineStat.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSunshineStat.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(4, dBSunshineStat.getDate());
            sQLiteStatement.mo4745bindLong(5, dBSunshineStat.getTotalDuration());
            sQLiteStatement.mo4745bindLong(6, dBSunshineStat.getTargetDuration());
            sQLiteStatement.mo4745bindLong(7, dBSunshineStat.getVitaminD());
            sQLiteStatement.mo4745bindLong(8, dBSunshineStat.getVitaminDIngestion());
            sQLiteStatement.mo4745bindLong(9, dBSunshineStat.getVitaminDIngestionTime());
            sQLiteStatement.mo4745bindLong(10, dBSunshineStat.getAvgVD());
            sQLiteStatement.mo4745bindLong(11, dBSunshineStat.getGoalComplete());
            sQLiteStatement.mo4745bindLong(12, dBSunshineStat.getFavoriteTime());
            sQLiteStatement.mo4745bindLong(13, dBSunshineStat.getSunshineType());
            sQLiteStatement.mo4745bindLong(14, dBSunshineStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(15, dBSunshineStat.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSunshineStat` (`ssoid`,`data_client`,`client_model`,`date`,`total_duration`,`target_duration`,`vitamin_d`,`vitamin_d_ingestion`,`vitamin_d_ingestion_time`,`avg_v_d`,`goal_complete`,`favorite_time`,`sunshine_type`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSunshineStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSunshineStat dBSunshineStat) {
            if (dBSunshineStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSunshineStat.getSsoid());
            }
            if (dBSunshineStat.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSunshineStat.getDataClient());
            }
            if (dBSunshineStat.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSunshineStat.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(4, dBSunshineStat.getDate());
            sQLiteStatement.mo4745bindLong(5, dBSunshineStat.getTotalDuration());
            sQLiteStatement.mo4745bindLong(6, dBSunshineStat.getTargetDuration());
            sQLiteStatement.mo4745bindLong(7, dBSunshineStat.getVitaminD());
            sQLiteStatement.mo4745bindLong(8, dBSunshineStat.getVitaminDIngestion());
            sQLiteStatement.mo4745bindLong(9, dBSunshineStat.getVitaminDIngestionTime());
            sQLiteStatement.mo4745bindLong(10, dBSunshineStat.getAvgVD());
            sQLiteStatement.mo4745bindLong(11, dBSunshineStat.getGoalComplete());
            sQLiteStatement.mo4745bindLong(12, dBSunshineStat.getFavoriteTime());
            sQLiteStatement.mo4745bindLong(13, dBSunshineStat.getSunshineType());
            sQLiteStatement.mo4745bindLong(14, dBSunshineStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(15, dBSunshineStat.getModifiedTimestamp());
            if (dBSunshineStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBSunshineStat.getSsoid());
            }
            if (dBSunshineStat.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBSunshineStat.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(18, dBSunshineStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSunshineStat` SET `ssoid` = ?,`data_client` = ?,`client_model` = ?,`date` = ?,`total_duration` = ?,`target_duration` = ?,`vitamin_d` = ?,`vitamin_d_ingestion` = ?,`vitamin_d_ingestion_time` = ?,`avg_v_d` = ?,`goal_complete` = ?,`favorite_time` = ?,`sunshine_type` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `data_client` = ? AND `date` = ?";
        }
    }

    public gwl(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List g(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSunshineStat where ssoid = ? and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            sQLiteStatementPrepare.mo4745bindLong(6, i4);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.TARGET_DURATION);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.VITAMIN_D);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vitamin_d_ingestion");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.VITAMIN_D_INGESTION_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.AVG_V_D);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.GOAL_COMPLETE);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.FAVORITE_TIME);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.SUNSHINE_TYPE);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i7 = columnIndexOrThrow15;
                arrayList.add(new DBSunshineStat(text, text2, text3, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), sQLiteStatementPrepare.getLong(i7)));
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow3 = i6;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List h(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, data_client, client_model, date, total_duration, target_duration, vitamin_d, vitamin_d_ingestion, vitamin_d_ingestion_time, avg_v_d, goal_complete, favorite_time, sunshine_type, sync_status, modified_timestamp from DBSunshineStat where ssoid = ? and sync_status = 0 and (total_duration > 0 or target_duration > 0) and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
        int i5 = 1;
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int i6 = 3;
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            int i7 = 4;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            int i8 = 5;
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            int i9 = 6;
            sQLiteStatementPrepare.mo4745bindLong(6, i4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new DBSunshineStat(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5), sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2), (int) sQLiteStatementPrepare.getLong(i6), (int) sQLiteStatementPrepare.getLong(i7), (int) sQLiteStatementPrepare.getLong(i8), (int) sQLiteStatementPrepare.getLong(i9), (int) sQLiteStatementPrepare.getLong(7), sQLiteStatementPrepare.getLong(8), (int) sQLiteStatementPrepare.getLong(9), (int) sQLiteStatementPrepare.getLong(10), (int) sQLiteStatementPrepare.getLong(11), (int) sQLiteStatementPrepare.getLong(12), (int) sQLiteStatementPrepare.getLong(13), sQLiteStatementPrepare.getLong(14)));
                arrayList = arrayList2;
                i5 = 1;
                i6 = 3;
                i7 = 4;
                i8 = 5;
                i9 = 6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List k(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSunshineStat where ssoid = ? and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.TARGET_DURATION);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.VITAMIN_D);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vitamin_d_ingestion");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.VITAMIN_D_INGESTION_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.AVG_V_D);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.GOAL_COMPLETE);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.FAVORITE_TIME);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.SUNSHINE_TYPE);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i6 = columnIndexOrThrow15;
                arrayList.add(new DBSunshineStat(text, text2, text3, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), sQLiteStatementPrepare.getLong(i6)));
                columnIndexOrThrow2 = i4;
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

    public static /* synthetic */ List o(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSunshineStat where ssoid = ? and date = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.TARGET_DURATION);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.VITAMIN_D);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vitamin_d_ingestion");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.VITAMIN_D_INGESTION_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.AVG_V_D);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.GOAL_COMPLETE);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.FAVORITE_TIME);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.SUNSHINE_TYPE);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i4 = columnIndexOrThrow15;
                arrayList.add(new DBSunshineStat(text, text2, text3, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), sQLiteStatementPrepare.getLong(i4)));
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow3 = i3;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List q(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSunshineStat where ssoid = ? and date = ? and target_duration > 0");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.TARGET_DURATION);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.VITAMIN_D);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vitamin_d_ingestion");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.VITAMIN_D_INGESTION_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.AVG_V_D);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.GOAL_COMPLETE);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.FAVORITE_TIME);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.SUNSHINE_TYPE);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i4 = columnIndexOrThrow15;
                arrayList.add(new DBSunshineStat(text, text2, text3, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), sQLiteStatementPrepare.getLong(i4)));
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow3 = i3;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer r(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSunshineStat where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.step();
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List s(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            Iterator it = list.iterator();
            int i = 2;
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    sQLiteStatementPrepare.mo4746bindNull(i);
                } else {
                    sQLiteStatementPrepare.mo4745bindLong(i, r3.intValue());
                }
                i++;
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.TARGET_DURATION);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.VITAMIN_D);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vitamin_d_ingestion");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.VITAMIN_D_INGESTION_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.AVG_V_D);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.GOAL_COMPLETE);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.FAVORITE_TIME);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineStat.SUNSHINE_TYPE);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i4 = columnIndexOrThrow15;
                arrayList.add(new DBSunshineStat(text, text2, text3, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), sQLiteStatementPrepare.getLong(i4)));
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow3 = i3;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long u(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSunshineStat where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> x() {
        return Collections.EMPTY_LIST;
    }

    public final /* synthetic */ Integer A(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.uvl
    public List<Long> a(final List<DBSunshineStat> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.awl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.z(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.uvl
    public int b(final List<DBSunshineStat> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.vvl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.A(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.uvl
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.dwl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gwl.u(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.uvl
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ewl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gwl.r(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.uvl
    public List<DBSunshineStat> e(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fwl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gwl.q(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.uvl
    public List<DBSunshineStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wvl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gwl.h(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.uvl
    public List<DBSunshineStat> i(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.yvl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gwl.o(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.uvl
    public List<DBSunshineStat> j(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.cwl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.y(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.uvl
    public List<DBSunshineStat> l(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBSunshineStat where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list.size());
        sb.append(") and sync_status = 0");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xvl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gwl.s(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.uvl
    public List<DBSunshineStat> n(final String str, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zvl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gwl.k(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.uvl
    public List<DBSunshineStat> p(final String str, final int i, final int i2, final int i3, final int i4) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bwl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gwl.g(str, i, i2, i3, i4, (SQLiteConnection) obj);
            }
        });
    }

    public final DBSunshineStat w(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_client");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_model");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_duration");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSunshineStat.TARGET_DURATION);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSunshineStat.VITAMIN_D);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "vitamin_d_ingestion");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSunshineStat.VITAMIN_D_INGESTION_TIME);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSunshineStat.AVG_V_D);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSunshineStat.GOAL_COMPLETE);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSunshineStat.FAVORITE_TIME);
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSunshineStat.SUNSHINE_TYPE);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        String text = null;
        String text2 = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        String text3 = (columnIndex2 == -1 || sQLiteStatement.isNull(columnIndex2)) ? null : sQLiteStatement.getText(columnIndex2);
        if (columnIndex3 != -1 && !sQLiteStatement.isNull(columnIndex3)) {
            text = sQLiteStatement.getText(columnIndex3);
        }
        return new DBSunshineStat(text2, text3, text, columnIndex4 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex4), columnIndex5 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex5), columnIndex6 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex6), columnIndex7 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex7), columnIndex8 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex8), columnIndex9 == -1 ? 0L : sQLiteStatement.getLong(columnIndex9), columnIndex10 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex10), columnIndex11 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex11), columnIndex12 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex12), columnIndex13 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex13), columnIndex14 != -1 ? (int) sQLiteStatement.getLong(columnIndex14) : 0, columnIndex15 != -1 ? sQLiteStatement.getLong(columnIndex15) : 0L);
    }

    public final /* synthetic */ List y(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(w(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List z(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }
}
