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
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class vid implements gid {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBOneTimeSportStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBOneTimeSportStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBOneTimeSportStat> d = new c();

    public class a extends EntityInsertAdapter<DBOneTimeSportStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBOneTimeSportStat dBOneTimeSportStat) {
            sQLiteStatement.mo4745bindLong(1, dBOneTimeSportStat.getOneTimeSportStatId());
            if (dBOneTimeSportStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBOneTimeSportStat.getClientDataId());
            }
            if (dBOneTimeSportStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBOneTimeSportStat.getSsoid());
            }
            if (dBOneTimeSportStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBOneTimeSportStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBOneTimeSportStat.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBOneTimeSportStat.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBOneTimeSportStat.getDate());
            sQLiteStatement.mo4745bindLong(8, dBOneTimeSportStat.getSportMode());
            sQLiteStatement.mo4745bindLong(9, dBOneTimeSportStat.getTotalSteps());
            sQLiteStatement.mo4745bindLong(10, dBOneTimeSportStat.getTotalDistance());
            sQLiteStatement.mo4745bindLong(11, dBOneTimeSportStat.getTotalCalories());
            sQLiteStatement.mo4745bindLong(12, dBOneTimeSportStat.getTotalDuration());
            sQLiteStatement.mo4745bindLong(13, dBOneTimeSportStat.getMaxDuration());
            sQLiteStatement.mo4745bindLong(14, dBOneTimeSportStat.getTotalAltitudeOffset());
            sQLiteStatement.mo4745bindLong(15, dBOneTimeSportStat.getTotalCounts());
            sQLiteStatement.mo4745bindLong(16, dBOneTimeSportStat.getTotalAbnormalCounts());
            sQLiteStatement.mo4745bindLong(17, dBOneTimeSportStat.getFastestPace());
            sQLiteStatement.mo4745bindLong(18, dBOneTimeSportStat.getLongestDistance());
            sQLiteStatement.mo4745bindLong(19, dBOneTimeSportStat.getOxMax());
            sQLiteStatement.mo4745bindLong(20, dBOneTimeSportStat.getBritishFastestPace());
            sQLiteStatement.mo4745bindLong(21, dBOneTimeSportStat.getDisplay());
            sQLiteStatement.mo4745bindLong(22, dBOneTimeSportStat.getSyncStatus());
            if (dBOneTimeSportStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBOneTimeSportStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(24, dBOneTimeSportStat.getModifiedTime());
            sQLiteStatement.mo4745bindLong(25, dBOneTimeSportStat.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBOneTimeSportStat` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`start_time`,`end_time`,`date`,`sport_mode`,`total_steps`,`total_distance`,`total_calories`,`total_duration`,`max_duration`,`total_altitude_offset`,`total_counts`,`total_abnormal_counts`,`fastest_pace`,`longest_distance`,`ox_max`,`british_fastest_pace`,`display`,`sync_status`,`timezone`,`modified_time`,`updated`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBOneTimeSportStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBOneTimeSportStat dBOneTimeSportStat) {
            sQLiteStatement.mo4745bindLong(1, dBOneTimeSportStat.getOneTimeSportStatId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBOneTimeSportStat` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBOneTimeSportStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBOneTimeSportStat dBOneTimeSportStat) {
            sQLiteStatement.mo4745bindLong(1, dBOneTimeSportStat.getOneTimeSportStatId());
            if (dBOneTimeSportStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBOneTimeSportStat.getClientDataId());
            }
            if (dBOneTimeSportStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBOneTimeSportStat.getSsoid());
            }
            if (dBOneTimeSportStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBOneTimeSportStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBOneTimeSportStat.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBOneTimeSportStat.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBOneTimeSportStat.getDate());
            sQLiteStatement.mo4745bindLong(8, dBOneTimeSportStat.getSportMode());
            sQLiteStatement.mo4745bindLong(9, dBOneTimeSportStat.getTotalSteps());
            sQLiteStatement.mo4745bindLong(10, dBOneTimeSportStat.getTotalDistance());
            sQLiteStatement.mo4745bindLong(11, dBOneTimeSportStat.getTotalCalories());
            sQLiteStatement.mo4745bindLong(12, dBOneTimeSportStat.getTotalDuration());
            sQLiteStatement.mo4745bindLong(13, dBOneTimeSportStat.getMaxDuration());
            sQLiteStatement.mo4745bindLong(14, dBOneTimeSportStat.getTotalAltitudeOffset());
            sQLiteStatement.mo4745bindLong(15, dBOneTimeSportStat.getTotalCounts());
            sQLiteStatement.mo4745bindLong(16, dBOneTimeSportStat.getTotalAbnormalCounts());
            sQLiteStatement.mo4745bindLong(17, dBOneTimeSportStat.getFastestPace());
            sQLiteStatement.mo4745bindLong(18, dBOneTimeSportStat.getLongestDistance());
            sQLiteStatement.mo4745bindLong(19, dBOneTimeSportStat.getOxMax());
            sQLiteStatement.mo4745bindLong(20, dBOneTimeSportStat.getBritishFastestPace());
            sQLiteStatement.mo4745bindLong(21, dBOneTimeSportStat.getDisplay());
            sQLiteStatement.mo4745bindLong(22, dBOneTimeSportStat.getSyncStatus());
            if (dBOneTimeSportStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBOneTimeSportStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(24, dBOneTimeSportStat.getModifiedTime());
            sQLiteStatement.mo4745bindLong(25, dBOneTimeSportStat.getUpdated());
            sQLiteStatement.mo4745bindLong(26, dBOneTimeSportStat.getOneTimeSportStatId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBOneTimeSportStat` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`start_time` = ?,`end_time` = ?,`date` = ?,`sport_mode` = ?,`total_steps` = ?,`total_distance` = ?,`total_calories` = ?,`total_duration` = ?,`max_duration` = ?,`total_altitude_offset` = ?,`total_counts` = ?,`total_abnormal_counts` = ?,`fastest_pace` = ?,`longest_distance` = ?,`ox_max` = ?,`british_fastest_pace` = ?,`display` = ?,`sync_status` = ?,`timezone` = ?,`modified_time` = ?,`updated` = ? WHERE `_id` = ?";
        }
    }

    public vid(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List B(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOneTimeSportStat where ssoid = ? and date between ? and ? order by date desc");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_steps");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_altitude_offset");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_abnormal_counts");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fastest_pace");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "longest_distance");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ox_max");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "british_fastest_pace");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSportStat dBOneTimeSportStat = new DBOneTimeSportStat();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBOneTimeSportStat.setOneTimeSportStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSportStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSportStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSportStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBOneTimeSportStat.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBOneTimeSportStat.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSportStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSportStat.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSportStat.setTotalSteps(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSportStat.setTotalDistance(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBOneTimeSportStat.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSportStat.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i7 = columnIndexOrThrow4;
                dBOneTimeSportStat.setMaxDuration(sQLiteStatementPrepare.getLong(i3));
                int i8 = columnIndexOrThrow5;
                dBOneTimeSportStat.setTotalAltitudeOffset(sQLiteStatementPrepare.getLong(i4));
                int i9 = columnIndexOrThrow15;
                dBOneTimeSportStat.setTotalCounts((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow16;
                int i11 = columnIndexOrThrow6;
                dBOneTimeSportStat.setTotalAbnormalCounts((int) sQLiteStatementPrepare.getLong(i10));
                int i12 = columnIndexOrThrow17;
                dBOneTimeSportStat.setFastestPace((short) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow18;
                dBOneTimeSportStat.setLongestDistance((int) sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow19;
                dBOneTimeSportStat.setOxMax((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow20;
                dBOneTimeSportStat.setBritishFastestPace((short) sQLiteStatementPrepare.getLong(i15));
                int i16 = columnIndexOrThrow21;
                dBOneTimeSportStat.setDisplay((int) sQLiteStatementPrepare.getLong(i16));
                int i17 = columnIndexOrThrow22;
                dBOneTimeSportStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i17));
                int i18 = columnIndexOrThrow23;
                dBOneTimeSportStat.setTimezone(sQLiteStatementPrepare.isNull(i18) ? null : sQLiteStatementPrepare.getText(i18));
                int i19 = columnIndexOrThrow24;
                dBOneTimeSportStat.setModifiedTime(sQLiteStatementPrepare.getLong(i19));
                int i20 = columnIndexOrThrow25;
                dBOneTimeSportStat.setUpdated((int) sQLiteStatementPrepare.getLong(i20));
                arrayList2.add(dBOneTimeSportStat);
                arrayList = arrayList2;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow14 = i4;
                columnIndexOrThrow17 = i12;
                columnIndexOrThrow19 = i14;
                columnIndexOrThrow20 = i15;
                columnIndexOrThrow21 = i16;
                columnIndexOrThrow23 = i18;
                columnIndexOrThrow25 = i20;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow6 = i11;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow18 = i13;
                columnIndexOrThrow22 = i17;
                columnIndexOrThrow24 = i19;
                columnIndexOrThrow5 = i8;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> D() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List o(int i, String str, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select 0 as _id, device_unique_id, ssoid, start_time, ? as sport_mode, end_time, sync_status, timezone, display, 0 as modified_time, updated, date, sum(total_steps) as total_steps, sum(total_distance) as total_distance, sum(total_calories) as total_calories, sum(total_duration) as total_duration, sum(total_altitude_offset) as total_altitude_offset, sum(total_counts) as total_counts, sum(total_abnormal_counts) as total_abnormal_counts, min(fastest_pace) as fastest_pace, max(longest_distance) as longest_distance, max(ox_max) as ox_max, min(british_fastest_pace) as british_fastest_pace, max(max_duration) as max_duration from DBOneTimeSportStat where ssoid = ? and date = ? and sport_mode not in (?, -3, -4)and display != 2 group by date order by date desc limit 1");
        long j = i;
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, j);
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBOneTimeSportStat dBOneTimeSportStat = new DBOneTimeSportStat();
                dBOneTimeSportStat.setOneTimeSportStatId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBOneTimeSportStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBOneTimeSportStat.setSsoid(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBOneTimeSportStat.setStartTimestamp(sQLiteStatementPrepare.getLong(3));
                dBOneTimeSportStat.setSportMode((int) sQLiteStatementPrepare.getLong(4));
                dBOneTimeSportStat.setEndTimestamp(sQLiteStatementPrepare.getLong(5));
                dBOneTimeSportStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(6));
                if (!sQLiteStatementPrepare.isNull(7)) {
                    text = sQLiteStatementPrepare.getText(7);
                }
                dBOneTimeSportStat.setTimezone(text);
                dBOneTimeSportStat.setDisplay((int) sQLiteStatementPrepare.getLong(8));
                dBOneTimeSportStat.setModifiedTime(sQLiteStatementPrepare.getLong(9));
                dBOneTimeSportStat.setUpdated((int) sQLiteStatementPrepare.getLong(10));
                dBOneTimeSportStat.setDate((int) sQLiteStatementPrepare.getLong(11));
                dBOneTimeSportStat.setTotalSteps(sQLiteStatementPrepare.getLong(12));
                dBOneTimeSportStat.setTotalDistance(sQLiteStatementPrepare.getLong(13));
                dBOneTimeSportStat.setTotalCalories(sQLiteStatementPrepare.getLong(14));
                dBOneTimeSportStat.setTotalDuration(sQLiteStatementPrepare.getLong(15));
                dBOneTimeSportStat.setTotalAltitudeOffset(sQLiteStatementPrepare.getLong(16));
                dBOneTimeSportStat.setTotalCounts((int) sQLiteStatementPrepare.getLong(17));
                dBOneTimeSportStat.setTotalAbnormalCounts((int) sQLiteStatementPrepare.getLong(18));
                dBOneTimeSportStat.setFastestPace((short) sQLiteStatementPrepare.getLong(19));
                dBOneTimeSportStat.setLongestDistance((int) sQLiteStatementPrepare.getLong(20));
                dBOneTimeSportStat.setOxMax((int) sQLiteStatementPrepare.getLong(21));
                dBOneTimeSportStat.setBritishFastestPace((short) sQLiteStatementPrepare.getLong(22));
                dBOneTimeSportStat.setMaxDuration(sQLiteStatementPrepare.getLong(23));
                arrayList.add(dBOneTimeSportStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List q(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, start_time, end_time, date, sport_mode, total_steps, total_distance, total_calories, total_altitude_offset, total_duration, max_duration, total_counts, total_abnormal_counts, fastest_pace, longest_distance, ox_max, british_fastest_pace, display, sync_status, updated, modified_time from DBOneTimeSportStat where ssoid = ? and (sync_status = 0 or updated = 1) and date between ? and ? and start_time > 0 order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
                DBOneTimeSportStat dBOneTimeSportStat = new DBOneTimeSportStat();
                dBOneTimeSportStat.setOneTimeSportStatId(sQLiteStatementPrepare.getLong(0));
                dBOneTimeSportStat.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBOneTimeSportStat.setStartTimestamp(sQLiteStatementPrepare.getLong(2));
                dBOneTimeSportStat.setEndTimestamp(sQLiteStatementPrepare.getLong(3));
                dBOneTimeSportStat.setDate((int) sQLiteStatementPrepare.getLong(4));
                dBOneTimeSportStat.setSportMode((int) sQLiteStatementPrepare.getLong(5));
                dBOneTimeSportStat.setTotalSteps(sQLiteStatementPrepare.getLong(6));
                dBOneTimeSportStat.setTotalDistance(sQLiteStatementPrepare.getLong(7));
                dBOneTimeSportStat.setTotalCalories(sQLiteStatementPrepare.getLong(8));
                dBOneTimeSportStat.setTotalAltitudeOffset(sQLiteStatementPrepare.getLong(9));
                dBOneTimeSportStat.setTotalDuration(sQLiteStatementPrepare.getLong(10));
                dBOneTimeSportStat.setMaxDuration(sQLiteStatementPrepare.getLong(11));
                dBOneTimeSportStat.setTotalCounts((int) sQLiteStatementPrepare.getLong(12));
                dBOneTimeSportStat.setTotalAbnormalCounts((int) sQLiteStatementPrepare.getLong(13));
                dBOneTimeSportStat.setFastestPace((short) sQLiteStatementPrepare.getLong(14));
                dBOneTimeSportStat.setLongestDistance((int) sQLiteStatementPrepare.getLong(15));
                dBOneTimeSportStat.setOxMax((int) sQLiteStatementPrepare.getLong(16));
                dBOneTimeSportStat.setBritishFastestPace((short) sQLiteStatementPrepare.getLong(17));
                dBOneTimeSportStat.setDisplay((int) sQLiteStatementPrepare.getLong(18));
                dBOneTimeSportStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(19));
                dBOneTimeSportStat.setUpdated((int) sQLiteStatementPrepare.getLong(20));
                dBOneTimeSportStat.setModifiedTime(sQLiteStatementPrepare.getLong(21));
                arrayList.add(dBOneTimeSportStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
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
            int i = 2;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i, r3.intValue());
                    }
                    i++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_steps");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_altitude_offset");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_abnormal_counts");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fastest_pace");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "longest_distance");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ox_max");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "british_fastest_pace");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSportStat dBOneTimeSportStat = new DBOneTimeSportStat();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBOneTimeSportStat.setOneTimeSportStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSportStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSportStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSportStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBOneTimeSportStat.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBOneTimeSportStat.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSportStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSportStat.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSportStat.setTotalSteps(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSportStat.setTotalDistance(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBOneTimeSportStat.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSportStat.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i6 = columnIndexOrThrow4;
                dBOneTimeSportStat.setMaxDuration(sQLiteStatementPrepare.getLong(i2));
                int i7 = columnIndexOrThrow5;
                dBOneTimeSportStat.setTotalAltitudeOffset(sQLiteStatementPrepare.getLong(i3));
                int i8 = columnIndexOrThrow15;
                dBOneTimeSportStat.setTotalCounts((int) sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow16;
                int i10 = columnIndexOrThrow6;
                dBOneTimeSportStat.setTotalAbnormalCounts((int) sQLiteStatementPrepare.getLong(i9));
                int i11 = columnIndexOrThrow17;
                dBOneTimeSportStat.setFastestPace((short) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow18;
                dBOneTimeSportStat.setLongestDistance((int) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow19;
                dBOneTimeSportStat.setOxMax((int) sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow20;
                dBOneTimeSportStat.setBritishFastestPace((short) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow21;
                dBOneTimeSportStat.setDisplay((int) sQLiteStatementPrepare.getLong(i15));
                int i16 = columnIndexOrThrow22;
                dBOneTimeSportStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i16));
                int i17 = columnIndexOrThrow23;
                dBOneTimeSportStat.setTimezone(sQLiteStatementPrepare.isNull(i17) ? null : sQLiteStatementPrepare.getText(i17));
                int i18 = columnIndexOrThrow24;
                dBOneTimeSportStat.setModifiedTime(sQLiteStatementPrepare.getLong(i18));
                int i19 = columnIndexOrThrow25;
                dBOneTimeSportStat.setUpdated((int) sQLiteStatementPrepare.getLong(i19));
                arrayList2.add(dBOneTimeSportStat);
                arrayList = arrayList2;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow14 = i3;
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow19 = i13;
                columnIndexOrThrow20 = i14;
                columnIndexOrThrow21 = i15;
                columnIndexOrThrow23 = i17;
                columnIndexOrThrow25 = i19;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow6 = i10;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow22 = i16;
                columnIndexOrThrow24 = i18;
                columnIndexOrThrow5 = i7;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long t(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_time) from DBOneTimeSportStat where ssoid = ?");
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

    public static /* synthetic */ DBOneTimeSportStat u(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOneTimeSportStat where ssoid = ? and sport_mode = ? and date = ?");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_steps");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_altitude_offset");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_abnormal_counts");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fastest_pace");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "longest_distance");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ox_max");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "british_fastest_pace");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            DBOneTimeSportStat dBOneTimeSportStat = null;
            if (sQLiteStatementPrepare.step()) {
                DBOneTimeSportStat dBOneTimeSportStat2 = new DBOneTimeSportStat();
                dBOneTimeSportStat2.setOneTimeSportStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSportStat2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSportStat2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSportStat2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSportStat2.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBOneTimeSportStat2.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSportStat2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSportStat2.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSportStat2.setTotalSteps(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSportStat2.setTotalDistance(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBOneTimeSportStat2.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSportStat2.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBOneTimeSportStat2.setMaxDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBOneTimeSportStat2.setTotalAltitudeOffset(sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBOneTimeSportStat2.setTotalCounts((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBOneTimeSportStat2.setTotalAbnormalCounts((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBOneTimeSportStat2.setFastestPace((short) sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
                dBOneTimeSportStat2.setLongestDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBOneTimeSportStat2.setOxMax((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                dBOneTimeSportStat2.setBritishFastestPace((short) sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                dBOneTimeSportStat2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow21));
                dBOneTimeSportStat2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow22));
                dBOneTimeSportStat2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow23) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow23));
                dBOneTimeSportStat2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow24));
                dBOneTimeSportStat2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow25));
                dBOneTimeSportStat = dBOneTimeSportStat2;
            }
            sQLiteStatementPrepare.close();
            return dBOneTimeSportStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List v(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select 0 as _id, client_data_id, ssoid, device_unique_id, start_time, end_time, date, sport_mode, total_steps,total_distance, total_calories, total_duration, max_duration, total_altitude_offset, total_counts,total_abnormal_counts, fastest_pace, longest_distance, ox_max, british_fastest_pace, display,sync_status, timezone, modified_time, updated from DBOneTimeSportStat where ssoid = ? and date between ? and ? order by date desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            sQLiteStatementPrepare.mo4745bindLong(4, i3);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBOneTimeSportStat dBOneTimeSportStat = new DBOneTimeSportStat();
                dBOneTimeSportStat.setOneTimeSportStatId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBOneTimeSportStat.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBOneTimeSportStat.setSsoid(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBOneTimeSportStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBOneTimeSportStat.setStartTimestamp(sQLiteStatementPrepare.getLong(4));
                dBOneTimeSportStat.setEndTimestamp(sQLiteStatementPrepare.getLong(5));
                dBOneTimeSportStat.setDate((int) sQLiteStatementPrepare.getLong(6));
                dBOneTimeSportStat.setSportMode((int) sQLiteStatementPrepare.getLong(7));
                dBOneTimeSportStat.setTotalSteps(sQLiteStatementPrepare.getLong(8));
                dBOneTimeSportStat.setTotalDistance(sQLiteStatementPrepare.getLong(9));
                dBOneTimeSportStat.setTotalCalories(sQLiteStatementPrepare.getLong(10));
                dBOneTimeSportStat.setTotalDuration(sQLiteStatementPrepare.getLong(11));
                dBOneTimeSportStat.setMaxDuration(sQLiteStatementPrepare.getLong(12));
                dBOneTimeSportStat.setTotalAltitudeOffset(sQLiteStatementPrepare.getLong(13));
                dBOneTimeSportStat.setTotalCounts((int) sQLiteStatementPrepare.getLong(14));
                dBOneTimeSportStat.setTotalAbnormalCounts((int) sQLiteStatementPrepare.getLong(15));
                dBOneTimeSportStat.setFastestPace((short) sQLiteStatementPrepare.getLong(16));
                dBOneTimeSportStat.setLongestDistance((int) sQLiteStatementPrepare.getLong(17));
                dBOneTimeSportStat.setOxMax((int) sQLiteStatementPrepare.getLong(18));
                dBOneTimeSportStat.setBritishFastestPace((short) sQLiteStatementPrepare.getLong(19));
                dBOneTimeSportStat.setDisplay((int) sQLiteStatementPrepare.getLong(20));
                dBOneTimeSportStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(21));
                if (!sQLiteStatementPrepare.isNull(22)) {
                    text = sQLiteStatementPrepare.getText(22);
                }
                dBOneTimeSportStat.setTimezone(text);
                dBOneTimeSportStat.setModifiedTime(sQLiteStatementPrepare.getLong(23));
                dBOneTimeSportStat.setUpdated((int) sQLiteStatementPrepare.getLong(24));
                arrayList.add(dBOneTimeSportStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List w(String str, String str2, int[] iArr, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            if (iArr == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                int i3 = 2;
                for (int i4 : iArr) {
                    sQLiteStatementPrepare.mo4745bindLong(i3, i4);
                    i3++;
                }
            }
            sQLiteStatementPrepare.mo4745bindLong(i + 2, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_steps");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_altitude_offset");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_abnormal_counts");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fastest_pace");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "longest_distance");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ox_max");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "british_fastest_pace");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSportStat dBOneTimeSportStat = new DBOneTimeSportStat();
                int i5 = columnIndexOrThrow13;
                int i6 = columnIndexOrThrow14;
                dBOneTimeSportStat.setOneTimeSportStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSportStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSportStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSportStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i7 = columnIndexOrThrow;
                int i8 = columnIndexOrThrow2;
                dBOneTimeSportStat.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBOneTimeSportStat.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSportStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSportStat.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSportStat.setTotalSteps(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSportStat.setTotalDistance(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBOneTimeSportStat.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSportStat.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i9 = columnIndexOrThrow3;
                int i10 = columnIndexOrThrow4;
                dBOneTimeSportStat.setMaxDuration(sQLiteStatementPrepare.getLong(i5));
                dBOneTimeSportStat.setTotalAltitudeOffset(sQLiteStatementPrepare.getLong(i6));
                int i11 = columnIndexOrThrow15;
                dBOneTimeSportStat.setTotalCounts((int) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow16;
                columnIndexOrThrow15 = i11;
                dBOneTimeSportStat.setTotalAbnormalCounts((int) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow17;
                dBOneTimeSportStat.setFastestPace((short) sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow18;
                dBOneTimeSportStat.setLongestDistance((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow19;
                dBOneTimeSportStat.setOxMax((int) sQLiteStatementPrepare.getLong(i15));
                int i16 = columnIndexOrThrow20;
                dBOneTimeSportStat.setBritishFastestPace((short) sQLiteStatementPrepare.getLong(i16));
                int i17 = columnIndexOrThrow21;
                dBOneTimeSportStat.setDisplay((int) sQLiteStatementPrepare.getLong(i17));
                int i18 = columnIndexOrThrow22;
                dBOneTimeSportStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i18));
                int i19 = columnIndexOrThrow23;
                dBOneTimeSportStat.setTimezone(sQLiteStatementPrepare.isNull(i19) ? null : sQLiteStatementPrepare.getText(i19));
                int i20 = columnIndexOrThrow24;
                dBOneTimeSportStat.setModifiedTime(sQLiteStatementPrepare.getLong(i20));
                columnIndexOrThrow24 = i20;
                int i21 = columnIndexOrThrow25;
                dBOneTimeSportStat.setUpdated((int) sQLiteStatementPrepare.getLong(i21));
                arrayList2.add(dBOneTimeSportStat);
                arrayList = arrayList2;
                columnIndexOrThrow25 = i21;
                columnIndexOrThrow = i7;
                columnIndexOrThrow3 = i9;
                columnIndexOrThrow2 = i8;
                columnIndexOrThrow13 = i5;
                columnIndexOrThrow17 = i13;
                columnIndexOrThrow19 = i15;
                columnIndexOrThrow21 = i17;
                columnIndexOrThrow16 = i12;
                columnIndexOrThrow14 = i6;
                columnIndexOrThrow18 = i14;
                columnIndexOrThrow20 = i16;
                columnIndexOrThrow22 = i18;
                columnIndexOrThrow23 = i19;
                columnIndexOrThrow4 = i10;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer x(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBOneTimeSportStat where ssoid = ?");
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

    public final DBOneTimeSportStat C(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "start_time");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "end_time");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sport_mode");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_steps");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_distance");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_calories");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_duration");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_duration");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_altitude_offset");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS);
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_abnormal_counts");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "fastest_pace");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "longest_distance");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ox_max");
        int columnIndex20 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "british_fastest_pace");
        int columnIndex21 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex22 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex23 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex24 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_time");
        int columnIndex25 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBOneTimeSportStat dBOneTimeSportStat = new DBOneTimeSportStat();
        if (columnIndex != -1) {
            dBOneTimeSportStat.setOneTimeSportStatId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBOneTimeSportStat.setClientDataId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBOneTimeSportStat.setSsoid(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBOneTimeSportStat.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBOneTimeSportStat.setStartTimestamp(sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBOneTimeSportStat.setEndTimestamp(sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBOneTimeSportStat.setDate((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBOneTimeSportStat.setSportMode((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBOneTimeSportStat.setTotalSteps(sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBOneTimeSportStat.setTotalDistance(sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBOneTimeSportStat.setTotalCalories(sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBOneTimeSportStat.setTotalDuration(sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBOneTimeSportStat.setMaxDuration(sQLiteStatement.getLong(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBOneTimeSportStat.setTotalAltitudeOffset(sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBOneTimeSportStat.setTotalCounts((int) sQLiteStatement.getLong(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBOneTimeSportStat.setTotalAbnormalCounts((int) sQLiteStatement.getLong(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBOneTimeSportStat.setFastestPace((short) sQLiteStatement.getLong(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBOneTimeSportStat.setLongestDistance((int) sQLiteStatement.getLong(columnIndex18));
        }
        if (columnIndex19 != -1) {
            dBOneTimeSportStat.setOxMax((int) sQLiteStatement.getLong(columnIndex19));
        }
        if (columnIndex20 != -1) {
            dBOneTimeSportStat.setBritishFastestPace((short) sQLiteStatement.getLong(columnIndex20));
        }
        if (columnIndex21 != -1) {
            dBOneTimeSportStat.setDisplay((int) sQLiteStatement.getLong(columnIndex21));
        }
        if (columnIndex22 != -1) {
            dBOneTimeSportStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex22));
        }
        if (columnIndex23 != -1) {
            dBOneTimeSportStat.setTimezone(sQLiteStatement.isNull(columnIndex23) ? null : sQLiteStatement.getText(columnIndex23));
        }
        if (columnIndex24 != -1) {
            dBOneTimeSportStat.setModifiedTime(sQLiteStatement.getLong(columnIndex24));
        }
        if (columnIndex25 != -1) {
            dBOneTimeSportStat.setUpdated((int) sQLiteStatement.getLong(columnIndex25));
        }
        return dBOneTimeSportStat;
    }

    public final /* synthetic */ List E(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(C(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer F(DBOneTimeSportStat dBOneTimeSportStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handle(sQLiteConnection, dBOneTimeSportStat));
    }

    public final /* synthetic */ Long G(DBOneTimeSportStat dBOneTimeSportStat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBOneTimeSportStat));
    }

    public final /* synthetic */ Integer H(DBOneTimeSportStat dBOneTimeSportStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBOneTimeSportStat));
    }

    public final /* synthetic */ Integer I(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.gid
    public List<DBOneTimeSportStat> a(final String str, final int[] iArr, final int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOneTimeSportStat where ssoid = ");
        sb.append("?");
        sb.append(" and sport_mode in (");
        final int length = iArr == null ? 1 : iArr.length;
        StringUtil.appendPlaceholders(sb, length);
        sb.append(") and date = ");
        sb.append("?");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.sid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vid.w(string, str, iArr, length, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gid
    public int b(final List<DBOneTimeSportStat> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.jid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.I(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.gid
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vid.t(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.gid
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.iid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vid.x(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.gid
    public List<DBOneTimeSportStat> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vid.B(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gid
    public List<DBOneTimeSportStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.rid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vid.q(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gid
    public Long g(final DBOneTimeSportStat dBOneTimeSportStat) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.oid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.G(dBOneTimeSportStat, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gid
    public List<DBOneTimeSportStat> h(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOneTimeSportStat where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and (sync_status = 0 or updated = 1)");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.kid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vid.s(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gid
    public List<DBOneTimeSportStat> i(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.E(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gid
    public DBOneTimeSportStat j(final String str, final int i, final int i2) {
        return (DBOneTimeSportStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.pid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vid.u(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gid
    public int k(final DBOneTimeSportStat dBOneTimeSportStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.mid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.F(dBOneTimeSportStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.gid
    public List<DBOneTimeSportStat> l(final int i, final int i2, final int i3, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.uid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vid.v(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gid
    public int m(final DBOneTimeSportStat dBOneTimeSportStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.hid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.H(dBOneTimeSportStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.gid
    public List<DBOneTimeSportStat> n(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vid.o(i2, str, i, (SQLiteConnection) obj);
            }
        });
    }
}
