package com.heytap.sports.recommend.repo;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.recommend.bean.AnalyzeParam;
import com.heytap.sports.recommend.bean.BaseCellId;
import com.heytap.sports.recommend.bean.BloodPressureStage;
import com.heytap.sports.recommend.bean.CompositeCell;
import com.heytap.sports.recommend.bean.Environment;
import com.heytap.sports.recommend.bean.HealthArchives;
import com.heytap.sports.recommend.bean.HealthCell;
import com.heytap.sports.recommend.bean.HealthCellStatus;
import com.heytap.sports.recommend.bean.HealthSingleCell;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.bean.HealthStatusId;
import com.heytap.sports.recommend.bean.LastSport;
import com.heytap.sports.recommend.bean.MenstrualCell;
import com.heytap.sports.recommend.bean.MenstrualPeriodV2;
import com.heytap.sports.recommend.bean.MotionPostSportsStatus;
import com.heytap.sports.recommend.bean.NormalStatus;
import com.heytap.sports.recommend.bean.SleepCell;
import com.heytap.sports.recommend.bean.SleepData;
import com.heytap.sports.recommend.bean.SportCellInfo;
import com.heytap.sports.recommend.bean.SportWorkingInfo;
import com.heytap.sports.recommend.bean.VitalSignsData;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.z45;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/recommend/repo/SportRecordRepo;", "", "<init>", "()V", "Lcom/heytap/sports/recommend/bean/HealthStatus;", "healthStatus", "Lcom/heytap/sports/recommend/bean/AnalyzeParam;", "c", "(Lcom/heytap/sports/recommend/bean/HealthStatus;)Lcom/heytap/sports/recommend/bean/AnalyzeParam;", "analyzeParam", "", "e", "(Lcom/heytap/sports/recommend/bean/AnalyzeParam;Lcom/heytap/sports/recommend/bean/HealthStatus;)V", "", "Lcom/heytap/sports/recommend/bean/LastSport;", "d", "(Lcom/heytap/sports/recommend/bean/HealthStatus;)Ljava/util/List;", "Lcom/heytap/sports/recommend/bean/Environment;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordRepo.kt\ncom/heytap/sports/recommend/repo/SportRecordRepo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,289:1\n1869#2:290\n1869#2,2:291\n1870#2:293\n774#2:294\n865#2,2:295\n1869#2,2:297\n*S KotlinDebug\n*F\n+ 1 SportRecordRepo.kt\ncom/heytap/sports/recommend/repo/SportRecordRepo\n*L\n143#1:290\n170#1:291,2\n143#1:293\n224#1:294\n224#1:295,2\n226#1:297,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordRepo {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BaseCellId.values().length];
            try {
                iArr[BaseCellId.WRIST_TEMP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BaseCellId.OXYGEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BaseCellId.MENSTRUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BaseCellId.BLOOD_PRESSURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BaseCellId.B_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HealthStatusId.values().length];
            try {
                iArr2[HealthStatusId.SLEEP_CELL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[HealthStatusId.PRESS_CELL.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[HealthStatusId.MOTION_CELL.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[HealthStatusId.HRV_CELL.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[HealthStatusId.BASE_CELL.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[HealthStatusId.MENSTRUAL_CELL.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[HealthStatusId.S_NULL.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public final AnalyzeParam c(@NotNull HealthStatus healthStatus) throws InterruptedException {
        Intrinsics.checkNotNullParameter(healthStatus, "healthStatus");
        AnalyzeParam analyzeParam = new AnalyzeParam(0, 0, null, null, null, null, null, null, 0, 0, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
        BuildersKt__BuildersKt.runBlocking$default(null, new SportRecordRepo$buildRecommendCloudParam$1(analyzeParam, healthStatus, this, null), 1, null);
        e(analyzeParam, healthStatus);
        return analyzeParam;
    }

    public final List<LastSport> d(HealthStatus healthStatus) {
        List<SportCellInfo> data;
        ArrayList arrayList = new ArrayList();
        SportWorkingInfo info = healthStatus.getInfo();
        if (info != null && (data = info.getData()) != null) {
            ArrayList<SportCellInfo> arrayList2 = new ArrayList();
            for (Object obj : data) {
                if (((SportCellInfo) obj).getStartTime() * 1000 < z45.x(z45.t(System.currentTimeMillis()))) {
                    arrayList2.add(obj);
                }
            }
            for (SportCellInfo sportCellInfo : arrayList2) {
                String strD = h55.d(new Date(sportCellInfo.getStartTime() * 1000), "yyyyMMdd");
                Intrinsics.checkNotNullExpressionValue(strD, "formatDate(...)");
                arrayList.add(new LastSport(Integer.parseInt(strD), sportCellInfo.getSportMode(), sportCellInfo.getDuration() / 60, sportCellInfo.getAvgHr()));
            }
        }
        return arrayList;
    }

    public final void e(AnalyzeParam analyzeParam, HealthStatus healthStatus) {
        List<HealthSingleCell> data;
        analyzeParam.setFatmaxData(healthStatus.getFatHrInfo());
        analyzeParam.setAnalysisType((healthStatus.getAfterMotion() == null || healthStatus.getAfterMotion() == MotionPostSportsStatus.P_NULL) ? 1 : 2);
        analyzeParam.setTodaySportCommentType(healthStatus.getHealth().ordinal());
        VitalSignsData vitalSignsData = new VitalSignsData(null, null, null, null, null, null, null, 127, null);
        SleepData sleepData = new SleepData(null, null, null, 7, null);
        HealthArchives healthArchives = new HealthArchives(null, null, null, 7, null);
        for (HealthCell healthCell : healthStatus.getDataCell()) {
            switch (b.$EnumSwitchMapping$1[healthCell.getHealthId().ordinal()]) {
                case 1:
                    SleepCell sData = healthCell.getSData();
                    if (sData != null) {
                        sleepData.setSleepScoreDesType(Integer.valueOf(healthCell.getHealthLevel().ordinal()));
                        sleepData.setSleepScore(sData.getSleepScore() == 0 ? null : Integer.valueOf(sData.getSleepScore()));
                        sleepData.setSleepDuration(sData.getSleepDuration() != 0 ? Integer.valueOf(sData.getSleepDuration()) : null);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    vitalSignsData.setPhysicalMentalDesType(Integer.valueOf(healthCell.getHealthLevel().ordinal()));
                    if (healthCell.getHealthLevel() != HealthCellStatus.HEALTH_NULL) {
                        vitalSignsData.setPhysicalMental(healthCell.getHealthData());
                        break;
                    } else {
                        break;
                    }
                case 3:
                case 7:
                    break;
                case 4:
                    vitalSignsData.setSleepHrvDesType(NormalStatus.INSTANCE.a(healthCell.isNor()));
                    if (vitalSignsData.getSleepHrvDesType() != null && healthCell.getHData() != null) {
                        vitalSignsData.setSleepHrv(Integer.valueOf(healthCell.getHData().getValue()));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    CompositeCell cData = healthCell.getCData();
                    if (cData != null && (data = cData.getData()) != null) {
                        for (HealthSingleCell healthSingleCell : data) {
                            int i = b.$EnumSwitchMapping$0[healthSingleCell.getHealthId().ordinal()];
                            if (i == 1) {
                                vitalSignsData.setWristTemperatureDesType(NormalStatus.INSTANCE.a(healthSingleCell.isNor()));
                            } else if (i == 2) {
                                vitalSignsData.setSleepBloodOxygenDesType(NormalStatus.INSTANCE.a(healthSingleCell.isNor()));
                                if (vitalSignsData.getSleepBloodOxygenDesType() != null) {
                                    vitalSignsData.setSleepBloodOxygen(Integer.valueOf(healthSingleCell.getHealthValue()));
                                }
                            } else if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else if (healthStatus.getVersion() == 2 || healthStatus.getVersion() == 3) {
                                    if (healthSingleCell.getHealthValue() == BloodPressureStage.BLOOD_PRESSURE_KNOWN.ordinal() || healthSingleCell.getHealthValue() == BloodPressureStage.BLOOD_PRESSURE_SUSPECTED.ordinal()) {
                                        healthArchives.setBloodPressureRiskType(Integer.valueOf(healthSingleCell.getHealthValue()));
                                    }
                                }
                            } else if (NormalStatus.INSTANCE.a(healthSingleCell.isNor()) != null && healthSingleCell.getHealthValue() != 0) {
                                healthArchives.setMenstrualPeriodType(Integer.valueOf(healthSingleCell.getHealthValue()));
                            }
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case 6:
                    MenstrualCell mData = healthCell.getMData();
                    if (mData != null && healthCell.getHealthLevel() != HealthCellStatus.HEALTH_NULL) {
                        healthArchives.setMenstrualPeriodV2(new MenstrualPeriodV2(healthCell.getHealthLevel().ordinal(), mData.getDay()));
                        analyzeParam.setHealthArchiveData(healthArchives);
                        break;
                    } else {
                        break;
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        analyzeParam.setSleepData(sleepData);
        analyzeParam.setVitalSignsData(vitalSignsData);
        analyzeParam.setHealthArchiveData(healthArchives);
    }

    public final Object f(Continuation<? super Environment> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new SportRecordRepo$requestCurrentWeather$2(null), continuation);
    }
}
