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
import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class n6k implements u5k {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSportDataDetail> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSportDataDetail> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSportDataDetail> d = new c();

    public class a extends EntityInsertAdapter<DBSportDataDetail> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSportDataDetail dBSportDataDetail) {
            sQLiteStatement.mo4745bindLong(1, dBSportDataDetail.getSportDetailId());
            if (dBSportDataDetail.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSportDataDetail.getClientDataId());
            }
            if (dBSportDataDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSportDataDetail.getSsoid());
            }
            if (dBSportDataDetail.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSportDataDetail.getDeviceUniqueId());
            }
            if (dBSportDataDetail.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBSportDataDetail.getDeviceType());
            }
            sQLiteStatement.mo4745bindLong(6, dBSportDataDetail.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBSportDataDetail.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(8, dBSportDataDetail.getSportMode());
            sQLiteStatement.mo4745bindLong(9, dBSportDataDetail.getSteps());
            sQLiteStatement.mo4745bindLong(10, dBSportDataDetail.getDistance());
            sQLiteStatement.mo4745bindLong(11, dBSportDataDetail.getCalories());
            sQLiteStatement.mo4745bindLong(12, dBSportDataDetail.getAltitudeOffset());
            sQLiteStatement.mo4745bindLong(13, dBSportDataDetail.getDisplay());
            sQLiteStatement.mo4745bindLong(14, dBSportDataDetail.getSyncStatus());
            if (dBSportDataDetail.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBSportDataDetail.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(16, dBSportDataDetail.getModifiedTime());
            sQLiteStatement.mo4745bindLong(17, dBSportDataDetail.getUpdated());
            sQLiteStatement.mo4745bindLong(18, dBSportDataDetail.getDataVersion());
            sQLiteStatement.mo4745bindLong(19, dBSportDataDetail.getWorkout());
            sQLiteStatement.mo4745bindLong(20, dBSportDataDetail.getSedentaryState());
            sQLiteStatement.mo4745bindLong(21, dBSportDataDetail.getAmountOfExercise());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSportDataDetail` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`device_category`,`start_time`,`end_time`,`sport_mode`,`steps`,`distance`,`calories`,`altitude_offset`,`display`,`sync_status`,`timezone`,`modified_time`,`updated`,`data_version`,`workout`,`sedentary_state`,`amount_of_exercise`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSportDataDetail> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSportDataDetail dBSportDataDetail) {
            if (dBSportDataDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSportDataDetail.getSsoid());
            }
            if (dBSportDataDetail.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSportDataDetail.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSportDataDetail.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSportDataDetail` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `start_time` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSportDataDetail> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSportDataDetail dBSportDataDetail) {
            sQLiteStatement.mo4745bindLong(1, dBSportDataDetail.getSportDetailId());
            if (dBSportDataDetail.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSportDataDetail.getClientDataId());
            }
            if (dBSportDataDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSportDataDetail.getSsoid());
            }
            if (dBSportDataDetail.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSportDataDetail.getDeviceUniqueId());
            }
            if (dBSportDataDetail.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBSportDataDetail.getDeviceType());
            }
            sQLiteStatement.mo4745bindLong(6, dBSportDataDetail.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBSportDataDetail.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(8, dBSportDataDetail.getSportMode());
            sQLiteStatement.mo4745bindLong(9, dBSportDataDetail.getSteps());
            sQLiteStatement.mo4745bindLong(10, dBSportDataDetail.getDistance());
            sQLiteStatement.mo4745bindLong(11, dBSportDataDetail.getCalories());
            sQLiteStatement.mo4745bindLong(12, dBSportDataDetail.getAltitudeOffset());
            sQLiteStatement.mo4745bindLong(13, dBSportDataDetail.getDisplay());
            sQLiteStatement.mo4745bindLong(14, dBSportDataDetail.getSyncStatus());
            if (dBSportDataDetail.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBSportDataDetail.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(16, dBSportDataDetail.getModifiedTime());
            sQLiteStatement.mo4745bindLong(17, dBSportDataDetail.getUpdated());
            sQLiteStatement.mo4745bindLong(18, dBSportDataDetail.getDataVersion());
            sQLiteStatement.mo4745bindLong(19, dBSportDataDetail.getWorkout());
            sQLiteStatement.mo4745bindLong(20, dBSportDataDetail.getSedentaryState());
            sQLiteStatement.mo4745bindLong(21, dBSportDataDetail.getAmountOfExercise());
            if (dBSportDataDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBSportDataDetail.getSsoid());
            }
            if (dBSportDataDetail.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBSportDataDetail.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(24, dBSportDataDetail.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSportDataDetail` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`device_category` = ?,`start_time` = ?,`end_time` = ?,`sport_mode` = ?,`steps` = ?,`distance` = ?,`calories` = ?,`altitude_offset` = ?,`display` = ?,`sync_status` = ?,`timezone` = ?,`modified_time` = ?,`updated` = ?,`data_version` = ?,`workout` = ?,`sedentary_state` = ?,`amount_of_exercise` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `start_time` = ?";
        }
    }

    public n6k(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List A(String str, String str2, List list, int i, List list2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                int i2 = 2;
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (str3 == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i2);
                    } else {
                        sQLiteStatementPrepare.mo4747bindText(i2, str3);
                    }
                    i2++;
                }
            }
            int i3 = i + 2;
            if (list2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(i3);
            } else {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    Long l = (Long) it2.next();
                    if (l == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i3);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i3, l.longValue());
                    }
                    i3++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.STEPS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.ALTITUDE_OFFSET);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_state");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "amount_of_exercise");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataDetail dBSportDataDetail = new DBSportDataDetail();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBSportDataDetail.setSportDetailId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataDetail.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataDetail.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSportDataDetail.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBSportDataDetail.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataDetail.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataDetail.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataDetail.setSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataDetail.setDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataDetail.setCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataDetail.setAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSportDataDetail.setDisplay((int) sQLiteStatementPrepare.getLong(i4));
                int i8 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i5;
                int i9 = columnIndexOrThrow5;
                dBSportDataDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i10 = columnIndexOrThrow15;
                dBSportDataDetail.setTimezone(sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10));
                int i11 = columnIndexOrThrow16;
                int i12 = columnIndexOrThrow6;
                int i13 = columnIndexOrThrow7;
                dBSportDataDetail.setModifiedTime(sQLiteStatementPrepare.getLong(i11));
                int i14 = columnIndexOrThrow17;
                dBSportDataDetail.setUpdated((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i14;
                dBSportDataDetail.setDataVersion((int) sQLiteStatementPrepare.getLong(i15));
                int i16 = columnIndexOrThrow19;
                dBSportDataDetail.setWorkout((int) sQLiteStatementPrepare.getLong(i16));
                int i17 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i16;
                dBSportDataDetail.setSedentaryState((int) sQLiteStatementPrepare.getLong(i17));
                columnIndexOrThrow20 = i17;
                int i18 = columnIndexOrThrow21;
                dBSportDataDetail.setAmountOfExercise((int) sQLiteStatementPrepare.getLong(i18));
                arrayList2.add(dBSportDataDetail);
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow6 = i12;
                columnIndexOrThrow15 = i10;
                columnIndexOrThrow21 = i18;
                columnIndexOrThrow18 = i15;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow3 = i7;
                columnIndexOrThrow7 = i13;
                arrayList = arrayList2;
                columnIndexOrThrow16 = i11;
                columnIndexOrThrow5 = i9;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List B(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, '' as ssoid, client_data_id, device_unique_id, device_category, start_time, end_time, sport_mode, steps, distance, calories, altitude_offset, display, sync_status, updated, data_version, workout, sedentary_state, amount_of_exercise, modified_time, timezone from DBSportDataDetail where ssoid = ? and (sync_status = 0 or updated = 1) and start_time between ? and ? order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            long j3 = i;
            sQLiteStatementPrepare.mo4745bindLong(4, j3);
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, i2);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSportDataDetail dBSportDataDetail = new DBSportDataDetail();
                dBSportDataDetail.setSportDetailId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBSportDataDetail.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBSportDataDetail.setClientDataId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBSportDataDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBSportDataDetail.setDeviceType(sQLiteStatementPrepare.isNull(4) ? null : sQLiteStatementPrepare.getText(4));
                dBSportDataDetail.setStartTimestamp(sQLiteStatementPrepare.getLong(5));
                dBSportDataDetail.setEndTimestamp(sQLiteStatementPrepare.getLong(6));
                dBSportDataDetail.setSportMode((int) sQLiteStatementPrepare.getLong(7));
                dBSportDataDetail.setSteps((int) sQLiteStatementPrepare.getLong(8));
                dBSportDataDetail.setDistance((int) sQLiteStatementPrepare.getLong(9));
                dBSportDataDetail.setCalories(sQLiteStatementPrepare.getLong(10));
                dBSportDataDetail.setAltitudeOffset((int) sQLiteStatementPrepare.getLong(11));
                dBSportDataDetail.setDisplay((int) sQLiteStatementPrepare.getLong(12));
                dBSportDataDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(13));
                dBSportDataDetail.setUpdated((int) sQLiteStatementPrepare.getLong(14));
                dBSportDataDetail.setDataVersion((int) sQLiteStatementPrepare.getLong(15));
                dBSportDataDetail.setWorkout((int) sQLiteStatementPrepare.getLong(16));
                dBSportDataDetail.setSedentaryState((int) sQLiteStatementPrepare.getLong(17));
                dBSportDataDetail.setAmountOfExercise((int) sQLiteStatementPrepare.getLong(18));
                dBSportDataDetail.setModifiedTime(sQLiteStatementPrepare.getLong(19));
                if (!sQLiteStatementPrepare.isNull(20)) {
                    text = sQLiteStatementPrepare.getText(20);
                }
                dBSportDataDetail.setTimezone(text);
                arrayList.add(dBSportDataDetail);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List E(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataDetail where ssoid = ? and start_time between ? and ? order by start_time desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.STEPS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.ALTITUDE_OFFSET);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_state");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "amount_of_exercise");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataDetail dBSportDataDetail = new DBSportDataDetail();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBSportDataDetail.setSportDetailId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataDetail.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataDetail.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSportDataDetail.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBSportDataDetail.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataDetail.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataDetail.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataDetail.setSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataDetail.setDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataDetail.setCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataDetail.setAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSportDataDetail.setDisplay((int) sQLiteStatementPrepare.getLong(i2));
                int i6 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i3;
                int i7 = columnIndexOrThrow5;
                dBSportDataDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i8 = columnIndexOrThrow15;
                dBSportDataDetail.setTimezone(sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8));
                int i9 = columnIndexOrThrow16;
                int i10 = columnIndexOrThrow6;
                int i11 = columnIndexOrThrow7;
                dBSportDataDetail.setModifiedTime(sQLiteStatementPrepare.getLong(i9));
                int i12 = columnIndexOrThrow17;
                dBSportDataDetail.setUpdated((int) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i12;
                dBSportDataDetail.setDataVersion((int) sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow19;
                dBSportDataDetail.setWorkout((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i14;
                dBSportDataDetail.setSedentaryState((int) sQLiteStatementPrepare.getLong(i15));
                int i16 = columnIndexOrThrow21;
                columnIndexOrThrow20 = i15;
                dBSportDataDetail.setAmountOfExercise((int) sQLiteStatementPrepare.getLong(i16));
                arrayList2.add(dBSportDataDetail);
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow6 = i10;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow21 = i16;
                columnIndexOrThrow18 = i13;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow7 = i11;
                arrayList = arrayList2;
                columnIndexOrThrow16 = i9;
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

    public static /* synthetic */ Long F(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_time) from DBSportDataDetail where ssoid = ? and modified_time between ? and ?");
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

    public static /* synthetic */ List G(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataDetail where ssoid = ? and start_time between ? and ? and display = ? group by start_time order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.STEPS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.ALTITUDE_OFFSET);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_state");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "amount_of_exercise");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataDetail dBSportDataDetail = new DBSportDataDetail();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBSportDataDetail.setSportDetailId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataDetail.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataDetail.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSportDataDetail.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBSportDataDetail.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataDetail.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataDetail.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataDetail.setSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataDetail.setDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataDetail.setCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataDetail.setAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSportDataDetail.setDisplay((int) sQLiteStatementPrepare.getLong(i3));
                int i7 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i4;
                int i8 = columnIndexOrThrow5;
                dBSportDataDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i9 = columnIndexOrThrow15;
                dBSportDataDetail.setTimezone(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                int i10 = columnIndexOrThrow16;
                int i11 = columnIndexOrThrow6;
                int i12 = columnIndexOrThrow7;
                dBSportDataDetail.setModifiedTime(sQLiteStatementPrepare.getLong(i10));
                int i13 = columnIndexOrThrow17;
                dBSportDataDetail.setUpdated((int) sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i13;
                dBSportDataDetail.setDataVersion((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow19;
                dBSportDataDetail.setWorkout((int) sQLiteStatementPrepare.getLong(i15));
                int i16 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i15;
                dBSportDataDetail.setSedentaryState((int) sQLiteStatementPrepare.getLong(i16));
                int i17 = columnIndexOrThrow21;
                columnIndexOrThrow20 = i16;
                dBSportDataDetail.setAmountOfExercise((int) sQLiteStatementPrepare.getLong(i17));
                arrayList2.add(dBSportDataDetail);
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow6 = i11;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow21 = i17;
                columnIndexOrThrow18 = i14;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow7 = i12;
                arrayList = arrayList2;
                columnIndexOrThrow16 = i10;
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

    public static /* synthetic */ List H(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataDetail where ssoid = ? and start_time between ? and ? order by start_time desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.STEPS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.ALTITUDE_OFFSET);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_state");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "amount_of_exercise");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataDetail dBSportDataDetail = new DBSportDataDetail();
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                dBSportDataDetail.setSportDetailId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataDetail.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataDetail.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSportDataDetail.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBSportDataDetail.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataDetail.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataDetail.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataDetail.setSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataDetail.setDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataDetail.setCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataDetail.setAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSportDataDetail.setDisplay((int) sQLiteStatementPrepare.getLong(i));
                int i5 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i2;
                int i6 = columnIndexOrThrow5;
                dBSportDataDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                dBSportDataDetail.setTimezone(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                int i9 = columnIndexOrThrow6;
                int i10 = columnIndexOrThrow7;
                dBSportDataDetail.setModifiedTime(sQLiteStatementPrepare.getLong(i8));
                int i11 = columnIndexOrThrow17;
                dBSportDataDetail.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i11;
                dBSportDataDetail.setDataVersion((int) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow19;
                dBSportDataDetail.setWorkout((int) sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i13;
                dBSportDataDetail.setSedentaryState((int) sQLiteStatementPrepare.getLong(i14));
                columnIndexOrThrow20 = i14;
                int i15 = columnIndexOrThrow21;
                dBSportDataDetail.setAmountOfExercise((int) sQLiteStatementPrepare.getLong(i15));
                arrayList2.add(dBSportDataDetail);
                columnIndexOrThrow13 = i;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow6 = i9;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow21 = i15;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow7 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow5 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List I(String str, long j, long j2, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataDetail where ssoid = ? and start_time between ? and ? and display = ? order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc limit ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.STEPS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.ALTITUDE_OFFSET);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_state");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "amount_of_exercise");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataDetail dBSportDataDetail = new DBSportDataDetail();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBSportDataDetail.setSportDetailId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataDetail.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataDetail.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSportDataDetail.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBSportDataDetail.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataDetail.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataDetail.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataDetail.setSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataDetail.setDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataDetail.setCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataDetail.setAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSportDataDetail.setDisplay((int) sQLiteStatementPrepare.getLong(i4));
                int i8 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i5;
                dBSportDataDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i9 = columnIndexOrThrow15;
                dBSportDataDetail.setTimezone(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                int i10 = columnIndexOrThrow16;
                columnIndexOrThrow15 = i9;
                dBSportDataDetail.setModifiedTime(sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i10;
                dBSportDataDetail.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow18;
                int i13 = columnIndexOrThrow5;
                dBSportDataDetail.setDataVersion((int) sQLiteStatementPrepare.getLong(i12));
                int i14 = columnIndexOrThrow19;
                columnIndexOrThrow18 = i12;
                dBSportDataDetail.setWorkout((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i14;
                dBSportDataDetail.setSedentaryState((int) sQLiteStatementPrepare.getLong(i15));
                int i16 = columnIndexOrThrow21;
                dBSportDataDetail.setAmountOfExercise((int) sQLiteStatementPrepare.getLong(i16));
                arrayList2.add(dBSportDataDetail);
                columnIndexOrThrow5 = i13;
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow20 = i15;
                columnIndexOrThrow21 = i16;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow3 = i7;
                columnIndexOrThrow4 = i8;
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
    public static List<Class<?>> M() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List t(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataDetail where ssoid = ? and steps > 0 and start_time between ? and ? group by device_unique_id");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.STEPS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.ALTITUDE_OFFSET);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_state");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "amount_of_exercise");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataDetail dBSportDataDetail = new DBSportDataDetail();
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                dBSportDataDetail.setSportDetailId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataDetail.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataDetail.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSportDataDetail.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBSportDataDetail.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataDetail.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataDetail.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataDetail.setSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataDetail.setDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataDetail.setCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataDetail.setAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSportDataDetail.setDisplay((int) sQLiteStatementPrepare.getLong(i));
                int i5 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i2;
                int i6 = columnIndexOrThrow5;
                dBSportDataDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                dBSportDataDetail.setTimezone(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                int i9 = columnIndexOrThrow6;
                int i10 = columnIndexOrThrow7;
                dBSportDataDetail.setModifiedTime(sQLiteStatementPrepare.getLong(i8));
                int i11 = columnIndexOrThrow17;
                dBSportDataDetail.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i11;
                dBSportDataDetail.setDataVersion((int) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow19;
                dBSportDataDetail.setWorkout((int) sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i13;
                dBSportDataDetail.setSedentaryState((int) sQLiteStatementPrepare.getLong(i14));
                columnIndexOrThrow20 = i14;
                int i15 = columnIndexOrThrow21;
                dBSportDataDetail.setAmountOfExercise((int) sQLiteStatementPrepare.getLong(i15));
                arrayList2.add(dBSportDataDetail);
                columnIndexOrThrow13 = i;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow6 = i9;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow21 = i15;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow7 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow5 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer u(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSportDataDetail where ssoid = ?");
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

    public static /* synthetic */ List w(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataDetail where ssoid = ? and start_time >= ? and end_time <= ? and display = 1 order by start_time desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.STEPS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.ALTITUDE_OFFSET);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_state");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "amount_of_exercise");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataDetail dBSportDataDetail = new DBSportDataDetail();
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                dBSportDataDetail.setSportDetailId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataDetail.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataDetail.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSportDataDetail.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBSportDataDetail.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataDetail.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataDetail.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataDetail.setSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataDetail.setDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataDetail.setCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataDetail.setAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSportDataDetail.setDisplay((int) sQLiteStatementPrepare.getLong(i));
                int i5 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i2;
                int i6 = columnIndexOrThrow5;
                dBSportDataDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                dBSportDataDetail.setTimezone(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                int i9 = columnIndexOrThrow6;
                int i10 = columnIndexOrThrow7;
                dBSportDataDetail.setModifiedTime(sQLiteStatementPrepare.getLong(i8));
                int i11 = columnIndexOrThrow17;
                dBSportDataDetail.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i11;
                dBSportDataDetail.setDataVersion((int) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow19;
                dBSportDataDetail.setWorkout((int) sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i13;
                dBSportDataDetail.setSedentaryState((int) sQLiteStatementPrepare.getLong(i14));
                columnIndexOrThrow20 = i14;
                int i15 = columnIndexOrThrow21;
                dBSportDataDetail.setAmountOfExercise((int) sQLiteStatementPrepare.getLong(i15));
                arrayList2.add(dBSportDataDetail);
                columnIndexOrThrow13 = i;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow6 = i9;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow21 = i15;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow7 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow5 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List y(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataDetail where ssoid = ? and start_time >= ? and end_time <= ? and display = 1 order by start_time desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.STEPS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSportDetailTable.ALTITUDE_OFFSET);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_state");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "amount_of_exercise");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataDetail dBSportDataDetail = new DBSportDataDetail();
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                dBSportDataDetail.setSportDetailId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataDetail.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataDetail.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSportDataDetail.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBSportDataDetail.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataDetail.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataDetail.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataDetail.setSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataDetail.setDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataDetail.setCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataDetail.setAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSportDataDetail.setDisplay((int) sQLiteStatementPrepare.getLong(i));
                int i5 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i2;
                int i6 = columnIndexOrThrow5;
                dBSportDataDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                dBSportDataDetail.setTimezone(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                int i9 = columnIndexOrThrow6;
                int i10 = columnIndexOrThrow7;
                dBSportDataDetail.setModifiedTime(sQLiteStatementPrepare.getLong(i8));
                int i11 = columnIndexOrThrow17;
                dBSportDataDetail.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i11;
                dBSportDataDetail.setDataVersion((int) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow19;
                dBSportDataDetail.setWorkout((int) sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i13;
                dBSportDataDetail.setSedentaryState((int) sQLiteStatementPrepare.getLong(i14));
                columnIndexOrThrow20 = i14;
                int i15 = columnIndexOrThrow21;
                dBSportDataDetail.setAmountOfExercise((int) sQLiteStatementPrepare.getLong(i15));
                arrayList2.add(dBSportDataDetail);
                columnIndexOrThrow13 = i;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow6 = i9;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow21 = i15;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow7 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow5 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer z(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSportDataDetail where ssoid = ?");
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

    public final DBSportDataDetail K(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_category");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "start_time");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "end_time");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sport_mode");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBSportDetailTable.STEPS);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "distance");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "calories");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBSportDetailTable.ALTITUDE_OFFSET);
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_time");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_version");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "workout");
        int columnIndex20 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sedentary_state");
        int columnIndex21 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "amount_of_exercise");
        DBSportDataDetail dBSportDataDetail = new DBSportDataDetail();
        if (columnIndex != -1) {
            dBSportDataDetail.setSportDetailId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBSportDataDetail.setClientDataId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBSportDataDetail.setSsoid(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBSportDataDetail.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBSportDataDetail.setDeviceType(sQLiteStatement.isNull(columnIndex5) ? null : sQLiteStatement.getText(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBSportDataDetail.setStartTimestamp(sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBSportDataDetail.setEndTimestamp(sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBSportDataDetail.setSportMode((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBSportDataDetail.setSteps((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBSportDataDetail.setDistance((int) sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBSportDataDetail.setCalories(sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBSportDataDetail.setAltitudeOffset((int) sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBSportDataDetail.setDisplay((int) sQLiteStatement.getLong(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBSportDataDetail.setSyncStatus((int) sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBSportDataDetail.setTimezone(sQLiteStatement.isNull(columnIndex15) ? null : sQLiteStatement.getText(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBSportDataDetail.setModifiedTime(sQLiteStatement.getLong(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBSportDataDetail.setUpdated((int) sQLiteStatement.getLong(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBSportDataDetail.setDataVersion((int) sQLiteStatement.getLong(columnIndex18));
        }
        if (columnIndex19 != -1) {
            dBSportDataDetail.setWorkout((int) sQLiteStatement.getLong(columnIndex19));
        }
        if (columnIndex20 != -1) {
            dBSportDataDetail.setSedentaryState((int) sQLiteStatement.getLong(columnIndex20));
        }
        if (columnIndex21 != -1) {
            dBSportDataDetail.setAmountOfExercise((int) sQLiteStatement.getLong(columnIndex21));
        }
        return dBSportDataDetail;
    }

    public final DBSportDataStat L(@NonNull SQLiteStatement sQLiteStatement) {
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
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_altitude_offset");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_duration");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_workout_minutes");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_fragmented_workout_count");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_move_about_times");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex20 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_time");
        int columnIndex21 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "current_day_steps_goal");
        int columnIndex22 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "steps_goal_complete");
        int columnIndex23 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "current_day_calories_goal");
        int columnIndex24 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "calories_goal_complete");
        int columnIndex25 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "current_day_workout_goal");
        int columnIndex26 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "workout_goal_complete");
        int columnIndex27 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "current_day_move_about_times_goal");
        int columnIndex28 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "move_about_times_goal_complete");
        int columnIndex29 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_amount_of_exercise");
        int columnIndex30 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "day_goal_complete");
        int columnIndex31 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sedentary_total_duration");
        int columnIndex32 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sedentary_counts");
        int columnIndex33 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_static_cal");
        int columnIndex34 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "mjk_total_calories_goal");
        int columnIndex35 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "mjk_intake_calories_goal");
        int columnIndex36 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "static_cal_source");
        int columnIndex37 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "extension");
        int columnIndex38 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        int columnIndex39 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "update_timestamp");
        DBSportDataStat dBSportDataStat = new DBSportDataStat();
        if (columnIndex != -1) {
            dBSportDataStat.setSportStatId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBSportDataStat.setClientDataId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBSportDataStat.setSsoid(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBSportDataStat.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBSportDataStat.setStartTimestamp(sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBSportDataStat.setEndTimestamp(sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBSportDataStat.setDate((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBSportDataStat.setSportMode((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBSportDataStat.setTotalSteps((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBSportDataStat.setTotalDistance((int) sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBSportDataStat.setTotalCalories(sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBSportDataStat.setTotalDuration(sQLiteStatement.getLong(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBSportDataStat.setTotalFragmentedWorkoutCount(sQLiteStatement.isNull(columnIndex15) ? null : Long.valueOf(sQLiteStatement.getLong(columnIndex15)));
        }
        if (columnIndex16 != -1) {
            dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatement.getLong(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBSportDataStat.setDisplay((int) sQLiteStatement.getLong(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBSportDataStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex18));
        }
        if (columnIndex19 != -1) {
            dBSportDataStat.setTimezone(sQLiteStatement.isNull(columnIndex19) ? null : sQLiteStatement.getText(columnIndex19));
        }
        if (columnIndex20 != -1) {
            dBSportDataStat.setModifiedTime(sQLiteStatement.getLong(columnIndex20));
        }
        if (columnIndex21 != -1) {
            dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatement.getLong(columnIndex21));
        }
        if (columnIndex22 != -1) {
            dBSportDataStat.setStepsGoalComplete((int) sQLiteStatement.getLong(columnIndex22));
        }
        if (columnIndex23 != -1) {
            dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatement.getLong(columnIndex23));
        }
        if (columnIndex24 != -1) {
            dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatement.getLong(columnIndex24));
        }
        if (columnIndex25 != -1) {
            dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatement.getLong(columnIndex25));
        }
        if (columnIndex26 != -1) {
            dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatement.getLong(columnIndex26));
        }
        if (columnIndex27 != -1) {
            dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatement.getLong(columnIndex27));
        }
        if (columnIndex28 != -1) {
            dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatement.getLong(columnIndex28));
        }
        if (columnIndex29 != -1) {
            dBSportDataStat.setTotalAmountOfExercise(sQLiteStatement.getLong(columnIndex29));
        }
        if (columnIndex30 != -1) {
            dBSportDataStat.setDayGoalComplete((int) sQLiteStatement.getLong(columnIndex30));
        }
        if (columnIndex31 != -1) {
            dBSportDataStat.setSedentaryTotalDuration(sQLiteStatement.getLong(columnIndex31));
        }
        if (columnIndex32 != -1) {
            dBSportDataStat.setSedentaryCounts(sQLiteStatement.getLong(columnIndex32));
        }
        if (columnIndex33 != -1) {
            dBSportDataStat.setTotalStaticCal(sQLiteStatement.getLong(columnIndex33));
        }
        if (columnIndex34 != -1) {
            dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatement.getLong(columnIndex34));
        }
        if (columnIndex35 != -1) {
            dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatement.getLong(columnIndex35));
        }
        if (columnIndex36 != -1) {
            dBSportDataStat.setStaticCalSource((int) sQLiteStatement.getLong(columnIndex36));
        }
        if (columnIndex37 != -1) {
            dBSportDataStat.setExtension(sQLiteStatement.isNull(columnIndex37) ? null : sQLiteStatement.getText(columnIndex37));
        }
        if (columnIndex38 != -1) {
            dBSportDataStat.setUpdated((int) sQLiteStatement.getLong(columnIndex38));
        }
        if (columnIndex39 != -1) {
            dBSportDataStat.setUpdateTimestamp(sQLiteStatement.getLong(columnIndex39));
        }
        return dBSportDataStat;
    }

    public final /* synthetic */ List N(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(K(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer O(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }

    public final /* synthetic */ List P(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(L(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List Q(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List R(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(L(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer S(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<Long> a(final List<DBSportDataDetail> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.g6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.Q(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public int b(final List<DBSportDataDetail> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.d6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.S(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataDetail> c(final String str, final long j, final long j2, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.w5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.I(str, j, j2, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.z5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.u(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataDetail> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.a6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.B(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataDetail> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.j6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.y(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.e6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.z(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.u5k
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.b6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.F(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataDetail> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.y5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.E(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public int j(final List<DBSportDataDetail> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.x5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.O(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataDetail> k(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.l6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.H(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataDetail> l(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.m6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.G(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataDetail> m(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.i6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.N(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataDetail> n(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.k6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.w(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataStat> o(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.h6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.P(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataDetail> p(final String str, final List<String> list, final List<Long> list2) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBSportDataDetail where ssoid = ");
        sb.append("?");
        sb.append(" and device_unique_id in (");
        final int size = list == null ? 1 : list.size();
        StringUtil.appendPlaceholders(sb, size);
        sb.append(") and start_time in (");
        StringUtil.appendPlaceholders(sb, list2 == null ? 1 : list2.size());
        sb.append(")");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.c6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.A(string, str, list, size, list2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataStat> q(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.v5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.R(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u5k
    public List<DBSportDataDetail> r(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.f6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6k.t(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }
}
