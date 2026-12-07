package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreRecordTimeInterval;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.formula.SnoreHrvBeanV2;
import com.heytap.health.sleep.formula.SnoreOsaBean;
import com.heytap.health.sleep.formula.SnoreParameterBean;
import com.heytap.health.sleep.formula.SnoreSleepBean;
import com.heytap.health.sleep.formula.SnoreSpo2BeanV2;
import com.heytap.health.sleep.formula.formula.OsaSnoreBean;
import com.heytap.health.sleep.formula.formula.OsaSnoreMultiFragBean;
import com.heytap.health.sleep.formula.formula.result.SnoreDbBuff;
import com.heytap.health.sleep.formula.formula.result.SnoreResultBean;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/grd;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/zpd;", "osaParameterBean", "Lcom/heytap/health/sleep/formula/formula/result/OsaResultBean;", "algOsaResultBean", "Lcom/oplus/aiunit/vision/jrd;", "b", "(Lcom/oplus/aiunit/vision/zpd;Lcom/heytap/health/sleep/formula/formula/result/OsaResultBean;)Lcom/oplus/aiunit/vision/jrd;", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/zpd;Lcom/heytap/health/sleep/formula/formula/result/OsaResultBean;)Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "osaResultBean", "", "totalSleepTime", "e", "(Lcom/heytap/health/sleep/formula/formula/result/OsaResultBean;Lcom/heytap/databaseengine/model/snore/OsaResultBean;J)Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "", "f", "(Lcom/heytap/health/sleep/formula/formula/result/OsaResultBean;Lcom/heytap/databaseengine/model/snore/OsaResultBean;)V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "d", "(Lcom/heytap/databaseengine/model/snore/OsaResultBean;Lcom/oplus/aiunit/vision/zpd;)Ljava/util/List;", "", DBAssessmentRecord.SPO2, "timestamp", "", "deviceUniqueId", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;", "c", "(IJLjava/lang/String;)Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOsaResultTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OsaResultTransform.kt\ncom/heytap/health/sleep/snore/arithmetic/model/OsaResultTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n2756#2:213\n1#3:214\n*S KotlinDebug\n*F\n+ 1 OsaResultTransform.kt\ncom/heytap/health/sleep/snore/arithmetic/model/OsaResultTransform\n*L\n186#1:213\n186#1:214\n*E\n"})
/* loaded from: classes11.dex */
public final class grd {
    public final OsaResultBean a(zpd osaParameterBean, com.heytap.health.sleep.formula.formula.result.OsaResultBean algOsaResultBean) {
        OsaSnoreMultiFragBean fragBean;
        OsaSnoreBean[] osaSnoreBeanArr;
        ArrayList arrayList = new ArrayList();
        SnoreParameterBean snoreParameterBean = osaParameterBean.getSnoreParameterBean();
        if (snoreParameterBean != null && (fragBean = snoreParameterBean.getFragBean()) != null && (osaSnoreBeanArr = fragBean.osaSnoreBeans) != null) {
            for (OsaSnoreBean osaSnoreBean : osaSnoreBeanArr) {
                SnoreRecordTimeInterval snoreRecordTimeInterval = new SnoreRecordTimeInterval();
                snoreRecordTimeInterval.setStartTime(osaSnoreBean.recordStartUnix * 1000);
                snoreRecordTimeInterval.setEndTime((osaSnoreBean.recordStartUnix + osaSnoreBean.recordFileLen) * 1000);
                arrayList.add(snoreRecordTimeInterval);
            }
        }
        SnoreHrvBeanV2 snoreHrvBeanV2 = osaParameterBean.getSnoreHrvBeanV2();
        long firstDataTime = snoreHrvBeanV2 != null ? snoreHrvBeanV2.getFirstDataTime() : 0L;
        SnoreHrvBeanV2 snoreHrvBeanV22 = osaParameterBean.getSnoreHrvBeanV2();
        long lastDataTime = snoreHrvBeanV22 != null ? snoreHrvBeanV22.getLastDataTime() : 0L;
        SnoreOsaBean snoreOsaBean = osaParameterBean.getSnoreOsaBean();
        if (snoreOsaBean != null) {
            firstDataTime = snoreOsaBean.getFirstDataTime();
            lastDataTime = snoreOsaBean.getLastDataTime();
        }
        ArrayList arrayList2 = new ArrayList();
        float[] fArr = algOsaResultBean.osaFeature;
        if (fArr != null) {
            for (float f : fArr) {
                arrayList2.add(Float.valueOf(f));
            }
        }
        OsaResultBean osaResultBean = new OsaResultBean();
        osaResultBean.setSsoid(bm.a().getSsoid());
        osaResultBean.setDate(osaParameterBean.getDate());
        osaResultBean.setTimezone(ZoneId.systemDefault().toString());
        SnoreSleepBean snoreSleepBean = osaParameterBean.getSnoreSleepBean();
        osaResultBean.setFirstSleepTime(snoreSleepBean != null ? snoreSleepBean.getSleepInTime() : 0L);
        SnoreSleepBean snoreSleepBean2 = osaParameterBean.getSnoreSleepBean();
        osaResultBean.setLastSleepTime(snoreSleepBean2 != null ? snoreSleepBean2.getSleepOutTime() : 0L);
        SnoreSpo2BeanV2 spo2Bean = osaParameterBean.getSpo2Bean();
        osaResultBean.setFirstSpo2Time(spo2Bean != null ? spo2Bean.getFirstDataTime() : 0L);
        SnoreSpo2BeanV2 spo2Bean2 = osaParameterBean.getSpo2Bean();
        osaResultBean.setLastSpo2Time(spo2Bean2 != null ? spo2Bean2.getLastDataTime() : 0L);
        osaResultBean.setFirstHrvTime(firstDataTime);
        osaResultBean.setLastHrvTime(lastDataTime);
        SnoreParameterBean snoreParameterBean2 = osaParameterBean.getSnoreParameterBean();
        osaResultBean.setFirstSnoreInfoTime(snoreParameterBean2 != null ? snoreParameterBean2.getFirstSnoreTimestamp() : 0L);
        osaResultBean.setLastSnoreInfoTime(wv8.a.b(System.currentTimeMillis()));
        osaResultBean.setRecordTimeInterval(arrayList);
        osaResultBean.setOsaLevel(algOsaResultBean.osaLevel);
        osaResultBean.setTypicalFragmentNum(algOsaResultBean.typicalFragmentNum);
        osaResultBean.setInvalidSpo2Ratio(algOsaResultBean.invalidSpo2Ratio);
        osaResultBean.setOsaFeature(arrayList2);
        osaResultBean.setAhi(Float.valueOf(algOsaResultBean.osaAhi));
        osaResultBean.setFromType(osaParameterBean.getFromType());
        osaResultBean.setSilencedRatio((int) (algOsaResultBean.totalSilencedRatio * 10.0f));
        osaResultBean.setSilencedTime(algOsaResultBean.totalSilencedTime);
        SleepDayBean sleepDayBean = osaParameterBean.getSleepDayBean();
        e(algOsaResultBean, osaResultBean, sleepDayBean != null ? sleepDayBean.getTotalSleepTime() : 0L);
        f(algOsaResultBean, osaResultBean);
        return osaResultBean;
    }

