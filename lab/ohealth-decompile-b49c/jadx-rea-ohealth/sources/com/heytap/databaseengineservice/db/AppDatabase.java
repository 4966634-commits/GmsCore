package com.heytap.databaseengineservice.db;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBAccountInfo;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.databaseengineservice.db.table.DBBreathRate;
import com.heytap.databaseengineservice.db.table.DBDeviceInfo;
import com.heytap.databaseengineservice.db.table.DBDisturbSleep;
import com.heytap.databaseengineservice.db.table.DBDisturbSleepStat;
import com.heytap.databaseengineservice.db.table.DBECGRecord;
import com.heytap.databaseengineservice.db.table.DBHealthOriginData;
import com.heytap.databaseengineservice.db.table.DBHearingHealth;
import com.heytap.databaseengineservice.db.table.DBHearingHealthStat;
import com.heytap.databaseengineservice.db.table.DBHeartRate;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import com.heytap.databaseengineservice.db.table.DBHeartRateWarning;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.db.table.DBPhysicalFitness;
import com.heytap.databaseengineservice.db.table.DBRecoveryHeartRate;
import com.heytap.databaseengineservice.db.table.DBSedentary;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import com.heytap.databaseengineservice.db.table.DBSleepRRInterval;
import com.heytap.databaseengineservice.db.table.DBSpo2Warning;
import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.heytap.databaseengineservice.db.table.DBTrackMetadata;
import com.heytap.databaseengineservice.db.table.DBTrackTemp;
import com.heytap.databaseengineservice.db.table.DBTumbleRecord;
import com.heytap.databaseengineservice.db.table.DBUserBoundDevice;
import com.heytap.databaseengineservice.db.table.DBUserGoalInfo;
import com.heytap.databaseengineservice.db.table.DBUserInfo;
import com.heytap.databaseengineservice.db.table.DBUserPreference;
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
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseLoad;
import com.heytap.databaseengineservice.db.table.fitness.DBFitCourse;
import com.heytap.databaseengineservice.db.table.fitness.DBFitPlan;
import com.heytap.databaseengineservice.db.table.fitness.DBThirdPartFitCourse;
import com.heytap.databaseengineservice.db.table.gymstrengthtraining.DBStrengthTrainingAction;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveFile;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveRecord;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthDiseaseRisk;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorFocus;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorStat;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycle;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycleSymptom;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBOvulation;
import com.heytap.databaseengineservice.db.table.metric.DBMetricData;
import com.heytap.databaseengineservice.db.table.newsleep.DBBreathRateStat;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepAdvice;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepHeartRateStat;
import com.heytap.databaseengineservice.db.table.newsleep.HeartRateWarningBehavior;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus;
import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureAll;
import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureDetail;
import com.heytap.databaseengineservice.db.table.relax.DBRelax;
import com.heytap.databaseengineservice.db.table.relax.DBRelaxStat;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayFrgData;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat;
import com.heytap.databaseengineservice.db.table.sleepdaystat.SleepMainData;
import com.heytap.databaseengineservice.db.table.sleepdaystat.SleepPiece;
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
import com.heytap.databaseengineservice.db.util.DatabaseMigration;
import com.oplus.aiunit.vision.a0e;
import com.oplus.aiunit.vision.a1i;
import com.oplus.aiunit.vision.ajj;
import com.oplus.aiunit.vision.aqd;
import com.oplus.aiunit.vision.au7;
import com.oplus.aiunit.vision.av1;
import com.oplus.aiunit.vision.b19;
import com.oplus.aiunit.vision.bq0;
import com.oplus.aiunit.vision.bw5;
import com.oplus.aiunit.vision.bxn;
import com.oplus.aiunit.vision.c1j;
import com.oplus.aiunit.vision.chl;
import com.oplus.aiunit.vision.cno;
import com.oplus.aiunit.vision.d8c;
import com.oplus.aiunit.vision.d8j;
import com.oplus.aiunit.vision.dhd;
import com.oplus.aiunit.vision.dhp;
import com.oplus.aiunit.vision.dqn;
import com.oplus.aiunit.vision.dri;
import com.oplus.aiunit.vision.em;
import com.oplus.aiunit.vision.evh;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.ex8;
import com.oplus.aiunit.vision.fol;
import com.oplus.aiunit.vision.fs8;
import com.oplus.aiunit.vision.fsg;
import com.oplus.aiunit.vision.fxb;
import com.oplus.aiunit.vision.fz8;
import com.oplus.aiunit.vision.g6o;
import com.oplus.aiunit.vision.ga9;
import com.oplus.aiunit.vision.gan;
import com.oplus.aiunit.vision.gej;
import com.oplus.aiunit.vision.gid;
import com.oplus.aiunit.vision.guj;
import com.oplus.aiunit.vision.gvb;
import com.oplus.aiunit.vision.h12;
import com.oplus.aiunit.vision.ike;
import com.oplus.aiunit.vision.ikj;
import com.oplus.aiunit.vision.ine;
import com.oplus.aiunit.vision.j0j;
import com.oplus.aiunit.vision.jng;
import com.oplus.aiunit.vision.ju1;
import com.oplus.aiunit.vision.jw1;
import com.oplus.aiunit.vision.l8j;
import com.oplus.aiunit.vision.lil;
import com.oplus.aiunit.vision.ljj;
import com.oplus.aiunit.vision.lwn;
import com.oplus.aiunit.vision.lx8;
import com.oplus.aiunit.vision.ma9;
import com.oplus.aiunit.vision.mxj;
import com.oplus.aiunit.vision.my8;
import com.oplus.aiunit.vision.n57;
import com.oplus.aiunit.vision.nu7;
import com.oplus.aiunit.vision.o23;
import com.oplus.aiunit.vision.o89;
import com.oplus.aiunit.vision.oi9;
import com.oplus.aiunit.vision.ooj;
import com.oplus.aiunit.vision.os1;
import com.oplus.aiunit.vision.p09;
import com.oplus.aiunit.vision.p37;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.pek;
import com.oplus.aiunit.vision.plj;
import com.oplus.aiunit.vision.pq0;
import com.oplus.aiunit.vision.prn;
import com.oplus.aiunit.vision.pv1;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.r02;
import com.oplus.aiunit.vision.rpj;
import com.oplus.aiunit.vision.s1j;
import com.oplus.aiunit.vision.s7o;
import com.oplus.aiunit.vision.st1;
import com.oplus.aiunit.vision.swp;
import com.oplus.aiunit.vision.twi;
import com.oplus.aiunit.vision.u5k;
import com.oplus.aiunit.vision.u5o;
import com.oplus.aiunit.vision.u6o;
import com.oplus.aiunit.vision.ulf;
import com.oplus.aiunit.vision.uvl;
import com.oplus.aiunit.vision.v9n;
import com.oplus.aiunit.vision.vr1;
import com.oplus.aiunit.vision.vw8;
import com.oplus.aiunit.vision.wke;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.wme;
import com.oplus.aiunit.vision.wr8;
import com.oplus.aiunit.vision.wul;
import com.oplus.aiunit.vision.wyp;
import com.oplus.aiunit.vision.x5j;
import com.oplus.aiunit.vision.xe7;
import com.oplus.aiunit.vision.xhp;
import com.oplus.aiunit.vision.xv8;
import com.oplus.aiunit.vision.y13;
import com.oplus.aiunit.vision.y39;
import com.oplus.aiunit.vision.y3j;
import com.oplus.aiunit.vision.y6k;
import com.oplus.aiunit.vision.ye6;
import com.oplus.aiunit.vision.yje;
import com.oplus.aiunit.vision.yle;
import com.oplus.aiunit.vision.yn0;
import com.oplus.aiunit.vision.yn6;
import com.oplus.aiunit.vision.ytg;
import com.oplus.aiunit.vision.zoj;
import java.io.File;
import java.nio.charset.StandardCharsets;
import net.zetetic.database.sqlcipher.SQLiteConnection;
import net.zetetic.database.sqlcipher.SQLiteDatabaseHook;
import net.zetetic.database.sqlcipher.SQLiteGlobal;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;

