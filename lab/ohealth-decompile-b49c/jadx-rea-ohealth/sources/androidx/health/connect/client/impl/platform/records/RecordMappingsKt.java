package androidx.health.connect.client.impl.platform.records;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.health.connect.client.records.ActiveCaloriesBurnedRecord;
import androidx.health.connect.client.records.BasalBodyTemperatureRecord;
import androidx.health.connect.client.records.BasalMetabolicRateRecord;
import androidx.health.connect.client.records.BloodGlucoseRecord;
import androidx.health.connect.client.records.BloodPressureRecord;
import androidx.health.connect.client.records.BodyFatRecord;
import androidx.health.connect.client.records.BodyTemperatureRecord;
import androidx.health.connect.client.records.BodyWaterMassRecord;
import androidx.health.connect.client.records.BoneMassRecord;
import androidx.health.connect.client.records.CervicalMucusRecord;
import androidx.health.connect.client.records.CyclingPedalingCadenceRecord;
import androidx.health.connect.client.records.DistanceRecord;
import androidx.health.connect.client.records.ElevationGainedRecord;
import androidx.health.connect.client.records.ExerciseSessionRecord;
import androidx.health.connect.client.records.FloorsClimbedRecord;
import androidx.health.connect.client.records.HeartRateRecord;
import androidx.health.connect.client.records.HeartRateVariabilityRmssdRecord;
import androidx.health.connect.client.records.HeightRecord;
import androidx.health.connect.client.records.HydrationRecord;
import androidx.health.connect.client.records.IntermenstrualBleedingRecord;
import androidx.health.connect.client.records.LeanBodyMassRecord;
import androidx.health.connect.client.records.MenstruationFlowRecord;
import androidx.health.connect.client.records.MenstruationPeriodRecord;
import androidx.health.connect.client.records.NutritionRecord;
import androidx.health.connect.client.records.OvulationTestRecord;
import androidx.health.connect.client.records.OxygenSaturationRecord;
import androidx.health.connect.client.records.PowerRecord;
import androidx.health.connect.client.records.Record;
import androidx.health.connect.client.records.RespiratoryRateRecord;
import androidx.health.connect.client.records.RestingHeartRateRecord;
import androidx.health.connect.client.records.SexualActivityRecord;
import androidx.health.connect.client.records.SleepSessionRecord;
import androidx.health.connect.client.records.SpeedRecord;
import androidx.health.connect.client.records.StepsCadenceRecord;
import androidx.health.connect.client.records.StepsRecord;
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.health.connect.client.records.WeightRecord;
import androidx.health.connect.client.records.WheelchairPushesRecord;
import com.oplus.aiunit.vision.alg;
import com.oplus.aiunit.vision.amg;
import com.oplus.aiunit.vision.blg;
import com.oplus.aiunit.vision.bmg;
import com.oplus.aiunit.vision.clg;
import com.oplus.aiunit.vision.cmg;
import com.oplus.aiunit.vision.dlg;
import com.oplus.aiunit.vision.elg;
import com.oplus.aiunit.vision.flg;
import com.oplus.aiunit.vision.glg;
import com.oplus.aiunit.vision.hlg;
import com.oplus.aiunit.vision.ilg;
import com.oplus.aiunit.vision.jlg;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.llg;
import com.oplus.aiunit.vision.mlg;
import com.oplus.aiunit.vision.nlg;
import com.oplus.aiunit.vision.olg;
import com.oplus.aiunit.vision.plg;
import com.oplus.aiunit.vision.qlg;
import com.oplus.aiunit.vision.rkg;
import com.oplus.aiunit.vision.rlg;
import com.oplus.aiunit.vision.skg;
import com.oplus.aiunit.vision.slg;
import com.oplus.aiunit.vision.tkg;
import com.oplus.aiunit.vision.tlg;
import com.oplus.aiunit.vision.ukg;
import com.oplus.aiunit.vision.ulg;
import com.oplus.aiunit.vision.vkg;
import com.oplus.aiunit.vision.vlg;
import com.oplus.aiunit.vision.wkg;
import com.oplus.aiunit.vision.wlg;
import com.oplus.aiunit.vision.xkg;
import com.oplus.aiunit.vision.xlg;
import com.oplus.aiunit.vision.ykg;
import com.oplus.aiunit.vision.ylg;
import com.oplus.aiunit.vision.zkg;
import com.oplus.aiunit.vision.zlg;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

@RequiresApi(api = 34)
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"4\u0010\u0000\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u00060\u0005j\u0002`\u00060\u00040\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"SDK_TO_PLATFORM_RECORD_CLASS", "", "Lkotlin/reflect/KClass;", "Landroidx/health/connect/client/records/Record;", "Ljava/lang/Class;", "Landroid/health/connect/datatypes/Record;", "Landroidx/health/connect/client/impl/platform/records/PlatformRecord;", "getSDK_TO_PLATFORM_RECORD_CLASS", "()Ljava/util/Map;", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes5.dex */
public final class RecordMappingsKt {

    @NotNull
    private static final Map<KClass<? extends Record>, Class<? extends android.health.connect.datatypes.Record>> SDK_TO_PLATFORM_RECORD_CLASS = MapsKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(ActiveCaloriesBurnedRecord.class), rkg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BasalBodyTemperatureRecord.class), tkg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BasalMetabolicRateRecord.class), flg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BloodGlucoseRecord.class), plg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BloodPressureRecord.class), qlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BodyFatRecord.class), rlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BodyTemperatureRecord.class), slg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BodyWaterMassRecord.class), tlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BoneMassRecord.class), ulg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(CervicalMucusRecord.class), vlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(CyclingPedalingCadenceRecord.class), clg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(DistanceRecord.class), nlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(ElevationGainedRecord.class), wlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(ExerciseSessionRecord.class), xlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(FloorsClimbedRecord.class), ylg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(HeartRateRecord.class), zlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(HeartRateVariabilityRmssdRecord.class), amg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(HeightRecord.class), bmg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(HydrationRecord.class), cmg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(IntermenstrualBleedingRecord.class), skg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(LeanBodyMassRecord.class), ukg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(MenstruationFlowRecord.class), vkg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(MenstruationPeriodRecord.class), wkg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(NutritionRecord.class), xkg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(OvulationTestRecord.class), ykg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(OxygenSaturationRecord.class), zkg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(PowerRecord.class), alg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(RespiratoryRateRecord.class), blg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(RestingHeartRateRecord.class), dlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(SexualActivityRecord.class), elg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(SleepSessionRecord.class), glg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(SpeedRecord.class), hlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(StepsCadenceRecord.class), ilg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(StepsRecord.class), jlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(TotalCaloriesBurnedRecord.class), klg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(Vo2MaxRecord.class), llg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(WeightRecord.class), mlg.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(WheelchairPushesRecord.class), olg.a()));

    @NotNull
    public static final Map<KClass<? extends Record>, Class<? extends android.health.connect.datatypes.Record>> getSDK_TO_PLATFORM_RECORD_CLASS() {
        return SDK_TO_PLATFORM_RECORD_CLASS;
    }
}
