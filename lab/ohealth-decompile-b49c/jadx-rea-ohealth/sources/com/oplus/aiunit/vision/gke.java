package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBPhysicalFitness;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class gke implements yje {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBPhysicalFitness> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBPhysicalFitness> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBPhysicalFitness> d = new c();

    public class a extends EntityInsertAdapter<DBPhysicalFitness> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBPhysicalFitness dBPhysicalFitness) {
            sQLiteStatement.mo4745bindLong(1, dBPhysicalFitness.getId());
            if (dBPhysicalFitness.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBPhysicalFitness.getClientDataId());
            }
            sQLiteStatement.mo4745bindLong(3, dBPhysicalFitness.getUserWorkoutId());
            if (dBPhysicalFitness.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBPhysicalFitness.getSsoid());
            }
            if (dBPhysicalFitness.getTypeId() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBPhysicalFitness.getTypeId());
            }
            sQLiteStatement.mo4744bindDouble(6, dBPhysicalFitness.getStaminaLevel());
            sQLiteStatement.mo4744bindDouble(7, dBPhysicalFitness.getHeytapLevel());
            sQLiteStatement.mo4744bindDouble(8, dBPhysicalFitness.getStaminaChange());
            sQLiteStatement.mo4744bindDouble(9, dBPhysicalFitness.getAerobicLevel());
            sQLiteStatement.mo4744bindDouble(10, dBPhysicalFitness.getAnaerobicLevel());
            sQLiteStatement.mo4745bindLong(11, dBPhysicalFitness.getHeartRateMax());
            sQLiteStatement.mo4745bindLong(12, dBPhysicalFitness.getHeartRateAvg());
            sQLiteStatement.mo4745bindLong(13, dBPhysicalFitness.getHeartRateMin());
            sQLiteStatement.mo4745bindLong(14, dBPhysicalFitness.getStaminaAerobicMaxUse());
            sQLiteStatement.mo4745bindLong(15, dBPhysicalFitness.getStaminaEnd());
            sQLiteStatement.mo4745bindLong(16, dBPhysicalFitness.getStaminaAerobicEnd());
            sQLiteStatement.mo4744bindDouble(17, dBPhysicalFitness.getVo2Max());
            sQLiteStatement.mo4744bindDouble(18, dBPhysicalFitness.getTrainingEffectAerobic());
            sQLiteStatement.mo4744bindDouble(19, dBPhysicalFitness.getDistanceKmMax());
            sQLiteStatement.mo4744bindDouble(20, dBPhysicalFitness.getPrevAerobicPtc());
            sQLiteStatement.mo4744bindDouble(21, dBPhysicalFitness.getPrevAnaerobicPtc());
            if (dBPhysicalFitness.getChecksum() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBPhysicalFitness.getChecksum());
            }
            if (dBPhysicalFitness.getChecksum_01() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBPhysicalFitness.getChecksum_01());
            }
            sQLiteStatement.mo4745bindLong(24, dBPhysicalFitness.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(25, dBPhysicalFitness.getWorkoutStatus());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBPhysicalFitness` (`_id`,`client_data_id`,`user_workout_id`,`ssoid`,`type_id`,`stamina_level`,`heytap_level`,`stamina_change`,`aerobic_level`,`anaerobic_level`,`heart_rate_max`,`heart_rate_avg`,`heart_rate_min`,`stamina_aerobic_max_use`,`stamina_end`,`stamina_aerobic_end`,`vo2_max`,`training_effect_aerobic`,`distance_km_max`,`prev_aerobic_ptc`,`prev_anaerobic_ptc`,`checksum`,`checksum_01`,`modified_Time_stamp`,`workout_status`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBPhysicalFitness> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBPhysicalFitness dBPhysicalFitness) {
            sQLiteStatement.mo4745bindLong(1, dBPhysicalFitness.getId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBPhysicalFitness` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBPhysicalFitness> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBPhysicalFitness dBPhysicalFitness) {
            sQLiteStatement.mo4745bindLong(1, dBPhysicalFitness.getId());
            if (dBPhysicalFitness.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBPhysicalFitness.getClientDataId());
            }
            sQLiteStatement.mo4745bindLong(3, dBPhysicalFitness.getUserWorkoutId());
            if (dBPhysicalFitness.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBPhysicalFitness.getSsoid());
            }
            if (dBPhysicalFitness.getTypeId() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBPhysicalFitness.getTypeId());
            }
            sQLiteStatement.mo4744bindDouble(6, dBPhysicalFitness.getStaminaLevel());
            sQLiteStatement.mo4744bindDouble(7, dBPhysicalFitness.getHeytapLevel());
            sQLiteStatement.mo4744bindDouble(8, dBPhysicalFitness.getStaminaChange());
            sQLiteStatement.mo4744bindDouble(9, dBPhysicalFitness.getAerobicLevel());
            sQLiteStatement.mo4744bindDouble(10, dBPhysicalFitness.getAnaerobicLevel());
            sQLiteStatement.mo4745bindLong(11, dBPhysicalFitness.getHeartRateMax());
            sQLiteStatement.mo4745bindLong(12, dBPhysicalFitness.getHeartRateAvg());
            sQLiteStatement.mo4745bindLong(13, dBPhysicalFitness.getHeartRateMin());
            sQLiteStatement.mo4745bindLong(14, dBPhysicalFitness.getStaminaAerobicMaxUse());
            sQLiteStatement.mo4745bindLong(15, dBPhysicalFitness.getStaminaEnd());
            sQLiteStatement.mo4745bindLong(16, dBPhysicalFitness.getStaminaAerobicEnd());
            sQLiteStatement.mo4744bindDouble(17, dBPhysicalFitness.getVo2Max());
            sQLiteStatement.mo4744bindDouble(18, dBPhysicalFitness.getTrainingEffectAerobic());
            sQLiteStatement.mo4744bindDouble(19, dBPhysicalFitness.getDistanceKmMax());
            sQLiteStatement.mo4744bindDouble(20, dBPhysicalFitness.getPrevAerobicPtc());
            sQLiteStatement.mo4744bindDouble(21, dBPhysicalFitness.getPrevAnaerobicPtc());
            if (dBPhysicalFitness.getChecksum() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBPhysicalFitness.getChecksum());
            }
            if (dBPhysicalFitness.getChecksum_01() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBPhysicalFitness.getChecksum_01());
            }
            sQLiteStatement.mo4745bindLong(24, dBPhysicalFitness.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(25, dBPhysicalFitness.getWorkoutStatus());
            sQLiteStatement.mo4745bindLong(26, dBPhysicalFitness.getId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBPhysicalFitness` SET `_id` = ?,`client_data_id` = ?,`user_workout_id` = ?,`ssoid` = ?,`type_id` = ?,`stamina_level` = ?,`heytap_level` = ?,`stamina_change` = ?,`aerobic_level` = ?,`anaerobic_level` = ?,`heart_rate_max` = ?,`heart_rate_avg` = ?,`heart_rate_min` = ?,`stamina_aerobic_max_use` = ?,`stamina_end` = ?,`stamina_aerobic_end` = ?,`vo2_max` = ?,`training_effect_aerobic` = ?,`distance_km_max` = ?,`prev_aerobic_ptc` = ?,`prev_anaerobic_ptc` = ?,`checksum` = ?,`checksum_01` = ?,`modified_Time_stamp` = ?,`workout_status` = ? WHERE `_id` = ?";
        }
    }

    public gke(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List a(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select client_data_id from DBPhysicalFitness where ssoid = ? and workout_status = 0 order by modified_Time_stamp asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBPhysicalFitness i(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysicalFitness where ssoid = ? and workout_status = 1 and vo2_max > 0 order by user_workout_id desc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.USER_WORKOUT_ID);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.TYPE_ID);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_LEVEL);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEYTAP_LEVEL);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_CHANGE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.AEROBIC_LEVEL);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.ANAEROBIC_LEVEL);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEART_RATE_MAX);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEART_RATE_AVG);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEART_RATE_MIN);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_MAX_USE);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_END);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_END);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.VO2_MAX);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.TRAINING_EFFECT_AEROBIC);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.DISTANCE_KM_MAX);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.PREV_AEROBIC_PTC);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.PREV_ANAEROBIC_PTC);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.CHECKSUM);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.CHECKSUM_01);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.MODIFIED_TIME_STAMP);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.WORKOUT_STATUS);
            DBPhysicalFitness dBPhysicalFitness = null;
            if (sQLiteStatementPrepare.step()) {
                DBPhysicalFitness dBPhysicalFitness2 = new DBPhysicalFitness();
                dBPhysicalFitness2.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBPhysicalFitness2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBPhysicalFitness2.setUserWorkoutId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysicalFitness2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBPhysicalFitness2.setTypeId(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBPhysicalFitness2.setStaminaLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow6));
                dBPhysicalFitness2.setHeytapLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBPhysicalFitness2.setStaminaChange((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow8));
                dBPhysicalFitness2.setAerobicLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                dBPhysicalFitness2.setAnaerobicLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                dBPhysicalFitness2.setHeartRateMax((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBPhysicalFitness2.setHeartRateAvg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBPhysicalFitness2.setHeartRateMin((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBPhysicalFitness2.setStaminaAerobicMaxUse((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBPhysicalFitness2.setStaminaEnd((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBPhysicalFitness2.setStaminaAerobicEnd((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBPhysicalFitness2.setVo2Max((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow17));
                dBPhysicalFitness2.setTrainingEffectAerobic((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow18));
                dBPhysicalFitness2.setDistanceKmMax((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow19));
                dBPhysicalFitness2.setPrevAerobicPtc((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow20));
                dBPhysicalFitness2.setPrevAnaerobicPtc((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow21));
                dBPhysicalFitness2.setChecksum(sQLiteStatementPrepare.isNull(columnIndexOrThrow22) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow22));
                dBPhysicalFitness2.setChecksum_01(sQLiteStatementPrepare.isNull(columnIndexOrThrow23) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow23));
                dBPhysicalFitness2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow24));
                dBPhysicalFitness2.setWorkoutStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow25));
                dBPhysicalFitness = dBPhysicalFitness2;
            }
            sQLiteStatementPrepare.close();
            return dBPhysicalFitness;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBPhysicalFitness k(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysicalFitness where ssoid = ? and client_data_id = ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.USER_WORKOUT_ID);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.TYPE_ID);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_LEVEL);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEYTAP_LEVEL);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_CHANGE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.AEROBIC_LEVEL);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.ANAEROBIC_LEVEL);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEART_RATE_MAX);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEART_RATE_AVG);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEART_RATE_MIN);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_MAX_USE);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_END);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_END);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.VO2_MAX);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.TRAINING_EFFECT_AEROBIC);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.DISTANCE_KM_MAX);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.PREV_AEROBIC_PTC);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.PREV_ANAEROBIC_PTC);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.CHECKSUM);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.CHECKSUM_01);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.MODIFIED_TIME_STAMP);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.WORKOUT_STATUS);
            DBPhysicalFitness dBPhysicalFitness = null;
            if (sQLiteStatementPrepare.step()) {
                DBPhysicalFitness dBPhysicalFitness2 = new DBPhysicalFitness();
                dBPhysicalFitness2.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBPhysicalFitness2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBPhysicalFitness2.setUserWorkoutId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysicalFitness2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBPhysicalFitness2.setTypeId(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBPhysicalFitness2.setStaminaLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow6));
                dBPhysicalFitness2.setHeytapLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBPhysicalFitness2.setStaminaChange((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow8));
                dBPhysicalFitness2.setAerobicLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                dBPhysicalFitness2.setAnaerobicLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                dBPhysicalFitness2.setHeartRateMax((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBPhysicalFitness2.setHeartRateAvg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBPhysicalFitness2.setHeartRateMin((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBPhysicalFitness2.setStaminaAerobicMaxUse((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBPhysicalFitness2.setStaminaEnd((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBPhysicalFitness2.setStaminaAerobicEnd((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBPhysicalFitness2.setVo2Max((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow17));
                dBPhysicalFitness2.setTrainingEffectAerobic((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow18));
                dBPhysicalFitness2.setDistanceKmMax((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow19));
                dBPhysicalFitness2.setPrevAerobicPtc((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow20));
                dBPhysicalFitness2.setPrevAnaerobicPtc((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow21));
                dBPhysicalFitness2.setChecksum(sQLiteStatementPrepare.isNull(columnIndexOrThrow22) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow22));
                dBPhysicalFitness2.setChecksum_01(sQLiteStatementPrepare.isNull(columnIndexOrThrow23) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow23));
                dBPhysicalFitness2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow24));
                dBPhysicalFitness2.setWorkoutStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow25));
                dBPhysicalFitness = dBPhysicalFitness2;
            }
            sQLiteStatementPrepare.close();
            return dBPhysicalFitness;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBPhysicalFitness m(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysicalFitness where ssoid = ? and workout_status = 1 order by user_workout_id desc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.USER_WORKOUT_ID);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.TYPE_ID);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_LEVEL);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEYTAP_LEVEL);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_CHANGE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.AEROBIC_LEVEL);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.ANAEROBIC_LEVEL);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEART_RATE_MAX);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEART_RATE_AVG);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.HEART_RATE_MIN);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_MAX_USE);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_END);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_END);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.VO2_MAX);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.TRAINING_EFFECT_AEROBIC);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.DISTANCE_KM_MAX);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.PREV_AEROBIC_PTC);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.PREV_ANAEROBIC_PTC);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.CHECKSUM);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.CHECKSUM_01);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.MODIFIED_TIME_STAMP);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.PhysicalFitnessTable.WORKOUT_STATUS);
            DBPhysicalFitness dBPhysicalFitness = null;
            if (sQLiteStatementPrepare.step()) {
                DBPhysicalFitness dBPhysicalFitness2 = new DBPhysicalFitness();
                dBPhysicalFitness2.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBPhysicalFitness2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBPhysicalFitness2.setUserWorkoutId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysicalFitness2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBPhysicalFitness2.setTypeId(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBPhysicalFitness2.setStaminaLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow6));
                dBPhysicalFitness2.setHeytapLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBPhysicalFitness2.setStaminaChange((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow8));
                dBPhysicalFitness2.setAerobicLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                dBPhysicalFitness2.setAnaerobicLevel((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                dBPhysicalFitness2.setHeartRateMax((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBPhysicalFitness2.setHeartRateAvg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBPhysicalFitness2.setHeartRateMin((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBPhysicalFitness2.setStaminaAerobicMaxUse((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBPhysicalFitness2.setStaminaEnd((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBPhysicalFitness2.setStaminaAerobicEnd((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBPhysicalFitness2.setVo2Max((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow17));
                dBPhysicalFitness2.setTrainingEffectAerobic((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow18));
                dBPhysicalFitness2.setDistanceKmMax((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow19));
                dBPhysicalFitness2.setPrevAerobicPtc((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow20));
                dBPhysicalFitness2.setPrevAnaerobicPtc((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow21));
                dBPhysicalFitness2.setChecksum(sQLiteStatementPrepare.isNull(columnIndexOrThrow22) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow22));
                dBPhysicalFitness2.setChecksum_01(sQLiteStatementPrepare.isNull(columnIndexOrThrow23) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow23));
                dBPhysicalFitness2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow24));
                dBPhysicalFitness2.setWorkoutStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow25));
                dBPhysicalFitness = dBPhysicalFitness2;
            }
            sQLiteStatementPrepare.close();
            return dBPhysicalFitness;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> p() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.yje
    public List<DBPhysicalFitness> b(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.r(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yje
    public DBPhysicalFitness c(final String str) {
        return (DBPhysicalFitness) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zje
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gke.m(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yje
    public DBPhysicalFitness d(final String str) {
        return (DBPhysicalFitness) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.dke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gke.i(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yje
    public DBPhysicalFitness e(final String str, final String str2) {
        return (DBPhysicalFitness) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.cke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gke.k(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yje
    public int f(final DBPhysicalFitness dBPhysicalFitness) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.fke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.s(dBPhysicalFitness, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.yje
    public List<String> g(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.eke
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gke.a(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yje
    public Long h(final DBPhysicalFitness dBPhysicalFitness) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ake
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(dBPhysicalFitness, (SQLiteConnection) obj);
            }
        });
    }

    public final DBPhysicalFitness o(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.USER_WORKOUT_ID);
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.TYPE_ID);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.STAMINA_LEVEL);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.HEYTAP_LEVEL);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.STAMINA_CHANGE);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.AEROBIC_LEVEL);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.ANAEROBIC_LEVEL);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.HEART_RATE_MAX);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.HEART_RATE_AVG);
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.HEART_RATE_MIN);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_MAX_USE);
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.STAMINA_END);
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_END);
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.VO2_MAX);
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.TRAINING_EFFECT_AEROBIC);
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.DISTANCE_KM_MAX);
        int columnIndex20 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.PREV_AEROBIC_PTC);
        int columnIndex21 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.PREV_ANAEROBIC_PTC);
        int columnIndex22 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.CHECKSUM);
        int columnIndex23 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.CHECKSUM_01);
        int columnIndex24 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.MODIFIED_TIME_STAMP);
        int columnIndex25 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.PhysicalFitnessTable.WORKOUT_STATUS);
        DBPhysicalFitness dBPhysicalFitness = new DBPhysicalFitness();
        if (columnIndex != -1) {
            dBPhysicalFitness.setId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBPhysicalFitness.setClientDataId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBPhysicalFitness.setUserWorkoutId((int) sQLiteStatement.getLong(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBPhysicalFitness.setSsoid(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBPhysicalFitness.setTypeId(sQLiteStatement.isNull(columnIndex5) ? null : sQLiteStatement.getText(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBPhysicalFitness.setStaminaLevel((float) sQLiteStatement.getDouble(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBPhysicalFitness.setHeytapLevel((float) sQLiteStatement.getDouble(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBPhysicalFitness.setStaminaChange((float) sQLiteStatement.getDouble(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBPhysicalFitness.setAerobicLevel((float) sQLiteStatement.getDouble(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBPhysicalFitness.setAnaerobicLevel((float) sQLiteStatement.getDouble(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBPhysicalFitness.setHeartRateMax((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBPhysicalFitness.setHeartRateAvg((int) sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBPhysicalFitness.setHeartRateMin((int) sQLiteStatement.getLong(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBPhysicalFitness.setStaminaAerobicMaxUse((int) sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBPhysicalFitness.setStaminaEnd((int) sQLiteStatement.getLong(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBPhysicalFitness.setStaminaAerobicEnd((int) sQLiteStatement.getLong(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBPhysicalFitness.setVo2Max((float) sQLiteStatement.getDouble(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBPhysicalFitness.setTrainingEffectAerobic((float) sQLiteStatement.getDouble(columnIndex18));
        }
        if (columnIndex19 != -1) {
            dBPhysicalFitness.setDistanceKmMax((float) sQLiteStatement.getDouble(columnIndex19));
        }
        if (columnIndex20 != -1) {
            dBPhysicalFitness.setPrevAerobicPtc((float) sQLiteStatement.getDouble(columnIndex20));
        }
        if (columnIndex21 != -1) {
            dBPhysicalFitness.setPrevAnaerobicPtc((float) sQLiteStatement.getDouble(columnIndex21));
        }
        if (columnIndex22 != -1) {
            dBPhysicalFitness.setChecksum(sQLiteStatement.isNull(columnIndex22) ? null : sQLiteStatement.getText(columnIndex22));
        }
        if (columnIndex23 != -1) {
            dBPhysicalFitness.setChecksum_01(sQLiteStatement.isNull(columnIndex23) ? null : sQLiteStatement.getText(columnIndex23));
        }
        if (columnIndex24 != -1) {
            dBPhysicalFitness.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex24));
        }
        if (columnIndex25 != -1) {
            dBPhysicalFitness.setWorkoutStatus((int) sQLiteStatement.getLong(columnIndex25));
        }
        return dBPhysicalFitness;
    }

    public final /* synthetic */ Long q(DBPhysicalFitness dBPhysicalFitness, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBPhysicalFitness));
    }

    public final /* synthetic */ List r(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(o(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer s(DBPhysicalFitness dBPhysicalFitness, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBPhysicalFitness));
    }
}