@Database(entities = {DBDeviceInfo.class, DBSportDataDetail.class, DBSportDataStat.class, DBOneTimeSport.class, DBUserInfo.class, DBAccountInfo.class, DBUserGoalInfo.class, DBUserPreference.class, DBUserBoundDevice.class, DBOneTimeSportStat.class, DBTrackTemp.class, DBHeartRate.class, DBHeartRateDataStat.class, DBSleep.class, DBSleepDataStat.class, DBFitPlan.class, DBFitCourse.class, DBECGRecord.class, DBPhysicalFitness.class, DBBloodOxygenSaturation.class, DBBloodOxygenSaturationDataStat.class, DBHealthOriginData.class, DBSpaceInfo.class, DBStress.class, DBStressDataStat.class, DBFamilyMemberInfo.class, DBWeightBodyFat.class, DBWeightGoal.class, DBHeartRateWarning.class, DBThirdPartFitCourse.class, DBBloodPressure.class, DBBloodPressureStat.class, DBHearingHealth.class, DBHearingHealthStat.class, DBPhysiqueMeasureDetail.class, DBPhysiqueMeasureAll.class, DBRelax.class, DBRelaxStat.class, DBOsaResult.class, DBSnoreDbBuff.class, DBSnoreResult.class, DBTypicalFragment.class, DBSnoreDbFileInfo.class, DBHrvData.class, DBAtrialFibrilDetail.class, DBAtrialFibrilWarn.class, DBTumbleRecord.class, DBUserVirtualAccount.class, DBTrackMetadata.class, DBDisturbSleep.class, DBRecoveryHeartRate.class, DBSensorOsa.class, DBSnoreEnvNoise.class, DBSnoreFeature.class, DBBreathRate.class, DBSleepIndex.class, DBSpo2Warning.class, DBDisturbSleepStat.class, DBAssessmentRecord.class, DBSleepDayStat.class, SleepMainData.class, DBSleepDayFrgData.class, SleepPiece.class, DBCervicalSpineAction.class, DBCervicalSpine.class, DBBloodSugar.class, DBBloodSugarStat.class, DBBloodSugarWarning.class, DBMenstrualCycle.class, DBMenstrualCycleSymptom.class, DBOvulation.class, DBWristTemperature.class, DBWristTemperatureStat.class, DBSportMetadata.class, DataCollection.class, DBSnoreOsaModel.class, DBSnoreOsaSummarize.class, DBSedentary.class, DBSleepRRInterval.class, DBSleepAdvice.class, DBSleepHeartRateStat.class, DBBreathRateStat.class, HeartRateWarningBehavior.class, DBPhysicalMentalStatus.class, DBPhysicalMentalStat.class, DBPhysicalMentalAchievement.class, DBHealthArchiveFile.class, DBHealthArchiveRecord.class, DBIndicatorStat.class, DBHealthIndicatorStat.class, DBHealthIndicatorFocus.class, DBHealthDiseaseRisk.class, DBHealthReviewPlan.class, DBExerciseLoad.class, DBExerciseIntensity.class, DBSunshineDetail.class, DBSunshineStat.class, DBVitamin.class, DBThirdSportImportRecord.class, DBStrengthTrainingAction.class, DBMetricData.class}, exportSchema = false, version = 68)
/* loaded from: classes8.dex */
public abstract class AppDatabase extends RoomDatabase {
    public static volatile AppDatabase g;
    public static long h;
    public static long i;

