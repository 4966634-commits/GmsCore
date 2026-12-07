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
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class yej implements gej {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSleepDataStat> b = new a();
    public final EntityInsertAdapter<DBSleepDataStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSleepDataStat> d = new c();
    public final EntityDeleteOrUpdateAdapter<DBSleepDataStat> e = new d();

    public class a extends EntityInsertAdapter<DBSleepDataStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSleepDataStat dBSleepDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBSleepDataStat.getSleepDataStatId());
            if (dBSleepDataStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepDataStat.getClientDataId());
            }
            if (dBSleepDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSleepDataStat.getSsoid());
            }
            if (dBSleepDataStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSleepDataStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBSleepDataStat.getDate());
            if (dBSleepDataStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBSleepDataStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(7, dBSleepDataStat.getFallAsleep());
            sQLiteStatement.mo4745bindLong(8, dBSleepDataStat.getSleepOut());
            sQLiteStatement.mo4745bindLong(9, dBSleepDataStat.getTotalSleepTime());
            sQLiteStatement.mo4745bindLong(10, dBSleepDataStat.getTotalDeepSleepTime());
            sQLiteStatement.mo4745bindLong(11, dBSleepDataStat.getTotalLightlySleepTime());
            sQLiteStatement.mo4745bindLong(12, dBSleepDataStat.getTotalRemTime());
            sQLiteStatement.mo4745bindLong(13, dBSleepDataStat.getTotalWakeUpTime());
            if (dBSleepDataStat.getSleepScore() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4745bindLong(14, dBSleepDataStat.getSleepScore().intValue());
            }
            if (dBSleepDataStat.getCheckedSleepScore() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4745bindLong(15, dBSleepDataStat.getCheckedSleepScore().intValue());
            }
            if (dBSleepDataStat.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBSleepDataStat.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(17, dBSleepDataStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(18, dBSleepDataStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(19, dBSleepDataStat.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSleepDataStatTable` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`date`,`timezone`,`fall_asleep`,`sleep_out`,`total_sleep_time`,`total_deep_sleep_time`,`total_lightly_sleep_time`,`total_rem_time`,`total_wake_up_time`,`sleep_score`,`checked_sleep_score`,`metadata`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityInsertAdapter<DBSleepDataStat> {
        public b() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSleepDataStat dBSleepDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBSleepDataStat.getSleepDataStatId());
            if (dBSleepDataStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepDataStat.getClientDataId());
            }
            if (dBSleepDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSleepDataStat.getSsoid());
            }
            if (dBSleepDataStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSleepDataStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBSleepDataStat.getDate());
            if (dBSleepDataStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBSleepDataStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(7, dBSleepDataStat.getFallAsleep());
            sQLiteStatement.mo4745bindLong(8, dBSleepDataStat.getSleepOut());
            sQLiteStatement.mo4745bindLong(9, dBSleepDataStat.getTotalSleepTime());
            sQLiteStatement.mo4745bindLong(10, dBSleepDataStat.getTotalDeepSleepTime());
            sQLiteStatement.mo4745bindLong(11, dBSleepDataStat.getTotalLightlySleepTime());
            sQLiteStatement.mo4745bindLong(12, dBSleepDataStat.getTotalRemTime());
            sQLiteStatement.mo4745bindLong(13, dBSleepDataStat.getTotalWakeUpTime());
            if (dBSleepDataStat.getSleepScore() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4745bindLong(14, dBSleepDataStat.getSleepScore().intValue());
            }
            if (dBSleepDataStat.getCheckedSleepScore() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4745bindLong(15, dBSleepDataStat.getCheckedSleepScore().intValue());
            }
            if (dBSleepDataStat.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBSleepDataStat.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(17, dBSleepDataStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(18, dBSleepDataStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(19, dBSleepDataStat.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR IGNORE INTO `DBSleepDataStatTable` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`date`,`timezone`,`fall_asleep`,`sleep_out`,`total_sleep_time`,`total_deep_sleep_time`,`total_lightly_sleep_time`,`total_rem_time`,`total_wake_up_time`,`sleep_score`,`checked_sleep_score`,`metadata`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSleepDataStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSleepDataStat dBSleepDataStat) {
            if (dBSleepDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepDataStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSleepDataStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSleepDataStatTable` WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public class d extends EntityDeleteOrUpdateAdapter<DBSleepDataStat> {
        public d() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSleepDataStat dBSleepDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBSleepDataStat.getSleepDataStatId());
            if (dBSleepDataStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepDataStat.getClientDataId());
            }
            if (dBSleepDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSleepDataStat.getSsoid());
            }
            if (dBSleepDataStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSleepDataStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBSleepDataStat.getDate());
            if (dBSleepDataStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBSleepDataStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(7, dBSleepDataStat.getFallAsleep());
            sQLiteStatement.mo4745bindLong(8, dBSleepDataStat.getSleepOut());
            sQLiteStatement.mo4745bindLong(9, dBSleepDataStat.getTotalSleepTime());
            sQLiteStatement.mo4745bindLong(10, dBSleepDataStat.getTotalDeepSleepTime());
            sQLiteStatement.mo4745bindLong(11, dBSleepDataStat.getTotalLightlySleepTime());
            sQLiteStatement.mo4745bindLong(12, dBSleepDataStat.getTotalRemTime());
            sQLiteStatement.mo4745bindLong(13, dBSleepDataStat.getTotalWakeUpTime());
            if (dBSleepDataStat.getSleepScore() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4745bindLong(14, dBSleepDataStat.getSleepScore().intValue());
            }
            if (dBSleepDataStat.getCheckedSleepScore() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4745bindLong(15, dBSleepDataStat.getCheckedSleepScore().intValue());
            }
            if (dBSleepDataStat.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBSleepDataStat.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(17, dBSleepDataStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(18, dBSleepDataStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(19, dBSleepDataStat.getUpdated());
            if (dBSleepDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBSleepDataStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(21, dBSleepDataStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSleepDataStatTable` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`date` = ?,`timezone` = ?,`fall_asleep` = ?,`sleep_out` = ?,`total_sleep_time` = ?,`total_deep_sleep_time` = ?,`total_lightly_sleep_time` = ?,`total_rem_time` = ?,`total_wake_up_time` = ?,`sleep_score` = ?,`checked_sleep_score` = ?,`metadata` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public yej(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List A(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        int i4;
        Integer numValueOf;
        int i5;
        Integer numValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepDataStatTable where ssoid = ? and date between ? and ? order by date desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            sQLiteStatementPrepare.mo4745bindLong(4, i3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fall_asleep");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_out");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_deep_sleep_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_lightly_sleep_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_rem_time");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_wake_up_time");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_score");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.CHECKED_SLEEP_SCORE);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleepDataStat dBSleepDataStat = new DBSleepDataStat();
                int i6 = columnIndexOrThrow13;
                int i7 = columnIndexOrThrow14;
                dBSleepDataStat.setSleepDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleepDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleepDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSleepDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleepDataStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSleepDataStat.setFallAsleep(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleepDataStat.setSleepOut(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleepDataStat.setTotalSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleepDataStat.setTotalDeepSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSleepDataStat.setTotalLightlySleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepDataStat.setTotalRemTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i8 = columnIndexOrThrow2;
                int i9 = columnIndexOrThrow3;
                dBSleepDataStat.setTotalWakeUpTime(sQLiteStatementPrepare.getLong(i6));
                if (sQLiteStatementPrepare.isNull(i7)) {
                    i4 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i4 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i7));
                }
                dBSleepDataStat.setSleepScore(numValueOf);
                int i10 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i10)) {
                    i5 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i5 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i10));
                }
                dBSleepDataStat.setCheckedSleepScore(numValueOf2);
                int i11 = columnIndexOrThrow16;
                dBSleepDataStat.setMetadata(sQLiteStatementPrepare.isNull(i11) ? null : sQLiteStatementPrepare.getText(i11));
                int i12 = columnIndexOrThrow17;
                dBSleepDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow18;
                dBSleepDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow19;
                dBSleepDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i14));
                arrayList2.add(dBSleepDataStat);
                columnIndexOrThrow5 = i5;
                columnIndexOrThrow15 = i10;
                columnIndexOrThrow16 = i11;
                columnIndexOrThrow17 = i12;
                columnIndexOrThrow18 = i13;
                columnIndexOrThrow19 = i14;
                columnIndexOrThrow13 = i6;
                columnIndexOrThrow2 = i8;
                columnIndexOrThrow3 = i9;
                columnIndexOrThrow14 = i7;
                arrayList = arrayList2;
                columnIndexOrThrow4 = i4;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer C(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSleepDataStatTable where ssoid = ?");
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

    public static /* synthetic */ List D(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        int i;
        Integer numValueOf;
        int i2;
        Integer numValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i3 = 2;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i3);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i3, r3.intValue());
                    }
                    i3++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fall_asleep");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_out");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_deep_sleep_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_lightly_sleep_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_rem_time");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_wake_up_time");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_score");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.CHECKED_SLEEP_SCORE);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleepDataStat dBSleepDataStat = new DBSleepDataStat();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBSleepDataStat.setSleepDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleepDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleepDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSleepDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleepDataStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSleepDataStat.setFallAsleep(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleepDataStat.setSleepOut(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleepDataStat.setTotalSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleepDataStat.setTotalDeepSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSleepDataStat.setTotalLightlySleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepDataStat.setTotalRemTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBSleepDataStat.setTotalWakeUpTime(sQLiteStatementPrepare.getLong(i4));
                if (sQLiteStatementPrepare.isNull(i5)) {
                    i = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5));
                }
                dBSleepDataStat.setSleepScore(numValueOf);
                int i8 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i8)) {
                    i2 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i2 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i8));
                }
                dBSleepDataStat.setCheckedSleepScore(numValueOf2);
                int i9 = columnIndexOrThrow16;
                dBSleepDataStat.setMetadata(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                int i10 = columnIndexOrThrow17;
                dBSleepDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow18;
                dBSleepDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow19;
                dBSleepDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i12));
                arrayList2.add(dBSleepDataStat);
                columnIndexOrThrow5 = i2;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow18 = i11;
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow17 = i10;
                columnIndexOrThrow14 = i5;
                columnIndexOrThrow19 = i12;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i7;
                columnIndexOrThrow4 = i;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List E(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, '' as device_unique_id, _id, client_data_id, date, timezone, fall_asleep, sleep_out, total_sleep_time, total_deep_sleep_time, total_lightly_sleep_time, total_rem_time, total_wake_up_time, sleep_score, checked_sleep_score, metadata, sync_status, updated, modified_timestamp from DBSleepDataStatTable where ssoid = ? and (sync_status = 0 or updated = 1) and total_wake_up_time >= 0 and total_sleep_time <= 1440 and fall_asleep < 9999 and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSleepDataStat dBSleepDataStat = new DBSleepDataStat();
                String text = null;
                dBSleepDataStat.setSsoid(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                dBSleepDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBSleepDataStat.setSleepDataStatId(sQLiteStatementPrepare.getLong(2));
                dBSleepDataStat.setClientDataId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBSleepDataStat.setDate((int) sQLiteStatementPrepare.getLong(4));
                dBSleepDataStat.setTimezone(sQLiteStatementPrepare.isNull(5) ? null : sQLiteStatementPrepare.getText(5));
                dBSleepDataStat.setFallAsleep(sQLiteStatementPrepare.getLong(6));
                dBSleepDataStat.setSleepOut(sQLiteStatementPrepare.getLong(7));
                dBSleepDataStat.setTotalSleepTime(sQLiteStatementPrepare.getLong(8));
                dBSleepDataStat.setTotalDeepSleepTime(sQLiteStatementPrepare.getLong(9));
                dBSleepDataStat.setTotalLightlySleepTime(sQLiteStatementPrepare.getLong(10));
                dBSleepDataStat.setTotalRemTime(sQLiteStatementPrepare.getLong(11));
                dBSleepDataStat.setTotalWakeUpTime(sQLiteStatementPrepare.getLong(12));
                dBSleepDataStat.setSleepScore(sQLiteStatementPrepare.isNull(13) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(13)));
                dBSleepDataStat.setCheckedSleepScore(sQLiteStatementPrepare.isNull(14) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(14)));
                if (!sQLiteStatementPrepare.isNull(15)) {
                    text = sQLiteStatementPrepare.getText(15);
                }
                dBSleepDataStat.setMetadata(text);
                dBSleepDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(16));
                dBSleepDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(17));
                dBSleepDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(18));
                arrayList.add(dBSleepDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> H() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Integer q(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSleepDataStatTable where ssoid = ?");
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

    public static /* synthetic */ DBSleepDataStat r(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepDataStatTable where ssoid = ? and date = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fall_asleep");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_out");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_deep_sleep_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_lightly_sleep_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_rem_time");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_wake_up_time");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_score");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.CHECKED_SLEEP_SCORE);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            DBSleepDataStat dBSleepDataStat = null;
            if (sQLiteStatementPrepare.step()) {
                DBSleepDataStat dBSleepDataStat2 = new DBSleepDataStat();
                dBSleepDataStat2.setSleepDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleepDataStat2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepDataStat2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleepDataStat2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSleepDataStat2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleepDataStat2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSleepDataStat2.setFallAsleep(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleepDataStat2.setSleepOut(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleepDataStat2.setTotalSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleepDataStat2.setTotalDeepSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSleepDataStat2.setTotalLightlySleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepDataStat2.setTotalRemTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSleepDataStat2.setTotalWakeUpTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBSleepDataStat2.setSleepScore(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)));
                dBSleepDataStat2.setCheckedSleepScore(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15)));
                dBSleepDataStat2.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow16));
                dBSleepDataStat2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
                dBSleepDataStat2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBSleepDataStat2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                dBSleepDataStat = dBSleepDataStat2;
            }
            sQLiteStatementPrepare.close();
            return dBSleepDataStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer s(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select min(date) from DBSleepDataStatTable where ssoid = ? and total_sleep_time > 0 and date >= ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long v(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSleepDataStatTable where ssoid = ?");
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

    public static /* synthetic */ List w(String str, SQLiteConnection sQLiteConnection) {
        int i;
        Integer numValueOf;
        int i2;
        Integer numValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepDataStatTable where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fall_asleep");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_out");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_deep_sleep_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_lightly_sleep_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_rem_time");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_wake_up_time");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_score");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.CHECKED_SLEEP_SCORE);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleepDataStat dBSleepDataStat = new DBSleepDataStat();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBSleepDataStat.setSleepDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleepDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleepDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSleepDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleepDataStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSleepDataStat.setFallAsleep(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleepDataStat.setSleepOut(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleepDataStat.setTotalSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleepDataStat.setTotalDeepSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSleepDataStat.setTotalLightlySleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepDataStat.setTotalRemTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBSleepDataStat.setTotalWakeUpTime(sQLiteStatementPrepare.getLong(i3));
                if (sQLiteStatementPrepare.isNull(i4)) {
                    i = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i4));
                }
                dBSleepDataStat.setSleepScore(numValueOf);
                int i7 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i7)) {
                    i2 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i2 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i7));
                }
                dBSleepDataStat.setCheckedSleepScore(numValueOf2);
                int i8 = columnIndexOrThrow16;
                dBSleepDataStat.setMetadata(sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8));
                int i9 = columnIndexOrThrow17;
                dBSleepDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i9));
                columnIndexOrThrow16 = i8;
                int i10 = columnIndexOrThrow18;
                dBSleepDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow19;
                dBSleepDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBSleepDataStat);
                columnIndexOrThrow5 = i2;
                columnIndexOrThrow19 = i11;
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow14 = i4;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow18 = i10;
                columnIndexOrThrow2 = i5;
                arrayList = arrayList2;
                columnIndexOrThrow4 = i;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer y(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(date) from DBSleepDataStatTable where ssoid = ? and total_sleep_time > 0 and date <= ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List z(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        Integer numValueOf;
        int i4;
        Integer numValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepDataStatTable where ssoid = ? and date between ? and ? order by date desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fall_asleep");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_out");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_deep_sleep_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_lightly_sleep_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_rem_time");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_wake_up_time");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_score");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.CHECKED_SLEEP_SCORE);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleepDataStat dBSleepDataStat = new DBSleepDataStat();
                int i5 = columnIndexOrThrow13;
                int i6 = columnIndexOrThrow14;
                dBSleepDataStat.setSleepDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleepDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleepDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSleepDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleepDataStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSleepDataStat.setFallAsleep(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleepDataStat.setSleepOut(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleepDataStat.setTotalSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleepDataStat.setTotalDeepSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSleepDataStat.setTotalLightlySleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepDataStat.setTotalRemTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i7 = columnIndexOrThrow2;
                int i8 = columnIndexOrThrow3;
                dBSleepDataStat.setTotalWakeUpTime(sQLiteStatementPrepare.getLong(i5));
                if (sQLiteStatementPrepare.isNull(i6)) {
                    i3 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i3 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i6));
                }
                dBSleepDataStat.setSleepScore(numValueOf);
                int i9 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i9)) {
                    i4 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i4 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i9));
                }
                dBSleepDataStat.setCheckedSleepScore(numValueOf2);
                int i10 = columnIndexOrThrow16;
                dBSleepDataStat.setMetadata(sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10));
                int i11 = columnIndexOrThrow17;
                dBSleepDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow18;
                dBSleepDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow19;
                dBSleepDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i13));
                arrayList2.add(dBSleepDataStat);
                columnIndexOrThrow5 = i4;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow13 = i5;
                columnIndexOrThrow2 = i7;
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow14 = i6;
                columnIndexOrThrow19 = i13;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i8;
                columnIndexOrThrow4 = i3;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final DBSleepDataStat G(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "fall_asleep");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sleep_out");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_deep_sleep_time");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_lightly_sleep_time");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_rem_time");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_wake_up_time");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sleep_score");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBSleepDataStatTable.CHECKED_SLEEP_SCORE);
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "metadata");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBSleepDataStat dBSleepDataStat = new DBSleepDataStat();
        if (columnIndex != -1) {
            dBSleepDataStat.setSleepDataStatId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBSleepDataStat.setClientDataId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBSleepDataStat.setSsoid(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBSleepDataStat.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBSleepDataStat.setDate((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBSleepDataStat.setTimezone(sQLiteStatement.isNull(columnIndex6) ? null : sQLiteStatement.getText(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBSleepDataStat.setFallAsleep(sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBSleepDataStat.setSleepOut(sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBSleepDataStat.setTotalSleepTime(sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBSleepDataStat.setTotalDeepSleepTime(sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBSleepDataStat.setTotalLightlySleepTime(sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBSleepDataStat.setTotalRemTime(sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBSleepDataStat.setTotalWakeUpTime(sQLiteStatement.getLong(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBSleepDataStat.setSleepScore(sQLiteStatement.isNull(columnIndex14) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex14)));
        }
        if (columnIndex15 != -1) {
            dBSleepDataStat.setCheckedSleepScore(sQLiteStatement.isNull(columnIndex15) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex15)));
        }
        if (columnIndex16 != -1) {
            dBSleepDataStat.setMetadata(sQLiteStatement.isNull(columnIndex16) ? null : sQLiteStatement.getText(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBSleepDataStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBSleepDataStat.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex18));
        }
        if (columnIndex19 != -1) {
            dBSleepDataStat.setUpdated((int) sQLiteStatement.getLong(columnIndex19));
        }
        return dBSleepDataStat;
    }

    public final /* synthetic */ List I(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(G(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Long J(DBSleepDataStat dBSleepDataStat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBSleepDataStat));
    }

    public final /* synthetic */ List K(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List L(List list, SQLiteConnection sQLiteConnection) {
        return this.c.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer M(DBSleepDataStat dBSleepDataStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.e.handle(sQLiteConnection, dBSleepDataStat));
    }

    public final /* synthetic */ Integer N(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.e.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.gej
    public List<Long> a(final List<DBSleepDataStat> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.K(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gej
    public int b(final List<DBSleepDataStat> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.mej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.N(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.gej
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yej.v(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.gej
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.lej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yej.q(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.gej
    public List<DBSleepDataStat> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yej.z(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gej
    public List<DBSleepDataStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.oej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yej.E(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gej
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.sej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yej.C(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.gej
    public List<DBSleepDataStat> h(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBSleepDataStatTable where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and (sync_status = 0 or updated = 1)");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yej.D(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gej
    public int i(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.uej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yej.s(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.gej
    public List<Long> insertData(final List<DBSleepDataStat> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.vej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.L(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gej
    public List<DBSleepDataStat> j(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.I(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gej
    public int k(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.iej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yej.y(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.gej
    public List<DBSleepDataStat> l(final int i, final int i2, final int i3, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.kej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yej.A(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gej
    public DBSleepDataStat m(final String str, final int i) {
        return (DBSleepDataStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.jej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yej.r(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gej
    public int n(final DBSleepDataStat dBSleepDataStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.pej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.M(dBSleepDataStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.gej
    public Long o(final DBSleepDataStat dBSleepDataStat) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.qej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.J(dBSleepDataStat, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gej
    public List<DBSleepDataStat> query(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xej
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yej.w(str, (SQLiteConnection) obj);
            }
        });
    }
}
