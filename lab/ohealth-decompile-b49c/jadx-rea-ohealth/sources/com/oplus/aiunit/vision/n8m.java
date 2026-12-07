package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.store.business.menstrualcycle.MenstrualCycleDeleteHelper;
import com.heytap.databaseengineservice.sync.responsebean.LatestDataVersionInBean;
import com.heytap.databaseengineservice.sync.responsebean.LatestDataVersionOutBean;
import com.heytap.databaseengineservice.sync.syncdata.MergeVersionType;
import com.heytap.databaseengineservice.sync.syncdata.SyncCervicalSpine;
import com.heytap.databaseengineservice.sync.syncdata.SyncCervicalSpineAction;
import com.heytap.databaseengineservice.sync.syncdata.SyncSedentary;
import com.heytap.databaseengineservice.sync.syncdata.SyncSleepDayStat;
import com.heytap.databaseengineservice.sync.syncdata.bloodsugar.SyncBloodSugar;
import com.heytap.databaseengineservice.sync.syncdata.bloodsugar.SyncBloodSugarStat;
import com.heytap.databaseengineservice.sync.syncdata.bloodsugar.SyncBloodSugarWarning;
import com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycle;
import com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycleSymptom;
import com.heytap.databaseengineservice.sync.syncdata.snore.SyncSnoreOsaSum;
import com.heytap.databaseengineservice.sync.syncdata.wristtemperature.SyncWristTemperature;
import com.heytap.databaseengineservice.sync.syncdata.wristtemperature.SyncWristTemperatureStat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010 \u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010$R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/n8m;", "", "<init>", "()V", "Lcom/heytap/databaseengine/option/DataSyncOption;", "syncOption", "", "j", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "Lcom/heytap/databaseengineservice/sync/responsebean/LatestDataVersionOutBean;", "result", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)V", "", "dataType", "", "g", "(I)Z", "f", "(I)I", "type", "Lcom/oplus/aiunit/vision/v8;", "e", "(I)Lcom/oplus/aiunit/vision/v8;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()J", "", "Lcom/heytap/databaseengineservice/sync/responsebean/LatestDataVersionInBean;", "list", "version", "c", "(Ljava/util/List;JI)V", "maxVersion", "d", "(J)J", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengine/option/DataSyncOption;", "b", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncMergeVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncMergeVersion.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncMergeVersion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,716:1\n1056#2:717\n1869#2,2:718\n*S KotlinDebug\n*F\n+ 1 SyncMergeVersion.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncMergeVersion\n*L\n454#1:717\n456#1:718,2\n*E\n"})
/* loaded from: classes8.dex */
public final class n8m {