    public class a implements SQLiteDatabaseHook {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String[] b;

        public a(Context context, String[] strArr) {
            this.a = context;
            this.b = strArr;
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteDatabaseHook
        public void postKey(SQLiteConnection sQLiteConnection) {
            q42.dbDataEncrypt.B(sQLiteConnection, this.a, this.b);
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteDatabaseHook
        public void preKey(SQLiteConnection sQLiteConnection) {
        }
    }

    public class b extends RoomDatabase.Callback {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // androidx.room.RoomDatabase.Callback
        public void onCreate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            super.onCreate(supportSQLiteDatabase);
            AppDatabase.d0();
            if (AppDatabase.q0(this.a)) {
                q42.common.j("AppDatabase, recoveryFlag");
            }
        }

        @Override // androidx.room.RoomDatabase.Callback
        public void onOpen(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            super.onOpen(supportSQLiteDatabase);
            AppDatabase.A(this.a);
            wm4.c("AppDatabase", "db version:" + supportSQLiteDatabase.getVersion() + ", app version:" + q42.common.i());
        }
    }

    public class c extends SupportOpenHelperFactory {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ SQLiteDatabaseHook b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z, byte[] bArr2, SQLiteDatabaseHook sQLiteDatabaseHook2) {
            super(bArr, sQLiteDatabaseHook, z);
            this.a = bArr2;
            this.b = sQLiteDatabaseHook2;
        }

