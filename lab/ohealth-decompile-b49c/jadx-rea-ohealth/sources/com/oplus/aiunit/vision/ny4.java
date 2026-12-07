package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.database.Cursor;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpine;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpineAction;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseLoad;
import com.heytap.databaseengineservice.db.table.gymstrengthtraining.DBStrengthTrainingAction;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycle;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycleSymptom;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus;
import com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineDetail;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import com.heytap.databaseengineservice.db.table.sunshine.DBVitamin;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperature;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ny4;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ny4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final List<String> b = CollectionsKt.listOf((Object[]) new String[]{"DBSportDataDetail", DBSportDataStat.TABLE_NAME, DBTableConstants.DBHeartRateTable.TABLE_NAME, DBTableConstants.DBHeartRateDataStatTable.TABLE_NAME, DBTableConstants.DBHeartRateWarningTable.TABLE_NAME, DBTableConstants.DBSleepTable.TABLE_NAME, DBTableConstants.DBSleepDataStatTable.TABLE_NAME, DBTableConstants.BreathRateTable.TABLE_NAME, DBTableConstants.SleepIndexTable.TABLE_NAME, DBTableConstants.DisturbSleep.TABLE_NAME, DBTableConstants.DisturbSleep.STAT_TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_MAIN_TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_FRG_TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_PIECE_TABLE_NAME, "DBOsaResult", "DBSnoreResult", "DBTypicalFragment", "DBSnoreDbBuff", DBTableConstants.SnoreEnvNoiseTable.TABLE_NAME, DBTableConstants.SnoreFeatureTable.TABLE_NAME, "DBSnoreDbFileInfo", DBTableConstants.DBHrvTable.TABLE_NAME, DBTableConstants.SensorOsaTable.TABLE_NAME, DBTableConstants.DBStressTable.TABLE_NAME, DBTableConstants.DBStressDataStatTable.TABLE_NAME, DBTableConstants.DBBloodOxygenSaturationTable.TABLE_NAME, DBTableConstants.DBBloodOxygenSaturationDataStatTable.TABLE_NAME, DBTableConstants.Spo2WarningTable.TABLE_NAME, DBTableConstants.DBHealthOriginDataTable.TABLE_NAME, DBTableConstants.DBRelaxTable.TABLE_NAME, DBTableConstants.DBRelaxStatTable.TABLE_NAME, DBOneTimeSport.TABLE_NAME, DBOneTimeSportStat.TABLE_NAME, "DBTrackMetadata", DBSportMetadata.TABLE_NAME, DBTableConstants.RecoveryHeartRate.TABLE_NAME, DBCervicalSpine.TABLE_NAME, DBCervicalSpineAction.TABLE_NAME, DBPhysicalMentalStatus.TABLE_NAME, DBPhysicalMentalStat.TABLE_NAME, DBPhysicalMentalAchievement.TABLE_NAME, DBTableConstants.ECGRecordTable.TABLE_NAME, DBAssessmentRecord.TABLE_NAME, DBWristTemperature.TABLE_NAME, DBWristTemperatureStat.TABLE_NAME, DBMenstrualCycle.TABLE_NAME, DBMenstrualCycleSymptom.TABLE_NAME, DBExerciseIntensity.TABLE_NAME, DBExerciseLoad.TABLE_NAME, DBSunshineDetail.TABLE_NAME, DBSunshineStat.TABLE_NAME, DBVitamin.TABLE_NAME, DBStrengthTrainingAction.TABLE_NAME});

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\bC\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0015R\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0015R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u0015R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u0015R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u0015R\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u0015R\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u0015R\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u0015R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u0015R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u0015R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010\u0015R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u0015R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u0015R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010\u0015R\u0014\u0010/\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010\u0015R\u0014\u00100\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010\u0015R\u0014\u00101\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010\u0015R\u0014\u00102\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010\u0015R\u0014\u00103\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010\u0015R\u0014\u00104\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010\u0015R\u0014\u00105\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010\u0015R\u0014\u00106\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010\u0015R\u0014\u00107\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u0010\u0015R\u0014\u00108\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u0010\u0015R\u0014\u00109\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010\u0015R\u0014\u0010:\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010\u0015R\u0014\u0010;\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u0010\u0015R\u0014\u0010<\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010\u0015R\u0014\u0010=\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u0010\u0015R\u0014\u0010>\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u0010\u0015R\u0014\u0010?\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010\u0015R\u0014\u0010@\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010\u0015R\u0014\u0010A\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010\u0015R\u0014\u0010B\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010\u0015R\u0014\u0010C\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010\u0015R\u0014\u0010D\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bD\u0010\u0015R\u0014\u0010E\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010\u0015R\u0014\u0010F\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u0010\u0015R\u0014\u0010G\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010\u0015R\u0014\u0010H\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bH\u0010\u0015R\u0014\u0010I\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010\u0015R\u0014\u0010J\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010\u0015R\u0014\u0010K\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010\u0015R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006N"}, d2 = {"Lcom/oplus/aiunit/vision/ny4$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "ssoid", "", "d", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/db/AppDatabase;)Ljava/util/List;", "tableName", "b", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/databaseengineservice/db/AppDatabase;)V", "noAccountSsoid", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/databaseengineservice/db/AppDatabase;)V", "TAG", "Ljava/lang/String;", "DB_SPORT_DATA_DETAIL", "DB_SPORT_DATA_STAT", "DB_HEART_RATE", "DB_HEART_RATE_STAT", "DB_HEART_RATE_WARNING", "DB_SLEEP", "DB_SLEEP_STAT", "DB_BREATH_RATE", "DB_SLEEP_INDEX", "DB_DISTURB_SLEEP", "DB_DISTURB_SLEEP_STAT", "DB_SLEEP_DAY_STAT", "DB_SLEEP_MAIN_DATA", "DB_SLEEP_FRG_DATA", "DB_SLEEP_PIECE", "DB_OSA_RESULT", "DB_SNORE_RESULT", "DB_TYPICAL_FRAGMENT", "DB_SNORE_DB_BUFF", "DB_SNORE_ENV_NOISE", "DB_SNORE_FEATURE", "DB_SNORE_DB_FILE_INFO", "DB_HRV", "DB_SENSOR_OSA", "DB_STRESS", "DB_STRESS_DATA_STAT", "DB_SPO2", "DB_SPO2_DATA_STAT", "DB_SPO2_WARNING", "DB_HEALTH_ORIGIN_DATA", "DB_RELAX", "DB_RELAX_STAT", "DB_ONE_TIME_SPORT", "DB_ONE_TIME_SPORT_STAT", "DB_TRACK_METADATA", "DB_SPORT_METADATA", "DB_RECOVERY_HEART_RATE", "DB_CERVICAL_SPINE", "DB_CERVICAL_SPINE_ACTION", "DB_PHYSICAL_MENTAL", "DB_PHYSICAL_MENTAL_STAT", "DB_PHYSICAL_MENTAL_ACHIEVEMENT", "DB_ECG_RECORD", "DB_ASSESSMENT_RECORD", "DB_WRIST_TEMPERATURE", "DB_WRIST_TEMPERATURE_STAT", "DB_MENSTRUAL_CYCLE", "DB_MENSTRUAL_CYCLE_SYMPTOM", "DB_EXERCISE_INTENSITY", "DB_EXERCISE_LOAD", "DB_SUNSHINE_DETAIL", "DB_SUNSHINE_STAT", "DB_VITAMIN", "DB_STRENGTH_TRAINING_ACTION", "TABLE_NEED_MIGRATE", "Ljava/util/List;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDataMigrateUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataMigrateUtil.kt\ncom/heytap/databaseengineservice/store/migration/DataMigrateUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,390:1\n1869#2,2:391\n*S KotlinDebug\n*F\n+ 1 DataMigrateUtil.kt\ncom/heytap/databaseengineservice/store/migration/DataMigrateUtil$Companion\n*L\n183#1:391,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.ny4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @SuppressLint({"Range"})
        public final List<String> a(AppDatabase mDB) {
            ArrayList arrayList = new ArrayList();
            try {
                Cursor cursorQuery = mDB.getOpenHelper().getReadableDatabase().query("select tbl_name from sqlite_master where type = 'table'");
                try {
                    Cursor cursor = cursorQuery;
                    if (cursor.moveToFirst()) {
                        do {
                            String string = cursor.getString(cursor.getColumnIndex("tbl_name"));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            if (ny4.b.contains(string)) {
                                arrayList.add(string);
                            }
                        } while (cursor.moveToNext());
                    }
                    cursor.close();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorQuery, null);
                    return arrayList;
                } finally {
                }
            } catch (Exception e) {
                wm4.b("DataMigrateUtil", "getAllTableNames e:" + e.getMessage());
                return arrayList;
            }
        }

        @JvmStatic
        public final void b(String ssoid, String tableName, AppDatabase mDB) {
            String strA = qm.a.a();
            wm4.c("DataMigrateUtil", "tableName:" + tableName);
            if (!Intrinsics.areEqual(ssoid, "000000000")) {
                c("000000000", ssoid, tableName, mDB);
            }
            c(strA, ssoid, tableName, mDB);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        public final void c(String noAccountSsoid, String ssoid, String tableName, AppDatabase mDB) {
            switch (tableName.hashCode()) {
                case -2105890638:
                    if (tableName.equals(DBTableConstants.DBRelaxTable.TABLE_NAME)) {
                        q9c.INSTANCE.b(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -1938214930:
                    if (tableName.equals(DBSunshineDetail.TABLE_NAME)) {
                        w9c.INSTANCE.a(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -1908360772:
                    if (tableName.equals("DBTrackMetadata")) {
                        t9c.INSTANCE.b(mDB, noAccountSsoid);
                        return;
                    }
                    break;
                case -1880934756:
                    if (tableName.equals("DBOsaResult")) {
                        o9c.INSTANCE.f(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -1865867706:
                    if (tableName.equals("DBSnoreResult")) {
                        o9c.INSTANCE.b(mDB, noAccountSsoid);
                        return;
                    }
                    break;
                case -1774301870:
                    if (tableName.equals(DBPhysicalMentalStat.TABLE_NAME)) {
                        p9c.INSTANCE.c(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -1687134281:
                    if (tableName.equals(DBWristTemperatureStat.TABLE_NAME)) {
                        x9c.INSTANCE.b(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -1503782430:
                    if (tableName.equals("DBTypicalFragment")) {
                        o9c.INSTANCE.c(mDB, noAccountSsoid);
                        return;
                    }
                    break;
                case -1454361708:
                    if (tableName.equals(DBVitamin.TABLE_NAME)) {
                        w9c.INSTANCE.c(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -1386140730:
                    if (tableName.equals(DBTableConstants.DBSleepDataStatTable.DAY_MAIN_TABLE_NAME)) {
                        r9c.INSTANCE.b(mDB, noAccountSsoid);
                        return;
                    }
                    break;
                case -1330089857:
                    if (tableName.equals(DBOneTimeSport.TABLE_NAME)) {
                        t9c.INSTANCE.e(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -1322594016:
                    if (tableName.equals(DBTableConstants.DBHrvTable.TABLE_NAME)) {
                        o9c.INSTANCE.e(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -1317888852:
                    if (tableName.equals(DBTableConstants.DBSleepDataStatTable.DAY_FRG_TABLE_NAME)) {
                        r9c.INSTANCE.a(mDB, noAccountSsoid);
                        return;
                    }
                    break;
                case -1261019448:
                    if (tableName.equals(DBTableConstants.DBHeartRateDataStatTable.TABLE_NAME)) {
                        m9c.INSTANCE.b(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -1228473506:
                    if (tableName.equals(DBTableConstants.Spo2WarningTable.TABLE_NAME)) {
                        s9c.INSTANCE.d(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -1056522028:
                    if (tableName.equals(DBSportDataStat.TABLE_NAME)) {
                        g9c.INSTANCE.b(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -970615949:
                    if (tableName.equals(DBOneTimeSportStat.TABLE_NAME)) {
                        t9c.INSTANCE.f(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -952164241:
                    if (tableName.equals(DBStrengthTrainingAction.TABLE_NAME)) {
                        t9c.INSTANCE.h(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -858286247:
                    if (tableName.equals(DBTableConstants.SleepIndexTable.TABLE_NAME)) {
                        r9c.INSTANCE.k(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -851969675:
                    if (tableName.equals(DBTableConstants.DBSleepDataStatTable.DAY_PIECE_TABLE_NAME)) {
                        r9c.INSTANCE.c(mDB, noAccountSsoid);
                        return;
                    }
                    break;
                case -848516523:
                    if (tableName.equals(DBTableConstants.DBSleepTable.TABLE_NAME)) {
                        r9c.INSTANCE.i(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -706949474:
                    if (tableName.equals(DBTableConstants.DBStressDataStatTable.TABLE_NAME)) {
                        v9c.INSTANCE.b(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -675235625:
                    if (tableName.equals(DBTableConstants.DBSleepDataStatTable.DAY_TABLE_NAME)) {
                        r9c.INSTANCE.j(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -670901103:
                    if (tableName.equals("DBSnoreDbFileInfo")) {
                        o9c.INSTANCE.h(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -640925481:
                    if (tableName.equals(DBTableConstants.DBSleepDataStatTable.TABLE_NAME)) {
                        r9c.INSTANCE.l(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -590418148:
                    if (tableName.equals(DBTableConstants.DBStressTable.TABLE_NAME)) {
                        v9c.INSTANCE.a(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -489865718:
                    if (tableName.equals(DBMenstrualCycleSymptom.TABLE_NAME)) {
                        n9c.INSTANCE.b(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -342550948:
                    if (tableName.equals(DBTableConstants.ECGRecordTable.TABLE_NAME)) {
                        h9c.INSTANCE.a(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case -19236314:
                    if (tableName.equals(DBTableConstants.DBRelaxStatTable.TABLE_NAME)) {
                        q9c.INSTANCE.a(mDB, noAccountSsoid);
                        return;
                    }
                    break;
                case -2076816:
                    if (tableName.equals(DBPhysicalMentalStatus.TABLE_NAME)) {
                        p9c.INSTANCE.b(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 185787240:
                    if (tableName.equals(DBTableConstants.DBHeartRateTable.TABLE_NAME)) {
                        m9c.INSTANCE.a(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 210889197:
                    if (tableName.equals(DBTableConstants.SnoreFeatureTable.TABLE_NAME)) {
                        o9c.INSTANCE.j(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 248466525:
                    if (tableName.equals(DBExerciseIntensity.TABLE_NAME)) {
                        t9c.INSTANCE.c(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 340130131:
                    if (tableName.equals(DBTableConstants.RecoveryHeartRate.TABLE_NAME)) {
                        t9c.INSTANCE.g(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 356531248:
                    if (tableName.equals(DBCervicalSpineAction.TABLE_NAME)) {
                        e9c.INSTANCE.b(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 456218117:
                    if (tableName.equals(DBTableConstants.SensorOsaTable.TABLE_NAME)) {
                        o9c.INSTANCE.g(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 458636298:
                    if (tableName.equals(DBTableConstants.DBHealthOriginDataTable.TABLE_NAME)) {
                        s9c.INSTANCE.a(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 463317526:
                    if (tableName.equals(DBTableConstants.SnoreEnvNoiseTable.TABLE_NAME)) {
                        o9c.INSTANCE.i(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 483528305:
                    if (tableName.equals(DBPhysicalMentalAchievement.TABLE_NAME)) {
                        p9c.INSTANCE.a(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 522082090:
                    if (tableName.equals(DBTableConstants.DisturbSleep.STAT_TABLE_NAME)) {
                        r9c.INSTANCE.h(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 632408526:
                    if (tableName.equals(DBTableConstants.DBBloodOxygenSaturationTable.TABLE_NAME)) {
                        s9c.INSTANCE.b(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 975022006:
                    if (tableName.equals(DBTableConstants.DisturbSleep.TABLE_NAME)) {
                        r9c.INSTANCE.g(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 989642074:
                    if (tableName.equals(DBCervicalSpine.TABLE_NAME)) {
                        e9c.INSTANCE.a(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 999405285:
                    if (tableName.equals(DBSportMetadata.TABLE_NAME)) {
                        t9c.INSTANCE.a(mDB, noAccountSsoid);
                        return;
                    }
                    break;
                case 1023837777:
                    if (tableName.equals(DBAssessmentRecord.TABLE_NAME)) {
                        d9c.INSTANCE.a(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 1093680916:
                    if (tableName.equals(DBTableConstants.DBHeartRateWarningTable.TABLE_NAME)) {
                        m9c.INSTANCE.c(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 1097883953:
                    if (tableName.equals(DBSunshineStat.TABLE_NAME)) {
                        w9c.INSTANCE.b(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 1114912894:
                    if (tableName.equals(DBTableConstants.BreathRateTable.TABLE_NAME)) {
                        r9c.INSTANCE.f(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 1222874911:
                    if (tableName.equals(DBMenstrualCycle.TABLE_NAME)) {
                        n9c.INSTANCE.a(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 1567032588:
                    if (tableName.equals(DBTableConstants.DBBloodOxygenSaturationDataStatTable.TABLE_NAME)) {
                        s9c.INSTANCE.c(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 1789730428:
                    if (tableName.equals(DBExerciseLoad.TABLE_NAME)) {
                        t9c.INSTANCE.d(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 1790705347:
                    if (tableName.equals(DBWristTemperature.TABLE_NAME)) {
                        x9c.INSTANCE.a(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
                case 2024060954:
                    if (tableName.equals("DBSnoreDbBuff")) {
                        o9c.INSTANCE.a(mDB, noAccountSsoid);
                        return;
                    }
                    break;
                case 2146841297:
                    if (tableName.equals("DBSportDataDetail")) {
                        g9c.INSTANCE.a(mDB, noAccountSsoid, ssoid);
                        return;
                    }
                    break;
            }
            wm4.c("DataMigrateUtil", "don't need migrate data from noLogin to login user!");
        }

        @JvmStatic
        public final void d(@NotNull AppDatabase mDB, @NotNull String ssoid) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            wm4.c("DataMigrateUtil", "migrate data start");
            Iterator<T> it = a(mDB).iterator();
            while (it.hasNext()) {
                ny4.INSTANCE.b(ssoid, (String) it.next(), mDB);
            }
        }

        public Companion() {
        }
    }
}