    /* renamed from: a, reason: from kotlin metadata */
    public DataSyncOption syncOption;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SyncMergeVersion.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncMergeVersion\n*L\n1#1,328:1\n454#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(n8m.this.f(((LatestDataVersionOutBean) t).getDataType())), Integer.valueOf(n8m.this.f(((LatestDataVersionOutBean) t2).getDataType())));
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/n8m$c", "Lcom/oplus/aiunit/vision/um4;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/LatestDataVersionOutBean;", "result", "", "e", "(Ljava/util/List;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends um4<List<? extends LatestDataVersionOutBean>> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncMergeVersion", errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<? extends LatestDataVersionOutBean> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.isEmpty()) {
                wm4.b("SyncMergeVersion", "result is null or empty");
            } else {
                wm4.c("SyncMergeVersion", result.toString());
                n8m.this.h(result);
            }
        }
    }

    public final void c(List<LatestDataVersionInBean> list, long version, int dataType) {
        list.add(new LatestDataVersionInBean(dataType, version));
    }

    public final long d(long maxVersion) {
        return RangesKt.coerceAtLeast(maxVersion, i());
    }

    public final v8 e(int type) {
        DataSyncOption dataSyncOption = null;
        if (type == MergeVersionType.VERSION_STEP_DETAIL.getValue()) {
            DataSyncOption dataSyncOption2 = this.syncOption;
            if (dataSyncOption2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption2;
            }
            return new jfm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_STEP_STAT.getValue()) {
            DataSyncOption dataSyncOption3 = this.syncOption;
            if (dataSyncOption3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption3;
            }
            return new efm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SLEEP_DETAIL.getValue()) {
            DataSyncOption dataSyncOption4 = this.syncOption;
            if (dataSyncOption4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption4;
            }
            return new ccm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SLEEP_STAT.getValue()) {
            DataSyncOption dataSyncOption5 = this.syncOption;
            if (dataSyncOption5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption5;
            }
            return new hcm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_HEART_RATE_DETAIL.getValue()) {
            DataSyncOption dataSyncOption6 = this.syncOption;
            if (dataSyncOption6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption6;
            }
            return new m7m(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_HEART_RATE_STAT.getValue()) {
            DataSyncOption dataSyncOption7 = this.syncOption;
            if (dataSyncOption7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption7;
            }
            return new c7m(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SPORT_RECORD_STAT.getValue()) {
            DataSyncOption dataSyncOption8 = this.syncOption;
            if (dataSyncOption8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption8;
            }
            return new q9m(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SPORT_RECORD.getValue()) {
            DataSyncOption dataSyncOption9 = this.syncOption;
            if (dataSyncOption9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption9;
            }
            return new e9m(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_ATRIAL_FIBRIL_DETAIL.getValue()) {
            return new q0m();
        }
        if (type == MergeVersionType.VERSION_ATRIAL_WARNING_DETAIL.getValue()) {
            return new a1m();
        }
        if (type == MergeVersionType.VERSION_BLOOD_PRESSURE_DETAIL.getValue()) {
            return new l1m();
        }
        if (type == MergeVersionType.VERSION_BLOOD_PRESSURE_STAT.getValue()) {
            return new v1m();
        }
        if (type == MergeVersionType.VERSION_AUDITION_RECORD_DETAIL.getValue()) {
            return new l6m();
        }
        if (type == MergeVersionType.VERSION_AUDITION_RECORD_STAT.getValue()) {
            return new x6m();
        }
        if (type == MergeVersionType.VERSION_HEART_RATE_VAR_DETAIL.getValue()) {
            return new g8m();
        }
        if (type == MergeVersionType.VERSION_SNORE_STAT.getValue()) {
            DataSyncOption dataSyncOption10 = this.syncOption;
            if (dataSyncOption10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption10;
            }
            return new drd(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_STRESS_DETAIL.getValue()) {
            DataSyncOption dataSyncOption11 = this.syncOption;
            if (dataSyncOption11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption11;
            }
            return new zfm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_STRESS_STAT.getValue()) {
            DataSyncOption dataSyncOption12 = this.syncOption;
            if (dataSyncOption12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption12;
            }
            return new egm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_STRESS_RELAX_DETAIL.getValue()) {
            return new wam();
        }
        if (type == MergeVersionType.VERSION_COURSE_STAT.getValue()) {
            return new ygm();
        }
        if (type == MergeVersionType.VERSION_FIT_COURSE.getValue()) {
            return new f4m();
        }
        if (type == MergeVersionType.VERSION_FIT_PLAN.getValue()) {
            return new o4m();
        }
        if (type == MergeVersionType.VERSION_ORIGIN_DATA_DETAIL.getValue()) {
            return new x5m();
        }
        if (type == MergeVersionType.VERSION_BLOOD_OXYGEN_DETAIL.getValue()) {
            DataSyncOption dataSyncOption13 = this.syncOption;
            if (dataSyncOption13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption13;
            }
            return new jem(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_BLOOD_OXYGEN_STAT.getValue()) {
            DataSyncOption dataSyncOption14 = this.syncOption;
            if (dataSyncOption14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption14;
            }
            return new oem(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_HEART_RATE_WARNING_DETAIL.getValue()) {
            DataSyncOption dataSyncOption15 = this.syncOption;
            if (dataSyncOption15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption15;
            }
            return new w7m(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_BREATH_RATE_DETAIL.getValue()) {
            DataSyncOption dataSyncOption16 = this.syncOption;
            if (dataSyncOption16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption16;
            }
            return new j2m(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SENSOR_OSA.getValue()) {
            return new nbm();
        }
        if (type == MergeVersionType.VERSION_SLEEP_INDEX.getValue()) {
            DataSyncOption dataSyncOption17 = this.syncOption;
            if (dataSyncOption17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption17;
            }
            return new wcm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SNORE_ENV_NOISE.getValue()) {
            DataSyncOption dataSyncOption18 = this.syncOption;
            if (dataSyncOption18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption18;
            }
            return new ldm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SNORE_FEATURE.getValue()) {
            DataSyncOption dataSyncOption19 = this.syncOption;
            if (dataSyncOption19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption19;
            }
            return new qdm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SPO2_WARNING_DETAIL.getValue()) {
            DataSyncOption dataSyncOption20 = this.syncOption;
            if (dataSyncOption20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption20;
            }
            return new yem(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_ASSESSMENT_RECORD.getValue()) {
            return new g0m();
        }
        if (type == MergeVersionType.VERSION_SLEEP_DAY_STAT.getValue()) {
            DataSyncOption dataSyncOption21 = this.syncOption;
            if (dataSyncOption21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption21;
            }
            return new SyncSleepDayStat(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_CERVICAL_SPINE.getValue()) {
            return new SyncCervicalSpine();
        }
        if (type == MergeVersionType.VERSION_CERVICAL_SPINE_ACTION.getValue()) {
            return new SyncCervicalSpineAction();
        }
        if (type == MergeVersionType.VERSION_MENSTRUAL_CYCLE.getValue()) {
            return new SyncMenstrualCycle();
        }
        if (type == MergeVersionType.VERSION_MENSTRUAL_CYCLE_SYMPTOM.getValue()) {
            return new SyncMenstrualCycleSymptom();
        }
        if (type == MergeVersionType.VERSION_WRIST_TEMPERATURE.getValue()) {
            DataSyncOption dataSyncOption22 = this.syncOption;
            if (dataSyncOption22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption22;
            }
            return new SyncWristTemperature(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_WRIST_TEMPERATURE_STAT.getValue()) {
            DataSyncOption dataSyncOption23 = this.syncOption;
            if (dataSyncOption23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption23;
            }
            return new SyncWristTemperatureStat(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_BLOOD_SUGAR.getValue()) {
            DataSyncOption dataSyncOption24 = this.syncOption;
            if (dataSyncOption24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption24;
            }
            return new SyncBloodSugar(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_BLOOD_SUGAR_STAT.getValue()) {
            DataSyncOption dataSyncOption25 = this.syncOption;
            if (dataSyncOption25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption25;
            }
            return new SyncBloodSugarStat(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_BLOOD_SUGAR_WARNING.getValue()) {
            DataSyncOption dataSyncOption26 = this.syncOption;
            if (dataSyncOption26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption26;
            }
            return new SyncBloodSugarWarning(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SNORE_OSA_MODEL.getValue()) {
            DataSyncOption dataSyncOption27 = this.syncOption;
            if (dataSyncOption27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption27;
            }
            return new vdm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SNORE_OSA_SUM.getValue()) {
            DataSyncOption dataSyncOption28 = this.syncOption;
            if (dataSyncOption28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption28;
            }
            return new SyncSnoreOsaSum(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SEDENTARY.getValue()) {
            DataSyncOption dataSyncOption29 = this.syncOption;
            if (dataSyncOption29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption29;
            }
            return new SyncSedentary(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SLEEP_RR_INTERVAL.getValue()) {
            DataSyncOption dataSyncOption30 = this.syncOption;
            if (dataSyncOption30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption30;
            }
            return new bdm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_PHYSICAL_MENTAL.getValue()) {
            DataSyncOption dataSyncOption31 = this.syncOption;
            if (dataSyncOption31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption31;
            }
            return new bam(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_PHYSICAL_MENTAL_STAT.getValue()) {
            DataSyncOption dataSyncOption32 = this.syncOption;
            if (dataSyncOption32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption32;
            }
            return new lam(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SLEEP_HEART_RATE_STAT.getValue()) {
            DataSyncOption dataSyncOption33 = this.syncOption;
            if (dataSyncOption33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption33;
            }
            return new mcm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SLEEP_ADVICE.getValue()) {
            DataSyncOption dataSyncOption34 = this.syncOption;
            if (dataSyncOption34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption34;
            }
            return new sbm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_PHYSICAL_MENTAL_ACHIEVEMENT.getValue()) {
            DataSyncOption dataSyncOption35 = this.syncOption;
            if (dataSyncOption35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption35;
            }
            return new gam(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_EXERCISE_INTENSITY.getValue()) {
            DataSyncOption dataSyncOption36 = this.syncOption;
            if (dataSyncOption36 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption36;
            }
            return new w3m(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SUNSHINE_STAT.getValue()) {
            DataSyncOption dataSyncOption37 = this.syncOption;
            if (dataSyncOption37 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption37;
            }
            return new ogm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_SUNSHINE_DETAIL.getValue()) {
            DataSyncOption dataSyncOption38 = this.syncOption;
            if (dataSyncOption38 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption38;
            }
            return new jgm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_VITAMIN.getValue()) {
            DataSyncOption dataSyncOption39 = this.syncOption;
            if (dataSyncOption39 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption39;
            }
            return new ohm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_OVULATION.getValue()) {
            DataSyncOption dataSyncOption40 = this.syncOption;
            if (dataSyncOption40 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption40;
            }
            return new v9m(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_WEIGHT_GOAL.getValue()) {
            DataSyncOption dataSyncOption41 = this.syncOption;
            if (dataSyncOption41 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption41;
            }
            return new thm(dataSyncOption);
        }
        if (type == MergeVersionType.VERSION_STRENGTH_TRAINING_ACTION.getValue()) {
            DataSyncOption dataSyncOption42 = this.syncOption;
            if (dataSyncOption42 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption42;
            }
            return new pfm(dataSyncOption);
        }
        if (type != MergeVersionType.VERSION_METRIC_DATA.getValue()) {
            return null;
        }
        DataSyncOption dataSyncOption43 = this.syncOption;
        if (dataSyncOption43 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("syncOption");
        } else {
            dataSyncOption = dataSyncOption43;
        }
        return new s8m(dataSyncOption);
    }

    public final int f(int dataType) {
        if (dataType == MergeVersionType.VERSION_STEP_DETAIL.getValue() || dataType == MergeVersionType.VERSION_SLEEP_DETAIL.getValue() || dataType == MergeVersionType.VERSION_SLEEP_STAT.getValue() || dataType == MergeVersionType.VERSION_HEART_RATE_DETAIL.getValue() || dataType == MergeVersionType.VERSION_HEART_RATE_STAT.getValue() || dataType == MergeVersionType.VERSION_SPORT_RECORD_STAT.getValue() || dataType == MergeVersionType.VERSION_BLOOD_PRESSURE_DETAIL.getValue() || dataType == MergeVersionType.VERSION_BLOOD_PRESSURE_STAT.getValue() || dataType == MergeVersionType.VERSION_HEART_RATE_VAR_DETAIL.getValue() || dataType == MergeVersionType.VERSION_SNORE_STAT.getValue() || dataType == MergeVersionType.VERSION_STRESS_DETAIL.getValue() || dataType == MergeVersionType.VERSION_STRESS_STAT.getValue() || dataType == MergeVersionType.VERSION_STRESS_RELAX_DETAIL.getValue() || dataType == MergeVersionType.VERSION_COURSE_STAT.getValue() || dataType == MergeVersionType.VERSION_FIT_COURSE.getValue() || dataType == MergeVersionType.VERSION_FIT_PLAN.getValue() || dataType == MergeVersionType.VERSION_ORIGIN_DATA_DETAIL.getValue() || dataType == MergeVersionType.VERSION_BLOOD_OXYGEN_DETAIL.getValue() || dataType == MergeVersionType.VERSION_BLOOD_OXYGEN_STAT.getValue() || dataType == MergeVersionType.VERSION_HEART_RATE_WARNING_DETAIL.getValue() || dataType == MergeVersionType.VERSION_BREATH_RATE_DETAIL.getValue() || dataType == MergeVersionType.VERSION_SENSOR_OSA.getValue() || dataType == MergeVersionType.VERSION_SLEEP_INDEX.getValue() || dataType == MergeVersionType.VERSION_SNORE_ENV_NOISE.getValue() || dataType == MergeVersionType.VERSION_SNORE_FEATURE.getValue() || dataType == MergeVersionType.VERSION_SPO2_WARNING_DETAIL.getValue() || dataType == MergeVersionType.VERSION_ASSESSMENT_RECORD.getValue() || dataType == MergeVersionType.VERSION_SLEEP_DAY_STAT.getValue() || dataType == MergeVersionType.VERSION_CERVICAL_SPINE.getValue() || dataType == MergeVersionType.VERSION_CERVICAL_SPINE_ACTION.getValue() || dataType == MergeVersionType.VERSION_MENSTRUAL_CYCLE.getValue() || dataType == MergeVersionType.VERSION_MENSTRUAL_CYCLE_SYMPTOM.getValue() || dataType == MergeVersionType.VERSION_WRIST_TEMPERATURE.getValue() || dataType == MergeVersionType.VERSION_WRIST_TEMPERATURE_STAT.getValue() || dataType == MergeVersionType.VERSION_BLOOD_SUGAR.getValue() || dataType == MergeVersionType.VERSION_BLOOD_SUGAR_STAT.getValue() || dataType == MergeVersionType.VERSION_BLOOD_SUGAR_WARNING.getValue() || dataType == MergeVersionType.VERSION_SNORE_OSA_MODEL.getValue() || dataType == MergeVersionType.VERSION_SNORE_OSA_SUM.getValue() || dataType == MergeVersionType.VERSION_SEDENTARY.getValue() || dataType == MergeVersionType.VERSION_SLEEP_RR_INTERVAL.getValue() || dataType == MergeVersionType.VERSION_PHYSICAL_MENTAL.getValue() || dataType == MergeVersionType.VERSION_PHYSICAL_MENTAL_STAT.getValue() || dataType == MergeVersionType.VERSION_SLEEP_HEART_RATE_STAT.getValue() || dataType == MergeVersionType.VERSION_SLEEP_ADVICE.getValue() || dataType == MergeVersionType.VERSION_PHYSICAL_MENTAL_ACHIEVEMENT.getValue() || dataType == MergeVersionType.VERSION_EXERCISE_INTENSITY.getValue() || dataType == MergeVersionType.VERSION_SUNSHINE_STAT.getValue() || dataType == MergeVersionType.VERSION_SUNSHINE_DETAIL.getValue() || dataType == MergeVersionType.VERSION_VITAMIN.getValue() || dataType == MergeVersionType.VERSION_OVULATION.getValue() || dataType == MergeVersionType.VERSION_WEIGHT_GOAL.getValue() || dataType == MergeVersionType.VERSION_STRENGTH_TRAINING_ACTION.getValue() || dataType == MergeVersionType.VERSION_METRIC_DATA.getValue()) {
            return 0;
        }
        return (dataType == MergeVersionType.VERSION_ATRIAL_FIBRIL_DETAIL.getValue() || dataType == MergeVersionType.VERSION_ATRIAL_WARNING_DETAIL.getValue() || dataType == MergeVersionType.VERSION_AUDITION_RECORD_DETAIL.getValue() || dataType == MergeVersionType.VERSION_AUDITION_RECORD_STAT.getValue() || dataType == MergeVersionType.VERSION_SPORT_RECORD.getValue() || dataType == MergeVersionType.VERSION_STEP_STAT.getValue()) ? 1 : 2;
    }

    public final boolean g(int dataType) {
        return dataType == MergeVersionType.VERSION_MENSTRUAL_CYCLE.getValue() || dataType == MergeVersionType.VERSION_MENSTRUAL_CYCLE_SYMPTOM.getValue() || dataType == MergeVersionType.VERSION_OVULATION.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:7:0x0043, B:9:0x0047, B:12:0x0051, B:14:0x0057, B:15:0x005d, B:17:0x0083, B:18:0x009c, B:22:0x00cb, B:26:0x00d4, B:28:0x00da, B:30:0x00e0, B:33:0x00e8, B:35:0x00ef, B:36:0x0107), top: B:40:0x0043 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(List<? extends LatestDataVersionOutBean> result) {
        boolean z;
        CopyOnWriteArrayList<Long> copyOnWriteArrayListN;
        List<LatestDataVersionOutBean> listSortedWith = CollectionsKt.sortedWith(result, new b());
        wm4.c("SyncMergeVersion", "need sync type size:" + listSortedWith.size());
        for (LatestDataVersionOutBean latestDataVersionOutBean : listSortedWith) {
            v8 v8VarE = e(latestDataVersionOutBean.getDataType());
            if (v8VarE != null) {
                try {
                    DataSyncOption dataSyncOption = this.syncOption;
                    if (dataSyncOption == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                        dataSyncOption = null;
                    }
                    String ssoid = dataSyncOption.getSsoid();
                    if (ssoid == null) {
                        ssoid = qm.a.b();
                    }
                    Boolean orDefault = p25.j.getOrDefault(ssoid + "_" + v8VarE.m(), Boolean.TRUE);
                    Boolean bool = Boolean.FALSE;
                    if (Intrinsics.areEqual(orDefault, bool)) {
                        wm4.c("SyncMergeVersion", "sync stop, data is syncing, type:" + v8VarE.m());
                    } else {
                        ConcurrentHashMap<String, Boolean> dataSyncDone = p25.j;
                        Intrinsics.checkNotNullExpressionValue(dataSyncDone, "dataSyncDone");
                        dataSyncDone.put(ssoid + "_" + v8VarE.m(), bool);
                        if (g(latestDataVersionOutBean.getDataType())) {
                            if (ssoid == null) {
                                ssoid = "";
                            }
                            if (MenstrualCycleDeleteHelper.k(ssoid)) {
                                z = true;
                            }
                            if (latestDataVersionOutBean.getDataVersionLatest()) {
                            }
                            if (z) {
                            }
                            v8VarE.b();
                        } else {
                            z = false;
                            if (latestDataVersionOutBean.getDataVersionLatest() || (copyOnWriteArrayListN = v8VarE.n()) == null || !copyOnWriteArrayListN.isEmpty() || z) {
                                if (z) {
                                    wm4.c("SyncMergeVersion", "force pull after watermark upgrade, type:" + latestDataVersionOutBean.getDataType());
                                }
                                v8VarE.b();
                            } else {
                                v8VarE.x();
                            }
                        }
                    }
                } catch (Exception e) {
                    wm4.b("SyncMergeVersion", "sync error, type:" + latestDataVersionOutBean.getDataType() + ", e:" + e.getMessage());
                }
            }
        }
    }

    public final long i() {
        return LocalDateTime.of(LocalDate.now(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final void j(@NotNull DataSyncOption syncOption) {
        Intrinsics.checkNotNullParameter(syncOption, "syncOption");
        this.syncOption = syncOption;
        q42 q42Var = q42.a;
        AppDatabase appDatabaseM = AppDatabase.M(q42Var.b().c());
        Intrinsics.checkNotNullExpressionValue(appDatabaseM, "getInstance(...)");
        String strB = qm.a.b();
        if (strB == null) {
            strB = "";
        }
        String str = strB;
        ArrayList arrayList = new ArrayList();
        c(arrayList, d(appDatabaseM.P0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_STEP_DETAIL.getValue());
        c(arrayList, appDatabaseM.Q0().c(str), MergeVersionType.VERSION_STEP_STAT.getValue());
        c(arrayList, d(appDatabaseM.x0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_SLEEP_DETAIL.getValue());
        c(arrayList, appDatabaseM.F0().c(str), MergeVersionType.VERSION_SLEEP_STAT.getValue());
        c(arrayList, d(appDatabaseM.Y().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_HEART_RATE_DETAIL.getValue());
        c(arrayList, appDatabaseM.Z().c(str), MergeVersionType.VERSION_HEART_RATE_STAT.getValue());
        c(arrayList, appDatabaseM.b1().c(str), MergeVersionType.VERSION_SPORT_RECORD_STAT.getValue());
        c(arrayList, appDatabaseM.S0().c(str), MergeVersionType.VERSION_SPORT_RECORD.getValue());
        c(arrayList, d(appDatabaseM.l().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_ATRIAL_FIBRIL_DETAIL.getValue());
        c(arrayList, appDatabaseM.m().c(str), MergeVersionType.VERSION_ATRIAL_WARNING_DETAIL.getValue());
        c(arrayList, appDatabaseM.p().c(str), MergeVersionType.VERSION_BLOOD_PRESSURE_DETAIL.getValue());
        c(arrayList, appDatabaseM.q().c(str), MergeVersionType.VERSION_BLOOD_PRESSURE_STAT.getValue());
        c(arrayList, d(appDatabaseM.W().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_AUDITION_RECORD_DETAIL.getValue());
        c(arrayList, appDatabaseM.X().c(str), MergeVersionType.VERSION_AUDITION_RECORD_STAT.getValue());
        c(arrayList, d(appDatabaseM.c0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_HEART_RATE_VAR_DETAIL.getValue());
        c(arrayList, appDatabaseM.i0().c(str), MergeVersionType.VERSION_SNORE_STAT.getValue());
        c(arrayList, d(appDatabaseM.U0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_STRESS_DETAIL.getValue());
        c(arrayList, appDatabaseM.V0().c(str), MergeVersionType.VERSION_STRESS_STAT.getValue());
        c(arrayList, appDatabaseM.s0().c(str), MergeVersionType.VERSION_STRESS_RELAX_DETAIL.getValue());
        c(arrayList, appDatabaseM.Y0().c(str), MergeVersionType.VERSION_COURSE_STAT.getValue());
        c(arrayList, appDatabaseM.K().c(str), MergeVersionType.VERSION_FIT_COURSE.getValue());
        c(arrayList, appDatabaseM.L().c(str), MergeVersionType.VERSION_FIT_PLAN.getValue());
        c(arrayList, d(appDatabaseM.U().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_ORIGIN_DATA_DETAIL.getValue());
        c(arrayList, appDatabaseM.o().c(str), MergeVersionType.VERSION_BLOOD_OXYGEN_STAT.getValue());
        c(arrayList, d(appDatabaseM.n().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_BLOOD_OXYGEN_DETAIL.getValue());
        c(arrayList, appDatabaseM.b0().c(str), MergeVersionType.VERSION_HEART_RATE_WARNING_DETAIL.getValue());
        c(arrayList, d(appDatabaseM.u().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_BREATH_RATE_DETAIL.getValue());
        c(arrayList, d(appDatabaseM.v0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_SENSOR_OSA.getValue());
        c(arrayList, appDatabaseM.C0().c(str), MergeVersionType.VERSION_SLEEP_INDEX.getValue());
        c(arrayList, d(appDatabaseM.I0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_SNORE_ENV_NOISE.getValue());
        c(arrayList, d(appDatabaseM.J0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_SNORE_FEATURE.getValue());
        c(arrayList, appDatabaseM.O0().c(str), MergeVersionType.VERSION_SPO2_WARNING_DETAIL.getValue());
        c(arrayList, appDatabaseM.k().c(str), MergeVersionType.VERSION_ASSESSMENT_RECORD.getValue());
        c(arrayList, appDatabaseM.A0().c(str), MergeVersionType.VERSION_SLEEP_DAY_STAT.getValue());
        c(arrayList, appDatabaseM.z().c(str), MergeVersionType.VERSION_CERVICAL_SPINE.getValue());
        c(arrayList, appDatabaseM.y().c(str), MergeVersionType.VERSION_CERVICAL_SPINE_ACTION.getValue());
        c(arrayList, appDatabaseM.f0().c(str), MergeVersionType.VERSION_MENSTRUAL_CYCLE.getValue());
        c(arrayList, appDatabaseM.g0().c(str), MergeVersionType.VERSION_MENSTRUAL_CYCLE_SYMPTOM.getValue());
        c(arrayList, d(appDatabaseM.m1().j(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_WRIST_TEMPERATURE.getValue());
        c(arrayList, appDatabaseM.n1().c(str), MergeVersionType.VERSION_WRIST_TEMPERATURE_STAT.getValue());
        c(arrayList, d(appDatabaseM.r().j(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_BLOOD_SUGAR.getValue());
        c(arrayList, appDatabaseM.s().c(str), MergeVersionType.VERSION_BLOOD_SUGAR_STAT.getValue());
        c(arrayList, appDatabaseM.t().c(str), MergeVersionType.VERSION_BLOOD_SUGAR_WARNING.getValue());
        c(arrayList, d(appDatabaseM.K0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_SNORE_OSA_MODEL.getValue());
        c(arrayList, d(appDatabaseM.L0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_SNORE_OSA_SUM.getValue());
        c(arrayList, d(appDatabaseM.u0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_SEDENTARY.getValue());
        c(arrayList, d(appDatabaseM.E0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_SLEEP_RR_INTERVAL.getValue());
        c(arrayList, d(appDatabaseM.m0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_PHYSICAL_MENTAL.getValue());
        c(arrayList, appDatabaseM.n0().c(str), MergeVersionType.VERSION_PHYSICAL_MENTAL_STAT.getValue());
        c(arrayList, appDatabaseM.B0().c(str), MergeVersionType.VERSION_SLEEP_HEART_RATE_STAT.getValue());
        c(arrayList, d(appDatabaseM.w0().h(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_SLEEP_ADVICE.getValue());
        c(arrayList, appDatabaseM.l0().c(str), MergeVersionType.VERSION_PHYSICAL_MENTAL_ACHIEVEMENT.getValue());
        c(arrayList, appDatabaseM.H().c(str), MergeVersionType.VERSION_EXERCISE_INTENSITY.getValue());
        c(arrayList, d(appDatabaseM.W0().j(str, i(), System.currentTimeMillis())), MergeVersionType.VERSION_SUNSHINE_DETAIL.getValue());
        c(arrayList, appDatabaseM.X0().c(str), MergeVersionType.VERSION_SUNSHINE_STAT.getValue());
        c(arrayList, appDatabaseM.j1().c(str), MergeVersionType.VERSION_VITAMIN.getValue());
        c(arrayList, appDatabaseM.j0().c(str), MergeVersionType.VERSION_OVULATION.getValue());
        c(arrayList, appDatabaseM.l1().c(str), MergeVersionType.VERSION_WEIGHT_GOAL.getValue());
        c(arrayList, appDatabaseM.T0().c(str), MergeVersionType.VERSION_STRENGTH_TRAINING_ACTION.getValue());
        c(arrayList, appDatabaseM.h0().c(str), MergeVersionType.VERSION_METRIC_DATA.getValue());
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("latestDataVersionList", arrayList));
        wm4.c("SyncMergeVersion", "requestBeans: " + arrayList);
        ((f4c) q42Var.j().T(f4c.class)).a(mapMapOf).subscribe(new c());
    }
}
