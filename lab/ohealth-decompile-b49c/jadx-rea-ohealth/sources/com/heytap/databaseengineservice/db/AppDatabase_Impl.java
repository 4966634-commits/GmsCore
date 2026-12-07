package com.heytap.databaseengineservice.db;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.db.table.DBSedentary;
import com.heytap.databaseengineservice.db.table.DBSleepRRInterval;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.DBTrackTemp;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarWarning;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpine;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpineAction;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseLoad;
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
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaModel;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize;
import com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineDetail;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import com.heytap.databaseengineservice.db.table.sunshine.DBVitamin;
import com.heytap.databaseengineservice.db.table.thirdsportimport.DBThirdSportImportRecord;
import com.heytap.databaseengineservice.db.table.weight.DBWeightGoal;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperature;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.a0e;
import com.oplus.aiunit.vision.a1i;
import com.oplus.aiunit.vision.a47;
import com.oplus.aiunit.vision.aj9;
import com.oplus.aiunit.vision.ajj;
import com.oplus.aiunit.vision.aqd;
import com.oplus.aiunit.vision.au7;
import com.oplus.aiunit.vision.av1;
import com.oplus.aiunit.vision.b19;
import com.oplus.aiunit.vision.bq0;
import com.oplus.aiunit.vision.bs8;
import com.oplus.aiunit.vision.bw5;
import com.oplus.aiunit.vision.bx8;
import com.oplus.aiunit.vision.bxn;
import com.oplus.aiunit.vision.c1j;
import com.oplus.aiunit.vision.chl;
import com.oplus.aiunit.vision.cid;
import com.oplus.aiunit.vision.cno;
import com.oplus.aiunit.vision.cw8;
import com.oplus.aiunit.vision.cxp;
import com.oplus.aiunit.vision.d12;
import com.oplus.aiunit.vision.d2j;
import com.oplus.aiunit.vision.d8c;
import com.oplus.aiunit.vision.d8j;
import com.oplus.aiunit.vision.dan;
import com.oplus.aiunit.vision.df7;
import com.oplus.aiunit.vision.dhd;
import com.oplus.aiunit.vision.dhp;
import com.oplus.aiunit.vision.dqn;
import com.oplus.aiunit.vision.dri;
import com.oplus.aiunit.vision.em;
import com.oplus.aiunit.vision.et1;
import com.oplus.aiunit.vision.evh;
import com.oplus.aiunit.vision.ew1;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.ex8;
import com.oplus.aiunit.vision.fne;
import com.oplus.aiunit.vision.fol;
import com.oplus.aiunit.vision.fs8;
import com.oplus.aiunit.vision.fsg;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.fxb;
import com.oplus.aiunit.vision.fz8;
import com.oplus.aiunit.vision.g1j;
import com.oplus.aiunit.vision.g23;
import com.oplus.aiunit.vision.g6o;
import com.oplus.aiunit.vision.ga9;
import com.oplus.aiunit.vision.gan;
import com.oplus.aiunit.vision.gej;
import com.oplus.aiunit.vision.gid;
import com.oplus.aiunit.vision.gke;
import com.oplus.aiunit.vision.gle;
import com.oplus.aiunit.vision.guj;
import com.oplus.aiunit.vision.gvb;
import com.oplus.aiunit.vision.gvl;
import com.oplus.aiunit.vision.gwl;
import com.oplus.aiunit.vision.gxn;
import com.oplus.aiunit.vision.h12;
import com.oplus.aiunit.vision.h4j;
import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.h99;
import com.oplus.aiunit.vision.hf6;
import com.oplus.aiunit.vision.hjj;
import com.oplus.aiunit.vision.ho0;
import com.oplus.aiunit.vision.hpj;
import com.oplus.aiunit.vision.iip;
import com.oplus.aiunit.vision.ike;
import com.oplus.aiunit.vision.ikj;
import com.oplus.aiunit.vision.ine;
import com.oplus.aiunit.vision.iu7;
import com.oplus.aiunit.vision.iug;
import com.oplus.aiunit.vision.iw5;
import com.oplus.aiunit.vision.j0j;
import com.oplus.aiunit.vision.jng;
import com.oplus.aiunit.vision.jq0;
import com.oplus.aiunit.vision.ju1;
import com.oplus.aiunit.vision.jw1;
import com.oplus.aiunit.vision.jw4;
import com.oplus.aiunit.vision.jx8;
import com.oplus.aiunit.vision.ka9;
import com.oplus.aiunit.vision.km;
import com.oplus.aiunit.vision.kno;
import com.oplus.aiunit.vision.ks1;
import com.oplus.aiunit.vision.kxi;
import com.oplus.aiunit.vision.kz8;
import com.oplus.aiunit.vision.l0e;
import com.oplus.aiunit.vision.l19;
import com.oplus.aiunit.vision.l6j;
import com.oplus.aiunit.vision.l8c;
import com.oplus.aiunit.vision.l8j;
import com.oplus.aiunit.vision.lil;
import com.oplus.aiunit.vision.ljj;
import com.oplus.aiunit.vision.lme;
import com.oplus.aiunit.vision.lvh;
import com.oplus.aiunit.vision.lwn;
import com.oplus.aiunit.vision.lx8;
import com.oplus.aiunit.vision.m12;
import com.oplus.aiunit.vision.m1i;
import com.oplus.aiunit.vision.ma9;
import com.oplus.aiunit.vision.man;
import com.oplus.aiunit.vision.mri;
import com.oplus.aiunit.vision.ms8;
import com.oplus.aiunit.vision.muj;
import com.oplus.aiunit.vision.mxj;
import com.oplus.aiunit.vision.my8;
import com.oplus.aiunit.vision.n0j;
import com.oplus.aiunit.vision.n57;
import com.oplus.aiunit.vision.n6k;
import com.oplus.aiunit.vision.no6;
import com.oplus.aiunit.vision.nu7;
import com.oplus.aiunit.vision.nv1;
import com.oplus.aiunit.vision.o23;
import com.oplus.aiunit.vision.o49;
import com.oplus.aiunit.vision.o6o;
import com.oplus.aiunit.vision.o89;
import com.oplus.aiunit.vision.oi9;
import com.oplus.aiunit.vision.ong;
import com.oplus.aiunit.vision.ooj;
import com.oplus.aiunit.vision.oqn;
import com.oplus.aiunit.vision.os1;
import com.oplus.aiunit.vision.ozp;
import com.oplus.aiunit.vision.p09;
import com.oplus.aiunit.vision.p37;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.pek;
import com.oplus.aiunit.vision.plj;
import com.oplus.aiunit.vision.pq0;
import com.oplus.aiunit.vision.prn;
import com.oplus.aiunit.vision.pv1;
import com.oplus.aiunit.vision.qhl;
import com.oplus.aiunit.vision.qne;
import com.oplus.aiunit.vision.qsg;
import com.oplus.aiunit.vision.r02;
import com.oplus.aiunit.vision.rpj;
import com.oplus.aiunit.vision.rwn;
import com.oplus.aiunit.vision.s1j;
import com.oplus.aiunit.vision.s7o;
import com.oplus.aiunit.vision.skj;
import com.oplus.aiunit.vision.sqd;
import com.oplus.aiunit.vision.st1;
import com.oplus.aiunit.vision.sw1;
import com.oplus.aiunit.vision.swp;
import com.oplus.aiunit.vision.sx8;
import com.oplus.aiunit.vision.sxb;
import com.oplus.aiunit.vision.t8j;
import com.oplus.aiunit.vision.t8o;
import com.oplus.aiunit.vision.tke;
import com.oplus.aiunit.vision.twi;
import com.oplus.aiunit.vision.u5k;
import com.oplus.aiunit.vision.u5o;
import com.oplus.aiunit.vision.u6o;
import com.oplus.aiunit.vision.u8o;
import com.oplus.aiunit.vision.urn;
import com.oplus.aiunit.vision.uvl;
import com.oplus.aiunit.vision.v9n;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.vol;
import com.oplus.aiunit.vision.vr1;
import com.oplus.aiunit.vision.vu1;
import com.oplus.aiunit.vision.vu7;
import com.oplus.aiunit.vision.vvb;
import com.oplus.aiunit.vision.vw8;
import com.oplus.aiunit.vision.whp;
import com.oplus.aiunit.vision.wke;
import com.oplus.aiunit.vision.wme;
import com.oplus.aiunit.vision.woj;
import com.oplus.aiunit.vision.wr8;
import com.oplus.aiunit.vision.wul;
import com.oplus.aiunit.vision.wyp;
import com.oplus.aiunit.vision.x5j;
import com.oplus.aiunit.vision.xe6;
import com.oplus.aiunit.vision.xe7;
import com.oplus.aiunit.vision.xhp;
import com.oplus.aiunit.vision.xpj;
import com.oplus.aiunit.vision.xq0;
import com.oplus.aiunit.vision.xv8;
import com.oplus.aiunit.vision.xxj;
import com.oplus.aiunit.vision.xy8;
import com.oplus.aiunit.vision.y13;
import com.oplus.aiunit.vision.y23;
import com.oplus.aiunit.vision.y39;
import com.oplus.aiunit.vision.y3j;
import com.oplus.aiunit.vision.y57;
import com.oplus.aiunit.vision.y5o;
import com.oplus.aiunit.vision.y6k;
import com.oplus.aiunit.vision.y6o;
import com.oplus.aiunit.vision.y7k;
import com.oplus.aiunit.vision.ye6;
import com.oplus.aiunit.vision.yej;
import com.oplus.aiunit.vision.yek;
import com.oplus.aiunit.vision.yil;
import com.oplus.aiunit.vision.yje;
import com.oplus.aiunit.vision.yjj;
import com.oplus.aiunit.vision.yle;
import com.oplus.aiunit.vision.ylj;
import com.oplus.aiunit.vision.yn0;
import com.oplus.aiunit.vision.yn6;
import com.oplus.aiunit.vision.ytg;
import com.oplus.aiunit.vision.z09;
import com.oplus.aiunit.vision.z7o;
import com.oplus.aiunit.vision.za9;
import com.oplus.aiunit.vision.zoj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class AppDatabase_Impl extends AppDatabase {
    public volatile yn6 A;
    public volatile a0e A0;
    public volatile yje B;
    public volatile swp B0;
    public volatile vr1 C;
    public volatile wyp C0;
    public volatile os1 D;
    public volatile pek D0;
    public volatile my8 E;
    public volatile ew4 E0;
    public volatile guj F;
    public volatile ooj F0;
    public volatile lil G;
    public volatile zoj G0;
    public volatile fol H;
    public volatile evh H0;
    public volatile xe7 I;
    public volatile l8j I0;
    public volatile dhp J;
    public volatile dri J0;
    public volatile xhp K;
    public volatile y3j K0;
    public volatile ma9 L;
    public volatile h12 L0;
    public volatile wme M;
    public volatile ga9 M0;
    public volatile ine N;
    public volatile wke N0;
    public volatile fsg O;
    public volatile yle O0;
    public volatile ytg P;
    public volatile ike P0;
    public volatile v9n Q;
    public volatile n57 Q0;
    public volatile aqd R;
    public volatile p37 R0;
    public volatile ajj S;
    public volatile wr8 S0;
    public volatile rpj T;
    public volatile fs8 T0;
    public volatile bxn U;
    public volatile vw8 U0;
    public volatile ljj V;
    public volatile lx8 V0;
    public volatile oi9 W;
    public volatile ex8 W0;
    public volatile bq0 X;
    public volatile xv8 X0;
    public volatile pq0 Y;
    public volatile fz8 Y0;
    public volatile lwn Z;
    public volatile wul Z0;
    public volatile st1 a0;
    public volatile uvl a1;
    public volatile ju1 b0;
    public volatile cno b1;
    public volatile p09 c0;
    public volatile gan c1;
    public volatile b19 d0;
    public volatile chl d1;
    public volatile dqn e0;
    public volatile d8c e1;
    public volatile pe6 f0;
    public volatile jng g0;
    public volatile a1i h0;
    public volatile ikj i0;
    public volatile bw5 j;
    public volatile plj j0;
    public volatile u5k k;
    public volatile r02 k0;
    public volatile y6k l;
    public volatile x5j l0;
    public volatile dhd m;
    public volatile mxj m0;
    public volatile u6o n;
    public volatile ye6 n0;
    public volatile em o;
    public volatile yn0 o0;
    public volatile g6o p;
    public volatile j0j p0;
    public volatile s7o q;
    public volatile c1j q0;
    public volatile u5o r;

    /* renamed from: r0, reason: collision with root package name */
    public volatile s1j f109r0;
    public volatile gid s;
    public volatile d8j s0;
    public volatile prn t;
    public volatile y13 t0;
    public volatile twi u;
    public volatile o23 u0;
    public volatile gej v;
    public volatile av1 v0;
    public volatile y39 w;
    public volatile pv1 w0;
    public volatile o89 x;
    public volatile jw1 x0;
    public volatile nu7 y;
    public volatile gvb y0;
    public volatile au7 z;
    public volatile fxb z0;

    public class a extends RoomOpenDelegate {
        public a(int i, String str, String str2) {
            super(i, str, str2);
        }

        public final RoomOpenDelegate.ValidationResult a(@NonNull SQLiteConnection sQLiteConnection) {
            HashMap map = new HashMap(12);
            map.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 3, null, 1));
            map.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 0, null, 1));
            map.put(DBTableConstants.DBHrvTable.HRV_TYPE, new TableInfo.Column(DBTableConstants.DBHrvTable.HRV_TYPE, "INTEGER", true, 4, null, 1));
            map.put(DBTableConstants.DBHrvTable.HRV_VALUE, new TableInfo.Column(DBTableConstants.DBHrvTable.HRV_VALUE, "INTEGER", true, 0, null, 1));
            map.put("metadata", new TableInfo.Column("metadata", "TEXT", false, 0, null, 1));
            map.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo(DBTableConstants.DBHrvTable.TABLE_NAME, map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(sQLiteConnection, DBTableConstants.DBHrvTable.TABLE_NAME);
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHrvTable(com.heytap.databaseengineservice.db.table.snore.DBHrvData).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(12);
            map2.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map2.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map2.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map2.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map2.put(DBTableConstants.AtrialFibril.ATRIAL_FIBRIL_STATUS, new TableInfo.Column(DBTableConstants.AtrialFibril.ATRIAL_FIBRIL_STATUS, "INTEGER", true, 0, null, 1));
            map2.put("reliability", new TableInfo.Column("reliability", "INTEGER", true, 0, null, 1));
            map2.put(DBTableConstants.AtrialFibril.WARN_FLAG, new TableInfo.Column(DBTableConstants.AtrialFibril.WARN_FLAG, "INTEGER", true, 4, null, 1));
            map2.put("metadata", new TableInfo.Column("metadata", "TEXT", false, 0, null, 1));
            map2.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map2.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map2.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map2.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo3 = new TableInfo(DBTableConstants.AtrialFibril.DETAIL_TABLE_NAME, map2, new HashSet(0), new HashSet(0));
            TableInfo tableInfo4 = TableInfo.read(sQLiteConnection, DBTableConstants.AtrialFibril.DETAIL_TABLE_NAME);
            if (!tableInfo3.equals(tableInfo4)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBAtrialFibrilDetail(com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilDetail).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
            }
            HashMap map3 = new HashMap(11);
            map3.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map3.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map3.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map3.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map3.put(DBTableConstants.AtrialFibril.ATRIAL_FIBRIL_STATUS, new TableInfo.Column(DBTableConstants.AtrialFibril.ATRIAL_FIBRIL_STATUS, "INTEGER", true, 4, null, 1));
            map3.put("reliability", new TableInfo.Column("reliability", "INTEGER", true, 0, null, 1));
            map3.put(DBTableConstants.AtrialFibril.WARN_FLAG, new TableInfo.Column(DBTableConstants.AtrialFibril.WARN_FLAG, "INTEGER", true, 0, "0", 1));
            map3.put("metadata", new TableInfo.Column("metadata", "TEXT", false, 0, null, 1));
            map3.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map3.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map3.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo5 = new TableInfo(DBTableConstants.AtrialFibril.WARN_TABLE_NAME, map3, new HashSet(0), new HashSet(0));
            TableInfo tableInfo6 = TableInfo.read(sQLiteConnection, DBTableConstants.AtrialFibril.WARN_TABLE_NAME);
            if (!tableInfo5.equals(tableInfo6)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBAtrialFibrilWarn(com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilWarn).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
            }
            HashMap map4 = new HashMap(9);
            map4.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map4.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map4.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map4.put("state", new TableInfo.Column("state", "INTEGER", true, 0, null, 1));
            map4.put("metadata", new TableInfo.Column("metadata", "TEXT", false, 0, null, 1));
            map4.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map4.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map4.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map4.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo7 = new TableInfo(DBTableConstants.TumbleRecord.TABLE_NAME, map4, new HashSet(0), new HashSet(0));
            TableInfo tableInfo8 = TableInfo.read(sQLiteConnection, DBTableConstants.TumbleRecord.TABLE_NAME);
            if (!tableInfo7.equals(tableInfo8)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBTumbleRecord(com.heytap.databaseengineservice.db.table.DBTumbleRecord).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
            }
            HashMap map5 = new HashMap(9);
            map5.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map5.put(DBTableConstants.UserVirtualAccount.VIRTUAL_SSOID, new TableInfo.Column(DBTableConstants.UserVirtualAccount.VIRTUAL_SSOID, "TEXT", true, 2, null, 1));
            map5.put(DBTableConstants.UserVirtualAccount.REAL_SSOID, new TableInfo.Column(DBTableConstants.UserVirtualAccount.REAL_SSOID, "TEXT", false, 0, null, 1));
            map5.put("device_name", new TableInfo.Column("device_name", "TEXT", false, 0, null, 1));
            map5.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 3, null, 1));
            map5.put(DBTableConstants.UserVirtualAccount.NICK_NAME, new TableInfo.Column(DBTableConstants.UserVirtualAccount.NICK_NAME, "TEXT", false, 0, null, 1));
            map5.put(DBTableConstants.UserVirtualAccount.BIND_STATUS, new TableInfo.Column(DBTableConstants.UserVirtualAccount.BIND_STATUS, "INTEGER", true, 0, null, 1));
            map5.put(DBTableConstants.UserVirtualAccount.CREATE_TIMESTAMP, new TableInfo.Column(DBTableConstants.UserVirtualAccount.CREATE_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map5.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo9 = new TableInfo(DBTableConstants.UserVirtualAccount.TABLE_NAME, map5, new HashSet(0), new HashSet(0));
            TableInfo tableInfo10 = TableInfo.read(sQLiteConnection, DBTableConstants.UserVirtualAccount.TABLE_NAME);
            if (!tableInfo9.equals(tableInfo10)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBUserVirtualAccount(com.heytap.databaseengineservice.db.table.DBUserVirtualAccount).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
            }
            HashMap map6 = new HashMap(27);
            map6.put(Element.ELEMENT_NAME_AVG_PACE, new TableInfo.Column(Element.ELEMENT_NAME_AVG_PACE, "INTEGER", true, 0, null, 1));
            map6.put(Element.ELEMENT_NAME_BEST_PACE, new TableInfo.Column(Element.ELEMENT_NAME_BEST_PACE, "INTEGER", true, 0, null, 1));
            map6.put("avg_hr", new TableInfo.Column("avg_hr", "INTEGER", true, 0, null, 1));
            map6.put("max_hr", new TableInfo.Column("max_hr", "INTEGER", true, 0, null, 1));
            map6.put("min_hr", new TableInfo.Column("min_hr", "INTEGER", true, 0, null, 1));
            map6.put("avg_step_rate", new TableInfo.Column("avg_step_rate", "INTEGER", true, 0, null, 1));
            map6.put("best_step_rate", new TableInfo.Column("best_step_rate", "INTEGER", true, 0, null, 1));
            map6.put("total_distance", new TableInfo.Column("total_distance", "INTEGER", true, 0, null, 1));
            map6.put("total_calories", new TableInfo.Column("total_calories", "INTEGER", true, 0, null, 1));
            map6.put("total_steps", new TableInfo.Column("total_steps", "INTEGER", true, 0, null, 1));
            map6.put("total_time", new TableInfo.Column("total_time", "INTEGER", true, 0, null, 1));
            map6.put("total_climb", new TableInfo.Column("total_climb", "INTEGER", true, 0, null, 1));
            map6.put(DBSportMetadata.SPORT_NAME, new TableInfo.Column(DBSportMetadata.SPORT_NAME, "TEXT", false, 0, null, 1));
            map6.put(DBSportMetadata.ABNORMAL_TRACK, new TableInfo.Column(DBSportMetadata.ABNORMAL_TRACK, "INTEGER", true, 0, null, 1));
            map6.put("max_vo2", new TableInfo.Column("max_vo2", "REAL", true, 0, null, 1));
            map6.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 2, null, 1));
            map6.put("sport_mode", new TableInfo.Column("sport_mode", "INTEGER", true, 6, null, 1));
            map6.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 5, null, 1));
            map6.put("device_category", new TableInfo.Column("device_category", "TEXT", true, 0, null, 1));
            map6.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 3, null, 1));
            map6.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 4, null, 1));
            map6.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", true, 1, null, 1));
            map6.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
            map6.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map6.put("run_extra", new TableInfo.Column("run_extra", "TEXT", false, 0, null, 1));
            map6.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            map6.put("strength_training_extra", new TableInfo.Column("strength_training_extra", "TEXT", false, 0, null, 1));
            TableInfo tableInfo11 = new TableInfo("DBTrackMetadata", map6, new HashSet(0), new HashSet(0));
            TableInfo tableInfo12 = TableInfo.read(sQLiteConnection, "DBTrackMetadata");
            if (!tableInfo11.equals(tableInfo12)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBTrackMetadata(com.heytap.databaseengineservice.db.table.DBTrackMetadata).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
            }
            HashMap map7 = new HashMap(7);
            map7.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map7.put(DBTableConstants.DisturbSleep.PACKAGE_NAME, new TableInfo.Column(DBTableConstants.DisturbSleep.PACKAGE_NAME, "TEXT", true, 2, null, 1));
            map7.put(DBTableConstants.DisturbSleep.APP_NAME, new TableInfo.Column(DBTableConstants.DisturbSleep.APP_NAME, "TEXT", false, 0, null, 1));
            map7.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 3, null, 1));
            map7.put(DBTableConstants.DisturbSleep.USE_TIME, new TableInfo.Column(DBTableConstants.DisturbSleep.USE_TIME, "INTEGER", true, 0, null, 1));
            map7.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map7.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo13 = new TableInfo(DBTableConstants.DisturbSleep.TABLE_NAME, map7, new HashSet(0), new HashSet(0));
            TableInfo tableInfo14 = TableInfo.read(sQLiteConnection, DBTableConstants.DisturbSleep.TABLE_NAME);
            if (!tableInfo13.equals(tableInfo14)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBDisturbSleep(com.heytap.databaseengineservice.db.table.DBDisturbSleep).\n Expected:\n" + tableInfo13 + "\n Found:\n" + tableInfo14);
            }
            HashMap map8 = new HashMap(8);
            map8.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map8.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map8.put("device_category", new TableInfo.Column("device_category", "TEXT", false, 0, null, 1));
            map8.put("sport_mode", new TableInfo.Column("sport_mode", "INTEGER", true, 3, null, 1));
            map8.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 4, null, 1));
            map8.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 0, null, 1));
            map8.put(DBTableConstants.RecoveryHeartRate.RECOVERY_HEART_RATE, new TableInfo.Column(DBTableConstants.RecoveryHeartRate.RECOVERY_HEART_RATE, "TEXT", false, 0, null, 1));
            map8.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo15 = new TableInfo(DBTableConstants.RecoveryHeartRate.TABLE_NAME, map8, new HashSet(0), new HashSet(0));
            TableInfo tableInfo16 = TableInfo.read(sQLiteConnection, DBTableConstants.RecoveryHeartRate.TABLE_NAME);
            if (!tableInfo15.equals(tableInfo16)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBRecoveryHeartRate(com.heytap.databaseengineservice.db.table.DBRecoveryHeartRate).\n Expected:\n" + tableInfo15 + "\n Found:\n" + tableInfo16);
            }
            HashMap map9 = new HashMap(9);
            map9.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map9.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map9.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map9.put("type", new TableInfo.Column("type", "INTEGER", true, 4, null, 1));
            map9.put("value", new TableInfo.Column("value", "INTEGER", true, 0, null, 1));
            map9.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map9.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map9.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map9.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo17 = new TableInfo(DBTableConstants.SensorOsaTable.TABLE_NAME, map9, new HashSet(0), new HashSet(0));
            TableInfo tableInfo18 = TableInfo.read(sQLiteConnection, DBTableConstants.SensorOsaTable.TABLE_NAME);
            if (!tableInfo17.equals(tableInfo18)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSensorOsa(com.heytap.databaseengineservice.db.table.snore.DBSensorOsa).\n Expected:\n" + tableInfo17 + "\n Found:\n" + tableInfo18);
            }
            HashMap map10 = new HashMap(11);
            map10.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map10.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map10.put("device_id", new TableInfo.Column("device_id", "TEXT", false, 0, null, 1));
            map10.put("record_start_timestamp", new TableInfo.Column("record_start_timestamp", "INTEGER", false, 0, null, 1));
            map10.put("record_end_timestamp", new TableInfo.Column("record_end_timestamp", "INTEGER", false, 0, null, 1));
            map10.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map10.put("value", new TableInfo.Column("value", "INTEGER", false, 0, null, 1));
            map10.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map10.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map10.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map10.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo19 = new TableInfo(DBTableConstants.SnoreEnvNoiseTable.TABLE_NAME, map10, new HashSet(0), new HashSet(0));
            TableInfo tableInfo20 = TableInfo.read(sQLiteConnection, DBTableConstants.SnoreEnvNoiseTable.TABLE_NAME);
            if (!tableInfo19.equals(tableInfo20)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSnoreEnvNoise(com.heytap.databaseengineservice.db.table.snore.DBSnoreEnvNoise).\n Expected:\n" + tableInfo19 + "\n Found:\n" + tableInfo20);
            }
            HashMap map11 = new HashMap(12);
            map11.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map11.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map11.put("device_id", new TableInfo.Column("device_id", "TEXT", false, 0, null, 1));
            map11.put("record_start_timestamp", new TableInfo.Column("record_start_timestamp", "INTEGER", false, 0, null, 1));
            map11.put("record_end_timestamp", new TableInfo.Column("record_end_timestamp", "INTEGER", false, 0, null, 1));
            map11.put(DBTableConstants.SnoreFeatureTable.SNORE_START_TIMESTAMP, new TableInfo.Column(DBTableConstants.SnoreFeatureTable.SNORE_START_TIMESTAMP, "INTEGER", true, 3, null, 1));
            map11.put(DBTableConstants.SnoreFeatureTable.SNORE_END_TIMESTAMP, new TableInfo.Column(DBTableConstants.SnoreFeatureTable.SNORE_END_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map11.put("features", new TableInfo.Column("features", "TEXT", false, 0, null, 1));
            map11.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map11.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map11.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map11.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo21 = new TableInfo(DBTableConstants.SnoreFeatureTable.TABLE_NAME, map11, new HashSet(0), new HashSet(0));
            TableInfo tableInfo22 = TableInfo.read(sQLiteConnection, DBTableConstants.SnoreFeatureTable.TABLE_NAME);
            if (!tableInfo21.equals(tableInfo22)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSnoreFeature(com.heytap.databaseengineservice.db.table.snore.DBSnoreFeature).\n Expected:\n" + tableInfo21 + "\n Found:\n" + tableInfo22);
            }
            HashMap map12 = new HashMap(10);
            map12.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map12.put("device_type", new TableInfo.Column("device_type", "TEXT", false, 0, null, 1));
            map12.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map12.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map12.put("value", new TableInfo.Column("value", "INTEGER", false, 0, null, 1));
            map12.put(DBTableConstants.BreathRateTable.CONFIG, new TableInfo.Column(DBTableConstants.BreathRateTable.CONFIG, "INTEGER", false, 0, null, 1));
            map12.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map12.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map12.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map12.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo23 = new TableInfo(DBTableConstants.BreathRateTable.TABLE_NAME, map12, new HashSet(0), new HashSet(0));
            TableInfo tableInfo24 = TableInfo.read(sQLiteConnection, DBTableConstants.BreathRateTable.TABLE_NAME);
            if (!tableInfo23.equals(tableInfo24)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBBreathRate(com.heytap.databaseengineservice.db.table.DBBreathRate).\n Expected:\n" + tableInfo23 + "\n Found:\n" + tableInfo24);
            }
            HashMap map13 = new HashMap(28);
            map13.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map13.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map13.put("device_name", new TableInfo.Column("device_name", "TEXT", false, 0, null, 1));
            map13.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.AVG_SLEEP_SPO2, new TableInfo.Column(DBTableConstants.SleepIndexTable.AVG_SLEEP_SPO2, "INTEGER", false, 0, null, 1));
            map13.put("avg_sleep_heart_rate", new TableInfo.Column("avg_sleep_heart_rate", "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_LOW, new TableInfo.Column(DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_LOW, "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_HIGH, new TableInfo.Column(DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_HIGH, "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_LOW, new TableInfo.Column(DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_LOW, "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_HIGH, new TableInfo.Column(DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_HIGH, "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.HAS_HEART_RATE_WARNING, new TableInfo.Column(DBTableConstants.SleepIndexTable.HAS_HEART_RATE_WARNING, "INTEGER", true, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.HEART_RATE_WARNING_LABEL, new TableInfo.Column(DBTableConstants.SleepIndexTable.HEART_RATE_WARNING_LABEL, "TEXT", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.SLEEP_BED_TIME_DATA, new TableInfo.Column(DBTableConstants.SleepIndexTable.SLEEP_BED_TIME_DATA, "TEXT", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.BASAL_HRV, new TableInfo.Column(DBTableConstants.SleepIndexTable.BASAL_HRV, "INTEGER", false, 0, null, 1));
            map13.put("hrv_reasonable_range_low", new TableInfo.Column("hrv_reasonable_range_low", "INTEGER", false, 0, null, 1));
            map13.put("hrv_reasonable_range_high", new TableInfo.Column("hrv_reasonable_range_high", "INTEGER", false, 0, null, 1));
            map13.put("min_hrv", new TableInfo.Column("min_hrv", "INTEGER", false, 0, null, 1));
            map13.put("max_hrv", new TableInfo.Column("max_hrv", "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.BASAL_BREATHE, new TableInfo.Column(DBTableConstants.SleepIndexTable.BASAL_BREATHE, "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_LOW, new TableInfo.Column(DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_LOW, "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_HIGH, new TableInfo.Column(DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_HIGH, "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_LOW, new TableInfo.Column(DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_LOW, "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_HIGH, new TableInfo.Column(DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_HIGH, "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_RATE, new TableInfo.Column(DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_RATE, "INTEGER", false, 0, null, 1));
            map13.put(DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_DIFF_VALUE, new TableInfo.Column(DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_DIFF_VALUE, "INTEGER", false, 0, null, 1));
            map13.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map13.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map13.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo25 = new TableInfo(DBTableConstants.SleepIndexTable.TABLE_NAME, map13, new HashSet(0), new HashSet(0));
            TableInfo tableInfo26 = TableInfo.read(sQLiteConnection, DBTableConstants.SleepIndexTable.TABLE_NAME);
            if (!tableInfo25.equals(tableInfo26)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSleepIndex(com.heytap.databaseengineservice.db.table.DBSleepIndex).\n Expected:\n" + tableInfo25 + "\n Found:\n" + tableInfo26);
            }
            HashMap map14 = new HashMap(9);
            map14.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map14.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map14.put(DBTableConstants.Spo2WarningTable.LOWEST_VALUE, new TableInfo.Column(DBTableConstants.Spo2WarningTable.LOWEST_VALUE, "INTEGER", false, 0, null, 1));
            map14.put(DBTableConstants.Spo2WarningTable.HIGHEST_VALUE, new TableInfo.Column(DBTableConstants.Spo2WarningTable.HIGHEST_VALUE, "INTEGER", false, 0, null, 1));
            map14.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 3, null, 1));
            map14.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 0, null, 1));
            map14.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map14.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map14.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo27 = new TableInfo(DBTableConstants.Spo2WarningTable.TABLE_NAME, map14, new HashSet(0), new HashSet(0));
            TableInfo tableInfo28 = TableInfo.read(sQLiteConnection, DBTableConstants.Spo2WarningTable.TABLE_NAME);
            if (!tableInfo27.equals(tableInfo28)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSpo2Warning(com.heytap.databaseengineservice.db.table.DBSpo2Warning).\n Expected:\n" + tableInfo27 + "\n Found:\n" + tableInfo28);
            }
            HashMap map15 = new HashMap(9);
            map15.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map15.put(DBTableConstants.DisturbSleep.PACKAGE_NAME, new TableInfo.Column(DBTableConstants.DisturbSleep.PACKAGE_NAME, "TEXT", true, 2, null, 1));
            map15.put(DBTableConstants.DisturbSleep.APP_NAME, new TableInfo.Column(DBTableConstants.DisturbSleep.APP_NAME, "TEXT", false, 0, null, 1));
            map15.put(DBTableConstants.DisturbSleep.USE_TIME, new TableInfo.Column(DBTableConstants.DisturbSleep.USE_TIME, "INTEGER", true, 0, null, 1));
            map15.put(DBTableConstants.DisturbSleep.LUNCH_COUNT, new TableInfo.Column(DBTableConstants.DisturbSleep.LUNCH_COUNT, "INTEGER", true, 0, null, 1));
            map15.put("date", new TableInfo.Column("date", "INTEGER", true, 3, null, 1));
            map15.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map15.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map15.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo29 = new TableInfo(DBTableConstants.DisturbSleep.STAT_TABLE_NAME, map15, new HashSet(0), new HashSet(0));
            TableInfo tableInfo30 = TableInfo.read(sQLiteConnection, DBTableConstants.DisturbSleep.STAT_TABLE_NAME);
            if (!tableInfo29.equals(tableInfo30)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBDisturbSleepStat(com.heytap.databaseengineservice.db.table.DBDisturbSleepStat).\n Expected:\n" + tableInfo29 + "\n Found:\n" + tableInfo30);
            }
            HashMap map16 = new HashMap(33);
            map16.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map16.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map16.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 0, null, 1));
            map16.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 0, null, 1));
            map16.put("heart_rate", new TableInfo.Column("heart_rate", "INTEGER", false, 0, null, 1));
            map16.put("stress", new TableInfo.Column("stress", "INTEGER", false, 0, null, 1));
            map16.put(DBAssessmentRecord.SPO2, new TableInfo.Column(DBAssessmentRecord.SPO2, "INTEGER", false, 0, null, 1));
            map16.put("ecg_id", new TableInfo.Column("ecg_id", "TEXT", true, 3, null, 1));
            map16.put(DBAssessmentRecord.ECG_DIAGNOSIS_RESULTS, new TableInfo.Column(DBAssessmentRecord.ECG_DIAGNOSIS_RESULTS, "INTEGER", false, 0, null, 1));
            map16.put(DBAssessmentRecord.DEGREE_VASCULAR_ELASTICITY, new TableInfo.Column(DBAssessmentRecord.DEGREE_VASCULAR_ELASTICITY, "INTEGER", false, 0, null, 1));
            map16.put(DBAssessmentRecord.PWV, new TableInfo.Column(DBAssessmentRecord.PWV, "REAL", false, 0, null, 1));
            map16.put(DBAssessmentRecord.PWV_ID, new TableInfo.Column(DBAssessmentRecord.PWV_ID, "TEXT", true, 0, null, 1));
            map16.put(DBAssessmentRecord.VALID_MEASUREMENT_ITEMS, new TableInfo.Column(DBAssessmentRecord.VALID_MEASUREMENT_ITEMS, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.TOTAL_MEASUREMENT_ITEMS, new TableInfo.Column(DBAssessmentRecord.TOTAL_MEASUREMENT_ITEMS, "INTEGER", false, 0, null, 1));
            map16.put(DBAssessmentRecord.FOCUS_MEASUREMENT_ITEMS, new TableInfo.Column(DBAssessmentRecord.FOCUS_MEASUREMENT_ITEMS, "TEXT", false, 0, null, 1));
            map16.put("version", new TableInfo.Column("version", "INTEGER", false, 0, null, 1));
            map16.put(DBAssessmentRecord.EXTRA, new TableInfo.Column(DBAssessmentRecord.EXTRA, "TEXT", false, 0, null, 1));
            map16.put("del", new TableInfo.Column("del", "INTEGER", false, 0, null, 1));
            map16.put(DBAssessmentRecord.USER_BODY_INFO, new TableInfo.Column(DBAssessmentRecord.USER_BODY_INFO, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.WRIST_TEMPERATURE_INFO, new TableInfo.Column(DBAssessmentRecord.WRIST_TEMPERATURE_INFO, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.SINGLE_SLEEP_INFO, new TableInfo.Column(DBAssessmentRecord.SINGLE_SLEEP_INFO, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.SINGLE_OSA_INFO, new TableInfo.Column(DBAssessmentRecord.SINGLE_OSA_INFO, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.SLEEP_CROSS_ANALYSIS, new TableInfo.Column(DBAssessmentRecord.SLEEP_CROSS_ANALYSIS, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.TEMP_CROSS_ANALYSIS, new TableInfo.Column(DBAssessmentRecord.TEMP_CROSS_ANALYSIS, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.SNORE_ANALYSIS, new TableInfo.Column(DBAssessmentRecord.SNORE_ANALYSIS, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.SCORE_ANALYSIS, new TableInfo.Column(DBAssessmentRecord.SCORE_ANALYSIS, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.CARDIO_HISTORY_INFO, new TableInfo.Column(DBAssessmentRecord.CARDIO_HISTORY_INFO, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.VASCULAR_AGE_INFO, new TableInfo.Column(DBAssessmentRecord.VASCULAR_AGE_INFO, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.BLOOD_PRESSURE_INFO, new TableInfo.Column(DBAssessmentRecord.BLOOD_PRESSURE_INFO, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.BODY_RECOVERY_INFO, new TableInfo.Column(DBAssessmentRecord.BODY_RECOVERY_INFO, "TEXT", false, 0, null, 1));
            map16.put(DBAssessmentRecord.HRV_INFO, new TableInfo.Column(DBAssessmentRecord.HRV_INFO, "TEXT", false, 0, null, 1));
            map16.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map16.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo31 = new TableInfo(DBAssessmentRecord.TABLE_NAME, map16, new HashSet(0), new HashSet(0));
            TableInfo tableInfo32 = TableInfo.read(sQLiteConnection, DBAssessmentRecord.TABLE_NAME);
            if (!tableInfo31.equals(tableInfo32)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBAssessmentRecord(com.heytap.databaseengineservice.db.table.DBAssessmentRecord).\n Expected:\n" + tableInfo31 + "\n Found:\n" + tableInfo32);
            }
            HashMap map17 = new HashMap(23);
            map17.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map17.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 0, null, 1));
            map17.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map17.put(DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map17.put(DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map17.put(DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME, "INTEGER", true, 0, null, 1));
            map17.put("total_deep_sleep_time", new TableInfo.Column("total_deep_sleep_time", "INTEGER", true, 0, null, 1));
            map17.put("total_lightly_sleep_time", new TableInfo.Column("total_lightly_sleep_time", "INTEGER", true, 0, null, 1));
            map17.put("total_rem_time", new TableInfo.Column("total_rem_time", "INTEGER", true, 0, null, 1));
            map17.put("total_wake_up_time", new TableInfo.Column("total_wake_up_time", "INTEGER", true, 0, null, 1));
            map17.put(DBTableConstants.DBSleepDataStatTable.WAKE_COUNT, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.WAKE_COUNT, "INTEGER", true, 0, null, 1));
            map17.put(DBTableConstants.DBSleepDataStatTable.CALIBRATED, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.CALIBRATED, "INTEGER", true, 0, null, 1));
            map17.put("sleep_score", new TableInfo.Column("sleep_score", "INTEGER", true, 0, null, 1));
            map17.put(DBTableConstants.DBSleepDataStatTable.SLEEP_MAIN_DATA, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_MAIN_DATA, "TEXT", false, 0, null, 1));
            map17.put(DBTableConstants.DBSleepDataStatTable.SLEEP_FRG_DATA, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_FRG_DATA, "TEXT", false, 0, null, 1));
            map17.put("data_version", new TableInfo.Column("data_version", "INTEGER", true, 0, null, 1));
            map17.put("source", new TableInfo.Column("source", "INTEGER", true, 0, null, 1));
            map17.put(DBTableConstants.DBSleepDataStatTable.STANDARD_TIME, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.STANDARD_TIME, "INTEGER", true, 0, null, 1));
            map17.put(DBTableConstants.DBSleepDataStatTable.REST_IN_TIMESTAMP, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.REST_IN_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map17.put(DBTableConstants.DBSleepDataStatTable.REST_OUT_TIMESTAMP, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.REST_OUT_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map17.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map17.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map17.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo33 = new TableInfo(DBTableConstants.DBSleepDataStatTable.DAY_TABLE_NAME, map17, new HashSet(0), new HashSet(0));
            TableInfo tableInfo34 = TableInfo.read(sQLiteConnection, DBTableConstants.DBSleepDataStatTable.DAY_TABLE_NAME);
            if (!tableInfo33.equals(tableInfo34)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSleepDayStat(com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat).\n Expected:\n" + tableInfo33 + "\n Found:\n" + tableInfo34);
            }
            HashMap map18 = new HashMap(16);
            map18.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map18.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 0, null, 1));
            map18.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map18.put(DBTableConstants.DBSleepDataStatTable.SLEEP_3_HOURS_BEFOR, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_3_HOURS_BEFOR, "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.DBSleepDataStatTable.SLEEP_IN_MINUTE, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_IN_MINUTE, "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_MINUTE, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_MINUTE, "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME, "INTEGER", true, 0, null, 1));
            map18.put("total_deep_sleep_time", new TableInfo.Column("total_deep_sleep_time", "INTEGER", true, 0, null, 1));
            map18.put("total_lightly_sleep_time", new TableInfo.Column("total_lightly_sleep_time", "INTEGER", true, 0, null, 1));
            map18.put("total_rem_time", new TableInfo.Column("total_rem_time", "INTEGER", true, 0, null, 1));
            map18.put("total_wake_up_time", new TableInfo.Column("total_wake_up_time", "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.DBSleepDataStatTable.WAKE_COUNT, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.WAKE_COUNT, "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.DBSleepDataStatTable.SLEEP_UNIT_DATA, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_UNIT_DATA, "TEXT", false, 0, null, 1));
            map18.put("source", new TableInfo.Column("source", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo35 = new TableInfo(DBTableConstants.DBSleepDataStatTable.DAY_MAIN_TABLE_NAME, map18, new HashSet(0), new HashSet(0));
            TableInfo tableInfo36 = TableInfo.read(sQLiteConnection, DBTableConstants.DBSleepDataStatTable.DAY_MAIN_TABLE_NAME);
            if (!tableInfo35.equals(tableInfo36)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSleepMainStat(com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepMainData).\n Expected:\n" + tableInfo35 + "\n Found:\n" + tableInfo36);
            }
            HashMap map19 = new HashMap(14);
            map19.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map19.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 0, null, 1));
            map19.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map19.put(DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP, "INTEGER", true, 3, null, 1));
            map19.put(DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP, "INTEGER", true, 4, null, 1));
            map19.put(DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME, "INTEGER", true, 0, null, 1));
            map19.put("total_deep_sleep_time", new TableInfo.Column("total_deep_sleep_time", "INTEGER", true, 0, null, 1));
            map19.put("total_lightly_sleep_time", new TableInfo.Column("total_lightly_sleep_time", "INTEGER", true, 0, null, 1));
            map19.put("total_rem_time", new TableInfo.Column("total_rem_time", "INTEGER", true, 0, null, 1));
            map19.put("total_wake_up_time", new TableInfo.Column("total_wake_up_time", "INTEGER", true, 0, null, 1));
            map19.put(DBTableConstants.DBSleepDataStatTable.WAKE_COUNT, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.WAKE_COUNT, "INTEGER", true, 0, null, 1));
            map19.put("device_type", new TableInfo.Column("device_type", "INTEGER", false, 0, null, 1));
            map19.put(DBTableConstants.DBSleepDataStatTable.SLEEP_UNIT_DATA, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.SLEEP_UNIT_DATA, "TEXT", false, 0, null, 1));
            map19.put("source", new TableInfo.Column("source", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo37 = new TableInfo(DBTableConstants.DBSleepDataStatTable.DAY_FRG_TABLE_NAME, map19, new HashSet(0), new HashSet(0));
            TableInfo tableInfo38 = TableInfo.read(sQLiteConnection, DBTableConstants.DBSleepDataStatTable.DAY_FRG_TABLE_NAME);
            if (!tableInfo37.equals(tableInfo38)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSleepDayFrgStat(com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayFrgData).\n Expected:\n" + tableInfo37 + "\n Found:\n" + tableInfo38);
            }
            HashMap map20 = new HashMap(6);
            map20.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map20.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 0, null, 1));
            map20.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 2, null, 1));
            map20.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 3, null, 1));
            map20.put("type", new TableInfo.Column("type", "INTEGER", true, 4, null, 1));
            map20.put(DBTableConstants.DBSleepDataStatTable.STAGE_SLEEP_END, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.STAGE_SLEEP_END, "INTEGER", true, 0, null, 1));
            TableInfo tableInfo39 = new TableInfo(DBTableConstants.DBSleepDataStatTable.DAY_PIECE_TABLE_NAME, map20, new HashSet(0), new HashSet(0));
            TableInfo tableInfo40 = TableInfo.read(sQLiteConnection, DBTableConstants.DBSleepDataStatTable.DAY_PIECE_TABLE_NAME);
            if (!tableInfo39.equals(tableInfo40)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSleepPiece(com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepPiece).\n Expected:\n" + tableInfo39 + "\n Found:\n" + tableInfo40);
            }
            HashMap map21 = new HashMap(7);
            map21.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map21.put("data_client", new TableInfo.Column("data_client", "TEXT", false, 0, null, 1));
            map21.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map21.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 2, null, 1));
            map21.put(DBCervicalSpineAction.DETECT_TYPE_DATA, new TableInfo.Column(DBCervicalSpineAction.DETECT_TYPE_DATA, "TEXT", false, 0, null, 1));
            map21.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map21.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo41 = new TableInfo(DBCervicalSpineAction.TABLE_NAME, map21, new HashSet(0), new HashSet(0));
            TableInfo tableInfo42 = TableInfo.read(sQLiteConnection, DBCervicalSpineAction.TABLE_NAME);
            if (!tableInfo41.equals(tableInfo42)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBCervicalSpineAction(com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpineAction).\n Expected:\n" + tableInfo41 + "\n Found:\n" + tableInfo42);
            }
            HashMap map22 = new HashMap(13);
            map22.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map22.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 2, null, 1));
            map22.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 0, null, 1));
            map22.put("data_client", new TableInfo.Column("data_client", "TEXT", false, 0, null, 1));
            map22.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map22.put(DBCervicalSpine.LOW_HEAD_SECONDS, new TableInfo.Column(DBCervicalSpine.LOW_HEAD_SECONDS, "INTEGER", true, 0, null, 1));
            map22.put(DBCervicalSpine.WEAR_SECONDS, new TableInfo.Column(DBCervicalSpine.WEAR_SECONDS, "INTEGER", true, 0, null, 1));
            map22.put(DBCervicalSpine.GOOD_SECONDS, new TableInfo.Column(DBCervicalSpine.GOOD_SECONDS, "INTEGER", true, 0, null, 1));
            map22.put(DBCervicalSpine.MILD_SECONDS, new TableInfo.Column(DBCervicalSpine.MILD_SECONDS, "INTEGER", true, 0, null, 1));
            map22.put(DBCervicalSpine.HEAVY_SECONDS, new TableInfo.Column(DBCervicalSpine.HEAVY_SECONDS, "INTEGER", true, 0, null, 1));
            map22.put(DBCervicalSpine.LOW_HEAD_PERCENT, new TableInfo.Column(DBCervicalSpine.LOW_HEAD_PERCENT, "INTEGER", true, 0, null, 1));
            map22.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map22.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo43 = new TableInfo(DBCervicalSpine.TABLE_NAME, map22, new HashSet(0), new HashSet(0));
            TableInfo tableInfo44 = TableInfo.read(sQLiteConnection, DBCervicalSpine.TABLE_NAME);
            if (!tableInfo43.equals(tableInfo44)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBCervicalSpine(com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpine).\n Expected:\n" + tableInfo43 + "\n Found:\n" + tableInfo44);
            }
            HashMap map23 = new HashMap(10);
            map23.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map23.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map23.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map23.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            map23.put("value", new TableInfo.Column("value", "REAL", false, 0, null, 1));
            map23.put(DBBloodSugar.TREND, new TableInfo.Column(DBBloodSugar.TREND, "INTEGER", true, 0, null, 1));
            map23.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map23.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map23.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map23.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo45 = new TableInfo(DBBloodSugar.TABLE_NAME, map23, new HashSet(0), new HashSet(0));
            TableInfo tableInfo46 = TableInfo.read(sQLiteConnection, DBBloodSugar.TABLE_NAME);
            if (!tableInfo45.equals(tableInfo46)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBBloodSugar(com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar).\n Expected:\n" + tableInfo45 + "\n Found:\n" + tableInfo46);
            }
            HashMap map24 = new HashMap(19);
            map24.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map24.put("data_client", new TableInfo.Column("data_client", "TEXT", false, 0, null, 1));
            map24.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map24.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map24.put("timezone", new TableInfo.Column("timezone", "TEXT", true, 0, null, 1));
            map24.put(DBBloodSugarStat.AVG, new TableInfo.Column(DBBloodSugarStat.AVG, "REAL", false, 0, null, 1));
            map24.put("min_value", new TableInfo.Column("min_value", "REAL", false, 0, null, 1));
            map24.put("max_value", new TableInfo.Column("max_value", "REAL", false, 0, null, 1));
            map24.put(DBBloodSugarStat.WARNING_COUNTS, new TableInfo.Column(DBBloodSugarStat.WARNING_COUNTS, "INTEGER", true, 0, null, 1));
            map24.put(DBBloodSugarStat.HIGH_COUNTS, new TableInfo.Column(DBBloodSugarStat.HIGH_COUNTS, "INTEGER", true, 0, null, 1));
            map24.put(DBBloodSugarStat.NORMAL_COUNTS, new TableInfo.Column(DBBloodSugarStat.NORMAL_COUNTS, "INTEGER", true, 0, null, 1));
            map24.put(DBBloodSugarStat.LOW_COUNTS, new TableInfo.Column(DBBloodSugarStat.LOW_COUNTS, "INTEGER", true, 0, null, 1));
            map24.put(DBBloodSugarStat.NORMAL_PERCENT, new TableInfo.Column(DBBloodSugarStat.NORMAL_PERCENT, "INTEGER", true, 0, null, 1));
            map24.put(DBBloodSugarStat.LOW_THRESHOLD, new TableInfo.Column(DBBloodSugarStat.LOW_THRESHOLD, "REAL", true, 0, null, 1));
            map24.put(DBBloodSugarStat.HIGH_THRESHOLD, new TableInfo.Column(DBBloodSugarStat.HIGH_THRESHOLD, "REAL", true, 0, null, 1));
            map24.put(DBBloodSugarStat.GOAL_ACHIEVED, new TableInfo.Column(DBBloodSugarStat.GOAL_ACHIEVED, "INTEGER", true, 0, null, 1));
            map24.put(DBBloodSugarStat.DEVICE_ACTIVE_TIMESTAMP, new TableInfo.Column(DBBloodSugarStat.DEVICE_ACTIVE_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map24.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map24.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo47 = new TableInfo(DBBloodSugarStat.TABLE_NAME, map24, new HashSet(0), new HashSet(0));
            TableInfo tableInfo48 = TableInfo.read(sQLiteConnection, DBBloodSugarStat.TABLE_NAME);
            if (!tableInfo47.equals(tableInfo48)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBBloodSugarStat(com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat).\n Expected:\n" + tableInfo47 + "\n Found:\n" + tableInfo48);
            }
            HashMap map25 = new HashMap(8);
            map25.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map25.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map25.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map25.put("type", new TableInfo.Column("type", "INTEGER", true, 3, null, 1));
            map25.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 4, null, 1));
            map25.put("value", new TableInfo.Column("value", "REAL", false, 0, null, 1));
            map25.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map25.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo49 = new TableInfo(DBBloodSugarWarning.TABLE_NAME, map25, new HashSet(0), new HashSet(0));
            TableInfo tableInfo50 = TableInfo.read(sQLiteConnection, DBBloodSugarWarning.TABLE_NAME);
            if (!tableInfo49.equals(tableInfo50)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBBloodSugarWarning(com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarWarning).\n Expected:\n" + tableInfo49 + "\n Found:\n" + tableInfo50);
            }
            HashMap map26 = new HashMap(10);
            map26.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map26.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 3, null, 1));
            map26.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 0, null, 1));
            map26.put(DBMenstrualCycle.STOP_TYPE, new TableInfo.Column(DBMenstrualCycle.STOP_TYPE, "INTEGER", true, 0, null, 1));
            map26.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map26.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map26.put("update_timestamp", new TableInfo.Column("update_timestamp", "INTEGER", true, 0, null, 1));
            map26.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map26.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map26.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo51 = new TableInfo(DBMenstrualCycle.TABLE_NAME, map26, new HashSet(0), new HashSet(0));
            TableInfo tableInfo52 = TableInfo.read(sQLiteConnection, DBMenstrualCycle.TABLE_NAME);
            if (!tableInfo51.equals(tableInfo52)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBMenstrualCycle(com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycle).\n Expected:\n" + tableInfo51 + "\n Found:\n" + tableInfo52);
            }
            HashMap map27 = new HashMap(10);
            map27.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map27.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map27.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map27.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map27.put("type", new TableInfo.Column("type", "INTEGER", true, 4, null, 1));
            map27.put("value", new TableInfo.Column("value", "INTEGER", false, 0, null, 1));
            map27.put("update_timestamp", new TableInfo.Column("update_timestamp", "INTEGER", true, 0, null, 1));
            map27.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map27.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map27.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo53 = new TableInfo(DBMenstrualCycleSymptom.TABLE_NAME, map27, new HashSet(0), new HashSet(0));
            TableInfo tableInfo54 = TableInfo.read(sQLiteConnection, DBMenstrualCycleSymptom.TABLE_NAME);
            if (!tableInfo53.equals(tableInfo54)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBMenstrualCycleSymptom(com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycleSymptom).\n Expected:\n" + tableInfo53 + "\n Found:\n" + tableInfo54);
            }
            HashMap map28 = new HashMap(11);
            map28.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map28.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map28.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map28.put(DBOvulation.OVULA_DATE, new TableInfo.Column(DBOvulation.OVULA_DATE, "INTEGER", true, 4, null, 1));
            map28.put(DBOvulation.OVULATION_PRE_TYPE, new TableInfo.Column(DBOvulation.OVULATION_PRE_TYPE, "INTEGER", true, 3, null, 1));
            map28.put(DBOvulation.OVULA_DATE_ALGOR_TIME, new TableInfo.Column(DBOvulation.OVULA_DATE_ALGOR_TIME, "INTEGER", true, 0, null, 1));
            map28.put(DBOvulation.OVULA_BEGIN_DATE, new TableInfo.Column(DBOvulation.OVULA_BEGIN_DATE, "INTEGER", true, 0, null, 1));
            map28.put(DBOvulation.OVULA_END_DATE, new TableInfo.Column(DBOvulation.OVULA_END_DATE, "INTEGER", true, 0, null, 1));
            map28.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map28.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map28.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo55 = new TableInfo(DBOvulation.TABLE_NAME, map28, new HashSet(0), new HashSet(0));
            TableInfo tableInfo56 = TableInfo.read(sQLiteConnection, DBOvulation.TABLE_NAME);
            if (!tableInfo55.equals(tableInfo56)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBOvulation(com.heytap.databaseengineservice.db.table.menstrualcycle.DBOvulation).\n Expected:\n" + tableInfo55 + "\n Found:\n" + tableInfo56);
            }
            HashMap map29 = new HashMap(12);
            map29.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map29.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 3, null, 1));
            map29.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 0, null, 1));
            map29.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map29.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map29.put("value", new TableInfo.Column("value", "INTEGER", true, 0, null, 1));
            map29.put("confidence", new TableInfo.Column("confidence", "INTEGER", true, 0, null, 1));
            map29.put("status", new TableInfo.Column("status", "INTEGER", true, 0, null, 1));
            map29.put(DBWristTemperature.BASE_LINE, new TableInfo.Column(DBWristTemperature.BASE_LINE, "INTEGER", true, 0, null, 1));
            map29.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map29.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map29.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo57 = new TableInfo(DBWristTemperature.TABLE_NAME, map29, new HashSet(0), new HashSet(0));
            TableInfo tableInfo58 = TableInfo.read(sQLiteConnection, DBWristTemperature.TABLE_NAME);
            if (!tableInfo57.equals(tableInfo58)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBWristTemperature(com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperature).\n Expected:\n" + tableInfo57 + "\n Found:\n" + tableInfo58);
            }
            HashMap map30 = new HashMap(15);
            map30.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map30.put("data_client", new TableInfo.Column("data_client", "TEXT", false, 0, null, 1));
            map30.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map30.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map30.put("timezone", new TableInfo.Column("timezone", "TEXT", true, 0, null, 1));
            map30.put(DBWristTemperatureStat.DAY_BASELINE_VALUE, new TableInfo.Column(DBWristTemperatureStat.DAY_BASELINE_VALUE, "INTEGER", true, 0, null, 1));
            map30.put("confidence", new TableInfo.Column("confidence", "INTEGER", true, 0, null, 1));
            map30.put("value", new TableInfo.Column("value", "INTEGER", true, 0, null, 1));
            map30.put("min_value", new TableInfo.Column("min_value", "INTEGER", true, 0, null, 1));
            map30.put("max_value", new TableInfo.Column("max_value", "INTEGER", true, 0, null, 1));
            map30.put("symptoms", new TableInfo.Column("symptoms", "INTEGER", true, 0, null, 1));
            map30.put(DBWristTemperatureStat.ACTIONS, new TableInfo.Column(DBWristTemperatureStat.ACTIONS, "INTEGER", true, 0, null, 1));
            map30.put("update_timestamp", new TableInfo.Column("update_timestamp", "INTEGER", true, 0, null, 1));
            map30.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map30.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo59 = new TableInfo(DBWristTemperatureStat.TABLE_NAME, map30, new HashSet(0), new HashSet(0));
            TableInfo tableInfo60 = TableInfo.read(sQLiteConnection, DBWristTemperatureStat.TABLE_NAME);
            if (!tableInfo59.equals(tableInfo60)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBWristTemperatureStat(com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat).\n Expected:\n" + tableInfo59 + "\n Found:\n" + tableInfo60);
            }
            HashMap map31 = new HashMap(12);
            map31.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", true, 3, null, 1));
            map31.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map31.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 4, null, 1));
            map31.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 5, null, 1));
            map31.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map31.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map31.put("sport_mode", new TableInfo.Column("sport_mode", "INTEGER", true, 6, null, 1));
            map31.put("type", new TableInfo.Column("type", "INTEGER", true, 7, null, 1));
            map31.put("value", new TableInfo.Column("value", "REAL", true, 0, null, 1));
            map31.put(DBSportMetadata.SPORT_NAME, new TableInfo.Column(DBSportMetadata.SPORT_NAME, "TEXT", false, 0, null, 1));
            map31.put(DBSportMetadata.ABNORMAL_TRACK, new TableInfo.Column(DBSportMetadata.ABNORMAL_TRACK, "INTEGER", true, 0, null, 1));
            map31.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            TableInfo tableInfo61 = new TableInfo(DBSportMetadata.TABLE_NAME, map31, new HashSet(0), new HashSet(0));
            TableInfo tableInfo62 = TableInfo.read(sQLiteConnection, DBSportMetadata.TABLE_NAME);
            if (!tableInfo61.equals(tableInfo62)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSportMetadata(com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata).\n Expected:\n" + tableInfo61 + "\n Found:\n" + tableInfo62);
            }
            HashMap map32 = new HashMap(9);
            map32.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map32.put("client_id", new TableInfo.Column("client_id", "TEXT", true, 2, null, 1));
            map32.put("date", new TableInfo.Column("date", "INTEGER", true, 3, null, 1));
            map32.put(DataCollection.FIELD, new TableInfo.Column(DataCollection.FIELD, "INTEGER", true, 4, null, 1));
            map32.put(DataCollection.BUSINESS, new TableInfo.Column(DataCollection.BUSINESS, "INTEGER", true, 5, null, 1));
            map32.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 0, null, 1));
            map32.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 0, null, 1));
            map32.put(DataCollection.COUNT, new TableInfo.Column(DataCollection.COUNT, "INTEGER", true, 0, null, 1));
            map32.put(DataCollection.CONTENT, new TableInfo.Column(DataCollection.CONTENT, "TEXT", true, 0, null, 1));
            TableInfo tableInfo63 = new TableInfo(DataCollection.TABLE_NAME, map32, new HashSet(0), new HashSet(0));
            TableInfo tableInfo64 = TableInfo.read(sQLiteConnection, DataCollection.TABLE_NAME);
            if (!tableInfo63.equals(tableInfo64)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBDataCollection(com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection).\n Expected:\n" + tableInfo63 + "\n Found:\n" + tableInfo64);
            }
            HashMap map33 = new HashMap(13);
            map33.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map33.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map33.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map33.put("record_start_timestamp", new TableInfo.Column("record_start_timestamp", "INTEGER", true, 0, null, 1));
            map33.put("record_end_timestamp", new TableInfo.Column("record_end_timestamp", "INTEGER", true, 0, null, 1));
            map33.put("total_signal_len", new TableInfo.Column("total_signal_len", "INTEGER", true, 0, null, 1));
            map33.put(DBSnoreOsaModel.CUR_FRAME_SNORE_NUM, new TableInfo.Column(DBSnoreOsaModel.CUR_FRAME_SNORE_NUM, "INTEGER", true, 0, null, 1));
            map33.put(DBSnoreOsaModel.LAST_FRAME_SNORE_NUM, new TableInfo.Column(DBSnoreOsaModel.LAST_FRAME_SNORE_NUM, "INTEGER", true, 0, null, 1));
            map33.put("features", new TableInfo.Column("features", "TEXT", false, 0, null, 1));
            map33.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map33.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map33.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map33.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo65 = new TableInfo(DBSnoreOsaModel.TABLE_NAME, map33, new HashSet(0), new HashSet(0));
            TableInfo tableInfo66 = TableInfo.read(sQLiteConnection, DBSnoreOsaModel.TABLE_NAME);
            if (!tableInfo65.equals(tableInfo66)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSnoreOsaModel(com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaModel).\n Expected:\n" + tableInfo65 + "\n Found:\n" + tableInfo66);
            }
            HashMap map34 = new HashMap(21);
            map34.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map34.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map34.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map34.put("record_start_timestamp", new TableInfo.Column("record_start_timestamp", "INTEGER", true, 0, null, 1));
            map34.put("record_end_timestamp", new TableInfo.Column("record_end_timestamp", "INTEGER", true, 0, null, 1));
            map34.put("result_code", new TableInfo.Column("result_code", "INTEGER", true, 0, null, 1));
            map34.put(DBSnoreOsaSummarize.AI, new TableInfo.Column(DBSnoreOsaSummarize.AI, "REAL", true, 0, null, 1));
            map34.put(DBSnoreOsaSummarize.REI, new TableInfo.Column(DBSnoreOsaSummarize.REI, "REAL", true, 0, null, 1));
            map34.put(DBSnoreOsaSummarize.SNORE_NUM, new TableInfo.Column(DBSnoreOsaSummarize.SNORE_NUM, "INTEGER", true, 0, null, 1));
            map34.put(DBSnoreOsaSummarize.VALID_SIGNAL_LEN, new TableInfo.Column(DBSnoreOsaSummarize.VALID_SIGNAL_LEN, "INTEGER", true, 0, null, 1));
            map34.put(DBSnoreOsaSummarize.SNORE_FREQ, new TableInfo.Column(DBSnoreOsaSummarize.SNORE_FREQ, "REAL", true, 0, null, 1));
            map34.put("total_signal_len", new TableInfo.Column("total_signal_len", "INTEGER", true, 0, null, 1));
            map34.put(DBSnoreOsaSummarize.MEAN_RESP_RATE, new TableInfo.Column(DBSnoreOsaSummarize.MEAN_RESP_RATE, "REAL", true, 0, null, 1));
            map34.put(DBSnoreOsaSummarize.SNORE_FEATURES, new TableInfo.Column(DBSnoreOsaSummarize.SNORE_FEATURES, "TEXT", false, 0, null, 1));
            map34.put(DBSnoreOsaSummarize.SILENCED_RATIO, new TableInfo.Column(DBSnoreOsaSummarize.SILENCED_RATIO, "INTEGER", true, 0, null, 1));
            map34.put(DBSnoreOsaSummarize.SILENCED_TIME, new TableInfo.Column(DBSnoreOsaSummarize.SILENCED_TIME, "INTEGER", true, 0, null, 1));
            map34.put(DBSnoreOsaSummarize.AUDIO_STATES, new TableInfo.Column(DBSnoreOsaSummarize.AUDIO_STATES, "INTEGER", true, 0, null, 1));
            map34.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map34.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map34.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map34.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo67 = new TableInfo(DBSnoreOsaSummarize.TABLE_NAME, map34, new HashSet(0), new HashSet(0));
            TableInfo tableInfo68 = TableInfo.read(sQLiteConnection, DBSnoreOsaSummarize.TABLE_NAME);
            if (!tableInfo67.equals(tableInfo68)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSnoreOsaSummarize(com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize).\n Expected:\n" + tableInfo67 + "\n Found:\n" + tableInfo68);
            }
            HashMap map35 = new HashMap(7);
            map35.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map35.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 3, null, 1));
            map35.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 0, null, 1));
            map35.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map35.put("value", new TableInfo.Column("value", "INTEGER", true, 0, null, 1));
            map35.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map35.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo69 = new TableInfo(DBSedentary.TABLE_NAME, map35, new HashSet(0), new HashSet(0));
            TableInfo tableInfo70 = TableInfo.read(sQLiteConnection, DBSedentary.TABLE_NAME);
            if (!tableInfo69.equals(tableInfo70)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSedentary(com.heytap.databaseengineservice.db.table.DBSedentary).\n Expected:\n" + tableInfo69 + "\n Found:\n" + tableInfo70);
            }
            HashMap map36 = new HashMap(6);
            map36.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map36.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map36.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map36.put(DBSleepRRInterval.DATA_LIST, new TableInfo.Column(DBSleepRRInterval.DATA_LIST, "TEXT", false, 0, null, 1));
            map36.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map36.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo71 = new TableInfo(DBSleepRRInterval.TABLE_NAME, map36, new HashSet(0), new HashSet(0));
            TableInfo tableInfo72 = TableInfo.read(sQLiteConnection, DBSleepRRInterval.TABLE_NAME);
            if (!tableInfo71.equals(tableInfo72)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSleepRRInterval(com.heytap.databaseengineservice.db.table.DBSleepRRInterval).\n Expected:\n" + tableInfo71 + "\n Found:\n" + tableInfo72);
            }
            HashMap map37 = new HashMap(9);
            map37.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map37.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map37.put(DBSleepAdvice.DATA_TIMESTAMP, new TableInfo.Column(DBSleepAdvice.DATA_TIMESTAMP, "INTEGER", true, 3, null, 1));
            map37.put(DBSleepAdvice.BEDTIME, new TableInfo.Column(DBSleepAdvice.BEDTIME, "INTEGER", true, 0, null, 1));
            map37.put(DBSleepAdvice.OUT_BEDTIME, new TableInfo.Column(DBSleepAdvice.OUT_BEDTIME, "INTEGER", true, 0, null, 1));
            map37.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
            map37.put(DBSleepAdvice.BURDEN, new TableInfo.Column(DBSleepAdvice.BURDEN, "INTEGER", true, 0, null, 1));
            map37.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map37.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo73 = new TableInfo(DBSleepAdvice.TABLE_NAME, map37, new HashSet(0), new HashSet(0));
            TableInfo tableInfo74 = TableInfo.read(sQLiteConnection, DBSleepAdvice.TABLE_NAME);
            if (!tableInfo73.equals(tableInfo74)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSleepAdvice(com.heytap.databaseengineservice.db.table.newsleep.DBSleepAdvice).\n Expected:\n" + tableInfo73 + "\n Found:\n" + tableInfo74);
            }
            HashMap map38 = new HashMap(10);
            map38.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map38.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map38.put("min_hr", new TableInfo.Column("min_hr", "INTEGER", true, 0, null, 1));
            map38.put("max_hr", new TableInfo.Column("max_hr", "INTEGER", true, 0, null, 1));
            map38.put("reasonable_range_low", new TableInfo.Column("reasonable_range_low", "INTEGER", true, 0, null, 1));
            map38.put("reasonable_range_high", new TableInfo.Column("reasonable_range_high", "INTEGER", true, 0, null, 1));
            map38.put(DBSleepHeartRateStat.WARNING_NUMBER, new TableInfo.Column(DBSleepHeartRateStat.WARNING_NUMBER, "INTEGER", true, 0, null, 1));
            map38.put("avg_sleep_heart_rate", new TableInfo.Column("avg_sleep_heart_rate", "INTEGER", true, 0, null, 1));
            map38.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map38.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo75 = new TableInfo(DBSleepHeartRateStat.TABLE_NAME, map38, new HashSet(0), new HashSet(0));
            TableInfo tableInfo76 = TableInfo.read(sQLiteConnection, DBSleepHeartRateStat.TABLE_NAME);
            if (!tableInfo75.equals(tableInfo76)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSleepHeartRateStat(com.heytap.databaseengineservice.db.table.newsleep.DBSleepHeartRateStat).\n Expected:\n" + tableInfo75 + "\n Found:\n" + tableInfo76);
            }
            HashMap map39 = new HashMap(9);
            map39.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map39.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map39.put("date", new TableInfo.Column("date", "INTEGER", true, 3, null, 1));
            map39.put("min", new TableInfo.Column("min", "INTEGER", true, 0, null, 1));
            map39.put("max", new TableInfo.Column("max", "INTEGER", true, 0, null, 1));
            map39.put("reasonable_range_low", new TableInfo.Column("reasonable_range_low", "INTEGER", true, 0, null, 1));
            map39.put("reasonable_range_high", new TableInfo.Column("reasonable_range_high", "INTEGER", true, 0, null, 1));
            map39.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map39.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo77 = new TableInfo(DBBreathRateStat.TABLE_NAME, map39, new HashSet(0), new HashSet(0));
            TableInfo tableInfo78 = TableInfo.read(sQLiteConnection, DBBreathRateStat.TABLE_NAME);
            if (!tableInfo77.equals(tableInfo78)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBBreathRateStat(com.heytap.databaseengineservice.db.table.newsleep.DBBreathRateStat).\n Expected:\n" + tableInfo77 + "\n Found:\n" + tableInfo78);
            }
            HashMap map40 = new HashMap(6);
            map40.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map40.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map40.put("date", new TableInfo.Column("date", "INTEGER", true, 3, null, 1));
            map40.put(HeartRateWarningBehavior.BEHAVIOR, new TableInfo.Column(HeartRateWarningBehavior.BEHAVIOR, "INTEGER", true, 4, null, 1));
            map40.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map40.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo79 = new TableInfo(HeartRateWarningBehavior.TABLE_NAME, map40, new HashSet(0), new HashSet(0));
            TableInfo tableInfo80 = TableInfo.read(sQLiteConnection, HeartRateWarningBehavior.TABLE_NAME);
            if (!tableInfo79.equals(tableInfo80)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHeartRateWarningBehavior(com.heytap.databaseengineservice.db.table.newsleep.DBHeartRateWarningBehavior).\n Expected:\n" + tableInfo79 + "\n Found:\n" + tableInfo80);
            }
            HashMap map41 = new HashMap(11);
            map41.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map41.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 3, null, 1));
            map41.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map41.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map41.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            map41.put("value", new TableInfo.Column("value", "INTEGER", true, 0, null, 1));
            map41.put("stress", new TableInfo.Column("stress", "INTEGER", true, 0, null, 1));
            map41.put("stress_state", new TableInfo.Column("stress_state", "INTEGER", true, 0, null, 1));
            map41.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map41.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map41.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo81 = new TableInfo(DBPhysicalMentalStatus.TABLE_NAME, map41, new HashSet(0), new HashSet(0));
            TableInfo tableInfo82 = TableInfo.read(sQLiteConnection, DBPhysicalMentalStatus.TABLE_NAME);
            if (!tableInfo81.equals(tableInfo82)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBPhysicalMentalStatus(com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus).\n Expected:\n" + tableInfo81 + "\n Found:\n" + tableInfo82);
            }
            HashMap map42 = new HashMap(27);
            map42.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map42.put("date", new TableInfo.Column("date", "INTEGER", true, 3, null, 1));
            map42.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map42.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map42.put(DBPhysicalMentalStat.AVG_HRV, new TableInfo.Column(DBPhysicalMentalStat.AVG_HRV, "INTEGER", true, 0, null, 1));
            map42.put("min_hrv", new TableInfo.Column("min_hrv", "INTEGER", true, 0, null, 1));
            map42.put("max_hrv", new TableInfo.Column("max_hrv", "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.AVG_STRESS, new TableInfo.Column(DBPhysicalMentalStat.AVG_STRESS, "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.MIN_STRESS, new TableInfo.Column(DBPhysicalMentalStat.MIN_STRESS, "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.MIN_STRESS_TIMESTAMP, new TableInfo.Column(DBPhysicalMentalStat.MIN_STRESS_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.MAX_STRESS, new TableInfo.Column(DBPhysicalMentalStat.MAX_STRESS, "INTEGER", true, 0, null, 1));
            map42.put("max_stress_timestamp", new TableInfo.Column("max_stress_timestamp", "INTEGER", true, 0, null, 1));
            map42.put("stress_state", new TableInfo.Column("stress_state", "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.BASELINE_LOW, new TableInfo.Column(DBPhysicalMentalStat.BASELINE_LOW, "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.BASELINE_MIDDLE, new TableInfo.Column(DBPhysicalMentalStat.BASELINE_MIDDLE, "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.BASELINE_HIGH, new TableInfo.Column(DBPhysicalMentalStat.BASELINE_HIGH, "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.BASE_HRV, new TableInfo.Column(DBPhysicalMentalStat.BASE_HRV, "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.AVG_SLEEP_HRV, new TableInfo.Column(DBPhysicalMentalStat.AVG_SLEEP_HRV, "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.MIN_SLEEP_HRV, new TableInfo.Column(DBPhysicalMentalStat.MIN_SLEEP_HRV, "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.MAX_SLEEP_HRV, new TableInfo.Column(DBPhysicalMentalStat.MAX_SLEEP_HRV, "INTEGER", true, 0, null, 1));
            map42.put("hrv_reasonable_range_low", new TableInfo.Column("hrv_reasonable_range_low", "INTEGER", true, 0, null, 1));
            map42.put("hrv_reasonable_range_high", new TableInfo.Column("hrv_reasonable_range_high", "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.AVG_RESTING_HEART_RATE, new TableInfo.Column(DBPhysicalMentalStat.AVG_RESTING_HEART_RATE, "INTEGER", true, 0, null, 1));
            map42.put(DBPhysicalMentalStat.STRESS_REMINDER, new TableInfo.Column(DBPhysicalMentalStat.STRESS_REMINDER, "INTEGER", true, 0, null, 1));
            map42.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map42.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map42.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo83 = new TableInfo(DBPhysicalMentalStat.TABLE_NAME, map42, new HashSet(0), new HashSet(0));
            TableInfo tableInfo84 = TableInfo.read(sQLiteConnection, DBPhysicalMentalStat.TABLE_NAME);
            if (!tableInfo83.equals(tableInfo84)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBPhysicalMentalStat(com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat).\n Expected:\n" + tableInfo83 + "\n Found:\n" + tableInfo84);
            }
            HashMap map43 = new HashMap(34);
            map43.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map43.put("date", new TableInfo.Column("date", "INTEGER", true, 3, null, 1));
            map43.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map43.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.LEVEL, new TableInfo.Column(DBPhysicalMentalAchievement.LEVEL, "INTEGER", true, 0, null, 1));
            map43.put("progress", new TableInfo.Column("progress", "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.PHYSICAL_MENTAL_AVG, new TableInfo.Column(DBPhysicalMentalAchievement.PHYSICAL_MENTAL_AVG, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.STATUS_LEVEL, new TableInfo.Column(DBPhysicalMentalAchievement.STATUS_LEVEL, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.VITALITY_AVG, new TableInfo.Column(DBPhysicalMentalAchievement.VITALITY_AVG, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.VITALITY_GOAL, new TableInfo.Column(DBPhysicalMentalAchievement.VITALITY_GOAL, "INTEGER", true, 0, null, 1));
            map43.put("step", new TableInfo.Column("step", "INTEGER", true, 0, null, 1));
            map43.put("step_goal", new TableInfo.Column("step_goal", "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.ACTIVITY_COUNT, new TableInfo.Column(DBPhysicalMentalAchievement.ACTIVITY_COUNT, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.ACTIVITY_COUNT_GOAL, new TableInfo.Column(DBPhysicalMentalAchievement.ACTIVITY_COUNT_GOAL, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.SLEEP_DURATION, new TableInfo.Column(DBPhysicalMentalAchievement.SLEEP_DURATION, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MIN, new TableInfo.Column(DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MIN, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MAX, new TableInfo.Column(DBPhysicalMentalAchievement.SLEEP_DURATION_GOAL_MAX, "INTEGER", true, 0, null, 1));
            map43.put("relax_duration", new TableInfo.Column("relax_duration", "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.RELAX_DURATION_GOAL, new TableInfo.Column(DBPhysicalMentalAchievement.RELAX_DURATION_GOAL, "INTEGER", true, 0, null, 1));
            map43.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map43.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map43.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.STATS_VERSION, new TableInfo.Column(DBPhysicalMentalAchievement.STATS_VERSION, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.SHOULD_SKIP_TODAY, new TableInfo.Column(DBPhysicalMentalAchievement.SHOULD_SKIP_TODAY, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.TODAY_SKIP_REASON, new TableInfo.Column(DBPhysicalMentalAchievement.TODAY_SKIP_REASON, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.SUNSHINE, new TableInfo.Column(DBPhysicalMentalAchievement.SUNSHINE, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.SUNSHINE_GOAL, new TableInfo.Column(DBPhysicalMentalAchievement.SUNSHINE_GOAL, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.REGULAR_BED_TIME, new TableInfo.Column(DBPhysicalMentalAchievement.REGULAR_BED_TIME, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.REGULAR_BED_TIME_GOAL, new TableInfo.Column(DBPhysicalMentalAchievement.REGULAR_BED_TIME_GOAL, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.EXERCISE, new TableInfo.Column(DBPhysicalMentalAchievement.EXERCISE, "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.EXERCISE_GOAL, new TableInfo.Column(DBPhysicalMentalAchievement.EXERCISE_GOAL, "INTEGER", true, 0, null, 1));
            map43.put("calorie", new TableInfo.Column("calorie", "INTEGER", true, 0, null, 1));
            map43.put("calorie_goal", new TableInfo.Column("calorie_goal", "INTEGER", true, 0, null, 1));
            map43.put(DBPhysicalMentalAchievement.TARGET_ITEM_DISPLAY, new TableInfo.Column(DBPhysicalMentalAchievement.TARGET_ITEM_DISPLAY, "TEXT", true, 0, null, 1));
            TableInfo tableInfo85 = new TableInfo(DBPhysicalMentalAchievement.TABLE_NAME, map43, new HashSet(0), new HashSet(0));
            TableInfo tableInfo86 = TableInfo.read(sQLiteConnection, DBPhysicalMentalAchievement.TABLE_NAME);
            if (!tableInfo85.equals(tableInfo86)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBPhysicalMentalAchievement(com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement).\n Expected:\n" + tableInfo85 + "\n Found:\n" + tableInfo86);
            }
            HashMap map44 = new HashMap(11);
            map44.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map44.put(DBHealthArchiveFile.CLIENT_FILE_ID, new TableInfo.Column(DBHealthArchiveFile.CLIENT_FILE_ID, "TEXT", true, 2, null, 1));
            map44.put("file_name", new TableInfo.Column("file_name", "TEXT", true, 0, null, 1));
            map44.put("doc_id", new TableInfo.Column("doc_id", "TEXT", true, 0, null, 1));
            map44.put("file_index", new TableInfo.Column("file_index", "INTEGER", true, 0, null, 1));
            map44.put(DBHealthArchiveFile.ORIGINAL_URI, new TableInfo.Column(DBHealthArchiveFile.ORIGINAL_URI, "TEXT", false, 0, null, 1));
            map44.put(DBHealthArchiveFile.LOCAL_PATH, new TableInfo.Column(DBHealthArchiveFile.LOCAL_PATH, "TEXT", false, 0, null, 1));
            map44.put(DBHealthArchiveFile.CROP_URI, new TableInfo.Column(DBHealthArchiveFile.CROP_URI, "TEXT", false, 0, null, 1));
            map44.put(DBHealthArchiveFile.ENHANCE_URI, new TableInfo.Column(DBHealthArchiveFile.ENHANCE_URI, "TEXT", false, 0, null, 1));
            map44.put(DBHealthArchiveFile.IMAGE_URI, new TableInfo.Column(DBHealthArchiveFile.IMAGE_URI, "TEXT", false, 0, null, 1));
            map44.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo87 = new TableInfo(DBHealthArchiveFile.TABLE_NAME, map44, new HashSet(0), new HashSet(0));
            TableInfo tableInfo88 = TableInfo.read(sQLiteConnection, DBHealthArchiveFile.TABLE_NAME);
            if (!tableInfo87.equals(tableInfo88)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHealthArchiveFile(com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveFile).\n Expected:\n" + tableInfo87 + "\n Found:\n" + tableInfo88);
            }
            HashMap map45 = new HashMap(26);
            map45.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map45.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
            map45.put("doc_id", new TableInfo.Column("doc_id", "TEXT", true, 2, null, 1));
            map45.put("file_source", new TableInfo.Column("file_source", "INTEGER", true, 0, null, 1));
            map45.put("type", new TableInfo.Column("type", "TEXT", false, 0, null, 1));
            map45.put(DBHealthArchiveRecord.ARCHIVE_TYPE, new TableInfo.Column(DBHealthArchiveRecord.ARCHIVE_TYPE, "INTEGER", true, 0, null, 1));
            map45.put("owner", new TableInfo.Column("owner", "TEXT", false, 0, null, 1));
            map45.put("age", new TableInfo.Column("age", "TEXT", false, 0, null, 1));
            map45.put("gender", new TableInfo.Column("gender", "TEXT", false, 0, null, 1));
            map45.put("institute", new TableInfo.Column("institute", "TEXT", false, 0, null, 1));
            map45.put("struct_data", new TableInfo.Column("struct_data", "TEXT", false, 0, null, 1));
            map45.put("client_file_list", new TableInfo.Column("client_file_list", "TEXT", false, 0, null, 1));
            map45.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 0, null, 1));
            map45.put("upload_timestamp", new TableInfo.Column("upload_timestamp", "INTEGER", true, 0, null, 1));
            map45.put("tag", new TableInfo.Column("tag", "INTEGER", true, 0, null, 1));
            map45.put("original_title", new TableInfo.Column("original_title", "TEXT", false, 0, null, 1));
            map45.put("simplify_title", new TableInfo.Column("simplify_title", "TEXT", false, 0, null, 1));
            map45.put("image_url", new TableInfo.Column("image_url", "TEXT", false, 0, null, 1));
            map45.put("analysis", new TableInfo.Column("analysis", "TEXT", false, 0, null, 1));
            map45.put("analysis_timestamp", new TableInfo.Column("analysis_timestamp", "INTEGER", true, 0, null, 1));
            map45.put("suggestion", new TableInfo.Column("suggestion", "TEXT", false, 0, null, 1));
            map45.put("guess_questions", new TableInfo.Column("guess_questions", "TEXT", false, 0, null, 1));
            map45.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map45.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map45.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
            map45.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo89 = new TableInfo("DBHealthArchiveRecord", map45, new HashSet(0), new HashSet(0));
            TableInfo tableInfo90 = TableInfo.read(sQLiteConnection, "DBHealthArchiveRecord");
            if (!tableInfo89.equals(tableInfo90)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHealthArchiveRecord(com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveRecord).\n Expected:\n" + tableInfo89 + "\n Found:\n" + tableInfo90);
            }
            HashMap map46 = new HashMap(33);
            map46.put("data_id", new TableInfo.Column("data_id", "INTEGER", true, 1, null, 1));
            map46.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 0, null, 1));
            map46.put("doc_id", new TableInfo.Column("doc_id", "TEXT", true, 0, null, 1));
            map46.put("file_index", new TableInfo.Column("file_index", "INTEGER", true, 0, null, 1));
            map46.put("body_system", new TableInfo.Column("body_system", "TEXT", false, 0, null, 1));
            map46.put("category", new TableInfo.Column("category", "TEXT", false, 0, null, 1));
            map46.put("owner", new TableInfo.Column("owner", "TEXT", false, 0, null, 1));
            map46.put("institute", new TableInfo.Column("institute", "TEXT", false, 0, null, 1));
            map46.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.UNIFORM_NAME, new TableInfo.Column(DBIndicatorStat.UNIFORM_NAME, "TEXT", false, 0, null, 1));
            map46.put("value", new TableInfo.Column("value", "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.UNIFORM_VALUE, new TableInfo.Column(DBIndicatorStat.UNIFORM_VALUE, "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.UNIT, new TableInfo.Column(DBIndicatorStat.UNIT, "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.UNIFORM_UNIT, new TableInfo.Column(DBIndicatorStat.UNIFORM_UNIT, "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.REFER, new TableInfo.Column(DBIndicatorStat.REFER, "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.UNIFORM_REFER_MAN, new TableInfo.Column(DBIndicatorStat.UNIFORM_REFER_MAN, "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.UNIFORM_REFER_WOMAN, new TableInfo.Column(DBIndicatorStat.UNIFORM_REFER_WOMAN, "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.REMIND, new TableInfo.Column(DBIndicatorStat.REMIND, "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.UNIFORM_REMIND, new TableInfo.Column(DBIndicatorStat.UNIFORM_REMIND, "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.VALUE_STATE, new TableInfo.Column(DBIndicatorStat.VALUE_STATE, "INTEGER", true, 0, null, 1));
            map46.put("type", new TableInfo.Column("type", "TEXT", false, 0, null, 1));
            map46.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 0, null, 1));
            map46.put(DBIndicatorStat.DESCRIPTION_URL, new TableInfo.Column(DBIndicatorStat.DESCRIPTION_URL, "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.SORT, new TableInfo.Column(DBIndicatorStat.SORT, "INTEGER", true, 0, null, 1));
            map46.put("uniform_value_type", new TableInfo.Column("uniform_value_type", "TEXT", false, 0, null, 1));
            map46.put(DBIndicatorStat.IS_UNIFORM, new TableInfo.Column(DBIndicatorStat.IS_UNIFORM, "INTEGER", true, 0, null, 1));
            map46.put("risk_rank", new TableInfo.Column("risk_rank", "INTEGER", true, 0, null, 1));
            map46.put("explain", new TableInfo.Column("explain", "TEXT", false, 0, null, 1));
            map46.put("data_extends", new TableInfo.Column("data_extends", "TEXT", false, 0, null, 1));
            map46.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map46.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map46.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
            map46.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new TableInfo.Index("idx_indicator_detail_ssoid_docid", false, Arrays.asList("ssoid", "doc_id"), Arrays.asList("ASC", "ASC")));
            hashSet2.add(new TableInfo.Index("idx_indicator_detail_doc_id", false, Arrays.asList("doc_id"), Arrays.asList("ASC")));
            TableInfo tableInfo91 = new TableInfo(DBIndicatorStat.TABLE_NAME, map46, hashSet, hashSet2);
            TableInfo tableInfo92 = TableInfo.read(sQLiteConnection, DBIndicatorStat.TABLE_NAME);
            if (!tableInfo91.equals(tableInfo92)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHealthIndicatorDetail(com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail).\n Expected:\n" + tableInfo91 + "\n Found:\n" + tableInfo92);
            }
            HashMap map47 = new HashMap(22);
            map47.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map47.put("indicator_name", new TableInfo.Column("indicator_name", "TEXT", true, 2, null, 1));
            map47.put("type", new TableInfo.Column("type", "TEXT", false, 0, null, 1));
            map47.put("body_system", new TableInfo.Column("body_system", "TEXT", false, 0, null, 1));
            map47.put("category", new TableInfo.Column("category", "TEXT", false, 0, null, 1));
            map47.put("trend_list", new TableInfo.Column("trend_list", "TEXT", true, 0, null, 1));
            map47.put("owner", new TableInfo.Column("owner", "TEXT", true, 3, null, 1));
            map47.put("state", new TableInfo.Column("state", "INTEGER", true, 0, null, 1));
            map47.put("uniform_value_type", new TableInfo.Column("uniform_value_type", "TEXT", false, 0, null, 1));
            map47.put("tag", new TableInfo.Column("tag", "INTEGER", true, 0, null, 1));
            map47.put(DBHealthIndicatorStat.TREND_TAG, new TableInfo.Column(DBHealthIndicatorStat.TREND_TAG, "TEXT", true, 0, null, 1));
            map47.put("analysis", new TableInfo.Column("analysis", "TEXT", false, 0, null, 1));
            map47.put("analysis_timestamp", new TableInfo.Column("analysis_timestamp", "INTEGER", true, 0, null, 1));
            map47.put("suggestion", new TableInfo.Column("suggestion", "TEXT", false, 0, null, 1));
            map47.put("guess_questions", new TableInfo.Column("guess_questions", "TEXT", false, 0, null, 1));
            map47.put("explain", new TableInfo.Column("explain", "TEXT", false, 0, null, 1));
            map47.put(DBHealthIndicatorStat.DATA_UPDATE_TIME, new TableInfo.Column(DBHealthIndicatorStat.DATA_UPDATE_TIME, "INTEGER", true, 0, null, 1));
            map47.put("data_extends", new TableInfo.Column("data_extends", "TEXT", false, 0, null, 1));
            map47.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map47.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map47.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
            map47.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo93 = new TableInfo("DBHealthIndicatorStat", map47, new HashSet(0), new HashSet(0));
            TableInfo tableInfo94 = TableInfo.read(sQLiteConnection, "DBHealthIndicatorStat");
            if (!tableInfo93.equals(tableInfo94)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHealthIndicatorStat(com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorStat).\n Expected:\n" + tableInfo93 + "\n Found:\n" + tableInfo94);
            }
            HashMap map48 = new HashMap(10);
            map48.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map48.put("indicator_name", new TableInfo.Column("indicator_name", "TEXT", true, 2, null, 1));
            map48.put(DBHealthIndicatorFocus.INDICATOR_DETAIL, new TableInfo.Column(DBHealthIndicatorFocus.INDICATOR_DETAIL, "TEXT", false, 0, null, 1));
            map48.put("owner", new TableInfo.Column("owner", "TEXT", false, 0, null, 1));
            map48.put(DBHealthIndicatorFocus.INDICATOR_SUMMARY, new TableInfo.Column(DBHealthIndicatorFocus.INDICATOR_SUMMARY, "TEXT", true, 0, null, 1));
            map48.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 0, null, 1));
            map48.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map48.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map48.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
            map48.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo95 = new TableInfo(DBHealthIndicatorFocus.TABLE_NAME, map48, new HashSet(0), new HashSet(0));
            TableInfo tableInfo96 = TableInfo.read(sQLiteConnection, DBHealthIndicatorFocus.TABLE_NAME);
            if (!tableInfo95.equals(tableInfo96)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHealthIndicatorFocus(com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorFocus).\n Expected:\n" + tableInfo95 + "\n Found:\n" + tableInfo96);
            }
            HashMap map49 = new HashMap(11);
            map49.put("data_id", new TableInfo.Column("data_id", "INTEGER", true, 1, null, 1));
            map49.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 0, null, 1));
            map49.put(DBHealthDiseaseRisk.DISEASE_TYPE, new TableInfo.Column(DBHealthDiseaseRisk.DISEASE_TYPE, "TEXT", true, 0, null, 1));
            map49.put("risk_rank", new TableInfo.Column("risk_rank", "TEXT", true, 0, null, 1));
            map49.put(DBHealthDiseaseRisk.AI_SUGGESTION, new TableInfo.Column(DBHealthDiseaseRisk.AI_SUGGESTION, "TEXT", false, 0, null, 1));
            map49.put(DBHealthDiseaseRisk.REFERENCES, new TableInfo.Column(DBHealthDiseaseRisk.REFERENCES, "TEXT", false, 0, null, 1));
            map49.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 0, null, 1));
            map49.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map49.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map49.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
            map49.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo97 = new TableInfo(DBHealthDiseaseRisk.TABLE_NAME, map49, new HashSet(0), new HashSet(0));
            TableInfo tableInfo98 = TableInfo.read(sQLiteConnection, DBHealthDiseaseRisk.TABLE_NAME);
            if (!tableInfo97.equals(tableInfo98)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHealthDiseaseRisk(com.heytap.databaseengineservice.db.table.healtharchives.DBHealthDiseaseRisk).\n Expected:\n" + tableInfo97 + "\n Found:\n" + tableInfo98);
            }
            HashMap map50 = new HashMap(18);
            map50.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map50.put("plan_id", new TableInfo.Column("plan_id", "INTEGER", true, 2, null, 1));
            map50.put("owner", new TableInfo.Column("owner", "TEXT", false, 0, null, 1));
            map50.put("doc_id", new TableInfo.Column("doc_id", "TEXT", false, 0, null, 1));
            map50.put("category", new TableInfo.Column("category", "TEXT", false, 0, null, 1));
            map50.put(DBHealthReviewPlan.TITLE, new TableInfo.Column(DBHealthReviewPlan.TITLE, "TEXT", false, 0, null, 1));
            map50.put("indicator_name", new TableInfo.Column("indicator_name", "TEXT", false, 0, null, 1));
            map50.put(DBHealthReviewPlan.DEPARTMENT, new TableInfo.Column(DBHealthReviewPlan.DEPARTMENT, "TEXT", false, 0, null, 1));
            map50.put(DBHealthReviewPlan.REVIEW_TIME, new TableInfo.Column(DBHealthReviewPlan.REVIEW_TIME, "INTEGER", true, 0, null, 1));
            map50.put(DBHealthReviewPlan.DESC, new TableInfo.Column(DBHealthReviewPlan.DESC, "TEXT", false, 0, null, 1));
            map50.put(DBHealthReviewPlan.CALENDAR_REMIND, new TableInfo.Column(DBHealthReviewPlan.CALENDAR_REMIND, "TEXT", false, 0, null, 1));
            map50.put("state", new TableInfo.Column("state", "INTEGER", true, 0, null, 1));
            map50.put("source", new TableInfo.Column("source", "INTEGER", true, 0, null, 1));
            map50.put(DBHealthReviewPlan.IGNORE_STATE, new TableInfo.Column(DBHealthReviewPlan.IGNORE_STATE, "INTEGER", true, 0, null, 1));
            map50.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map50.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map50.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
            map50.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo99 = new TableInfo(DBHealthReviewPlan.TABLE_NAME, map50, new HashSet(0), new HashSet(0));
            TableInfo tableInfo100 = TableInfo.read(sQLiteConnection, DBHealthReviewPlan.TABLE_NAME);
            if (!tableInfo99.equals(tableInfo100)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHealthReviewPlan(com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan).\n Expected:\n" + tableInfo99 + "\n Found:\n" + tableInfo100);
            }
            HashMap map51 = new HashMap(9);
            map51.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map51.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map51.put(DBExerciseLoad.TOTAL_EXERCISE_LOAD, new TableInfo.Column(DBExerciseLoad.TOTAL_EXERCISE_LOAD, "INTEGER", true, 0, null, 1));
            map51.put(DBExerciseLoad.ACUTE_FATIGUE_LOAD, new TableInfo.Column(DBExerciseLoad.ACUTE_FATIGUE_LOAD, "REAL", true, 0, null, 1));
            map51.put(DBExerciseLoad.CHRONIC_TRAINING_LOAD, new TableInfo.Column(DBExerciseLoad.CHRONIC_TRAINING_LOAD, "REAL", true, 0, null, 1));
            map51.put("reasonable_range_low", new TableInfo.Column("reasonable_range_low", "REAL", true, 0, null, 1));
            map51.put("reasonable_range_high", new TableInfo.Column("reasonable_range_high", "REAL", true, 0, null, 1));
            map51.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map51.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo101 = new TableInfo(DBExerciseLoad.TABLE_NAME, map51, new HashSet(0), new HashSet(0));
            TableInfo tableInfo102 = TableInfo.read(sQLiteConnection, DBExerciseLoad.TABLE_NAME);
            if (tableInfo101.equals(tableInfo102)) {
                return new RoomOpenDelegate.ValidationResult(true, null);
            }
            return new RoomOpenDelegate.ValidationResult(false, "DBExerciseLoad(com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseLoad).\n Expected:\n" + tableInfo101 + "\n Found:\n" + tableInfo102);
        }

        public final RoomOpenDelegate.ValidationResult b(@NonNull SQLiteConnection sQLiteConnection) {
            HashMap map = new HashMap(17);
            map.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 3, null, 1));
            map.put("sport_mode", new TableInfo.Column("sport_mode", "INTEGER", false, 0, null, 1));
            map.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
            map.put("value", new TableInfo.Column("value", "REAL", false, 0, null, 1));
            map.put(DBExerciseIntensity.RAW_EXERCISE_INTENSITY, new TableInfo.Column(DBExerciseIntensity.RAW_EXERCISE_INTENSITY, "INTEGER", false, 0, null, 1));
            map.put(DBExerciseIntensity.ALGO_EXERCISE_LOAD, new TableInfo.Column(DBExerciseIntensity.ALGO_EXERCISE_LOAD, "INTEGER", false, 0, null, 1));
            map.put(DBExerciseIntensity.ALGO_RESULT, new TableInfo.Column(DBExerciseIntensity.ALGO_RESULT, "INTEGER", false, 0, null, 1));
            map.put(DBExerciseIntensity.FLASH_ID, new TableInfo.Column(DBExerciseIntensity.FLASH_ID, "INTEGER", false, 0, null, 1));
            map.put(DBExerciseIntensity.MODIFY_SOURCE, new TableInfo.Column(DBExerciseIntensity.MODIFY_SOURCE, "INTEGER", false, 0, null, 1));
            map.put("update_timestamp", new TableInfo.Column("update_timestamp", "INTEGER", true, 0, null, 1));
            map.put(DBExerciseIntensity.SYNC_TO_DEVICE, new TableInfo.Column(DBExerciseIntensity.SYNC_TO_DEVICE, "INTEGER", true, 0, null, 1));
            map.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo(DBExerciseIntensity.TABLE_NAME, map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(sQLiteConnection, DBExerciseIntensity.TABLE_NAME);
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBExerciseIntensity(com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(10);
            map2.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map2.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map2.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map2.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map2.put(DBSunshineDetail.SUN_BATHING, new TableInfo.Column(DBSunshineDetail.SUN_BATHING, "INTEGER", true, 0, null, 1));
            map2.put(DBSunshineDetail.LIGHT_INTENSITY, new TableInfo.Column(DBSunshineDetail.LIGHT_INTENSITY, "INTEGER", true, 0, null, 1));
            map2.put("vitamin_d_ingestion", new TableInfo.Column("vitamin_d_ingestion", "INTEGER", true, 0, null, 1));
            map2.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map2.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map2.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo3 = new TableInfo(DBSunshineDetail.TABLE_NAME, map2, new HashSet(0), new HashSet(0));
            TableInfo tableInfo4 = TableInfo.read(sQLiteConnection, DBSunshineDetail.TABLE_NAME);
            if (!tableInfo3.equals(tableInfo4)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSunshineDetail(com.heytap.databaseengineservice.db.table.sunshine.DBSunshineDetail).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
            }
            HashMap map3 = new HashMap(15);
            map3.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map3.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map3.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map3.put("date", new TableInfo.Column("date", "INTEGER", true, 3, null, 1));
            map3.put("total_duration", new TableInfo.Column("total_duration", "INTEGER", true, 0, null, 1));
            map3.put(DBSunshineStat.TARGET_DURATION, new TableInfo.Column(DBSunshineStat.TARGET_DURATION, "INTEGER", true, 0, null, 1));
            map3.put(DBSunshineStat.VITAMIN_D, new TableInfo.Column(DBSunshineStat.VITAMIN_D, "INTEGER", true, 0, null, 1));
            map3.put("vitamin_d_ingestion", new TableInfo.Column("vitamin_d_ingestion", "INTEGER", true, 0, null, 1));
            map3.put(DBSunshineStat.VITAMIN_D_INGESTION_TIME, new TableInfo.Column(DBSunshineStat.VITAMIN_D_INGESTION_TIME, "INTEGER", true, 0, null, 1));
            map3.put(DBSunshineStat.AVG_V_D, new TableInfo.Column(DBSunshineStat.AVG_V_D, "INTEGER", true, 0, null, 1));
            map3.put(DBSunshineStat.GOAL_COMPLETE, new TableInfo.Column(DBSunshineStat.GOAL_COMPLETE, "INTEGER", true, 0, null, 1));
            map3.put(DBSunshineStat.FAVORITE_TIME, new TableInfo.Column(DBSunshineStat.FAVORITE_TIME, "INTEGER", true, 0, null, 1));
            map3.put(DBSunshineStat.SUNSHINE_TYPE, new TableInfo.Column(DBSunshineStat.SUNSHINE_TYPE, "INTEGER", true, 0, null, 1));
            map3.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map3.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo5 = new TableInfo(DBSunshineStat.TABLE_NAME, map3, new HashSet(0), new HashSet(0));
            TableInfo tableInfo6 = TableInfo.read(sQLiteConnection, DBSunshineStat.TABLE_NAME);
            if (!tableInfo5.equals(tableInfo6)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSunshineStat(com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
            }
            HashMap map4 = new HashMap(10);
            map4.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map4.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map4.put("client_model", new TableInfo.Column("client_model", "TEXT", false, 0, null, 1));
            map4.put(DBVitamin.VITAMIN_NAME_CODE, new TableInfo.Column(DBVitamin.VITAMIN_NAME_CODE, "INTEGER", true, 0, null, 1));
            map4.put(DBVitamin.DOSAGE, new TableInfo.Column(DBVitamin.DOSAGE, "INTEGER", true, 0, null, 1));
            map4.put("source", new TableInfo.Column("source", "INTEGER", true, 0, null, 1));
            map4.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map4.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map4.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map4.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo7 = new TableInfo(DBVitamin.TABLE_NAME, map4, new HashSet(0), new HashSet(0));
            TableInfo tableInfo8 = TableInfo.read(sQLiteConnection, DBVitamin.TABLE_NAME);
            if (!tableInfo7.equals(tableInfo8)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBVitamin(com.heytap.databaseengineservice.db.table.sunshine.DBVitamin).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
            }
            HashMap map5 = new HashMap(9);
            map5.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map5.put(DBThirdSportImportRecord.SPORT_CLIENT_ID_LIST, new TableInfo.Column(DBThirdSportImportRecord.SPORT_CLIENT_ID_LIST, "TEXT", true, 0, null, 1));
            map5.put("file_name", new TableInfo.Column("file_name", "TEXT", false, 0, null, 1));
            map5.put(DBThirdSportImportRecord.FILE_SIZE, new TableInfo.Column(DBThirdSportImportRecord.FILE_SIZE, "INTEGER", false, 0, null, 1));
            map5.put("file_source", new TableInfo.Column("file_source", "INTEGER", false, 0, null, 1));
            map5.put(DBThirdSportImportRecord.BATCH_ID, new TableInfo.Column(DBThirdSportImportRecord.BATCH_ID, "TEXT", false, 0, null, 1));
            map5.put(DBThirdSportImportRecord.FILE_TYPE, new TableInfo.Column(DBThirdSportImportRecord.FILE_TYPE, "TEXT", true, 3, null, 1));
            map5.put(DBThirdSportImportRecord.OPERATION_TIME, new TableInfo.Column(DBThirdSportImportRecord.OPERATION_TIME, "INTEGER", true, 2, null, 1));
            map5.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo9 = new TableInfo(DBThirdSportImportRecord.TABLE_NAME, map5, new HashSet(0), new HashSet(0));
            TableInfo tableInfo10 = TableInfo.read(sQLiteConnection, DBThirdSportImportRecord.TABLE_NAME);
            if (!tableInfo9.equals(tableInfo10)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBThirdSportImportRecord(com.heytap.databaseengineservice.db.table.thirdsportimport.DBThirdSportImportRecord).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
            }
            HashMap map6 = new HashMap(17);
            map6.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map6.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map6.put(DBStrengthTrainingAction.WORKOUT_START_TIME, new TableInfo.Column(DBStrengthTrainingAction.WORKOUT_START_TIME, "INTEGER", true, 3, null, 1));
            map6.put(DBStrengthTrainingAction.WORKOUT_TYPE, new TableInfo.Column(DBStrengthTrainingAction.WORKOUT_TYPE, "INTEGER", true, 4, null, 1));
            map6.put(DBStrengthTrainingAction.ACTION_INDEX, new TableInfo.Column(DBStrengthTrainingAction.ACTION_INDEX, "INTEGER", true, 5, null, 1));
            map6.put(DBStrengthTrainingAction.ACTION_ID, new TableInfo.Column(DBStrengthTrainingAction.ACTION_ID, "INTEGER", true, 6, null, 1));
            map6.put(DBStrengthTrainingAction.SET_INDEX, new TableInfo.Column(DBStrengthTrainingAction.SET_INDEX, "INTEGER", true, 7, null, 1));
            map6.put(DBStrengthTrainingAction.VALUE_UNIT_TYPE, new TableInfo.Column(DBStrengthTrainingAction.VALUE_UNIT_TYPE, "INTEGER", true, 0, null, 1));
            map6.put("value", new TableInfo.Column("value", "INTEGER", true, 0, null, 1));
            map6.put(DBStrengthTrainingAction.WEIGHT_TYPE, new TableInfo.Column(DBStrengthTrainingAction.WEIGHT_TYPE, "INTEGER", true, 0, null, 1));
            map6.put(DBStrengthTrainingAction.WEIGHT_VALUE, new TableInfo.Column(DBStrengthTrainingAction.WEIGHT_VALUE, "REAL", true, 0, null, 1));
            map6.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
            map6.put(DBStrengthTrainingAction.REST_DURATION, new TableInfo.Column(DBStrengthTrainingAction.REST_DURATION, "INTEGER", true, 0, null, 1));
            map6.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map6.put(DBStrengthTrainingAction.BREAKTHROUGH_TYPE, new TableInfo.Column(DBStrengthTrainingAction.BREAKTHROUGH_TYPE, "INTEGER", true, 0, null, 1));
            map6.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map6.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo11 = new TableInfo(DBStrengthTrainingAction.TABLE_NAME, map6, new HashSet(0), new HashSet(0));
            TableInfo tableInfo12 = TableInfo.read(sQLiteConnection, DBStrengthTrainingAction.TABLE_NAME);
            if (!tableInfo11.equals(tableInfo12)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBStrengthTrainingAction(com.heytap.databaseengineservice.db.table.gymstrengthtraining.DBStrengthTrainingAction).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
            }
            HashMap map7 = new HashMap(7);
            map7.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map7.put("data_client", new TableInfo.Column("data_client", "TEXT", true, 2, null, 1));
            map7.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 4, null, 1));
            map7.put("type", new TableInfo.Column("type", "INTEGER", true, 3, null, 1));
            map7.put("value", new TableInfo.Column("value", "INTEGER", true, 0, null, 1));
            map7.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map7.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo13 = new TableInfo(DBMetricData.TABLE_NAME, map7, new HashSet(0), new HashSet(0));
            TableInfo tableInfo14 = TableInfo.read(sQLiteConnection, DBMetricData.TABLE_NAME);
            if (tableInfo13.equals(tableInfo14)) {
                return new RoomOpenDelegate.ValidationResult(true, null);
            }
            return new RoomOpenDelegate.ValidationResult(false, "DBMetricData(com.heytap.databaseengineservice.db.table.metric.DBMetricData).\n Expected:\n" + tableInfo13 + "\n Found:\n" + tableInfo14);
        }

        @Override // androidx.room.RoomOpenDelegate
        public void createAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBDeviceInfo` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `device_name` TEXT, `device_type` INTEGER NOT NULL, `device_unique_id` TEXT, `firmware_version` TEXT, `hardware_version` TEXT, `manufacturer` TEXT, `model` TEXT, `device_sn` TEXT, `mac` TEXT, `micro_mac` TEXT, `ble_secret_metadata` TEXT, `sku` TEXT, `sku_code` TEXT, `market_name` TEXT, `sku_market_name` TEXT, `vaid` TEXT, `picture_id_image` TEXT, `node_id` TEXT, `project_id` TEXT, `board_id` TEXT, `ota_version` TEXT, `app_terminal_id` TEXT, `create_time` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `guid` TEXT)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSportDataDetail` (`_id` INTEGER NOT NULL, `client_data_id` TEXT, `ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `device_category` TEXT, `start_time` INTEGER NOT NULL, `end_time` INTEGER NOT NULL, `sport_mode` INTEGER NOT NULL, `steps` INTEGER NOT NULL, `distance` INTEGER NOT NULL, `calories` INTEGER NOT NULL, `altitude_offset` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `timezone` TEXT, `modified_time` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `data_version` INTEGER NOT NULL, `workout` INTEGER NOT NULL, `sedentary_state` INTEGER NOT NULL, `amount_of_exercise` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `start_time`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSportDataStat` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `client_data_id` TEXT, `ssoid` TEXT, `device_unique_id` TEXT, `start_time` INTEGER NOT NULL, `end_time` INTEGER NOT NULL, `date` INTEGER NOT NULL, `sport_mode` INTEGER NOT NULL, `total_steps` INTEGER NOT NULL, `total_distance` INTEGER NOT NULL, `total_calories` INTEGER NOT NULL, `total_altitude_offset` INTEGER NOT NULL, `total_duration` INTEGER NOT NULL, `total_workout_minutes` INTEGER NOT NULL, `total_fragmented_workout_count` INTEGER, `total_move_about_times` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `timezone` TEXT, `modified_time` INTEGER NOT NULL, `current_day_steps_goal` INTEGER NOT NULL, `steps_goal_complete` INTEGER NOT NULL, `current_day_calories_goal` INTEGER NOT NULL, `calories_goal_complete` INTEGER NOT NULL, `current_day_workout_goal` INTEGER NOT NULL DEFAULT 0, `workout_goal_complete` INTEGER NOT NULL DEFAULT 0, `current_day_move_about_times_goal` INTEGER NOT NULL DEFAULT 0, `move_about_times_goal_complete` INTEGER NOT NULL DEFAULT 0, `total_amount_of_exercise` INTEGER NOT NULL, `day_goal_complete` INTEGER NOT NULL, `sedentary_total_duration` INTEGER NOT NULL, `sedentary_counts` INTEGER NOT NULL, `total_static_cal` INTEGER NOT NULL, `mjk_total_calories_goal` INTEGER NOT NULL, `mjk_intake_calories_goal` INTEGER NOT NULL, `static_cal_source` INTEGER NOT NULL, `extension` TEXT, `updated` INTEGER NOT NULL, `update_timestamp` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBOneTimeSport` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `client_data_id` TEXT, `ssoid` TEXT, `device_unique_id` TEXT, `device_category` TEXT, `start_time` INTEGER NOT NULL, `end_time` INTEGER NOT NULL, `sport_mode` INTEGER NOT NULL, `app_source` INTEGER NOT NULL, `data` TEXT, `data_version` INTEGER NOT NULL, `meta_data` TEXT, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `timezone` TEXT, `modified_time` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `included_rhr` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBUserInfo` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ssoid` TEXT, `user_id` TEXT, `user_name` TEXT, `account_name` TEXT, `user_name_need_modify` INTEGER NOT NULL, `country` TEXT, `status` TEXT, `birthday` TEXT, `sex` TEXT, `upload_avatar` INTEGER NOT NULL, `avatar` TEXT, `height` TEXT, `weight` TEXT, `create_time` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_time` INTEGER NOT NULL, `guide_status` INTEGER NOT NULL, `age` INTEGER NOT NULL DEFAULT 0, `bloodPressureType` INTEGER NOT NULL DEFAULT 0)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBAccountInfo` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ssoid` TEXT, `token` TEXT, `create_time` INTEGER NOT NULL, `isLogin` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBUserGoalInfo` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ssoid` TEXT, `type` INTEGER NOT NULL, `value` TEXT, `dead_line` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_time` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBUserPreference` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ssoid` TEXT, `preference_key` TEXT, `preference_value` TEXT, `module` TEXT, `sync_status` INTEGER NOT NULL, `create_time` INTEGER NOT NULL, `modified_time` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBUserBoundDevice` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ssoid` TEXT, `device_unique_id` TEXT, `device_name` TEXT, `model` TEXT, `os_version` TEXT, `version_number` TEXT, `kernel_version` TEXT, `android_version` TEXT, `baseband_version` TEXT, `rom` TEXT, `operator` TEXT, `imei` TEXT, `eid` TEXT, `serial_number` TEXT, `wirelessLan_address` TEXT, `bluetooth_address` TEXT, `node_id` TEXT, `project_id` TEXT, `board_id` TEXT, `market_name` TEXT, `sku_market_name` TEXT, `vaid` TEXT, `ota_version` TEXT, `app_terminal_id` TEXT, `bind_time` INTEGER NOT NULL, `create_time` INTEGER NOT NULL, `guid` TEXT)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBOneTimeSportStat` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `client_data_id` TEXT, `ssoid` TEXT, `device_unique_id` TEXT, `start_time` INTEGER NOT NULL, `end_time` INTEGER NOT NULL, `date` INTEGER NOT NULL, `sport_mode` INTEGER NOT NULL, `total_steps` INTEGER NOT NULL, `total_distance` INTEGER NOT NULL, `total_calories` INTEGER NOT NULL, `total_duration` INTEGER NOT NULL, `max_duration` INTEGER NOT NULL, `total_altitude_offset` INTEGER NOT NULL, `total_counts` INTEGER NOT NULL, `total_abnormal_counts` INTEGER NOT NULL, `fastest_pace` INTEGER NOT NULL, `longest_distance` INTEGER NOT NULL, `ox_max` INTEGER NOT NULL, `british_fastest_pace` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `timezone` TEXT, `modified_time` INTEGER NOT NULL, `updated` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBTrackTemp` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `client_data_id` TEXT, `ssoid` TEXT, `device_unique_id` TEXT, `device_category` TEXT, `start_time` INTEGER NOT NULL, `end_time` INTEGER NOT NULL, `sport_mode` INTEGER NOT NULL, `data` TEXT, `data_version` INTEGER NOT NULL, `meta_data` TEXT, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `timezone` TEXT, `modified_time` INTEGER NOT NULL, `updated` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHeartRate` (`_id` INTEGER NOT NULL, `client_data_id` TEXT, `ssoid` TEXT NOT NULL, `device_type` INTEGER, `device_unique_id` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `heart_rate_type` INTEGER NOT NULL, `heart_rate_value` INTEGER NOT NULL, `reliability` INTEGER, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `data_created_timestamp`, `heart_rate_type`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHeartRateDataStatTable` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `client_data_id` TEXT, `ssoid` TEXT, `device_unique_id` TEXT, `date` INTEGER NOT NULL, `timezone` TEXT, `max_hr` INTEGER NOT NULL, `min_hr` INTEGER NOT NULL, `average_hr` INTEGER NOT NULL, `rest_hr` INTEGER NOT NULL, `walk_avg_hr` INTEGER NOT NULL, `sleep_base_hr` INTEGER NOT NULL, `metadata` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSleepTable` (`_id` INTEGER NOT NULL, `client_data_id` TEXT, `ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `start_time` INTEGER NOT NULL, `end_time` INTEGER NOT NULL, `sleep_type` INTEGER NOT NULL, `sleep_state` INTEGER NOT NULL, `alg_origin_state` INTEGER NOT NULL, `metadata` TEXT, `data_version` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `device_type` INTEGER, PRIMARY KEY(`ssoid`, `device_unique_id`, `start_time`, `sleep_type`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSleepDataStatTable` (`_id` INTEGER NOT NULL, `client_data_id` TEXT, `ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `date` INTEGER NOT NULL, `timezone` TEXT, `fall_asleep` INTEGER NOT NULL, `sleep_out` INTEGER NOT NULL, `total_sleep_time` INTEGER NOT NULL, `total_deep_sleep_time` INTEGER NOT NULL, `total_lightly_sleep_time` INTEGER NOT NULL, `total_rem_time` INTEGER NOT NULL, `total_wake_up_time` INTEGER NOT NULL, `sleep_score` INTEGER, `checked_sleep_score` INTEGER, `metadata` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBFitPlan` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ssoid` TEXT, `plan_id` TEXT, `plan_name` TEXT, `plan_detail` TEXT, `last_train_time` INTEGER NOT NULL, `number` INTEGER NOT NULL, `train_type` INTEGER NOT NULL, `finished_course` TEXT, `total_calorie` INTEGER NOT NULL, `difficulty_level` INTEGER NOT NULL, `theory_calorie` INTEGER NOT NULL, `total_duration` INTEGER NOT NULL, `theory_duration` INTEGER NOT NULL, `image_url_detail` TEXT, `image_url_list` TEXT, `image_url_joined` TEXT, `join_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `modified_time` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBFitCourse` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ssoid` TEXT, `course_id` TEXT, `course_name` TEXT, `course_detail` TEXT, `last_train_time` INTEGER NOT NULL, `type` INTEGER NOT NULL, `finish_number` INTEGER NOT NULL, `number` INTEGER NOT NULL, `train_type` INTEGER NOT NULL, `total_calorie` INTEGER NOT NULL, `difficulty_level` INTEGER NOT NULL, `theory_calorie` INTEGER NOT NULL, `total_duration` INTEGER NOT NULL, `theory_duration` INTEGER NOT NULL, `image_url_share` TEXT, `image_url_thumb` TEXT, `image_url_record` TEXT, `join_time` INTEGER NOT NULL, `modified_time` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBECGRecord` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `client_data_id` TEXT, `ssoid` TEXT, `device_unique_id` TEXT, `start_time_stamp` INTEGER NOT NULL, `end_time_stamp` INTEGER NOT NULL, `ecg_id` TEXT, `hand` INTEGER NOT NULL, `data` TEXT, `ppg_data` TEXT, `aac_data` TEXT, `ecg_start_timestamp` INTEGER NOT NULL, `aac_start_timestamp` INTEGER NOT NULL, `version` INTEGER NOT NULL, `avg_heart_rate` INTEGER NOT NULL, `max_heart_rate` INTEGER NOT NULL, `device_version` INTEGER NOT NULL, `expert_interpretation` TEXT, `algorithmsAnalyzeResult` TEXT, `expertState` INTEGER NOT NULL, `reportId` TEXT, `serviceApplyId` TEXT, `personState` TEXT, `ecg_app_version` TEXT, `app_version` TEXT, `user_info` TEXT, `ecg_result_id` TEXT, `ecg_result_name` TEXT, `symptoms` TEXT, `source` INTEGER, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_time_stamp` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBPhysicalFitness` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `client_data_id` TEXT, `user_workout_id` INTEGER NOT NULL, `ssoid` TEXT, `type_id` TEXT, `stamina_level` REAL NOT NULL, `heytap_level` REAL NOT NULL, `stamina_change` REAL NOT NULL, `aerobic_level` REAL NOT NULL, `anaerobic_level` REAL NOT NULL, `heart_rate_max` INTEGER NOT NULL, `heart_rate_avg` INTEGER NOT NULL, `heart_rate_min` INTEGER NOT NULL, `stamina_aerobic_max_use` INTEGER NOT NULL, `stamina_end` INTEGER NOT NULL, `stamina_aerobic_end` INTEGER NOT NULL, `vo2_max` REAL NOT NULL, `training_effect_aerobic` REAL NOT NULL, `distance_km_max` REAL NOT NULL, `prev_aerobic_ptc` REAL NOT NULL, `prev_anaerobic_ptc` REAL NOT NULL, `checksum` TEXT, `checksum_01` TEXT, `modified_Time_stamp` INTEGER NOT NULL, `workout_status` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBBloodOxygenSaturation` (`_id` INTEGER NOT NULL, `client_data_id` TEXT, `ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `blood_oxygen_saturation_type` INTEGER NOT NULL, `blood_oxygen_saturation_value` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `data_created_timestamp`, `blood_oxygen_saturation_type`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBBloodOxygenSaturationDataStat` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `client_data_id` TEXT, `ssoid` TEXT, `device_unique_id` TEXT, `date` INTEGER NOT NULL, `timezone` TEXT, `max_blood_oxygen_saturation` INTEGER NOT NULL, `min_blood_oxygen_saturation` INTEGER NOT NULL, `average_blood_oxygen_saturation` INTEGER NOT NULL, `blood_oxygen_saturation_drop` INTEGER NOT NULL, `low_blood_oxygen_saturation_total_time` INTEGER NOT NULL, `low_blood_oxygen_saturation_day` INTEGER NOT NULL, `metadata` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHealthOriginData` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `client_data_id` TEXT, `ssoid` TEXT, `device_unique_id` TEXT, `device_category` TEXT, `start_time` INTEGER NOT NULL, `end_time` INTEGER NOT NULL, `data_type` INTEGER NOT NULL, `data` TEXT, `metadata` TEXT, `version` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `del` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSpaceInfo` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `strategy_code` TEXT, `container_type` INTEGER NOT NULL, `container_code` TEXT, `page_code` TEXT, `card_code` TEXT, `container_title` TEXT, `more_title` TEXT, `more_jumpUrl` TEXT, `display_startTime` INTEGER NOT NULL, `display_endTime` INTEGER NOT NULL, `priority` INTEGER NOT NULL, `materielList` TEXT)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBStressTable` (`_id` INTEGER NOT NULL, `client_data_id` TEXT, `ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `device_name` TEXT, `data_created_timestamp` INTEGER NOT NULL, `stress_type` INTEGER NOT NULL, `stress_value` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `sdnn` INTEGER, `rmssd` INTEGER, PRIMARY KEY(`ssoid`, `device_unique_id`, `data_created_timestamp`, `stress_type`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBStressDataStatTable` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `client_data_id` TEXT, `ssoid` TEXT, `device_unique_id` TEXT, `date` INTEGER NOT NULL, `timezone` TEXT, `max_hr` INTEGER NOT NULL, `min_hr` INTEGER NOT NULL, `average_hr` INTEGER NOT NULL, `max_stress_timestamp` INTEGER NOT NULL, `relax_stress_total_time` INTEGER NOT NULL, `normal_stress_total_time` INTEGER NOT NULL, `middle_stress_total_time` INTEGER NOT NULL, `high_stress_total_time` INTEGER NOT NULL, `metadata` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBFamilyMemberInfoTable` (`ssoid` TEXT NOT NULL, `user_name` TEXT, `sub_account` INTEGER NOT NULL, `user_tag_id` TEXT NOT NULL, `deleted` INTEGER NOT NULL, `sex` TEXT, `height` TEXT, `birthday` TEXT, `avatar` TEXT, `last_weight` INTEGER NOT NULL, `created_timestamp` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `user_tag_id`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBWeightBodyFatTable` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `sn` TEXT, `open_id` TEXT, `bind_channel` INTEGER NOT NULL, `resistance` TEXT, `measurement_timestamp` INTEGER NOT NULL, `sub_account` INTEGER NOT NULL, `user_tag_id` TEXT NOT NULL, `old_user_tag_id` TEXT NOT NULL, `deleted` INTEGER NOT NULL, `weight` TEXT, `weight_id` TEXT NOT NULL, `bmi` TEXT, `weight_status` INTEGER NOT NULL, `body_style_text` TEXT, `body_advice_text` TEXT, `metadata` TEXT, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `user_tag_id`, `weight_id`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBWeightGoal` (`ssoid` TEXT NOT NULL, `user_tag_id` TEXT NOT NULL, `effective_date` INTEGER NOT NULL, `initial_weight_g` INTEGER NOT NULL, `target_weight_g` INTEGER NOT NULL, `expected_achieve_date` INTEGER NOT NULL, `created_at` INTEGER NOT NULL, `goal_direction` INTEGER NOT NULL, `latest_weight_g` INTEGER NOT NULL, `latest_weight_timestamp` INTEGER NOT NULL, `state` INTEGER NOT NULL, `actual_end_date` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `user_tag_id`, `created_at`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHeartRateWarning` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `client_data_id` TEXT, `ssoid` TEXT, `device_unique_id` TEXT, `warning_type` INTEGER NOT NULL, `warning_heart_rate_type` INTEGER NOT NULL, `min_heart_rate` INTEGER NOT NULL, `max_heart_rate` INTEGER NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `min_heart_rate_threshold` INTEGER NOT NULL, `max_heart_rate_threshold` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBThirdPartFitCourse` (`ssoid` TEXT NOT NULL, `course_id` TEXT NOT NULL, `course_source` INTEGER NOT NULL, `course_name` TEXT, `course_detail` TEXT, `total_duration` INTEGER NOT NULL, `total_calorie` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, `deleted_timestamp` INTEGER NOT NULL, `last_train_time` INTEGER NOT NULL, `finish_number` INTEGER NOT NULL, `sport_mode` INTEGER NOT NULL, `difficulty_level` INTEGER NOT NULL, `theory_calorie` INTEGER NOT NULL, `theory_duration` INTEGER NOT NULL, `image_url_thumb` TEXT, `extension` TEXT, `join_time` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `course_id`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBBloodPressure` (`ssoid` TEXT NOT NULL, `manufacturer` INTEGER NOT NULL, `model` TEXT, `device_unique_id` TEXT NOT NULL, `measure_timestamp` INTEGER NOT NULL, `bp_type` INTEGER NOT NULL, `systolic` INTEGER NOT NULL, `diastolic` INTEGER NOT NULL, `pulse` INTEGER NOT NULL, `arrhythmia_flg` INTEGER NOT NULL, `bm_flg` INTEGER NOT NULL, `cws_flg` INTEGER NOT NULL, `evaluation` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, `collect_exception_type` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `measure_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBBloodPressureStat` (`ssoid` TEXT NOT NULL, `date` INTEGER NOT NULL, `bp_type` INTEGER NOT NULL, `max_systolic` INTEGER NOT NULL, `min_systolic` INTEGER NOT NULL, `avg_systolic` INTEGER NOT NULL DEFAULT 0, `max_diastolic` INTEGER NOT NULL, `min_diastolic` INTEGER NOT NULL, `avg_diastolic` INTEGER NOT NULL DEFAULT 0, `normal_times` INTEGER NOT NULL, `high_normal_times` INTEGER NOT NULL DEFAULT 0, `mild_hypertension_times` INTEGER NOT NULL DEFAULT 0, `moderate_hypertension_times` INTEGER NOT NULL DEFAULT 0, `severe_hypertension_times` INTEGER NOT NULL DEFAULT 0, `high_times` INTEGER NOT NULL, `low_times` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `date`, `bp_type`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHearingHealthTable` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `device_name` TEXT, `data_created_timestamp` INTEGER NOT NULL, `db_value` REAL NOT NULL, `duration` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `extension` TEXT, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `data_created_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHearingHealthStatTable` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT, `date` INTEGER NOT NULL, `timezone` TEXT, `max_value` REAL NOT NULL, `min_value` REAL NOT NULL, `average_value` REAL NOT NULL, `exposure` REAL NOT NULL, `total_duration` INTEGER NOT NULL, `extension` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBPhysiqueMeasureDetail` (`ssoid` TEXT NOT NULL, `gender` INTEGER NOT NULL, `age_range` INTEGER NOT NULL, `device_unique_id` TEXT, `train_time` INTEGER NOT NULL, `train_id` INTEGER NOT NULL, `evaluation_name` TEXT, `train_parent_id` INTEGER NOT NULL, `train_result` INTEGER NOT NULL, `train_evaluation` INTEGER NOT NULL, `train_rank` REAL NOT NULL, `train_score` INTEGER NOT NULL, `last_score` INTEGER NOT NULL, `extension` TEXT, `update_timestamp` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `train_parent_id`, `train_time`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBPhysiqueMeasureAll` (`ssoid` TEXT NOT NULL, `gender` INTEGER NOT NULL, `age_range` INTEGER NOT NULL, `train_time` INTEGER NOT NULL, `train_result` INTEGER NOT NULL, `train_evaluation` INTEGER NOT NULL, `train_rank` REAL NOT NULL, `train_score` INTEGER NOT NULL, `last_score` INTEGER NOT NULL, `complete_count` INTEGER NOT NULL, `train_conclusion` TEXT, `extension` TEXT, `update_timestamp` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `train_time`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBRelax` (`client_data_id` TEXT, `ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `start_timestamp` INTEGER NOT NULL, `relax_duration` INTEGER NOT NULL, `max_hr` INTEGER NOT NULL, `min_hr` INTEGER NOT NULL, `stress_value` INTEGER NOT NULL, `physical_mental` INTEGER, `physical_mental_state` INTEGER, `type` INTEGER NOT NULL, `sub_type` INTEGER NOT NULL, `hr_detail` TEXT, `version` INTEGER NOT NULL, `extension` TEXT, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBRelaxStat` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ssoid` TEXT NOT NULL, `date` INTEGER NOT NULL, `timezone` TEXT, `type` INTEGER NOT NULL, `total_duration` INTEGER NOT NULL, `total_counts` INTEGER NOT NULL, `extension` TEXT, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBOsaResult` (`ssoid` TEXT NOT NULL, `date` INTEGER NOT NULL, `timezone` TEXT, `first_sleep_time` INTEGER NOT NULL, `last_sleep_time` INTEGER NOT NULL, `first_spo2_time` INTEGER NOT NULL, `last_spo2_time` INTEGER NOT NULL, `first_hrv_time` INTEGER NOT NULL, `last_hrv_time` INTEGER NOT NULL, `first_snore_info_time` INTEGER NOT NULL, `last_snore_info_time` INTEGER NOT NULL, `record_time_interval` TEXT, `osa_level` INTEGER NOT NULL, `snore_result_bean` TEXT, `typical_fragment` TEXT, `typical_fragment_num` INTEGER NOT NULL, `osa_feature` TEXT, `sleep_breath_type` INTEGER NOT NULL, `invalid_spo2_ratio` INTEGER NOT NULL, `snore_ratio` INTEGER NOT NULL, `extension` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `version` INTEGER NOT NULL, `snore_file_id_list` TEXT, `ahi` REAL, `from_type` INTEGER NOT NULL, `silenced_ratio` INTEGER NOT NULL, `silenced_time` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `date`, `version`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSnoreDbBuff` (`ssoid` TEXT NOT NULL, `date` INTEGER NOT NULL, `timezone` TEXT, `utc_timestamp` INTEGER NOT NULL, `mode` INTEGER NOT NULL, `second_db_value` REAL NOT NULL, `snore_db_start_time` INTEGER NOT NULL, `snore_max_db` REAL NOT NULL, `snore_min_db` REAL NOT NULL, `snore_mean_db` REAL NOT NULL, `snore_num` INTEGER NOT NULL, `extension` TEXT, PRIMARY KEY(`ssoid`, `utc_timestamp`, `mode`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSnoreResult` (`ssoid` TEXT NOT NULL, `date` INTEGER NOT NULL, `timezone` TEXT, `snore_db_buff` TEXT, `snore_db_buff_len` INTEGER NOT NULL, `snore_mean_db` REAL NOT NULL, `snore_max_db` REAL NOT NULL, `snore_sum_time` INTEGER NOT NULL, `snore_sum_num` INTEGER NOT NULL, `extension` TEXT, PRIMARY KEY(`ssoid`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBTypicalFragment` (`ssoid` TEXT NOT NULL, `date` INTEGER NOT NULL, `timezone` TEXT, `snore_start_timestamp` INTEGER NOT NULL, `snore_end_timestamp` INTEGER NOT NULL, `spo2_start_time` INTEGER NOT NULL, `spo2_end_time` INTEGER NOT NULL, `mode` INTEGER NOT NULL, `weighted` INTEGER NOT NULL, `snore_num` INTEGER NOT NULL, `snore_max_db` REAL, `snore_min_db` REAL, `source` INTEGER NOT NULL, `extension` TEXT, PRIMARY KEY(`ssoid`, `mode`, `snore_start_timestamp`, `spo2_start_time`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSnoreDbFileInfo` (`ssoid` TEXT NOT NULL, `date` INTEGER NOT NULL, `timezone` TEXT, `file_name` TEXT, `file_path` TEXT NOT NULL, `client_file_id` TEXT, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `type` INTEGER NOT NULL, `source` INTEGER NOT NULL, `version` INTEGER NOT NULL, `extension` TEXT, `sync_status` INTEGER NOT NULL, `display` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `file_path`, `start_timestamp`, `end_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHrvTable` (`client_data_id` TEXT, `ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `hrv_type` INTEGER NOT NULL, `hrv_value` INTEGER NOT NULL, `metadata` TEXT, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `start_timestamp`, `hrv_type`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBAtrialFibrilDetail` (`client_data_id` TEXT, `ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `atrial_fibril_status` INTEGER NOT NULL, `reliability` INTEGER NOT NULL, `warn_flag` INTEGER NOT NULL, `metadata` TEXT, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `data_created_timestamp`, `warn_flag`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBAtrialFibrilWarn` (`client_data_id` TEXT, `ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `atrial_fibril_status` INTEGER NOT NULL, `reliability` INTEGER NOT NULL, `warn_flag` INTEGER NOT NULL DEFAULT 0, `metadata` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `data_created_timestamp`, `atrial_fibril_status`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBTumbleRecord` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `state` INTEGER NOT NULL, `metadata` TEXT, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `data_created_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBUserVirtualAccount` (`ssoid` TEXT NOT NULL, `virtual_ssoid` TEXT NOT NULL, `real_ssoid` TEXT, `device_name` TEXT, `device_unique_id` TEXT NOT NULL, `nick_name` TEXT, `bind_status` INTEGER NOT NULL, `create_timestamp` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `virtual_ssoid`, `device_unique_id`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBTrackMetadata` (`avg_pace` INTEGER NOT NULL, `best_pace` INTEGER NOT NULL, `avg_hr` INTEGER NOT NULL, `max_hr` INTEGER NOT NULL, `min_hr` INTEGER NOT NULL, `avg_step_rate` INTEGER NOT NULL, `best_step_rate` INTEGER NOT NULL, `total_distance` INTEGER NOT NULL, `total_calories` INTEGER NOT NULL, `total_steps` INTEGER NOT NULL, `total_time` INTEGER NOT NULL, `total_climb` INTEGER NOT NULL, `sport_name` TEXT, `abnormal_track` INTEGER NOT NULL, `max_vo2` REAL NOT NULL, `ssoid` TEXT NOT NULL, `sport_mode` INTEGER NOT NULL, `device_unique_id` TEXT NOT NULL, `device_category` TEXT NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `client_data_id` TEXT NOT NULL, `date` INTEGER NOT NULL, `timezone` TEXT, `run_extra` TEXT, `extension` TEXT, `strength_training_extra` TEXT, PRIMARY KEY(`client_data_id`, `ssoid`, `start_timestamp`, `end_timestamp`, `device_unique_id`, `sport_mode`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBDisturbSleep` (`ssoid` TEXT NOT NULL, `package_name` TEXT NOT NULL, `app_name` TEXT, `start_timestamp` INTEGER NOT NULL, `use_time` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `package_name`, `start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBRecoveryHeartRate` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `device_category` TEXT, `sport_mode` INTEGER NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `recovery_heart_rate` TEXT, `version` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `sport_mode`, `start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSensorOsa` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `type` INTEGER NOT NULL, `value` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `data_created_timestamp`, `type`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSnoreEnvNoise` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `device_id` TEXT, `record_start_timestamp` INTEGER, `record_end_timestamp` INTEGER, `data_created_timestamp` INTEGER NOT NULL, `value` INTEGER, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `data_created_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSnoreFeature` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `device_id` TEXT, `record_start_timestamp` INTEGER, `record_end_timestamp` INTEGER, `snore_start_timestamp` INTEGER NOT NULL, `snore_end_timestamp` INTEGER NOT NULL, `features` TEXT, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `snore_start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBBreathRate` (`ssoid` TEXT NOT NULL, `device_type` TEXT, `device_unique_id` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `value` INTEGER, `config` INTEGER, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `data_created_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSleepIndex` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `device_name` TEXT, `data_created_timestamp` INTEGER NOT NULL, `avg_sleep_spo2` INTEGER, `avg_sleep_heart_rate` INTEGER, `sleep_heart_rate_range_low` INTEGER, `sleep_heart_rate_range_high` INTEGER, `avg_sleep_breath_range_low` INTEGER, `avg_sleep_breath_range_high` INTEGER, `has_heart_rate_warning` INTEGER NOT NULL, `heart_rate_warning_label` TEXT, `sleep_bed_time_data` TEXT, `basal_hrv` INTEGER, `hrv_reasonable_range_low` INTEGER, `hrv_reasonable_range_high` INTEGER, `min_hrv` INTEGER, `max_hrv` INTEGER, `basal_breathe` INTEGER, `breathe_reasonable_range_low` INTEGER, `breathe_reasonable_range_high` INTEGER, `heart_rate_reasonable_range_low` INTEGER, `heart_rate_reasonable_range_high` INTEGER, `sleep_recovery_rate` INTEGER, `sleep_recovery_diff_value` INTEGER, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `data_created_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSpo2Warning` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `lowest_value` INTEGER, `highest_value` INTEGER, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBDisturbSleepStat` (`ssoid` TEXT NOT NULL, `package_name` TEXT NOT NULL, `app_name` TEXT, `use_time` INTEGER NOT NULL, `lunch_count` INTEGER NOT NULL, `date` INTEGER NOT NULL, `timezone` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `package_name`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBAssessmentRecord` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `heart_rate` INTEGER, `stress` INTEGER, `spo2` INTEGER, `ecg_id` TEXT NOT NULL, `ecg_diagnosis_results` INTEGER, `degree_vascular_elasticity` INTEGER, `pwv` REAL, `pwv_id` TEXT NOT NULL, `valid_measurement_items` TEXT, `total_measurement_items` INTEGER, `focus_measurement_items` TEXT, `version` INTEGER, `extra` TEXT, `del` INTEGER, `user_body_info` TEXT, `wrist_temperature_info` TEXT, `single_sleep_info` TEXT, `single_osa_info` TEXT, `sleep_cross_analysis` TEXT, `temp_cross_analysis` TEXT, `snore_analysis` TEXT, `score_analysis` TEXT, `cardio_history_info` TEXT, `vascular_age_info` TEXT, `blood_pressure_info` TEXT, `body_recovery_info` TEXT, `hrv_info` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `device_unique_id`, `ecg_id`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSleepDayStat` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `date` INTEGER NOT NULL, `sleep_in_timestamp` INTEGER NOT NULL, `sleep_out_timestamp` INTEGER NOT NULL, `total_sleep_time` INTEGER NOT NULL, `total_deep_sleep_time` INTEGER NOT NULL, `total_lightly_sleep_time` INTEGER NOT NULL, `total_rem_time` INTEGER NOT NULL, `total_wake_up_time` INTEGER NOT NULL, `wake_count` INTEGER NOT NULL, `calibrated` INTEGER NOT NULL, `sleep_score` INTEGER NOT NULL, `sleep_main_data` TEXT, `sleep_frg_data` TEXT, `data_version` INTEGER NOT NULL, `source` INTEGER NOT NULL, `standard_time` INTEGER NOT NULL, `rest_in_timestamp` INTEGER NOT NULL, `rest_out_timestamp` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSleepMainStat` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `date` INTEGER NOT NULL, `sleep_3_hours_befor` INTEGER NOT NULL, `sleep_in_timestamp` INTEGER NOT NULL, `sleep_out_timestamp` INTEGER NOT NULL, `sleep_in_minute` INTEGER NOT NULL, `sleep_out_minute` INTEGER NOT NULL, `total_sleep_time` INTEGER NOT NULL, `total_deep_sleep_time` INTEGER NOT NULL, `total_lightly_sleep_time` INTEGER NOT NULL, `total_rem_time` INTEGER NOT NULL, `total_wake_up_time` INTEGER NOT NULL, `wake_count` INTEGER NOT NULL, `sleep_unit_data` TEXT, `source` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSleepDayFrgStat` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `date` INTEGER NOT NULL, `sleep_in_timestamp` INTEGER NOT NULL, `sleep_out_timestamp` INTEGER NOT NULL, `total_sleep_time` INTEGER NOT NULL, `total_deep_sleep_time` INTEGER NOT NULL, `total_lightly_sleep_time` INTEGER NOT NULL, `total_rem_time` INTEGER NOT NULL, `total_wake_up_time` INTEGER NOT NULL, `wake_count` INTEGER NOT NULL, `device_type` INTEGER, `sleep_unit_data` TEXT, `source` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `date`, `sleep_in_timestamp`, `sleep_out_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSleepPiece` (`ssoid` TEXT NOT NULL, `device_unique_id` TEXT NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `type` INTEGER NOT NULL, `stage_sleep_end` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `start_timestamp`, `end_timestamp`, `type`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBCervicalSpineAction` (`ssoid` TEXT NOT NULL, `data_client` TEXT, `client_model` TEXT, `start_timestamp` INTEGER NOT NULL, `detect_type_data` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBCervicalSpine` (`ssoid` TEXT NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `data_client` TEXT, `client_model` TEXT, `low_head_seconds` INTEGER NOT NULL, `wear_seconds` INTEGER NOT NULL, `good_seconds` INTEGER NOT NULL, `mild_seconds` INTEGER NOT NULL, `heavy_seconds` INTEGER NOT NULL, `low_head_percent` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBBloodSugar` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `type` INTEGER NOT NULL, `value` REAL, `trend` INTEGER NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `data_created_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBBloodSugarStat` (`ssoid` TEXT NOT NULL, `data_client` TEXT, `client_model` TEXT, `date` INTEGER NOT NULL, `timezone` TEXT NOT NULL, `avg_value` REAL, `min_value` REAL, `max_value` REAL, `warning_counts` INTEGER NOT NULL, `high_counts` INTEGER NOT NULL, `normal_counts` INTEGER NOT NULL, `low_counts` INTEGER NOT NULL, `normal_percent` INTEGER NOT NULL, `low_threshold` REAL NOT NULL, `high_threshold` REAL NOT NULL, `goal_achieved` INTEGER NOT NULL, `device_active_timestamp` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBBloodSugarWarning` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `type` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `value` REAL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `type`, `timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBMenstrualCycle` (`ssoid` TEXT NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `stop_type` INTEGER NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `update_timestamp` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `display` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBMenstrualCycleSymptom` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `data_created_timestamp` INTEGER NOT NULL, `type` INTEGER NOT NULL, `value` INTEGER, `update_timestamp` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `display` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `data_created_timestamp`, `type`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBOvulation` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `ovula_date` INTEGER NOT NULL, `ovulation_pre_type` INTEGER NOT NULL, `ovula_date_algor_time` INTEGER NOT NULL, `ovula_begin_date` INTEGER NOT NULL, `ovula_end_date` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `ovulation_pre_type`, `ovula_date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBWristTemperature` (`ssoid` TEXT NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `value` INTEGER NOT NULL, `confidence` INTEGER NOT NULL, `status` INTEGER NOT NULL, `base_line` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `display` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBWristTemperatureStat` (`ssoid` TEXT NOT NULL, `data_client` TEXT, `client_model` TEXT, `date` INTEGER NOT NULL, `timezone` TEXT NOT NULL, `day_baseline_value` INTEGER NOT NULL, `confidence` INTEGER NOT NULL, `value` INTEGER NOT NULL, `min_value` INTEGER NOT NULL, `max_value` INTEGER NOT NULL, `symptoms` INTEGER NOT NULL, `actions` INTEGER NOT NULL, `update_timestamp` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSportMetadata` (`client_data_id` TEXT NOT NULL, `ssoid` TEXT NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `sport_mode` INTEGER NOT NULL, `type` INTEGER NOT NULL, `value` REAL NOT NULL, `sport_name` TEXT, `abnormal_track` INTEGER NOT NULL, `extension` TEXT, PRIMARY KEY(`ssoid`, `data_client`, `client_data_id`, `start_timestamp`, `end_timestamp`, `sport_mode`, `type`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBDataCollection` (`ssoid` TEXT NOT NULL, `client_id` TEXT NOT NULL, `date` INTEGER NOT NULL, `field` INTEGER NOT NULL, `business` INTEGER NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `count` INTEGER NOT NULL, `content` TEXT NOT NULL, PRIMARY KEY(`ssoid`, `client_id`, `date`, `field`, `business`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSnoreOsaModel` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `record_start_timestamp` INTEGER NOT NULL, `record_end_timestamp` INTEGER NOT NULL, `total_signal_len` INTEGER NOT NULL, `cur_frame_snore_num` INTEGER NOT NULL, `last_frame_snore_num` INTEGER NOT NULL, `features` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `display` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `data_created_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSnoreOsaSummarize` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `record_start_timestamp` INTEGER NOT NULL, `record_end_timestamp` INTEGER NOT NULL, `result_code` INTEGER NOT NULL, `ai` REAL NOT NULL, `rei` REAL NOT NULL, `snore_num` INTEGER NOT NULL, `valid_signal_len` INTEGER NOT NULL, `snore_freq` REAL NOT NULL, `total_signal_len` INTEGER NOT NULL, `mean_resp_rate` REAL NOT NULL, `snore_features` TEXT, `silenced_ratio` INTEGER NOT NULL, `silenced_time` INTEGER NOT NULL, `audio_states` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `display` INTEGER NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `data_created_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSedentary` (`ssoid` TEXT NOT NULL, `start_timestamp` INTEGER NOT NULL, `end_timestamp` INTEGER NOT NULL, `data_client` TEXT NOT NULL, `value` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSleepRRInterval` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `data_list` TEXT, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `data_created_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSleepAdvice` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `data_timestamp` INTEGER NOT NULL, `bedtime` INTEGER NOT NULL, `out_bedtime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `burden` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `data_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSleepHeartRateStat` (`ssoid` TEXT NOT NULL, `date` INTEGER NOT NULL, `min_hr` INTEGER NOT NULL, `max_hr` INTEGER NOT NULL, `reasonable_range_low` INTEGER NOT NULL, `reasonable_range_high` INTEGER NOT NULL, `warning_number` INTEGER NOT NULL, `avg_sleep_heart_rate` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBBreathRateStat` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `date` INTEGER NOT NULL, `min` INTEGER NOT NULL, `max` INTEGER NOT NULL, `reasonable_range_low` INTEGER NOT NULL, `reasonable_range_high` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHeartRateWarningBehavior` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `date` INTEGER NOT NULL, `behavior` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `date`, `behavior`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBPhysicalMentalStatus` (`ssoid` TEXT NOT NULL, `start_timestamp` INTEGER NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `type` INTEGER NOT NULL, `value` INTEGER NOT NULL, `stress` INTEGER NOT NULL, `stress_state` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBPhysicalMentalStat` (`ssoid` TEXT NOT NULL, `date` INTEGER NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `avg_hrv` INTEGER NOT NULL, `min_hrv` INTEGER NOT NULL, `max_hrv` INTEGER NOT NULL, `avg_stress` INTEGER NOT NULL, `min_stress` INTEGER NOT NULL, `min_stress_timestamp` INTEGER NOT NULL, `max_stress` INTEGER NOT NULL, `max_stress_timestamp` INTEGER NOT NULL, `stress_state` INTEGER NOT NULL, `baseline_low` INTEGER NOT NULL, `baseline_middle` INTEGER NOT NULL, `baseline_high` INTEGER NOT NULL, `base_hrv` INTEGER NOT NULL, `avg_sleep_hrv` INTEGER NOT NULL, `min_sleep_hrv` INTEGER NOT NULL, `max_sleep_hrv` INTEGER NOT NULL, `hrv_reasonable_range_low` INTEGER NOT NULL, `hrv_reasonable_range_high` INTEGER NOT NULL, `avg_resting_heart_rate` INTEGER NOT NULL, `stress_reminder` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBPhysicalMentalAchievement` (`ssoid` TEXT NOT NULL, `date` INTEGER NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `level` INTEGER NOT NULL, `progress` INTEGER NOT NULL, `physical_mental_avg` INTEGER NOT NULL, `status_level` INTEGER NOT NULL, `vitality_avg` INTEGER NOT NULL, `vitality_goal` INTEGER NOT NULL, `step` INTEGER NOT NULL, `step_goal` INTEGER NOT NULL, `activity_count` INTEGER NOT NULL, `activity_count_goal` INTEGER NOT NULL, `sleep_duration` INTEGER NOT NULL, `sleep_duration_goal_min` INTEGER NOT NULL, `sleep_duration_goal_max` INTEGER NOT NULL, `relax_duration` INTEGER NOT NULL, `relax_duration_goal` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, `stats_version` INTEGER NOT NULL, `should_skip_today` INTEGER NOT NULL, `today_skip_reason` INTEGER NOT NULL, `sunshine` INTEGER NOT NULL, `sunshine_goal` INTEGER NOT NULL, `regular_bed_time` INTEGER NOT NULL, `regular_bed_time_goal` INTEGER NOT NULL, `exercise` INTEGER NOT NULL, `exercise_goal` INTEGER NOT NULL, `calorie` INTEGER NOT NULL, `calorie_goal` INTEGER NOT NULL, `target_item_display` TEXT NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHealthArchiveFile` (`ssoid` TEXT NOT NULL, `client_file_id` TEXT NOT NULL, `file_name` TEXT NOT NULL, `doc_id` TEXT NOT NULL, `file_index` INTEGER NOT NULL, `original_uri` TEXT, `local_path` TEXT, `crop_uri` TEXT, `enhance_uri` TEXT, `image_uri` TEXT, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `client_file_id`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHealthArchiveRecord` (`ssoid` TEXT NOT NULL, `name` TEXT, `doc_id` TEXT NOT NULL, `file_source` INTEGER NOT NULL, `type` TEXT, `archive_type` INTEGER NOT NULL, `owner` TEXT, `age` TEXT, `gender` TEXT, `institute` TEXT, `struct_data` TEXT, `client_file_list` TEXT, `data_created_timestamp` INTEGER NOT NULL, `upload_timestamp` INTEGER NOT NULL, `tag` INTEGER NOT NULL, `original_title` TEXT, `simplify_title` TEXT, `image_url` TEXT, `analysis` TEXT, `analysis_timestamp` INTEGER NOT NULL, `suggestion` TEXT, `guess_questions` TEXT, `sync_status` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `doc_id`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHealthIndicatorDetail` (`data_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ssoid` TEXT NOT NULL, `doc_id` TEXT NOT NULL, `file_index` INTEGER NOT NULL, `body_system` TEXT, `category` TEXT, `owner` TEXT, `institute` TEXT, `name` TEXT, `uniform_name` TEXT, `value` TEXT, `uniform_value` TEXT, `unit` TEXT, `uniform_unit` TEXT, `refer` TEXT, `uniform_refer_man` TEXT, `uniform_refer_woman` TEXT, `remind` TEXT, `uniform_remind` TEXT, `value_state` INTEGER NOT NULL, `type` TEXT, `data_created_timestamp` INTEGER NOT NULL, `description_url` TEXT, `sort` INTEGER NOT NULL, `uniform_value_type` TEXT, `is_uniform` INTEGER NOT NULL, `risk_rank` INTEGER NOT NULL, `explain` TEXT, `data_extends` TEXT, `sync_status` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE INDEX IF NOT EXISTS `idx_indicator_detail_ssoid_docid` ON `DBHealthIndicatorDetail` (`ssoid`, `doc_id`)");
            SQLite.execSQL(sQLiteConnection, "CREATE INDEX IF NOT EXISTS `idx_indicator_detail_doc_id` ON `DBHealthIndicatorDetail` (`doc_id`)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHealthIndicatorStat` (`ssoid` TEXT NOT NULL, `indicator_name` TEXT NOT NULL, `type` TEXT, `body_system` TEXT, `category` TEXT, `trend_list` TEXT NOT NULL, `owner` TEXT NOT NULL, `state` INTEGER NOT NULL, `uniform_value_type` TEXT, `tag` INTEGER NOT NULL, `trend_tag` TEXT NOT NULL, `analysis` TEXT, `analysis_timestamp` INTEGER NOT NULL, `suggestion` TEXT, `guess_questions` TEXT, `explain` TEXT, `data_update_time` INTEGER NOT NULL, `data_extends` TEXT, `sync_status` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `indicator_name`, `owner`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHealthIndicatorFocus` (`ssoid` TEXT NOT NULL, `indicator_name` TEXT NOT NULL, `indicator_detail` TEXT, `owner` TEXT, `indicator_summary` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `indicator_name`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHealthDiseaseRisk` (`data_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ssoid` TEXT NOT NULL, `disease_type` TEXT NOT NULL, `risk_rank` TEXT NOT NULL, `ai_suggestion` TEXT, `disease_references` TEXT, `data_created_timestamp` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL)");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBHealthReviewPlan` (`ssoid` TEXT NOT NULL, `plan_id` INTEGER NOT NULL, `owner` TEXT, `doc_id` TEXT, `category` TEXT, `title` TEXT, `indicator_name` TEXT, `department` TEXT, `review_time` INTEGER NOT NULL, `desc` TEXT, `calendar_remind` TEXT, `state` INTEGER NOT NULL, `source` INTEGER NOT NULL, `ignore_state` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `updated` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `plan_id`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBExerciseLoad` (`ssoid` TEXT NOT NULL, `date` INTEGER NOT NULL, `total_exercise_load` INTEGER NOT NULL, `acute_fatigue_load` REAL NOT NULL, `chronic_training_load` REAL NOT NULL, `reasonable_range_low` REAL NOT NULL, `reasonable_range_high` REAL NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBExerciseIntensity` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `start_timestamp` INTEGER NOT NULL, `sport_mode` INTEGER, `duration` INTEGER NOT NULL, `value` REAL, `raw_exercise_intensity` INTEGER, `algo_exercise_load` INTEGER, `algo_result` INTEGER, `flash_id` INTEGER, `modify_source` INTEGER, `update_timestamp` INTEGER NOT NULL, `sync_to_device` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `start_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSunshineDetail` (`ssoid` TEXT NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `sun_bathing` INTEGER NOT NULL, `light_intensity` INTEGER NOT NULL, `vitamin_d_ingestion` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `data_created_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBSunshineStat` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `date` INTEGER NOT NULL, `total_duration` INTEGER NOT NULL, `target_duration` INTEGER NOT NULL, `vitamin_d` INTEGER NOT NULL, `vitamin_d_ingestion` INTEGER NOT NULL, `vitamin_d_ingestion_time` INTEGER NOT NULL, `avg_v_d` INTEGER NOT NULL, `goal_complete` INTEGER NOT NULL, `favorite_time` INTEGER NOT NULL, `sunshine_type` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `date`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBVitamin` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `client_model` TEXT, `vitamin_name_code` INTEGER NOT NULL, `dosage` INTEGER NOT NULL, `source` INTEGER NOT NULL, `data_created_timestamp` INTEGER NOT NULL, `display` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `data_created_timestamp`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBThirdSportImportRecord` (`ssoid` TEXT NOT NULL, `sport_client_id_list` TEXT NOT NULL, `file_name` TEXT, `file_size` INTEGER, `file_source` INTEGER, `batch_id` TEXT, `file_type` TEXT NOT NULL, `operation_time` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `operation_time`, `file_type`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBStrengthTrainingAction` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `workout_start_time` INTEGER NOT NULL, `workout_type` INTEGER NOT NULL, `action_index` INTEGER NOT NULL, `action_id` INTEGER NOT NULL, `set_index` INTEGER NOT NULL, `value_unit_type` INTEGER NOT NULL, `value` INTEGER NOT NULL, `weight_type` INTEGER NOT NULL, `weight_value` REAL NOT NULL, `duration` INTEGER NOT NULL, `rest_duration` INTEGER NOT NULL, `display` INTEGER NOT NULL, `breakthrough_type` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `workout_start_time`, `workout_type`, `action_index`, `action_id`, `set_index`))");
            SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DBMetricData` (`ssoid` TEXT NOT NULL, `data_client` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `type` INTEGER NOT NULL, `value` INTEGER NOT NULL, `sync_status` INTEGER NOT NULL, `modified_timestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`, `data_client`, `type`, `timestamp`))");
            SQLite.execSQL(sQLiteConnection, RoomMasterTable.CREATE_QUERY);
            SQLite.execSQL(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '82b1d4895f56a93b0878a33aae731afc')");
        }

        @Override // androidx.room.RoomOpenDelegate
        public void dropAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBDeviceInfo`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSportDataDetail`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSportDataStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBOneTimeSport`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBUserInfo`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBAccountInfo`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBUserGoalInfo`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBUserPreference`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBUserBoundDevice`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBOneTimeSportStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBTrackTemp`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHeartRate`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHeartRateDataStatTable`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSleepTable`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSleepDataStatTable`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBFitPlan`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBFitCourse`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBECGRecord`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBPhysicalFitness`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBBloodOxygenSaturation`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBBloodOxygenSaturationDataStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHealthOriginData`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSpaceInfo`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBStressTable`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBStressDataStatTable`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBFamilyMemberInfoTable`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBWeightBodyFatTable`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBWeightGoal`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHeartRateWarning`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBThirdPartFitCourse`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBBloodPressure`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBBloodPressureStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHearingHealthTable`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHearingHealthStatTable`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBPhysiqueMeasureDetail`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBPhysiqueMeasureAll`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBRelax`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBRelaxStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBOsaResult`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSnoreDbBuff`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSnoreResult`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBTypicalFragment`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSnoreDbFileInfo`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHrvTable`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBAtrialFibrilDetail`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBAtrialFibrilWarn`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBTumbleRecord`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBUserVirtualAccount`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBTrackMetadata`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBDisturbSleep`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBRecoveryHeartRate`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSensorOsa`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSnoreEnvNoise`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSnoreFeature`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBBreathRate`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSleepIndex`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSpo2Warning`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBDisturbSleepStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBAssessmentRecord`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSleepDayStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSleepMainStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSleepDayFrgStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSleepPiece`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBCervicalSpineAction`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBCervicalSpine`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBBloodSugar`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBBloodSugarStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBBloodSugarWarning`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBMenstrualCycle`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBMenstrualCycleSymptom`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBOvulation`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBWristTemperature`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBWristTemperatureStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSportMetadata`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBDataCollection`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSnoreOsaModel`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSnoreOsaSummarize`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSedentary`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSleepRRInterval`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSleepAdvice`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSleepHeartRateStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBBreathRateStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHeartRateWarningBehavior`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBPhysicalMentalStatus`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBPhysicalMentalStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBPhysicalMentalAchievement`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHealthArchiveFile`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHealthArchiveRecord`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHealthIndicatorDetail`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHealthIndicatorStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHealthIndicatorFocus`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHealthDiseaseRisk`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBHealthReviewPlan`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBExerciseLoad`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBExerciseIntensity`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSunshineDetail`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBSunshineStat`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBVitamin`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBThirdSportImportRecord`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBStrengthTrainingAction`");
            SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DBMetricData`");
        }

        @Override // androidx.room.RoomOpenDelegate
        public void onCreate(@NonNull SQLiteConnection sQLiteConnection) {
        }

        @Override // androidx.room.RoomOpenDelegate
        public void onOpen(@NonNull SQLiteConnection sQLiteConnection) {
            AppDatabase_Impl.this.internalInitInvalidationTracker(sQLiteConnection);
        }

        @Override // androidx.room.RoomOpenDelegate
        public void onPostMigrate(@NonNull SQLiteConnection sQLiteConnection) {
        }

        @Override // androidx.room.RoomOpenDelegate
        public void onPreMigrate(@NonNull SQLiteConnection sQLiteConnection) {
            DBUtil.dropFtsSyncTriggers(sQLiteConnection);
        }

        @Override // androidx.room.RoomOpenDelegate
        @NonNull
        public RoomOpenDelegate.ValidationResult onValidateSchema(@NonNull SQLiteConnection sQLiteConnection) {
            HashMap map = new HashMap(26);
            map.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map.put("device_name", new TableInfo.Column("device_name", "TEXT", false, 0, null, 1));
            map.put("device_type", new TableInfo.Column("device_type", "INTEGER", true, 0, null, 1));
            map.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map.put("firmware_version", new TableInfo.Column("firmware_version", "TEXT", false, 0, null, 1));
            map.put("hardware_version", new TableInfo.Column("hardware_version", "TEXT", false, 0, null, 1));
            map.put(DBTableConstants.BloodPressure.MANUFACTURER, new TableInfo.Column(DBTableConstants.BloodPressure.MANUFACTURER, "TEXT", false, 0, null, 1));
            map.put("model", new TableInfo.Column("model", "TEXT", false, 0, null, 1));
            map.put("device_sn", new TableInfo.Column("device_sn", "TEXT", false, 0, null, 1));
            map.put(IDeviceEvent.FLAG_MAC, new TableInfo.Column(IDeviceEvent.FLAG_MAC, "TEXT", false, 0, null, 1));
            map.put("micro_mac", new TableInfo.Column("micro_mac", "TEXT", false, 0, null, 1));
            map.put("ble_secret_metadata", new TableInfo.Column("ble_secret_metadata", "TEXT", false, 0, null, 1));
            map.put("sku", new TableInfo.Column("sku", "TEXT", false, 0, null, 1));
            map.put("sku_code", new TableInfo.Column("sku_code", "TEXT", false, 0, null, 1));
            map.put("market_name", new TableInfo.Column("market_name", "TEXT", false, 0, null, 1));
            map.put("sku_market_name", new TableInfo.Column("sku_market_name", "TEXT", false, 0, null, 1));
            map.put("vaid", new TableInfo.Column("vaid", "TEXT", false, 0, null, 1));
            map.put("picture_id_image", new TableInfo.Column("picture_id_image", "TEXT", false, 0, null, 1));
            map.put("node_id", new TableInfo.Column("node_id", "TEXT", false, 0, null, 1));
            map.put("project_id", new TableInfo.Column("project_id", "TEXT", false, 0, null, 1));
            map.put("board_id", new TableInfo.Column("board_id", "TEXT", false, 0, null, 1));
            map.put("ota_version", new TableInfo.Column("ota_version", "TEXT", false, 0, null, 1));
            map.put("app_terminal_id", new TableInfo.Column("app_terminal_id", "TEXT", false, 0, null, 1));
            map.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
            map.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map.put(DBTableConstants.UserBoundDeviceTable.guid, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.guid, "TEXT", false, 0, null, 1));
            TableInfo tableInfo = new TableInfo("DBDeviceInfo", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(sQLiteConnection, "DBDeviceInfo");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBDeviceInfo(com.heytap.databaseengineservice.db.table.DBDeviceInfo).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(21);
            map2.put("_id", new TableInfo.Column("_id", "INTEGER", true, 0, null, 1));
            map2.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map2.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map2.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map2.put("device_category", new TableInfo.Column("device_category", "TEXT", false, 0, null, 1));
            map2.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 3, null, 1));
            map2.put("end_time", new TableInfo.Column("end_time", "INTEGER", true, 0, null, 1));
            map2.put("sport_mode", new TableInfo.Column("sport_mode", "INTEGER", true, 0, null, 1));
            map2.put(DBTableConstants.DBSportDetailTable.STEPS, new TableInfo.Column(DBTableConstants.DBSportDetailTable.STEPS, "INTEGER", true, 0, null, 1));
            map2.put("distance", new TableInfo.Column("distance", "INTEGER", true, 0, null, 1));
            map2.put("calories", new TableInfo.Column("calories", "INTEGER", true, 0, null, 1));
            map2.put(DBTableConstants.DBSportDetailTable.ALTITUDE_OFFSET, new TableInfo.Column(DBTableConstants.DBSportDetailTable.ALTITUDE_OFFSET, "INTEGER", true, 0, null, 1));
            map2.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map2.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map2.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map2.put("modified_time", new TableInfo.Column("modified_time", "INTEGER", true, 0, null, 1));
            map2.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map2.put("data_version", new TableInfo.Column("data_version", "INTEGER", true, 0, null, 1));
            map2.put("workout", new TableInfo.Column("workout", "INTEGER", true, 0, null, 1));
            map2.put("sedentary_state", new TableInfo.Column("sedentary_state", "INTEGER", true, 0, null, 1));
            map2.put("amount_of_exercise", new TableInfo.Column("amount_of_exercise", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo3 = new TableInfo("DBSportDataDetail", map2, new HashSet(0), new HashSet(0));
            TableInfo tableInfo4 = TableInfo.read(sQLiteConnection, "DBSportDataDetail");
            if (!tableInfo3.equals(tableInfo4)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSportDataDetail(com.heytap.databaseengineservice.db.table.DBSportDataDetail).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
            }
            HashMap map3 = new HashMap(39);
            map3.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map3.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map3.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map3.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map3.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 0, null, 1));
            map3.put("end_time", new TableInfo.Column("end_time", "INTEGER", true, 0, null, 1));
            map3.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
            map3.put("sport_mode", new TableInfo.Column("sport_mode", "INTEGER", true, 0, null, 1));
            map3.put("total_steps", new TableInfo.Column("total_steps", "INTEGER", true, 0, null, 1));
            map3.put("total_distance", new TableInfo.Column("total_distance", "INTEGER", true, 0, null, 1));
            map3.put("total_calories", new TableInfo.Column("total_calories", "INTEGER", true, 0, null, 1));
            map3.put("total_altitude_offset", new TableInfo.Column("total_altitude_offset", "INTEGER", true, 0, null, 1));
            map3.put("total_duration", new TableInfo.Column("total_duration", "INTEGER", true, 0, null, 1));
            map3.put("total_workout_minutes", new TableInfo.Column("total_workout_minutes", "INTEGER", true, 0, null, 1));
            map3.put("total_fragmented_workout_count", new TableInfo.Column("total_fragmented_workout_count", "INTEGER", false, 0, null, 1));
            map3.put("total_move_about_times", new TableInfo.Column("total_move_about_times", "INTEGER", true, 0, null, 1));
            map3.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map3.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map3.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map3.put("modified_time", new TableInfo.Column("modified_time", "INTEGER", true, 0, null, 1));
            map3.put("current_day_steps_goal", new TableInfo.Column("current_day_steps_goal", "INTEGER", true, 0, null, 1));
            map3.put("steps_goal_complete", new TableInfo.Column("steps_goal_complete", "INTEGER", true, 0, null, 1));
            map3.put("current_day_calories_goal", new TableInfo.Column("current_day_calories_goal", "INTEGER", true, 0, null, 1));
            map3.put("calories_goal_complete", new TableInfo.Column("calories_goal_complete", "INTEGER", true, 0, null, 1));
            map3.put("current_day_workout_goal", new TableInfo.Column("current_day_workout_goal", "INTEGER", true, 0, "0", 1));
            map3.put("workout_goal_complete", new TableInfo.Column("workout_goal_complete", "INTEGER", true, 0, "0", 1));
            map3.put("current_day_move_about_times_goal", new TableInfo.Column("current_day_move_about_times_goal", "INTEGER", true, 0, "0", 1));
            map3.put("move_about_times_goal_complete", new TableInfo.Column("move_about_times_goal_complete", "INTEGER", true, 0, "0", 1));
            map3.put("total_amount_of_exercise", new TableInfo.Column("total_amount_of_exercise", "INTEGER", true, 0, null, 1));
            map3.put("day_goal_complete", new TableInfo.Column("day_goal_complete", "INTEGER", true, 0, null, 1));
            map3.put("sedentary_total_duration", new TableInfo.Column("sedentary_total_duration", "INTEGER", true, 0, null, 1));
            map3.put("sedentary_counts", new TableInfo.Column("sedentary_counts", "INTEGER", true, 0, null, 1));
            map3.put("total_static_cal", new TableInfo.Column("total_static_cal", "INTEGER", true, 0, null, 1));
            map3.put("mjk_total_calories_goal", new TableInfo.Column("mjk_total_calories_goal", "INTEGER", true, 0, null, 1));
            map3.put("mjk_intake_calories_goal", new TableInfo.Column("mjk_intake_calories_goal", "INTEGER", true, 0, null, 1));
            map3.put("static_cal_source", new TableInfo.Column("static_cal_source", "INTEGER", true, 0, null, 1));
            map3.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            map3.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map3.put("update_timestamp", new TableInfo.Column("update_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo5 = new TableInfo(DBSportDataStat.TABLE_NAME, map3, new HashSet(0), new HashSet(0));
            TableInfo tableInfo6 = TableInfo.read(sQLiteConnection, DBSportDataStat.TABLE_NAME);
            if (!tableInfo5.equals(tableInfo6)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSportDataStat(com.heytap.databaseengineservice.db.table.DBSportDataStat).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
            }
            HashMap map4 = new HashMap(18);
            map4.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map4.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map4.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map4.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map4.put("device_category", new TableInfo.Column("device_category", "TEXT", false, 0, null, 1));
            map4.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 0, null, 1));
            map4.put("end_time", new TableInfo.Column("end_time", "INTEGER", true, 0, null, 1));
            map4.put("sport_mode", new TableInfo.Column("sport_mode", "INTEGER", true, 0, null, 1));
            map4.put("app_source", new TableInfo.Column("app_source", "INTEGER", true, 0, null, 1));
            map4.put("data", new TableInfo.Column("data", "TEXT", false, 0, null, 1));
            map4.put("data_version", new TableInfo.Column("data_version", "INTEGER", true, 0, null, 1));
            map4.put("meta_data", new TableInfo.Column("meta_data", "TEXT", false, 0, null, 1));
            map4.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map4.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map4.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map4.put("modified_time", new TableInfo.Column("modified_time", "INTEGER", true, 0, null, 1));
            map4.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map4.put("included_rhr", new TableInfo.Column("included_rhr", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo7 = new TableInfo(DBOneTimeSport.TABLE_NAME, map4, new HashSet(0), new HashSet(0));
            TableInfo tableInfo8 = TableInfo.read(sQLiteConnection, DBOneTimeSport.TABLE_NAME);
            if (!tableInfo7.equals(tableInfo8)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBOneTimeSport(com.heytap.databaseengineservice.db.table.DBOneTimeSport).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
            }
            HashMap map5 = new HashMap(20);
            map5.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map5.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map5.put("user_id", new TableInfo.Column("user_id", "TEXT", false, 0, null, 1));
            map5.put(DBTableConstants.DBFamilyMemberInfoTable.USER_NAME, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.USER_NAME, "TEXT", false, 0, null, 1));
            map5.put("account_name", new TableInfo.Column("account_name", "TEXT", false, 0, null, 1));
            map5.put("user_name_need_modify", new TableInfo.Column("user_name_need_modify", "INTEGER", true, 0, null, 1));
            map5.put(AcOpenGetTokenExecutor.COUNTRY_KEY, new TableInfo.Column(AcOpenGetTokenExecutor.COUNTRY_KEY, "TEXT", false, 0, null, 1));
            map5.put("status", new TableInfo.Column("status", "TEXT", false, 0, null, 1));
            map5.put(DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY, "TEXT", false, 0, null, 1));
            map5.put(DBTableConstants.DBFamilyMemberInfoTable.SEX, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.SEX, "TEXT", false, 0, null, 1));
            map5.put("upload_avatar", new TableInfo.Column("upload_avatar", "INTEGER", true, 0, null, 1));
            map5.put(DBTableConstants.DBFamilyMemberInfoTable.AVATAR, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.AVATAR, "TEXT", false, 0, null, 1));
            map5.put(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "TEXT", false, 0, null, 1));
            map5.put("weight", new TableInfo.Column("weight", "TEXT", false, 0, null, 1));
            map5.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
            map5.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map5.put("modified_time", new TableInfo.Column("modified_time", "INTEGER", true, 0, null, 1));
            map5.put("guide_status", new TableInfo.Column("guide_status", "INTEGER", true, 0, null, 1));
            map5.put("age", new TableInfo.Column("age", "INTEGER", true, 0, "0", 1));
            map5.put("bloodPressureType", new TableInfo.Column("bloodPressureType", "INTEGER", true, 0, "0", 1));
            TableInfo tableInfo9 = new TableInfo("DBUserInfo", map5, new HashSet(0), new HashSet(0));
            TableInfo tableInfo10 = TableInfo.read(sQLiteConnection, "DBUserInfo");
            if (!tableInfo9.equals(tableInfo10)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBUserInfo(com.heytap.databaseengineservice.db.table.DBUserInfo).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
            }
            HashMap map6 = new HashMap(5);
            map6.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map6.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map6.put(zzfjs.zzad, new TableInfo.Column(zzfjs.zzad, "TEXT", false, 0, null, 1));
            map6.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
            map6.put("isLogin", new TableInfo.Column("isLogin", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo11 = new TableInfo("DBAccountInfo", map6, new HashSet(0), new HashSet(0));
            TableInfo tableInfo12 = TableInfo.read(sQLiteConnection, "DBAccountInfo");
            if (!tableInfo11.equals(tableInfo12)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBAccountInfo(com.heytap.databaseengineservice.db.table.DBAccountInfo).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
            }
            HashMap map7 = new HashMap(7);
            map7.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map7.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map7.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            map7.put("value", new TableInfo.Column("value", "TEXT", false, 0, null, 1));
            map7.put("dead_line", new TableInfo.Column("dead_line", "INTEGER", true, 0, null, 1));
            map7.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map7.put("modified_time", new TableInfo.Column("modified_time", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo13 = new TableInfo("DBUserGoalInfo", map7, new HashSet(0), new HashSet(0));
            TableInfo tableInfo14 = TableInfo.read(sQLiteConnection, "DBUserGoalInfo");
            if (!tableInfo13.equals(tableInfo14)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBUserGoalInfo(com.heytap.databaseengineservice.db.table.DBUserGoalInfo).\n Expected:\n" + tableInfo13 + "\n Found:\n" + tableInfo14);
            }
            HashMap map8 = new HashMap(8);
            map8.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map8.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map8.put("preference_key", new TableInfo.Column("preference_key", "TEXT", false, 0, null, 1));
            map8.put("preference_value", new TableInfo.Column("preference_value", "TEXT", false, 0, null, 1));
            map8.put("module", new TableInfo.Column("module", "TEXT", false, 0, null, 1));
            map8.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map8.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
            map8.put("modified_time", new TableInfo.Column("modified_time", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo15 = new TableInfo("DBUserPreference", map8, new HashSet(0), new HashSet(0));
            TableInfo tableInfo16 = TableInfo.read(sQLiteConnection, "DBUserPreference");
            if (!tableInfo15.equals(tableInfo16)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBUserPreference(com.heytap.databaseengineservice.db.table.DBUserPreference).\n Expected:\n" + tableInfo15 + "\n Found:\n" + tableInfo16);
            }
            HashMap map9 = new HashMap(28);
            map9.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map9.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map9.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map9.put("device_name", new TableInfo.Column("device_name", "TEXT", false, 0, null, 1));
            map9.put("model", new TableInfo.Column("model", "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.OS_VERSION, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.OS_VERSION, "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.VERSION_NUMBER, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.VERSION_NUMBER, "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.KERNEL_VERSION, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.KERNEL_VERSION, "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.ANDROID_VERSION, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.ANDROID_VERSION, "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.BASEBAND_VERSION, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.BASEBAND_VERSION, "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.ROM, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.ROM, "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.OPERATOR, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.OPERATOR, "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.IMEI, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.IMEI, "TEXT", false, 0, null, 1));
            map9.put("eid", new TableInfo.Column("eid", "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.SERIAL_NUMBER, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.SERIAL_NUMBER, "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.WIRELESSLAN_ADDRESS, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.WIRELESSLAN_ADDRESS, "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.BLUETOOTH_ADDRESS, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.BLUETOOTH_ADDRESS, "TEXT", false, 0, null, 1));
            map9.put("node_id", new TableInfo.Column("node_id", "TEXT", false, 0, null, 1));
            map9.put("project_id", new TableInfo.Column("project_id", "TEXT", false, 0, null, 1));
            map9.put("board_id", new TableInfo.Column("board_id", "TEXT", false, 0, null, 1));
            map9.put("market_name", new TableInfo.Column("market_name", "TEXT", false, 0, null, 1));
            map9.put("sku_market_name", new TableInfo.Column("sku_market_name", "TEXT", false, 0, null, 1));
            map9.put("vaid", new TableInfo.Column("vaid", "TEXT", false, 0, null, 1));
            map9.put("ota_version", new TableInfo.Column("ota_version", "TEXT", false, 0, null, 1));
            map9.put("app_terminal_id", new TableInfo.Column("app_terminal_id", "TEXT", false, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.BIND_TIME, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.BIND_TIME, "INTEGER", true, 0, null, 1));
            map9.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
            map9.put(DBTableConstants.UserBoundDeviceTable.guid, new TableInfo.Column(DBTableConstants.UserBoundDeviceTable.guid, "TEXT", false, 0, null, 1));
            TableInfo tableInfo17 = new TableInfo(DBTableConstants.UserBoundDeviceTable.TABLE_NAME, map9, new HashSet(0), new HashSet(0));
            TableInfo tableInfo18 = TableInfo.read(sQLiteConnection, DBTableConstants.UserBoundDeviceTable.TABLE_NAME);
            if (!tableInfo17.equals(tableInfo18)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBUserBoundDevice(com.heytap.databaseengineservice.db.table.DBUserBoundDevice).\n Expected:\n" + tableInfo17 + "\n Found:\n" + tableInfo18);
            }
            HashMap map10 = new HashMap(25);
            map10.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map10.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map10.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map10.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map10.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 0, null, 1));
            map10.put("end_time", new TableInfo.Column("end_time", "INTEGER", true, 0, null, 1));
            map10.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
            map10.put("sport_mode", new TableInfo.Column("sport_mode", "INTEGER", true, 0, null, 1));
            map10.put("total_steps", new TableInfo.Column("total_steps", "INTEGER", true, 0, null, 1));
            map10.put("total_distance", new TableInfo.Column("total_distance", "INTEGER", true, 0, null, 1));
            map10.put("total_calories", new TableInfo.Column("total_calories", "INTEGER", true, 0, null, 1));
            map10.put("total_duration", new TableInfo.Column("total_duration", "INTEGER", true, 0, null, 1));
            map10.put("max_duration", new TableInfo.Column("max_duration", "INTEGER", true, 0, null, 1));
            map10.put("total_altitude_offset", new TableInfo.Column("total_altitude_offset", "INTEGER", true, 0, null, 1));
            map10.put(DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS, new TableInfo.Column(DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS, "INTEGER", true, 0, null, 1));
            map10.put("total_abnormal_counts", new TableInfo.Column("total_abnormal_counts", "INTEGER", true, 0, null, 1));
            map10.put("fastest_pace", new TableInfo.Column("fastest_pace", "INTEGER", true, 0, null, 1));
            map10.put("longest_distance", new TableInfo.Column("longest_distance", "INTEGER", true, 0, null, 1));
            map10.put("ox_max", new TableInfo.Column("ox_max", "INTEGER", true, 0, null, 1));
            map10.put("british_fastest_pace", new TableInfo.Column("british_fastest_pace", "INTEGER", true, 0, null, 1));
            map10.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map10.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map10.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map10.put("modified_time", new TableInfo.Column("modified_time", "INTEGER", true, 0, null, 1));
            map10.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo19 = new TableInfo(DBOneTimeSportStat.TABLE_NAME, map10, new HashSet(0), new HashSet(0));
            TableInfo tableInfo20 = TableInfo.read(sQLiteConnection, DBOneTimeSportStat.TABLE_NAME);
            if (!tableInfo19.equals(tableInfo20)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBOneTimeSportStat(com.heytap.databaseengineservice.db.table.DBOneTimeSportStat).\n Expected:\n" + tableInfo19 + "\n Found:\n" + tableInfo20);
            }
            HashMap map11 = new HashMap(16);
            map11.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map11.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map11.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map11.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map11.put("device_category", new TableInfo.Column("device_category", "TEXT", false, 0, null, 1));
            map11.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 0, null, 1));
            map11.put("end_time", new TableInfo.Column("end_time", "INTEGER", true, 0, null, 1));
            map11.put("sport_mode", new TableInfo.Column("sport_mode", "INTEGER", true, 0, null, 1));
            map11.put("data", new TableInfo.Column("data", "TEXT", false, 0, null, 1));
            map11.put("data_version", new TableInfo.Column("data_version", "INTEGER", true, 0, null, 1));
            map11.put("meta_data", new TableInfo.Column("meta_data", "TEXT", false, 0, null, 1));
            map11.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map11.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map11.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map11.put("modified_time", new TableInfo.Column("modified_time", "INTEGER", true, 0, null, 1));
            map11.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo21 = new TableInfo(DBTrackTemp.TABLE_NAME, map11, new HashSet(0), new HashSet(0));
            TableInfo tableInfo22 = TableInfo.read(sQLiteConnection, DBTrackTemp.TABLE_NAME);
            if (!tableInfo21.equals(tableInfo22)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBTrackTemp(com.heytap.databaseengineservice.db.table.DBTrackTemp).\n Expected:\n" + tableInfo21 + "\n Found:\n" + tableInfo22);
            }
            HashMap map12 = new HashMap(13);
            map12.put("_id", new TableInfo.Column("_id", "INTEGER", true, 0, null, 1));
            map12.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map12.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map12.put("device_type", new TableInfo.Column("device_type", "INTEGER", false, 0, null, 1));
            map12.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map12.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map12.put(DBTableConstants.DBHeartRateTable.HEART_RATE_TYPE, new TableInfo.Column(DBTableConstants.DBHeartRateTable.HEART_RATE_TYPE, "INTEGER", true, 4, null, 1));
            map12.put(DBTableConstants.DBHeartRateTable.HEART_RATE_VALUE, new TableInfo.Column(DBTableConstants.DBHeartRateTable.HEART_RATE_VALUE, "INTEGER", true, 0, null, 1));
            map12.put("reliability", new TableInfo.Column("reliability", "INTEGER", false, 0, null, 1));
            map12.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map12.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map12.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map12.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo23 = new TableInfo(DBTableConstants.DBHeartRateTable.TABLE_NAME, map12, new HashSet(0), new HashSet(0));
            TableInfo tableInfo24 = TableInfo.read(sQLiteConnection, DBTableConstants.DBHeartRateTable.TABLE_NAME);
            if (!tableInfo23.equals(tableInfo24)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHeartRate(com.heytap.databaseengineservice.db.table.DBHeartRate).\n Expected:\n" + tableInfo23 + "\n Found:\n" + tableInfo24);
            }
            HashMap map13 = new HashMap(16);
            map13.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map13.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map13.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map13.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map13.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
            map13.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map13.put("max_hr", new TableInfo.Column("max_hr", "INTEGER", true, 0, null, 1));
            map13.put("min_hr", new TableInfo.Column("min_hr", "INTEGER", true, 0, null, 1));
            map13.put("average_hr", new TableInfo.Column("average_hr", "INTEGER", true, 0, null, 1));
            map13.put("rest_hr", new TableInfo.Column("rest_hr", "INTEGER", true, 0, null, 1));
            map13.put("walk_avg_hr", new TableInfo.Column("walk_avg_hr", "INTEGER", true, 0, null, 1));
            map13.put("sleep_base_hr", new TableInfo.Column("sleep_base_hr", "INTEGER", true, 0, null, 1));
            map13.put("metadata", new TableInfo.Column("metadata", "TEXT", false, 0, null, 1));
            map13.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map13.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map13.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo25 = new TableInfo(DBTableConstants.DBHeartRateDataStatTable.TABLE_NAME, map13, new HashSet(0), new HashSet(0));
            TableInfo tableInfo26 = TableInfo.read(sQLiteConnection, DBTableConstants.DBHeartRateDataStatTable.TABLE_NAME);
            if (!tableInfo25.equals(tableInfo26)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHeartRateDataStatTable(com.heytap.databaseengineservice.db.table.DBHeartRateDataStat).\n Expected:\n" + tableInfo25 + "\n Found:\n" + tableInfo26);
            }
            HashMap map14 = new HashMap(16);
            map14.put("_id", new TableInfo.Column("_id", "INTEGER", true, 0, null, 1));
            map14.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map14.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map14.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map14.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 3, null, 1));
            map14.put("end_time", new TableInfo.Column("end_time", "INTEGER", true, 0, null, 1));
            map14.put(DBTableConstants.DBSleepTable.SLEEP_TYPE, new TableInfo.Column(DBTableConstants.DBSleepTable.SLEEP_TYPE, "INTEGER", true, 4, null, 1));
            map14.put(DBTableConstants.DBSleepTable.SLEEP_STATE, new TableInfo.Column(DBTableConstants.DBSleepTable.SLEEP_STATE, "INTEGER", true, 0, null, 1));
            map14.put(DBTableConstants.DBSleepTable.ALG_ORIGIN_STATE, new TableInfo.Column(DBTableConstants.DBSleepTable.ALG_ORIGIN_STATE, "INTEGER", true, 0, null, 1));
            map14.put("metadata", new TableInfo.Column("metadata", "TEXT", false, 0, null, 1));
            map14.put("data_version", new TableInfo.Column("data_version", "INTEGER", true, 0, null, 1));
            map14.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map14.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map14.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map14.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map14.put("device_type", new TableInfo.Column("device_type", "INTEGER", false, 0, null, 1));
            TableInfo tableInfo27 = new TableInfo(DBTableConstants.DBSleepTable.TABLE_NAME, map14, new HashSet(0), new HashSet(0));
            TableInfo tableInfo28 = TableInfo.read(sQLiteConnection, DBTableConstants.DBSleepTable.TABLE_NAME);
            if (!tableInfo27.equals(tableInfo28)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSleepTable(com.heytap.databaseengineservice.db.table.DBSleep).\n Expected:\n" + tableInfo27 + "\n Found:\n" + tableInfo28);
            }
            HashMap map15 = new HashMap(19);
            map15.put("_id", new TableInfo.Column("_id", "INTEGER", true, 0, null, 1));
            map15.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map15.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map15.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 0, null, 1));
            map15.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map15.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map15.put("fall_asleep", new TableInfo.Column("fall_asleep", "INTEGER", true, 0, null, 1));
            map15.put("sleep_out", new TableInfo.Column("sleep_out", "INTEGER", true, 0, null, 1));
            map15.put(DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME, "INTEGER", true, 0, null, 1));
            map15.put("total_deep_sleep_time", new TableInfo.Column("total_deep_sleep_time", "INTEGER", true, 0, null, 1));
            map15.put("total_lightly_sleep_time", new TableInfo.Column("total_lightly_sleep_time", "INTEGER", true, 0, null, 1));
            map15.put("total_rem_time", new TableInfo.Column("total_rem_time", "INTEGER", true, 0, null, 1));
            map15.put("total_wake_up_time", new TableInfo.Column("total_wake_up_time", "INTEGER", true, 0, null, 1));
            map15.put("sleep_score", new TableInfo.Column("sleep_score", "INTEGER", false, 0, null, 1));
            map15.put(DBTableConstants.DBSleepDataStatTable.CHECKED_SLEEP_SCORE, new TableInfo.Column(DBTableConstants.DBSleepDataStatTable.CHECKED_SLEEP_SCORE, "INTEGER", false, 0, null, 1));
            map15.put("metadata", new TableInfo.Column("metadata", "TEXT", false, 0, null, 1));
            map15.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map15.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map15.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo29 = new TableInfo(DBTableConstants.DBSleepDataStatTable.TABLE_NAME, map15, new HashSet(0), new HashSet(0));
            TableInfo tableInfo30 = TableInfo.read(sQLiteConnection, DBTableConstants.DBSleepDataStatTable.TABLE_NAME);
            if (!tableInfo29.equals(tableInfo30)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSleepDataStatTable(com.heytap.databaseengineservice.db.table.DBSleepDataStat).\n Expected:\n" + tableInfo29 + "\n Found:\n" + tableInfo30);
            }
            HashMap map16 = new HashMap(21);
            map16.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map16.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map16.put("plan_id", new TableInfo.Column("plan_id", "TEXT", false, 0, null, 1));
            map16.put(DBTableConstants.DBFitPlanTable.PLAN_NAME, new TableInfo.Column(DBTableConstants.DBFitPlanTable.PLAN_NAME, "TEXT", false, 0, null, 1));
            map16.put(DBTableConstants.DBFitPlanTable.PLAN_DETAIL, new TableInfo.Column(DBTableConstants.DBFitPlanTable.PLAN_DETAIL, "TEXT", false, 0, null, 1));
            map16.put("last_train_time", new TableInfo.Column("last_train_time", "INTEGER", true, 0, null, 1));
            map16.put("number", new TableInfo.Column("number", "INTEGER", true, 0, null, 1));
            map16.put("train_type", new TableInfo.Column("train_type", "INTEGER", true, 0, null, 1));
            map16.put(DBTableConstants.DBFitPlanTable.FINISHED_COURSE, new TableInfo.Column(DBTableConstants.DBFitPlanTable.FINISHED_COURSE, "TEXT", false, 0, null, 1));
            map16.put("total_calorie", new TableInfo.Column("total_calorie", "INTEGER", true, 0, null, 1));
            map16.put("difficulty_level", new TableInfo.Column("difficulty_level", "INTEGER", true, 0, null, 1));
            map16.put("theory_calorie", new TableInfo.Column("theory_calorie", "INTEGER", true, 0, null, 1));
            map16.put("total_duration", new TableInfo.Column("total_duration", "INTEGER", true, 0, null, 1));
            map16.put("theory_duration", new TableInfo.Column("theory_duration", "INTEGER", true, 0, null, 1));
            map16.put(DBTableConstants.DBFitPlanTable.IMAGE_URL_DETAIL, new TableInfo.Column(DBTableConstants.DBFitPlanTable.IMAGE_URL_DETAIL, "TEXT", false, 0, null, 1));
            map16.put(DBTableConstants.DBFitPlanTable.IMAGE_URL_LIST, new TableInfo.Column(DBTableConstants.DBFitPlanTable.IMAGE_URL_LIST, "TEXT", false, 0, null, 1));
            map16.put(DBTableConstants.DBFitPlanTable.IMAGE_URL_JOINED, new TableInfo.Column(DBTableConstants.DBFitPlanTable.IMAGE_URL_JOINED, "TEXT", false, 0, null, 1));
            map16.put("join_time", new TableInfo.Column("join_time", "INTEGER", true, 0, null, 1));
            map16.put("update_time", new TableInfo.Column("update_time", "INTEGER", true, 0, null, 1));
            map16.put("modified_time", new TableInfo.Column("modified_time", "INTEGER", true, 0, null, 1));
            map16.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo31 = new TableInfo(DBTableConstants.DBFitPlanTable.TABLE_NAME, map16, new HashSet(0), new HashSet(0));
            TableInfo tableInfo32 = TableInfo.read(sQLiteConnection, DBTableConstants.DBFitPlanTable.TABLE_NAME);
            if (!tableInfo31.equals(tableInfo32)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBFitPlan(com.heytap.databaseengineservice.db.table.fitness.DBFitPlan).\n Expected:\n" + tableInfo31 + "\n Found:\n" + tableInfo32);
            }
            HashMap map17 = new HashMap(21);
            map17.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map17.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map17.put("course_id", new TableInfo.Column("course_id", "TEXT", false, 0, null, 1));
            map17.put("course_name", new TableInfo.Column("course_name", "TEXT", false, 0, null, 1));
            map17.put("course_detail", new TableInfo.Column("course_detail", "TEXT", false, 0, null, 1));
            map17.put("last_train_time", new TableInfo.Column("last_train_time", "INTEGER", true, 0, null, 1));
            map17.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            map17.put("finish_number", new TableInfo.Column("finish_number", "INTEGER", true, 0, null, 1));
            map17.put("number", new TableInfo.Column("number", "INTEGER", true, 0, null, 1));
            map17.put("train_type", new TableInfo.Column("train_type", "INTEGER", true, 0, null, 1));
            map17.put("total_calorie", new TableInfo.Column("total_calorie", "INTEGER", true, 0, null, 1));
            map17.put("difficulty_level", new TableInfo.Column("difficulty_level", "INTEGER", true, 0, null, 1));
            map17.put("theory_calorie", new TableInfo.Column("theory_calorie", "INTEGER", true, 0, null, 1));
            map17.put("total_duration", new TableInfo.Column("total_duration", "INTEGER", true, 0, null, 1));
            map17.put("theory_duration", new TableInfo.Column("theory_duration", "INTEGER", true, 0, null, 1));
            map17.put(DBTableConstants.DBFitCourseTable.IMAGE_URL_SHARE, new TableInfo.Column(DBTableConstants.DBFitCourseTable.IMAGE_URL_SHARE, "TEXT", false, 0, null, 1));
            map17.put("image_url_thumb", new TableInfo.Column("image_url_thumb", "TEXT", false, 0, null, 1));
            map17.put(DBTableConstants.DBFitCourseTable.IMAGE_URL_RECORD, new TableInfo.Column(DBTableConstants.DBFitCourseTable.IMAGE_URL_RECORD, "TEXT", false, 0, null, 1));
            map17.put("join_time", new TableInfo.Column("join_time", "INTEGER", true, 0, null, 1));
            map17.put("modified_time", new TableInfo.Column("modified_time", "INTEGER", true, 0, null, 1));
            map17.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo33 = new TableInfo(DBTableConstants.DBFitCourseTable.TABLE_NAME, map17, new HashSet(0), new HashSet(0));
            TableInfo tableInfo34 = TableInfo.read(sQLiteConnection, DBTableConstants.DBFitCourseTable.TABLE_NAME);
            if (!tableInfo33.equals(tableInfo34)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBFitCourse(com.heytap.databaseengineservice.db.table.fitness.DBFitCourse).\n Expected:\n" + tableInfo33 + "\n Found:\n" + tableInfo34);
            }
            HashMap map18 = new HashMap(33);
            map18.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map18.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map18.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map18.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.START_TIME_STAMP, new TableInfo.Column(DBTableConstants.ECGRecordTable.START_TIME_STAMP, "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.END_TIME_STAMP, new TableInfo.Column(DBTableConstants.ECGRecordTable.END_TIME_STAMP, "INTEGER", true, 0, null, 1));
            map18.put("ecg_id", new TableInfo.Column("ecg_id", "TEXT", false, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.HAND, new TableInfo.Column(DBTableConstants.ECGRecordTable.HAND, "INTEGER", true, 0, null, 1));
            map18.put("data", new TableInfo.Column("data", "TEXT", false, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.PPG_DATA, new TableInfo.Column(DBTableConstants.ECGRecordTable.PPG_DATA, "TEXT", false, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.AAC_DATA, new TableInfo.Column(DBTableConstants.ECGRecordTable.AAC_DATA, "TEXT", false, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.ECG_START_TIMESTAMP, new TableInfo.Column(DBTableConstants.ECGRecordTable.ECG_START_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.AAC_START_TIMESTAMP, new TableInfo.Column(DBTableConstants.ECGRecordTable.AAC_START_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map18.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
            map18.put("avg_heart_rate", new TableInfo.Column("avg_heart_rate", "INTEGER", true, 0, null, 1));
            map18.put("max_heart_rate", new TableInfo.Column("max_heart_rate", "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.DEVICE_VERSION, new TableInfo.Column(DBTableConstants.ECGRecordTable.DEVICE_VERSION, "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.EXPERT_INTERPRETATION, new TableInfo.Column(DBTableConstants.ECGRecordTable.EXPERT_INTERPRETATION, "TEXT", false, 0, null, 1));
            map18.put("algorithmsAnalyzeResult", new TableInfo.Column("algorithmsAnalyzeResult", "TEXT", false, 0, null, 1));
            map18.put("expertState", new TableInfo.Column("expertState", "INTEGER", true, 0, null, 1));
            map18.put("reportId", new TableInfo.Column("reportId", "TEXT", false, 0, null, 1));
            map18.put("serviceApplyId", new TableInfo.Column("serviceApplyId", "TEXT", false, 0, null, 1));
            map18.put("personState", new TableInfo.Column("personState", "TEXT", false, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.ECGAPPVERSION, new TableInfo.Column(DBTableConstants.ECGRecordTable.ECGAPPVERSION, "TEXT", false, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.APPVERSION, new TableInfo.Column(DBTableConstants.ECGRecordTable.APPVERSION, "TEXT", false, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.USERINFO, new TableInfo.Column(DBTableConstants.ECGRecordTable.USERINFO, "TEXT", false, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.ECGRESULTID, new TableInfo.Column(DBTableConstants.ECGRecordTable.ECGRESULTID, "TEXT", false, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.ECGRESULTNAME, new TableInfo.Column(DBTableConstants.ECGRecordTable.ECGRESULTNAME, "TEXT", false, 0, null, 1));
            map18.put("symptoms", new TableInfo.Column("symptoms", "TEXT", false, 0, null, 1));
            map18.put("source", new TableInfo.Column("source", "INTEGER", false, 0, null, 1));
            map18.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map18.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map18.put(DBTableConstants.ECGRecordTable.MODIFIED_TIME_STAMP, new TableInfo.Column(DBTableConstants.ECGRecordTable.MODIFIED_TIME_STAMP, "INTEGER", true, 0, null, 1));
            TableInfo tableInfo35 = new TableInfo(DBTableConstants.ECGRecordTable.TABLE_NAME, map18, new HashSet(0), new HashSet(0));
            TableInfo tableInfo36 = TableInfo.read(sQLiteConnection, DBTableConstants.ECGRecordTable.TABLE_NAME);
            if (!tableInfo35.equals(tableInfo36)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBECGRecord(com.heytap.databaseengineservice.db.table.DBECGRecord).\n Expected:\n" + tableInfo35 + "\n Found:\n" + tableInfo36);
            }
            HashMap map19 = new HashMap(25);
            map19.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map19.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.USER_WORKOUT_ID, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.USER_WORKOUT_ID, "INTEGER", true, 0, null, 1));
            map19.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.TYPE_ID, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.TYPE_ID, "TEXT", false, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.STAMINA_LEVEL, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.STAMINA_LEVEL, "REAL", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.HEYTAP_LEVEL, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.HEYTAP_LEVEL, "REAL", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.STAMINA_CHANGE, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.STAMINA_CHANGE, "REAL", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.AEROBIC_LEVEL, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.AEROBIC_LEVEL, "REAL", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.ANAEROBIC_LEVEL, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.ANAEROBIC_LEVEL, "REAL", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.HEART_RATE_MAX, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.HEART_RATE_MAX, "INTEGER", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.HEART_RATE_AVG, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.HEART_RATE_AVG, "INTEGER", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.HEART_RATE_MIN, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.HEART_RATE_MIN, "INTEGER", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_MAX_USE, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_MAX_USE, "INTEGER", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.STAMINA_END, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.STAMINA_END, "INTEGER", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_END, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_END, "INTEGER", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.VO2_MAX, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.VO2_MAX, "REAL", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.TRAINING_EFFECT_AEROBIC, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.TRAINING_EFFECT_AEROBIC, "REAL", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.DISTANCE_KM_MAX, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.DISTANCE_KM_MAX, "REAL", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.PREV_AEROBIC_PTC, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.PREV_AEROBIC_PTC, "REAL", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.PREV_ANAEROBIC_PTC, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.PREV_ANAEROBIC_PTC, "REAL", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.CHECKSUM, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.CHECKSUM, "TEXT", false, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.CHECKSUM_01, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.CHECKSUM_01, "TEXT", false, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.MODIFIED_TIME_STAMP, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.MODIFIED_TIME_STAMP, "INTEGER", true, 0, null, 1));
            map19.put(DBTableConstants.PhysicalFitnessTable.WORKOUT_STATUS, new TableInfo.Column(DBTableConstants.PhysicalFitnessTable.WORKOUT_STATUS, "INTEGER", true, 0, null, 1));
            TableInfo tableInfo37 = new TableInfo(DBTableConstants.PhysicalFitnessTable.TABLE_NAME, map19, new HashSet(0), new HashSet(0));
            TableInfo tableInfo38 = TableInfo.read(sQLiteConnection, DBTableConstants.PhysicalFitnessTable.TABLE_NAME);
            if (!tableInfo37.equals(tableInfo38)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBPhysicalFitness(com.heytap.databaseengineservice.db.table.DBPhysicalFitness).\n Expected:\n" + tableInfo37 + "\n Found:\n" + tableInfo38);
            }
            HashMap map20 = new HashMap(11);
            map20.put("_id", new TableInfo.Column("_id", "INTEGER", true, 0, null, 1));
            map20.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map20.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map20.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map20.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map20.put(DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_TYPE, new TableInfo.Column(DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_TYPE, "INTEGER", true, 4, null, 1));
            map20.put(DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_VALUE, new TableInfo.Column(DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_VALUE, "INTEGER", true, 0, null, 1));
            map20.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map20.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map20.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map20.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo39 = new TableInfo(DBTableConstants.DBBloodOxygenSaturationTable.TABLE_NAME, map20, new HashSet(0), new HashSet(0));
            TableInfo tableInfo40 = TableInfo.read(sQLiteConnection, DBTableConstants.DBBloodOxygenSaturationTable.TABLE_NAME);
            if (!tableInfo39.equals(tableInfo40)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBBloodOxygenSaturation(com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation).\n Expected:\n" + tableInfo39 + "\n Found:\n" + tableInfo40);
            }
            HashMap map21 = new HashMap(16);
            map21.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map21.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map21.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map21.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map21.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
            map21.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map21.put(DBTableConstants.DBBloodOxygenSaturationDataStatTable.MAX_BLOOD_OXYGEN_SATURATION, new TableInfo.Column(DBTableConstants.DBBloodOxygenSaturationDataStatTable.MAX_BLOOD_OXYGEN_SATURATION, "INTEGER", true, 0, null, 1));
            map21.put(DBTableConstants.DBBloodOxygenSaturationDataStatTable.MIN_BLOOD_OXYGEN_SATURATION, new TableInfo.Column(DBTableConstants.DBBloodOxygenSaturationDataStatTable.MIN_BLOOD_OXYGEN_SATURATION, "INTEGER", true, 0, null, 1));
            map21.put(DBTableConstants.DBBloodOxygenSaturationDataStatTable.AVERAGE_BLOOD_OXYGEN_SATURATION, new TableInfo.Column(DBTableConstants.DBBloodOxygenSaturationDataStatTable.AVERAGE_BLOOD_OXYGEN_SATURATION, "INTEGER", true, 0, null, 1));
            map21.put(DBTableConstants.DBBloodOxygenSaturationDataStatTable.BLOOD_OXYGEN_SATURATION_DROP, new TableInfo.Column(DBTableConstants.DBBloodOxygenSaturationDataStatTable.BLOOD_OXYGEN_SATURATION_DROP, "INTEGER", true, 0, null, 1));
            map21.put(DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_TOTAL_TIME, new TableInfo.Column(DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_TOTAL_TIME, "INTEGER", true, 0, null, 1));
            map21.put(DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_DAY, new TableInfo.Column(DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_DAY, "INTEGER", true, 0, null, 1));
            map21.put("metadata", new TableInfo.Column("metadata", "TEXT", false, 0, null, 1));
            map21.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map21.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map21.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo41 = new TableInfo(DBTableConstants.DBBloodOxygenSaturationDataStatTable.TABLE_NAME, map21, new HashSet(0), new HashSet(0));
            TableInfo tableInfo42 = TableInfo.read(sQLiteConnection, DBTableConstants.DBBloodOxygenSaturationDataStatTable.TABLE_NAME);
            if (!tableInfo41.equals(tableInfo42)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBBloodOxygenSaturationDataStat(com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat).\n Expected:\n" + tableInfo41 + "\n Found:\n" + tableInfo42);
            }
            HashMap map22 = new HashMap(14);
            map22.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map22.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map22.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map22.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map22.put("device_category", new TableInfo.Column("device_category", "TEXT", false, 0, null, 1));
            map22.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 0, null, 1));
            map22.put("end_time", new TableInfo.Column("end_time", "INTEGER", true, 0, null, 1));
            map22.put(DBTableConstants.DBHealthOriginDataTable.DATA_TYPE, new TableInfo.Column(DBTableConstants.DBHealthOriginDataTable.DATA_TYPE, "INTEGER", true, 0, null, 1));
            map22.put("data", new TableInfo.Column("data", "TEXT", false, 0, null, 1));
            map22.put("metadata", new TableInfo.Column("metadata", "TEXT", false, 0, null, 1));
            map22.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
            map22.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map22.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map22.put("del", new TableInfo.Column("del", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo43 = new TableInfo(DBTableConstants.DBHealthOriginDataTable.TABLE_NAME, map22, new HashSet(0), new HashSet(0));
            TableInfo tableInfo44 = TableInfo.read(sQLiteConnection, DBTableConstants.DBHealthOriginDataTable.TABLE_NAME);
            if (!tableInfo43.equals(tableInfo44)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHealthOriginData(com.heytap.databaseengineservice.db.table.DBHealthOriginData).\n Expected:\n" + tableInfo43 + "\n Found:\n" + tableInfo44);
            }
            HashMap map23 = new HashMap(13);
            map23.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map23.put(DBTableConstants.DBSpaceInfoTable.STRATEGY_CODE, new TableInfo.Column(DBTableConstants.DBSpaceInfoTable.STRATEGY_CODE, "TEXT", false, 0, null, 1));
            map23.put(DBTableConstants.DBSpaceInfoTable.CONTAINER_TYPE, new TableInfo.Column(DBTableConstants.DBSpaceInfoTable.CONTAINER_TYPE, "INTEGER", true, 0, null, 1));
            map23.put(DBTableConstants.DBSpaceInfoTable.CONTAINER_CODE, new TableInfo.Column(DBTableConstants.DBSpaceInfoTable.CONTAINER_CODE, "TEXT", false, 0, null, 1));
            map23.put(DBTableConstants.DBSpaceInfoTable.PAGE_CODE, new TableInfo.Column(DBTableConstants.DBSpaceInfoTable.PAGE_CODE, "TEXT", false, 0, null, 1));
            map23.put(DBTableConstants.DBSpaceInfoTable.CARD_CODE, new TableInfo.Column(DBTableConstants.DBSpaceInfoTable.CARD_CODE, "TEXT", false, 0, null, 1));
            map23.put(DBTableConstants.DBSpaceInfoTable.CONTAINER_TITLE, new TableInfo.Column(DBTableConstants.DBSpaceInfoTable.CONTAINER_TITLE, "TEXT", false, 0, null, 1));
            map23.put(DBTableConstants.DBSpaceInfoTable.MORE_TITLE, new TableInfo.Column(DBTableConstants.DBSpaceInfoTable.MORE_TITLE, "TEXT", false, 0, null, 1));
            map23.put(DBTableConstants.DBSpaceInfoTable.MORE_JUMPURL, new TableInfo.Column(DBTableConstants.DBSpaceInfoTable.MORE_JUMPURL, "TEXT", false, 0, null, 1));
            map23.put(DBTableConstants.DBSpaceInfoTable.DISPLAY_STARTTIME, new TableInfo.Column(DBTableConstants.DBSpaceInfoTable.DISPLAY_STARTTIME, "INTEGER", true, 0, null, 1));
            map23.put(DBTableConstants.DBSpaceInfoTable.DISPLAY_ENDTIME, new TableInfo.Column(DBTableConstants.DBSpaceInfoTable.DISPLAY_ENDTIME, "INTEGER", true, 0, null, 1));
            map23.put("priority", new TableInfo.Column("priority", "INTEGER", true, 0, null, 1));
            map23.put(DBTableConstants.DBSpaceInfoTable.MATERIELLIST, new TableInfo.Column(DBTableConstants.DBSpaceInfoTable.MATERIELLIST, "TEXT", false, 0, null, 1));
            TableInfo tableInfo45 = new TableInfo(DBTableConstants.DBSpaceInfoTable.TABLE_NAME, map23, new HashSet(0), new HashSet(0));
            TableInfo tableInfo46 = TableInfo.read(sQLiteConnection, DBTableConstants.DBSpaceInfoTable.TABLE_NAME);
            if (!tableInfo45.equals(tableInfo46)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSpaceInfo(com.heytap.databaseengineservice.db.table.space.DBSpaceInfo).\n Expected:\n" + tableInfo45 + "\n Found:\n" + tableInfo46);
            }
            HashMap map24 = new HashMap(14);
            map24.put("_id", new TableInfo.Column("_id", "INTEGER", true, 0, null, 1));
            map24.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map24.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map24.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map24.put("device_name", new TableInfo.Column("device_name", "TEXT", false, 0, null, 1));
            map24.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map24.put(DBTableConstants.DBStressTable.STRESS_TYPE, new TableInfo.Column(DBTableConstants.DBStressTable.STRESS_TYPE, "INTEGER", true, 4, null, 1));
            map24.put("stress_value", new TableInfo.Column("stress_value", "INTEGER", true, 0, null, 1));
            map24.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map24.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map24.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map24.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map24.put(DBTableConstants.DBStressTable.SDNN, new TableInfo.Column(DBTableConstants.DBStressTable.SDNN, "INTEGER", false, 0, null, 1));
            map24.put(DBTableConstants.DBStressTable.RMSSD, new TableInfo.Column(DBTableConstants.DBStressTable.RMSSD, "INTEGER", false, 0, null, 1));
            TableInfo tableInfo47 = new TableInfo(DBTableConstants.DBStressTable.TABLE_NAME, map24, new HashSet(0), new HashSet(0));
            TableInfo tableInfo48 = TableInfo.read(sQLiteConnection, DBTableConstants.DBStressTable.TABLE_NAME);
            if (!tableInfo47.equals(tableInfo48)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBStressTable(com.heytap.databaseengineservice.db.table.stress.DBStress).\n Expected:\n" + tableInfo47 + "\n Found:\n" + tableInfo48);
            }
            HashMap map25 = new HashMap(18);
            map25.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map25.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map25.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map25.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map25.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
            map25.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map25.put("max_hr", new TableInfo.Column("max_hr", "INTEGER", true, 0, null, 1));
            map25.put("min_hr", new TableInfo.Column("min_hr", "INTEGER", true, 0, null, 1));
            map25.put("average_hr", new TableInfo.Column("average_hr", "INTEGER", true, 0, null, 1));
            map25.put("max_stress_timestamp", new TableInfo.Column("max_stress_timestamp", "INTEGER", true, 0, null, 1));
            map25.put(DBTableConstants.DBStressDataStatTable.RELAX_STRESS_TOTAL_TIME, new TableInfo.Column(DBTableConstants.DBStressDataStatTable.RELAX_STRESS_TOTAL_TIME, "INTEGER", true, 0, null, 1));
            map25.put(DBTableConstants.DBStressDataStatTable.NORMAL_STRESS_TOTAL_TIME, new TableInfo.Column(DBTableConstants.DBStressDataStatTable.NORMAL_STRESS_TOTAL_TIME, "INTEGER", true, 0, null, 1));
            map25.put(DBTableConstants.DBStressDataStatTable.MIDDLE_STRESS_TOTAL_TIME, new TableInfo.Column(DBTableConstants.DBStressDataStatTable.MIDDLE_STRESS_TOTAL_TIME, "INTEGER", true, 0, null, 1));
            map25.put(DBTableConstants.DBStressDataStatTable.HIGH_STRESS_TOTAL_TIME, new TableInfo.Column(DBTableConstants.DBStressDataStatTable.HIGH_STRESS_TOTAL_TIME, "INTEGER", true, 0, null, 1));
            map25.put("metadata", new TableInfo.Column("metadata", "TEXT", false, 0, null, 1));
            map25.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map25.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map25.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo49 = new TableInfo(DBTableConstants.DBStressDataStatTable.TABLE_NAME, map25, new HashSet(0), new HashSet(0));
            TableInfo tableInfo50 = TableInfo.read(sQLiteConnection, DBTableConstants.DBStressDataStatTable.TABLE_NAME);
            if (!tableInfo49.equals(tableInfo50)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBStressDataStatTable(com.heytap.databaseengineservice.db.table.stress.DBStressDataStat).\n Expected:\n" + tableInfo49 + "\n Found:\n" + tableInfo50);
            }
            HashMap map26 = new HashMap(12);
            map26.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map26.put(DBTableConstants.DBFamilyMemberInfoTable.USER_NAME, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.USER_NAME, "TEXT", false, 0, null, 1));
            map26.put("sub_account", new TableInfo.Column("sub_account", "INTEGER", true, 0, null, 1));
            map26.put("user_tag_id", new TableInfo.Column("user_tag_id", "TEXT", true, 2, null, 1));
            map26.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
            map26.put(DBTableConstants.DBFamilyMemberInfoTable.SEX, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.SEX, "TEXT", false, 0, null, 1));
            map26.put(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "TEXT", false, 0, null, 1));
            map26.put(DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY, "TEXT", false, 0, null, 1));
            map26.put(DBTableConstants.DBFamilyMemberInfoTable.AVATAR, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.AVATAR, "TEXT", false, 0, null, 1));
            map26.put(DBTableConstants.DBFamilyMemberInfoTable.LAST_WEIGHT, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.LAST_WEIGHT, "INTEGER", true, 0, null, 1));
            map26.put(DBTableConstants.DBFamilyMemberInfoTable.CREATED_TIMESTAMP, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.CREATED_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map26.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo51 = new TableInfo(DBTableConstants.DBFamilyMemberInfoTable.TABLE_NAME, map26, new HashSet(0), new HashSet(0));
            TableInfo tableInfo52 = TableInfo.read(sQLiteConnection, DBTableConstants.DBFamilyMemberInfoTable.TABLE_NAME);
            if (!tableInfo51.equals(tableInfo52)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBFamilyMemberInfoTable(com.heytap.databaseengineservice.db.table.weight.DBFamilyMemberInfo).\n Expected:\n" + tableInfo51 + "\n Found:\n" + tableInfo52);
            }
            HashMap map27 = new HashMap(19);
            map27.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map27.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 0, null, 1));
            map27.put(DBTableConstants.DBWeightBodyFatTable.SN, new TableInfo.Column(DBTableConstants.DBWeightBodyFatTable.SN, "TEXT", false, 0, null, 1));
            map27.put(DBTableConstants.DBWeightBodyFatTable.OPEN_ID, new TableInfo.Column(DBTableConstants.DBWeightBodyFatTable.OPEN_ID, "TEXT", false, 0, null, 1));
            map27.put(DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL, new TableInfo.Column(DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL, "INTEGER", true, 0, null, 1));
            map27.put(DBTableConstants.DBWeightBodyFatTable.RESISTANCE, new TableInfo.Column(DBTableConstants.DBWeightBodyFatTable.RESISTANCE, "TEXT", false, 0, null, 1));
            map27.put(DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP, new TableInfo.Column(DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map27.put("sub_account", new TableInfo.Column("sub_account", "INTEGER", true, 0, null, 1));
            map27.put("user_tag_id", new TableInfo.Column("user_tag_id", "TEXT", true, 2, null, 1));
            map27.put(DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID, new TableInfo.Column(DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID, "TEXT", true, 0, null, 1));
            map27.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
            map27.put("weight", new TableInfo.Column("weight", "TEXT", false, 0, null, 1));
            map27.put(DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID, new TableInfo.Column(DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID, "TEXT", true, 3, null, 1));
            map27.put("bmi", new TableInfo.Column("bmi", "TEXT", false, 0, null, 1));
            map27.put(DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS, new TableInfo.Column(DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS, "INTEGER", true, 0, null, 1));
            map27.put("body_style_text", new TableInfo.Column("body_style_text", "TEXT", false, 0, null, 1));
            map27.put("body_advice_text", new TableInfo.Column("body_advice_text", "TEXT", false, 0, null, 1));
            map27.put("metadata", new TableInfo.Column("metadata", "TEXT", false, 0, null, 1));
            map27.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo53 = new TableInfo(DBTableConstants.DBWeightBodyFatTable.TABLE_NAME, map27, new HashSet(0), new HashSet(0));
            TableInfo tableInfo54 = TableInfo.read(sQLiteConnection, DBTableConstants.DBWeightBodyFatTable.TABLE_NAME);
            if (!tableInfo53.equals(tableInfo54)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBWeightBodyFatTable(com.heytap.databaseengineservice.db.table.weight.DBWeightBodyFat).\n Expected:\n" + tableInfo53 + "\n Found:\n" + tableInfo54);
            }
            HashMap map28 = new HashMap(14);
            map28.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map28.put("user_tag_id", new TableInfo.Column("user_tag_id", "TEXT", true, 2, null, 1));
            map28.put(DBWeightGoal.EFFECTIVE_DATE, new TableInfo.Column(DBWeightGoal.EFFECTIVE_DATE, "INTEGER", true, 0, null, 1));
            map28.put(DBWeightGoal.INITIAL_WEIGHT_G, new TableInfo.Column(DBWeightGoal.INITIAL_WEIGHT_G, "INTEGER", true, 0, null, 1));
            map28.put(DBWeightGoal.TARGET_WEIGHT_G, new TableInfo.Column(DBWeightGoal.TARGET_WEIGHT_G, "INTEGER", true, 0, null, 1));
            map28.put(DBWeightGoal.EXPECTED_ACHIEVE_DATE, new TableInfo.Column(DBWeightGoal.EXPECTED_ACHIEVE_DATE, "INTEGER", true, 0, null, 1));
            map28.put(DBWeightGoal.CREATED_AT, new TableInfo.Column(DBWeightGoal.CREATED_AT, "INTEGER", true, 3, null, 1));
            map28.put(DBWeightGoal.GOAL_DIRECTION, new TableInfo.Column(DBWeightGoal.GOAL_DIRECTION, "INTEGER", true, 0, null, 1));
            map28.put(DBWeightGoal.LATEST_WEIGHT_G, new TableInfo.Column(DBWeightGoal.LATEST_WEIGHT_G, "INTEGER", true, 0, null, 1));
            map28.put(DBWeightGoal.LATEST_WEIGHT_TIMESTAMP, new TableInfo.Column(DBWeightGoal.LATEST_WEIGHT_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map28.put("state", new TableInfo.Column("state", "INTEGER", true, 0, null, 1));
            map28.put(DBWeightGoal.ACTUAL_END_DATE, new TableInfo.Column(DBWeightGoal.ACTUAL_END_DATE, "INTEGER", true, 0, null, 1));
            map28.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map28.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo55 = new TableInfo(DBWeightGoal.TABLE_NAME, map28, new HashSet(0), new HashSet(0));
            TableInfo tableInfo56 = TableInfo.read(sQLiteConnection, DBWeightGoal.TABLE_NAME);
            if (!tableInfo55.equals(tableInfo56)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBWeightGoal(com.heytap.databaseengineservice.db.table.weight.DBWeightGoal).\n Expected:\n" + tableInfo55 + "\n Found:\n" + tableInfo56);
            }
            HashMap map29 = new HashMap(15);
            map29.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map29.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map29.put("ssoid", new TableInfo.Column("ssoid", "TEXT", false, 0, null, 1));
            map29.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map29.put(DBTableConstants.DBHeartRateWarningTable.WARNING_TYPE, new TableInfo.Column(DBTableConstants.DBHeartRateWarningTable.WARNING_TYPE, "INTEGER", true, 0, null, 1));
            map29.put(DBTableConstants.DBHeartRateWarningTable.WARNING_HEART_RATE_TYPE, new TableInfo.Column(DBTableConstants.DBHeartRateWarningTable.WARNING_HEART_RATE_TYPE, "INTEGER", true, 0, null, 1));
            map29.put(DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE, new TableInfo.Column(DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE, "INTEGER", true, 0, null, 1));
            map29.put("max_heart_rate", new TableInfo.Column("max_heart_rate", "INTEGER", true, 0, null, 1));
            map29.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 0, null, 1));
            map29.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 0, null, 1));
            map29.put(DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE_THRESHOLD, new TableInfo.Column(DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE_THRESHOLD, "INTEGER", true, 0, null, 1));
            map29.put(DBTableConstants.DBHeartRateWarningTable.MAX_HEART_RATE_THRESHOLD, new TableInfo.Column(DBTableConstants.DBHeartRateWarningTable.MAX_HEART_RATE_THRESHOLD, "INTEGER", true, 0, null, 1));
            map29.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map29.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map29.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo57 = new TableInfo(DBTableConstants.DBHeartRateWarningTable.TABLE_NAME, map29, new HashSet(0), new HashSet(0));
            TableInfo tableInfo58 = TableInfo.read(sQLiteConnection, DBTableConstants.DBHeartRateWarningTable.TABLE_NAME);
            if (!tableInfo57.equals(tableInfo58)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHeartRateWarning(com.heytap.databaseengineservice.db.table.DBHeartRateWarning).\n Expected:\n" + tableInfo57 + "\n Found:\n" + tableInfo58);
            }
            HashMap map30 = new HashMap(20);
            map30.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map30.put("course_id", new TableInfo.Column("course_id", "TEXT", true, 2, null, 1));
            map30.put(DBTableConstants.DBThirdPartFitCourseTable.COURSE_SOURCE, new TableInfo.Column(DBTableConstants.DBThirdPartFitCourseTable.COURSE_SOURCE, "INTEGER", true, 0, null, 1));
            map30.put("course_name", new TableInfo.Column("course_name", "TEXT", false, 0, null, 1));
            map30.put("course_detail", new TableInfo.Column("course_detail", "TEXT", false, 0, null, 1));
            map30.put("total_duration", new TableInfo.Column("total_duration", "INTEGER", true, 0, null, 1));
            map30.put("total_calorie", new TableInfo.Column("total_calorie", "INTEGER", true, 0, null, 1));
            map30.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
            map30.put(DBTableConstants.DBThirdPartFitCourseTable.DELETED_TIMESTAMP, new TableInfo.Column(DBTableConstants.DBThirdPartFitCourseTable.DELETED_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map30.put("last_train_time", new TableInfo.Column("last_train_time", "INTEGER", true, 0, null, 1));
            map30.put("finish_number", new TableInfo.Column("finish_number", "INTEGER", true, 0, null, 1));
            map30.put("sport_mode", new TableInfo.Column("sport_mode", "INTEGER", true, 0, null, 1));
            map30.put("difficulty_level", new TableInfo.Column("difficulty_level", "INTEGER", true, 0, null, 1));
            map30.put("theory_calorie", new TableInfo.Column("theory_calorie", "INTEGER", true, 0, null, 1));
            map30.put("theory_duration", new TableInfo.Column("theory_duration", "INTEGER", true, 0, null, 1));
            map30.put("image_url_thumb", new TableInfo.Column("image_url_thumb", "TEXT", false, 0, null, 1));
            map30.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            map30.put("join_time", new TableInfo.Column("join_time", "INTEGER", true, 0, null, 1));
            map30.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map30.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo59 = new TableInfo(DBTableConstants.DBThirdPartFitCourseTable.TABLE_NAME, map30, new HashSet(0), new HashSet(0));
            TableInfo tableInfo60 = TableInfo.read(sQLiteConnection, DBTableConstants.DBThirdPartFitCourseTable.TABLE_NAME);
            if (!tableInfo59.equals(tableInfo60)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBThirdPartFitCourse(com.heytap.databaseengineservice.db.table.fitness.DBThirdPartFitCourse).\n Expected:\n" + tableInfo59 + "\n Found:\n" + tableInfo60);
            }
            HashMap map31 = new HashMap(19);
            map31.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map31.put(DBTableConstants.BloodPressure.MANUFACTURER, new TableInfo.Column(DBTableConstants.BloodPressure.MANUFACTURER, "INTEGER", true, 0, null, 1));
            map31.put("model", new TableInfo.Column("model", "TEXT", false, 0, null, 1));
            map31.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map31.put(DBTableConstants.BloodPressure.MEASURE_TIMESTAMP, new TableInfo.Column(DBTableConstants.BloodPressure.MEASURE_TIMESTAMP, "INTEGER", true, 3, null, 1));
            map31.put(DBTableConstants.BloodPressure.BP_TYPE, new TableInfo.Column(DBTableConstants.BloodPressure.BP_TYPE, "INTEGER", true, 0, null, 1));
            map31.put(DBTableConstants.BloodPressure.SYSTOLIC, new TableInfo.Column(DBTableConstants.BloodPressure.SYSTOLIC, "INTEGER", true, 0, null, 1));
            map31.put(DBTableConstants.BloodPressure.DIASTOLIC, new TableInfo.Column(DBTableConstants.BloodPressure.DIASTOLIC, "INTEGER", true, 0, null, 1));
            map31.put(DBTableConstants.BloodPressure.PULSE, new TableInfo.Column(DBTableConstants.BloodPressure.PULSE, "INTEGER", true, 0, null, 1));
            map31.put(DBTableConstants.BloodPressure.ARRHYTHMIA_FLG, new TableInfo.Column(DBTableConstants.BloodPressure.ARRHYTHMIA_FLG, "INTEGER", true, 0, null, 1));
            map31.put(DBTableConstants.BloodPressure.BM_FLG, new TableInfo.Column(DBTableConstants.BloodPressure.BM_FLG, "INTEGER", true, 0, null, 1));
            map31.put(DBTableConstants.BloodPressure.CWS_FLG, new TableInfo.Column(DBTableConstants.BloodPressure.CWS_FLG, "INTEGER", true, 0, null, 1));
            map31.put(DBTableConstants.BloodPressure.EVALUATION, new TableInfo.Column(DBTableConstants.BloodPressure.EVALUATION, "INTEGER", true, 0, null, 1));
            map31.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map31.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map31.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map31.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map31.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
            map31.put(DBTableConstants.BloodPressure.COLLECT_EXCEPTION_TYPE, new TableInfo.Column(DBTableConstants.BloodPressure.COLLECT_EXCEPTION_TYPE, "INTEGER", true, 0, null, 1));
            TableInfo tableInfo61 = new TableInfo(DBTableConstants.BloodPressure.DETAIL_TABLE_NAME, map31, new HashSet(0), new HashSet(0));
            TableInfo tableInfo62 = TableInfo.read(sQLiteConnection, DBTableConstants.BloodPressure.DETAIL_TABLE_NAME);
            if (!tableInfo61.equals(tableInfo62)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBBloodPressure(com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressure).\n Expected:\n" + tableInfo61 + "\n Found:\n" + tableInfo62);
            }
            HashMap map32 = new HashMap(19);
            map32.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map32.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map32.put(DBTableConstants.BloodPressure.BP_TYPE, new TableInfo.Column(DBTableConstants.BloodPressure.BP_TYPE, "INTEGER", true, 3, null, 1));
            map32.put(DBTableConstants.BloodPressure.MAX_SYSTOLIC, new TableInfo.Column(DBTableConstants.BloodPressure.MAX_SYSTOLIC, "INTEGER", true, 0, null, 1));
            map32.put(DBTableConstants.BloodPressure.MIN_SYSTOLIC, new TableInfo.Column(DBTableConstants.BloodPressure.MIN_SYSTOLIC, "INTEGER", true, 0, null, 1));
            map32.put(DBTableConstants.BloodPressure.AVG_SYSTOLIC, new TableInfo.Column(DBTableConstants.BloodPressure.AVG_SYSTOLIC, "INTEGER", true, 0, "0", 1));
            map32.put(DBTableConstants.BloodPressure.MAX_DIASTOLIC, new TableInfo.Column(DBTableConstants.BloodPressure.MAX_DIASTOLIC, "INTEGER", true, 0, null, 1));
            map32.put(DBTableConstants.BloodPressure.MIN_DIASTOLIC, new TableInfo.Column(DBTableConstants.BloodPressure.MIN_DIASTOLIC, "INTEGER", true, 0, null, 1));
            map32.put(DBTableConstants.BloodPressure.AVG_DIASTOLIC, new TableInfo.Column(DBTableConstants.BloodPressure.AVG_DIASTOLIC, "INTEGER", true, 0, "0", 1));
            map32.put(DBTableConstants.BloodPressure.NORMAL_TIMES, new TableInfo.Column(DBTableConstants.BloodPressure.NORMAL_TIMES, "INTEGER", true, 0, null, 1));
            map32.put(DBTableConstants.BloodPressure.HIGH_NORMAL_TIMES, new TableInfo.Column(DBTableConstants.BloodPressure.HIGH_NORMAL_TIMES, "INTEGER", true, 0, "0", 1));
            map32.put(DBTableConstants.BloodPressure.MILD_HYPERTENSION_TIMES, new TableInfo.Column(DBTableConstants.BloodPressure.MILD_HYPERTENSION_TIMES, "INTEGER", true, 0, "0", 1));
            map32.put(DBTableConstants.BloodPressure.MODERATE_HYPERTENSION_TIMES, new TableInfo.Column(DBTableConstants.BloodPressure.MODERATE_HYPERTENSION_TIMES, "INTEGER", true, 0, "0", 1));
            map32.put(DBTableConstants.BloodPressure.SEVERE_HYPERTENSION_TIMES, new TableInfo.Column(DBTableConstants.BloodPressure.SEVERE_HYPERTENSION_TIMES, "INTEGER", true, 0, "0", 1));
            map32.put(DBTableConstants.BloodPressure.HIGH_TIMES, new TableInfo.Column(DBTableConstants.BloodPressure.HIGH_TIMES, "INTEGER", true, 0, null, 1));
            map32.put(DBTableConstants.BloodPressure.LOW_TIMES, new TableInfo.Column(DBTableConstants.BloodPressure.LOW_TIMES, "INTEGER", true, 0, null, 1));
            map32.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map32.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map32.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo63 = new TableInfo(DBTableConstants.BloodPressure.STAT_TABLE_NAME, map32, new HashSet(0), new HashSet(0));
            TableInfo tableInfo64 = TableInfo.read(sQLiteConnection, DBTableConstants.BloodPressure.STAT_TABLE_NAME);
            if (!tableInfo63.equals(tableInfo64)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBBloodPressureStat(com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressureStat).\n Expected:\n" + tableInfo63 + "\n Found:\n" + tableInfo64);
            }
            HashMap map33 = new HashMap(11);
            map33.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map33.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map33.put("device_name", new TableInfo.Column("device_name", "TEXT", false, 0, null, 1));
            map33.put("data_created_timestamp", new TableInfo.Column("data_created_timestamp", "INTEGER", true, 3, null, 1));
            map33.put(DBTableConstants.DBHearingHealthTable.DB_VALUE, new TableInfo.Column(DBTableConstants.DBHearingHealthTable.DB_VALUE, "REAL", true, 0, null, 1));
            map33.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
            map33.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map33.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map33.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            map33.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map33.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo65 = new TableInfo(DBTableConstants.DBHearingHealthTable.TABLE_NAME, map33, new HashSet(0), new HashSet(0));
            TableInfo tableInfo66 = TableInfo.read(sQLiteConnection, DBTableConstants.DBHearingHealthTable.TABLE_NAME);
            if (!tableInfo65.equals(tableInfo66)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHearingHealthTable(com.heytap.databaseengineservice.db.table.DBHearingHealth).\n Expected:\n" + tableInfo65 + "\n Found:\n" + tableInfo66);
            }
            HashMap map34 = new HashMap(13);
            map34.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map34.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map34.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map34.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map34.put("max_value", new TableInfo.Column("max_value", "REAL", true, 0, null, 1));
            map34.put("min_value", new TableInfo.Column("min_value", "REAL", true, 0, null, 1));
            map34.put(DBTableConstants.DBHearingHealthStatTable.AVERAGE_VALUE, new TableInfo.Column(DBTableConstants.DBHearingHealthStatTable.AVERAGE_VALUE, "REAL", true, 0, null, 1));
            map34.put(DBTableConstants.DBHearingHealthStatTable.EXPOSURE, new TableInfo.Column(DBTableConstants.DBHearingHealthStatTable.EXPOSURE, "REAL", true, 0, null, 1));
            map34.put("total_duration", new TableInfo.Column("total_duration", "INTEGER", true, 0, null, 1));
            map34.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            map34.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map34.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map34.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo67 = new TableInfo(DBTableConstants.DBHearingHealthStatTable.TABLE_NAME, map34, new HashSet(0), new HashSet(0));
            TableInfo tableInfo68 = TableInfo.read(sQLiteConnection, DBTableConstants.DBHearingHealthStatTable.TABLE_NAME);
            if (!tableInfo67.equals(tableInfo68)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBHearingHealthStatTable(com.heytap.databaseengineservice.db.table.DBHearingHealthStat).\n Expected:\n" + tableInfo67 + "\n Found:\n" + tableInfo68);
            }
            HashMap map35 = new HashMap(17);
            map35.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map35.put("gender", new TableInfo.Column("gender", "INTEGER", true, 0, null, 1));
            map35.put("age_range", new TableInfo.Column("age_range", "INTEGER", true, 0, null, 1));
            map35.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", false, 0, null, 1));
            map35.put("train_time", new TableInfo.Column("train_time", "INTEGER", true, 3, null, 1));
            map35.put(DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_ID, new TableInfo.Column(DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_ID, "INTEGER", true, 0, null, 1));
            map35.put(DBTableConstants.DBPhysiqueMeasureDetailTable.EVALUATION_NAME, new TableInfo.Column(DBTableConstants.DBPhysiqueMeasureDetailTable.EVALUATION_NAME, "TEXT", false, 0, null, 1));
            map35.put(DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_PARENT_ID, new TableInfo.Column(DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_PARENT_ID, "INTEGER", true, 2, null, 1));
            map35.put("train_result", new TableInfo.Column("train_result", "INTEGER", true, 0, null, 1));
            map35.put("train_evaluation", new TableInfo.Column("train_evaluation", "INTEGER", true, 0, null, 1));
            map35.put("train_rank", new TableInfo.Column("train_rank", "REAL", true, 0, null, 1));
            map35.put("train_score", new TableInfo.Column("train_score", "INTEGER", true, 0, null, 1));
            map35.put("last_score", new TableInfo.Column("last_score", "INTEGER", true, 0, null, 1));
            map35.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            map35.put("update_timestamp", new TableInfo.Column("update_timestamp", "INTEGER", true, 0, null, 1));
            map35.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map35.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo69 = new TableInfo(DBTableConstants.DBPhysiqueMeasureDetailTable.TABLE_NAME, map35, new HashSet(0), new HashSet(0));
            TableInfo tableInfo70 = TableInfo.read(sQLiteConnection, DBTableConstants.DBPhysiqueMeasureDetailTable.TABLE_NAME);
            if (!tableInfo69.equals(tableInfo70)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBPhysiqueMeasureDetail(com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureDetail).\n Expected:\n" + tableInfo69 + "\n Found:\n" + tableInfo70);
            }
            HashMap map36 = new HashMap(15);
            map36.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map36.put("gender", new TableInfo.Column("gender", "INTEGER", true, 0, null, 1));
            map36.put("age_range", new TableInfo.Column("age_range", "INTEGER", true, 0, null, 1));
            map36.put("train_time", new TableInfo.Column("train_time", "INTEGER", true, 2, null, 1));
            map36.put("train_result", new TableInfo.Column("train_result", "INTEGER", true, 0, null, 1));
            map36.put("train_evaluation", new TableInfo.Column("train_evaluation", "INTEGER", true, 0, null, 1));
            map36.put("train_rank", new TableInfo.Column("train_rank", "REAL", true, 0, null, 1));
            map36.put("train_score", new TableInfo.Column("train_score", "INTEGER", true, 0, null, 1));
            map36.put("last_score", new TableInfo.Column("last_score", "INTEGER", true, 0, null, 1));
            map36.put(DBTableConstants.DBPhysiqueMeasureAllTable.COMPLETE_COUNT, new TableInfo.Column(DBTableConstants.DBPhysiqueMeasureAllTable.COMPLETE_COUNT, "INTEGER", true, 0, null, 1));
            map36.put(DBTableConstants.DBPhysiqueMeasureAllTable.TRAIN_CONCLUSION, new TableInfo.Column(DBTableConstants.DBPhysiqueMeasureAllTable.TRAIN_CONCLUSION, "TEXT", false, 0, null, 1));
            map36.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            map36.put("update_timestamp", new TableInfo.Column("update_timestamp", "INTEGER", true, 0, null, 1));
            map36.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map36.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo71 = new TableInfo(DBTableConstants.DBPhysiqueMeasureAllTable.TABLE_NAME, map36, new HashSet(0), new HashSet(0));
            TableInfo tableInfo72 = TableInfo.read(sQLiteConnection, DBTableConstants.DBPhysiqueMeasureAllTable.TABLE_NAME);
            if (!tableInfo71.equals(tableInfo72)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBPhysiqueMeasureAll(com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureAll).\n Expected:\n" + tableInfo71 + "\n Found:\n" + tableInfo72);
            }
            HashMap map37 = new HashMap(19);
            map37.put("client_data_id", new TableInfo.Column("client_data_id", "TEXT", false, 0, null, 1));
            map37.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map37.put("device_unique_id", new TableInfo.Column("device_unique_id", "TEXT", true, 2, null, 1));
            map37.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 3, null, 1));
            map37.put("relax_duration", new TableInfo.Column("relax_duration", "INTEGER", true, 0, null, 1));
            map37.put("max_hr", new TableInfo.Column("max_hr", "INTEGER", true, 0, null, 1));
            map37.put("min_hr", new TableInfo.Column("min_hr", "INTEGER", true, 0, null, 1));
            map37.put("stress_value", new TableInfo.Column("stress_value", "INTEGER", true, 0, null, 1));
            map37.put(DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL, new TableInfo.Column(DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL, "INTEGER", false, 0, null, 1));
            map37.put(DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL_STATE, new TableInfo.Column(DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL_STATE, "INTEGER", false, 0, null, 1));
            map37.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            map37.put("sub_type", new TableInfo.Column("sub_type", "INTEGER", true, 0, null, 1));
            map37.put(DBTableConstants.DBRelaxTable.HR_DETAIL, new TableInfo.Column(DBTableConstants.DBRelaxTable.HR_DETAIL, "TEXT", false, 0, null, 1));
            map37.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
            map37.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            map37.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map37.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map37.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map37.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo73 = new TableInfo(DBTableConstants.DBRelaxTable.TABLE_NAME, map37, new HashSet(0), new HashSet(0));
            TableInfo tableInfo74 = TableInfo.read(sQLiteConnection, DBTableConstants.DBRelaxTable.TABLE_NAME);
            if (!tableInfo73.equals(tableInfo74)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBRelax(com.heytap.databaseengineservice.db.table.relax.DBRelax).\n Expected:\n" + tableInfo73 + "\n Found:\n" + tableInfo74);
            }
            HashMap map38 = new HashMap(12);
            map38.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            map38.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 0, null, 1));
            map38.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
            map38.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map38.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            map38.put("total_duration", new TableInfo.Column("total_duration", "INTEGER", true, 0, null, 1));
            map38.put(DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS, new TableInfo.Column(DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS, "INTEGER", true, 0, null, 1));
            map38.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            map38.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            map38.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map38.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map38.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo75 = new TableInfo(DBTableConstants.DBRelaxStatTable.TABLE_NAME, map38, new HashSet(0), new HashSet(0));
            TableInfo tableInfo76 = TableInfo.read(sQLiteConnection, DBTableConstants.DBRelaxStatTable.TABLE_NAME);
            if (!tableInfo75.equals(tableInfo76)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBRelaxStat(com.heytap.databaseengineservice.db.table.relax.DBRelaxStat).\n Expected:\n" + tableInfo75 + "\n Found:\n" + tableInfo76);
            }
            HashMap map39 = new HashMap(30);
            map39.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map39.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map39.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map39.put("first_sleep_time", new TableInfo.Column("first_sleep_time", "INTEGER", true, 0, null, 1));
            map39.put("last_sleep_time", new TableInfo.Column("last_sleep_time", "INTEGER", true, 0, null, 1));
            map39.put("first_spo2_time", new TableInfo.Column("first_spo2_time", "INTEGER", true, 0, null, 1));
            map39.put("last_spo2_time", new TableInfo.Column("last_spo2_time", "INTEGER", true, 0, null, 1));
            map39.put("first_hrv_time", new TableInfo.Column("first_hrv_time", "INTEGER", true, 0, null, 1));
            map39.put("last_hrv_time", new TableInfo.Column("last_hrv_time", "INTEGER", true, 0, null, 1));
            map39.put("first_snore_info_time", new TableInfo.Column("first_snore_info_time", "INTEGER", true, 0, null, 1));
            map39.put("last_snore_info_time", new TableInfo.Column("last_snore_info_time", "INTEGER", true, 0, null, 1));
            map39.put("record_time_interval", new TableInfo.Column("record_time_interval", "TEXT", false, 0, null, 1));
            map39.put("osa_level", new TableInfo.Column("osa_level", "INTEGER", true, 0, null, 1));
            map39.put("snore_result_bean", new TableInfo.Column("snore_result_bean", "TEXT", false, 0, null, 1));
            map39.put("typical_fragment", new TableInfo.Column("typical_fragment", "TEXT", false, 0, null, 1));
            map39.put("typical_fragment_num", new TableInfo.Column("typical_fragment_num", "INTEGER", true, 0, null, 1));
            map39.put("osa_feature", new TableInfo.Column("osa_feature", "TEXT", false, 0, null, 1));
            map39.put("sleep_breath_type", new TableInfo.Column("sleep_breath_type", "INTEGER", true, 0, null, 1));
            map39.put("invalid_spo2_ratio", new TableInfo.Column("invalid_spo2_ratio", "INTEGER", true, 0, null, 1));
            map39.put("snore_ratio", new TableInfo.Column("snore_ratio", "INTEGER", true, 0, null, 1));
            map39.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            map39.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map39.put("modified_timestamp", new TableInfo.Column("modified_timestamp", "INTEGER", true, 0, null, 1));
            map39.put("updated", new TableInfo.Column("updated", "INTEGER", true, 0, null, 1));
            map39.put("version", new TableInfo.Column("version", "INTEGER", true, 3, null, 1));
            map39.put("snore_file_id_list", new TableInfo.Column("snore_file_id_list", "TEXT", false, 0, null, 1));
            map39.put("ahi", new TableInfo.Column("ahi", "REAL", false, 0, null, 1));
            map39.put("from_type", new TableInfo.Column("from_type", "INTEGER", true, 0, null, 1));
            map39.put(DBSnoreOsaSummarize.SILENCED_RATIO, new TableInfo.Column(DBSnoreOsaSummarize.SILENCED_RATIO, "INTEGER", true, 0, null, 1));
            map39.put(DBSnoreOsaSummarize.SILENCED_TIME, new TableInfo.Column(DBSnoreOsaSummarize.SILENCED_TIME, "INTEGER", true, 0, null, 1));
            TableInfo tableInfo77 = new TableInfo("DBOsaResult", map39, new HashSet(0), new HashSet(0));
            TableInfo tableInfo78 = TableInfo.read(sQLiteConnection, "DBOsaResult");
            if (!tableInfo77.equals(tableInfo78)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBOsaResult(com.heytap.databaseengineservice.db.table.snore.DBOsaResult).\n Expected:\n" + tableInfo77 + "\n Found:\n" + tableInfo78);
            }
            HashMap map40 = new HashMap(12);
            map40.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map40.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
            map40.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map40.put("utc_timestamp", new TableInfo.Column("utc_timestamp", "INTEGER", true, 2, null, 1));
            map40.put("mode", new TableInfo.Column("mode", "INTEGER", true, 3, null, 1));
            map40.put("second_db_value", new TableInfo.Column("second_db_value", "REAL", true, 0, null, 1));
            map40.put("snore_db_start_time", new TableInfo.Column("snore_db_start_time", "INTEGER", true, 0, null, 1));
            map40.put("snore_max_db", new TableInfo.Column("snore_max_db", "REAL", true, 0, null, 1));
            map40.put("snore_min_db", new TableInfo.Column("snore_min_db", "REAL", true, 0, null, 1));
            map40.put("snore_mean_db", new TableInfo.Column("snore_mean_db", "REAL", true, 0, null, 1));
            map40.put(DBSnoreOsaSummarize.SNORE_NUM, new TableInfo.Column(DBSnoreOsaSummarize.SNORE_NUM, "INTEGER", true, 0, null, 1));
            map40.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            TableInfo tableInfo79 = new TableInfo("DBSnoreDbBuff", map40, new HashSet(0), new HashSet(0));
            TableInfo tableInfo80 = TableInfo.read(sQLiteConnection, "DBSnoreDbBuff");
            if (!tableInfo79.equals(tableInfo80)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSnoreDbBuff(com.heytap.databaseengineservice.db.table.snore.DBSnoreDbBuff).\n Expected:\n" + tableInfo79 + "\n Found:\n" + tableInfo80);
            }
            HashMap map41 = new HashMap(10);
            map41.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map41.put("date", new TableInfo.Column("date", "INTEGER", true, 2, null, 1));
            map41.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map41.put("snore_db_buff", new TableInfo.Column("snore_db_buff", "TEXT", false, 0, null, 1));
            map41.put("snore_db_buff_len", new TableInfo.Column("snore_db_buff_len", "INTEGER", true, 0, null, 1));
            map41.put("snore_mean_db", new TableInfo.Column("snore_mean_db", "REAL", true, 0, null, 1));
            map41.put("snore_max_db", new TableInfo.Column("snore_max_db", "REAL", true, 0, null, 1));
            map41.put("snore_sum_time", new TableInfo.Column("snore_sum_time", "INTEGER", true, 0, null, 1));
            map41.put("snore_sum_num", new TableInfo.Column("snore_sum_num", "INTEGER", true, 0, null, 1));
            map41.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            TableInfo tableInfo81 = new TableInfo("DBSnoreResult", map41, new HashSet(0), new HashSet(0));
            TableInfo tableInfo82 = TableInfo.read(sQLiteConnection, "DBSnoreResult");
            if (!tableInfo81.equals(tableInfo82)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBSnoreResult(com.heytap.databaseengineservice.db.table.snore.DBSnoreResult).\n Expected:\n" + tableInfo81 + "\n Found:\n" + tableInfo82);
            }
            HashMap map42 = new HashMap(14);
            map42.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map42.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
            map42.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map42.put(DBTableConstants.SnoreFeatureTable.SNORE_START_TIMESTAMP, new TableInfo.Column(DBTableConstants.SnoreFeatureTable.SNORE_START_TIMESTAMP, "INTEGER", true, 3, null, 1));
            map42.put(DBTableConstants.SnoreFeatureTable.SNORE_END_TIMESTAMP, new TableInfo.Column(DBTableConstants.SnoreFeatureTable.SNORE_END_TIMESTAMP, "INTEGER", true, 0, null, 1));
            map42.put("spo2_start_time", new TableInfo.Column("spo2_start_time", "INTEGER", true, 4, null, 1));
            map42.put("spo2_end_time", new TableInfo.Column("spo2_end_time", "INTEGER", true, 0, null, 1));
            map42.put("mode", new TableInfo.Column("mode", "INTEGER", true, 2, null, 1));
            map42.put("weighted", new TableInfo.Column("weighted", "INTEGER", true, 0, null, 1));
            map42.put(DBSnoreOsaSummarize.SNORE_NUM, new TableInfo.Column(DBSnoreOsaSummarize.SNORE_NUM, "INTEGER", true, 0, null, 1));
            map42.put("snore_max_db", new TableInfo.Column("snore_max_db", "REAL", false, 0, null, 1));
            map42.put("snore_min_db", new TableInfo.Column("snore_min_db", "REAL", false, 0, null, 1));
            map42.put("source", new TableInfo.Column("source", "INTEGER", true, 0, null, 1));
            map42.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            TableInfo tableInfo83 = new TableInfo("DBTypicalFragment", map42, new HashSet(0), new HashSet(0));
            TableInfo tableInfo84 = TableInfo.read(sQLiteConnection, "DBTypicalFragment");
            if (!tableInfo83.equals(tableInfo84)) {
                return new RoomOpenDelegate.ValidationResult(false, "DBTypicalFragment(com.heytap.databaseengineservice.db.table.snore.DBTypicalFragment).\n Expected:\n" + tableInfo83 + "\n Found:\n" + tableInfo84);
            }
            HashMap map43 = new HashMap(14);
            map43.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map43.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
            map43.put("timezone", new TableInfo.Column("timezone", "TEXT", false, 0, null, 1));
            map43.put("file_name", new TableInfo.Column("file_name", "TEXT", false, 0, null, 1));
            map43.put("file_path", new TableInfo.Column("file_path", "TEXT", true, 2, null, 1));
            map43.put(DBHealthArchiveFile.CLIENT_FILE_ID, new TableInfo.Column(DBHealthArchiveFile.CLIENT_FILE_ID, "TEXT", false, 0, null, 1));
            map43.put("start_timestamp", new TableInfo.Column("start_timestamp", "INTEGER", true, 3, null, 1));
            map43.put("end_timestamp", new TableInfo.Column("end_timestamp", "INTEGER", true, 4, null, 1));
            map43.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            map43.put("source", new TableInfo.Column("source", "INTEGER", true, 0, null, 1));
            map43.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
            map43.put("extension", new TableInfo.Column("extension", "TEXT", false, 0, null, 1));
            map43.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            map43.put("display", new TableInfo.Column("display", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo85 = new TableInfo("DBSnoreDbFileInfo", map43, new HashSet(0), new HashSet(0));
            TableInfo tableInfo86 = TableInfo.read(sQLiteConnection, "DBSnoreDbFileInfo");
            if (tableInfo85.equals(tableInfo86)) {
                RoomOpenDelegate.ValidationResult validationResultA = a(sQLiteConnection);
                if (!validationResultA.isValid) {
                    return validationResultA;
                }
                RoomOpenDelegate.ValidationResult validationResultB = b(sQLiteConnection);
                return !validationResultB.isValid ? validationResultB : new RoomOpenDelegate.ValidationResult(true, null);
            }
            return new RoomOpenDelegate.ValidationResult(false, "DBSnoreDbFileInfo(com.heytap.databaseengineservice.db.table.snore.DBSnoreDbFileInfo).\n Expected:\n" + tableInfo85 + "\n Found:\n" + tableInfo86);
        }
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public s1j A0() {
        s1j s1jVar;
        if (this.f109r0 != null) {
            return this.f109r0;
        }
        synchronized (this) {
            try {
                if (this.f109r0 == null) {
                    this.f109r0 = new d2j(this);
                }
                s1jVar = this.f109r0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return s1jVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public y3j B0() {
        y3j y3jVar;
        if (this.K0 != null) {
            return this.K0;
        }
        synchronized (this) {
            try {
                if (this.K0 == null) {
                    this.K0 = new h4j(this);
                }
                y3jVar = this.K0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y3jVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ew4 C() {
        ew4 ew4Var;
        if (this.E0 != null) {
            return this.E0;
        }
        synchronized (this) {
            try {
                if (this.E0 == null) {
                    this.E0 = new jw4(this);
                }
                ew4Var = this.E0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ew4Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public x5j C0() {
        x5j x5jVar;
        if (this.l0 != null) {
            return this.l0;
        }
        synchronized (this) {
            try {
                if (this.l0 == null) {
                    this.l0 = new l6j(this);
                }
                x5jVar = this.l0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return x5jVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public bw5 D() {
        bw5 bw5Var;
        if (this.j != null) {
            return this.j;
        }
        synchronized (this) {
            try {
                if (this.j == null) {
                    this.j = new iw5(this);
                }
                bw5Var = this.j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bw5Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public d8j D0() {
        d8j d8jVar;
        if (this.s0 != null) {
            return this.s0;
        }
        synchronized (this) {
            try {
                if (this.s0 == null) {
                    this.s0 = new h8j(this);
                }
                d8jVar = this.s0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return d8jVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public pe6 E() {
        pe6 pe6Var;
        if (this.f0 != null) {
            return this.f0;
        }
        synchronized (this) {
            try {
                if (this.f0 == null) {
                    this.f0 = new xe6(this);
                }
                pe6Var = this.f0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pe6Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public l8j E0() {
        l8j l8jVar;
        if (this.I0 != null) {
            return this.I0;
        }
        synchronized (this) {
            try {
                if (this.I0 == null) {
                    this.I0 = new t8j(this);
                }
                l8jVar = this.I0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return l8jVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ye6 F() {
        ye6 ye6Var;
        if (this.n0 != null) {
            return this.n0;
        }
        synchronized (this) {
            try {
                if (this.n0 == null) {
                    this.n0 = new hf6(this);
                }
                ye6Var = this.n0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ye6Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public gej F0() {
        gej gejVar;
        if (this.v != null) {
            return this.v;
        }
        synchronized (this) {
            try {
                if (this.v == null) {
                    this.v = new yej(this);
                }
                gejVar = this.v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gejVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public yn6 G() {
        yn6 yn6Var;
        if (this.A != null) {
            return this.A;
        }
        synchronized (this) {
            try {
                if (this.A == null) {
                    this.A = new no6(this);
                }
                yn6Var = this.A;
            } catch (Throwable th) {
                throw th;
            }
        }
        return yn6Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ajj G0() {
        ajj ajjVar;
        if (this.S != null) {
            return this.S;
        }
        synchronized (this) {
            try {
                if (this.S == null) {
                    this.S = new hjj(this);
                }
                ajjVar = this.S;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ajjVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public p37 H() {
        p37 p37Var;
        if (this.R0 != null) {
            return this.R0;
        }
        synchronized (this) {
            try {
                if (this.R0 == null) {
                    this.R0 = new a47(this);
                }
                p37Var = this.R0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p37Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ljj H0() {
        ljj ljjVar;
        if (this.V != null) {
            return this.V;
        }
        synchronized (this) {
            try {
                if (this.V == null) {
                    this.V = new yjj(this);
                }
                ljjVar = this.V;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ljjVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public n57 I() {
        n57 n57Var;
        if (this.Q0 != null) {
            return this.Q0;
        }
        synchronized (this) {
            try {
                if (this.Q0 == null) {
                    this.Q0 = new y57(this);
                }
                n57Var = this.Q0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n57Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ikj I0() {
        ikj ikjVar;
        if (this.i0 != null) {
            return this.i0;
        }
        synchronized (this) {
            try {
                if (this.i0 == null) {
                    this.i0 = new skj(this);
                }
                ikjVar = this.i0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ikjVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public xe7 J() {
        xe7 xe7Var;
        if (this.I != null) {
            return this.I;
        }
        synchronized (this) {
            try {
                if (this.I == null) {
                    this.I = new df7(this);
                }
                xe7Var = this.I;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xe7Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public plj J0() {
        plj pljVar;
        if (this.j0 != null) {
            return this.j0;
        }
        synchronized (this) {
            try {
                if (this.j0 == null) {
                    this.j0 = new ylj(this);
                }
                pljVar = this.j0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pljVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public au7 K() {
        au7 au7Var;
        if (this.z != null) {
            return this.z;
        }
        synchronized (this) {
            try {
                if (this.z == null) {
                    this.z = new iu7(this);
                }
                au7Var = this.z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return au7Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ooj K0() {
        ooj oojVar;
        if (this.F0 != null) {
            return this.F0;
        }
        synchronized (this) {
            try {
                if (this.F0 == null) {
                    this.F0 = new woj(this);
                }
                oojVar = this.F0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oojVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public nu7 L() {
        nu7 nu7Var;
        if (this.y != null) {
            return this.y;
        }
        synchronized (this) {
            try {
                if (this.y == null) {
                    this.y = new vu7(this);
                }
                nu7Var = this.y;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nu7Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public zoj L0() {
        zoj zojVar;
        if (this.G0 != null) {
            return this.G0;
        }
        synchronized (this) {
            try {
                if (this.G0 == null) {
                    this.G0 = new hpj(this);
                }
                zojVar = this.G0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zojVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public rpj M0() {
        rpj rpjVar;
        if (this.T != null) {
            return this.T;
        }
        synchronized (this) {
            try {
                if (this.T == null) {
                    this.T = new xpj(this);
                }
                rpjVar = this.T;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rpjVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public guj N0() {
        guj gujVar;
        if (this.F != null) {
            return this.F;
        }
        synchronized (this) {
            try {
                if (this.F == null) {
                    this.F = new muj(this);
                }
                gujVar = this.F;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gujVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public wr8 O() {
        wr8 wr8Var;
        if (this.S0 != null) {
            return this.S0;
        }
        synchronized (this) {
            try {
                if (this.S0 == null) {
                    this.S0 = new bs8(this);
                }
                wr8Var = this.S0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wr8Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public mxj O0() {
        mxj mxjVar;
        if (this.m0 != null) {
            return this.m0;
        }
        synchronized (this) {
            try {
                if (this.m0 == null) {
                    this.m0 = new xxj(this);
                }
                mxjVar = this.m0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mxjVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public fs8 P() {
        fs8 fs8Var;
        if (this.T0 != null) {
            return this.T0;
        }
        synchronized (this) {
            try {
                if (this.T0 == null) {
                    this.T0 = new ms8(this);
                }
                fs8Var = this.T0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fs8Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public u5k P0() {
        u5k u5kVar;
        if (this.k != null) {
            return this.k;
        }
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new n6k(this);
                }
                u5kVar = this.k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return u5kVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public xv8 Q() {
        xv8 xv8Var;
        if (this.X0 != null) {
            return this.X0;
        }
        synchronized (this) {
            try {
                if (this.X0 == null) {
                    this.X0 = new cw8(this);
                }
                xv8Var = this.X0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xv8Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public y6k Q0() {
        y6k y6kVar;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    this.l = new y7k(this);
                }
                y6kVar = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y6kVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public vw8 R() {
        vw8 vw8Var;
        if (this.U0 != null) {
            return this.U0;
        }
        synchronized (this) {
            try {
                if (this.U0 == null) {
                    this.U0 = new bx8(this);
                }
                vw8Var = this.U0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vw8Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public pek R0() {
        pek pekVar;
        if (this.D0 != null) {
            return this.D0;
        }
        synchronized (this) {
            try {
                if (this.D0 == null) {
                    this.D0 = new yek(this);
                }
                pekVar = this.D0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pekVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ex8 S() {
        ex8 ex8Var;
        if (this.W0 != null) {
            return this.W0;
        }
        synchronized (this) {
            try {
                if (this.W0 == null) {
                    this.W0 = new jx8(this);
                }
                ex8Var = this.W0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ex8Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public dhd S0() {
        dhd dhdVar;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = new cid(this);
                }
                dhdVar = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dhdVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public lx8 T() {
        lx8 lx8Var;
        if (this.V0 != null) {
            return this.V0;
        }
        synchronized (this) {
            try {
                if (this.V0 == null) {
                    this.V0 = new sx8(this);
                }
                lx8Var = this.V0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lx8Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public chl T0() {
        chl chlVar;
        if (this.d1 != null) {
            return this.d1;
        }
        synchronized (this) {
            try {
                if (this.d1 == null) {
                    this.d1 = new qhl(this);
                }
                chlVar = this.d1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return chlVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public my8 U() {
        my8 my8Var;
        if (this.E != null) {
            return this.E;
        }
        synchronized (this) {
            try {
                if (this.E == null) {
                    this.E = new xy8(this);
                }
                my8Var = this.E;
            } catch (Throwable th) {
                throw th;
            }
        }
        return my8Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public lil U0() {
        lil lilVar;
        if (this.G != null) {
            return this.G;
        }
        synchronized (this) {
            try {
                if (this.G == null) {
                    this.G = new yil(this);
                }
                lilVar = this.G;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lilVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public fz8 V() {
        fz8 fz8Var;
        if (this.Y0 != null) {
            return this.Y0;
        }
        synchronized (this) {
            try {
                if (this.Y0 == null) {
                    this.Y0 = new kz8(this);
                }
                fz8Var = this.Y0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fz8Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public fol V0() {
        fol folVar;
        if (this.H != null) {
            return this.H;
        }
        synchronized (this) {
            try {
                if (this.H == null) {
                    this.H = new vol(this);
                }
                folVar = this.H;
            } catch (Throwable th) {
                throw th;
            }
        }
        return folVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public p09 W() {
        p09 p09Var;
        if (this.c0 != null) {
            return this.c0;
        }
        synchronized (this) {
            try {
                if (this.c0 == null) {
                    this.c0 = new z09(this);
                }
                p09Var = this.c0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p09Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public wul W0() {
        wul wulVar;
        if (this.Z0 != null) {
            return this.Z0;
        }
        synchronized (this) {
            try {
                if (this.Z0 == null) {
                    this.Z0 = new gvl(this);
                }
                wulVar = this.Z0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wulVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public b19 X() {
        b19 b19Var;
        if (this.d0 != null) {
            return this.d0;
        }
        synchronized (this) {
            try {
                if (this.d0 == null) {
                    this.d0 = new l19(this);
                }
                b19Var = this.d0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b19Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public uvl X0() {
        uvl uvlVar;
        if (this.a1 != null) {
            return this.a1;
        }
        synchronized (this) {
            try {
                if (this.a1 == null) {
                    this.a1 = new gwl(this);
                }
                uvlVar = this.a1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return uvlVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public y39 Y() {
        y39 y39Var;
        if (this.w != null) {
            return this.w;
        }
        synchronized (this) {
            try {
                if (this.w == null) {
                    this.w = new o49(this);
                }
                y39Var = this.w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y39Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public v9n Y0() {
        v9n v9nVar;
        if (this.Q != null) {
            return this.Q;
        }
        synchronized (this) {
            try {
                if (this.Q == null) {
                    this.Q = new dan(this);
                }
                v9nVar = this.Q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v9nVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public o89 Z() {
        o89 o89Var;
        if (this.x != null) {
            return this.x;
        }
        synchronized (this) {
            try {
                if (this.x == null) {
                    this.x = new h99(this);
                }
                o89Var = this.x;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o89Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public gan Z0() {
        gan ganVar;
        if (this.c1 != null) {
            return this.c1;
        }
        synchronized (this) {
            try {
                if (this.c1 == null) {
                    this.c1 = new man(this);
                }
                ganVar = this.c1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ganVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ga9 a0() {
        ga9 ga9Var;
        if (this.M0 != null) {
            return this.M0;
        }
        synchronized (this) {
            try {
                if (this.M0 == null) {
                    this.M0 = new ka9(this);
                }
                ga9Var = this.M0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ga9Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public dqn a1() {
        dqn dqnVar;
        if (this.e0 != null) {
            return this.e0;
        }
        synchronized (this) {
            try {
                if (this.e0 == null) {
                    this.e0 = new oqn(this);
                }
                dqnVar = this.e0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dqnVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ma9 b0() {
        ma9 ma9Var;
        if (this.L != null) {
            return this.L;
        }
        synchronized (this) {
            try {
                if (this.L == null) {
                    this.L = new za9(this);
                }
                ma9Var = this.L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ma9Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public gid b1() {
        gid gidVar;
        if (this.s != null) {
            return this.s;
        }
        synchronized (this) {
            try {
                if (this.s == null) {
                    this.s = new vid(this);
                }
                gidVar = this.s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gidVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public oi9 c0() {
        oi9 oi9Var;
        if (this.W != null) {
            return this.W;
        }
        synchronized (this) {
            try {
                if (this.W == null) {
                    this.W = new aj9(this);
                }
                oi9Var = this.W;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oi9Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public prn c1() {
        prn prnVar;
        if (this.t != null) {
            return this.t;
        }
        synchronized (this) {
            try {
                if (this.t == null) {
                    this.t = new urn(this);
                }
                prnVar = this.t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return prnVar;
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "DBDeviceInfo", "DBSportDataDetail", DBSportDataStat.TABLE_NAME, DBOneTimeSport.TABLE_NAME, "DBUserInfo", "DBAccountInfo", "DBUserGoalInfo", "DBUserPreference", DBTableConstants.UserBoundDeviceTable.TABLE_NAME, DBOneTimeSportStat.TABLE_NAME, DBTrackTemp.TABLE_NAME, DBTableConstants.DBHeartRateTable.TABLE_NAME, DBTableConstants.DBHeartRateDataStatTable.TABLE_NAME, DBTableConstants.DBSleepTable.TABLE_NAME, DBTableConstants.DBSleepDataStatTable.TABLE_NAME, DBTableConstants.DBFitPlanTable.TABLE_NAME, DBTableConstants.DBFitCourseTable.TABLE_NAME, DBTableConstants.ECGRecordTable.TABLE_NAME, DBTableConstants.PhysicalFitnessTable.TABLE_NAME, DBTableConstants.DBBloodOxygenSaturationTable.TABLE_NAME, DBTableConstants.DBBloodOxygenSaturationDataStatTable.TABLE_NAME, DBTableConstants.DBHealthOriginDataTable.TABLE_NAME, DBTableConstants.DBSpaceInfoTable.TABLE_NAME, DBTableConstants.DBStressTable.TABLE_NAME, DBTableConstants.DBStressDataStatTable.TABLE_NAME, DBTableConstants.DBFamilyMemberInfoTable.TABLE_NAME, DBTableConstants.DBWeightBodyFatTable.TABLE_NAME, DBWeightGoal.TABLE_NAME, DBTableConstants.DBHeartRateWarningTable.TABLE_NAME, DBTableConstants.DBThirdPartFitCourseTable.TABLE_NAME, DBTableConstants.BloodPressure.DETAIL_TABLE_NAME, DBTableConstants.BloodPressure.STAT_TABLE_NAME, DBTableConstants.DBHearingHealthTable.TABLE_NAME, DBTableConstants.DBHearingHealthStatTable.TABLE_NAME, DBTableConstants.DBPhysiqueMeasureDetailTable.TABLE_NAME, DBTableConstants.DBPhysiqueMeasureAllTable.TABLE_NAME, DBTableConstants.DBRelaxTable.TABLE_NAME, DBTableConstants.DBRelaxStatTable.TABLE_NAME, "DBOsaResult", "DBSnoreDbBuff", "DBSnoreResult", "DBTypicalFragment", "DBSnoreDbFileInfo", DBTableConstants.DBHrvTable.TABLE_NAME, DBTableConstants.AtrialFibril.DETAIL_TABLE_NAME, DBTableConstants.AtrialFibril.WARN_TABLE_NAME, DBTableConstants.TumbleRecord.TABLE_NAME, DBTableConstants.UserVirtualAccount.TABLE_NAME, "DBTrackMetadata", DBTableConstants.DisturbSleep.TABLE_NAME, DBTableConstants.RecoveryHeartRate.TABLE_NAME, DBTableConstants.SensorOsaTable.TABLE_NAME, DBTableConstants.SnoreEnvNoiseTable.TABLE_NAME, DBTableConstants.SnoreFeatureTable.TABLE_NAME, DBTableConstants.BreathRateTable.TABLE_NAME, DBTableConstants.SleepIndexTable.TABLE_NAME, DBTableConstants.Spo2WarningTable.TABLE_NAME, DBTableConstants.DisturbSleep.STAT_TABLE_NAME, DBAssessmentRecord.TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_MAIN_TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_FRG_TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_PIECE_TABLE_NAME, DBCervicalSpineAction.TABLE_NAME, DBCervicalSpine.TABLE_NAME, DBBloodSugar.TABLE_NAME, DBBloodSugarStat.TABLE_NAME, DBBloodSugarWarning.TABLE_NAME, DBMenstrualCycle.TABLE_NAME, DBMenstrualCycleSymptom.TABLE_NAME, DBOvulation.TABLE_NAME, DBWristTemperature.TABLE_NAME, DBWristTemperatureStat.TABLE_NAME, DBSportMetadata.TABLE_NAME, DataCollection.TABLE_NAME, DBSnoreOsaModel.TABLE_NAME, DBSnoreOsaSummarize.TABLE_NAME, DBSedentary.TABLE_NAME, DBSleepRRInterval.TABLE_NAME, DBSleepAdvice.TABLE_NAME, DBSleepHeartRateStat.TABLE_NAME, DBBreathRateStat.TABLE_NAME, HeartRateWarningBehavior.TABLE_NAME, DBPhysicalMentalStatus.TABLE_NAME, DBPhysicalMentalStat.TABLE_NAME, DBPhysicalMentalAchievement.TABLE_NAME, DBHealthArchiveFile.TABLE_NAME, "DBHealthArchiveRecord", DBIndicatorStat.TABLE_NAME, "DBHealthIndicatorStat", DBHealthIndicatorFocus.TABLE_NAME, DBHealthDiseaseRisk.TABLE_NAME, DBHealthReviewPlan.TABLE_NAME, DBExerciseLoad.TABLE_NAME, DBExerciseIntensity.TABLE_NAME, DBSunshineDetail.TABLE_NAME, DBSunshineStat.TABLE_NAME, DBVitamin.TABLE_NAME, DBThirdSportImportRecord.TABLE_NAME, DBStrengthTrainingAction.TABLE_NAME, DBMetricData.TABLE_NAME);
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "DBDeviceInfo", "DBSportDataDetail", DBSportDataStat.TABLE_NAME, DBOneTimeSport.TABLE_NAME, "DBUserInfo", "DBAccountInfo", "DBUserGoalInfo", "DBUserPreference", DBTableConstants.UserBoundDeviceTable.TABLE_NAME, DBOneTimeSportStat.TABLE_NAME, DBTrackTemp.TABLE_NAME, DBTableConstants.DBHeartRateTable.TABLE_NAME, DBTableConstants.DBHeartRateDataStatTable.TABLE_NAME, DBTableConstants.DBSleepTable.TABLE_NAME, DBTableConstants.DBSleepDataStatTable.TABLE_NAME, DBTableConstants.DBFitPlanTable.TABLE_NAME, DBTableConstants.DBFitCourseTable.TABLE_NAME, DBTableConstants.ECGRecordTable.TABLE_NAME, DBTableConstants.PhysicalFitnessTable.TABLE_NAME, DBTableConstants.DBBloodOxygenSaturationTable.TABLE_NAME, DBTableConstants.DBBloodOxygenSaturationDataStatTable.TABLE_NAME, DBTableConstants.DBHealthOriginDataTable.TABLE_NAME, DBTableConstants.DBSpaceInfoTable.TABLE_NAME, DBTableConstants.DBStressTable.TABLE_NAME, DBTableConstants.DBStressDataStatTable.TABLE_NAME, DBTableConstants.DBFamilyMemberInfoTable.TABLE_NAME, DBTableConstants.DBWeightBodyFatTable.TABLE_NAME, DBWeightGoal.TABLE_NAME, DBTableConstants.DBHeartRateWarningTable.TABLE_NAME, DBTableConstants.DBThirdPartFitCourseTable.TABLE_NAME, DBTableConstants.BloodPressure.DETAIL_TABLE_NAME, DBTableConstants.BloodPressure.STAT_TABLE_NAME, DBTableConstants.DBHearingHealthTable.TABLE_NAME, DBTableConstants.DBHearingHealthStatTable.TABLE_NAME, DBTableConstants.DBPhysiqueMeasureDetailTable.TABLE_NAME, DBTableConstants.DBPhysiqueMeasureAllTable.TABLE_NAME, DBTableConstants.DBRelaxTable.TABLE_NAME, DBTableConstants.DBRelaxStatTable.TABLE_NAME, "DBOsaResult", "DBSnoreDbBuff", "DBSnoreResult", "DBTypicalFragment", "DBSnoreDbFileInfo", DBTableConstants.DBHrvTable.TABLE_NAME, DBTableConstants.AtrialFibril.DETAIL_TABLE_NAME, DBTableConstants.AtrialFibril.WARN_TABLE_NAME, DBTableConstants.TumbleRecord.TABLE_NAME, DBTableConstants.UserVirtualAccount.TABLE_NAME, "DBTrackMetadata", DBTableConstants.DisturbSleep.TABLE_NAME, DBTableConstants.RecoveryHeartRate.TABLE_NAME, DBTableConstants.SensorOsaTable.TABLE_NAME, DBTableConstants.SnoreEnvNoiseTable.TABLE_NAME, DBTableConstants.SnoreFeatureTable.TABLE_NAME, DBTableConstants.BreathRateTable.TABLE_NAME, DBTableConstants.SleepIndexTable.TABLE_NAME, DBTableConstants.Spo2WarningTable.TABLE_NAME, DBTableConstants.DisturbSleep.STAT_TABLE_NAME, DBAssessmentRecord.TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_MAIN_TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_FRG_TABLE_NAME, DBTableConstants.DBSleepDataStatTable.DAY_PIECE_TABLE_NAME, DBCervicalSpineAction.TABLE_NAME, DBCervicalSpine.TABLE_NAME, DBBloodSugar.TABLE_NAME, DBBloodSugarStat.TABLE_NAME, DBBloodSugarWarning.TABLE_NAME, DBMenstrualCycle.TABLE_NAME, DBMenstrualCycleSymptom.TABLE_NAME, DBOvulation.TABLE_NAME, DBWristTemperature.TABLE_NAME, DBWristTemperatureStat.TABLE_NAME, DBSportMetadata.TABLE_NAME, DataCollection.TABLE_NAME, DBSnoreOsaModel.TABLE_NAME, DBSnoreOsaSummarize.TABLE_NAME, DBSedentary.TABLE_NAME, DBSleepRRInterval.TABLE_NAME, DBSleepAdvice.TABLE_NAME, DBSleepHeartRateStat.TABLE_NAME, DBBreathRateStat.TABLE_NAME, HeartRateWarningBehavior.TABLE_NAME, DBPhysicalMentalStatus.TABLE_NAME, DBPhysicalMentalStat.TABLE_NAME, DBPhysicalMentalAchievement.TABLE_NAME, DBHealthArchiveFile.TABLE_NAME, "DBHealthArchiveRecord", DBIndicatorStat.TABLE_NAME, "DBHealthIndicatorStat", DBHealthIndicatorFocus.TABLE_NAME, DBHealthDiseaseRisk.TABLE_NAME, DBHealthReviewPlan.TABLE_NAME, DBExerciseLoad.TABLE_NAME, DBExerciseIntensity.TABLE_NAME, DBSunshineDetail.TABLE_NAME, DBSunshineStat.TABLE_NAME, DBVitamin.TABLE_NAME, DBThirdSportImportRecord.TABLE_NAME, DBStrengthTrainingAction.TABLE_NAME, DBMetricData.TABLE_NAME);
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public lwn d1() {
        lwn lwnVar;
        if (this.Z != null) {
            return this.Z;
        }
        synchronized (this) {
            try {
                if (this.Z == null) {
                    this.Z = new rwn(this);
                }
                lwnVar = this.Z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lwnVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public bxn e1() {
        bxn bxnVar;
        if (this.U != null) {
            return this.U;
        }
        synchronized (this) {
            try {
                if (this.U == null) {
                    this.U = new gxn(this);
                }
                bxnVar = this.U;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bxnVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public gvb f0() {
        gvb gvbVar;
        if (this.y0 != null) {
            return this.y0;
        }
        synchronized (this) {
            try {
                if (this.y0 == null) {
                    this.y0 = new vvb(this);
                }
                gvbVar = this.y0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gvbVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public u5o f1() {
        u5o u5oVar;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    this.r = new y5o(this);
                }
                u5oVar = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return u5oVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public fxb g0() {
        fxb fxbVar;
        if (this.z0 != null) {
            return this.z0;
        }
        synchronized (this) {
            try {
                if (this.z0 == null) {
                    this.z0 = new sxb(this);
                }
                fxbVar = this.z0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fxbVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public g6o g1() {
        g6o g6oVar;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    this.p = new o6o(this);
                }
                g6oVar = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return g6oVar;
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public List<Migration> getAutoMigrations(@NonNull Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(bw5.class, iw5.e());
        map.put(u5k.class, n6k.M());
        map.put(y6k.class, y7k.Z());
        map.put(dhd.class, cid.X());
        map.put(u6o.class, y6o.f());
        map.put(em.class, km.i());
        map.put(g6o.class, o6o.n());
        map.put(s7o.class, z7o.m());
        map.put(u5o.class, y5o.f());
        map.put(gid.class, vid.D());
        map.put(prn.class, urn.g());
        map.put(twi.class, kxi.G());
        map.put(gej.class, yej.H());
        map.put(y39.class, o49.G());
        map.put(o89.class, h99.L());
        map.put(nu7.class, vu7.o());
        map.put(au7.class, iu7.o());
        map.put(yn6.class, no6.C());
        map.put(yje.class, gke.p());
        map.put(vr1.class, ks1.D());
        map.put(os1.class, et1.F());
        map.put(my8.class, xy8.u());
        map.put(guj.class, muj.j());
        map.put(lil.class, yil.A());
        map.put(fol.class, vol.F());
        map.put(xe7.class, df7.j());
        map.put(dhp.class, whp.L());
        map.put(xhp.class, iip.u());
        map.put(ma9.class, za9.y());
        map.put(wme.class, fne.p());
        map.put(ine.class, qne.n());
        map.put(fsg.class, qsg.v());
        map.put(ytg.class, iug.t());
        map.put(v9n.class, dan.o());
        map.put(aqd.class, sqd.J());
        map.put(ajj.class, hjj.l());
        map.put(rpj.class, xpj.k());
        map.put(bxn.class, gxn.h());
        map.put(ljj.class, yjj.y());
        map.put(oi9.class, aj9.w());
        map.put(bq0.class, jq0.o());
        map.put(pq0.class, xq0.o());
        map.put(lwn.class, rwn.k());
        map.put(st1.class, fu1.A());
        map.put(ju1.class, vu1.x());
        map.put(p09.class, z09.u());
        map.put(b19.class, l19.t());
        map.put(t8o.class, u8o.a());
        map.put(dqn.class, oqn.v());
        map.put(pe6.class, xe6.p());
        map.put(jng.class, ong.i());
        map.put(a1i.class, m1i.w());
        map.put(ikj.class, skj.s());
        map.put(plj.class, ylj.q());
        map.put(r02.class, d12.x());
        map.put(x5j.class, l6j.B());
        map.put(mxj.class, xxj.u());
        map.put(ye6.class, hf6.r());
        map.put(yn0.class, ho0.q());
        map.put(j0j.class, n0j.g());
        map.put(c1j.class, g1j.g());
        map.put(s1j.class, d2j.t());
        map.put(d8j.class, h8j.f());
        map.put(y13.class, g23.o());
        map.put(o23.class, y23.t());
        map.put(av1.class, nv1.y());
        map.put(pv1.class, ew1.D());
        map.put(jw1.class, sw1.q());
        map.put(gvb.class, vvb.C());
        map.put(fxb.class, sxb.y());
        map.put(a0e.class, l0e.u());
        map.put(swp.class, cxp.s());
        map.put(wyp.class, ozp.J());
        map.put(pek.class, yek.s());
        map.put(ew4.class, jw4.i());
        map.put(ooj.class, woj.o());
        map.put(zoj.class, hpj.o());
        map.put(evh.class, lvh.m());
        map.put(l8j.class, t8j.o());
        map.put(dri.class, mri.q());
        map.put(y3j.class, h4j.r());
        map.put(h12.class, m12.i());
        map.put(ga9.class, ka9.f());
        map.put(wke.class, gle.s());
        map.put(yle.class, lme.z());
        map.put(ike.class, tke.v());
        map.put(n57.class, y57.v());
        map.put(p37.class, a47.u());
        map.put(wr8.class, bs8.o());
        map.put(fs8.class, ms8.u());
        map.put(vw8.class, bx8.l());
        map.put(lx8.class, sx8.o());
        map.put(ex8.class, jx8.i());
        map.put(xv8.class, cw8.i());
        map.put(fz8.class, kz8.j());
        map.put(wul.class, gvl.t());
        map.put(uvl.class, gwl.x());
        map.put(cno.class, kno.o());
        map.put(gan.class, man.k());
        map.put(chl.class, qhl.B());
        map.put(d8c.class, l8c.p());
        return map;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public d8c h0() {
        d8c d8cVar;
        if (this.e1 != null) {
            return this.e1;
        }
        synchronized (this) {
            try {
                if (this.e1 == null) {
                    this.e1 = new l8c(this);
                }
                d8cVar = this.e1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return d8cVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public u6o h1() {
        u6o u6oVar;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new y6o(this);
                }
                u6oVar = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return u6oVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public aqd i0() {
        aqd aqdVar;
        if (this.R != null) {
            return this.R;
        }
        synchronized (this) {
            try {
                if (this.R == null) {
                    this.R = new sqd(this);
                }
                aqdVar = this.R;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aqdVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public s7o i1() {
        s7o s7oVar;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new z7o(this);
                }
                s7oVar = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return s7oVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public em j() {
        em emVar;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            try {
                if (this.o == null) {
                    this.o = new km(this);
                }
                emVar = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return emVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public a0e j0() {
        a0e a0eVar;
        if (this.A0 != null) {
            return this.A0;
        }
        synchronized (this) {
            try {
                if (this.A0 == null) {
                    this.A0 = new l0e(this);
                }
                a0eVar = this.A0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a0eVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public cno j1() {
        cno cnoVar;
        if (this.b1 != null) {
            return this.b1;
        }
        synchronized (this) {
            try {
                if (this.b1 == null) {
                    this.b1 = new kno(this);
                }
                cnoVar = this.b1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cnoVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public yn0 k() {
        yn0 yn0Var;
        if (this.o0 != null) {
            return this.o0;
        }
        synchronized (this) {
            try {
                if (this.o0 == null) {
                    this.o0 = new ho0(this);
                }
                yn0Var = this.o0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return yn0Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public yje k0() {
        yje yjeVar;
        if (this.B != null) {
            return this.B;
        }
        synchronized (this) {
            try {
                if (this.B == null) {
                    this.B = new gke(this);
                }
                yjeVar = this.B;
            } catch (Throwable th) {
                throw th;
            }
        }
        return yjeVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public dhp k1() {
        dhp dhpVar;
        if (this.J != null) {
            return this.J;
        }
        synchronized (this) {
            try {
                if (this.J == null) {
                    this.J = new whp(this);
                }
                dhpVar = this.J;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dhpVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public bq0 l() {
        bq0 bq0Var;
        if (this.X != null) {
            return this.X;
        }
        synchronized (this) {
            try {
                if (this.X == null) {
                    this.X = new jq0(this);
                }
                bq0Var = this.X;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bq0Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ike l0() {
        ike ikeVar;
        if (this.P0 != null) {
            return this.P0;
        }
        synchronized (this) {
            try {
                if (this.P0 == null) {
                    this.P0 = new tke(this);
                }
                ikeVar = this.P0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ikeVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public xhp l1() {
        xhp xhpVar;
        if (this.K != null) {
            return this.K;
        }
        synchronized (this) {
            try {
                if (this.K == null) {
                    this.K = new iip(this);
                }
                xhpVar = this.K;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xhpVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public pq0 m() {
        pq0 pq0Var;
        if (this.Y != null) {
            return this.Y;
        }
        synchronized (this) {
            try {
                if (this.Y == null) {
                    this.Y = new xq0(this);
                }
                pq0Var = this.Y;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pq0Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public wke m0() {
        wke wkeVar;
        if (this.N0 != null) {
            return this.N0;
        }
        synchronized (this) {
            try {
                if (this.N0 == null) {
                    this.N0 = new gle(this);
                }
                wkeVar = this.N0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wkeVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public swp m1() {
        swp swpVar;
        if (this.B0 != null) {
            return this.B0;
        }
        synchronized (this) {
            try {
                if (this.B0 == null) {
                    this.B0 = new cxp(this);
                }
                swpVar = this.B0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return swpVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public vr1 n() {
        vr1 vr1Var;
        if (this.C != null) {
            return this.C;
        }
        synchronized (this) {
            try {
                if (this.C == null) {
                    this.C = new ks1(this);
                }
                vr1Var = this.C;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vr1Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public yle n0() {
        yle yleVar;
        if (this.O0 != null) {
            return this.O0;
        }
        synchronized (this) {
            try {
                if (this.O0 == null) {
                    this.O0 = new lme(this);
                }
                yleVar = this.O0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return yleVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public wyp n1() {
        wyp wypVar;
        if (this.C0 != null) {
            return this.C0;
        }
        synchronized (this) {
            try {
                if (this.C0 == null) {
                    this.C0 = new ozp(this);
                }
                wypVar = this.C0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wypVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public os1 o() {
        os1 os1Var;
        if (this.D != null) {
            return this.D;
        }
        synchronized (this) {
            try {
                if (this.D == null) {
                    this.D = new et1(this);
                }
                os1Var = this.D;
            } catch (Throwable th) {
                throw th;
            }
        }
        return os1Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public wme o0() {
        wme wmeVar;
        if (this.M != null) {
            return this.M;
        }
        synchronized (this) {
            try {
                if (this.M == null) {
                    this.M = new fne(this);
                }
                wmeVar = this.M;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wmeVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public st1 p() {
        st1 st1Var;
        if (this.a0 != null) {
            return this.a0;
        }
        synchronized (this) {
            try {
                if (this.a0 == null) {
                    this.a0 = new fu1(this);
                }
                st1Var = this.a0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return st1Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ine p0() {
        ine ineVar;
        if (this.N != null) {
            return this.N;
        }
        synchronized (this) {
            try {
                if (this.N == null) {
                    this.N = new qne(this);
                }
                ineVar = this.N;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ineVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ju1 q() {
        ju1 ju1Var;
        if (this.b0 != null) {
            return this.b0;
        }
        synchronized (this) {
            try {
                if (this.b0 == null) {
                    this.b0 = new vu1(this);
                }
                ju1Var = this.b0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ju1Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public av1 r() {
        av1 av1Var;
        if (this.v0 != null) {
            return this.v0;
        }
        synchronized (this) {
            try {
                if (this.v0 == null) {
                    this.v0 = new nv1(this);
                }
                av1Var = this.v0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return av1Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public jng r0() {
        jng jngVar;
        if (this.g0 != null) {
            return this.g0;
        }
        synchronized (this) {
            try {
                if (this.g0 == null) {
                    this.g0 = new ong(this);
                }
                jngVar = this.g0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jngVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public pv1 s() {
        pv1 pv1Var;
        if (this.w0 != null) {
            return this.w0;
        }
        synchronized (this) {
            try {
                if (this.w0 == null) {
                    this.w0 = new ew1(this);
                }
                pv1Var = this.w0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pv1Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public fsg s0() {
        fsg fsgVar;
        if (this.O != null) {
            return this.O;
        }
        synchronized (this) {
            try {
                if (this.O == null) {
                    this.O = new qsg(this);
                }
                fsgVar = this.O;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fsgVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public jw1 t() {
        jw1 jw1Var;
        if (this.x0 != null) {
            return this.x0;
        }
        synchronized (this) {
            try {
                if (this.x0 == null) {
                    this.x0 = new sw1(this);
                }
                jw1Var = this.x0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jw1Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public ytg t0() {
        ytg ytgVar;
        if (this.P != null) {
            return this.P;
        }
        synchronized (this) {
            try {
                if (this.P == null) {
                    this.P = new iug(this);
                }
                ytgVar = this.P;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ytgVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public r02 u() {
        r02 r02Var;
        if (this.k0 != null) {
            return this.k0;
        }
        synchronized (this) {
            try {
                if (this.k0 == null) {
                    this.k0 = new d12(this);
                }
                r02Var = this.k0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return r02Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public evh u0() {
        evh evhVar;
        if (this.H0 != null) {
            return this.H0;
        }
        synchronized (this) {
            try {
                if (this.H0 == null) {
                    this.H0 = new lvh(this);
                }
                evhVar = this.H0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return evhVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public h12 v() {
        h12 h12Var;
        if (this.L0 != null) {
            return this.L0;
        }
        synchronized (this) {
            try {
                if (this.L0 == null) {
                    this.L0 = new m12(this);
                }
                h12Var = this.L0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return h12Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public a1i v0() {
        a1i a1iVar;
        if (this.h0 != null) {
            return this.h0;
        }
        synchronized (this) {
            try {
                if (this.h0 == null) {
                    this.h0 = new m1i(this);
                }
                a1iVar = this.h0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a1iVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public dri w0() {
        dri driVar;
        if (this.J0 != null) {
            return this.J0;
        }
        synchronized (this) {
            try {
                if (this.J0 == null) {
                    this.J0 = new mri(this);
                }
                driVar = this.J0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return driVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public twi x0() {
        twi twiVar;
        if (this.u != null) {
            return this.u;
        }
        synchronized (this) {
            try {
                if (this.u == null) {
                    this.u = new kxi(this);
                }
                twiVar = this.u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return twiVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public y13 y() {
        y13 y13Var;
        if (this.t0 != null) {
            return this.t0;
        }
        synchronized (this) {
            try {
                if (this.t0 == null) {
                    this.t0 = new g23(this);
                }
                y13Var = this.t0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y13Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public j0j y0() {
        j0j j0jVar;
        if (this.p0 != null) {
            return this.p0;
        }
        synchronized (this) {
            try {
                if (this.p0 == null) {
                    this.p0 = new n0j(this);
                }
                j0jVar = this.p0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j0jVar;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public o23 z() {
        o23 o23Var;
        if (this.u0 != null) {
            return this.u0;
        }
        synchronized (this) {
            try {
                if (this.u0 == null) {
                    this.u0 = new y23(this);
                }
                o23Var = this.u0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o23Var;
    }

    @Override // com.heytap.databaseengineservice.db.AppDatabase
    public c1j z0() {
        c1j c1jVar;
        if (this.q0 != null) {
            return this.q0;
        }
        synchronized (this) {
            try {
                if (this.q0 == null) {
                    this.q0 = new g1j(this);
                }
                c1jVar = this.q0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1jVar;
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public RoomOpenDelegate createOpenDelegate() {
        return new a(68, "82b1d4895f56a93b0878a33aae731afc", "2d77273b2b0d25dec5ebb76f4e871bbb");
    }
}