    @NotNull
    public final jrd b(@NotNull zpd osaParameterBean, @NotNull com.heytap.health.sleep.formula.formula.result.OsaResultBean algOsaResultBean) {
        Intrinsics.checkNotNullParameter(osaParameterBean, "osaParameterBean");
        Intrinsics.checkNotNullParameter(algOsaResultBean, "algOsaResultBean");
        OsaResultBean osaResultBeanA = a(osaParameterBean, algOsaResultBean);
        List<SportHealthData> listD = d(osaResultBeanA, osaParameterBean);
        jrd jrdVar = new jrd();
        jrdVar.d(osaResultBeanA);
        jrdVar.f(listD);
        return jrdVar;
    }

    public final BloodOxygenSaturation c(int spo2, long timestamp, String deviceUniqueId) {
        BloodOxygenSaturation bloodOxygenSaturation = new BloodOxygenSaturation();
        bloodOxygenSaturation.setBloodOxygenSaturationType(4);
        bloodOxygenSaturation.setBloodOxygenSaturationValue(spo2);
        bloodOxygenSaturation.setDataCreatedTimestamp(timestamp);
        bloodOxygenSaturation.setDisplay(1);
        bloodOxygenSaturation.setSsoid(bm.a().getSsoid());
        bloodOxygenSaturation.setDeviceUniqueId(deviceUniqueId);
        bloodOxygenSaturation.setSyncStatus(0);
        return bloodOxygenSaturation;
    }

