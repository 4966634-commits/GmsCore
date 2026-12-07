package com.heytap.databaseengineservice.db.util;

import android.database.Cursor;
import android.database.SQLException;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.databaseengineservice.db.table.DBBreathRate;
import com.heytap.databaseengineservice.db.table.DBDisturbSleep;
import com.heytap.databaseengineservice.db.table.DBDisturbSleepStat;
import com.heytap.databaseengineservice.db.table.DBECGRecord;
import com.heytap.databaseengineservice.db.table.DBHealthOriginData;
import com.heytap.databaseengineservice.db.table.DBHearingHealth;
import com.heytap.databaseengineservice.db.table.DBHearingHealthStat;
import com.heytap.databaseengineservice.db.table.DBHeartRate;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import com.heytap.databaseengineservice.db.table.DBHeartRateWarning;
import com.heytap.databaseengineservice.db.table.DBPhysicalFitness;
import com.heytap.databaseengineservice.db.table.DBRecoveryHeartRate;
import com.heytap.databaseengineservice.db.table.DBSedentary;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import com.heytap.databaseengineservice.db.table.DBSleepRRInterval;
import com.heytap.databaseengineservice.db.table.DBSpo2Warning;
import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import com.heytap.databaseengineservice.db.table.DBTrackMetadata;
import com.heytap.databaseengineservice.db.table.DBTumbleRecord;
import com.heytap.databaseengineservice.db.table.DBUserBoundDevice;
import com.heytap.databaseengineservice.db.table.DBUserVirtualAccount;
import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilDetail;
import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilWarn;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressure;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressureStat;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarWarning;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpine;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpineAction;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseLoad;
import com.heytap.databaseengineservice.db.table.fitness.DBFitCourse;
import com.heytap.databaseengineservice.db.table.fitness.DBFitPlan;
import com.heytap.databaseengineservice.db.table.fitness.DBThirdPartFitCourse;
import com.heytap.databaseengineservice.db.table.gymstrengthtraining.DBStrengthTrainingAction;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveFile;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveRecord;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthDiseaseRisk;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorFocus;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorStat;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycle;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycleSymptom;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBOvulation;
import com.heytap.databaseengineservice.db.table.metric.DBMetricData;
import com.heytap.databaseengineservice.db.table.newsleep.DBBreathRateStat;
import com.heytap.databaseengineservice.db.table.newsleep.DBHeartRateWarningBehavior;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepAdvice;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepHeartRateStat;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus;
import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureAll;
import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureDetail;
import com.heytap.databaseengineservice.db.table.relax.DBRelax;
import com.heytap.databaseengineservice.db.table.relax.DBRelaxStat;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayFrgData;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepMainData;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepPiece;
import com.heytap.databaseengineservice.db.table.snore.DBHrvData;
import com.heytap.databaseengineservice.db.table.snore.DBOsaResult;
import com.heytap.databaseengineservice.db.table.snore.DBSensorOsa;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbBuff;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbFileInfo;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreEnvNoise;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreFeature;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaModel;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreResult;
import com.heytap.databaseengineservice.db.table.snore.DBTypicalFragment;
import com.heytap.databaseengineservice.db.table.space.DBSpaceInfo;
import com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata;
import com.heytap.databaseengineservice.db.table.stress.DBStress;
import com.heytap.databaseengineservice.db.table.stress.DBStressDataStat;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineDetail;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import com.heytap.databaseengineservice.db.table.sunshine.DBVitamin;
import com.heytap.databaseengineservice.db.table.thirdsportimport.DBThirdSportImportRecord;
import com.heytap.databaseengineservice.db.table.weight.DBFamilyMemberInfo;
import com.heytap.databaseengineservice.db.table.weight.DBWeightBodyFat;
import com.heytap.databaseengineservice.db.table.weight.DBWeightGoal;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperature;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/heytap/databaseengineservice/db/util/DatabaseMigration;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DatabaseMigration {

    @NotNull
    public static final Migration A;

    @NotNull
    public static final Migration B;

    @NotNull
    public static final Migration C;

    @NotNull
    public static final Migration D;

    @NotNull
    public static final Migration E;

    @NotNull
    public static final Migration F;

    @NotNull
    public static final Migration G;

    @NotNull
    public static final Migration H;

    @NotNull
    public static final Migration I;

    @NotNull
    public static final Migration[] J;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Migration b;

    @NotNull
    public static final Migration c;

    @NotNull
    public static final Migration d;

    @NotNull
    public static final Migration e;

    @NotNull
    public static final Migration f;

    @NotNull
    public static final Migration g;

    @NotNull
    public static final Migration h;

    @NotNull
    public static final Migration i;

    @NotNull
    public static final Migration j;

    @NotNull
    public static final Migration k;

    @NotNull
    public static final Migration l;

    @NotNull
    public static final Migration m;

    @NotNull
    public static final Migration n;

    @NotNull
    public static final Migration o;

    @NotNull
    public static final Migration p;

    @NotNull
    public static final Migration q;

    @NotNull
    public static final Migration r;

    @NotNull
    public static final Migration s;

    @NotNull
    public static final Migration t;

    @NotNull
    public static final Migration u;

    @NotNull
    public static final Migration v;

    @NotNull
    public static final Migration w;

    @NotNull
    public static final Migration x;

    @NotNull
    public static final Migration y;

    @NotNull
    public static final Migration z;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b(\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0017\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u000bR\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u000bR\u0014\u0010\u001c\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u000bR\u0014\u0010\u001d\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u000bR\u0014\u0010\u001e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u000bR\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u000bR\u0014\u0010 \u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u000bR\u0014\u0010!\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u000bR\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u000bR\u0014\u0010#\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u000bR\u0014\u0010$\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u000bR\u0014\u0010%\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u000bR\u0014\u0010&\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u000bR\u0014\u0010'\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u000bR\u0014\u0010(\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u000bR\u0014\u0010)\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u000bR\u0014\u0010*\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u000bR\u0014\u0010+\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u000bR\u0014\u0010,\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u000b¨\u0006-"}, d2 = {"Lcom/heytap/databaseengineservice/db/util/DatabaseMigration$a;", "", "<init>", "()V", "", "Landroidx/room/migration/Migration;", "migrations", "[Landroidx/room/migration/Migration;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[Landroidx/room/migration/Migration;", "MIGRATION_1_2", "Landroidx/room/migration/Migration;", "MIGRATION_2_3", "MIGRATION_3_4", "MIGRATION_4_5", "MIGRATION_5_6", "MIGRATION_6_7", "MIGRATION_7_8", "MIGRATION_8_9", "MIGRATION_9_10", "MIGRATION_10_11", "MIGRATION_11_12", "MIGRATION_12_13", "MIGRATION_13_14", "MIGRATION_14_15", "MIGRATION_15_16", "MIGRATION_16_17", "MIGRATION_17_18", "MIGRATION_18_19", "MIGRATION_19_20", "MIGRATION_20_21", "MIGRATION_21_22", "MIGRATION_22_23", "MIGRATION_23_24", "MIGRATION_24_25", "MIGRATION_25_26", "MIGRATION_26_27", "MIGRATION_27_28", "MIGRATION_28_29", "MIGRATION_29_30", "MIGRATION_30_31", "MIGRATION_31_32", "MIGRATION_32_66", "MIGRATION_66_67", "MIGRATION_67_68", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.databaseengineservice.db.util.DatabaseMigration$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Migration[] a() {
            return DatabaseMigration.J;
        }

        public Companion() {
        }
    }

    static {
        Migration migration = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_1_2$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                String strCreateHeartRateTableSQL = DBHeartRate.createHeartRateTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateHeartRateTableSQL, "createHeartRateTableSQL(...)");
                db.execSQL(strCreateHeartRateTableSQL);
                String strCreateHeartRateDataStatTableSQL = DBHeartRateDataStat.createHeartRateDataStatTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateHeartRateDataStatTableSQL, "createHeartRateDataStatTableSQL(...)");
                db.execSQL(strCreateHeartRateDataStatTableSQL);
                String strCreateSleepTableSQL = DBSleep.createSleepTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateSleepTableSQL, "createSleepTableSQL(...)");
                db.execSQL(strCreateSleepTableSQL);
                String strCreateSleepDataStatTableSQL = DBSleepDataStat.createSleepDataStatTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateSleepDataStatTableSQL, "createSleepDataStatTableSQL(...)");
                db.execSQL(strCreateSleepDataStatTableSQL);
                String strCreateFitPlanTableSQL = DBFitPlan.createFitPlanTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateFitPlanTableSQL, "createFitPlanTableSQL(...)");
                db.execSQL(strCreateFitPlanTableSQL);
                String strCreateFitCourseTableSQL = DBFitCourse.createFitCourseTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateFitCourseTableSQL, "createFitCourseTableSQL(...)");
                db.execSQL(strCreateFitCourseTableSQL);
                String strCreateECGRecordTableSQL = DBECGRecord.createECGRecordTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateECGRecordTableSQL, "createECGRecordTableSQL(...)");
                db.execSQL(strCreateECGRecordTableSQL);
                String strCreatePhysicalFitnessTableSQL = DBPhysicalFitness.createPhysicalFitnessTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreatePhysicalFitnessTableSQL, "createPhysicalFitnessTableSQL(...)");
                db.execSQL(strCreatePhysicalFitnessTableSQL);
                String strCreateUserBoundDeviceTableSQL = DBUserBoundDevice.createUserBoundDeviceTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateUserBoundDeviceTableSQL, "createUserBoundDeviceTableSQL(...)");
                db.execSQL(strCreateUserBoundDeviceTableSQL);
                db.execSQL("alter table DBSportDataDetail add column workout INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataDetail add column device_category TEXT default 'Phone'");
                db.execSQL("alter table DBSportDataStat add column total_workout_minutes INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column total_move_about_times INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column current_day_calories_goal INTEGER NOT NULL default 300000");
                db.execSQL("alter table DBSportDataStat add column calories_goal_complete INTEGER NOT NULL default 0");
                db.execSQL("alter table DBOneTimeSport add column device_category TEXT default 'Phone'");
                db.execSQL("alter table DBTrackTemp add column device_category TEXT default 'Phone'");
                db.execSQL("alter table DBDeviceInfo add column micro_mac TEXT");
                db.execSQL("alter table DBDeviceInfo add column ble_secret_metadata TEXT");
                db.execSQL("alter table DBDeviceInfo add column sku TEXT");
            }
        };
        b = migration;
        Migration migration2 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_2_3$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBPhysicalFitness add column user_workout_id INTEGER NOT NULL default 0");
                db.execSQL("alter table DBPhysicalFitness add column heytap_level REAL NOT NULL default 0");
                db.execSQL("alter table DBDeviceInfo add column sku_code TEXT");
                db.execSQL("alter table DBDeviceInfo add column picture_id_image TEXT");
            }
        };
        c = migration2;
        Migration migration3 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_3_4$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBSportDataStat add column update_timestamp INTEGER NOT NULL default 0");
            }
        };
        d = migration3;
        Migration migration4 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_4_5$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                String strCreateBloodOxygenSaturationTableSQL = DBBloodOxygenSaturation.createBloodOxygenSaturationTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateBloodOxygenSaturationTableSQL, "createBloodOxygenSaturationTableSQL(...)");
                db.execSQL(strCreateBloodOxygenSaturationTableSQL);
                String strCreateBloodOxygenSaturationDataStatTableSQL = DBBloodOxygenSaturationDataStat.createBloodOxygenSaturationDataStatTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateBloodOxygenSaturationDataStatTableSQL, "createBloodOxygenSaturationDataStatTableSQL(...)");
                db.execSQL(strCreateBloodOxygenSaturationDataStatTableSQL);
                String strCreateHealthOriginDataTableSQL = DBHealthOriginData.createHealthOriginDataTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateHealthOriginDataTableSQL, "createHealthOriginDataTableSQL(...)");
                db.execSQL(strCreateHealthOriginDataTableSQL);
            }
        };
        e = migration4;
        Migration migration5 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_5_6$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBDeviceInfo add column node_id TEXT");
                db.execSQL("alter table DBDeviceInfo add column project_id TEXT");
                db.execSQL("alter table DBDeviceInfo add column board_id TEXT");
                db.execSQL("alter table DBUserBoundDevice add column node_id TEXT");
                db.execSQL("alter table DBUserBoundDevice add column project_id TEXT");
                db.execSQL("alter table DBUserBoundDevice add column board_id TEXT");
                String strCreateStressTableSQL = DBStress.createStressTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateStressTableSQL, "createStressTableSQL(...)");
                db.execSQL(strCreateStressTableSQL);
                String strCreateStressDataStatTableSQL = DBStressDataStat.createStressDataStatTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateStressDataStatTableSQL, "createStressDataStatTableSQL(...)");
                db.execSQL(strCreateStressDataStatTableSQL);
            }
        };
        f = migration5;
        Migration migration6 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_6_7$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBUserInfo add column guide_status INTEGER NOT NULL default 0");
            }
        };
        g = migration6;
        Migration migration7 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_7_8$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                DBSportDataDetail.changePrimaryKey(db);
                DBSleep.changePrimaryKey(db);
                DBHeartRate.changePrimaryKey(db);
                DBStress.changePrimaryKey(db);
                DBBloodOxygenSaturation.changePrimaryKey(db);
            }
        };
        h = migration7;
        Migration migration8 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_8_9$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                String strCreateHeartRateWarningTableSQL = DBHeartRateWarning.createHeartRateWarningTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateHeartRateWarningTableSQL, "createHeartRateWarningTableSQL(...)");
                db.execSQL(strCreateHeartRateWarningTableSQL);
                String strCreateFamilyMemberInfoTableSQL = DBFamilyMemberInfo.createFamilyMemberInfoTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateFamilyMemberInfoTableSQL, "createFamilyMemberInfoTableSQL(...)");
                db.execSQL(strCreateFamilyMemberInfoTableSQL);
                String strCreateWeightBodyFatTableSQL = DBWeightBodyFat.createWeightBodyFatTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateWeightBodyFatTableSQL, "createWeightBodyFatTableSQL(...)");
                db.execSQL(strCreateWeightBodyFatTableSQL);
            }
        };
        i = migration8;
        Migration migration9 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_9_10$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBECGRecord add column algorithmsAnalyzeResult TEXT");
                db.execSQL("alter table DBECGRecord add column expertState INTEGER NOT NULL default 0");
                db.execSQL("alter table DBECGRecord add column reportId TEXT");
                db.execSQL("alter table DBECGRecord add column serviceApplyId TEXT");
                db.execSQL("alter table DBECGRecord add column personState TEXT");
            }
        };
        j = migration9;
        Migration migration10 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_10_11$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                String strCreateThirdPartFitCourseTableSQL = DBThirdPartFitCourse.createThirdPartFitCourseTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateThirdPartFitCourseTableSQL, "createThirdPartFitCourseTableSQL(...)");
                db.execSQL(strCreateThirdPartFitCourseTableSQL);
            }
        };
        k = migration10;
        Migration migration11 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_11_12$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBDeviceInfo add column market_name TEXT");
                db.execSQL("alter table DBDeviceInfo add column sku_market_name TEXT");
                db.execSQL("alter table DBUserBoundDevice add column market_name TEXT");
                db.execSQL("alter table DBUserBoundDevice add column sku_market_name TEXT");
            }
        };
        l = migration11;
        Migration migration12 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_12_13$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBDeviceInfo add column ota_version TEXT");
                db.execSQL("alter table DBDeviceInfo add column app_terminal_id TEXT");
                db.execSQL("alter table DBUserBoundDevice add column ota_version TEXT");
                db.execSQL("alter table DBUserBoundDevice add column app_terminal_id TEXT");
            }
        };
        m = migration12;
        Migration migration13 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_13_14$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBSleepTable add column data_version INTEGER not null Default 0");
            }
        };
        n = migration13;
        Migration migration14 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_14_15$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                String strCreateBloodPressureTable = DBBloodPressure.createBloodPressureTable();
                Intrinsics.checkNotNullExpressionValue(strCreateBloodPressureTable, "createBloodPressureTable(...)");
                db.execSQL(strCreateBloodPressureTable);
                String strCreateBloodPressureStatTable = DBBloodPressureStat.createBloodPressureStatTable();
                Intrinsics.checkNotNullExpressionValue(strCreateBloodPressureStatTable, "createBloodPressureStatTable(...)");
                db.execSQL(strCreateBloodPressureStatTable);
            }
        };
        o = migration14;
        Migration migration15 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_15_16$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                String strCreateTableSQL = DBHearingHealth.createTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateTableSQL, "createTableSQL(...)");
                db.execSQL(strCreateTableSQL);
                String strCreateTableSQL2 = DBHearingHealthStat.createTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateTableSQL2, "createTableSQL(...)");
                db.execSQL(strCreateTableSQL2);
            }
        };
        p = migration15;
        Migration migration16 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_16_17$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBSportDataStat add column sedentary_counts INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column total_static_cal INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column day_goal_complete INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column mjk_total_calories_goal INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column mjk_intake_calories_goal INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column static_cal_source INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column extension TEXT");
            }
        };
        q = migration16;
        Migration migration17 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_17_18$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBDeviceInfo add column vaid TEXT");
                db.execSQL("alter table DBUserBoundDevice add column vaid TEXT");
                db.execSQL("alter table DBSportDataStat add column sedentary_total_duration INTEGER NOT NULL default 0");
                String strCreatePhysiqueMeasureDetailTableSQL = DBPhysiqueMeasureDetail.createPhysiqueMeasureDetailTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreatePhysiqueMeasureDetailTableSQL, "createPhysiqueMeasureDetailTableSQL(...)");
                db.execSQL(strCreatePhysiqueMeasureDetailTableSQL);
                String strCreatePhysiqueMeasureAllTableSQL = DBPhysiqueMeasureAll.createPhysiqueMeasureAllTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreatePhysiqueMeasureAllTableSQL, "createPhysiqueMeasureAllTableSQL(...)");
                db.execSQL(strCreatePhysiqueMeasureAllTableSQL);
                String strCreateRelaxTableSQL = DBRelax.createRelaxTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateRelaxTableSQL, "createRelaxTableSQL(...)");
                db.execSQL(strCreateRelaxTableSQL);
                String strCreateRelaxStatTableSQL = DBRelaxStat.createRelaxStatTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateRelaxStatTableSQL, "createRelaxStatTableSQL(...)");
                db.execSQL(strCreateRelaxStatTableSQL);
                String strCreateHrvTableSQL = DBHrvData.createHrvTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateHrvTableSQL, "createHrvTableSQL(...)");
                db.execSQL(strCreateHrvTableSQL);
                String strCreateOsaResultTableSQL = DBOsaResult.createOsaResultTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateOsaResultTableSQL, "createOsaResultTableSQL(...)");
                db.execSQL(strCreateOsaResultTableSQL);
                String strCreateSnoreDbBuffTableSQL = DBSnoreDbBuff.createSnoreDbBuffTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateSnoreDbBuffTableSQL, "createSnoreDbBuffTableSQL(...)");
                db.execSQL(strCreateSnoreDbBuffTableSQL);
                String strCreateSnoreResultTableSQL = DBSnoreResult.createSnoreResultTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateSnoreResultTableSQL, "createSnoreResultTableSQL(...)");
                db.execSQL(strCreateSnoreResultTableSQL);
                String strCreateTypicalFragmentTableSQL = DBTypicalFragment.createTypicalFragmentTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateTypicalFragmentTableSQL, "createTypicalFragmentTableSQL(...)");
                db.execSQL(strCreateTypicalFragmentTableSQL);
                String strCreateSnoreDbFileInfoTableSQL = DBSnoreDbFileInfo.createSnoreDbFileInfoTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateSnoreDbFileInfoTableSQL, "createSnoreDbFileInfoTableSQL(...)");
                db.execSQL(strCreateSnoreDbFileInfoTableSQL);
                String strCreateAtrialFibrilTableSQL = DBAtrialFibrilDetail.createAtrialFibrilTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateAtrialFibrilTableSQL, "createAtrialFibrilTableSQL(...)");
                db.execSQL(strCreateAtrialFibrilTableSQL);
                String strCreateAtrialFibrilWarnTableSQL = DBAtrialFibrilWarn.createAtrialFibrilWarnTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateAtrialFibrilWarnTableSQL, "createAtrialFibrilWarnTableSQL(...)");
                db.execSQL(strCreateAtrialFibrilWarnTableSQL);
                String strCreateTumbleRecordTableSQL = DBTumbleRecord.createTumbleRecordTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateTumbleRecordTableSQL, "createTumbleRecordTableSQL(...)");
                db.execSQL(strCreateTumbleRecordTableSQL);
                String strCreateTable = DBUserVirtualAccount.createTable();
                Intrinsics.checkNotNullExpressionValue(strCreateTable, "createTable(...)");
                db.execSQL(strCreateTable);
            }
        };
        r = migration17;
        Migration migration18 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_18_19$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBSnoreDbFileInfo add column sync_status INTEGER not null Default 0");
                db.execSQL("alter table DBSnoreDbFileInfo add column display INTEGER not null Default 0");
            }
        };
        s = migration18;
        Migration migration19 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_19_20$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                String strCreateTable = DBTrackMetadata.createTable();
                Intrinsics.checkNotNullExpressionValue(strCreateTable, "createTable(...)");
                db.execSQL(strCreateTable);
            }
        };
        t = migration19;
        Migration migration20 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_20_21$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBSleepTable add column alg_origin_state INTEGER NOT NULL default 0");
                db.execSQL("alter table DBTrackMetadata add column run_extra TEXT");
                db.execSQL("alter table DBTrackMetadata add column extension TEXT");
            }
        };
        u = migration20;
        Migration migration21 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_21_22$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBUserPreference add column module TEXT");
                String strCreateRecoveryHeartRateTable = DBRecoveryHeartRate.createRecoveryHeartRateTable();
                Intrinsics.checkNotNullExpressionValue(strCreateRecoveryHeartRateTable, "createRecoveryHeartRateTable(...)");
                db.execSQL(strCreateRecoveryHeartRateTable);
                String strCreateDisturbSleepTable = DBDisturbSleep.createDisturbSleepTable();
                Intrinsics.checkNotNullExpressionValue(strCreateDisturbSleepTable, "createDisturbSleepTable(...)");
                db.execSQL(strCreateDisturbSleepTable);
            }
        };
        v = migration21;
        Migration migration22 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_22_23$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBDisturbSleep add column app_name TEXT");
            }
        };
        w = migration22;
        Migration migration23 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_23_24$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBHeartRate add column device_type INTEGER");
                db.execSQL("alter table DBOsaResult add column record_time_interval TEXT");
                db.execSQL("alter table DBSleepDataStatTable add column sleep_score INTEGER");
                db.execSQL("alter table DBSleepDataStatTable add column checked_sleep_score INTEGER");
                db.execSQL("alter table DBECGRecord add column ppg_data TEXT");
                db.execSQL("alter table DBECGRecord add column aac_data TEXT");
                db.execSQL("alter table DBECGRecord add column ecg_start_timestamp INTEGER not null default 0");
                db.execSQL("alter table DBECGRecord add column aac_start_timestamp INTEGER not null default 0");
                db.execSQL("alter table DBECGRecord add column device_version INTEGER not null Default 0");
                db.execSQL("alter table DBECGRecord add column ecg_result_id TEXT");
                db.execSQL("alter table DBECGRecord add column ecg_app_version TEXT");
                db.execSQL("alter table DBECGRecord add column app_version TEXT");
                db.execSQL("alter table DBECGRecord add column user_info TEXT");
                db.execSQL("alter table DBECGRecord add column symptoms TEXT");
                db.execSQL("alter table DBECGRecord add column ecg_result_name TEXT");
                db.execSQL("alter table DBOsaResult add column osa_feature TEXT");
                db.execSQL("alter table DBTypicalFragment add column snore_num INTEGER NOT NULL default 0");
                db.execSQL("alter table DBTypicalFragment add column snore_max_db REAL");
                db.execSQL("alter table DBTypicalFragment add column snore_min_db REAL");
                String strCreateSensorOsaTable = DBSensorOsa.createSensorOsaTable();
                Intrinsics.checkNotNullExpressionValue(strCreateSensorOsaTable, "createSensorOsaTable(...)");
                db.execSQL(strCreateSensorOsaTable);
                String strCreateSnoreEnvNoiseTable = DBSnoreEnvNoise.createSnoreEnvNoiseTable();
                Intrinsics.checkNotNullExpressionValue(strCreateSnoreEnvNoiseTable, "createSnoreEnvNoiseTable(...)");
                db.execSQL(strCreateSnoreEnvNoiseTable);
                String strCreateSnoreFeatureTable = DBSnoreFeature.createSnoreFeatureTable();
                Intrinsics.checkNotNullExpressionValue(strCreateSnoreFeatureTable, "createSnoreFeatureTable(...)");
                db.execSQL(strCreateSnoreFeatureTable);
                String strCreateBreathRateTable = DBBreathRate.createBreathRateTable();
                Intrinsics.checkNotNullExpressionValue(strCreateBreathRateTable, "createBreathRateTable(...)");
                db.execSQL(strCreateBreathRateTable);
                String strCreateSleepIndexTable = DBSleepIndex.createSleepIndexTable();
                Intrinsics.checkNotNullExpressionValue(strCreateSleepIndexTable, "createSleepIndexTable(...)");
                db.execSQL(strCreateSleepIndexTable);
                String strCreateSpo2WarningTable = DBSpo2Warning.createSpo2WarningTable();
                Intrinsics.checkNotNullExpressionValue(strCreateSpo2WarningTable, "createSpo2WarningTable(...)");
                db.execSQL(strCreateSpo2WarningTable);
                db.execSQL("alter table DBUserBoundDevice add column guid TEXT");
                db.execSQL("alter table DBDeviceInfo add column guid TEXT");
                db.execSQL("alter table DBStressTable add column sdnn INTEGER");
                db.execSQL("alter table DBStressTable add column rmssd INTEGER");
                db.execSQL("alter table DBOsaResult add column snore_ratio INTEGER NOT NULL default 0");
                String strCreateDisturbSleepStatTable = DBDisturbSleepStat.createDisturbSleepStatTable();
                Intrinsics.checkNotNullExpressionValue(strCreateDisturbSleepStatTable, "createDisturbSleepStatTable(...)");
                db.execSQL(strCreateDisturbSleepStatTable);
            }
        };
        x = migration23;
        Migration migration24 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_24_25$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL(DBCervicalSpine.Companion.createTable());
                db.execSQL(DBCervicalSpineAction.Companion.createTable());
            }
        };
        y = migration24;
        Migration migration25 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_25_26$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                DBSleepDataStat.changePrimaryKey(db);
                db.execSQL("alter table DBSleepTable add column device_type INTEGER");
                db.execSQL("alter table DBECGRecord add column ecg_id TEXT");
                db.execSQL(DBAssessmentRecord.CREATOR.createTable());
                String strCreateSpaceInfoTableSQL = DBSpaceInfo.createSpaceInfoTableSQL();
                Intrinsics.checkNotNullExpressionValue(strCreateSpaceInfoTableSQL, "createSpaceInfoTableSQL(...)");
                db.execSQL(strCreateSpaceInfoTableSQL);
                db.execSQL("alter table DBHeartRateDataStatTable add column walk_avg_hr INTEGER NOT NULL default 0");
                db.execSQL("alter table DBHeartRateDataStatTable add column sleep_base_hr INTEGER NOT NULL default 0");
                db.execSQL(DBSleepDayStat.Companion.createTable());
                db.execSQL(DBSleepMainData.Companion.createTable());
                db.execSQL(DBSleepDayFrgData.Companion.createTable());
                db.execSQL(DBSleepPiece.Companion.createTable());
                db.execSQL("alter table DBAtrialFibrilWarn add column warn_flag INTEGER NOT NULL default 0");
                db.execSQL("alter table DBBloodPressureStat add column avg_systolic INTEGER NOT NULL default 0");
                db.execSQL("alter table DBBloodPressureStat add column avg_diastolic INTEGER NOT NULL default 0");
                db.execSQL("alter table DBBloodPressureStat add column high_normal_times INTEGER NOT NULL default 0");
                db.execSQL("alter table DBBloodPressureStat add column mild_hypertension_times INTEGER NOT NULL default 0");
                db.execSQL("alter table DBBloodPressureStat add column moderate_hypertension_times INTEGER NOT NULL default 0");
                db.execSQL("alter table DBBloodPressureStat add column severe_hypertension_times INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column current_day_workout_goal INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column workout_goal_complete INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column current_day_move_about_times_goal INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column move_about_times_goal_complete INTEGER NOT NULL default 0");
                db.execSQL("alter table DBUserInfo add column age INTEGER NOT NULL default 0");
                db.execSQL(DBSportMetadata.Companion.createTable());
                db.execSQL(DBBloodSugar.Companion.createTable());
                db.execSQL(DBBloodSugarStat.Companion.createTable());
                db.execSQL(DBBloodSugarWarning.Companion.createTable());
                db.execSQL(DBMenstrualCycle.Companion.createTable());
                db.execSQL(DBMenstrualCycleSymptom.Companion.createTable());
                db.execSQL(DBWristTemperature.Companion.createTable());
                db.execSQL(DBWristTemperatureStat.Companion.createTable());
            }
        };
        z = migration25;
        Migration migration26 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_26_27$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBAssessmentRecord add column user_body_info TEXT");
                db.execSQL("alter table DBAssessmentRecord add column wrist_temperature_info TEXT");
                db.execSQL("alter table DBAssessmentRecord add column single_sleep_info TEXT");
                db.execSQL("alter table DBAssessmentRecord add column single_osa_info TEXT");
                db.execSQL("alter table DBAssessmentRecord add column sleep_cross_analysis TEXT");
                db.execSQL("alter table DBAssessmentRecord add column temp_cross_analysis TEXT");
                db.execSQL("alter table DBAssessmentRecord add column snore_analysis TEXT");
                db.execSQL("alter table DBAssessmentRecord add column score_analysis TEXT");
                db.execSQL("alter table DBECGRecord add column max_heart_rate INTEGER NOT NULL default 0");
            }
        };
        A = migration26;
        Migration migration27 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_27_28$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL(DBDataCollection.Companion.createTable());
                db.execSQL("alter table DBOsaResult add column ahi REAL");
                db.execSQL("alter table DBOsaResult add column from_type INTEGER NOT NULL default 0");
                db.execSQL("alter table DBOsaResult add column silenced_ratio INTEGER NOT NULL default 0");
                db.execSQL("alter table DBOsaResult add column silenced_time INTEGER NOT NULL default 0");
                db.execSQL(DBSnoreOsaModel.Companion.createTable());
                db.execSQL(DBSnoreOsaSummarize.Companion.createTable());
                db.execSQL("alter table DBSnoreOsaSummarize add column silenced_ratio INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSnoreOsaSummarize add column silenced_time INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSnoreOsaSummarize add column audio_states INTEGER NOT NULL default 0");
                db.execSQL(DBSedentary.Companion.createTable());
                db.execSQL("alter table DBOneTimeSport add column app_source INTEGER NOT NULL default 0");
                db.execSQL(DBSleepRRInterval.Companion.createTable());
                db.execSQL("alter table DBHeartRate add column reliability INTEGER");
                db.execSQL("alter table DBSportDataDetail add column amount_of_exercise INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataDetail add column sedentary_state INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSportDataStat add column total_amount_of_exercise INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSleepIndex add column has_heart_rate_warning INTEGER NOT NULL default 0");
                db.execSQL("alter table DBSleepIndex add column heart_rate_warning_label TEXT");
                db.execSQL("alter table DBSleepIndex add column sleep_bed_time_data TEXT");
                db.execSQL("alter table DBSleepIndex add column basal_hrv INTEGER");
                db.execSQL("alter table DBSleepIndex add column hrv_reasonable_range_low INTEGER");
                db.execSQL("alter table DBSleepIndex add column hrv_reasonable_range_high INTEGER");
                db.execSQL("alter table DBSleepIndex add column min_hrv INTEGER");
                db.execSQL("alter table DBSleepIndex add column max_hrv INTEGER");
                db.execSQL("alter table DBSleepIndex add column basal_breathe INTEGER");
                db.execSQL("alter table DBSleepIndex add column breathe_reasonable_range_low INTEGER");
                db.execSQL("alter table DBSleepIndex add column breathe_reasonable_range_high INTEGER");
                db.execSQL("alter table DBSleepIndex add column heart_rate_reasonable_range_low INTEGER");
                db.execSQL("alter table DBSleepIndex add column heart_rate_reasonable_range_high INTEGER");
                db.execSQL("alter table DBSleepIndex add column sleep_recovery_rate INTEGER");
                db.execSQL("alter table DBSleepIndex add column sleep_recovery_diff_value INTEGER");
                db.execSQL(DBSleepAdvice.Companion.createTable());
                db.execSQL(DBSleepHeartRateStat.Companion.createTable());
                db.execSQL(DBBreathRateStat.Companion.createTable());
                db.execSQL(DBHeartRateWarningBehavior.Companion.createTable());
                db.execSQL(DBPhysicalMentalStatus.Companion.createTable());
                db.execSQL(DBPhysicalMentalStat.Companion.createTable());
            }
        };
        B = migration27;
        Migration migration28 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_28_29$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBUserInfo add column bloodPressureType INTEGER NOT NULL default 0");
                db.execSQL("alter table DBAssessmentRecord add column cardio_history_info TEXT");
                db.execSQL("alter table DBAssessmentRecord add column vascular_age_info TEXT");
                db.execSQL("alter table DBAssessmentRecord add column blood_pressure_info TEXT");
                db.execSQL("alter table DBAssessmentRecord add column body_recovery_info TEXT");
                db.execSQL("alter table DBAssessmentRecord add column hrv_info TEXT");
                db.execSQL(DBPhysicalMentalAchievement.Companion.createTable());
            }
        };
        C = migration28;
        Migration migration29 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_29_30$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBPhysicalMentalStat add column min_stress_timestamp INTEGER NOT NULL default 0");
                db.execSQL("alter table DBPhysicalMentalStat add column max_stress_timestamp INTEGER NOT NULL default 0");
            }
        };
        D = migration29;
        Migration migration30 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_30_31$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBRelax add column physical_mental INTEGER");
                db.execSQL("alter table DBRelax add column physical_mental_state INTEGER");
            }
        };
        E = migration30;
        Migration migration31 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_31_32$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("alter table DBECGRecord add column source INTEGER");
            }
        };
        F = migration31;
        Migration migration32 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_32_66$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                Cursor cursorQuery = db.query("select * from sqlite_master where type = 'table' and name = 'DBBloodPressure' and sql like '%collect_exception_type%'");
                try {
                    if (!cursorQuery.moveToFirst()) {
                        db.execSQL("alter table DBBloodPressure add column collect_exception_type INTEGER NOT NULL default 0");
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorQuery, null);
                    db.execSQL("alter table DBUserBoundDevice add column eid TEXT");
                    db.execSQL("alter table DBOneTimeSport add column included_rhr INTEGER NOT NULL default 0");
                    db.execSQL(DBHealthArchiveFile.Companion.createTable());
                    db.execSQL(DBHealthArchiveRecord.Companion.createTable());
                    DBHealthIndicatorDetail.Companion companion = DBHealthIndicatorDetail.Companion;
                    db.execSQL(companion.createTable());
                    db.execSQL(companion.createIndexSsoidDocId());
                    db.execSQL(companion.createIndexDocId());
                    DBHealthIndicatorStat.Companion companion2 = DBHealthIndicatorStat.Companion;
                    db.execSQL(companion2.createTable());
                    db.execSQL(DBHealthIndicatorFocus.Companion.createTable());
                    db.execSQL(DBHealthDiseaseRisk.Companion.createTable());
                    db.execSQL(DBHealthReviewPlan.Companion.createTable());
                    companion2.changePrimaryKey(db);
                    db.execSQL("alter table DBHealthIndicatorDetail add column explain TEXT");
                    db.execSQL("alter table DBHealthIndicatorStat add column explain TEXT");
                    db.execSQL("alter table DBHealthIndicatorStat add column data_update_time INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBHealthArchiveRecord add column archive_type INTEGER NOT NULL default -1");
                    db.execSQL("alter table DBHealthIndicatorStat add column trend_tag TEXT NOT NULL default ''");
                    db.execSQL("alter table DBHealthArchiveRecord add column original_title TEXT");
                    db.execSQL("alter table DBHealthArchiveRecord add column simplify_title TEXT");
                    DBOsaResult.changePrimaryKey(db);
                    db.execSQL(DBExerciseLoad.Companion.createTable());
                    db.execSQL(DBExerciseIntensity.Companion.createTable());
                    db.execSQL("alter table DBExerciseIntensity add column sport_mode INTEGER");
                    db.execSQL("alter table DBExerciseIntensity add column raw_exercise_intensity INTEGER");
                    db.execSQL("alter table DBExerciseIntensity add column algo_exercise_load INTEGER");
                    db.execSQL("alter table DBExerciseIntensity add column algo_result INTEGER");
                    db.execSQL("alter table DBExerciseIntensity add column flash_id INTEGER");
                    db.execSQL("alter table DBExerciseIntensity add column modify_source INTEGER");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column stats_version INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column should_skip_today INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column today_skip_reason INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column sunshine INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column sunshine_goal INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column regular_bed_time INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column regular_bed_time_goal INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column exercise INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column exercise_goal INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column calorie INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column calorie_goal INTEGER NOT NULL default 0");
                    db.execSQL("alter table DBPhysicalMentalAchievement add column target_item_display TEXT NOT NULL default ''");
                    DBOvulation.Companion companion3 = DBOvulation.Companion;
                    db.execSQL(companion3.createTable());
                    companion3.changePrimaryKey(db);
                    db.execSQL(DBSunshineDetail.Companion.createTable());
                    db.execSQL(DBSunshineStat.Companion.createTable());
                    db.execSQL(DBVitamin.Companion.createTable());
                    db.execSQL(DBWeightGoal.Companion.createTable());
                    db.execSQL(DBThirdSportImportRecord.Companion.createTable());
                } finally {
                }
            }
        };
        G = migration32;
        Migration migration33 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_66_67$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL(DBStrengthTrainingAction.Companion.createTable());
                db.execSQL("ALTER TABLE DBTrackMetadata ADD COLUMN strength_training_extra TEXT");
                db.execSQL("ALTER TABLE DBSportDataStat ADD COLUMN total_fragmented_workout_count INTEGER");
            }
        };
        H = migration33;
        Migration migration34 = new Migration() { // from class: com.heytap.databaseengineservice.db.util.DatabaseMigration$Companion$MIGRATION_67_68$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL(DBMetricData.Companion.createTable());
            }
        };
        I = migration34;
        J = new Migration[]{migration, migration2, migration3, migration4, migration5, migration6, migration7, migration8, migration9, migration10, migration11, migration12, migration13, migration14, migration15, migration16, migration17, migration18, migration19, migration20, migration21, migration22, migration23, migration24, migration25, migration26, migration27, migration28, migration29, migration30, migration31, migration32, migration33, migration34};
    }
}
