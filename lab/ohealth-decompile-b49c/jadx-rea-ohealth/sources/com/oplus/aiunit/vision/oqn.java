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
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengineservice.db.table.DBTrackMetadata;
import com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class oqn implements dqn {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBTrackMetadata> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBTrackMetadata> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBTrackMetadata> d = new c();

    public class a extends EntityInsertAdapter<DBTrackMetadata> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTrackMetadata dBTrackMetadata) {
            sQLiteStatement.mo4745bindLong(1, dBTrackMetadata.getAvgPace());
            sQLiteStatement.mo4745bindLong(2, dBTrackMetadata.getBestPace());
            sQLiteStatement.mo4745bindLong(3, dBTrackMetadata.getAvgHR());
            sQLiteStatement.mo4745bindLong(4, dBTrackMetadata.getMaxHR());
            sQLiteStatement.mo4745bindLong(5, dBTrackMetadata.getMinHR());
            sQLiteStatement.mo4745bindLong(6, dBTrackMetadata.getAvgStepRate());
            sQLiteStatement.mo4745bindLong(7, dBTrackMetadata.getBestStepRate());
            sQLiteStatement.mo4745bindLong(8, dBTrackMetadata.getTotalDistance());
            sQLiteStatement.mo4745bindLong(9, dBTrackMetadata.getTotalCalories());
            sQLiteStatement.mo4745bindLong(10, dBTrackMetadata.getTotalSteps());
            sQLiteStatement.mo4745bindLong(11, dBTrackMetadata.getTotalTime());
            sQLiteStatement.mo4745bindLong(12, dBTrackMetadata.getTotalClimb());
            if (dBTrackMetadata.getSportName() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBTrackMetadata.getSportName());
            }
            sQLiteStatement.mo4745bindLong(14, dBTrackMetadata.getAbnormalTrack());
            sQLiteStatement.mo4744bindDouble(15, dBTrackMetadata.getMaxVo2());
            if (dBTrackMetadata.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBTrackMetadata.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(17, dBTrackMetadata.getSportMode());
            if (dBTrackMetadata.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBTrackMetadata.getDeviceUniqueId());
            }
            if (dBTrackMetadata.getDeviceCategory() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBTrackMetadata.getDeviceCategory());
            }
            sQLiteStatement.mo4745bindLong(20, dBTrackMetadata.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(21, dBTrackMetadata.getEndTimestamp());
            if (dBTrackMetadata.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBTrackMetadata.getClientDataId());
            }
            sQLiteStatement.mo4745bindLong(23, dBTrackMetadata.getDate());
            if (dBTrackMetadata.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4747bindText(24, dBTrackMetadata.getTimezone());
            }
            if (dBTrackMetadata.getRunExtra() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4747bindText(25, dBTrackMetadata.getRunExtra());
            }
            if (dBTrackMetadata.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(26);
            } else {
                sQLiteStatement.mo4747bindText(26, dBTrackMetadata.getExtension());
            }
            if (dBTrackMetadata.getStrengthTrainingExtra() == null) {
                sQLiteStatement.mo4746bindNull(27);
            } else {
                sQLiteStatement.mo4747bindText(27, dBTrackMetadata.getStrengthTrainingExtra());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBTrackMetadata` (`avg_pace`,`best_pace`,`avg_hr`,`max_hr`,`min_hr`,`avg_step_rate`,`best_step_rate`,`total_distance`,`total_calories`,`total_steps`,`total_time`,`total_climb`,`sport_name`,`abnormal_track`,`max_vo2`,`ssoid`,`sport_mode`,`device_unique_id`,`device_category`,`start_timestamp`,`end_timestamp`,`client_data_id`,`date`,`timezone`,`run_extra`,`extension`,`strength_training_extra`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBTrackMetadata> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTrackMetadata dBTrackMetadata) {
            if (dBTrackMetadata.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBTrackMetadata.getClientDataId());
            }
            if (dBTrackMetadata.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBTrackMetadata.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(3, dBTrackMetadata.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBTrackMetadata.getEndTimestamp());
            if (dBTrackMetadata.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBTrackMetadata.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(6, dBTrackMetadata.getSportMode());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBTrackMetadata` WHERE `client_data_id` = ? AND `ssoid` = ? AND `start_timestamp` = ? AND `end_timestamp` = ? AND `device_unique_id` = ? AND `sport_mode` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBTrackMetadata> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTrackMetadata dBTrackMetadata) {
            sQLiteStatement.mo4745bindLong(1, dBTrackMetadata.getAvgPace());
            sQLiteStatement.mo4745bindLong(2, dBTrackMetadata.getBestPace());
            sQLiteStatement.mo4745bindLong(3, dBTrackMetadata.getAvgHR());
            sQLiteStatement.mo4745bindLong(4, dBTrackMetadata.getMaxHR());
            sQLiteStatement.mo4745bindLong(5, dBTrackMetadata.getMinHR());
            sQLiteStatement.mo4745bindLong(6, dBTrackMetadata.getAvgStepRate());
            sQLiteStatement.mo4745bindLong(7, dBTrackMetadata.getBestStepRate());
            sQLiteStatement.mo4745bindLong(8, dBTrackMetadata.getTotalDistance());
            sQLiteStatement.mo4745bindLong(9, dBTrackMetadata.getTotalCalories());
            sQLiteStatement.mo4745bindLong(10, dBTrackMetadata.getTotalSteps());
            sQLiteStatement.mo4745bindLong(11, dBTrackMetadata.getTotalTime());
            sQLiteStatement.mo4745bindLong(12, dBTrackMetadata.getTotalClimb());
            if (dBTrackMetadata.getSportName() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBTrackMetadata.getSportName());
            }
            sQLiteStatement.mo4745bindLong(14, dBTrackMetadata.getAbnormalTrack());
            sQLiteStatement.mo4744bindDouble(15, dBTrackMetadata.getMaxVo2());
            if (dBTrackMetadata.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBTrackMetadata.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(17, dBTrackMetadata.getSportMode());
            if (dBTrackMetadata.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBTrackMetadata.getDeviceUniqueId());
            }
            if (dBTrackMetadata.getDeviceCategory() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBTrackMetadata.getDeviceCategory());
            }
            sQLiteStatement.mo4745bindLong(20, dBTrackMetadata.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(21, dBTrackMetadata.getEndTimestamp());
            if (dBTrackMetadata.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBTrackMetadata.getClientDataId());
            }
            sQLiteStatement.mo4745bindLong(23, dBTrackMetadata.getDate());
            if (dBTrackMetadata.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4747bindText(24, dBTrackMetadata.getTimezone());
            }
            if (dBTrackMetadata.getRunExtra() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4747bindText(25, dBTrackMetadata.getRunExtra());
            }
            if (dBTrackMetadata.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(26);
            } else {
                sQLiteStatement.mo4747bindText(26, dBTrackMetadata.getExtension());
            }
            if (dBTrackMetadata.getStrengthTrainingExtra() == null) {
                sQLiteStatement.mo4746bindNull(27);
            } else {
                sQLiteStatement.mo4747bindText(27, dBTrackMetadata.getStrengthTrainingExtra());
            }
            if (dBTrackMetadata.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(28);
            } else {
                sQLiteStatement.mo4747bindText(28, dBTrackMetadata.getClientDataId());
            }
            if (dBTrackMetadata.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(29);
            } else {
                sQLiteStatement.mo4747bindText(29, dBTrackMetadata.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(30, dBTrackMetadata.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(31, dBTrackMetadata.getEndTimestamp());
            if (dBTrackMetadata.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(32);
            } else {
                sQLiteStatement.mo4747bindText(32, dBTrackMetadata.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(33, dBTrackMetadata.getSportMode());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBTrackMetadata` SET `avg_pace` = ?,`best_pace` = ?,`avg_hr` = ?,`max_hr` = ?,`min_hr` = ?,`avg_step_rate` = ?,`best_step_rate` = ?,`total_distance` = ?,`total_calories` = ?,`total_steps` = ?,`total_time` = ?,`total_climb` = ?,`sport_name` = ?,`abnormal_track` = ?,`max_vo2` = ?,`ssoid` = ?,`sport_mode` = ?,`device_unique_id` = ?,`device_category` = ?,`start_timestamp` = ?,`end_timestamp` = ?,`client_data_id` = ?,`date` = ?,`timezone` = ?,`run_extra` = ?,`extension` = ?,`strength_training_extra` = ? WHERE `client_data_id` = ? AND `ssoid` = ? AND `start_timestamp` = ? AND `end_timestamp` = ? AND `device_unique_id` = ? AND `sport_mode` = ?";
        }
    }

    public oqn(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer j(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBTrackMetadata where ssoid = ?");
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

    public static /* synthetic */ List l(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        String text2;
        String text3;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBTrackMetadata where ssoid = ? and start_timestamp >= ? and end_timestamp <= ? order by start_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Element.ELEMENT_NAME_AVG_PACE);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Element.ELEMENT_NAME_BEST_PACE);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_hr");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_step_rate");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "best_step_rate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_distance");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calories");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_steps");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_climb");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.SPORT_NAME);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.ABNORMAL_TRACK);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_vo2");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "run_extra");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "strength_training_extra");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBTrackMetadata dBTrackMetadata = new DBTrackMetadata();
                int i2 = columnIndexOrThrow14;
                dBTrackMetadata.setAvgPace((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBTrackMetadata.setBestPace((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBTrackMetadata.setAvgHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBTrackMetadata.setMaxHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBTrackMetadata.setMinHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBTrackMetadata.setAvgStepRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBTrackMetadata.setBestStepRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBTrackMetadata.setTotalDistance(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBTrackMetadata.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBTrackMetadata.setTotalSteps(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBTrackMetadata.setTotalTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBTrackMetadata.setTotalClimb(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = columnIndexOrThrow13;
                dBTrackMetadata.setSportName(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                int i3 = columnIndexOrThrow3;
                columnIndexOrThrow14 = i2;
                int i4 = columnIndexOrThrow2;
                dBTrackMetadata.setAbnormalTrack((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i5 = columnIndexOrThrow15;
                int i6 = columnIndexOrThrow4;
                dBTrackMetadata.setMaxVo2((float) sQLiteStatementPrepare.getDouble(i5));
                int i7 = columnIndexOrThrow16;
                dBTrackMetadata.setSsoid(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow17;
                dBTrackMetadata.setSportMode((int) sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow18;
                dBTrackMetadata.setDeviceUniqueId(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                int i10 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i10)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(i10);
                }
                dBTrackMetadata.setDeviceCategory(text);
                int i11 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i10;
                dBTrackMetadata.setStartTimestamp(sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow21;
                dBTrackMetadata.setEndTimestamp(sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow22;
                dBTrackMetadata.setClientDataId(sQLiteStatementPrepare.isNull(i13) ? null : sQLiteStatementPrepare.getText(i13));
                int i14 = columnIndexOrThrow23;
                dBTrackMetadata.setDate((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow24;
                dBTrackMetadata.setTimezone(sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15));
                int i16 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i16)) {
                    columnIndexOrThrow20 = i11;
                    text2 = null;
                } else {
                    columnIndexOrThrow20 = i11;
                    text2 = sQLiteStatementPrepare.getText(i16);
                }
                dBTrackMetadata.setRunExtra(text2);
                int i17 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i17)) {
                    columnIndexOrThrow26 = i17;
                    text3 = null;
                } else {
                    columnIndexOrThrow26 = i17;
                    text3 = sQLiteStatementPrepare.getText(i17);
                }
                dBTrackMetadata.setExtension(text3);
                int i18 = columnIndexOrThrow27;
                columnIndexOrThrow27 = i18;
                dBTrackMetadata.setStrengthTrainingExtra(sQLiteStatementPrepare.isNull(i18) ? null : sQLiteStatementPrepare.getText(i18));
                arrayList2.add(dBTrackMetadata);
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow16 = i7;
                columnIndexOrThrow17 = i8;
                columnIndexOrThrow21 = i12;
                columnIndexOrThrow22 = i13;
                columnIndexOrThrow23 = i14;
                arrayList = arrayList2;
                columnIndexOrThrow24 = i15;
                columnIndexOrThrow25 = i16;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i3;
                columnIndexOrThrow = i;
                columnIndexOrThrow18 = i9;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBTrackMetadata n(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBTrackMetadata where ssoid = ? and client_data_id = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Element.ELEMENT_NAME_AVG_PACE);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Element.ELEMENT_NAME_BEST_PACE);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_hr");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_step_rate");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "best_step_rate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_distance");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calories");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_steps");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_climb");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.SPORT_NAME);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.ABNORMAL_TRACK);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_vo2");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "run_extra");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "strength_training_extra");
            DBTrackMetadata dBTrackMetadata = null;
            if (sQLiteStatementPrepare.step()) {
                DBTrackMetadata dBTrackMetadata2 = new DBTrackMetadata();
                dBTrackMetadata2.setAvgPace((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBTrackMetadata2.setBestPace((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBTrackMetadata2.setAvgHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBTrackMetadata2.setMaxHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBTrackMetadata2.setMinHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBTrackMetadata2.setAvgStepRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBTrackMetadata2.setBestStepRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBTrackMetadata2.setTotalDistance(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBTrackMetadata2.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBTrackMetadata2.setTotalSteps(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBTrackMetadata2.setTotalTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBTrackMetadata2.setTotalClimb(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBTrackMetadata2.setSportName(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBTrackMetadata2.setAbnormalTrack((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBTrackMetadata2.setMaxVo2((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow15));
                dBTrackMetadata2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow16));
                dBTrackMetadata2.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
                dBTrackMetadata2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow18));
                dBTrackMetadata2.setDeviceCategory(sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow19));
                dBTrackMetadata2.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                dBTrackMetadata2.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow21));
                dBTrackMetadata2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow22) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow22));
                dBTrackMetadata2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow23));
                dBTrackMetadata2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow24));
                dBTrackMetadata2.setRunExtra(sQLiteStatementPrepare.isNull(columnIndexOrThrow25) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow25));
                dBTrackMetadata2.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow26));
                dBTrackMetadata2.setStrengthTrainingExtra(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow27));
                dBTrackMetadata = dBTrackMetadata2;
            }
            sQLiteStatementPrepare.close();
            return dBTrackMetadata;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List p(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        String text2;
        String text3;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBTrackMetadata where ssoid = ? and start_timestamp between ? and ? order by start_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Element.ELEMENT_NAME_AVG_PACE);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Element.ELEMENT_NAME_BEST_PACE);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_hr");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_step_rate");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "best_step_rate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_distance");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calories");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_steps");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_climb");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.SPORT_NAME);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.ABNORMAL_TRACK);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_vo2");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "run_extra");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "strength_training_extra");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBTrackMetadata dBTrackMetadata = new DBTrackMetadata();
                int i2 = columnIndexOrThrow14;
                dBTrackMetadata.setAvgPace((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBTrackMetadata.setBestPace((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBTrackMetadata.setAvgHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBTrackMetadata.setMaxHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBTrackMetadata.setMinHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBTrackMetadata.setAvgStepRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBTrackMetadata.setBestStepRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBTrackMetadata.setTotalDistance(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBTrackMetadata.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBTrackMetadata.setTotalSteps(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBTrackMetadata.setTotalTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBTrackMetadata.setTotalClimb(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = columnIndexOrThrow13;
                dBTrackMetadata.setSportName(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                int i3 = columnIndexOrThrow3;
                columnIndexOrThrow14 = i2;
                int i4 = columnIndexOrThrow2;
                dBTrackMetadata.setAbnormalTrack((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i5 = columnIndexOrThrow15;
                int i6 = columnIndexOrThrow4;
                dBTrackMetadata.setMaxVo2((float) sQLiteStatementPrepare.getDouble(i5));
                int i7 = columnIndexOrThrow16;
                dBTrackMetadata.setSsoid(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow17;
                dBTrackMetadata.setSportMode((int) sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow18;
                dBTrackMetadata.setDeviceUniqueId(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                int i10 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i10)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(i10);
                }
                dBTrackMetadata.setDeviceCategory(text);
                int i11 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i10;
                dBTrackMetadata.setStartTimestamp(sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow21;
                dBTrackMetadata.setEndTimestamp(sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow22;
                dBTrackMetadata.setClientDataId(sQLiteStatementPrepare.isNull(i13) ? null : sQLiteStatementPrepare.getText(i13));
                int i14 = columnIndexOrThrow23;
                dBTrackMetadata.setDate((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow24;
                dBTrackMetadata.setTimezone(sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15));
                int i16 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i16)) {
                    columnIndexOrThrow20 = i11;
                    text2 = null;
                } else {
                    columnIndexOrThrow20 = i11;
                    text2 = sQLiteStatementPrepare.getText(i16);
                }
                dBTrackMetadata.setRunExtra(text2);
                int i17 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i17)) {
                    columnIndexOrThrow26 = i17;
                    text3 = null;
                } else {
                    columnIndexOrThrow26 = i17;
                    text3 = sQLiteStatementPrepare.getText(i17);
                }
                dBTrackMetadata.setExtension(text3);
                int i18 = columnIndexOrThrow27;
                columnIndexOrThrow27 = i18;
                dBTrackMetadata.setStrengthTrainingExtra(sQLiteStatementPrepare.isNull(i18) ? null : sQLiteStatementPrepare.getText(i18));
                arrayList2.add(dBTrackMetadata);
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow16 = i7;
                columnIndexOrThrow17 = i8;
                columnIndexOrThrow21 = i12;
                columnIndexOrThrow22 = i13;
                columnIndexOrThrow23 = i14;
                arrayList = arrayList2;
                columnIndexOrThrow24 = i15;
                columnIndexOrThrow25 = i16;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i3;
                columnIndexOrThrow = i;
                columnIndexOrThrow18 = i9;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Object q(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBTrackMetadata where ssoid = ? and start_timestamp = ? and end_timestamp = ? and sport_mode = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return null;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Object s(String str, String str2, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBTrackMetadata where ssoid = ? and device_unique_id = ? and start_timestamp = ? and end_timestamp = ? and sport_mode = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            sQLiteStatementPrepare.mo4745bindLong(5, i);
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return null;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List t(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        int i3;
        String text2;
        String text3;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBTrackMetadata where ssoid = ? and end_timestamp between ? and ? order by case when ? = 1 then end_timestamp end desc, case when ? = 0 then end_timestamp end asc");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Element.ELEMENT_NAME_AVG_PACE);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Element.ELEMENT_NAME_BEST_PACE);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_hr");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_step_rate");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "best_step_rate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_distance");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calories");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_steps");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_climb");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.SPORT_NAME);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.ABNORMAL_TRACK);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_vo2");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "run_extra");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "strength_training_extra");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBTrackMetadata dBTrackMetadata = new DBTrackMetadata();
                int i4 = columnIndexOrThrow14;
                dBTrackMetadata.setAvgPace((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBTrackMetadata.setBestPace((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBTrackMetadata.setAvgHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBTrackMetadata.setMaxHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBTrackMetadata.setMinHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBTrackMetadata.setAvgStepRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBTrackMetadata.setBestStepRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBTrackMetadata.setTotalDistance(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBTrackMetadata.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBTrackMetadata.setTotalSteps(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBTrackMetadata.setTotalTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBTrackMetadata.setTotalClimb(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = columnIndexOrThrow13;
                dBTrackMetadata.setSportName(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                int i5 = columnIndexOrThrow3;
                columnIndexOrThrow14 = i4;
                int i6 = columnIndexOrThrow2;
                dBTrackMetadata.setAbnormalTrack((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                int i8 = columnIndexOrThrow4;
                dBTrackMetadata.setMaxVo2((float) sQLiteStatementPrepare.getDouble(i7));
                int i9 = columnIndexOrThrow16;
                dBTrackMetadata.setSsoid(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                int i10 = columnIndexOrThrow17;
                dBTrackMetadata.setSportMode((int) sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow18;
                dBTrackMetadata.setDeviceUniqueId(sQLiteStatementPrepare.isNull(i11) ? null : sQLiteStatementPrepare.getText(i11));
                int i12 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i12)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(i12);
                }
                dBTrackMetadata.setDeviceCategory(text);
                int i13 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i12;
                dBTrackMetadata.setStartTimestamp(sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow21;
                dBTrackMetadata.setEndTimestamp(sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow22;
                dBTrackMetadata.setClientDataId(sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15));
                columnIndexOrThrow21 = i14;
                columnIndexOrThrow22 = i15;
                int i16 = columnIndexOrThrow23;
                dBTrackMetadata.setDate((int) sQLiteStatementPrepare.getLong(i16));
                int i17 = columnIndexOrThrow24;
                dBTrackMetadata.setTimezone(sQLiteStatementPrepare.isNull(i17) ? null : sQLiteStatementPrepare.getText(i17));
                int i18 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i18)) {
                    i3 = i13;
                    text2 = null;
                } else {
                    i3 = i13;
                    text2 = sQLiteStatementPrepare.getText(i18);
                }
                dBTrackMetadata.setRunExtra(text2);
                int i19 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i19)) {
                    columnIndexOrThrow26 = i19;
                    text3 = null;
                } else {
                    columnIndexOrThrow26 = i19;
                    text3 = sQLiteStatementPrepare.getText(i19);
                }
                dBTrackMetadata.setExtension(text3);
                int i20 = columnIndexOrThrow27;
                columnIndexOrThrow27 = i20;
                dBTrackMetadata.setStrengthTrainingExtra(sQLiteStatementPrepare.isNull(i20) ? null : sQLiteStatementPrepare.getText(i20));
                arrayList2.add(dBTrackMetadata);
                arrayList = arrayList2;
                columnIndexOrThrow25 = i18;
                columnIndexOrThrow23 = i16;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow = i2;
                columnIndexOrThrow17 = i10;
                columnIndexOrThrow20 = i3;
                columnIndexOrThrow18 = i11;
                columnIndexOrThrow24 = i17;
                columnIndexOrThrow2 = i6;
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
    public static List<Class<?>> v() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.dqn
    public List<Long> a(final List<DBTrackMetadata> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.hqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dqn
    public List<DBTrackMetadata> b(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.eqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.y(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dqn
    public void c(final String str, final long j, final long j2, final int i) {
        DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.jqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oqn.q(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dqn
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.mqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oqn.j(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.dqn
    public int e(final DBTrackMetadata dBTrackMetadata) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.fqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(dBTrackMetadata, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.dqn
    public List<DBTrackMetadata> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.iqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oqn.l(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dqn
    public DBTrackMetadata g(final String str, final String str2) {
        return (DBTrackMetadata) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oqn.n(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dqn
    public List<DBTrackMetadata> h(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.kqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oqn.t(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dqn
    public void i(final String str, final String str2, final long j, final long j2, final int i) {
        DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.lqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oqn.s(str, str2, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dqn
    public List<DBTrackMetadata> k(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oqn.p(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    public final DBTrackMetadata u(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, Element.ELEMENT_NAME_AVG_PACE);
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, Element.ELEMENT_NAME_BEST_PACE);
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "avg_hr");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_hr");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "min_hr");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "avg_step_rate");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "best_step_rate");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_distance");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_calories");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_steps");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_time");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_climb");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSportMetadata.SPORT_NAME);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSportMetadata.ABNORMAL_TRACK);
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_vo2");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sport_mode");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_category");
        int columnIndex20 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "start_timestamp");
        int columnIndex21 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "end_timestamp");
        int columnIndex22 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex23 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex24 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex25 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "run_extra");
        int columnIndex26 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "extension");
        int columnIndex27 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "strength_training_extra");
        DBTrackMetadata dBTrackMetadata = new DBTrackMetadata();
        if (columnIndex != -1) {
            dBTrackMetadata.setAvgPace((int) sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBTrackMetadata.setBestPace((int) sQLiteStatement.getLong(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBTrackMetadata.setAvgHR((int) sQLiteStatement.getLong(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBTrackMetadata.setMaxHR((int) sQLiteStatement.getLong(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBTrackMetadata.setMinHR((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBTrackMetadata.setAvgStepRate((int) sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBTrackMetadata.setBestStepRate((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBTrackMetadata.setTotalDistance(sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBTrackMetadata.setTotalCalories(sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBTrackMetadata.setTotalSteps(sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBTrackMetadata.setTotalTime(sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBTrackMetadata.setTotalClimb(sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBTrackMetadata.setSportName(sQLiteStatement.isNull(columnIndex13) ? null : sQLiteStatement.getText(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBTrackMetadata.setAbnormalTrack((int) sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBTrackMetadata.setMaxVo2((float) sQLiteStatement.getDouble(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBTrackMetadata.setSsoid(sQLiteStatement.isNull(columnIndex16) ? null : sQLiteStatement.getText(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBTrackMetadata.setSportMode((int) sQLiteStatement.getLong(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBTrackMetadata.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex18) ? null : sQLiteStatement.getText(columnIndex18));
        }
        if (columnIndex19 != -1) {
            dBTrackMetadata.setDeviceCategory(sQLiteStatement.isNull(columnIndex19) ? null : sQLiteStatement.getText(columnIndex19));
        }
        if (columnIndex20 != -1) {
            dBTrackMetadata.setStartTimestamp(sQLiteStatement.getLong(columnIndex20));
        }
        if (columnIndex21 != -1) {
            dBTrackMetadata.setEndTimestamp(sQLiteStatement.getLong(columnIndex21));
        }
        if (columnIndex22 != -1) {
            dBTrackMetadata.setClientDataId(sQLiteStatement.isNull(columnIndex22) ? null : sQLiteStatement.getText(columnIndex22));
        }
        if (columnIndex23 != -1) {
            dBTrackMetadata.setDate((int) sQLiteStatement.getLong(columnIndex23));
        }
        if (columnIndex24 != -1) {
            dBTrackMetadata.setTimezone(sQLiteStatement.isNull(columnIndex24) ? null : sQLiteStatement.getText(columnIndex24));
        }
        if (columnIndex25 != -1) {
            dBTrackMetadata.setRunExtra(sQLiteStatement.isNull(columnIndex25) ? null : sQLiteStatement.getText(columnIndex25));
        }
        if (columnIndex26 != -1) {
            dBTrackMetadata.setExtension(sQLiteStatement.isNull(columnIndex26) ? null : sQLiteStatement.getText(columnIndex26));
        }
        if (columnIndex27 != -1) {
            dBTrackMetadata.setStrengthTrainingExtra(sQLiteStatement.isNull(columnIndex27) ? null : sQLiteStatement.getText(columnIndex27));
        }
        return dBTrackMetadata;
    }

    public final /* synthetic */ Integer w(DBTrackMetadata dBTrackMetadata, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handle(sQLiteConnection, dBTrackMetadata));
    }

    public final /* synthetic */ List x(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List y(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(u(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }
}