    public final List<SportHealthData> d(OsaResultBean osaResultBean, zpd osaParameterBean) {
        int spo2BeginTime;
        int spo2EndTime;
        short[] sArr;
        SnoreSpo2BeanV2 spo2Bean = osaParameterBean.getSpo2Bean();
        if (((spo2Bean == null || (sArr = spo2Bean.spo2Buffs) == null) ? 0 : sArr.length) == 0) {
            return null;
        }
        List<TypicalFragmentBean> typicalFragmentBeanList = osaResultBean.getTypicalFragmentBeanList();
        if ((typicalFragmentBeanList != null ? typicalFragmentBeanList.size() : 0) == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<TypicalFragmentBean> typicalFragmentBeanList2 = osaResultBean.getTypicalFragmentBeanList();
        if (typicalFragmentBeanList2 != null) {
            for (TypicalFragmentBean typicalFragmentBean : typicalFragmentBeanList2) {
                if (typicalFragmentBean.getSpo2BeginTime() > 0 && typicalFragmentBean.getSpo2EndTime() > 0 && (spo2BeginTime = typicalFragmentBean.getSpo2BeginTime()) <= (spo2EndTime = typicalFragmentBean.getSpo2EndTime())) {
                    while (true) {
                        SnoreSpo2BeanV2 spo2Bean2 = osaParameterBean.getSpo2Bean();
                        Intrinsics.checkNotNull(spo2Bean2);
                        long firstDataTime = spo2Bean2.getFirstDataTime() + (spo2BeginTime * 1000);
                        SnoreSpo2BeanV2 spo2Bean3 = osaParameterBean.getSpo2Bean();
                        Intrinsics.checkNotNull(spo2Bean3);
                        int i = (spo2Bean3.spo2Buffs[spo2BeginTime] >> 3) + 69;
                        SnoreSpo2BeanV2 spo2Bean4 = osaParameterBean.getSpo2Bean();
                        Intrinsics.checkNotNull(spo2Bean4);
                        String mac = spo2Bean4.getMac();
                        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
                        arrayList.add(c(i, firstDataTime, mac));
                        if (spo2BeginTime != spo2EndTime) {
                            spo2BeginTime++;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final OsaResultBean e(com.heytap.health.sleep.formula.formula.result.OsaResultBean algOsaResultBean, OsaResultBean osaResultBean, long totalSleepTime) {
        SnoreResultBean snoreResultBean = algOsaResultBean.snoreResult;
        if (snoreResultBean == null) {
            return osaResultBean;
        }
        ArrayList arrayList = new ArrayList();
        SnoreDbBuff[] snoreDbBuffArr = snoreResultBean.snoreDbBuff;
        if (snoreDbBuffArr != null) {
            for (SnoreDbBuff snoreDbBuff : snoreDbBuffArr) {
                com.heytap.databaseengine.model.snore.SnoreDbBuff snoreDbBuff2 = new com.heytap.databaseengine.model.snore.SnoreDbBuff();
                snoreDbBuff2.setSsoid(osaResultBean.getSsoid());
                snoreDbBuff2.setDate(osaResultBean.getDate());
                snoreDbBuff2.setTimezone(osaResultBean.getTimezone());
                snoreDbBuff2.setUtcTimestamp(snoreDbBuff.snoreDbStartUnix * 1000);
                snoreDbBuff2.setMode(1);
                snoreDbBuff2.setSnoreMaxDb(snoreDbBuff.snoreMaxDb);
                snoreDbBuff2.setSnoreMinDb(snoreDbBuff.snoreMinDb);
                snoreDbBuff2.setSnoreMeanDb(snoreDbBuff.snoreMeanDb);
                snoreDbBuff2.setSnoreNum(snoreDbBuff.snoreNum);
                arrayList.add(snoreDbBuff2);
            }
        }
        com.heytap.databaseengine.model.snore.SnoreResultBean snoreResultBean2 = new com.heytap.databaseengine.model.snore.SnoreResultBean();
        snoreResultBean2.setSsoid(osaResultBean.getSsoid());
        snoreResultBean2.setDate(osaResultBean.getDate());
        snoreResultBean2.setTimezone(osaResultBean.getTimezone());
        snoreResultBean2.setSnoreDbBuff(arrayList);
        snoreResultBean2.setSnoreDbBuffLen(snoreResultBean.snoreDbBuffLen);
        snoreResultBean2.setSnoreMeanDb(snoreResultBean.snoreTotalMeanDb);
        snoreResultBean2.setSnoreMaxDb(snoreResultBean.snoreTotalMaxDb);
        snoreResultBean2.setSnoreSumTimeMs(snoreResultBean.snoreSumTimeMs);
        snoreResultBean2.setSnoreSumNum(snoreResultBean.snoreSumNum);
        osaResultBean.setSnoreResultBean(snoreResultBean2);
        if (totalSleepTime > 0) {
            osaResultBean.setSnoreRatio((int) ((((snoreResultBean.snoreSumTimeMs / 1000.0f) / 60.0f) / totalSleepTime) * 100));
        }
        return osaResultBean;
    }

    public final void f(com.heytap.health.sleep.formula.formula.result.OsaResultBean algOsaResultBean, OsaResultBean osaResultBean) {
        ArrayList arrayList = new ArrayList();
        com.heytap.health.sleep.formula.formula.result.TypicalFragmentBean[] typicalFragmentBeanArr = algOsaResultBean.typicalFragmentBeans;
        if (typicalFragmentBeanArr != null) {
            for (com.heytap.health.sleep.formula.formula.result.TypicalFragmentBean typicalFragmentBean : typicalFragmentBeanArr) {
                TypicalFragmentBean typicalFragmentBean2 = new TypicalFragmentBean();
                typicalFragmentBean2.setSsoid(osaResultBean.getSsoid());
                typicalFragmentBean2.setDate(osaResultBean.getDate());
                typicalFragmentBean2.setTimezone(osaResultBean.getTimezone());
                typicalFragmentBean2.setSnoreBeginUnix(typicalFragmentBean.snoreBeginUnix * 1000);
                typicalFragmentBean2.setSnoreEndUnix(typicalFragmentBean.snoreEndUnix * 1000);
                typicalFragmentBean2.setSpo2BeginTime(typicalFragmentBean.spo2BeginTime);
                typicalFragmentBean2.setSpo2EndTime(typicalFragmentBean.spo2EndTime);
                typicalFragmentBean2.setMode(typicalFragmentBean.mode);
                typicalFragmentBean2.setWeighted(typicalFragmentBean.weighted);
                typicalFragmentBean2.setSource(typicalFragmentBean.source);
                typicalFragmentBean2.setSnoreNum(typicalFragmentBean.snoreTypicalFragNum);
                typicalFragmentBean2.setSnoreMinDb(Float.valueOf(typicalFragmentBean.snoreTypicalFragMinDb));
                typicalFragmentBean2.setSnoreMaxDb(Float.valueOf(typicalFragmentBean.snoreTypicalFragMaxDb));
                arrayList.add(typicalFragmentBean2);
            }
        }
        osaResultBean.setTypicalFragmentBeanList(arrayList);
        osaResultBean.setTypicalFragmentNum((byte) arrayList.size());
    }
}
