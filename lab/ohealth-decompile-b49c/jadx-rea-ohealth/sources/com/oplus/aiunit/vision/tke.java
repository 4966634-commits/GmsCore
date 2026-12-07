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
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class tke implements ike {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBPhysicalMentalAchievement> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBPhysicalMentalAchievement> c = new b();

    public class a extends EntityInsertAdapter<DBPhysicalMentalAchievement> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBPhysicalMentalAchievement dBPhysicalMentalAchievement) {
            if (dBPhysicalMentalAchievement.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBPhysicalMentalAchievement.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBPhysicalMentalAchievement.getDate());
            if (dBPhysicalMentalAchievement.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBPhysicalMentalAchievement.getDataClient());
            }
            if (dBPhysicalMentalAchievement.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBPhysicalMentalAchievement.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(5, dBPhysicalMentalAchievement.getLevel());
            sQLiteStatement.mo4745bindLong(6, dBPhysicalMentalAchievement.getProgress());
            sQLiteStatement.mo4745bindLong(7, dBPhysicalMentalAchievement.getPhysicalMentalAvg());
            sQLiteStatement.mo4745bindLong(8, dBPhysicalMentalAchievement.getStatusLevel());
            sQLiteStatement.mo4745bindLong(9, dBPhysicalMentalAchievement.getVitalityAvg());
            sQLiteStatement.mo4745bindLong(10, dBPhysicalMentalAchievement.getVitalityGoal());
            sQLiteStatement.mo4745bindLong(11, dBPhysicalMentalAchievement.getStep());
            sQLiteStatement.mo4745bindLong(12, dBPhysicalMentalAchievement.getStepGoal());
            sQLiteStatement.mo4745bindLong(13, dBPhysicalMentalAchievement.getActivityCount());
            sQLiteStatement.mo4745bindLong(14, dBPhysicalMentalAchievement.getActivityCountGoal());
            sQLiteStatement.mo4745bindLong(15, dBPhysicalMentalAchievement.getSleepDuration());
            sQLiteStatement.mo4745bindLong(16, dBPhysicalMentalAchievement.getSleepDurationGoalMin());
            sQLiteStatement.mo4745bindLong(17, dBPhysicalMentalAchievement.getSleepDurationGoalMax());
            sQLiteStatement.mo4745bindLong(18, dBPhysicalMentalAchievement.getRelaxDuration());
            sQLiteStatement.mo4745bindLong(19, dBPhysicalMentalAchievement.getRelaxDurationGoal());
            sQLiteStatement.mo4745bindLong(20, dBPhysicalMentalAchievement.getDisplay());
            sQLiteStatement.mo4745bindLong(21, dBPhysicalMentalAchievement.getSyncStatus());
            sQLiteStatement.mo4745bindLong(22, dBPhysicalMentalAchievement.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(23, dBPhysicalMentalAchievement.getStatsVersion());
            sQLiteStatement.mo4745bindLong(24, dBPhysicalMentalAchievement.getShouldSkipToday());
            sQLiteStatement.mo4745bindLong(25, dBPhysicalMentalAchievement.getTodaySkipReason());
            sQLiteStatement.mo4745bindLong(26, dBPhysicalMentalAchievement.getSunshine());
            sQLiteStatement.mo4745bindLong(27, dBPhysicalMentalAchievement.getSunshineGoal());
            sQLiteStatement.mo4745bindLong(28, dBPhysicalMentalAchievement.getRegularBedTime());
            sQLiteStatement.mo4745bindLong(29, dBPhysicalMentalAchievement.getRegularBedTimeGoal());
            sQLiteStatement.mo4745bindLong(30, dBPhysicalMentalAchievement.getExercise());
            sQLiteStatement.mo4745bindLong(31, dBPhysicalMentalAchievement.getExerciseGoal());
            sQLiteStatement.mo4745bindLong(32, dBPhysicalMentalAchievement.getCalorie());
            sQLiteStatement.mo4745bindLong(33, dBPhysicalMentalAchievement.getCalorieGoal());
            if (dBPhysicalMentalAchievement.getTargetItemDisplay() == null) {
                sQLiteStatement.mo4746bindNull(34);
            } else {
                sQLiteStatement.mo4747bindText(34, dBPhysicalMentalAchievement.getTargetItemDisplay());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBPhysicalMentalAchievement` (`ssoid`,`date`,`data_client`,`client_model`,`level`,`progress`,`physical_mental_avg`,`status_level`,`vitality_avg`,`vitality_goal`,`step`,`step_goal`,`activity_count`,`activity_count_goal`,`sleep_duration`,`sleep_duration_goal_min`,`sleep_duration_goal_max`,`relax_duration`,`relax_duration_goal`,`display`,`sync_status`,`modified_timestamp`,`stats_version`,`should_skip_today`,`today_skip_reason`,`sunshine`,`sunshine_goal`,`regular_bed_time`,`regular_bed_time_goal`,`exercise`,`exercise_goal`,`calorie`,`calorie_goal`,`target_item_display`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBPhysicalMentalAchievement> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBPhysicalMentalAchievement dBPhysicalMentalAchievement) {
            if (dBPhysicalMentalAchievement.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBPhysicalMentalAchievement.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBPhysicalMentalAchievement.getDate());
            if (dBPhysicalMentalAchievement.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBPhysicalMentalAchievement.getDataClient());
            }
            if (dBPhysicalMentalAchievement.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBPhysicalMentalAchievement.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(5, dBPhysicalMentalAchievement.getLevel());
            sQLiteStatement.mo4745bindLong(6, dBPhysicalMentalAchievement.getProgress());
            sQLiteStatement.mo4745bindLong(7, dBPhysicalMentalAchievement.getPhysicalMentalAvg());
            sQLiteStatement.mo4745bindLong(8, dBPhysicalMentalAchievement.getStatusLevel());
            sQLiteStatement.mo4745bindLong(9, dBPhysicalMentalAchievement.getVitalityAvg());
            sQLiteStatement.mo4745bindLong(10, dBPhysicalMentalAchievement.getVitalityGoal());
            sQLiteStatement.mo4745bindLong(11, dBPhysicalMentalAchievement.getStep());
            sQLiteStatement.mo4745bindLong(12, dBPhysicalMentalAchievement.getStepGoal());
            sQLiteStatement.mo4745bindLong(13, dBPhysicalMentalAchievement.getActivityCount());
            sQLiteStatement.mo4745bindLong(14, dBPhysicalMentalAchievement.getActivityCountGoal());
            sQLiteStatement.mo4745bindLong(15, dBPhysicalMentalAchievement.getSleepDuration());
            sQLiteStatement.mo4745bindLong(16, dBPhysicalMentalAchievement.getSleepDurationGoalMin());
            sQLiteStatement.mo4745bindLong(17, dBPhysicalMentalAchievement.getSleepDurationGoalMax());
            sQLiteStatement.mo4745bindLong(18, dBPhysicalMentalAchievement.getRelaxDuration());
            sQLiteStatement.mo4745bindLong(19, dBPhysicalMentalAchievement.getRelaxDurationGoal());
            sQLiteStatement.mo4745bindLong(20, dBPhysicalMentalAchievement.getDisplay());
            sQLiteStatement.mo4745bindLong(21, dBPhysicalMentalAchievement.getSyncStatus());
            sQLiteStatement.mo4745bindLong(22, dBPhysicalMentalAchievement.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(23, dBPhysicalMentalAchievement.getStatsVersion());
            sQLiteStatement.mo4745bindLong(24, dBPhysicalMentalAchievement.getShouldSkipToday());
            sQLiteStatement.mo4745bindLong(25, dBPhysicalMentalAchievement.getTodaySkipReason());
            sQLiteStatement.mo4745bindLong(26, dBPhysicalMentalAchievement.getSunshine());
            sQLiteStatement.mo4745bindLong(27, dBPhysicalMentalAchievement.getSunshineGoal());
            sQLiteStatement.mo4745bindLong(28, dBPhysicalMentalAchievement.getRegularBedTime());
            sQLiteStatement.mo4745bindLong(29, dBPhysicalMentalAchievement.getRegularBedTimeGoal());
            sQLiteStatement.mo4745bindLong(30, dBPhysicalMentalAchievement.getExercise());
            sQLiteStatement.mo4745bindLong(31, dBPhysicalMentalAchievement.getExerciseGoal());
            sQLiteStatement.mo4745bindLong(32, dBPhysicalMentalAchievement.getCalorie());
            sQLiteStatement.mo4745bindLong(33, dBPhysicalMentalAchievement.getCalorieGoal());
            if (dBPhysicalMentalAchievement.getTargetItemDisplay() == null) {
                sQLiteStatement.mo4746bindNull(34);
            } else {
                sQLiteStatement.mo4747bindText(34, dBPhysicalMentalAchievement.getTargetItemDisplay());
            }
            if (dBPhysicalMentalAchievement.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(35);
            } else {
                sQLiteStatement.mo4747bindText(35, dBPhysicalMentalAchievement.getSsoid());
            }
            if (dBPhysicalMentalAchievement.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(36);
            } else {
                sQLiteStatement.mo4747bindText(36, dBPhysicalMentalAchievement.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(37, dBPhysicalMentalAchievement.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBPhysicalMentalAchievement` SET `ssoid` = ?,`date` = ?,`data_client` = ?,`client_model` = ?,`level` = ?,`progress` = ?,`physical_mental_avg` = ?,`status_level` = ?,`vitality_avg` = ?,`vitality_goal` = ?,`step` = ?,`step_goal` = ?,`activity_count` = ?,`activity_count_goal` = ?,`sleep_duration` = ?,`sleep_duration_goal_min` = ?,`sleep_duration_goal_max` = ?,`relax_duration` = ?,`relax_duration_goal` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`stats_version` = ?,`should_skip_today` = ?,`today_skip_reason` = ?,`sunshine` = ?,`sunshine_goal` = ?,`regular_bed_time` = ?,`regular_bed_time_goal` = ?,`exercise` = ?,`exercise_goal` = ?,`calorie` = ?,`calorie_goal` = ?,`target_item_display` = ? WHERE `ssoid` = ? AND `data_client` = ? AND `date` = ?";
        }
    }

    public tke(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer g(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBPhysicalMentalAchievement where ssoid = ?");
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

    public static /* synthetic */ List h(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        String text;
        ArrayList arrayList;
        int i5;
        String text2;
        int i6;
        int i7;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysicalMentalAchievement where ssoid = ? and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.LEVEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "progress");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.PHYSICAL_MENTAL_AVG);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.STATUS_LEVEL);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.VITALITY_AVG);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.VITALITY_GOAL);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "step");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "step_goal");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.ACTIVITY_COUNT);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.ACTIVITY_COUNT_GOAL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MIN);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MAX);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "relax_duration");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.RELAX_DURATION_GOAL);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.STATS_VERSION);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SHOULD_SKIP_TODAY);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.TODAY_SKIP_REASON);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SUNSHINE);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SUNSHINE_GOAL);
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.REGULAR_BED_TIME);
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.REGULAR_BED_TIME_GOAL);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.EXERCISE);
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.EXERCISE_GOAL);
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calorie");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calorie_goal");
            int columnIndexOrThrow34 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.TARGET_ITEM_DISPLAY);
            ArrayList arrayList2 = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    text = null;
                    i5 = columnIndexOrThrow14;
                    arrayList = arrayList2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                    arrayList = arrayList2;
                    i5 = columnIndexOrThrow14;
                }
                int i8 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text2 = null;
                    i7 = columnIndexOrThrow2;
                    i6 = columnIndexOrThrow3;
                } else {
                    text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                    i6 = columnIndexOrThrow3;
                    i7 = columnIndexOrThrow2;
                }
                int i9 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i10 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                int i11 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                int i13 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                int i14 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10);
                int i15 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11);
                int i16 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12);
                int i17 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13);
                int i18 = columnIndexOrThrow5;
                int i19 = i5;
                int i20 = columnIndexOrThrow4;
                int i21 = (int) sQLiteStatementPrepare.getLong(i19);
                int i22 = columnIndexOrThrow15;
                int i23 = (int) sQLiteStatementPrepare.getLong(i22);
                int i24 = columnIndexOrThrow16;
                int i25 = (int) sQLiteStatementPrepare.getLong(i24);
                int i26 = columnIndexOrThrow17;
                int i27 = (int) sQLiteStatementPrepare.getLong(i26);
                int i28 = columnIndexOrThrow18;
                int i29 = (int) sQLiteStatementPrepare.getLong(i28);
                int i30 = columnIndexOrThrow19;
                int i31 = (int) sQLiteStatementPrepare.getLong(i30);
                int i32 = columnIndexOrThrow20;
                int i33 = (int) sQLiteStatementPrepare.getLong(i32);
                int i34 = columnIndexOrThrow21;
                int i35 = (int) sQLiteStatementPrepare.getLong(i34);
                int i36 = columnIndexOrThrow22;
                long j2 = sQLiteStatementPrepare.getLong(i36);
                int i37 = columnIndexOrThrow;
                int i38 = columnIndexOrThrow23;
                int i39 = (int) sQLiteStatementPrepare.getLong(i38);
                int i40 = columnIndexOrThrow24;
                int i41 = (int) sQLiteStatementPrepare.getLong(i40);
                int i42 = columnIndexOrThrow25;
                int i43 = (int) sQLiteStatementPrepare.getLong(i42);
                int i44 = columnIndexOrThrow26;
                int i45 = (int) sQLiteStatementPrepare.getLong(i44);
                int i46 = columnIndexOrThrow27;
                int i47 = (int) sQLiteStatementPrepare.getLong(i46);
                int i48 = columnIndexOrThrow28;
                int i49 = (int) sQLiteStatementPrepare.getLong(i48);
                int i50 = columnIndexOrThrow29;
                int i51 = (int) sQLiteStatementPrepare.getLong(i50);
                int i52 = columnIndexOrThrow30;
                int i53 = (int) sQLiteStatementPrepare.getLong(i52);
                int i54 = columnIndexOrThrow31;
                int i55 = (int) sQLiteStatementPrepare.getLong(i54);
                int i56 = columnIndexOrThrow32;
                int i57 = (int) sQLiteStatementPrepare.getLong(i56);
                int i58 = columnIndexOrThrow33;
                int i59 = columnIndexOrThrow34;
                DBPhysicalMentalAchievement dBPhysicalMentalAchievement = new DBPhysicalMentalAchievement(text, i8, text3, text2, i9, i10, i11, i12, i13, i14, i15, i16, i17, i21, i23, i25, i27, i29, i31, i33, i35, j2, i39, i41, i43, i45, i47, i49, i51, i53, i55, i57, (int) sQLiteStatementPrepare.getLong(i58), sQLiteStatementPrepare.isNull(i59) ? null : sQLiteStatementPrepare.getText(i59));
                ArrayList arrayList3 = arrayList;
                arrayList3.add(dBPhysicalMentalAchievement);
                columnIndexOrThrow23 = i38;
                columnIndexOrThrow = i37;
                columnIndexOrThrow22 = i36;
                columnIndexOrThrow14 = i19;
                columnIndexOrThrow15 = i22;
                columnIndexOrThrow16 = i24;
                columnIndexOrThrow17 = i26;
                columnIndexOrThrow18 = i28;
                columnIndexOrThrow19 = i30;
                columnIndexOrThrow34 = i59;
                columnIndexOrThrow2 = i7;
                columnIndexOrThrow20 = i32;
                columnIndexOrThrow21 = i34;
                columnIndexOrThrow24 = i40;
                columnIndexOrThrow25 = i42;
                columnIndexOrThrow26 = i44;
                columnIndexOrThrow27 = i46;
                columnIndexOrThrow28 = i48;
                columnIndexOrThrow29 = i50;
                columnIndexOrThrow30 = i52;
                columnIndexOrThrow31 = i54;
                columnIndexOrThrow32 = i56;
                columnIndexOrThrow3 = i6;
                arrayList2 = arrayList3;
                columnIndexOrThrow33 = i58;
                columnIndexOrThrow4 = i20;
                columnIndexOrThrow5 = i18;
            }
            ArrayList arrayList4 = arrayList2;
            sQLiteStatementPrepare.close();
            return arrayList4;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List i(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        String text;
        ArrayList arrayList;
        int i;
        String text2;
        int i2;
        int i3;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            Iterator it = list.iterator();
            int i4 = 2;
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    sQLiteStatementPrepare.mo4746bindNull(i4);
                } else {
                    sQLiteStatementPrepare.mo4745bindLong(i4, r3.intValue());
                }
                i4++;
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.LEVEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "progress");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.PHYSICAL_MENTAL_AVG);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.STATUS_LEVEL);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.VITALITY_AVG);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.VITALITY_GOAL);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "step");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "step_goal");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.ACTIVITY_COUNT);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.ACTIVITY_COUNT_GOAL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MIN);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MAX);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "relax_duration");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.RELAX_DURATION_GOAL);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.STATS_VERSION);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SHOULD_SKIP_TODAY);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.TODAY_SKIP_REASON);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SUNSHINE);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SUNSHINE_GOAL);
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.REGULAR_BED_TIME);
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.REGULAR_BED_TIME_GOAL);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.EXERCISE);
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.EXERCISE_GOAL);
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calorie");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calorie_goal");
            int columnIndexOrThrow34 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.TARGET_ITEM_DISPLAY);
            ArrayList arrayList2 = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    text = null;
                    i = columnIndexOrThrow14;
                    arrayList = arrayList2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                    arrayList = arrayList2;
                    i = columnIndexOrThrow14;
                }
                int i5 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text2 = null;
                    i3 = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                } else {
                    text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                    i2 = columnIndexOrThrow3;
                    i3 = columnIndexOrThrow2;
                }
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i7 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                int i8 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                int i9 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                int i10 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                int i11 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10);
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11);
                int i13 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12);
                int i14 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13);
                int i15 = columnIndexOrThrow5;
                int i16 = i;
                int i17 = columnIndexOrThrow4;
                int i18 = (int) sQLiteStatementPrepare.getLong(i16);
                int i19 = columnIndexOrThrow15;
                int i20 = (int) sQLiteStatementPrepare.getLong(i19);
                int i21 = columnIndexOrThrow16;
                int i22 = (int) sQLiteStatementPrepare.getLong(i21);
                int i23 = columnIndexOrThrow17;
                int i24 = (int) sQLiteStatementPrepare.getLong(i23);
                int i25 = columnIndexOrThrow18;
                int i26 = (int) sQLiteStatementPrepare.getLong(i25);
                int i27 = columnIndexOrThrow19;
                int i28 = (int) sQLiteStatementPrepare.getLong(i27);
                int i29 = columnIndexOrThrow20;
                int i30 = (int) sQLiteStatementPrepare.getLong(i29);
                int i31 = columnIndexOrThrow21;
                int i32 = (int) sQLiteStatementPrepare.getLong(i31);
                int i33 = columnIndexOrThrow22;
                long j = sQLiteStatementPrepare.getLong(i33);
                int i34 = columnIndexOrThrow;
                int i35 = columnIndexOrThrow23;
                int i36 = (int) sQLiteStatementPrepare.getLong(i35);
                int i37 = columnIndexOrThrow24;
                int i38 = (int) sQLiteStatementPrepare.getLong(i37);
                int i39 = columnIndexOrThrow25;
                int i40 = (int) sQLiteStatementPrepare.getLong(i39);
                int i41 = columnIndexOrThrow26;
                int i42 = (int) sQLiteStatementPrepare.getLong(i41);
                int i43 = columnIndexOrThrow27;
                int i44 = (int) sQLiteStatementPrepare.getLong(i43);
                int i45 = columnIndexOrThrow28;
                int i46 = (int) sQLiteStatementPrepare.getLong(i45);
                int i47 = columnIndexOrThrow29;
                int i48 = (int) sQLiteStatementPrepare.getLong(i47);
                int i49 = columnIndexOrThrow30;
                int i50 = (int) sQLiteStatementPrepare.getLong(i49);
                int i51 = columnIndexOrThrow31;
                int i52 = (int) sQLiteStatementPrepare.getLong(i51);
                int i53 = columnIndexOrThrow32;
                int i54 = (int) sQLiteStatementPrepare.getLong(i53);
                int i55 = columnIndexOrThrow33;
                int i56 = columnIndexOrThrow34;
                DBPhysicalMentalAchievement dBPhysicalMentalAchievement = new DBPhysicalMentalAchievement(text, i5, text3, text2, i6, i7, i8, i9, i10, i11, i12, i13, i14, i18, i20, i22, i24, i26, i28, i30, i32, j, i36, i38, i40, i42, i44, i46, i48, i50, i52, i54, (int) sQLiteStatementPrepare.getLong(i55), sQLiteStatementPrepare.isNull(i56) ? null : sQLiteStatementPrepare.getText(i56));
                ArrayList arrayList3 = arrayList;
                arrayList3.add(dBPhysicalMentalAchievement);
                columnIndexOrThrow23 = i35;
                columnIndexOrThrow = i34;
                columnIndexOrThrow22 = i33;
                columnIndexOrThrow14 = i16;
                columnIndexOrThrow15 = i19;
                columnIndexOrThrow16 = i21;
                columnIndexOrThrow17 = i23;
                columnIndexOrThrow34 = i56;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow18 = i25;
                columnIndexOrThrow19 = i27;
                columnIndexOrThrow20 = i29;
                columnIndexOrThrow21 = i31;
                columnIndexOrThrow24 = i37;
                columnIndexOrThrow25 = i39;
                columnIndexOrThrow26 = i41;
                columnIndexOrThrow27 = i43;
                columnIndexOrThrow28 = i45;
                columnIndexOrThrow29 = i47;
                columnIndexOrThrow30 = i49;
                columnIndexOrThrow31 = i51;
                columnIndexOrThrow32 = i53;
                columnIndexOrThrow3 = i2;
                arrayList2 = arrayList3;
                columnIndexOrThrow33 = i55;
                columnIndexOrThrow4 = i17;
                columnIndexOrThrow5 = i15;
            }
            ArrayList arrayList4 = arrayList2;
            sQLiteStatementPrepare.close();
            return arrayList4;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List o(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        String text;
        ArrayList arrayList;
        int i4;
        String text2;
        int i5;
        int i6;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysicalMentalAchievement where ssoid = ? and (status_level > 0 or step > 0 or sleep_duration > 0 or should_skip_today > 0 or sunshine > 0 or regular_bed_time > 0 or exercise > 0 or calorie > 0) and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.LEVEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "progress");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.PHYSICAL_MENTAL_AVG);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.STATUS_LEVEL);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.VITALITY_AVG);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.VITALITY_GOAL);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "step");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "step_goal");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.ACTIVITY_COUNT);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.ACTIVITY_COUNT_GOAL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MIN);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MAX);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "relax_duration");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.RELAX_DURATION_GOAL);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.STATS_VERSION);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SHOULD_SKIP_TODAY);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.TODAY_SKIP_REASON);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SUNSHINE);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SUNSHINE_GOAL);
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.REGULAR_BED_TIME);
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.REGULAR_BED_TIME_GOAL);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.EXERCISE);
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.EXERCISE_GOAL);
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calorie");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calorie_goal");
            int columnIndexOrThrow34 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.TARGET_ITEM_DISPLAY);
            ArrayList arrayList2 = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    text = null;
                    i4 = columnIndexOrThrow14;
                    arrayList = arrayList2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                    arrayList = arrayList2;
                    i4 = columnIndexOrThrow14;
                }
                int i7 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text2 = null;
                    i6 = columnIndexOrThrow2;
                    i5 = columnIndexOrThrow3;
                } else {
                    text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                    i5 = columnIndexOrThrow3;
                    i6 = columnIndexOrThrow2;
                }
                int i8 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i9 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                int i10 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                int i11 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                int i13 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10);
                int i14 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11);
                int i15 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12);
                int i16 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13);
                int i17 = columnIndexOrThrow5;
                int i18 = i4;
                int i19 = columnIndexOrThrow4;
                int i20 = (int) sQLiteStatementPrepare.getLong(i18);
                int i21 = columnIndexOrThrow15;
                int i22 = (int) sQLiteStatementPrepare.getLong(i21);
                int i23 = columnIndexOrThrow16;
                int i24 = (int) sQLiteStatementPrepare.getLong(i23);
                int i25 = columnIndexOrThrow17;
                int i26 = (int) sQLiteStatementPrepare.getLong(i25);
                int i27 = columnIndexOrThrow18;
                int i28 = (int) sQLiteStatementPrepare.getLong(i27);
                int i29 = columnIndexOrThrow19;
                int i30 = (int) sQLiteStatementPrepare.getLong(i29);
                int i31 = columnIndexOrThrow20;
                int i32 = (int) sQLiteStatementPrepare.getLong(i31);
                int i33 = columnIndexOrThrow21;
                int i34 = (int) sQLiteStatementPrepare.getLong(i33);
                int i35 = columnIndexOrThrow22;
                long j2 = sQLiteStatementPrepare.getLong(i35);
                int i36 = columnIndexOrThrow;
                int i37 = columnIndexOrThrow23;
                int i38 = (int) sQLiteStatementPrepare.getLong(i37);
                int i39 = columnIndexOrThrow24;
                int i40 = (int) sQLiteStatementPrepare.getLong(i39);
                int i41 = columnIndexOrThrow25;
                int i42 = (int) sQLiteStatementPrepare.getLong(i41);
                int i43 = columnIndexOrThrow26;
                int i44 = (int) sQLiteStatementPrepare.getLong(i43);
                int i45 = columnIndexOrThrow27;
                int i46 = (int) sQLiteStatementPrepare.getLong(i45);
                int i47 = columnIndexOrThrow28;
                int i48 = (int) sQLiteStatementPrepare.getLong(i47);
                int i49 = columnIndexOrThrow29;
                int i50 = (int) sQLiteStatementPrepare.getLong(i49);
                int i51 = columnIndexOrThrow30;
                int i52 = (int) sQLiteStatementPrepare.getLong(i51);
                int i53 = columnIndexOrThrow31;
                int i54 = (int) sQLiteStatementPrepare.getLong(i53);
                int i55 = columnIndexOrThrow32;
                int i56 = (int) sQLiteStatementPrepare.getLong(i55);
                int i57 = columnIndexOrThrow33;
                int i58 = columnIndexOrThrow34;
                DBPhysicalMentalAchievement dBPhysicalMentalAchievement = new DBPhysicalMentalAchievement(text, i7, text3, text2, i8, i9, i10, i11, i12, i13, i14, i15, i16, i20, i22, i24, i26, i28, i30, i32, i34, j2, i38, i40, i42, i44, i46, i48, i50, i52, i54, i56, (int) sQLiteStatementPrepare.getLong(i57), sQLiteStatementPrepare.isNull(i58) ? null : sQLiteStatementPrepare.getText(i58));
                ArrayList arrayList3 = arrayList;
                arrayList3.add(dBPhysicalMentalAchievement);
                columnIndexOrThrow23 = i37;
                columnIndexOrThrow = i36;
                columnIndexOrThrow22 = i35;
                columnIndexOrThrow14 = i18;
                columnIndexOrThrow15 = i21;
                columnIndexOrThrow16 = i23;
                columnIndexOrThrow17 = i25;
                columnIndexOrThrow18 = i27;
                columnIndexOrThrow34 = i58;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow19 = i29;
                columnIndexOrThrow20 = i31;
                columnIndexOrThrow21 = i33;
                columnIndexOrThrow24 = i39;
                columnIndexOrThrow25 = i41;
                columnIndexOrThrow26 = i43;
                columnIndexOrThrow27 = i45;
                columnIndexOrThrow28 = i47;
                columnIndexOrThrow29 = i49;
                columnIndexOrThrow30 = i51;
                columnIndexOrThrow31 = i53;
                columnIndexOrThrow32 = i55;
                columnIndexOrThrow3 = i5;
                arrayList2 = arrayList3;
                columnIndexOrThrow33 = i57;
                columnIndexOrThrow4 = i19;
                columnIndexOrThrow5 = i17;
            }
            ArrayList arrayList4 = arrayList2;
            sQLiteStatementPrepare.close();
            return arrayList4;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List p(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, data_client, client_model, date, level, progress, physical_mental_avg, status_level, vitality_avg, vitality_goal, step, step_goal, activity_count, activity_count_goal, sleep_duration, sleep_duration_goal_min, sleep_duration_goal_max,relax_duration, relax_duration_goal, display, sync_status, modified_timestamp, stats_version, should_skip_today, today_skip_reason, sunshine, sunshine_goal, regular_bed_time, regular_bed_time_goal, exercise, exercise_goal, calorie, calorie_goal, target_item_display from DBPhysicalMentalAchievement where ssoid = ? and sync_status = 0 and (status_level > 0 or step > 0 or should_skip_today > 0) and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
                arrayList2.add(new DBPhysicalMentalAchievement(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), (int) sQLiteStatementPrepare.getLong(i6), sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5), sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2), (int) sQLiteStatementPrepare.getLong(i7), (int) sQLiteStatementPrepare.getLong(i8), (int) sQLiteStatementPrepare.getLong(i9), (int) sQLiteStatementPrepare.getLong(7), (int) sQLiteStatementPrepare.getLong(8), (int) sQLiteStatementPrepare.getLong(9), (int) sQLiteStatementPrepare.getLong(10), (int) sQLiteStatementPrepare.getLong(11), (int) sQLiteStatementPrepare.getLong(12), (int) sQLiteStatementPrepare.getLong(13), (int) sQLiteStatementPrepare.getLong(14), (int) sQLiteStatementPrepare.getLong(15), (int) sQLiteStatementPrepare.getLong(16), (int) sQLiteStatementPrepare.getLong(17), (int) sQLiteStatementPrepare.getLong(18), (int) sQLiteStatementPrepare.getLong(19), (int) sQLiteStatementPrepare.getLong(20), sQLiteStatementPrepare.getLong(21), (int) sQLiteStatementPrepare.getLong(22), (int) sQLiteStatementPrepare.getLong(23), (int) sQLiteStatementPrepare.getLong(24), (int) sQLiteStatementPrepare.getLong(25), (int) sQLiteStatementPrepare.getLong(26), (int) sQLiteStatementPrepare.getLong(27), (int) sQLiteStatementPrepare.getLong(28), (int) sQLiteStatementPrepare.getLong(29), (int) sQLiteStatementPrepare.getLong(30), (int) sQLiteStatementPrepare.getLong(31), (int) sQLiteStatementPrepare.getLong(32), sQLiteStatementPrepare.isNull(33) ? null : sQLiteStatementPrepare.getText(33)));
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

    public static /* synthetic */ Long r(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBPhysicalMentalAchievement where ssoid = ?");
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

    public static /* synthetic */ List s(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        String text;
        ArrayList arrayList;
        int i;
        String text2;
        int i2;
        int i3;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            Iterator it = list.iterator();
            int i4 = 2;
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    sQLiteStatementPrepare.mo4746bindNull(i4);
                } else {
                    sQLiteStatementPrepare.mo4745bindLong(i4, r3.intValue());
                }
                i4++;
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.LEVEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "progress");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.PHYSICAL_MENTAL_AVG);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.STATUS_LEVEL);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.VITALITY_AVG);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.VITALITY_GOAL);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "step");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "step_goal");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.ACTIVITY_COUNT);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.ACTIVITY_COUNT_GOAL);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MIN);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MAX);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "relax_duration");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.RELAX_DURATION_GOAL);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.STATS_VERSION);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SHOULD_SKIP_TODAY);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.TODAY_SKIP_REASON);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SUNSHINE);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.SUNSHINE_GOAL);
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.REGULAR_BED_TIME);
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.REGULAR_BED_TIME_GOAL);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.EXERCISE);
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.EXERCISE_GOAL);
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calorie");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calorie_goal");
            int columnIndexOrThrow34 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalAchievement.TARGET_ITEM_DISPLAY);
            ArrayList arrayList2 = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    text = null;
                    i = columnIndexOrThrow14;
                    arrayList = arrayList2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                    arrayList = arrayList2;
                    i = columnIndexOrThrow14;
                }
                int i5 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text2 = null;
                    i3 = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow3;
                } else {
                    text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                    i2 = columnIndexOrThrow3;
                    i3 = columnIndexOrThrow2;
                }
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i7 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                int i8 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                int i9 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                int i10 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                int i11 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10);
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11);
                int i13 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12);
                int i14 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13);
                int i15 = columnIndexOrThrow5;
                int i16 = i;
                int i17 = columnIndexOrThrow4;
                int i18 = (int) sQLiteStatementPrepare.getLong(i16);
                int i19 = columnIndexOrThrow15;
                int i20 = (int) sQLiteStatementPrepare.getLong(i19);
                int i21 = columnIndexOrThrow16;
                int i22 = (int) sQLiteStatementPrepare.getLong(i21);
                int i23 = columnIndexOrThrow17;
                int i24 = (int) sQLiteStatementPrepare.getLong(i23);
                int i25 = columnIndexOrThrow18;
                int i26 = (int) sQLiteStatementPrepare.getLong(i25);
                int i27 = columnIndexOrThrow19;
                int i28 = (int) sQLiteStatementPrepare.getLong(i27);
                int i29 = columnIndexOrThrow20;
                int i30 = (int) sQLiteStatementPrepare.getLong(i29);
                int i31 = columnIndexOrThrow21;
                int i32 = (int) sQLiteStatementPrepare.getLong(i31);
                int i33 = columnIndexOrThrow22;
                long j = sQLiteStatementPrepare.getLong(i33);
                int i34 = columnIndexOrThrow;
                int i35 = columnIndexOrThrow23;
                int i36 = (int) sQLiteStatementPrepare.getLong(i35);
                int i37 = columnIndexOrThrow24;
                int i38 = (int) sQLiteStatementPrepare.getLong(i37);
                int i39 = columnIndexOrThrow25;
                int i40 = (int) sQLiteStatementPrepare.getLong(i39);
                int i41 = columnIndexOrThrow26;
                int i42 = (int) sQLiteStatementPrepare.getLong(i41);
                int i43 = columnIndexOrThrow27;
                int i44 = (int) sQLiteStatementPrepare.getLong(i43);
                int i45 = columnIndexOrThrow28;
                int i46 = (int) sQLiteStatementPrepare.getLong(i45);
                int i47 = columnIndexOrThrow29;
                int i48 = (int) sQLiteStatementPrepare.getLong(i47);
                int i49 = columnIndexOrThrow30;
                int i50 = (int) sQLiteStatementPrepare.getLong(i49);
                int i51 = columnIndexOrThrow31;
                int i52 = (int) sQLiteStatementPrepare.getLong(i51);
                int i53 = columnIndexOrThrow32;
                int i54 = (int) sQLiteStatementPrepare.getLong(i53);
                int i55 = columnIndexOrThrow33;
                int i56 = columnIndexOrThrow34;
                DBPhysicalMentalAchievement dBPhysicalMentalAchievement = new DBPhysicalMentalAchievement(text, i5, text3, text2, i6, i7, i8, i9, i10, i11, i12, i13, i14, i18, i20, i22, i24, i26, i28, i30, i32, j, i36, i38, i40, i42, i44, i46, i48, i50, i52, i54, (int) sQLiteStatementPrepare.getLong(i55), sQLiteStatementPrepare.isNull(i56) ? null : sQLiteStatementPrepare.getText(i56));
                ArrayList arrayList3 = arrayList;
                arrayList3.add(dBPhysicalMentalAchievement);
                columnIndexOrThrow23 = i35;
                columnIndexOrThrow = i34;
                columnIndexOrThrow22 = i33;
                columnIndexOrThrow14 = i16;
                columnIndexOrThrow15 = i19;
                columnIndexOrThrow16 = i21;
                columnIndexOrThrow17 = i23;
                columnIndexOrThrow34 = i56;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow18 = i25;
                columnIndexOrThrow19 = i27;
                columnIndexOrThrow20 = i29;
                columnIndexOrThrow21 = i31;
                columnIndexOrThrow24 = i37;
                columnIndexOrThrow25 = i39;
                columnIndexOrThrow26 = i41;
                columnIndexOrThrow27 = i43;
                columnIndexOrThrow28 = i45;
                columnIndexOrThrow29 = i47;
                columnIndexOrThrow30 = i49;
                columnIndexOrThrow31 = i51;
                columnIndexOrThrow32 = i53;
                columnIndexOrThrow3 = i2;
                arrayList2 = arrayList3;
                columnIndexOrThrow33 = i55;
                columnIndexOrThrow4 = i17;
                columnIndexOrThrow5 = i15;
            }
            ArrayList arrayList4 = arrayList2;
            sQLiteStatementPrepare.close();
            return arrayList4;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> v() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ike
    public List<Long> a(final List<DBPhysicalMentalAchievement> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.nke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ike
    public int b(final List<DBPhysicalMentalAchievement> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ske
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.y(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ike
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.mke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tke.r(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.ike
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.pke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tke.g(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ike
    public List<DBPhysicalMentalAchievement> e(final String str, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.kke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tke.o(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ike
    public List<DBPhysicalMentalAchievement> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.rke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tke.p(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ike
    public List<DBPhysicalMentalAchievement> j(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.jke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ike
    public List<DBPhysicalMentalAchievement> k(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tke.h(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ike
    public List<DBPhysicalMentalAchievement> l(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBPhysicalMentalAchievement where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list.size());
        sb.append(") and sync_status = 0");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tke.s(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ike
    public List<DBPhysicalMentalAchievement> m(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBPhysicalMentalAchievement where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list.size());
        sb.append(")");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.oke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tke.i(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    public final DBPhysicalMentalAchievement u(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_client");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_model");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.LEVEL);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "progress");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.PHYSICAL_MENTAL_AVG);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.STATUS_LEVEL);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.VITALITY_AVG);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.VITALITY_GOAL);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "step");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "step_goal");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.ACTIVITY_COUNT);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.ACTIVITY_COUNT_GOAL);
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.SLEEP_DURATION);
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MIN);
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MAX);
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "relax_duration");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.RELAX_DURATION_GOAL);
        int columnIndex20 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex21 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex22 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex23 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.STATS_VERSION);
        int columnIndex24 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.SHOULD_SKIP_TODAY);
        int columnIndex25 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.TODAY_SKIP_REASON);
        int columnIndex26 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.SUNSHINE);
        int columnIndex27 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.SUNSHINE_GOAL);
        int columnIndex28 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.REGULAR_BED_TIME);
        int columnIndex29 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.REGULAR_BED_TIME_GOAL);
        int columnIndex30 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.EXERCISE);
        int columnIndex31 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.EXERCISE_GOAL);
        int columnIndex32 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "calorie");
        int columnIndex33 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "calorie_goal");
        int columnIndex34 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalAchievement.TARGET_ITEM_DISPLAY);
        String text = null;
        String text2 = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        int i = columnIndex2 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex2);
        String text3 = (columnIndex3 == -1 || sQLiteStatement.isNull(columnIndex3)) ? null : sQLiteStatement.getText(columnIndex3);
        String text4 = (columnIndex4 == -1 || sQLiteStatement.isNull(columnIndex4)) ? null : sQLiteStatement.getText(columnIndex4);
        int i2 = columnIndex5 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex5);
        int i3 = columnIndex6 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex6);
        int i4 = columnIndex7 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex7);
        int i5 = columnIndex8 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex8);
        int i6 = columnIndex9 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex9);
        int i7 = columnIndex10 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex10);
        int i8 = columnIndex11 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex11);
        int i9 = columnIndex12 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex12);
        int i10 = columnIndex13 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex13);
        int i11 = columnIndex14 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex14);
        int i12 = columnIndex15 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex15);
        int i13 = columnIndex16 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex16);
        int i14 = columnIndex17 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex17);
        int i15 = columnIndex18 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex18);
        int i16 = columnIndex19 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex19);
        int i17 = columnIndex20 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex20);
        int i18 = columnIndex21 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex21);
        long j = columnIndex22 == -1 ? 0L : sQLiteStatement.getLong(columnIndex22);
        int i19 = columnIndex23 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex23);
        int i20 = columnIndex24 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex24);
        int i21 = columnIndex25 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex25);
        int i22 = columnIndex26 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex26);
        int i23 = columnIndex27 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex27);
        int i24 = columnIndex28 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex28);
        int i25 = columnIndex29 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex29);
        int i26 = columnIndex30 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex30);
        int i27 = columnIndex31 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex31);
        int i28 = columnIndex32 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex32);
        int i29 = columnIndex33 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex33);
        if (columnIndex34 != -1 && !sQLiteStatement.isNull(columnIndex34)) {
            text = sQLiteStatement.getText(columnIndex34);
        }
        return new DBPhysicalMentalAchievement(text2, i, text3, text4, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, j, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, text);
    }

    public final /* synthetic */ List w(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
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

    public final /* synthetic */ List x(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer y(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }
}