        @Override // net.zetetic.database.sqlcipher.SupportOpenHelperFactory, androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
        @NonNull
        public SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration configuration) {
            try {
                return super.create(configuration);
            } catch (UnsatisfiedLinkError e) {
                wm4.c("AppDatabase", "buildReleaseAndOtherDatabase " + e.getMessage());
                return new RelinkerSupportHelper(configuration, this.a, this.b, true);
            }
        }
    }

    public class d extends RoomDatabase.Callback {
        public final /* synthetic */ Context a;

        public d(Context context) {
            this.a = context;
        }

        @Override // androidx.room.RoomDatabase.Callback
        public void onCreate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            super.onCreate(supportSQLiteDatabase);
            AppDatabase.d0();
            if (AppDatabase.q0(this.a)) {
                q42.common.j("AppDatabase, recoveryFlag2");
            }
        }

        @Override // androidx.room.RoomDatabase.Callback
        public void onOpen(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            super.onOpen(supportSQLiteDatabase);
            AppDatabase.A(this.a);
            wm4.c("AppDatabase", "db version:" + supportSQLiteDatabase.getVersion() + ", app version:" + q42.common.i());
        }
    }

    public static void A(Context context) {
        if (q42.dbDataEncrypt.f0()) {
            File databasePath = context.getDatabasePath("database.db");
            if (Math.abs(databasePath.length() - i) < 5000) {
                wm4.c("AppDatabase", "recovery db success");
                q42.trackReport.h("length=" + databasePath.length() + ",backed=" + i + ",time:" + System.currentTimeMillis());
            } else {
                wm4.c("AppDatabase", "recovery db fail");
                q42.trackReport.l("length=" + databasePath.length() + ",backed=" + i + ",time:" + System.currentTimeMillis());
            }
            q42.dbDataEncrypt.q(false);
        }
    }

    public static void B() {
        wm4.c("AppDatabase", "clear sp");
        q42.spData.m("DB_SP_SYNC_FILE");
    }

    public static AppDatabase M(Context context) {
        if (g == null) {
            synchronized (AppDatabase.class) {
                try {
                    if (g == null) {
                        String strB0 = q42.dbDataEncrypt.b0(context);
                        if (q0(context)) {
                            q42.dbDataEncrypt.a0();
                            if (q42.dbDataEncrypt.f0()) {
                                wm4.b("AppDatabase", "already report enter");
                                q42.trackReport.l("recovery db fail");
                            }
                            q42.dbDataEncrypt.q(true);
                            q42.trackReport.e();
                        }
                        if (q42.common.a()) {
                            w(context);
                        } else {
                            if (TextUtils.isEmpty(strB0)) {
                                wm4.c("AppDatabase", "k is null or empty");
                                q42.trackReport.k("appDatabase k is null");
                            }
                            x(context, strB0);
                        }
                    }
                } finally {
                }
            }
        }
        return g;
    }

    @SuppressLint({"HardwareIds"})
    public static DBDeviceInfo N() {
        String strC0;
        synchronized (AppDatabase.class) {
            strC0 = q42.dataProcess.c0();
            wm4.c("AppDatabase", "data client:" + strC0);
        }
        DBDeviceInfo dBDeviceInfo = new DBDeviceInfo();
        dBDeviceInfo.setDeviceUniqueId(strC0);
        dBDeviceInfo.setDeviceName(Build.PRODUCT);
        dBDeviceInfo.setDeviceType(0);
        dBDeviceInfo.setFirmwareVersion("");
        dBDeviceInfo.setHardwareVersion("");
        dBDeviceInfo.setManufacturer("");
        dBDeviceInfo.setModel("");
        dBDeviceInfo.setDeviceSn("");
        dBDeviceInfo.setMac(Build.USER);
        dBDeviceInfo.setCreateTime(System.currentTimeMillis());
        dBDeviceInfo.setSyncStatus(0);
        wm4.a("AppDatabase", "getPhoneDeviceInfo deviceInfo = ".concat(dBDeviceInfo.toString()));
        return dBDeviceInfo;
    }

    public static void d0() {
        B();
        wm4.c("AppDatabase", "insertPhoneDeviceInfo");
        q42.common.d("AppDatabase").execute(new Runnable() { // from class: com.oplus.aiunit.vision.yg0
            @Override // java.lang.Runnable
            public final void run() {
                AppDatabase.f();
            }
        });
    }

    public static void e0(Context context) {
        try {
            System.loadLibrary("sqlcipher");
        } catch (UnsatisfiedLinkError e) {
            wm4.c("AppDatabase", "System.loadLibrary failed, trying ReLinker: " + e.getMessage());
            try {
                ulf.a(context, "sqlcipher");
            } catch (Throwable th) {
                wm4.c("AppDatabase", "ReLinker loadLibrary failed: " + th.getMessage());
                q42.common.j("AppDatabase, loadLibrary error");
            }
        }
    }

    public static /* synthetic */ void f() {
        long jLongValue = g.D().d(N()).longValue();
        h = jLongValue;
        if (jLongValue <= 0) {
            wm4.d("AppDatabase", "initPhoneDeviceInfo insert fail");
        }
    }

    public static boolean q0(Context context) {
        File databasePath = context.getDatabasePath("database.db");
        long length = context.getDatabasePath(q42.dbDataEncrypt.D()).length();
        i = length;
        boolean z = length > databasePath.length() + 500000 && databasePath.length() < SilenceSkippingAudioProcessor.DEFAULT_MAX_SILENCE_TO_KEEP_DURATION_US;
        wm4.c("AppDatabase", "recovery flag is " + z + "; backFile length is " + i + ", originalFile length is " + databasePath.length());
        return z;
    }

    public static void w(Context context) {
        g = (AppDatabase) Room.databaseBuilder(context.getApplicationContext(), AppDatabase.class, "database.db").addCallback(new d(context)).setQueryExecutor(q42.common.n("AppDatabase", 5)).setTransactionExecutor(q42.common.d("AppDatabase")).setJournalMode(RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING).addMigrations(DatabaseMigration.INSTANCE.a()).fallbackToDestructiveMigration().fallbackToDestructiveMigrationOnDowngrade().build();
    }

    public static void x(Context context, String str) {
        wm4.a("AppDatabase", "release dbKey:" + str);
        e0(context);
        SQLiteGlobal.setWALConnectionPoolSize(1);
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        a aVar = new a(context, new String[]{str});
        g = (AppDatabase) Room.databaseBuilder(context.getApplicationContext(), AppDatabase.class, "database.db").openHelperFactory(new c(bytes, aVar, true, bytes, aVar)).addCallback(new b(context)).setQueryExecutor(q42.common.n("AppDatabase", 5)).setTransactionExecutor(q42.common.d("AppDatabase")).setJournalMode(RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING).addMigrations(DatabaseMigration.INSTANCE.a()).fallbackToDestructiveMigration().fallbackToDestructiveMigrationOnDowngrade().build();
    }

    public abstract s1j A0();

    public abstract y3j B0();

    public abstract ew4 C();

    public abstract x5j C0();

    public abstract bw5 D();

    public abstract d8j D0();

    public abstract pe6 E();

    public abstract l8j E0();

    public abstract ye6 F();

    public abstract gej F0();

    public abstract yn6 G();

    public abstract ajj G0();

    public abstract p37 H();

    public abstract ljj H0();

    public abstract n57 I();

    public abstract ikj I0();

    public abstract xe7 J();

    public abstract plj J0();

    public abstract au7 K();

    public abstract ooj K0();

    public abstract nu7 L();

    public abstract zoj L0();

    public abstract rpj M0();

    public abstract guj N0();

    public abstract wr8 O();

    public abstract mxj O0();

    public abstract fs8 P();

    public abstract u5k P0();

    public abstract xv8 Q();

    public abstract y6k Q0();

    public abstract vw8 R();

    public abstract pek R0();

    public abstract ex8 S();

    public abstract dhd S0();

    public abstract lx8 T();

    public abstract chl T0();

    public abstract my8 U();

    public abstract lil U0();

    public abstract fz8 V();

    public abstract fol V0();

    public abstract p09 W();

    public abstract wul W0();

    public abstract b19 X();

    public abstract uvl X0();

    public abstract y39 Y();

    public abstract v9n Y0();

    public abstract o89 Z();

    public abstract gan Z0();

    public abstract ga9 a0();

    public abstract dqn a1();

    public abstract ma9 b0();

    public abstract gid b1();

    public abstract oi9 c0();

    public abstract prn c1();

    public abstract lwn d1();

    public abstract bxn e1();

    public abstract gvb f0();

    public abstract u5o f1();

    public abstract fxb g0();

    public abstract g6o g1();

    public abstract d8c h0();

    public abstract u6o h1();

    public abstract aqd i0();

    public abstract s7o i1();

    public abstract em j();

    public abstract a0e j0();

    public abstract cno j1();

    public abstract yn0 k();

    public abstract yje k0();

    public abstract dhp k1();

    public abstract bq0 l();

    public abstract ike l0();

    public abstract xhp l1();

    public abstract pq0 m();

    public abstract wke m0();

    public abstract swp m1();

    public abstract vr1 n();

    public abstract yle n0();

    public abstract wyp n1();

    public abstract os1 o();

    public abstract wme o0();

    public abstract st1 p();

    public abstract ine p0();

    public abstract ju1 q();

    public abstract av1 r();

    public abstract jng r0();

    public abstract pv1 s();

    public abstract fsg s0();

    public abstract jw1 t();

    public abstract ytg t0();

    public abstract r02 u();

    public abstract evh u0();

    public abstract h12 v();

    public abstract a1i v0();

    public abstract dri w0();

    public abstract twi x0();

    public abstract y13 y();

    public abstract j0j y0();

    public abstract o23 z();

    public abstract c1j z0();
}
