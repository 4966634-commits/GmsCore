package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.BreathRate;
import com.heytap.databaseengine.model.DisturbSleep;
import com.heytap.databaseengine.model.DisturbSleepStat;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengine.model.HealthOriginData;
import com.heytap.databaseengine.model.HearingHealth;
import com.heytap.databaseengine.model.HearingHealthStat;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.HeartRateWarning;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.OneTimeSportStat;
import com.heytap.databaseengine.model.PhysicalFitness;
import com.heytap.databaseengine.model.RecoveryHeartRate;
import com.heytap.databaseengine.model.Sleep;
import com.heytap.databaseengine.model.SleepBedTimeData;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.ThirdSportImportRecord;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.bloodPressure.BloodPressure;
import com.heytap.databaseengine.model.bloodPressure.BloodPressureStat;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturationDataStat;
import com.heytap.databaseengine.model.fitness.FitCourse;
import com.heytap.databaseengine.model.fitness.FitPlan;
import com.heytap.databaseengine.model.physiqueevaluation.PhysiqueMeasureAll;
import com.heytap.databaseengine.model.physiqueevaluation.PhysiqueMeasureDetail;
import com.heytap.databaseengine.model.relax.Relax;
import com.heytap.databaseengine.model.relax.RelaxStat;
import com.heytap.databaseengine.model.snore.HrvData;
import com.heytap.databaseengine.model.snore.SensorOsaData;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreDbFileInfo;
import com.heytap.databaseengine.model.snore.SnoreEnvNoise;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.databaseengine.model.stress.Stress;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.databaseengine.model.weight.FamilyMemberInfo;
import com.heytap.databaseengine.model.weight.WeightBodyFat;
import com.heytap.databaseengine.model.weight.WeightGoal;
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
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.db.table.DBPhysicalFitness;
import com.heytap.databaseengineservice.db.table.DBRecoveryHeartRate;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import com.heytap.databaseengineservice.db.table.DBSpo2Warning;
import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.heytap.databaseengineservice.db.table.DBTrackMetadata;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressure;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressureStat;
import com.heytap.databaseengineservice.db.table.fitness.DBFitCourse;
import com.heytap.databaseengineservice.db.table.fitness.DBFitPlan;
import com.heytap.databaseengineservice.db.table.fitness.DBThirdPartFitCourse;
import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureAll;
import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureDetail;
import com.heytap.databaseengineservice.db.table.relax.DBRelax;
import com.heytap.databaseengineservice.db.table.relax.DBRelaxStat;
import com.heytap.databaseengineservice.db.table.snore.DBHrvData;
import com.heytap.databaseengineservice.db.table.snore.DBSensorOsa;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbBuff;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbFileInfo;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreEnvNoise;
import com.heytap.databaseengineservice.db.table.snore.DBTypicalFragment;
import com.heytap.databaseengineservice.db.table.stress.DBStress;
import com.heytap.databaseengineservice.db.table.stress.DBStressDataStat;
import com.heytap.databaseengineservice.db.table.thirdsportimport.DBThirdSportImportRecord;
import com.heytap.databaseengineservice.db.table.weight.DBFamilyMemberInfo;
import com.heytap.databaseengineservice.db.table.weight.DBWeightBodyFat;
import com.heytap.databaseengineservice.db.table.weight.DBWeightGoal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Þ\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\nJ%\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\nJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\nJ%\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\nJ\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\nJ%\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\nJ%\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0004¢\u0006\u0004\b \u0010\nJ%\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0004¢\u0006\u0004\b#\u0010\nJ%\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u0004¢\u0006\u0004\b&\u0010\nJ%\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u0004¢\u0006\u0004\b)\u0010\nJ%\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u0004¢\u0006\u0004\b,\u0010\nJ%\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\u0004¢\u0006\u0004\b/\u0010\nJ%\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u0004¢\u0006\u0004\b2\u0010\nJ%\u00105\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u0004¢\u0006\u0004\b5\u0010\nJ%\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u0004¢\u0006\u0004\b8\u0010\nJ%\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u0004¢\u0006\u0004\b;\u0010\nJ%\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010\u0004¢\u0006\u0004\b>\u0010\nJ%\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010\u0004¢\u0006\u0004\bA\u0010\nJ%\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\u0004¢\u0006\u0004\bD\u0010\nJ%\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010\u0004¢\u0006\u0004\bG\u0010\nJ%\u0010J\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\u0004¢\u0006\u0004\bJ\u0010\nJ%\u0010M\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010\u0004¢\u0006\u0004\bM\u0010\nJ%\u0010P\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010\u0004¢\u0006\u0004\bP\u0010\nJ%\u0010S\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010\u0004¢\u0006\u0004\bS\u0010\nJ%\u0010V\u001a\n\u0012\u0004\u0012\u00020U\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010\u0004¢\u0006\u0004\bV\u0010\nJ%\u0010Y\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010\u0004¢\u0006\u0004\bY\u0010\nJ%\u0010\\\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010\u0004¢\u0006\u0004\b\\\u0010\nJ%\u0010_\u001a\n\u0012\u0004\u0012\u00020^\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020]\u0018\u00010\u0004¢\u0006\u0004\b_\u0010\nJ%\u0010b\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020`\u0018\u00010\u0004¢\u0006\u0004\bb\u0010\nJ%\u0010e\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020c\u0018\u00010\u0004¢\u0006\u0004\be\u0010\nJ%\u0010h\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020f\u0018\u00010\u0004¢\u0006\u0004\bh\u0010\nJ%\u0010k\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020i\u0018\u00010\u0004¢\u0006\u0004\bk\u0010\nJ\u0015\u0010l\u001a\u00020j2\u0006\u0010\u000b\u001a\u00020i¢\u0006\u0004\bl\u0010mJ%\u0010p\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020n\u0018\u00010\u0004¢\u0006\u0004\bp\u0010\nJ%\u0010s\u001a\n\u0012\u0004\u0012\u00020r\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010\u0004¢\u0006\u0004\bs\u0010\nJ%\u0010v\u001a\n\u0012\u0004\u0012\u00020u\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020t\u0018\u00010\u0004¢\u0006\u0004\bv\u0010\nJ%\u0010y\u001a\n\u0012\u0004\u0012\u00020x\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020w\u0018\u00010\u0004¢\u0006\u0004\by\u0010\nJ%\u0010|\u001a\n\u0012\u0004\u0012\u00020{\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020z\u0018\u00010\u0004¢\u0006\u0004\b|\u0010\nJ%\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020~\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020}\u0018\u00010\u0004¢\u0006\u0004\b\u007f\u0010\nJ)\u0010\u0082\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0081\u0001\u0018\u00010\u00072\u000f\u0010\u0006\u001a\u000b\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010\u0004¢\u0006\u0005\b\u0082\u0001\u0010\nJ)\u0010\u0085\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010\u00072\u000f\u0010\u0006\u001a\u000b\u0012\u0005\u0012\u00030\u0083\u0001\u0018\u00010\u0004¢\u0006\u0005\b\u0085\u0001\u0010\nJ)\u0010\u0088\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0087\u0001\u0018\u00010\u00072\u000f\u0010\u0006\u001a\u000b\u0012\u0005\u0012\u00030\u0086\u0001\u0018\u00010\u0004¢\u0006\u0005\b\u0088\u0001\u0010\nJ)\u0010\u008b\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u00072\u000f\u0010\u0006\u001a\u000b\u0012\u0005\u0012\u00030\u0089\u0001\u0018\u00010\u0004¢\u0006\u0005\b\u008b\u0001\u0010\nJ)\u0010\u008e\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008d\u0001\u0018\u00010\u00072\u000f\u0010\u0006\u001a\u000b\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010\u0004¢\u0006\u0005\b\u008e\u0001\u0010\nJ)\u0010\u0091\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0090\u0001\u0018\u00010\u00072\u000f\u0010\u0006\u001a\u000b\u0012\u0005\u0012\u00030\u008f\u0001\u0018\u00010\u0004¢\u0006\u0005\b\u0091\u0001\u0010\nJ(\u0010\u0093\u0001\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010\u00072\u000f\u0010\u0006\u001a\u000b\u0012\u0005\u0012\u00030\u0092\u0001\u0018\u00010\u0004¢\u0006\u0005\b\u0093\u0001\u0010\nJ)\u0010\u0096\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0095\u0001\u0018\u00010\u00072\u000f\u0010\u0006\u001a\u000b\u0012\u0005\u0012\u00030\u0094\u0001\u0018\u00010\u0004¢\u0006\u0005\b\u0096\u0001\u0010\nJ\u001e\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00012\t\u0010\u000b\u001a\u0005\u0018\u00010\u0097\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009b\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/i25;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/weight/WeightBodyFat;", "list", "", "Lcom/heytap/databaseengineservice/db/table/weight/DBWeightBodyFat;", "c", "(Ljava/util/List;)Ljava/util/List;", "dbData", ExifInterface.LONGITUDE_WEST, "(Lcom/heytap/databaseengineservice/db/table/weight/DBWeightBodyFat;)Lcom/heytap/databaseengine/model/weight/WeightBodyFat;", "X", "Lcom/heytap/databaseengine/model/weight/WeightGoal;", "Lcom/heytap/databaseengineservice/db/table/weight/DBWeightGoal;", "b", "Y", "(Lcom/heytap/databaseengineservice/db/table/weight/DBWeightGoal;)Lcom/heytap/databaseengine/model/weight/WeightGoal;", "Z", "Lcom/heytap/databaseengine/model/ThirdSportImportRecord;", "Lcom/heytap/databaseengineservice/db/table/thirdsportimport/DBThirdSportImportRecord;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "S", "(Lcom/heytap/databaseengineservice/db/table/thirdsportimport/DBThirdSportImportRecord;)Lcom/heytap/databaseengine/model/ThirdSportImportRecord;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/databaseengineservice/db/table/DBSportDataDetail;", "Lcom/heytap/databaseengine/model/SportDataDetail;", UserInfo.SEX_OTHER, "Lcom/heytap/databaseengineservice/db/table/snore/DBHrvData;", "Lcom/heytap/databaseengine/model/snore/HrvData;", "t", "Lcom/heytap/databaseengineservice/db/table/snore/DBSensorOsa;", "Lcom/heytap/databaseengine/model/snore/SensorOsaData;", "D", "Lcom/heytap/databaseengineservice/db/table/DBSleepIndex;", "Lcom/heytap/databaseengine/model/SleepIndex;", UserInfo.SEX_FEMALE, "Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreDbBuff;", "Lcom/heytap/databaseengine/model/snore/SnoreDbBuff;", "H", "Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreDbFileInfo;", "Lcom/heytap/databaseengine/model/snore/SnoreDbFileInfo;", "I", "Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreEnvNoise;", "Lcom/heytap/databaseengine/model/snore/SnoreEnvNoise;", "J", "Lcom/heytap/databaseengineservice/db/table/snore/DBTypicalFragment;", "Lcom/heytap/databaseengine/model/snore/TypicalFragmentBean;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/heytap/databaseengineservice/db/table/DBAssessmentRecord;", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "d", "Lcom/heytap/databaseengineservice/db/table/bloodoxygensaturation/DBBloodOxygenSaturationDataStat;", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturationDataStat;", "L", "Lcom/heytap/databaseengineservice/db/table/bloodoxygensaturation/DBBloodOxygenSaturation;", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;", "K", "Lcom/heytap/databaseengineservice/db/table/bloodpressure/DBBloodPressureStat;", "Lcom/heytap/databaseengine/model/bloodPressure/BloodPressureStat;", "f", "Lcom/heytap/databaseengineservice/db/table/bloodpressure/DBBloodPressure;", "Lcom/heytap/databaseengine/model/bloodPressure/BloodPressure;", "e", "Lcom/heytap/databaseengineservice/db/table/DBBreathRate;", "Lcom/heytap/databaseengine/model/BreathRate;", "g", "Lcom/heytap/databaseengineservice/db/table/DBDisturbSleepStat;", "Lcom/heytap/databaseengine/model/DisturbSleepStat;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/databaseengineservice/db/table/DBDisturbSleep;", "Lcom/heytap/databaseengine/model/DisturbSleep;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/databaseengineservice/db/table/weight/DBFamilyMemberInfo;", "Lcom/heytap/databaseengine/model/weight/FamilyMemberInfo;", "k", "Lcom/heytap/databaseengineservice/db/table/fitness/DBFitCourse;", "Lcom/heytap/databaseengine/model/fitness/FitCourse;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/databaseengineservice/db/table/fitness/DBFitPlan;", "Lcom/heytap/databaseengine/model/fitness/FitPlan;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/databaseengineservice/db/table/DBHealthOriginData;", "Lcom/heytap/databaseengine/model/HealthOriginData;", TtmlNode.TAG_P, "Lcom/heytap/databaseengineservice/db/table/DBHearingHealthStat;", "Lcom/heytap/databaseengine/model/HearingHealthStat;", "r", "Lcom/heytap/databaseengineservice/db/table/DBHearingHealth;", "Lcom/heytap/databaseengine/model/HearingHealth;", "q", "Lcom/heytap/databaseengineservice/db/table/DBHeartRate;", "Lcom/heytap/databaseengine/model/HeartRate;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/databaseengineservice/db/table/DBHeartRateDataStat;", "Lcom/heytap/databaseengine/model/HeartRateDataStat;", "n", "Lcom/heytap/databaseengineservice/db/table/DBHeartRateWarning;", "Lcom/heytap/databaseengine/model/HeartRateWarning;", "o", "Lcom/heytap/databaseengineservice/db/table/DBOneTimeSportStat;", "Lcom/heytap/databaseengine/model/OneTimeSportStat;", "w", "Lcom/heytap/databaseengineservice/db/table/DBOneTimeSport;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "v", "u", "(Lcom/heytap/databaseengineservice/db/table/DBOneTimeSport;)Lcom/heytap/databaseengine/model/OneTimeSport;", "Lcom/heytap/databaseengineservice/db/table/DBPhysicalFitness;", "Lcom/heytap/databaseengine/model/PhysicalFitness;", "x", "Lcom/heytap/databaseengineservice/db/table/physique/DBPhysiqueMeasureAll;", "Lcom/heytap/databaseengine/model/physiqueevaluation/PhysiqueMeasureAll;", "z", "Lcom/heytap/databaseengineservice/db/table/physique/DBPhysiqueMeasureDetail;", "Lcom/heytap/databaseengine/model/physiqueevaluation/PhysiqueMeasureDetail;", "y", "Lcom/heytap/databaseengineservice/db/table/DBRecoveryHeartRate;", "Lcom/heytap/databaseengine/model/RecoveryHeartRate;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/databaseengineservice/db/table/relax/DBRelaxStat;", "Lcom/heytap/databaseengine/model/relax/RelaxStat;", "C", "Lcom/heytap/databaseengineservice/db/table/relax/DBRelax;", "Lcom/heytap/databaseengine/model/relax/Relax;", "B", "Lcom/heytap/databaseengineservice/db/table/DBSleepDataStat;", "Lcom/heytap/databaseengine/model/SleepDataStat;", "G", "Lcom/heytap/databaseengineservice/db/table/DBSleep;", "Lcom/heytap/databaseengine/model/Sleep;", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/databaseengineservice/db/table/DBSpo2Warning;", "Lcom/heytap/databaseengine/model/Spo2Warning;", "M", "Lcom/heytap/databaseengineservice/db/table/DBSportDataStat;", "Lcom/heytap/databaseengine/model/SportDataStat;", "N", "Lcom/heytap/databaseengineservice/db/table/stress/DBStressDataStat;", "Lcom/heytap/databaseengine/model/stress/StressDataStat;", "Q", "Lcom/heytap/databaseengineservice/db/table/stress/DBStress;", "Lcom/heytap/databaseengine/model/stress/Stress;", "P", "Lcom/heytap/databaseengineservice/db/table/fitness/DBThirdPartFitCourse;", "R", "Lcom/heytap/databaseengineservice/db/table/DBTrackMetadata;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "U", "Lcom/heytap/databaseengineservice/db/table/DBECGRecord;", "Lcom/heytap/databaseengine/model/ECGRecord;", "j", "(Lcom/heytap/databaseengineservice/db/table/DBECGRecord;)Lcom/heytap/databaseengine/model/ECGRecord;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataStoreConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreConvert.kt\ncom/heytap/databaseengineservice/store/DataStoreConvert\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1349:1\n1#2:1350\n*E\n"})
/* loaded from: classes8.dex */
public final class i25 {

