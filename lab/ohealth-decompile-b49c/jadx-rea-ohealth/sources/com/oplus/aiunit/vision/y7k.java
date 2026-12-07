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
public final class y7k implements y6k {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSportDataStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSportDataStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSportDataStat> d = new c();

    public class a extends EntityInsertAdapter<DBSportDataStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSportDataStat dBSportDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBSportDataStat.getSportStatId());
            if (dBSportDataStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSportDataStat.getClientDataId());
            }
            if (dBSportDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSportDataStat.getSsoid());
            }
            if (dBSportDataStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSportDataStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBSportDataStat.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBSportDataStat.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBSportDataStat.getDate());
            sQLiteStatement.mo4745bindLong(8, dBSportDataStat.getSportMode());
            sQLiteStatement.mo4745bindLong(9, dBSportDataStat.getTotalSteps());
            sQLiteStatement.mo4745bindLong(10, dBSportDataStat.getTotalDistance());
            sQLiteStatement.mo4745bindLong(11, dBSportDataStat.getTotalCalories());
            sQLiteStatement.mo4745bindLong(12, dBSportDataStat.getTotalAltitudeOffset());
            sQLiteStatement.mo4745bindLong(13, dBSportDataStat.getTotalDuration());
            sQLiteStatement.mo4745bindLong(14, dBSportDataStat.getTotalWorkoutMinutes());
            if (dBSportDataStat.getTotalFragmentedWorkoutCount() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4745bindLong(15, dBSportDataStat.getTotalFragmentedWorkoutCount().longValue());
            }
            sQLiteStatement.mo4745bindLong(16, dBSportDataStat.getTotalMoveAboutTimes());
            sQLiteStatement.mo4745bindLong(17, dBSportDataStat.getDisplay());
            sQLiteStatement.mo4745bindLong(18, dBSportDataStat.getSyncStatus());
            if (dBSportDataStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBSportDataStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(20, dBSportDataStat.getModifiedTime());
            sQLiteStatement.mo4745bindLong(21, dBSportDataStat.getCurrentDayStepsGoal());
            sQLiteStatement.mo4745bindLong(22, dBSportDataStat.getStepsGoalComplete());
            sQLiteStatement.mo4745bindLong(23, dBSportDataStat.getCurrentDayCaloriesGoal());
            sQLiteStatement.mo4745bindLong(24, dBSportDataStat.getCaloriesGoalComplete());
            sQLiteStatement.mo4745bindLong(25, dBSportDataStat.getCurrentDayWorkoutGoal());
            sQLiteStatement.mo4745bindLong(26, dBSportDataStat.getWorkoutGoalComplete());
            sQLiteStatement.mo4745bindLong(27, dBSportDataStat.getCurrentDayMoveAboutTimesGoal());
            sQLiteStatement.mo4745bindLong(28, dBSportDataStat.getMoveAboutTimesGoalComplete());
            sQLiteStatement.mo4745bindLong(29, dBSportDataStat.getTotalAmountOfExercise());
            sQLiteStatement.mo4745bindLong(30, dBSportDataStat.getDayGoalComplete());
            sQLiteStatement.mo4745bindLong(31, dBSportDataStat.getSedentaryTotalDuration());
            sQLiteStatement.mo4745bindLong(32, dBSportDataStat.getSedentaryCounts());
            sQLiteStatement.mo4745bindLong(33, dBSportDataStat.getTotalStaticCal());
            sQLiteStatement.mo4745bindLong(34, dBSportDataStat.getMjkTotalCaloriesGoal());
            sQLiteStatement.mo4745bindLong(35, dBSportDataStat.getMjkIntakeCaloriesGoal());
            sQLiteStatement.mo4745bindLong(36, dBSportDataStat.getStaticCalSource());
            if (dBSportDataStat.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(37);
            } else {
                sQLiteStatement.mo4747bindText(37, dBSportDataStat.getExtension());
            }
            sQLiteStatement.mo4745bindLong(38, dBSportDataStat.getUpdated());
            sQLiteStatement.mo4745bindLong(39, dBSportDataStat.getUpdateTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSportDataStat` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`start_time`,`end_time`,`date`,`sport_mode`,`total_steps`,`total_distance`,`total_calories`,`total_altitude_offset`,`total_duration`,`total_workout_minutes`,`total_fragmented_workout_count`,`total_move_about_times`,`display`,`sync_status`,`timezone`,`modified_time`,`current_day_steps_goal`,`steps_goal_complete`,`current_day_calories_goal`,`calories_goal_complete`,`current_day_workout_goal`,`workout_goal_complete`,`current_day_move_about_times_goal`,`move_about_times_goal_complete`,`total_amount_of_exercise`,`day_goal_complete`,`sedentary_total_duration`,`sedentary_counts`,`total_static_cal`,`mjk_total_calories_goal`,`mjk_intake_calories_goal`,`static_cal_source`,`extension`,`updated`,`update_timestamp`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSportDataStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSportDataStat dBSportDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBSportDataStat.getSportStatId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSportDataStat` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSportDataStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSportDataStat dBSportDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBSportDataStat.getSportStatId());
            if (dBSportDataStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSportDataStat.getClientDataId());
            }
            if (dBSportDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSportDataStat.getSsoid());
            }
            if (dBSportDataStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSportDataStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBSportDataStat.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBSportDataStat.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBSportDataStat.getDate());
            sQLiteStatement.mo4745bindLong(8, dBSportDataStat.getSportMode());
            sQLiteStatement.mo4745bindLong(9, dBSportDataStat.getTotalSteps());
            sQLiteStatement.mo4745bindLong(10, dBSportDataStat.getTotalDistance());
            sQLiteStatement.mo4745bindLong(11, dBSportDataStat.getTotalCalories());
            sQLiteStatement.mo4745bindLong(12, dBSportDataStat.getTotalAltitudeOffset());
            sQLiteStatement.mo4745bindLong(13, dBSportDataStat.getTotalDuration());
            sQLiteStatement.mo4745bindLong(14, dBSportDataStat.getTotalWorkoutMinutes());
            if (dBSportDataStat.getTotalFragmentedWorkoutCount() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4745bindLong(15, dBSportDataStat.getTotalFragmentedWorkoutCount().longValue());
            }
            sQLiteStatement.mo4745bindLong(16, dBSportDataStat.getTotalMoveAboutTimes());
            sQLiteStatement.mo4745bindLong(17, dBSportDataStat.getDisplay());
            sQLiteStatement.mo4745bindLong(18, dBSportDataStat.getSyncStatus());
            if (dBSportDataStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBSportDataStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(20, dBSportDataStat.getModifiedTime());
            sQLiteStatement.mo4745bindLong(21, dBSportDataStat.getCurrentDayStepsGoal());
            sQLiteStatement.mo4745bindLong(22, dBSportDataStat.getStepsGoalComplete());
            sQLiteStatement.mo4745bindLong(23, dBSportDataStat.getCurrentDayCaloriesGoal());
            sQLiteStatement.mo4745bindLong(24, dBSportDataStat.getCaloriesGoalComplete());
            sQLiteStatement.mo4745bindLong(25, dBSportDataStat.getCurrentDayWorkoutGoal());
            sQLiteStatement.mo4745bindLong(26, dBSportDataStat.getWorkoutGoalComplete());
            sQLiteStatement.mo4745bindLong(27, dBSportDataStat.getCurrentDayMoveAboutTimesGoal());
            sQLiteStatement.mo4745bindLong(28, dBSportDataStat.getMoveAboutTimesGoalComplete());
            sQLiteStatement.mo4745bindLong(29, dBSportDataStat.getTotalAmountOfExercise());
            sQLiteStatement.mo4745bindLong(30, dBSportDataStat.getDayGoalComplete());
            sQLiteStatement.mo4745bindLong(31, dBSportDataStat.getSedentaryTotalDuration());
            sQLiteStatement.mo4745bindLong(32, dBSportDataStat.getSedentaryCounts());
            sQLiteStatement.mo4745bindLong(33, dBSportDataStat.getTotalStaticCal());
            sQLiteStatement.mo4745bindLong(34, dBSportDataStat.getMjkTotalCaloriesGoal());
            sQLiteStatement.mo4745bindLong(35, dBSportDataStat.getMjkIntakeCaloriesGoal());
            sQLiteStatement.mo4745bindLong(36, dBSportDataStat.getStaticCalSource());
            if (dBSportDataStat.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(37);
            } else {
                sQLiteStatement.mo4747bindText(37, dBSportDataStat.getExtension());
            }
            sQLiteStatement.mo4745bindLong(38, dBSportDataStat.getUpdated());
            sQLiteStatement.mo4745bindLong(39, dBSportDataStat.getUpdateTimestamp());
            sQLiteStatement.mo4745bindLong(40, dBSportDataStat.getSportStatId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR REPLACE `DBSportDataStat` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`start_time` = ?,`end_time` = ?,`date` = ?,`sport_mode` = ?,`total_steps` = ?,`total_distance` = ?,`total_calories` = ?,`total_altitude_offset` = ?,`total_duration` = ?,`total_workout_minutes` = ?,`total_fragmented_workout_count` = ?,`total_move_about_times` = ?,`display` = ?,`sync_status` = ?,`timezone` = ?,`modified_time` = ?,`current_day_steps_goal` = ?,`steps_goal_complete` = ?,`current_day_calories_goal` = ?,`calories_goal_complete` = ?,`current_day_workout_goal` = ?,`workout_goal_complete` = ?,`current_day_move_about_times_goal` = ?,`move_about_times_goal_complete` = ?,`total_amount_of_exercise` = ?,`day_goal_complete` = ?,`sedentary_total_duration` = ?,`sedentary_counts` = ?,`total_static_cal` = ?,`mjk_total_calories_goal` = ?,`mjk_intake_calories_goal` = ?,`static_cal_source` = ?,`extension` = ?,`updated` = ?,`update_timestamp` = ? WHERE `_id` = ?";
        }
    }

    public y7k(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List A(int i, String str, long j, long j2, String str2, String str3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select 0 as _id,  ssoid, device_unique_id, start_time, end_time, -2 as sport_mode, sync_status, ? as date, display, timezone, 0 as modified_time, updated, sum(steps) as total_steps, 0 as current_day_steps_goal, 0 as steps_goal_complete, sum(distance) as total_distance, sum(calories) as total_calories, 0 as total_amount_of_exercise, sum(workout) as total_workout_minutes, 0 as total_fragmented_workout_count, sum(sedentary_state) as sedentary_total_duration, sum(altitude_offset) as total_altitude_offset, sum(end_time - start_time) as total_duration, 0 as current_day_calories_goal, 0 as current_day_workout_goal, 0 as workout_goal_complete, 0 as current_day_move_about_times_goal, 0 as move_about_times_goal_complete, 0 as calories_goal_complete, 0 as day_goal_complete, 0 as sedentary_total_duration, 0 as sedentary_counts, 0 as total_static_cal, 0 as total_move_about_times, 0 as mjk_total_calories_goal, 0 as mjk_intake_calories_goal, 0 as static_cal_source, max(start_time) as update_timestamp from (select * from DBSportDataDetail where ssoid = ? and start_time between ? and ? and display = 1 group by device_unique_id, start_time) group by ? order by ?");
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, i);
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                sQLiteStatementPrepare.mo4747bindText(5, str2);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(6);
            } else {
                sQLiteStatementPrepare.mo4747bindText(6, str3);
            }
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSportDataStat dBSportDataStat = new DBSportDataStat();
                dBSportDataStat.setSportStatId(sQLiteStatementPrepare.getLong(0));
                Long lValueOf = null;
                dBSportDataStat.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBSportDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBSportDataStat.setStartTimestamp(sQLiteStatementPrepare.getLong(3));
                dBSportDataStat.setEndTimestamp(sQLiteStatementPrepare.getLong(4));
                dBSportDataStat.setSportMode((int) sQLiteStatementPrepare.getLong(5));
                dBSportDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(6));
                dBSportDataStat.setDate((int) sQLiteStatementPrepare.getLong(7));
                dBSportDataStat.setDisplay((int) sQLiteStatementPrepare.getLong(8));
                dBSportDataStat.setTimezone(sQLiteStatementPrepare.isNull(9) ? null : sQLiteStatementPrepare.getText(9));
                dBSportDataStat.setModifiedTime(sQLiteStatementPrepare.getLong(10));
                dBSportDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(11));
                dBSportDataStat.setTotalSteps((int) sQLiteStatementPrepare.getLong(12));
                dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(13));
                dBSportDataStat.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(14));
                dBSportDataStat.setTotalDistance((int) sQLiteStatementPrepare.getLong(15));
                dBSportDataStat.setTotalCalories(sQLiteStatementPrepare.getLong(16));
                dBSportDataStat.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(17));
                dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(18));
                if (!sQLiteStatementPrepare.isNull(19)) {
                    lValueOf = Long.valueOf(sQLiteStatementPrepare.getLong(19));
                }
                dBSportDataStat.setTotalFragmentedWorkoutCount(lValueOf);
                dBSportDataStat.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(20));
                dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(21));
                dBSportDataStat.setTotalDuration(sQLiteStatementPrepare.getLong(22));
                dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(23));
                dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(24));
                dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(25));
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(26));
                dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(27));
                dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(28));
                dBSportDataStat.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(29));
                dBSportDataStat.setSedentaryCounts(sQLiteStatementPrepare.getLong(31));
                dBSportDataStat.setTotalStaticCal(sQLiteStatementPrepare.getLong(32));
                dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(33));
                dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(34));
                dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(35));
                dBSportDataStat.setStaticCalSource((int) sQLiteStatementPrepare.getLong(36));
                dBSportDataStat.setUpdateTimestamp(sQLiteStatementPrepare.getLong(37));
                arrayList.add(dBSportDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBSportDataStat B(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataStat where ssoid = ? and sport_mode = ? and date = ? order by date asc");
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
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_altitude_offset");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_workout_minutes");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_fragmented_workout_count");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_move_about_times");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_steps_goal");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "steps_goal_complete");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_calories_goal");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories_goal_complete");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_workout_goal");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout_goal_complete");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_move_about_times_goal");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "move_about_times_goal_complete");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_amount_of_exercise");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "day_goal_complete");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_total_duration");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_counts");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_static_cal");
            int columnIndexOrThrow34 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_total_calories_goal");
            int columnIndexOrThrow35 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_intake_calories_goal");
            int columnIndexOrThrow36 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "static_cal_source");
            int columnIndexOrThrow37 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow38 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow39 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            DBSportDataStat dBSportDataStat = null;
            if (sQLiteStatementPrepare.step()) {
                DBSportDataStat dBSportDataStat2 = new DBSportDataStat();
                dBSportDataStat2.setSportStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataStat2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataStat2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataStat2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSportDataStat2.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSportDataStat2.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataStat2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataStat2.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataStat2.setTotalSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataStat2.setTotalDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataStat2.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataStat2.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSportDataStat2.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBSportDataStat2.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBSportDataStat2.setTotalFragmentedWorkoutCount(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow15)));
                dBSportDataStat2.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBSportDataStat2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
                dBSportDataStat2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBSportDataStat2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow19));
                dBSportDataStat2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                dBSportDataStat2.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow21));
                dBSportDataStat2.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow22));
                dBSportDataStat2.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow23));
                dBSportDataStat2.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow24));
                dBSportDataStat2.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow25));
                dBSportDataStat2.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow26));
                dBSportDataStat2.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow27));
                dBSportDataStat2.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow28));
                dBSportDataStat2.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(columnIndexOrThrow29));
                dBSportDataStat2.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow30));
                dBSportDataStat2.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow31));
                dBSportDataStat2.setSedentaryCounts(sQLiteStatementPrepare.getLong(columnIndexOrThrow32));
                dBSportDataStat2.setTotalStaticCal(sQLiteStatementPrepare.getLong(columnIndexOrThrow33));
                dBSportDataStat2.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow34));
                dBSportDataStat2.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow35));
                dBSportDataStat2.setStaticCalSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow36));
                dBSportDataStat2.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow37) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow37));
                dBSportDataStat2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow38));
                dBSportDataStat2.setUpdateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow39));
                dBSportDataStat = dBSportDataStat2;
            }
            sQLiteStatementPrepare.close();
            return dBSportDataStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List C(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataStat where ssoid = ? and date between ? and ? and sport_mode = ? order by date asc");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_steps");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_altitude_offset");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_workout_minutes");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_fragmented_workout_count");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_move_about_times");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_steps_goal");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "steps_goal_complete");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_calories_goal");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories_goal_complete");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_workout_goal");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout_goal_complete");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_move_about_times_goal");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "move_about_times_goal_complete");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_amount_of_exercise");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "day_goal_complete");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_total_duration");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_counts");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_static_cal");
            int columnIndexOrThrow34 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_total_calories_goal");
            int columnIndexOrThrow35 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_intake_calories_goal");
            int columnIndexOrThrow36 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "static_cal_source");
            int columnIndexOrThrow37 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow38 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow39 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataStat dBSportDataStat = new DBSportDataStat();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBSportDataStat.setSportStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBSportDataStat.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSportDataStat.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataStat.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataStat.setTotalSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataStat.setTotalDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataStat.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i8 = columnIndexOrThrow4;
                dBSportDataStat.setTotalDuration(sQLiteStatementPrepare.getLong(i4));
                dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(i5));
                int i9 = columnIndexOrThrow15;
                dBSportDataStat.setTotalFragmentedWorkoutCount(sQLiteStatementPrepare.isNull(i9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i9)));
                int i10 = columnIndexOrThrow16;
                dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow17;
                int i12 = columnIndexOrThrow5;
                int i13 = columnIndexOrThrow6;
                dBSportDataStat.setDisplay((int) sQLiteStatementPrepare.getLong(i11));
                int i14 = columnIndexOrThrow18;
                dBSportDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow19;
                dBSportDataStat.setTimezone(sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15));
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow18 = i14;
                int i16 = columnIndexOrThrow20;
                dBSportDataStat.setModifiedTime(sQLiteStatementPrepare.getLong(i16));
                columnIndexOrThrow19 = i15;
                columnIndexOrThrow20 = i16;
                int i17 = columnIndexOrThrow21;
                dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(i17));
                int i18 = columnIndexOrThrow22;
                dBSportDataStat.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(i18));
                columnIndexOrThrow21 = i17;
                columnIndexOrThrow22 = i18;
                int i19 = columnIndexOrThrow23;
                dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(i19));
                columnIndexOrThrow23 = i19;
                int i20 = columnIndexOrThrow24;
                dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(i20));
                int i21 = columnIndexOrThrow25;
                dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(i21));
                columnIndexOrThrow24 = i20;
                columnIndexOrThrow25 = i21;
                int i22 = columnIndexOrThrow26;
                dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(i22));
                columnIndexOrThrow26 = i22;
                int i23 = columnIndexOrThrow27;
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(i23));
                int i24 = columnIndexOrThrow28;
                dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(i24));
                columnIndexOrThrow27 = i23;
                columnIndexOrThrow28 = i24;
                int i25 = columnIndexOrThrow29;
                dBSportDataStat.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(i25));
                columnIndexOrThrow29 = i25;
                int i26 = columnIndexOrThrow30;
                dBSportDataStat.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(i26));
                int i27 = columnIndexOrThrow31;
                dBSportDataStat.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(i27));
                columnIndexOrThrow30 = i26;
                columnIndexOrThrow31 = i27;
                int i28 = columnIndexOrThrow32;
                dBSportDataStat.setSedentaryCounts(sQLiteStatementPrepare.getLong(i28));
                columnIndexOrThrow32 = i28;
                int i29 = columnIndexOrThrow33;
                dBSportDataStat.setTotalStaticCal(sQLiteStatementPrepare.getLong(i29));
                int i30 = columnIndexOrThrow34;
                dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(i30));
                columnIndexOrThrow33 = i29;
                columnIndexOrThrow34 = i30;
                int i31 = columnIndexOrThrow35;
                dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(i31));
                columnIndexOrThrow35 = i31;
                int i32 = columnIndexOrThrow36;
                dBSportDataStat.setStaticCalSource((int) sQLiteStatementPrepare.getLong(i32));
                int i33 = columnIndexOrThrow37;
                dBSportDataStat.setExtension(sQLiteStatementPrepare.isNull(i33) ? null : sQLiteStatementPrepare.getText(i33));
                columnIndexOrThrow36 = i32;
                columnIndexOrThrow37 = i33;
                int i34 = columnIndexOrThrow38;
                dBSportDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i34));
                columnIndexOrThrow38 = i34;
                int i35 = columnIndexOrThrow39;
                dBSportDataStat.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i35));
                arrayList2.add(dBSportDataStat);
                columnIndexOrThrow5 = i12;
                columnIndexOrThrow6 = i13;
                columnIndexOrThrow39 = i35;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow14 = i5;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i7;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List E(int i, String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select 0 as _id,  ssoid, device_unique_id, start_time, end_time, sport_mode, sync_status, ? as date, display, timezone, 0 as modified_time, updated, sum(steps) as total_steps, 0 as current_day_steps_goal, 0 as steps_goal_complete, sum(distance) as total_distance, 0 as current_day_workout_goal, 0 as workout_goal_complete, 0 as current_day_move_about_times_goal, 0 as move_about_times_goal_complete, sum(calories) as total_calories, sum(workout) as total_workout_minutes, 0 as total_fragmented_workout_count, 0 as total_amount_of_exercise, sum(altitude_offset) as total_altitude_offset, sum(end_time - start_time) as total_duration, 0 as current_day_calories_goal, 0 as calories_goal_complete, 0 as day_goal_complete, 0 as sedentary_total_duration, 0 as sedentary_counts, 0 as total_static_cal, 0 as total_move_about_times, max(start_time) as update_timestamp, 0 as mjk_total_calories_goal, 0 as mjk_intake_calories_goal, 0 as static_cal_source from (select * from DBSportDataDetail where ssoid = ? and start_time between ? and ? group by device_unique_id, start_time) group by device_unique_id order by start_time desc");
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, i);
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSportDataStat dBSportDataStat = new DBSportDataStat();
                dBSportDataStat.setSportStatId(sQLiteStatementPrepare.getLong(0));
                Long lValueOf = null;
                dBSportDataStat.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBSportDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBSportDataStat.setStartTimestamp(sQLiteStatementPrepare.getLong(3));
                dBSportDataStat.setEndTimestamp(sQLiteStatementPrepare.getLong(4));
                dBSportDataStat.setSportMode((int) sQLiteStatementPrepare.getLong(5));
                dBSportDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(6));
                dBSportDataStat.setDate((int) sQLiteStatementPrepare.getLong(7));
                dBSportDataStat.setDisplay((int) sQLiteStatementPrepare.getLong(8));
                dBSportDataStat.setTimezone(sQLiteStatementPrepare.isNull(9) ? null : sQLiteStatementPrepare.getText(9));
                dBSportDataStat.setModifiedTime(sQLiteStatementPrepare.getLong(10));
                dBSportDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(11));
                dBSportDataStat.setTotalSteps((int) sQLiteStatementPrepare.getLong(12));
                dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(13));
                dBSportDataStat.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(14));
                dBSportDataStat.setTotalDistance((int) sQLiteStatementPrepare.getLong(15));
                dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(16));
                dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(17));
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(18));
                dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(19));
                dBSportDataStat.setTotalCalories(sQLiteStatementPrepare.getLong(20));
                dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(21));
                if (!sQLiteStatementPrepare.isNull(22)) {
                    lValueOf = Long.valueOf(sQLiteStatementPrepare.getLong(22));
                }
                dBSportDataStat.setTotalFragmentedWorkoutCount(lValueOf);
                dBSportDataStat.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(23));
                dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(24));
                dBSportDataStat.setTotalDuration(sQLiteStatementPrepare.getLong(25));
                dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(26));
                dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(27));
                dBSportDataStat.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(28));
                dBSportDataStat.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(29));
                dBSportDataStat.setSedentaryCounts(sQLiteStatementPrepare.getLong(30));
                dBSportDataStat.setTotalStaticCal(sQLiteStatementPrepare.getLong(31));
                dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(32));
                dBSportDataStat.setUpdateTimestamp(sQLiteStatementPrepare.getLong(33));
                dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(34));
                dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(35));
                dBSportDataStat.setStaticCalSource((int) sQLiteStatementPrepare.getLong(36));
                arrayList.add(dBSportDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer F(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSportDataStat where ssoid = ?");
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

    public static /* synthetic */ List G(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, start_time, end_time, date, sport_mode, total_steps, total_distance, total_calories, total_altitude_offset, total_duration, total_amount_of_exercise, total_move_about_times, total_workout_minutes, total_fragmented_workout_count, display, sync_status, current_day_steps_goal, steps_goal_complete, current_day_calories_goal, current_day_workout_goal, workout_goal_complete, current_day_move_about_times_goal, move_about_times_goal_complete, calories_goal_complete, day_goal_complete, sedentary_total_duration, sedentary_counts, total_static_cal, updated, modified_time, update_timestamp, mjk_total_calories_goal, mjk_intake_calories_goal, static_cal_source from DBSportDataStat where ssoid = ? and (sync_status = 0 or updated = 1) and start_time > 0 and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
                DBSportDataStat dBSportDataStat = new DBSportDataStat();
                dBSportDataStat.setSportStatId(sQLiteStatementPrepare.getLong(0));
                Long lValueOf = null;
                dBSportDataStat.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBSportDataStat.setStartTimestamp(sQLiteStatementPrepare.getLong(2));
                dBSportDataStat.setEndTimestamp(sQLiteStatementPrepare.getLong(3));
                dBSportDataStat.setDate((int) sQLiteStatementPrepare.getLong(4));
                dBSportDataStat.setSportMode((int) sQLiteStatementPrepare.getLong(5));
                dBSportDataStat.setTotalSteps((int) sQLiteStatementPrepare.getLong(6));
                dBSportDataStat.setTotalDistance((int) sQLiteStatementPrepare.getLong(7));
                dBSportDataStat.setTotalCalories(sQLiteStatementPrepare.getLong(8));
                dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(9));
                dBSportDataStat.setTotalDuration(sQLiteStatementPrepare.getLong(10));
                dBSportDataStat.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(11));
                dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(12));
                dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(13));
                if (!sQLiteStatementPrepare.isNull(14)) {
                    lValueOf = Long.valueOf(sQLiteStatementPrepare.getLong(14));
                }
                dBSportDataStat.setTotalFragmentedWorkoutCount(lValueOf);
                dBSportDataStat.setDisplay((int) sQLiteStatementPrepare.getLong(15));
                dBSportDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(16));
                dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(17));
                dBSportDataStat.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(18));
                dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(19));
                dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(20));
                dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(21));
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(22));
                dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(23));
                dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(24));
                dBSportDataStat.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(25));
                dBSportDataStat.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(26));
                dBSportDataStat.setSedentaryCounts(sQLiteStatementPrepare.getLong(27));
                dBSportDataStat.setTotalStaticCal(sQLiteStatementPrepare.getLong(28));
                dBSportDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(29));
                dBSportDataStat.setModifiedTime(sQLiteStatementPrepare.getLong(30));
                dBSportDataStat.setUpdateTimestamp(sQLiteStatementPrepare.getLong(31));
                dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(32));
                dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(33));
                dBSportDataStat.setStaticCalSource((int) sQLiteStatementPrepare.getLong(34));
                arrayList.add(dBSportDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List H(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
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
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_altitude_offset");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_workout_minutes");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_fragmented_workout_count");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_move_about_times");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_steps_goal");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "steps_goal_complete");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_calories_goal");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories_goal_complete");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_workout_goal");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout_goal_complete");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_move_about_times_goal");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "move_about_times_goal_complete");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_amount_of_exercise");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "day_goal_complete");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_total_duration");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_counts");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_static_cal");
            int columnIndexOrThrow34 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_total_calories_goal");
            int columnIndexOrThrow35 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_intake_calories_goal");
            int columnIndexOrThrow36 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "static_cal_source");
            int columnIndexOrThrow37 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow38 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow39 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataStat dBSportDataStat = new DBSportDataStat();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBSportDataStat.setSportStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBSportDataStat.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSportDataStat.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataStat.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataStat.setTotalSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataStat.setTotalDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataStat.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i6 = columnIndexOrThrow4;
                dBSportDataStat.setTotalDuration(sQLiteStatementPrepare.getLong(i2));
                dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(i3));
                int i7 = columnIndexOrThrow15;
                dBSportDataStat.setTotalFragmentedWorkoutCount(sQLiteStatementPrepare.isNull(i7) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i7)));
                int i8 = columnIndexOrThrow16;
                dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow17;
                int i10 = columnIndexOrThrow5;
                int i11 = columnIndexOrThrow6;
                dBSportDataStat.setDisplay((int) sQLiteStatementPrepare.getLong(i9));
                int i12 = columnIndexOrThrow18;
                dBSportDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow19;
                dBSportDataStat.setTimezone(sQLiteStatementPrepare.isNull(i13) ? null : sQLiteStatementPrepare.getText(i13));
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow18 = i12;
                int i14 = columnIndexOrThrow20;
                dBSportDataStat.setModifiedTime(sQLiteStatementPrepare.getLong(i14));
                columnIndexOrThrow19 = i13;
                columnIndexOrThrow20 = i14;
                int i15 = columnIndexOrThrow21;
                dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(i15));
                int i16 = columnIndexOrThrow22;
                dBSportDataStat.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(i16));
                columnIndexOrThrow21 = i15;
                columnIndexOrThrow22 = i16;
                int i17 = columnIndexOrThrow23;
                dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(i17));
                columnIndexOrThrow23 = i17;
                int i18 = columnIndexOrThrow24;
                dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(i18));
                int i19 = columnIndexOrThrow25;
                dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(i19));
                columnIndexOrThrow24 = i18;
                columnIndexOrThrow25 = i19;
                int i20 = columnIndexOrThrow26;
                dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(i20));
                columnIndexOrThrow26 = i20;
                int i21 = columnIndexOrThrow27;
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(i21));
                int i22 = columnIndexOrThrow28;
                dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(i22));
                columnIndexOrThrow27 = i21;
                columnIndexOrThrow28 = i22;
                int i23 = columnIndexOrThrow29;
                dBSportDataStat.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(i23));
                columnIndexOrThrow29 = i23;
                int i24 = columnIndexOrThrow30;
                dBSportDataStat.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(i24));
                int i25 = columnIndexOrThrow31;
                dBSportDataStat.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(i25));
                columnIndexOrThrow30 = i24;
                columnIndexOrThrow31 = i25;
                int i26 = columnIndexOrThrow32;
                dBSportDataStat.setSedentaryCounts(sQLiteStatementPrepare.getLong(i26));
                columnIndexOrThrow32 = i26;
                int i27 = columnIndexOrThrow33;
                dBSportDataStat.setTotalStaticCal(sQLiteStatementPrepare.getLong(i27));
                int i28 = columnIndexOrThrow34;
                dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(i28));
                columnIndexOrThrow33 = i27;
                columnIndexOrThrow34 = i28;
                int i29 = columnIndexOrThrow35;
                dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(i29));
                columnIndexOrThrow35 = i29;
                int i30 = columnIndexOrThrow36;
                dBSportDataStat.setStaticCalSource((int) sQLiteStatementPrepare.getLong(i30));
                int i31 = columnIndexOrThrow37;
                dBSportDataStat.setExtension(sQLiteStatementPrepare.isNull(i31) ? null : sQLiteStatementPrepare.getText(i31));
                columnIndexOrThrow36 = i30;
                columnIndexOrThrow37 = i31;
                int i32 = columnIndexOrThrow38;
                dBSportDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i32));
                columnIndexOrThrow38 = i32;
                int i33 = columnIndexOrThrow39;
                dBSportDataStat.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i33));
                arrayList2.add(dBSportDataStat);
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow6 = i11;
                columnIndexOrThrow39 = i33;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow14 = i3;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i5;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List I(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataStat where ssoid = ? and total_fragmented_workout_count > 0 and display != 2 limit 1");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_steps");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_distance");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calories");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_altitude_offset");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_workout_minutes");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_fragmented_workout_count");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_move_about_times");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_steps_goal");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "steps_goal_complete");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_calories_goal");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories_goal_complete");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_workout_goal");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout_goal_complete");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_move_about_times_goal");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "move_about_times_goal_complete");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_amount_of_exercise");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "day_goal_complete");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_total_duration");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_counts");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_static_cal");
            int columnIndexOrThrow34 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_total_calories_goal");
            int columnIndexOrThrow35 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_intake_calories_goal");
            int columnIndexOrThrow36 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "static_cal_source");
            int columnIndexOrThrow37 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow38 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow39 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataStat dBSportDataStat = new DBSportDataStat();
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                dBSportDataStat.setSportStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBSportDataStat.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSportDataStat.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataStat.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataStat.setTotalSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataStat.setTotalDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataStat.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i5 = columnIndexOrThrow4;
                dBSportDataStat.setTotalDuration(sQLiteStatementPrepare.getLong(i));
                dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(i2));
                int i6 = columnIndexOrThrow15;
                dBSportDataStat.setTotalFragmentedWorkoutCount(sQLiteStatementPrepare.isNull(i6) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i6)));
                int i7 = columnIndexOrThrow16;
                dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(i7));
                int i8 = columnIndexOrThrow5;
                int i9 = columnIndexOrThrow6;
                int i10 = columnIndexOrThrow17;
                dBSportDataStat.setDisplay((int) sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow18;
                dBSportDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow19;
                dBSportDataStat.setTimezone(sQLiteStatementPrepare.isNull(i12) ? null : sQLiteStatementPrepare.getText(i12));
                columnIndexOrThrow17 = i10;
                columnIndexOrThrow18 = i11;
                int i13 = columnIndexOrThrow20;
                dBSportDataStat.setModifiedTime(sQLiteStatementPrepare.getLong(i13));
                columnIndexOrThrow19 = i12;
                columnIndexOrThrow20 = i13;
                int i14 = columnIndexOrThrow21;
                dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow22;
                dBSportDataStat.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(i15));
                columnIndexOrThrow21 = i14;
                columnIndexOrThrow22 = i15;
                int i16 = columnIndexOrThrow23;
                dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(i16));
                columnIndexOrThrow23 = i16;
                int i17 = columnIndexOrThrow24;
                dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(i17));
                int i18 = columnIndexOrThrow25;
                dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(i18));
                columnIndexOrThrow24 = i17;
                columnIndexOrThrow25 = i18;
                int i19 = columnIndexOrThrow26;
                dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(i19));
                columnIndexOrThrow26 = i19;
                int i20 = columnIndexOrThrow27;
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(i20));
                int i21 = columnIndexOrThrow28;
                dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(i21));
                columnIndexOrThrow27 = i20;
                columnIndexOrThrow28 = i21;
                int i22 = columnIndexOrThrow29;
                dBSportDataStat.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(i22));
                columnIndexOrThrow29 = i22;
                int i23 = columnIndexOrThrow30;
                dBSportDataStat.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(i23));
                int i24 = columnIndexOrThrow31;
                dBSportDataStat.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(i24));
                columnIndexOrThrow30 = i23;
                columnIndexOrThrow31 = i24;
                int i25 = columnIndexOrThrow32;
                dBSportDataStat.setSedentaryCounts(sQLiteStatementPrepare.getLong(i25));
                columnIndexOrThrow32 = i25;
                int i26 = columnIndexOrThrow33;
                dBSportDataStat.setTotalStaticCal(sQLiteStatementPrepare.getLong(i26));
                int i27 = columnIndexOrThrow34;
                dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(i27));
                columnIndexOrThrow33 = i26;
                columnIndexOrThrow34 = i27;
                int i28 = columnIndexOrThrow35;
                dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(i28));
                columnIndexOrThrow35 = i28;
                int i29 = columnIndexOrThrow36;
                dBSportDataStat.setStaticCalSource((int) sQLiteStatementPrepare.getLong(i29));
                int i30 = columnIndexOrThrow37;
                dBSportDataStat.setExtension(sQLiteStatementPrepare.isNull(i30) ? null : sQLiteStatementPrepare.getText(i30));
                columnIndexOrThrow36 = i29;
                columnIndexOrThrow37 = i30;
                int i31 = columnIndexOrThrow38;
                dBSportDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i31));
                columnIndexOrThrow38 = i31;
                int i32 = columnIndexOrThrow39;
                dBSportDataStat.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i32));
                arrayList2.add(dBSportDataStat);
                columnIndexOrThrow5 = i8;
                columnIndexOrThrow6 = i9;
                columnIndexOrThrow39 = i32;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow16 = i7;
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow13 = i;
                columnIndexOrThrow14 = i2;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i4;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List K(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select 0 as _id, ssoid, client_data_id, start_time, end_time, date, sport_mode, total_steps, total_distance, total_calories, total_altitude_offset, total_duration, total_move_about_times, total_workout_minutes, total_fragmented_workout_count, display, sync_status, current_day_steps_goal, steps_goal_complete, current_day_calories_goal, current_day_workout_goal, workout_goal_complete, current_day_move_about_times_goal, move_about_times_goal_complete, calories_goal_complete, day_goal_complete, sedentary_total_duration, sedentary_counts, total_static_cal, updated, modified_time, update_timestamp, mjk_total_calories_goal, mjk_intake_calories_goal, static_cal_source, total_amount_of_exercise from DBSportDataStat where ssoid = ? and date between ? and ? order by date desc limit ?");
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
                DBSportDataStat dBSportDataStat = new DBSportDataStat();
                dBSportDataStat.setSportStatId(sQLiteStatementPrepare.getLong(0));
                Long lValueOf = null;
                dBSportDataStat.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBSportDataStat.setClientDataId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBSportDataStat.setStartTimestamp(sQLiteStatementPrepare.getLong(3));
                dBSportDataStat.setEndTimestamp(sQLiteStatementPrepare.getLong(4));
                dBSportDataStat.setDate((int) sQLiteStatementPrepare.getLong(5));
                dBSportDataStat.setSportMode((int) sQLiteStatementPrepare.getLong(6));
                dBSportDataStat.setTotalSteps((int) sQLiteStatementPrepare.getLong(7));
                dBSportDataStat.setTotalDistance((int) sQLiteStatementPrepare.getLong(8));
                dBSportDataStat.setTotalCalories(sQLiteStatementPrepare.getLong(9));
                dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(10));
                dBSportDataStat.setTotalDuration(sQLiteStatementPrepare.getLong(11));
                dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(12));
                dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(13));
                if (!sQLiteStatementPrepare.isNull(14)) {
                    lValueOf = Long.valueOf(sQLiteStatementPrepare.getLong(14));
                }
                dBSportDataStat.setTotalFragmentedWorkoutCount(lValueOf);
                dBSportDataStat.setDisplay((int) sQLiteStatementPrepare.getLong(15));
                dBSportDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(16));
                dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(17));
                dBSportDataStat.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(18));
                dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(19));
                dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(20));
                dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(21));
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(22));
                dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(23));
                dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(24));
                dBSportDataStat.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(25));
                dBSportDataStat.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(26));
                dBSportDataStat.setSedentaryCounts(sQLiteStatementPrepare.getLong(27));
                dBSportDataStat.setTotalStaticCal(sQLiteStatementPrepare.getLong(28));
                dBSportDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(29));
                dBSportDataStat.setModifiedTime(sQLiteStatementPrepare.getLong(30));
                dBSportDataStat.setUpdateTimestamp(sQLiteStatementPrepare.getLong(31));
                dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(32));
                dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(33));
                dBSportDataStat.setStaticCalSource((int) sQLiteStatementPrepare.getLong(34));
                dBSportDataStat.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(35));
                arrayList.add(dBSportDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List L(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataStat where ssoid = ? and date between ? and ? order by date desc");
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
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_altitude_offset");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_workout_minutes");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_fragmented_workout_count");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_move_about_times");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_steps_goal");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "steps_goal_complete");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_calories_goal");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories_goal_complete");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_workout_goal");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout_goal_complete");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_move_about_times_goal");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "move_about_times_goal_complete");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_amount_of_exercise");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "day_goal_complete");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_total_duration");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_counts");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_static_cal");
            int columnIndexOrThrow34 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_total_calories_goal");
            int columnIndexOrThrow35 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_intake_calories_goal");
            int columnIndexOrThrow36 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "static_cal_source");
            int columnIndexOrThrow37 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow38 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow39 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataStat dBSportDataStat = new DBSportDataStat();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBSportDataStat.setSportStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBSportDataStat.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSportDataStat.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataStat.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataStat.setTotalSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataStat.setTotalDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataStat.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i7 = columnIndexOrThrow4;
                dBSportDataStat.setTotalDuration(sQLiteStatementPrepare.getLong(i3));
                dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(i4));
                int i8 = columnIndexOrThrow15;
                dBSportDataStat.setTotalFragmentedWorkoutCount(sQLiteStatementPrepare.isNull(i8) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i8)));
                int i9 = columnIndexOrThrow16;
                dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow17;
                int i11 = columnIndexOrThrow5;
                int i12 = columnIndexOrThrow6;
                dBSportDataStat.setDisplay((int) sQLiteStatementPrepare.getLong(i10));
                int i13 = columnIndexOrThrow18;
                dBSportDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow19;
                dBSportDataStat.setTimezone(sQLiteStatementPrepare.isNull(i14) ? null : sQLiteStatementPrepare.getText(i14));
                columnIndexOrThrow17 = i10;
                columnIndexOrThrow18 = i13;
                int i15 = columnIndexOrThrow20;
                dBSportDataStat.setModifiedTime(sQLiteStatementPrepare.getLong(i15));
                columnIndexOrThrow19 = i14;
                columnIndexOrThrow20 = i15;
                int i16 = columnIndexOrThrow21;
                dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(i16));
                int i17 = columnIndexOrThrow22;
                dBSportDataStat.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(i17));
                columnIndexOrThrow21 = i16;
                columnIndexOrThrow22 = i17;
                int i18 = columnIndexOrThrow23;
                dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(i18));
                columnIndexOrThrow23 = i18;
                int i19 = columnIndexOrThrow24;
                dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(i19));
                int i20 = columnIndexOrThrow25;
                dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(i20));
                columnIndexOrThrow24 = i19;
                columnIndexOrThrow25 = i20;
                int i21 = columnIndexOrThrow26;
                dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(i21));
                columnIndexOrThrow26 = i21;
                int i22 = columnIndexOrThrow27;
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(i22));
                int i23 = columnIndexOrThrow28;
                dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(i23));
                columnIndexOrThrow27 = i22;
                columnIndexOrThrow28 = i23;
                int i24 = columnIndexOrThrow29;
                dBSportDataStat.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(i24));
                columnIndexOrThrow29 = i24;
                int i25 = columnIndexOrThrow30;
                dBSportDataStat.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(i25));
                int i26 = columnIndexOrThrow31;
                dBSportDataStat.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(i26));
                columnIndexOrThrow30 = i25;
                columnIndexOrThrow31 = i26;
                int i27 = columnIndexOrThrow32;
                dBSportDataStat.setSedentaryCounts(sQLiteStatementPrepare.getLong(i27));
                columnIndexOrThrow32 = i27;
                int i28 = columnIndexOrThrow33;
                dBSportDataStat.setTotalStaticCal(sQLiteStatementPrepare.getLong(i28));
                int i29 = columnIndexOrThrow34;
                dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(i29));
                columnIndexOrThrow33 = i28;
                columnIndexOrThrow34 = i29;
                int i30 = columnIndexOrThrow35;
                dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(i30));
                columnIndexOrThrow35 = i30;
                int i31 = columnIndexOrThrow36;
                dBSportDataStat.setStaticCalSource((int) sQLiteStatementPrepare.getLong(i31));
                int i32 = columnIndexOrThrow37;
                dBSportDataStat.setExtension(sQLiteStatementPrepare.isNull(i32) ? null : sQLiteStatementPrepare.getText(i32));
                columnIndexOrThrow36 = i31;
                columnIndexOrThrow37 = i32;
                int i33 = columnIndexOrThrow38;
                dBSportDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i33));
                columnIndexOrThrow38 = i33;
                int i34 = columnIndexOrThrow39;
                dBSportDataStat.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i34));
                arrayList2.add(dBSportDataStat);
                columnIndexOrThrow5 = i11;
                columnIndexOrThrow6 = i12;
                columnIndexOrThrow39 = i34;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow14 = i4;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer M(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSportDataStat where ssoid = ?");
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

    public static /* synthetic */ Long O(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_time) from DBSportDataStat where ssoid = ?");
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

    public static /* synthetic */ List Q(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportDataDetail where ssoid = ? and start_time between ? and ? group by device_unique_id order by start_time desc");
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

    public static /* synthetic */ List S(String str, String str2, List list, int i, int i2, SQLiteConnection sQLiteConnection) {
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
                int i3 = 2;
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i3);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i3, r4.intValue());
                    }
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
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_altitude_offset");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_workout_minutes");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_fragmented_workout_count");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_move_about_times");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_steps_goal");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "steps_goal_complete");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_calories_goal");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calories_goal_complete");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_workout_goal");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "workout_goal_complete");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "current_day_move_about_times_goal");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "move_about_times_goal_complete");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_amount_of_exercise");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "day_goal_complete");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_total_duration");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sedentary_counts");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_static_cal");
            int columnIndexOrThrow34 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_total_calories_goal");
            int columnIndexOrThrow35 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mjk_intake_calories_goal");
            int columnIndexOrThrow36 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "static_cal_source");
            int columnIndexOrThrow37 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow38 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow39 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSportDataStat dBSportDataStat = new DBSportDataStat();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBSportDataStat.setSportStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSportDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSportDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSportDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBSportDataStat.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSportDataStat.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSportDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSportDataStat.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSportDataStat.setTotalSteps((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSportDataStat.setTotalDistance((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSportDataStat.setTotalCalories(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i8 = columnIndexOrThrow4;
                dBSportDataStat.setTotalDuration(sQLiteStatementPrepare.getLong(i4));
                dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(i5));
                int i9 = columnIndexOrThrow15;
                dBSportDataStat.setTotalFragmentedWorkoutCount(sQLiteStatementPrepare.isNull(i9) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i9)));
                int i10 = columnIndexOrThrow16;
                dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow17;
                int i12 = columnIndexOrThrow5;
                int i13 = columnIndexOrThrow6;
                dBSportDataStat.setDisplay((int) sQLiteStatementPrepare.getLong(i11));
                int i14 = columnIndexOrThrow18;
                dBSportDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow19;
                dBSportDataStat.setTimezone(sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15));
                int i16 = columnIndexOrThrow20;
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow18 = i14;
                dBSportDataStat.setModifiedTime(sQLiteStatementPrepare.getLong(i16));
                columnIndexOrThrow19 = i15;
                columnIndexOrThrow20 = i16;
                int i17 = columnIndexOrThrow21;
                dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(i17));
                int i18 = columnIndexOrThrow22;
                dBSportDataStat.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(i18));
                columnIndexOrThrow21 = i17;
                columnIndexOrThrow22 = i18;
                int i19 = columnIndexOrThrow23;
                dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(i19));
                columnIndexOrThrow23 = i19;
                int i20 = columnIndexOrThrow24;
                dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(i20));
                int i21 = columnIndexOrThrow25;
                dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(i21));
                columnIndexOrThrow24 = i20;
                columnIndexOrThrow25 = i21;
                int i22 = columnIndexOrThrow26;
                dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(i22));
                columnIndexOrThrow26 = i22;
                int i23 = columnIndexOrThrow27;
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(i23));
                int i24 = columnIndexOrThrow28;
                dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(i24));
                columnIndexOrThrow27 = i23;
                columnIndexOrThrow28 = i24;
                int i25 = columnIndexOrThrow29;
                dBSportDataStat.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(i25));
                columnIndexOrThrow29 = i25;
                int i26 = columnIndexOrThrow30;
                dBSportDataStat.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(i26));
                int i27 = columnIndexOrThrow31;
                dBSportDataStat.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(i27));
                columnIndexOrThrow30 = i26;
                columnIndexOrThrow31 = i27;
                int i28 = columnIndexOrThrow32;
                dBSportDataStat.setSedentaryCounts(sQLiteStatementPrepare.getLong(i28));
                columnIndexOrThrow32 = i28;
                int i29 = columnIndexOrThrow33;
                dBSportDataStat.setTotalStaticCal(sQLiteStatementPrepare.getLong(i29));
                int i30 = columnIndexOrThrow34;
                dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(i30));
                columnIndexOrThrow33 = i29;
                columnIndexOrThrow34 = i30;
                int i31 = columnIndexOrThrow35;
                dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(i31));
                columnIndexOrThrow35 = i31;
                int i32 = columnIndexOrThrow36;
                dBSportDataStat.setStaticCalSource((int) sQLiteStatementPrepare.getLong(i32));
                int i33 = columnIndexOrThrow37;
                dBSportDataStat.setExtension(sQLiteStatementPrepare.isNull(i33) ? null : sQLiteStatementPrepare.getText(i33));
                columnIndexOrThrow36 = i32;
                columnIndexOrThrow37 = i33;
                int i34 = columnIndexOrThrow38;
                dBSportDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i34));
                columnIndexOrThrow38 = i34;
                int i35 = columnIndexOrThrow39;
                dBSportDataStat.setUpdateTimestamp(sQLiteStatementPrepare.getLong(i35));
                arrayList2.add(dBSportDataStat);
                columnIndexOrThrow5 = i12;
                columnIndexOrThrow6 = i13;
                columnIndexOrThrow39 = i35;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow14 = i5;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i7;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBSportDataStat T(String str, int i, String str2, long j, long j2, String[] strArr, int i2, String str3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, i);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            if (strArr == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                int i3 = 5;
                for (String str4 : strArr) {
                    if (str4 == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i3);
                    } else {
                        sQLiteStatementPrepare.mo4747bindText(i3, str4);
                    }
                    i3++;
                }
            }
            int i4 = i2 + 5;
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(i4);
            } else {
                sQLiteStatementPrepare.mo4747bindText(i4, str3);
            }
            DBSportDataStat dBSportDataStat = null;
            Long lValueOf = null;
            if (sQLiteStatementPrepare.step()) {
                DBSportDataStat dBSportDataStat2 = new DBSportDataStat();
                dBSportDataStat2.setSportStatId(sQLiteStatementPrepare.getLong(0));
                dBSportDataStat2.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBSportDataStat2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBSportDataStat2.setStartTimestamp(sQLiteStatementPrepare.getLong(3));
                dBSportDataStat2.setEndTimestamp(sQLiteStatementPrepare.getLong(4));
                dBSportDataStat2.setSportMode((int) sQLiteStatementPrepare.getLong(5));
                dBSportDataStat2.setSyncStatus((int) sQLiteStatementPrepare.getLong(6));
                dBSportDataStat2.setDate((int) sQLiteStatementPrepare.getLong(7));
                dBSportDataStat2.setDisplay((int) sQLiteStatementPrepare.getLong(8));
                dBSportDataStat2.setTimezone(sQLiteStatementPrepare.isNull(9) ? null : sQLiteStatementPrepare.getText(9));
                dBSportDataStat2.setModifiedTime(sQLiteStatementPrepare.getLong(10));
                dBSportDataStat2.setUpdated((int) sQLiteStatementPrepare.getLong(11));
                dBSportDataStat2.setTotalSteps((int) sQLiteStatementPrepare.getLong(12));
                dBSportDataStat2.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(13));
                dBSportDataStat2.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(14));
                dBSportDataStat2.setTotalDistance((int) sQLiteStatementPrepare.getLong(15));
                dBSportDataStat2.setTotalCalories(sQLiteStatementPrepare.getLong(16));
                dBSportDataStat2.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(17));
                dBSportDataStat2.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(18));
                if (!sQLiteStatementPrepare.isNull(19)) {
                    lValueOf = Long.valueOf(sQLiteStatementPrepare.getLong(19));
                }
                dBSportDataStat2.setTotalFragmentedWorkoutCount(lValueOf);
                dBSportDataStat2.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(20));
                dBSportDataStat2.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(21));
                dBSportDataStat2.setTotalDuration(sQLiteStatementPrepare.getLong(22));
                dBSportDataStat2.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(23));
                dBSportDataStat2.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(24));
                dBSportDataStat2.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(25));
                dBSportDataStat2.setSedentaryCounts(sQLiteStatementPrepare.getLong(27));
                dBSportDataStat2.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(28));
                dBSportDataStat2.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(29));
                dBSportDataStat2.setStaticCalSource((int) sQLiteStatementPrepare.getLong(30));
                dBSportDataStat2.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(31));
                dBSportDataStat2.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(32));
                dBSportDataStat2.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(33));
                dBSportDataStat2.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(34));
                dBSportDataStat2.setTotalStaticCal(sQLiteStatementPrepare.getLong(35));
                dBSportDataStat2.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(36));
                dBSportDataStat2.setUpdateTimestamp(sQLiteStatementPrepare.getLong(37));
                dBSportDataStat = dBSportDataStat2;
            }
            sQLiteStatementPrepare.close();
            return dBSportDataStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer U(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select min(date) from DBSportDataStat where ssoid = ? and date >= ?");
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

    public static /* synthetic */ List V(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, ssoid, device_unique_id, start_time, end_time, date, sport_mode, max(total_steps) as total_steps, max(total_distance) as total_distance, max(total_calories) as total_calories, max(total_altitude_offset) as total_altitude_offset, max(total_duration) as total_duration, max(total_move_about_times) as total_move_about_times, max(total_workout_minutes) as total_workout_minutes, max(total_fragmented_workout_count) as total_fragmented_workout_count, display, sync_status, current_day_steps_goal, steps_goal_complete, current_day_calories_goal, timezone, current_day_workout_goal, workout_goal_complete, current_day_move_about_times_goal, move_about_times_goal_complete, calories_goal_complete, updated, day_goal_complete, sedentary_total_duration, sedentary_counts, total_static_cal, mjk_total_calories_goal, mjk_intake_calories_goal, static_cal_source, extension, modified_time, update_timestamp, max(total_amount_of_exercise) as total_amount_of_exercise from DBSportDataStat where ssoid = ? and date between ? and ? and sport_mode between -3 and -2 group by date order by date asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSportDataStat dBSportDataStat = new DBSportDataStat();
                dBSportDataStat.setSportStatId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBSportDataStat.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBSportDataStat.setSsoid(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBSportDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBSportDataStat.setStartTimestamp(sQLiteStatementPrepare.getLong(4));
                dBSportDataStat.setEndTimestamp(sQLiteStatementPrepare.getLong(5));
                dBSportDataStat.setDate((int) sQLiteStatementPrepare.getLong(6));
                dBSportDataStat.setSportMode((int) sQLiteStatementPrepare.getLong(7));
                dBSportDataStat.setTotalSteps((int) sQLiteStatementPrepare.getLong(8));
                dBSportDataStat.setTotalDistance((int) sQLiteStatementPrepare.getLong(9));
                dBSportDataStat.setTotalCalories(sQLiteStatementPrepare.getLong(10));
                dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(11));
                dBSportDataStat.setTotalDuration(sQLiteStatementPrepare.getLong(12));
                dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(13));
                dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(14));
                dBSportDataStat.setTotalFragmentedWorkoutCount(sQLiteStatementPrepare.isNull(15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(15)));
                dBSportDataStat.setDisplay((int) sQLiteStatementPrepare.getLong(16));
                dBSportDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(17));
                dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(18));
                dBSportDataStat.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(19));
                dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(20));
                dBSportDataStat.setTimezone(sQLiteStatementPrepare.isNull(21) ? null : sQLiteStatementPrepare.getText(21));
                dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(22));
                dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(23));
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(24));
                dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(25));
                dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(26));
                dBSportDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(27));
                dBSportDataStat.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(28));
                dBSportDataStat.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(29));
                dBSportDataStat.setSedentaryCounts(sQLiteStatementPrepare.getLong(30));
                dBSportDataStat.setTotalStaticCal(sQLiteStatementPrepare.getLong(31));
                dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(32));
                dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(33));
                dBSportDataStat.setStaticCalSource((int) sQLiteStatementPrepare.getLong(34));
                if (!sQLiteStatementPrepare.isNull(35)) {
                    text = sQLiteStatementPrepare.getText(35);
                }
                dBSportDataStat.setExtension(text);
                dBSportDataStat.setModifiedTime(sQLiteStatementPrepare.getLong(36));
                dBSportDataStat.setUpdateTimestamp(sQLiteStatementPrepare.getLong(37));
                dBSportDataStat.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(38));
                arrayList.add(dBSportDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer W(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(date) from DBSportDataStat where ssoid = ? and date <= ?");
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

    @NonNull
    public static List<Class<?>> Z() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List z(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, ssoid, device_unique_id, start_time, end_time, date, sport_mode, max(total_steps) as total_steps, max(total_distance) as total_distance, max(total_calories) as total_calories, max(total_altitude_offset) as total_altitude_offset, max(total_duration) as total_duration, max(total_move_about_times) as total_move_about_times, max(total_workout_minutes) as total_workout_minutes, max(total_fragmented_workout_count) as total_fragmented_workout_count, display, sync_status, max(current_day_steps_goal) as current_day_steps_goal, steps_goal_complete, max(current_day_calories_goal) as current_day_calories_goal, timezone, max(current_day_workout_goal) as current_day_workout_goal, workout_goal_complete, max(current_day_move_about_times_goal) as current_day_move_about_times_goal, move_about_times_goal_complete, calories_goal_complete, updated, day_goal_complete, max(sedentary_total_duration) as sedentary_total_duration, max(sedentary_counts) as sedentary_counts, max(total_static_cal) as total_static_cal, max(mjk_total_calories_goal) as mjk_total_calories_goal, max(mjk_intake_calories_goal) as mjk_intake_calories_goal, static_cal_source, extension, modified_time, max(update_timestamp) as update_timestamp, max(total_amount_of_exercise) as total_amount_of_exercise from DBSportDataStat where ssoid = ? and date between ? and ? and sport_mode = ? group by date order by date asc");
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
                DBSportDataStat dBSportDataStat = new DBSportDataStat();
                dBSportDataStat.setSportStatId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBSportDataStat.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBSportDataStat.setSsoid(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBSportDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBSportDataStat.setStartTimestamp(sQLiteStatementPrepare.getLong(4));
                dBSportDataStat.setEndTimestamp(sQLiteStatementPrepare.getLong(5));
                dBSportDataStat.setDate((int) sQLiteStatementPrepare.getLong(6));
                dBSportDataStat.setSportMode((int) sQLiteStatementPrepare.getLong(7));
                dBSportDataStat.setTotalSteps((int) sQLiteStatementPrepare.getLong(8));
                dBSportDataStat.setTotalDistance((int) sQLiteStatementPrepare.getLong(9));
                dBSportDataStat.setTotalCalories(sQLiteStatementPrepare.getLong(10));
                dBSportDataStat.setTotalAltitudeOffset((int) sQLiteStatementPrepare.getLong(11));
                dBSportDataStat.setTotalDuration(sQLiteStatementPrepare.getLong(12));
                dBSportDataStat.setTotalMoveAboutTimes((int) sQLiteStatementPrepare.getLong(13));
                dBSportDataStat.setTotalWorkoutMinutes((int) sQLiteStatementPrepare.getLong(14));
                dBSportDataStat.setTotalFragmentedWorkoutCount(sQLiteStatementPrepare.isNull(15) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(15)));
                dBSportDataStat.setDisplay((int) sQLiteStatementPrepare.getLong(16));
                dBSportDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(17));
                dBSportDataStat.setCurrentDayStepsGoal((int) sQLiteStatementPrepare.getLong(18));
                dBSportDataStat.setStepsGoalComplete((int) sQLiteStatementPrepare.getLong(19));
                dBSportDataStat.setCurrentDayCaloriesGoal((int) sQLiteStatementPrepare.getLong(20));
                dBSportDataStat.setTimezone(sQLiteStatementPrepare.isNull(21) ? null : sQLiteStatementPrepare.getText(21));
                dBSportDataStat.setCurrentDayWorkoutGoal((int) sQLiteStatementPrepare.getLong(22));
                dBSportDataStat.setWorkoutGoalComplete((int) sQLiteStatementPrepare.getLong(23));
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal((int) sQLiteStatementPrepare.getLong(24));
                dBSportDataStat.setMoveAboutTimesGoalComplete((int) sQLiteStatementPrepare.getLong(25));
                dBSportDataStat.setCaloriesGoalComplete((int) sQLiteStatementPrepare.getLong(26));
                dBSportDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(27));
                dBSportDataStat.setDayGoalComplete((int) sQLiteStatementPrepare.getLong(28));
                dBSportDataStat.setSedentaryTotalDuration(sQLiteStatementPrepare.getLong(29));
                dBSportDataStat.setSedentaryCounts(sQLiteStatementPrepare.getLong(30));
                dBSportDataStat.setTotalStaticCal(sQLiteStatementPrepare.getLong(31));
                dBSportDataStat.setMjkTotalCaloriesGoal((int) sQLiteStatementPrepare.getLong(32));
                dBSportDataStat.setMjkIntakeCaloriesGoal((int) sQLiteStatementPrepare.getLong(33));
                dBSportDataStat.setStaticCalSource((int) sQLiteStatementPrepare.getLong(34));
                if (!sQLiteStatementPrepare.isNull(35)) {
                    text = sQLiteStatementPrepare.getText(35);
                }
                dBSportDataStat.setExtension(text);
                dBSportDataStat.setModifiedTime(sQLiteStatementPrepare.getLong(36));
                dBSportDataStat.setUpdateTimestamp(sQLiteStatementPrepare.getLong(37));
                dBSportDataStat.setTotalAmountOfExercise(sQLiteStatementPrepare.getLong(38));
                arrayList.add(dBSportDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final DBSportDataStat Y(@NonNull SQLiteStatement sQLiteStatement) {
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

    @Override // com.oplus.aiunit.vision.y6k
    public List<Long> a(final List<DBSportDataStat> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.n7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.d0(list, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Integer a0(DBSportDataStat dBSportDataStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handle(sQLiteConnection, dBSportDataStat));
    }

    @Override // com.oplus.aiunit.vision.y6k
    public int b(final List<DBSportDataStat> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.f7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.f0(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final /* synthetic */ List b0(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(Y(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @Override // com.oplus.aiunit.vision.y6k
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.m7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.O(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    public final /* synthetic */ Long c0(DBSportDataStat dBSportDataStat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBSportDataStat));
    }

    @Override // com.oplus.aiunit.vision.y6k
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.j7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.F(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final /* synthetic */ List d0(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.c7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.L(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Integer e0(DBSportDataStat dBSportDataStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBSportDataStat));
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.i7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.G(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Integer f0(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.y6k
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.r7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.M(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> h(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBSportDataStat where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and (sync_status = 0 or updated = 1)");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.p7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.H(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public int i(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.z6k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.U(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.y6k
    public DBSportDataStat j(final String str, final int i, final int i2) {
        return (DBSportDataStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.s7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.B(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public int k(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.q7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.W(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> l(final int i, final int i2, final int i3, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.l7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.K(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> m(final String str, final int i, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.d7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.E(i, str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataDetail> n(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.o7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.Q(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> o(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.u7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.b0(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> p(final String str, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.h7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.C(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> q(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.v7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.I(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> r(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.k7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.V(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> s(final String str, final List<Integer> list, final int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBSportDataStat where ssoid = ");
        sb.append("?");
        sb.append(" and sport_mode in (");
        final int size = list == null ? 1 : list.size();
        StringUtil.appendPlaceholders(sb, size);
        sb.append(") and date = ");
        sb.append("?");
        sb.append(" order by date asc");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.e7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.S(string, str, list, size, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public DBSportDataStat t(final String str, final int i, final long j, final long j2, final String[] strArr, final String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("select 0 as _id,  ssoid, device_unique_id, start_time, end_time, -3 as sport_mode, sync_status, ");
        sb.append("?");
        sb.append(" as date, display, timezone, 0 as modified_time, updated, sum(steps) as total_steps, 0 as current_day_steps_goal, 0 as steps_goal_complete, sum(distance) as total_distance, sum(calories) as total_calories, 0 as total_amount_of_exercise, sum(workout) as total_workout_minutes, 0 as total_fragmented_workout_count, sum(sedentary_state) as sedentary_total_duration, sum(altitude_offset) as total_altitude_offset, sum(end_time - start_time) as total_duration, 0 as current_day_calories_goal, 0 as calories_goal_complete, 0 as day_goal_complete, 0 as sedentary_total_duration, 0 as sedentary_counts, 0 as mjk_total_calories_goal, 0 as mjk_intake_calories_goal, 0 as static_cal_source,0 as current_day_workout_goal, 0 as workout_goal_complete, 0 as current_day_move_about_times_goal, 0 as move_about_times_goal_complete, 0 as total_static_cal, 0 as total_move_about_times, 0 as update_timestamp from (select * from DBSportDataDetail where ssoid = ");
        sb.append("?");
        sb.append(" and start_time between ");
        sb.append("?");
        sb.append(" and ");
        sb.append("?");
        sb.append(" and display = 1 and device_category not in (");
        final int length = strArr == null ? 1 : strArr.length;
        StringUtil.appendPlaceholders(sb, length);
        sb.append(") group by device_unique_id, start_time) group by ");
        sb.append("?");
        sb.append(" order by start_time desc limit 1");
        final String string = sb.toString();
        return (DBSportDataStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.b7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.T(string, i, str, j, j2, strArr, length, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> u(final String str, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.w7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.z(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public int v(final DBSportDataStat dBSportDataStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.t7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.e0(dBSportDataStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.y6k
    public Long w(final DBSportDataStat dBSportDataStat) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.a7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.c0(dBSportDataStat, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public List<DBSportDataStat> x(final String str, final int i, final long j, final long j2, final String str2, final String str3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.g7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y7k.A(i, str, j, j2, str2, str3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6k
    public int y(final DBSportDataStat dBSportDataStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.x7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.a0(dBSportDataStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }
}