    @NotNull
    public static final i25 a = new i25();

    @Nullable
    public final List<RecoveryHeartRate> A(@Nullable List<? extends DBRecoveryHeartRate> list) {
        List<? extends DBRecoveryHeartRate> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBRecoveryHeartRate dBRecoveryHeartRate : list) {
            RecoveryHeartRate recoveryHeartRate = new RecoveryHeartRate();
            recoveryHeartRate.setSsoid(dBRecoveryHeartRate.getSsoid());
            recoveryHeartRate.setDeviceUniqueId(dBRecoveryHeartRate.getDeviceUniqueId());
            recoveryHeartRate.setDeviceCategory(dBRecoveryHeartRate.getDeviceCategory());
            recoveryHeartRate.setSportMode(dBRecoveryHeartRate.getSportMode());
            recoveryHeartRate.setStartTimestamp(dBRecoveryHeartRate.getStartTimestamp());
            recoveryHeartRate.setEndTimestamp(dBRecoveryHeartRate.getEndTimestamp());
            recoveryHeartRate.setRecoveryHeartRate(dBRecoveryHeartRate.getRecoveryHeartRate());
            recoveryHeartRate.setVersion(dBRecoveryHeartRate.getVersion());
            arrayList.add(recoveryHeartRate);
        }
        return arrayList;
    }

    @Nullable
    public final List<Relax> B(@Nullable List<? extends DBRelax> list) {
        List<? extends DBRelax> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBRelax dBRelax : list) {
            Relax relax = new Relax();
            relax.setClientDataId(dBRelax.getClientDataId());
            relax.setSsoid(dBRelax.getSsoid());
            relax.setDeviceUniqueId(dBRelax.getDeviceUniqueId());
            relax.setStartTimestamp(dBRelax.getStartTimestamp());
            relax.setRelaxDuration(dBRelax.getRelaxDuration());
            relax.setMaxHeartRate(dBRelax.getMaxHeartRate());
            relax.setMinHeartRate(dBRelax.getMinHeartRate());
            relax.setStressValue(dBRelax.getStressValue());
            relax.setType(dBRelax.getType());
            relax.setSubType(dBRelax.getSubType());
            relax.setHeartRateDetail(dBRelax.getHeartRateDetail());
            relax.setVersion(dBRelax.getVersion());
            relax.setExtension(dBRelax.getExtension());
            relax.setDisplay(dBRelax.getDisplay());
            relax.setSyncStatus(dBRelax.getSyncStatus());
            relax.setDel(dBRelax.getDel());
            relax.setPhysicalMental(dBRelax.getPhysicalMental());
            relax.setPhysicalMentalState(dBRelax.getPhysicalMentalState());
            arrayList.add(relax);
        }
        return arrayList;
    }

    @Nullable
    public final List<RelaxStat> C(@Nullable List<? extends DBRelaxStat> list) {
        List<? extends DBRelaxStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBRelaxStat dBRelaxStat : list) {
            RelaxStat relaxStat = new RelaxStat();
            relaxStat.setSsoid(dBRelaxStat.getSsoid());
            relaxStat.setDate(dBRelaxStat.getDate());
            relaxStat.setTimezone(dBRelaxStat.getTimezone());
            relaxStat.setType(dBRelaxStat.getType());
            relaxStat.setTotalDuration(dBRelaxStat.getTotalDuration());
            relaxStat.setTotalCounts(dBRelaxStat.getTotalCounts());
            relaxStat.setExtension(dBRelaxStat.getExtension());
            relaxStat.setDisplay(dBRelaxStat.getDisplay());
            relaxStat.setSyncStatus(dBRelaxStat.getSyncStatus());
            arrayList.add(relaxStat);
        }
        return arrayList;
    }

    @Nullable
    public final List<SensorOsaData> D(@Nullable List<? extends DBSensorOsa> list) {
        List<? extends DBSensorOsa> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSensorOsa dBSensorOsa : list) {
            SensorOsaData sensorOsaData = new SensorOsaData();
            sensorOsaData.setSsoid(dBSensorOsa.getSsoid());
            sensorOsaData.setDeviceUniqueId(dBSensorOsa.getDeviceUniqueId());
            sensorOsaData.setDataTimestamp(dBSensorOsa.getDataTimestamp());
            sensorOsaData.setType(dBSensorOsa.getType());
            sensorOsaData.setValue(dBSensorOsa.getValue());
            arrayList.add(sensorOsaData);
        }
        return arrayList;
    }

    @Nullable
    public final List<Sleep> E(@Nullable List<? extends DBSleep> list) {
        List<? extends DBSleep> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSleep dBSleep : list) {
            Sleep sleep = new Sleep();
            sleep.setSsoid(dBSleep.getSsoid());
            sleep.setDeviceUniqueId(dBSleep.getDeviceUniqueId());
            sleep.setStartTimestamp(dBSleep.getStartTimestamp());
            sleep.setEndTimestamp(dBSleep.getEndTimestamp());
            sleep.setSleepType(dBSleep.getSleepType());
            sleep.setSleepState(dBSleep.getSleepState());
            sleep.setAlgOriginState(dBSleep.getAlgOriginData());
            sleep.setMetadata(dBSleep.getMetadata());
            sleep.setDataVersion(dBSleep.getDataVersion());
            sleep.setDisplay(dBSleep.getDisplay());
            sleep.setSyncStatus(dBSleep.getSyncStatus());
            sleep.setDeviceType(dBSleep.getDeviceType());
            arrayList.add(sleep);
        }
        return arrayList;
    }

    @Nullable
    public final List<SleepIndex> F(@Nullable List<? extends DBSleepIndex> list) {
        List<? extends DBSleepIndex> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSleepIndex dBSleepIndex : list) {
            SleepIndex sleepIndex = new SleepIndex();
            sleepIndex.setSsoid(dBSleepIndex.getSsoid());
            sleepIndex.setDeviceUniqueId(dBSleepIndex.getDeviceUniqueId());
            sleepIndex.setDeviceName(dBSleepIndex.getDeviceName());
            sleepIndex.setDataTimestamp(dBSleepIndex.getDataTimestamp());
            sleepIndex.setAvgSleepSpo2(dBSleepIndex.getAvgSleepSpo2());
            sleepIndex.setAvgSleepHeartRate(dBSleepIndex.getAvgSleepHeartRate());
            sleepIndex.setSleepHeartRateRangeLow(dBSleepIndex.getSleepHeartRateRangeLow());
            sleepIndex.setSleepHeartRateRangeHigh(dBSleepIndex.getSleepHeartRateRangeHigh());
            sleepIndex.setAvgSleepBreathRangeLow(dBSleepIndex.getAvgSleepBreathRangeLow());
            sleepIndex.setAvgSleepBreathRangeHigh(dBSleepIndex.getAvgSleepBreathRangeHigh());
            sleepIndex.setHasHeartRateWarning(dBSleepIndex.getHasHeartRateWarning());
            sleepIndex.setHeartRateWarningLabel(dBSleepIndex.getHeartRateWarningLabel());
            sleepIndex.setSleepBedTimeDataList(nk8.d(dBSleepIndex.getSleepBedTimeDataList(), SleepBedTimeData.class));
            sleepIndex.setBasalHrv(dBSleepIndex.getBasalHrv());
            sleepIndex.setHrvReasonableRangeLow(dBSleepIndex.getHrvReasonableRangeLow());
            sleepIndex.setHrvReasonableRangeHigh(dBSleepIndex.getHrvReasonableRangeHigh());
            sleepIndex.setMinHrv(dBSleepIndex.getMinHrv());
            sleepIndex.setMaxHrv(dBSleepIndex.getMaxHrv());
            sleepIndex.setBasalBreathe(dBSleepIndex.getBasalBreathe());
            sleepIndex.setBreatheReasonableRangeLow(dBSleepIndex.getBreatheReasonableRangeLow());
            sleepIndex.setBreatheReasonableRangeHigh(dBSleepIndex.getBreatheReasonableRangeHigh());
            sleepIndex.setHeartRateReasonableRangeLow(dBSleepIndex.getHeartRateReasonableRangeLow());
            sleepIndex.setHeartRateReasonableRangeHigh(dBSleepIndex.getHeartRateReasonableRangeHigh());
            sleepIndex.setSleepRecoveryRate(dBSleepIndex.getSleepRecoveryRate());
            sleepIndex.setSleepRecoveryDiffValue(dBSleepIndex.getSleepRecoveryDiffValue());
            arrayList.add(sleepIndex);
        }
        return arrayList;
    }

    @Nullable
    public final List<SleepDataStat> G(@Nullable List<? extends DBSleepDataStat> list) {
        List<? extends DBSleepDataStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        wm4.c("DataStoreConvert", "parseSleepStatFromDB convertList size:" + list.size());
        ArrayList arrayList = new ArrayList();
        for (DBSleepDataStat dBSleepDataStat : list) {
            SleepDataStat sleepDataStat = new SleepDataStat();
            sleepDataStat.setSsoid(dBSleepDataStat.getSsoid());
            sleepDataStat.setDeviceUniqueId(dBSleepDataStat.getDeviceUniqueId());
            sleepDataStat.setDate(dBSleepDataStat.getDate());
            sleepDataStat.setTimezone(dBSleepDataStat.getTimezone());
            sleepDataStat.setFallAsleep(dBSleepDataStat.getFallAsleep());
            sleepDataStat.setSleepOut(dBSleepDataStat.getSleepOut());
            sleepDataStat.setTotalSleepTime(dBSleepDataStat.getTotalSleepTime());
            sleepDataStat.setTotalDeepSleepTime(dBSleepDataStat.getTotalDeepSleepTime());
            sleepDataStat.setTotalLightlySleepTime(dBSleepDataStat.getTotalLightlySleepTime());
            sleepDataStat.setTotalRemTime(dBSleepDataStat.getTotalRemTime());
            sleepDataStat.setTotalWakeUpTime(dBSleepDataStat.getTotalWakeUpTime());
            Integer sleepScore = dBSleepDataStat.getSleepScore();
            if (sleepScore == null) {
                sleepScore = dBSleepDataStat.getCheckedSleepScore();
            }
            sleepDataStat.setSleepScore(sleepScore);
            sleepDataStat.setCheckedSleepScore(dBSleepDataStat.getCheckedSleepScore());
            sleepDataStat.setMetadata(dBSleepDataStat.getMetadata());
            sleepDataStat.setSyncStatus(dBSleepDataStat.getSyncStatus());
            arrayList.add(sleepDataStat);
        }
        return arrayList;
    }

    @Nullable
    public final List<SnoreDbBuff> H(@Nullable List<? extends DBSnoreDbBuff> list) {
        List<? extends DBSnoreDbBuff> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSnoreDbBuff dBSnoreDbBuff : list) {
            SnoreDbBuff snoreDbBuff = new SnoreDbBuff();
            snoreDbBuff.setSsoid(dBSnoreDbBuff.getSsoid());
            snoreDbBuff.setDate(dBSnoreDbBuff.getDate());
            snoreDbBuff.setTimezone(dBSnoreDbBuff.getTimezone());
            snoreDbBuff.setUtcTimestamp(dBSnoreDbBuff.getUtcTimestamp());
            snoreDbBuff.setMode(dBSnoreDbBuff.getMode());
            snoreDbBuff.setSecondDBValue(dBSnoreDbBuff.getSecondDBValue());
            snoreDbBuff.setSnoreDbStartUnix(dBSnoreDbBuff.getSnoreDbStartUnix());
            snoreDbBuff.setSnoreMaxDb(dBSnoreDbBuff.getSnoreMaxDb());
            snoreDbBuff.setSnoreMinDb(dBSnoreDbBuff.getSnoreMinDb());
            snoreDbBuff.setSnoreMeanDb(dBSnoreDbBuff.getSnoreMeanDb());
            snoreDbBuff.setSnoreNum(dBSnoreDbBuff.getSnoreNum());
            snoreDbBuff.setExtension(dBSnoreDbBuff.getExtension());
            arrayList.add(snoreDbBuff);
        }
        return arrayList;
    }

    @Nullable
    public final List<SnoreDbFileInfo> I(@Nullable List<? extends DBSnoreDbFileInfo> list) {
        List<? extends DBSnoreDbFileInfo> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSnoreDbFileInfo dBSnoreDbFileInfo : list) {
            SnoreDbFileInfo snoreDbFileInfo = new SnoreDbFileInfo();
            snoreDbFileInfo.setSsoid(dBSnoreDbFileInfo.getSsoid());
            snoreDbFileInfo.setDate(dBSnoreDbFileInfo.getDate());
            snoreDbFileInfo.setTimezone(dBSnoreDbFileInfo.getTimezone());
            snoreDbFileInfo.setFileName(dBSnoreDbFileInfo.getFileName());
            snoreDbFileInfo.setFilePath(dBSnoreDbFileInfo.getFilePath());
            snoreDbFileInfo.setClientFileId(dBSnoreDbFileInfo.getClientFileId());
            snoreDbFileInfo.setSnoreDbStartTimestamp(dBSnoreDbFileInfo.getSnoreDbStartTimestamp());
            snoreDbFileInfo.setSnoreDbEndTimestamp(dBSnoreDbFileInfo.getSnoreDbEndTimestamp());
            snoreDbFileInfo.setFileType(dBSnoreDbFileInfo.getFileType());
            snoreDbFileInfo.setFileSource(dBSnoreDbFileInfo.getFileSource());
            snoreDbFileInfo.setVersion(dBSnoreDbFileInfo.getVersion());
            snoreDbFileInfo.setExtension(dBSnoreDbFileInfo.getExtension());
            arrayList.add(snoreDbFileInfo);
        }
        return arrayList;
    }

    @Nullable
    public final List<SnoreEnvNoise> J(@Nullable List<? extends DBSnoreEnvNoise> list) {
        List<? extends DBSnoreEnvNoise> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSnoreEnvNoise dBSnoreEnvNoise : list) {
            SnoreEnvNoise snoreEnvNoise = new SnoreEnvNoise();
            snoreEnvNoise.setSsoid(dBSnoreEnvNoise.getSsoid());
            snoreEnvNoise.setDeviceUniqueId(dBSnoreEnvNoise.getDeviceUniqueId());
            snoreEnvNoise.setClientId(dBSnoreEnvNoise.getClientId());
            snoreEnvNoise.setRecordStartTimestamp(dBSnoreEnvNoise.getRecordStartTimestamp());
            snoreEnvNoise.setRecordEndTimestamp(dBSnoreEnvNoise.getRecordEndTimestamp());
            snoreEnvNoise.setDataTimestamp(dBSnoreEnvNoise.getDataTimestamp());
            snoreEnvNoise.setValue(dBSnoreEnvNoise.getValue());
            arrayList.add(snoreEnvNoise);
        }
        return arrayList;
    }

    @Nullable
    public final List<BloodOxygenSaturation> K(@Nullable List<? extends DBBloodOxygenSaturation> list) {
        List<? extends DBBloodOxygenSaturation> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBBloodOxygenSaturation dBBloodOxygenSaturation : list) {
            BloodOxygenSaturation bloodOxygenSaturation = new BloodOxygenSaturation();
            bloodOxygenSaturation.setSsoid(dBBloodOxygenSaturation.getSsoid());
            bloodOxygenSaturation.setDeviceUniqueId(dBBloodOxygenSaturation.getDeviceUniqueId());
            bloodOxygenSaturation.setDataCreatedTimestamp(dBBloodOxygenSaturation.getDataCreatedTimestamp());
            bloodOxygenSaturation.setBloodOxygenSaturationType(dBBloodOxygenSaturation.getBloodOxygenSaturationType());
            bloodOxygenSaturation.setBloodOxygenSaturationValue(dBBloodOxygenSaturation.getBloodOxygenSaturationValue());
            bloodOxygenSaturation.setDisplay(dBBloodOxygenSaturation.getDisplay());
            bloodOxygenSaturation.setSyncStatus(dBBloodOxygenSaturation.getSyncStatus());
            arrayList.add(bloodOxygenSaturation);
        }
        return arrayList;
    }

    @Nullable
    public final List<BloodOxygenSaturationDataStat> L(@Nullable List<? extends DBBloodOxygenSaturationDataStat> list) {
        List<? extends DBBloodOxygenSaturationDataStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat : list) {
            BloodOxygenSaturationDataStat bloodOxygenSaturationDataStat = new BloodOxygenSaturationDataStat();
            bloodOxygenSaturationDataStat.setSsoid(dBBloodOxygenSaturationDataStat.getSsoid());
            bloodOxygenSaturationDataStat.setDeviceUniqueId(dBBloodOxygenSaturationDataStat.getDeviceUniqueId());
            bloodOxygenSaturationDataStat.setDate(dBBloodOxygenSaturationDataStat.getDate());
            bloodOxygenSaturationDataStat.setTimezone(dBBloodOxygenSaturationDataStat.getTimezone());
            bloodOxygenSaturationDataStat.setMaxBloodOxygenSaturation(dBBloodOxygenSaturationDataStat.getMaxBloodOxygenSaturation());
            bloodOxygenSaturationDataStat.setMinBloodOxygenSaturation(dBBloodOxygenSaturationDataStat.getMinBloodOxygenSaturation());
            bloodOxygenSaturationDataStat.setAverageBloodOxygenSaturation(dBBloodOxygenSaturationDataStat.getAverageBloodOxygenSaturation());
            bloodOxygenSaturationDataStat.setBloodOxygenSaturationDrop(dBBloodOxygenSaturationDataStat.getBloodOxygenSaturationDrop());
            bloodOxygenSaturationDataStat.setLowBloodOxygenSaturationTotalTime(dBBloodOxygenSaturationDataStat.getLowBloodOxygenSaturationTotalTime());
            bloodOxygenSaturationDataStat.setLowBloodOxygenSaturationDay(dBBloodOxygenSaturationDataStat.getLowBloodOxygenSaturationDay());
            bloodOxygenSaturationDataStat.setMetadata(dBBloodOxygenSaturationDataStat.getMetadata());
            bloodOxygenSaturationDataStat.setSyncStatus(dBBloodOxygenSaturationDataStat.getSyncStatus());
            arrayList.add(bloodOxygenSaturationDataStat);
        }
        return arrayList;
    }

    @Nullable
    public final List<Spo2Warning> M(@Nullable List<? extends DBSpo2Warning> list) {
        List<? extends DBSpo2Warning> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSpo2Warning dBSpo2Warning : list) {
            Spo2Warning spo2Warning = new Spo2Warning();
            spo2Warning.setSsoid(dBSpo2Warning.getSsoid());
            spo2Warning.setDeviceUniqueId(dBSpo2Warning.getDeviceUniqueId());
            Integer lowestValue = dBSpo2Warning.getLowestValue();
            Intrinsics.checkNotNullExpressionValue(lowestValue, "getLowestValue(...)");
            spo2Warning.setLowestValue(lowestValue.intValue());
            Integer highestValue = dBSpo2Warning.getHighestValue();
            Intrinsics.checkNotNullExpressionValue(highestValue, "getHighestValue(...)");
            spo2Warning.setHighestValue(highestValue.intValue());
            spo2Warning.setStartTimestamp(dBSpo2Warning.getStartTimestamp());
            spo2Warning.setEndTimestamp(dBSpo2Warning.getEndTimestamp());
            arrayList.add(spo2Warning);
        }
        return arrayList;
    }

    @Nullable
    public final List<SportDataStat> N(@Nullable List<? extends DBSportDataStat> list) {
        List<? extends DBSportDataStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSportDataStat dBSportDataStat : list) {
            SportDataStat sportDataStat = new SportDataStat();
            sportDataStat.setSsoid(dBSportDataStat.getSsoid());
            sportDataStat.setDeviceUniqueId(dBSportDataStat.getDeviceUniqueId());
            sportDataStat.setDate(dBSportDataStat.getDate());
            sportDataStat.setSportMode(dBSportDataStat.getSportMode());
            sportDataStat.setTotalSteps(dBSportDataStat.getTotalSteps());
            sportDataStat.setTotalDistance(dBSportDataStat.getTotalDistance());
            sportDataStat.setTotalCalories(dBSportDataStat.getTotalCalories());
            sportDataStat.setTotalAltitudeOffset(dBSportDataStat.getTotalAltitudeOffset());
            sportDataStat.setTotalDuration(dBSportDataStat.getTotalDuration());
            sportDataStat.setTotalWorkoutMinutes(dBSportDataStat.getTotalWorkoutMinutes());
            sportDataStat.setTotalFragmentedWorkoutCount(dBSportDataStat.getTotalFragmentedWorkoutCount());
            sportDataStat.setTotalMoveAboutTimes(dBSportDataStat.getTotalMoveAboutTimes());
            sportDataStat.setTotalAmountOfExercise(dBSportDataStat.getTotalAmountOfExercise());
            sportDataStat.setSyncStatus(dBSportDataStat.getSyncStatus());
            sportDataStat.setTimezone(dBSportDataStat.getTimezone());
            sportDataStat.setCurrentDayStepsGoal(dBSportDataStat.getCurrentDayStepsGoal());
            sportDataStat.setStepsGoalComplete(dBSportDataStat.getStepsGoalComplete());
            sportDataStat.setCurrentDayCaloriesGoal(dBSportDataStat.getCurrentDayCaloriesGoal());
            sportDataStat.setCaloriesGoalComplete(dBSportDataStat.getCaloriesGoalComplete());
            if (dBSportDataStat.getCurrentDayWorkoutGoal() == 0) {
                sportDataStat.setCurrentDayWorkoutGoal(Integer.parseInt(UserGoalInfo.WORKOUT_GOAL_DEFAULT));
            } else {
                sportDataStat.setCurrentDayWorkoutGoal(dBSportDataStat.getCurrentDayWorkoutGoal());
            }
            sportDataStat.setWorkoutGoalComplete(dBSportDataStat.getWorkoutGoalComplete());
            if (dBSportDataStat.getCurrentDayMoveAboutTimesGoal() == 0) {
                sportDataStat.setCurrentDayMoveAboutTimesGoal(Integer.parseInt(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT));
            } else {
                sportDataStat.setCurrentDayMoveAboutTimesGoal(dBSportDataStat.getCurrentDayMoveAboutTimesGoal());
            }
            sportDataStat.setMoveAboutTimesGoalComplete(dBSportDataStat.getMoveAboutTimesGoalComplete());
            sportDataStat.setDayGoalComplete(dBSportDataStat.getDayGoalComplete());
            sportDataStat.setSedentaryTotalDuration(dBSportDataStat.getSedentaryTotalDuration());
            sportDataStat.setSedentaryCounts(dBSportDataStat.getSedentaryCounts());
            sportDataStat.setTotalStaticCal(dBSportDataStat.getTotalStaticCal());
            sportDataStat.setUpdateTimestamp(dBSportDataStat.getUpdateTimestamp());
            sportDataStat.setMjkTotalCaloriesGoal(dBSportDataStat.getMjkTotalCaloriesGoal());
            sportDataStat.setMjkIntakeCaloriesGoal(dBSportDataStat.getMjkIntakeCaloriesGoal());
            sportDataStat.setStaticCalSource(dBSportDataStat.getStaticCalSource());
            sportDataStat.setExtension(dBSportDataStat.getExtension());
            arrayList.add(sportDataStat);
        }
        return arrayList;
    }

    @Nullable
    public final List<SportDataDetail> O(@Nullable List<? extends DBSportDataDetail> list) {
        List<? extends DBSportDataDetail> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSportDataDetail dBSportDataDetail : list) {
            SportDataDetail sportDataDetail = new SportDataDetail();
            sportDataDetail.setSsoid(dBSportDataDetail.getSsoid());
            sportDataDetail.setDeviceUniqueId(dBSportDataDetail.getDeviceUniqueId());
            sportDataDetail.setDeviceType(dBSportDataDetail.getDeviceType());
            sportDataDetail.setStartTimestamp(dBSportDataDetail.getStartTimestamp());
            sportDataDetail.setEndTimestamp(dBSportDataDetail.getEndTimestamp());
            sportDataDetail.setSportMode(dBSportDataDetail.getSportMode());
            sportDataDetail.setSteps(dBSportDataDetail.getSteps());
            sportDataDetail.setDistance(dBSportDataDetail.getDistance());
            sportDataDetail.setCalories(dBSportDataDetail.getCalories());
            sportDataDetail.setAltitudeOffset(dBSportDataDetail.getAltitudeOffset());
            sportDataDetail.setWorkout(dBSportDataDetail.getWorkout());
            sportDataDetail.setSyncStatus(dBSportDataDetail.getSyncStatus());
            sportDataDetail.setDisplay(dBSportDataDetail.getDisplay());
            sportDataDetail.setTimezone(dBSportDataDetail.getTimezone());
            sportDataDetail.setSedentaryState(dBSportDataDetail.getSedentaryState());
            sportDataDetail.setAmountOfExercise(dBSportDataDetail.getAmountOfExercise());
            arrayList.add(sportDataDetail);
        }
        return arrayList;
    }

    @Nullable
    public final List<Stress> P(@Nullable List<? extends DBStress> list) {
        List<? extends DBStress> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBStress dBStress : list) {
            Stress stress = new Stress();
            stress.setSsoid(dBStress.getSsoid());
            stress.setDeviceUniqueId(dBStress.getDeviceUniqueId());
            stress.setDeviceName(dBStress.getDeviceName());
            stress.setDataCreatedTimestamp(dBStress.getDataCreatedTimestamp());
            stress.setStressType(dBStress.getStressType());
            stress.setStressValue(dBStress.getStressValue());
            stress.setDisplay(dBStress.getDisplay());
            stress.setSyncStatus(dBStress.getSyncStatus());
            stress.setSdnn(dBStress.getSdnn());
            stress.setRmssd(dBStress.getRmssd());
            arrayList.add(stress);
        }
        return arrayList;
    }

    @Nullable
    public final List<StressDataStat> Q(@Nullable List<? extends DBStressDataStat> list) {
        List<? extends DBStressDataStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBStressDataStat dBStressDataStat : list) {
            StressDataStat stressDataStat = new StressDataStat();
            stressDataStat.setSsoid(dBStressDataStat.getSsoid());
            stressDataStat.setDeviceUniqueId(dBStressDataStat.getDeviceUniqueId());
            stressDataStat.setDate(dBStressDataStat.getDate());
            stressDataStat.setTimezone(dBStressDataStat.getTimezone());
            stressDataStat.setMaxStress(dBStressDataStat.getMaxStress());
            stressDataStat.setMinStress(dBStressDataStat.getMinStress());
            stressDataStat.setAverageStress(dBStressDataStat.getAverageStress());
            stressDataStat.setMaxStressTimeStamp(dBStressDataStat.getMaxStressTimestamp());
            stressDataStat.setRelaxStressTotalTime(dBStressDataStat.getRelaxStressTotalTime());
            stressDataStat.setNormalStressTotalTime(dBStressDataStat.getNormalStressTotalTime());
            stressDataStat.setMiddleStressTotalTime(dBStressDataStat.getMiddleStressTotalTime());
            stressDataStat.setHighStressTotalTime(dBStressDataStat.getHighStressTotalTime());
            stressDataStat.setMetadata(dBStressDataStat.getMetadata());
            stressDataStat.setSyncStatus(dBStressDataStat.getSyncStatus());
            arrayList.add(stressDataStat);
        }
        return arrayList;
    }

    @Nullable
    public final List<FitCourse> R(@Nullable List<? extends DBThirdPartFitCourse> list) {
        List<? extends DBThirdPartFitCourse> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBThirdPartFitCourse dBThirdPartFitCourse : list) {
            FitCourse fitCourse = new FitCourse();
            fitCourse.setSsoid(dBThirdPartFitCourse.getSsoid());
            fitCourse.setCourseId(dBThirdPartFitCourse.getCourseId());
            fitCourse.setCourseSource(dBThirdPartFitCourse.getCourseSource());
            fitCourse.setCourseName(dBThirdPartFitCourse.getCourseName());
            fitCourse.setCourseDetail(dBThirdPartFitCourse.getCourseDetail());
            fitCourse.setTotalDuration(dBThirdPartFitCourse.getTotalDuration());
            fitCourse.setTotalCalorie(dBThirdPartFitCourse.getTotalCalorie());
            fitCourse.setLastTrainTime(dBThirdPartFitCourse.getLastTrainTime());
            fitCourse.setFinishNumber(dBThirdPartFitCourse.getFinishNumber());
            fitCourse.setSportMode(dBThirdPartFitCourse.getSportMode());
            fitCourse.setDifficultyLevel(dBThirdPartFitCourse.getDifficultyLevel());
            fitCourse.setTheoryCalorie(dBThirdPartFitCourse.getTheoryCalorie());
            fitCourse.setTheoryDuration(dBThirdPartFitCourse.getTheoryDuration());
            fitCourse.setImageUrlThumb(dBThirdPartFitCourse.getImageUrlThumb());
            fitCourse.setExtension(dBThirdPartFitCourse.getExtension());
            fitCourse.setJoinTime(dBThirdPartFitCourse.getJoinTime());
            arrayList.add(fitCourse);
        }
        return arrayList;
    }

    @Nullable
    public final ThirdSportImportRecord S(@Nullable DBThirdSportImportRecord dbData) {
        if (dbData == null) {
            return null;
        }
        ThirdSportImportRecord thirdSportImportRecord = new ThirdSportImportRecord(null, null, null, null, null, null, null, 0L, 255, null);
        thirdSportImportRecord.setSsoid(dbData.getSsoid());
        List<String> listD = nk8.d(dbData.getSportClientIdList(), String.class);
        if (listD == null) {
            listD = CollectionsKt.emptyList();
        }
        thirdSportImportRecord.setSportClientIdList(listD);
        thirdSportImportRecord.setFileName(dbData.getFileName());
        thirdSportImportRecord.setFileSize(dbData.getFileSize());
        thirdSportImportRecord.setFileSource(dbData.getFileSource());
        thirdSportImportRecord.setBatchId(dbData.getBatchId());
        thirdSportImportRecord.setFileType(dbData.getFileType());
        thirdSportImportRecord.setOperationTime(dbData.getOperationTime());
        return thirdSportImportRecord;
    }

    @Nullable
    public final List<ThirdSportImportRecord> T(@Nullable List<DBThirdSportImportRecord> list) {
        List<DBThirdSportImportRecord> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<DBThirdSportImportRecord> it = list.iterator();
        while (it.hasNext()) {
            ThirdSportImportRecord thirdSportImportRecordS = S(it.next());
            if (thirdSportImportRecordS != null) {
                arrayList.add(thirdSportImportRecordS);
            }
        }
        return arrayList;
    }

    @Nullable
    public final List<TrackMetadataStat> U(@Nullable List<? extends DBTrackMetadata> list) {
        List<? extends DBTrackMetadata> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBTrackMetadata dBTrackMetadata : list) {
            TrackMetadataStat trackMetadataStat = new TrackMetadataStat();
            trackMetadataStat.setAvgPace(dBTrackMetadata.getAvgPace());
            trackMetadataStat.setBestPace(dBTrackMetadata.getBestPace());
            trackMetadataStat.setAvgHR(dBTrackMetadata.getAvgHR());
            trackMetadataStat.setMaxHR(dBTrackMetadata.getMaxHR());
            trackMetadataStat.setMinHR(dBTrackMetadata.getMinHR());
            trackMetadataStat.setAvgStepRate(dBTrackMetadata.getAvgStepRate());
            trackMetadataStat.setBestStepRate(dBTrackMetadata.getBestStepRate());
            trackMetadataStat.setTotalDistance(dBTrackMetadata.getTotalDistance());
            trackMetadataStat.setTotalCalories(dBTrackMetadata.getTotalCalories());
            trackMetadataStat.setTotalSteps(dBTrackMetadata.getTotalSteps());
            trackMetadataStat.setTotalTime(dBTrackMetadata.getTotalTime());
            trackMetadataStat.setTotalAltitudeOffset(dBTrackMetadata.getTotalClimb());
            trackMetadataStat.setSportName(dBTrackMetadata.getSportName());
            trackMetadataStat.setAbnormalTrack(dBTrackMetadata.getAbnormalTrack());
            trackMetadataStat.setMaxVo2(dBTrackMetadata.getMaxVo2());
            trackMetadataStat.setSsoid(dBTrackMetadata.getSsoid());
            trackMetadataStat.setSportMode(dBTrackMetadata.getSportMode());
            trackMetadataStat.setDeviceUniqueId(dBTrackMetadata.getDeviceUniqueId());
            trackMetadataStat.setDeviceCategory(dBTrackMetadata.getDeviceCategory());
            trackMetadataStat.setStartTimestamp(dBTrackMetadata.getStartTimestamp());
            trackMetadataStat.setEndTimestamp(dBTrackMetadata.getEndTimestamp());
            trackMetadataStat.setClientDataId(dBTrackMetadata.getClientDataId());
            trackMetadataStat.setDate(dBTrackMetadata.getDate());
            trackMetadataStat.setTimezone(dBTrackMetadata.getTimezone());
            trackMetadataStat.setRunExtra(dBTrackMetadata.getRunExtra());
            trackMetadataStat.setStrengthTrainingExtra(dBTrackMetadata.getStrengthTrainingExtra());
            String extension = dBTrackMetadata.getExtension();
            if (extension == null && dBTrackMetadata.getSportMode() == 290) {
                trackMetadataStat.setExtension("0");
            } else {
                try {
                    String extension2 = dBTrackMetadata.getExtension();
                    Intrinsics.checkNotNullExpressionValue(extension2, "getExtension(...)");
                    if (Integer.parseInt(extension2) >= 0) {
                        trackMetadataStat.setExtension(extension);
                    }
                } catch (Exception unused) {
                }
            }
            arrayList.add(trackMetadataStat);
        }
        return arrayList;
    }

    @Nullable
    public final List<TypicalFragmentBean> V(@Nullable List<? extends DBTypicalFragment> list) {
        List<? extends DBTypicalFragment> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBTypicalFragment dBTypicalFragment : list) {
            TypicalFragmentBean typicalFragmentBean = new TypicalFragmentBean();
            typicalFragmentBean.setSsoid(dBTypicalFragment.getSsoid());
            typicalFragmentBean.setDate(dBTypicalFragment.getDate());
            typicalFragmentBean.setTimezone(dBTypicalFragment.getTimezone());
            typicalFragmentBean.setSnoreBeginUnix(dBTypicalFragment.getSnoreBeginUnix());
            typicalFragmentBean.setSnoreEndUnix(dBTypicalFragment.getSnoreEndUnix());
            typicalFragmentBean.setSpo2BeginTime(dBTypicalFragment.getSpo2BeginUnix());
            typicalFragmentBean.setSpo2EndTime(dBTypicalFragment.getSpo2EndUnix());
            typicalFragmentBean.setMode(dBTypicalFragment.getMode());
            typicalFragmentBean.setWeighted(dBTypicalFragment.getWeighted());
            typicalFragmentBean.setSnoreNum(dBTypicalFragment.getSnoreNum());
            typicalFragmentBean.setSnoreMaxDb(dBTypicalFragment.getSnoreMaxDb());
            typicalFragmentBean.setSnoreMinDb(dBTypicalFragment.getSnoreMinDb());
            typicalFragmentBean.setSource(dBTypicalFragment.getSource());
            arrayList.add(typicalFragmentBean);
        }
        return arrayList;
    }

    @Nullable
    public final WeightBodyFat W(@Nullable DBWeightBodyFat dbData) {
        if (dbData == null) {
            return null;
        }
        WeightBodyFat weightBodyFat = new WeightBodyFat();
        weightBodyFat.setSsoid(dbData.getSsoid());
        weightBodyFat.setDeviceUniqueId(dbData.getDeviceUniqueId());
        weightBodyFat.setSn(dbData.getSn());
        weightBodyFat.setOpenId(dbData.getOpenId());
        weightBodyFat.setBindChannel(dbData.getBindChannel());
        weightBodyFat.setResistance(dbData.getResistance());
        weightBodyFat.setSubAccount(dbData.getSubAccount());
        weightBodyFat.setUserTagId(dbData.getUserTagId());
        weightBodyFat.setOldUserTagId(dbData.getOldUserTagId());
        weightBodyFat.setWeightId(dbData.getWeightId());
        weightBodyFat.setWeightStatus(String.valueOf(dbData.getWeightStatus()));
        weightBodyFat.setWeight(dbData.getWeight());
        weightBodyFat.setBmi(dbData.getBmi());
        weightBodyFat.setMeasurementTime(dbData.getMeasurementTime());
        weightBodyFat.setBodyStyleText(dbData.getBodyStyleText());
        weightBodyFat.setBodyAdviceText(dbData.getBodyAdviceText());
        weightBodyFat.setModifiedTime(dbData.getModifiedTime());
        return weightBodyFat;
    }

    @Nullable
    public final List<WeightBodyFat> X(@Nullable List<? extends DBWeightBodyFat> list) {
        List<? extends DBWeightBodyFat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBWeightBodyFat dBWeightBodyFat : list) {
            WeightBodyFat weightBodyFat = new WeightBodyFat();
            weightBodyFat.setSsoid(dBWeightBodyFat.getSsoid());
            weightBodyFat.setDeviceUniqueId(dBWeightBodyFat.getDeviceUniqueId());
            weightBodyFat.setSn(dBWeightBodyFat.getSn());
            weightBodyFat.setOpenId(dBWeightBodyFat.getOpenId());
            weightBodyFat.setBindChannel(dBWeightBodyFat.getBindChannel());
            weightBodyFat.setResistance(dBWeightBodyFat.getResistance());
            weightBodyFat.setSubAccount(dBWeightBodyFat.getSubAccount());
            weightBodyFat.setUserTagId(dBWeightBodyFat.getUserTagId());
            weightBodyFat.setOldUserTagId(dBWeightBodyFat.getOldUserTagId());
            weightBodyFat.setWeightId(dBWeightBodyFat.getWeightId());
            weightBodyFat.setWeightStatus(String.valueOf(dBWeightBodyFat.getWeightStatus()));
            weightBodyFat.setWeight(dBWeightBodyFat.getWeight());
            weightBodyFat.setBmi(dBWeightBodyFat.getBmi());
            weightBodyFat.setMeasurementTime(dBWeightBodyFat.getMeasurementTime());
            weightBodyFat.setBodyStyleText(dBWeightBodyFat.getBodyStyleText());
            weightBodyFat.setBodyAdviceText(dBWeightBodyFat.getBodyAdviceText());
            weightBodyFat.setModifiedTime(dBWeightBodyFat.getModifiedTime());
            arrayList.add(weightBodyFat);
        }
        return arrayList;
    }

    @Nullable
    public final WeightGoal Y(@Nullable DBWeightGoal dbData) {
        if (dbData == null) {
            return null;
        }
        WeightGoal weightGoal = new WeightGoal(null, null, 0L, 0, 0, 0L, 0L, 0, 0, 0, 0L, 0, 0L, 8191, null);
        weightGoal.setSsoid(dbData.getSsoid());
        weightGoal.setUserTagId(dbData.getUserTagId());
        weightGoal.setEffectiveDate(dbData.getEffectiveDate());
        weightGoal.setInitialWeightG(dbData.getInitialWeightG());
        weightGoal.setTargetWeightG(dbData.getTargetWeightG());
        weightGoal.setExpectedAchieveDate(dbData.getExpectedAchieveDate());
        weightGoal.setCreatedAt(dbData.getCreatedAt());
        weightGoal.setGoalDirection(dbData.getGoalDirection());
        weightGoal.setLatestWeightG(dbData.getLatestWeightG());
        weightGoal.setLatestWeightTimestamp(dbData.getLatestWeightTimestamp());
        weightGoal.setState(dbData.getState());
        weightGoal.setActualEndDate(dbData.getActualEndDate());
        return weightGoal;
    }

    @Nullable
    public final List<WeightGoal> Z(@Nullable List<DBWeightGoal> list) {
        List<DBWeightGoal> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<DBWeightGoal> it = list.iterator();
        while (it.hasNext()) {
            WeightGoal weightGoalY = Y(it.next());
            if (weightGoalY != null) {
                arrayList.add(weightGoalY);
            }
        }
        return arrayList;
    }

    @Nullable
    public final List<DBThirdSportImportRecord> a(@Nullable List<ThirdSportImportRecord> list) {
        List<ThirdSportImportRecord> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ThirdSportImportRecord thirdSportImportRecord : list) {
            DBThirdSportImportRecord dBThirdSportImportRecord = new DBThirdSportImportRecord(null, null, null, null, null, null, null, 0L, 0, 511, null);
            dBThirdSportImportRecord.setSsoid(thirdSportImportRecord.getSsoid());
            String strG = nk8.g(thirdSportImportRecord.getSportClientIdList());
            Intrinsics.checkNotNullExpressionValue(strG, "toJson(...)");
            dBThirdSportImportRecord.setSportClientIdList(strG);
            dBThirdSportImportRecord.setFileName(thirdSportImportRecord.getFileName());
            dBThirdSportImportRecord.setFileSize(thirdSportImportRecord.getFileSize());
            dBThirdSportImportRecord.setFileSource(thirdSportImportRecord.getFileSource());
            dBThirdSportImportRecord.setBatchId(thirdSportImportRecord.getBatchId());
            String fileType = thirdSportImportRecord.getFileType();
            if (fileType == null) {
                fileType = "";
            }
            dBThirdSportImportRecord.setFileType(fileType);
            dBThirdSportImportRecord.setOperationTime(thirdSportImportRecord.getOperationTime());
            arrayList.add(dBThirdSportImportRecord);
        }
        return arrayList;
    }

    @Nullable
    public final List<DBWeightGoal> b(@Nullable List<WeightGoal> list) {
        List<WeightGoal> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (WeightGoal weightGoal : list) {
            DBWeightGoal dBWeightGoal = new DBWeightGoal();
            dBWeightGoal.setSsoid(weightGoal.getSsoid());
            dBWeightGoal.setUserTagId(weightGoal.getUserTagId());
            dBWeightGoal.setEffectiveDate(weightGoal.getEffectiveDate());
            dBWeightGoal.setInitialWeightG(weightGoal.getInitialWeightG());
            dBWeightGoal.setTargetWeightG(weightGoal.getTargetWeightG());
            dBWeightGoal.setExpectedAchieveDate(weightGoal.getExpectedAchieveDate());
            dBWeightGoal.setCreatedAt(weightGoal.getCreatedAt());
            dBWeightGoal.setGoalDirection(weightGoal.getGoalDirection());
            dBWeightGoal.setLatestWeightG(weightGoal.getLatestWeightG());
            dBWeightGoal.setLatestWeightTimestamp(weightGoal.getLatestWeightTimestamp());
            dBWeightGoal.setState(weightGoal.getState());
            dBWeightGoal.setActualEndDate(weightGoal.getActualEndDate());
            arrayList.add(dBWeightGoal);
        }
        return arrayList;
    }

    @Nullable
    public final List<DBWeightBodyFat> c(@Nullable List<? extends WeightBodyFat> list) {
        List<? extends WeightBodyFat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (WeightBodyFat weightBodyFat : list) {
            DBWeightBodyFat dBWeightBodyFat = new DBWeightBodyFat();
            String ssoid = weightBodyFat.getSsoid();
            String str = "";
            if (ssoid == null) {
                ssoid = "";
            }
            dBWeightBodyFat.setSsoid(ssoid);
            String deviceUniqueId = weightBodyFat.getDeviceUniqueId();
            if (deviceUniqueId == null) {
                deviceUniqueId = "";
            }
            dBWeightBodyFat.setDeviceUniqueId(deviceUniqueId);
            dBWeightBodyFat.setSn(weightBodyFat.getSn());
            dBWeightBodyFat.setOpenId(weightBodyFat.getOpenId());
            dBWeightBodyFat.setBindChannel(weightBodyFat.getBindChannel());
            dBWeightBodyFat.setResistance(weightBodyFat.getResistance());
            dBWeightBodyFat.setSubAccount(weightBodyFat.getSubAccount());
            String userTagId = weightBodyFat.getUserTagId();
            if (userTagId == null) {
                userTagId = "";
            }
            dBWeightBodyFat.setUserTagId(userTagId);
            String oldUserTagId = weightBodyFat.getOldUserTagId();
            if (oldUserTagId == null) {
                oldUserTagId = "";
            }
            dBWeightBodyFat.setOldUserTagId(oldUserTagId);
            String weightId = weightBodyFat.getWeightId();
            if (weightId != null) {
                str = weightId;
            }
            dBWeightBodyFat.setWeightId(str);
            dBWeightBodyFat.setWeightStatus(cgl.y(weightBodyFat.getWeightStatus()));
            dBWeightBodyFat.setWeight(weightBodyFat.getWeight());
            dBWeightBodyFat.setBmi(weightBodyFat.getBmi());
            dBWeightBodyFat.setMeasurementTime(weightBodyFat.getMeasurementTime());
            dBWeightBodyFat.setBodyStyleText(weightBodyFat.getBodyStyleText());
            dBWeightBodyFat.setBodyAdviceText(weightBodyFat.getBodyAdviceText());
            dBWeightBodyFat.setModifiedTime(weightBodyFat.getModifiedTime());
            arrayList.add(dBWeightBodyFat);
        }
        return arrayList;
    }

    @Nullable
    public final List<AssessmentRecord> d(@Nullable List<DBAssessmentRecord> list) {
        List<DBAssessmentRecord> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBAssessmentRecord dBAssessmentRecord : list) {
            AssessmentRecord assessmentRecord = new AssessmentRecord();
            assessmentRecord.setSsoid(dBAssessmentRecord.getSsoid());
            assessmentRecord.setDeviceUniqueId(dBAssessmentRecord.getDeviceUniqueId());
            assessmentRecord.setStartTimestamp(dBAssessmentRecord.getStartTimestamp());
            assessmentRecord.setEndTimestamp(dBAssessmentRecord.getEndTimestamp());
            assessmentRecord.setHeartRate(dBAssessmentRecord.getHeartRate());
            assessmentRecord.setStress(dBAssessmentRecord.getStress());
            assessmentRecord.setSpo2(dBAssessmentRecord.getSpo2());
            assessmentRecord.setEcgId(dBAssessmentRecord.getEcgId());
            assessmentRecord.setEcgDiagnosisResults(dBAssessmentRecord.getEcgDiagnosisResults());
            assessmentRecord.setDegreeVascularElasticity(dBAssessmentRecord.getDegreeVascularElasticity());
            assessmentRecord.setPwv(dBAssessmentRecord.getPwv());
            assessmentRecord.setPwvId(dBAssessmentRecord.getPwvId());
            assessmentRecord.setValidMeasurementItems(dBAssessmentRecord.getValidMeasurementItems());
            assessmentRecord.setTotalMeasurementItems(dBAssessmentRecord.getTotalMeasurementItems());
            assessmentRecord.setFocusMeasurementItems(dBAssessmentRecord.getFocusMeasurementItems());
            assessmentRecord.setVersion(dBAssessmentRecord.getVersion());
            assessmentRecord.setExtra(dBAssessmentRecord.getExtra());
            assessmentRecord.setDel(dBAssessmentRecord.getDel());
            assessmentRecord.setUserBodyInfo(dBAssessmentRecord.getUserBodyInfo());
            assessmentRecord.setWristTemperatureInfo(dBAssessmentRecord.getWristTemperatureInfo());
            assessmentRecord.setSingleSleepInfo(dBAssessmentRecord.getSingleSleepInfo());
            assessmentRecord.setSingleOsaInfo(dBAssessmentRecord.getSingleOsaInfo());
            assessmentRecord.setSleepCrossAnalysis(dBAssessmentRecord.getSleepCrossAnalysis());
            assessmentRecord.setTempCrossAnalysis(dBAssessmentRecord.getTempCrossAnalysis());
            assessmentRecord.setSnoreAnalysis(dBAssessmentRecord.getSnoreAnalysis());
            assessmentRecord.setScoreAnalysis(dBAssessmentRecord.getScoreAnalysis());
            assessmentRecord.setCardioHistoryInfo(dBAssessmentRecord.getCardioHistoryInfo());
            assessmentRecord.setVascularAgeInfo(dBAssessmentRecord.getVascularAgeInfo());
            assessmentRecord.setBloodPressureInfo(dBAssessmentRecord.getBloodPressureInfo());
            assessmentRecord.setBodyRecoveryInfo(dBAssessmentRecord.getBodyRecoveryInfo());
            assessmentRecord.setHrvInfo(dBAssessmentRecord.getHrvInfo());
            arrayList.add(assessmentRecord);
        }
        return arrayList;
    }

    @Nullable
    public final List<BloodPressure> e(@Nullable List<? extends DBBloodPressure> list) {
        List<? extends DBBloodPressure> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBBloodPressure dBBloodPressure : list) {
            BloodPressure bloodPressure = new BloodPressure();
            bloodPressure.setSsoid(dBBloodPressure.getSsoid());
            bloodPressure.setManufacturer(dBBloodPressure.getManufacturer());
            bloodPressure.setModel(dBBloodPressure.getModel());
            bloodPressure.setDeviceUniqueId(dBBloodPressure.getDeviceUniqueId());
            bloodPressure.setMeasureTimestamp(dBBloodPressure.getMeasureTimestamp());
            bloodPressure.setBpType(dBBloodPressure.getBpType());
            bloodPressure.setSystolic(dBBloodPressure.getSystolic());
            bloodPressure.setDiastolic(dBBloodPressure.getDiastolic());
            bloodPressure.setPulse(dBBloodPressure.getPulse());
            bloodPressure.setArrhythmiaFlg(dBBloodPressure.getArrhythmiaFlg());
            bloodPressure.setBmFlg(dBBloodPressure.getBmFlg());
            bloodPressure.setCwsFlg(dBBloodPressure.getCwsFlg());
            bloodPressure.setEvaluation(dBBloodPressure.getEvaluation());
            bloodPressure.setDisplay(dBBloodPressure.getDisplay());
            arrayList.add(bloodPressure);
        }
        return arrayList;
    }

    @Nullable
    public final List<BloodPressureStat> f(@Nullable List<? extends DBBloodPressureStat> list) {
        List<? extends DBBloodPressureStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBBloodPressureStat dBBloodPressureStat : list) {
            BloodPressureStat bloodPressureStat = new BloodPressureStat();
            bloodPressureStat.setSsoid(dBBloodPressureStat.getSsoid());
            bloodPressureStat.setDate(dBBloodPressureStat.getDate());
            bloodPressureStat.setBpType(dBBloodPressureStat.getBpType());
            bloodPressureStat.setMaxSystolic(dBBloodPressureStat.getMaxSystolic());
            bloodPressureStat.setMinSystolic(dBBloodPressureStat.getMinSystolic());
            bloodPressureStat.setMaxDiastolic(dBBloodPressureStat.getMaxDiastolic());
            bloodPressureStat.setMinDiastolic(dBBloodPressureStat.getMinDiastolic());
            bloodPressureStat.setHighTimes(dBBloodPressureStat.getHighTimes());
            bloodPressureStat.setLowTimes(dBBloodPressureStat.getLowTimes());
            bloodPressureStat.setSevereHypertensionTimes(dBBloodPressureStat.getSevereHypertensionTimes());
            bloodPressureStat.setModerateHypertensionTimes(dBBloodPressureStat.getModerateHypertensionTimes());
            bloodPressureStat.setMildHypertensionTimes(dBBloodPressureStat.getMildHypertensionTimes());
            bloodPressureStat.setHighNormalTimes(dBBloodPressureStat.getHighNormalTimes());
            bloodPressureStat.setNormalTimes(dBBloodPressureStat.getNormalTimes());
            bloodPressureStat.setAvgSystolic(dBBloodPressureStat.getAvgSystolic());
            bloodPressureStat.setAvgDiastolic(dBBloodPressureStat.getAvgDiastolic());
            arrayList.add(bloodPressureStat);
        }
        return arrayList;
    }

    @Nullable
    public final List<BreathRate> g(@Nullable List<? extends DBBreathRate> list) {
        List<? extends DBBreathRate> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBBreathRate dBBreathRate : list) {
            BreathRate breathRate = new BreathRate();
            breathRate.setSsoid(dBBreathRate.getSsoid());
            breathRate.setDeviceType(dBBreathRate.getDeviceType());
            breathRate.setDeviceUniqueId(dBBreathRate.getDeviceUniqueId());
            breathRate.setDataCreatedTimestamp(dBBreathRate.getDataCreatedTimestamp());
            breathRate.setValue(dBBreathRate.getValue());
            breathRate.setConfig(dBBreathRate.getConfig());
            arrayList.add(breathRate);
        }
        return arrayList;
    }

    @Nullable
    public final List<DisturbSleep> h(@Nullable List<? extends DBDisturbSleep> list) {
        List<? extends DBDisturbSleep> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBDisturbSleep dBDisturbSleep : list) {
            DisturbSleep disturbSleep = new DisturbSleep();
            disturbSleep.setSsoid(dBDisturbSleep.getSsoid());
            disturbSleep.setPackageName(dBDisturbSleep.getPackageName());
            disturbSleep.setAppName(dBDisturbSleep.getAppName());
            disturbSleep.setStartTimestamp(dBDisturbSleep.getStartTimestamp());
            disturbSleep.setUseTime(dBDisturbSleep.getUseTime());
            arrayList.add(disturbSleep);
        }
        return arrayList;
    }

    @Nullable
    public final List<DisturbSleepStat> i(@Nullable List<? extends DBDisturbSleepStat> list) {
        List<? extends DBDisturbSleepStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBDisturbSleepStat dBDisturbSleepStat : list) {
            DisturbSleepStat disturbSleepStat = new DisturbSleepStat();
            disturbSleepStat.setSsoid(dBDisturbSleepStat.getSsoid());
            disturbSleepStat.setPackageName(dBDisturbSleepStat.getPackageName());
            disturbSleepStat.setAppName(dBDisturbSleepStat.getAppName());
            disturbSleepStat.setTotalDuration(dBDisturbSleepStat.getTotalDuration());
            disturbSleepStat.setLunchCount(dBDisturbSleepStat.getLunchCount());
            disturbSleepStat.setDate(dBDisturbSleepStat.getDate());
            disturbSleepStat.setTimezone(dBDisturbSleepStat.getTimezone());
            arrayList.add(disturbSleepStat);
        }
        return arrayList;
    }

    @Nullable
    public final ECGRecord j(@Nullable DBECGRecord dbData) {
        if (dbData == null) {
            return null;
        }
        ECGRecord eCGRecord = new ECGRecord();
        eCGRecord.setClientDataId(dbData.getClientDataId());
        eCGRecord.setSsoid(dbData.getSsoid());
        eCGRecord.setDeviceUniqueId(dbData.getDeviceUniqueId());
        eCGRecord.setStartTimestamp(dbData.getStartTimestamp());
        eCGRecord.setEndTimestamp(dbData.getEndTimestamp());
        eCGRecord.setEcgId(dbData.getEcgId());
        eCGRecord.setHand(dbData.getHand());
        eCGRecord.setData(dbData.getData());
        eCGRecord.setPpgData(dbData.getPpgData());
        eCGRecord.setAacData(dbData.getAacData());
        eCGRecord.setEcgStartTimestamp(dbData.getEcgStartTimestamp());
        eCGRecord.setAacStartTimestamp(dbData.getAacStartTimestamp());
        eCGRecord.setVersion(dbData.getVersion());
        eCGRecord.setAvgHeartRate(dbData.getAvgHeartRate());
        eCGRecord.setExpertInterpretation(dbData.getExpertInterpretation());
        eCGRecord.setAlgorithmsAnalyzeResult(dbData.getAlgorithmsAnalyzeResult());
        eCGRecord.setExpertState(dbData.getExpertState());
        eCGRecord.setReportId(dbData.getReportId());
        eCGRecord.setServiceApplyId(dbData.getServiceApplyId());
        eCGRecord.setPersonState(dbData.getPersonState());
        eCGRecord.setSyncStatus(dbData.getSyncStatus());
        eCGRecord.setDeviceVersion(dbData.getDeviceVersion());
        eCGRecord.setAppVersion(dbData.getAppVersion());
        eCGRecord.setEcgAppVersion(dbData.getEcgAppVersion());
        eCGRecord.setSymptoms(dbData.getSymptoms());
        eCGRecord.setEcgResultId(dbData.getEcgResultId());
        eCGRecord.setEcgResultName(dbData.getEcgResultName());
        eCGRecord.setUserInfo(dbData.getUserInfo());
        eCGRecord.setSource(dbData.getSource());
        return eCGRecord;
    }

    @Nullable
    public final List<FamilyMemberInfo> k(@Nullable List<? extends DBFamilyMemberInfo> list) {
        List<? extends DBFamilyMemberInfo> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBFamilyMemberInfo dBFamilyMemberInfo : list) {
            FamilyMemberInfo familyMemberInfo = new FamilyMemberInfo();
            familyMemberInfo.setSsoid(dBFamilyMemberInfo.getSsoid());
            familyMemberInfo.setUserName(dBFamilyMemberInfo.getUserName());
            familyMemberInfo.setSubAccount(dBFamilyMemberInfo.getSubAccount());
            familyMemberInfo.setUserTagId(dBFamilyMemberInfo.getUserTagId());
            familyMemberInfo.setSex(dBFamilyMemberInfo.getSex());
            familyMemberInfo.setHeight(dBFamilyMemberInfo.getHeight());
            familyMemberInfo.setBirthday(dBFamilyMemberInfo.getBirthday());
            familyMemberInfo.setAvatar(dBFamilyMemberInfo.getAvatar());
            familyMemberInfo.setLastWight(dBFamilyMemberInfo.getLastWeight());
            familyMemberInfo.setCreateTimestamp(dBFamilyMemberInfo.getCreateTimestamp());
            familyMemberInfo.setModifiedTimestamp(dBFamilyMemberInfo.getModifiedTimestamp());
            arrayList.add(familyMemberInfo);
        }
        return arrayList;
    }

    @Nullable
    public final List<FitCourse> l(@Nullable List<? extends DBFitCourse> list) {
        List<? extends DBFitCourse> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBFitCourse dBFitCourse : list) {
            FitCourse fitCourse = new FitCourse();
            fitCourse.setSsoid(dBFitCourse.getSsoid());
            fitCourse.setCourseId(dBFitCourse.getCourseId());
            fitCourse.setCourseName(dBFitCourse.getCourseName());
            fitCourse.setCourseDetail(dBFitCourse.getCourseDetail());
            fitCourse.setTotalDuration(dBFitCourse.getTotalDuration());
            fitCourse.setTotalCalorie(dBFitCourse.getTotalCalorie());
            fitCourse.setLastTrainTime(dBFitCourse.getLastTrainTime());
            fitCourse.setFinishNumber(dBFitCourse.getFinishNumber());
            fitCourse.setNumber(dBFitCourse.getNumber());
            fitCourse.setDifficultyLevel(dBFitCourse.getDifficultyLevel());
            fitCourse.setTheoryCalorie(dBFitCourse.getTheoryCalorie());
            fitCourse.setTheoryDuration(dBFitCourse.getTheoryDuration());
            fitCourse.setImageUrlShare(dBFitCourse.getImageUrlShare());
            fitCourse.setImageUrlThumb(dBFitCourse.getImageUrlThumb());
            fitCourse.setImageUrlRecord(dBFitCourse.getImageUrlRecord());
            fitCourse.setJoinTime(dBFitCourse.getJoinTime());
            arrayList.add(fitCourse);
        }
        return arrayList;
    }

    @Nullable
    public final List<FitPlan> m(@Nullable List<? extends DBFitPlan> list) {
        List<? extends DBFitPlan> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBFitPlan dBFitPlan : list) {
            FitPlan fitPlan = new FitPlan();
            fitPlan.setSsoid(dBFitPlan.getSsoid());
            fitPlan.setPlanId(dBFitPlan.getPlanId());
            fitPlan.setPlanName(dBFitPlan.getPlanName());
            fitPlan.setPlanDetail(dBFitPlan.getPlanDetail());
            fitPlan.setLastTrainTime(dBFitPlan.getLastTrainTime());
            fitPlan.setNumber(dBFitPlan.getNumber());
            fitPlan.setTrainType(dBFitPlan.getTrainType());
            fitPlan.setFinishedCourse(dBFitPlan.getFinishedCourse());
            fitPlan.setTotalCalorie(dBFitPlan.getTotalCalorie());
            fitPlan.setDifficultyLevel(dBFitPlan.getDifficultyLevel());
            fitPlan.setTheoryCalorie(dBFitPlan.getTheoryCalorie());
            fitPlan.setTotalDuration(dBFitPlan.getTotalDuration());
            fitPlan.setTheoryDuration(dBFitPlan.getTheoryDuration());
            fitPlan.setImageUrlDetail(dBFitPlan.getImageUrlDetail());
            fitPlan.setImageUrlList(dBFitPlan.getImageUrlList());
            fitPlan.setImageUrlJoined(dBFitPlan.getImageUrlJoined());
            fitPlan.setJoinTime(dBFitPlan.getJoinTime());
            fitPlan.setUpdateTime(dBFitPlan.getUpdateTime());
            arrayList.add(fitPlan);
        }
        return arrayList;
    }

    @Nullable
    public final List<HeartRateDataStat> n(@Nullable List<? extends DBHeartRateDataStat> list) {
        List<? extends DBHeartRateDataStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHeartRateDataStat dBHeartRateDataStat : list) {
            HeartRateDataStat heartRateDataStat = new HeartRateDataStat();
            heartRateDataStat.setSsoid(dBHeartRateDataStat.getSsoid());
            heartRateDataStat.setDeviceUniqueId(dBHeartRateDataStat.getDeviceUniqueId());
            heartRateDataStat.setDate(dBHeartRateDataStat.getDate());
            heartRateDataStat.setTimezone(dBHeartRateDataStat.getTimezone());
            heartRateDataStat.setMaxHeartRate(dBHeartRateDataStat.getMaxHeartRate());
            heartRateDataStat.setMinHeartRate(dBHeartRateDataStat.getMinHeartRate());
            heartRateDataStat.setAverageHeartRate(dBHeartRateDataStat.getAverageHeartRate());
            heartRateDataStat.setRestHeartRate(dBHeartRateDataStat.getRestHeartRate());
            heartRateDataStat.setWalkAvgHeartRate(dBHeartRateDataStat.getWalkAvgHeartRate());
            heartRateDataStat.setSleepBaseHeartRate(dBHeartRateDataStat.getSleepBaseHeartRate());
            heartRateDataStat.setMetadata(dBHeartRateDataStat.getMetadata());
            heartRateDataStat.setSyncStatus(dBHeartRateDataStat.getSyncStatus());
            arrayList.add(heartRateDataStat);
        }
        return arrayList;
    }

    @Nullable
    public final List<HeartRateWarning> o(@Nullable List<? extends DBHeartRateWarning> list) {
        List<? extends DBHeartRateWarning> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHeartRateWarning dBHeartRateWarning : list) {
            HeartRateWarning heartRateWarning = new HeartRateWarning();
            heartRateWarning.setSsoid(dBHeartRateWarning.getSsoid());
            heartRateWarning.setDeviceUniqueId(dBHeartRateWarning.getDeviceUniqueId());
            heartRateWarning.setWarningType(dBHeartRateWarning.getWarningType());
            heartRateWarning.setWarningHeartRateType(dBHeartRateWarning.getWarningHeartRateType());
            heartRateWarning.setMinHeartRate(dBHeartRateWarning.getMinHeartRate());
            heartRateWarning.setMaxHeartRate(dBHeartRateWarning.getMaxHeartRate());
            heartRateWarning.setStartTimestamp(dBHeartRateWarning.getStartTimestamp());
            heartRateWarning.setEndTimestamp(dBHeartRateWarning.getEndTimestamp());
            heartRateWarning.setMinHeartRateThreshold(dBHeartRateWarning.getMinHeartRateThreshold());
            heartRateWarning.setMaxHeartRateThreshold(dBHeartRateWarning.getMaxHeartRateThreshold());
            arrayList.add(heartRateWarning);
        }
        return arrayList;
    }

    @Nullable
    public final List<HealthOriginData> p(@Nullable List<? extends DBHealthOriginData> list) {
        List<? extends DBHealthOriginData> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHealthOriginData dBHealthOriginData : list) {
            HealthOriginData healthOriginData = new HealthOriginData();
            healthOriginData.setSsoid(dBHealthOriginData.getSsoid());
            healthOriginData.setClientDataId(dBHealthOriginData.getClientDataId());
            healthOriginData.setDeviceUniqueId(dBHealthOriginData.getDeviceUniqueId());
            healthOriginData.setDeviceType(dBHealthOriginData.getDeviceType());
            healthOriginData.setStartTimestamp(dBHealthOriginData.getStartTimestamp());
            healthOriginData.setEndTimestamp(dBHealthOriginData.getEndTimestamp());
            healthOriginData.setDataType(dBHealthOriginData.getDataType());
            healthOriginData.setData(dBHealthOriginData.getData());
            healthOriginData.setMetadata(dBHealthOriginData.getMetadata());
            healthOriginData.setVersion(dBHealthOriginData.getVersion());
            healthOriginData.setSyncStatus(dBHealthOriginData.getSyncStatus());
            arrayList.add(healthOriginData);
        }
        return arrayList;
    }

    @Nullable
    public final List<HearingHealth> q(@Nullable List<? extends DBHearingHealth> list) {
        List<? extends DBHearingHealth> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHearingHealth dBHearingHealth : list) {
            HearingHealth hearingHealth = new HearingHealth();
            hearingHealth.setSsoid(dBHearingHealth.getSsoid());
            hearingHealth.setDeviceUniqueId(dBHearingHealth.getDeviceUniqueId());
            hearingHealth.setDeviceName(dBHearingHealth.getDeviceName());
            hearingHealth.setDataCreatedTimestamp(dBHearingHealth.getDataCreatedTimestamp());
            hearingHealth.setDbValue(dBHearingHealth.getDbValue());
            hearingHealth.setDuration(dBHearingHealth.getDuration());
            hearingHealth.setDisplay(dBHearingHealth.getDisplay());
            hearingHealth.setSyncStatus(dBHearingHealth.getSyncStatus());
            hearingHealth.setExtension(dBHearingHealth.getExtension());
            arrayList.add(hearingHealth);
        }
        return arrayList;
    }

    @Nullable
    public final List<HearingHealthStat> r(@Nullable List<? extends DBHearingHealthStat> list) {
        List<? extends DBHearingHealthStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHearingHealthStat dBHearingHealthStat : list) {
            HearingHealthStat hearingHealthStat = new HearingHealthStat();
            hearingHealthStat.setSsoid(dBHearingHealthStat.getSsoid());
            hearingHealthStat.setDeviceUniqueId(dBHearingHealthStat.getDeviceUniqueId());
            hearingHealthStat.setDate(dBHearingHealthStat.getDate());
            hearingHealthStat.setTimezone(dBHearingHealthStat.getTimezone());
            hearingHealthStat.setMaxValue(dBHearingHealthStat.getMaxValue());
            hearingHealthStat.setMinValue(dBHearingHealthStat.getMinValue());
            hearingHealthStat.setAverageValue(dBHearingHealthStat.getAverageValue());
            hearingHealthStat.setExposure(dBHearingHealthStat.getExposure());
            hearingHealthStat.setTotalDuration(dBHearingHealthStat.getTotalDuration());
            hearingHealthStat.setExtension(dBHearingHealthStat.getExtension());
            hearingHealthStat.setSyncStatus(dBHearingHealthStat.getSyncStatus());
            arrayList.add(hearingHealthStat);
        }
        return arrayList;
    }

    @Nullable
    public final List<HeartRate> s(@Nullable List<? extends DBHeartRate> list) {
        List<? extends DBHeartRate> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHeartRate dBHeartRate : list) {
            HeartRate heartRate = new HeartRate();
            heartRate.setSsoid(dBHeartRate.getSsoid());
            heartRate.setDeviceUniqueId(dBHeartRate.getDeviceUniqueId());
            heartRate.setDataCreatedTimestamp(dBHeartRate.getDataCreatedTimestamp());
            heartRate.setHeartRateType(dBHeartRate.getHeartRateType());
            heartRate.setHeartRateValue(dBHeartRate.getHeartRateValue());
            heartRate.setDisplay(dBHeartRate.getDisplay());
            heartRate.setSyncStatus(dBHeartRate.getSyncStatus());
            arrayList.add(heartRate);
        }
        return arrayList;
    }

    @Nullable
    public final List<HrvData> t(@Nullable List<? extends DBHrvData> list) {
        List<? extends DBHrvData> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHrvData dBHrvData : list) {
            HrvData hrvData = new HrvData();
            hrvData.setSsoid(dBHrvData.getSsoid());
            hrvData.setDeviceUniqueId(dBHrvData.getDeviceUniqueId());
            hrvData.setStartTimestamp(dBHrvData.getStartTimestamp());
            hrvData.setEndTimestamp(dBHrvData.getEndTimestamp());
            hrvData.setHrvType(dBHrvData.getHrvType());
            hrvData.setHrvValue(dBHrvData.getHrvValue());
            hrvData.setMetadata(dBHrvData.getMetadata());
            hrvData.setDisplay(dBHrvData.getDisplay());
            hrvData.setSyncStatus(dBHrvData.getSyncStatus());
            arrayList.add(hrvData);
        }
        return arrayList;
    }

    @NotNull
    public final OneTimeSport u(@NotNull DBOneTimeSport dbData) {
        Intrinsics.checkNotNullParameter(dbData, "dbData");
        OneTimeSport oneTimeSport = new OneTimeSport();
        oneTimeSport.setSsoid(dbData.getSsoid());
        oneTimeSport.setClientDataId(dbData.getClientDataId());
        oneTimeSport.setDeviceUniqueId(dbData.getDeviceUniqueId());
        oneTimeSport.setDeviceType(dbData.getDeviceType());
        oneTimeSport.setStartTimestamp(dbData.getStartTimestamp());
        oneTimeSport.setEndTimestamp(dbData.getEndTimestamp());
        oneTimeSport.setSportMode(dbData.getSportMode());
        oneTimeSport.setSource(dbData.getSource());
        oneTimeSport.setData(dbData.getData());
        oneTimeSport.setVersion(dbData.getVersion());
        oneTimeSport.setMetaData(dbData.getMetaData());
        oneTimeSport.setSyncStatus(dbData.getSyncStatus());
        oneTimeSport.setTimezone(dbData.getTimezone());
        oneTimeSport.setDisplay(dbData.getDisplay());
        return oneTimeSport;
    }

    @Nullable
    public final List<OneTimeSport> v(@Nullable List<? extends DBOneTimeSport> list) {
        List<? extends DBOneTimeSport> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBOneTimeSport dBOneTimeSport : list) {
            OneTimeSport oneTimeSport = new OneTimeSport();
            oneTimeSport.setSsoid(dBOneTimeSport.getSsoid());
            oneTimeSport.setClientDataId(dBOneTimeSport.getClientDataId());
            oneTimeSport.setDeviceUniqueId(dBOneTimeSport.getDeviceUniqueId());
            oneTimeSport.setDeviceType(dBOneTimeSport.getDeviceType());
            oneTimeSport.setStartTimestamp(dBOneTimeSport.getStartTimestamp());
            oneTimeSport.setEndTimestamp(dBOneTimeSport.getEndTimestamp());
            oneTimeSport.setSportMode(dBOneTimeSport.getSportMode());
            oneTimeSport.setSource(dBOneTimeSport.getSource());
            oneTimeSport.setData(dBOneTimeSport.getData());
            oneTimeSport.setVersion(dBOneTimeSport.getVersion());
            oneTimeSport.setMetaData(dBOneTimeSport.getMetaData());
            oneTimeSport.setSyncStatus(dBOneTimeSport.getSyncStatus());
            oneTimeSport.setTimezone(dBOneTimeSport.getTimezone());
            oneTimeSport.setDisplay(dBOneTimeSport.getDisplay());
            arrayList.add(oneTimeSport);
        }
        return arrayList;
    }

    @Nullable
    public final List<OneTimeSportStat> w(@Nullable List<? extends DBOneTimeSportStat> list) {
        List<? extends DBOneTimeSportStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBOneTimeSportStat dBOneTimeSportStat : list) {
            OneTimeSportStat oneTimeSportStat = new OneTimeSportStat();
            oneTimeSportStat.setSsoid(dBOneTimeSportStat.getSsoid());
            oneTimeSportStat.setDeviceUniqueId(dBOneTimeSportStat.getDeviceUniqueId());
            oneTimeSportStat.setStartTimestamp(dBOneTimeSportStat.getStartTimestamp());
            oneTimeSportStat.setEndTimestamp(dBOneTimeSportStat.getEndTimestamp());
            oneTimeSportStat.setDate(dBOneTimeSportStat.getDate());
            oneTimeSportStat.setSportMode(dBOneTimeSportStat.getSportMode());
            oneTimeSportStat.setTotalSteps(dBOneTimeSportStat.getTotalSteps());
            oneTimeSportStat.setTotalDistance(dBOneTimeSportStat.getTotalDistance());
            oneTimeSportStat.setTotalCalories(dBOneTimeSportStat.getTotalCalories());
            oneTimeSportStat.setTotalDuration(dBOneTimeSportStat.getTotalDuration());
            oneTimeSportStat.setTotalAltitudeOffset(dBOneTimeSportStat.getTotalAltitudeOffset());
            oneTimeSportStat.setTotalCounts(dBOneTimeSportStat.getTotalCounts());
            oneTimeSportStat.setTotalAbnormalCounts(dBOneTimeSportStat.getTotalAbnormalCounts());
            oneTimeSportStat.setFastestPace(dBOneTimeSportStat.getFastestPace());
            oneTimeSportStat.setLongestDistance(dBOneTimeSportStat.getLongestDistance());
            oneTimeSportStat.setOxMax(dBOneTimeSportStat.getOxMax());
            oneTimeSportStat.setBritishFastestPace(dBOneTimeSportStat.getBritishFastestPace());
            oneTimeSportStat.setDisplay(dBOneTimeSportStat.getDisplay());
            oneTimeSportStat.setSyncStatus(dBOneTimeSportStat.getSyncStatus());
            oneTimeSportStat.setTimezone(dBOneTimeSportStat.getTimezone());
            oneTimeSportStat.setMaxDuration(dBOneTimeSportStat.getMaxDuration());
            arrayList.add(oneTimeSportStat);
        }
        return arrayList;
    }

    @Nullable
    public final List<PhysicalFitness> x(@Nullable List<? extends DBPhysicalFitness> list) {
        List<? extends DBPhysicalFitness> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBPhysicalFitness dBPhysicalFitness : list) {
            PhysicalFitness physicalFitness = new PhysicalFitness();
            physicalFitness.setClientDataId(dBPhysicalFitness.getClientDataId());
            physicalFitness.setUserWorkoutId(dBPhysicalFitness.getUserWorkoutId());
            physicalFitness.setSsoid(dBPhysicalFitness.getSsoid());
            physicalFitness.setTypeId(dBPhysicalFitness.getTypeId());
            physicalFitness.setStaminaLevel(dBPhysicalFitness.getStaminaLevel());
            physicalFitness.setHeytapLevel(dBPhysicalFitness.getHeytapLevel());
            physicalFitness.setStaminaChange(dBPhysicalFitness.getStaminaChange());
            physicalFitness.setAerobicLevel(dBPhysicalFitness.getAerobicLevel());
            physicalFitness.setAnaerobicLevel(dBPhysicalFitness.getAnaerobicLevel());
            physicalFitness.setHeartRateMax(dBPhysicalFitness.getHeartRateMax());
            physicalFitness.setHeartRateMin(dBPhysicalFitness.getHeartRateMin());
            physicalFitness.setHeartRateAvg(dBPhysicalFitness.getHeartRateAvg());
            physicalFitness.setStaminaAerobicMaxUse(dBPhysicalFitness.getStaminaAerobicMaxUse());
            physicalFitness.setStaminaEnd(dBPhysicalFitness.getStaminaEnd());
            physicalFitness.setStaminaAerobicEnd(dBPhysicalFitness.getStaminaAerobicEnd());
            physicalFitness.setVo2Max(dBPhysicalFitness.getVo2Max());
            physicalFitness.setTrainingEffectAerobic(dBPhysicalFitness.getTrainingEffectAerobic());
            physicalFitness.setDistanceKmMax(dBPhysicalFitness.getDistanceKmMax());
            physicalFitness.setPrevAerobicPtc(dBPhysicalFitness.getPrevAerobicPtc());
            physicalFitness.setPrevAnaerobicPtc(dBPhysicalFitness.getPrevAnaerobicPtc());
            physicalFitness.setChecksum(dBPhysicalFitness.getChecksum());
            physicalFitness.setChecksum_01(dBPhysicalFitness.getChecksum_01());
            physicalFitness.setWorkoutStatus(dBPhysicalFitness.getWorkoutStatus());
            arrayList.add(physicalFitness);
        }
        return arrayList;
    }

    @Nullable
    public final List<PhysiqueMeasureDetail> y(@Nullable List<? extends DBPhysiqueMeasureDetail> list) {
        List<? extends DBPhysiqueMeasureDetail> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail : list) {
            PhysiqueMeasureDetail physiqueMeasureDetail = new PhysiqueMeasureDetail();
            physiqueMeasureDetail.setSsoid(dBPhysiqueMeasureDetail.getSsoid());
            physiqueMeasureDetail.setGender(dBPhysiqueMeasureDetail.getGender());
            physiqueMeasureDetail.setAgeRange(dBPhysiqueMeasureDetail.getAgeRange());
            physiqueMeasureDetail.setDeviceUniqueId(dBPhysiqueMeasureDetail.getDeviceUniqueId());
            physiqueMeasureDetail.setTrainId(dBPhysiqueMeasureDetail.getTrainId());
            physiqueMeasureDetail.setEvaluationName(dBPhysiqueMeasureDetail.getEvaluationName());
            physiqueMeasureDetail.setTrainParentId(dBPhysiqueMeasureDetail.getTrainParentId());
            physiqueMeasureDetail.setTrainTime(dBPhysiqueMeasureDetail.getTrainTime());
            physiqueMeasureDetail.setTrainResult(dBPhysiqueMeasureDetail.getTrainResult());
            physiqueMeasureDetail.setLastScore(dBPhysiqueMeasureDetail.getLastScore());
            physiqueMeasureDetail.setTrainEvaluation(dBPhysiqueMeasureDetail.getTrainEvaluation());
            physiqueMeasureDetail.setTrainRank(dBPhysiqueMeasureDetail.getTrainRank());
            physiqueMeasureDetail.setTrainScore(dBPhysiqueMeasureDetail.getTrainScore());
            physiqueMeasureDetail.setExtension(dBPhysiqueMeasureDetail.getExtension());
            physiqueMeasureDetail.setUpdateTime(dBPhysiqueMeasureDetail.getUpdateTime());
            physiqueMeasureDetail.setSyncStatus(dBPhysiqueMeasureDetail.getSyncStatus());
            arrayList.add(physiqueMeasureDetail);
        }
        return arrayList;
    }

    @Nullable
    public final List<PhysiqueMeasureAll> z(@Nullable List<? extends DBPhysiqueMeasureAll> list) {
        List<? extends DBPhysiqueMeasureAll> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBPhysiqueMeasureAll dBPhysiqueMeasureAll : list) {
            PhysiqueMeasureAll physiqueMeasureAll = new PhysiqueMeasureAll();
            physiqueMeasureAll.setSsoid(dBPhysiqueMeasureAll.getSsoid());
            physiqueMeasureAll.setGender(dBPhysiqueMeasureAll.getGender());
            physiqueMeasureAll.setAgeRange(dBPhysiqueMeasureAll.getAgeRange());
            physiqueMeasureAll.setTrainTime(dBPhysiqueMeasureAll.getTrainTime());
            physiqueMeasureAll.setTrainResult(dBPhysiqueMeasureAll.getTrainResult());
            physiqueMeasureAll.setTrainEvaluation(dBPhysiqueMeasureAll.getTrainEvaluation());
            physiqueMeasureAll.setTrainRank(dBPhysiqueMeasureAll.getTrainRank());
            physiqueMeasureAll.setTrainScore(dBPhysiqueMeasureAll.getTrainScore());
            physiqueMeasureAll.setLastScore(dBPhysiqueMeasureAll.getLastScore());
            physiqueMeasureAll.setCompleteCount(dBPhysiqueMeasureAll.getCompleteCount());
            physiqueMeasureAll.setTrainConclusion(dBPhysiqueMeasureAll.getTrainConclusion());
            physiqueMeasureAll.setExtension(dBPhysiqueMeasureAll.getExtension());
            physiqueMeasureAll.setUpdateTime(dBPhysiqueMeasureAll.getUpdateTime());
            physiqueMeasureAll.setSyncStatus(dBPhysiqueMeasureAll.getSyncStatus());
            arrayList.add(physiqueMeasureAll);
        }
        return arrayList;
    }
}
