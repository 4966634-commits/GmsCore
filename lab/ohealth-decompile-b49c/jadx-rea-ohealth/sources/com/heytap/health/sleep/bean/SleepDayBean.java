package com.heytap.health.sleep.bean;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.model.Sleep;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.newsleep.SleepAdvice;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.oplus.aiunit.vision.SleepMainBean;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fyi;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.r3j;
import com.oplus.aiunit.vision.rzn;
import com.oplus.aiunit.vision.wv8;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToLongFunction;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class SleepDayBean {
    private int age;
    private SleepAdvice beforeSleepAdvice;
    private SleepIndex beforeSleepIndex;
    private long curDayEndTime;
    private long curDayStartTime;
    private int dataSource;
    private int dataVersion;
    private int deepSleepScale;
    private boolean hasPhoneSleepData;
    private PhysicalMentalStat hrvStat;
    private boolean isCalibration;
    private int lightlySleepScale;
    private SleepMainBean mainSleep;
    private long nightSleepTime;
    private long nightToNoonTime;
    private int noonLethargyTime;
    private long noonNapEndTime;
    private long noonNapStartTime;
    private long noonNapTime;
    private long noonSleepTime;
    private OsaResultBean osaResultBean;
    private int remSleepScale;
    private int score;
    private SleepAdvice sleepAdvice;
    private SleepBloodDayBean sleepBloodDayBean;
    private SleepIndex sleepIndex;
    private List<SleepIndex> sleepIndexList;
    private int sleepType;
    private long timestamp;
    private long totalDeepSleepTime;
    private long totalLightlySleepTime;
    private long totalREMSleepTime;
    private long totalSleepTime;
    private long totalWakeTime;
    public int wakeCount;
    private final String TAG = "SleepDayBean";
    private final int SCORE_SHOW_TIME = 120;
    private List<SleepUnitData> sleepUnitDataList = new ArrayList();
    private final List<r3j> sleepFrgBeanList = new ArrayList();
    private List<Sleep> sleepList = new ArrayList();
    private List<Sleep> phoneSleepList = new ArrayList();

    private void calculateScale() {
        if (this.totalSleepTime > 0) {
            if (this.totalDeepSleepTime > 0) {
                this.deepSleepScale = (int) Math.ceil((r4 * 100.0f) / r0);
            }
            if (this.totalREMSleepTime > 0) {
                this.remSleepScale = (int) Math.ceil((r0 * 100.0f) / this.totalSleepTime);
            }
        }
        this.lightlySleepScale = (100 - this.deepSleepScale) - this.remSleepScale;
    }

    private void initSectionSleepList() {
        this.sleepFrgBeanList.clear();
        if (!sleepDataIsUnreal()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.sleepUnitDataList.size(); i++) {
                SleepUnitData sleepUnitData = this.sleepUnitDataList.get(i);
                arrayList.add(sleepUnitData);
                if (sleepUnitData.isStageSleepEnd()) {
                    this.sleepFrgBeanList.add(new r3j(this.curDayStartTime, this.curDayEndTime, arrayList));
                    arrayList.clear();
                }
                processSleepWakeData(sleepUnitData);
            }
        }
        this.mainSleep = new fyi().a(this.curDayStartTime, this.curDayEndTime, this.sleepFrgBeanList);
        calculateScale();
        setSleepDataSource();
    }

    private void initTimeParameter(long j) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault());
        if (localDateTimeOfInstant.getHour() >= 20) {
            localDateTimeOfInstant = LocalDateTime.of(localDateTimeOfInstant.toLocalDate().plusDays(1L), LocalTime.MIN);
        }
        if (this.nightToNoonTime <= 0) {
            this.nightToNoonTime = localDateTimeOfInstant.withHour(10).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }
        if (this.noonNapStartTime <= 0) {
            this.noonNapStartTime = localDateTimeOfInstant.withHour(11).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }
        if (this.noonNapEndTime <= 0) {
            this.noonNapEndTime = localDateTimeOfInstant.withHour(18).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }
    }

    private void processSleepWakeData(SleepUnitData sleepUnitData) {
        if (sleepUnitData.getType() == 4) {
            this.totalWakeTime += sleepUnitData.getDuration() / 60000;
            this.wakeCount++;
        }
    }

    private void processSpecialSleep(long j, long j2) {
        if (j >= this.noonNapStartTime) {
            if (j <= this.noonNapEndTime) {
                this.noonNapTime += j2;
            }
            this.noonLethargyTime = (int) (this.noonLethargyTime + j2);
        }
        if (j < this.curDayStartTime || j > this.nightToNoonTime) {
            return;
        }
        this.nightSleepTime += j2;
    }

    private void setSleepDataSource() {
        boolean z = false;
        boolean z2 = false;
        for (r3j r3jVar : this.sleepFrgBeanList) {
            if (r3jVar.c() == null || r3jVar.c().intValue() != 0) {
                z = true;
            } else {
                z2 = true;
            }
        }
        if (z && z2) {
            this.dataSource = 2;
        } else if (z2) {
            this.dataSource = 1;
        } else if (z) {
            this.dataSource = 0;
        }
    }

    public void addData(long j, int i, long j2) {
        if (this.curDayStartTime <= 0) {
            f2b.g("SleepDayBean", "Not initialized!");
        }
        if (j < 60000) {
            f2b.g("SleepDayBean", "Sleep time is less than 1 minute");
            return;
        }
        long j3 = j / 60000;
        if (i == 1) {
            this.totalSleepTime += j3;
            this.totalDeepSleepTime += j3;
            processSpecialSleep(j2, j3);
        } else if (i == 2) {
            this.totalSleepTime += j3;
            this.totalLightlySleepTime += j3;
            processSpecialSleep(j2, j3);
        } else if (i == 3) {
            this.totalREMSleepTime += j3;
            this.totalSleepTime += j3;
            processSpecialSleep(j2, j3);
        }
        long j4 = this.totalSleepTime;
        long j5 = this.nightSleepTime;
        long j6 = j4 - j5;
        this.noonSleepTime = j6;
        this.sleepType = (j6 <= j5 || j4 < 240) ? 0 : 1;
    }

    public int getAge() {
        return this.age;
    }

    public SleepAdvice getBeforeSleepAdvice() {
        return this.beforeSleepAdvice;
    }

    public SleepIndex getBeforeSleepIndex() {
        return this.beforeSleepIndex;
    }

    public long getCurDayEndTime() {
        return this.curDayEndTime;
    }

    public long getCurDayStartTime() {
        return this.curDayStartTime;
    }

    public int getDataSource() {
        return this.dataSource;
    }

    public int getDataVersion() {
        return this.dataVersion;
    }

    public int getDeepSleepScale() {
        return this.deepSleepScale;
    }

    public String getDeviceUniqueId() {
        return bwa.b(this.sleepList, 1) ? this.sleepList.get(0).getDeviceUniqueId() : "";
    }

    public long getEndSleepChartTime() {
        if (this.sleepUnitDataList.isEmpty()) {
            return 0L;
        }
        return this.sleepUnitDataList.get(r0.size() - 1).getTimestamp() + this.sleepUnitDataList.get(r4.size() - 1).getDuration();
    }

    public long getEndSleepTime() {
        if (!this.sleepUnitDataList.isEmpty()) {
            Iterator<SleepUnitData> it = this.sleepUnitDataList.iterator();
            while (it.hasNext()) {
                if (it.next().getDuration() > 1) {
                    return this.sleepUnitDataList.get(r0.size() - 1).getTimestamp() + this.sleepUnitDataList.get(r7.size() - 1).getDuration();
                }
            }
        }
        return 0L;
    }

    public PhysicalMentalStat getHrvStat() {
        return this.hrvStat;
    }

    public int getLightlySleepScale() {
        return this.lightlySleepScale;
    }

    public SleepMainBean getMainSleep() {
        return this.mainSleep;
    }

    public int getNightSleepTimeFromTimeToFallAsleep() {
        int iN = 0;
        for (r3j r3jVar : this.sleepFrgBeanList) {
            long j = r3jVar.j();
            if (j <= 0 || j > this.nightToNoonTime) {
                break;
            }
            iN += r3jVar.n();
        }
        return iN;
    }

    public int getNightWakeTimeFromTimeToFallAsleep() {
        int iO = 0;
        for (r3j r3jVar : this.sleepFrgBeanList) {
            long j = r3jVar.j();
            if (j <= 0 || j > this.nightToNoonTime) {
                break;
            }
            iO += r3jVar.o();
        }
        return iO;
    }

    public int getNoonLethargyTime() {
        return this.noonLethargyTime;
    }

    public long getNoonNapTime() {
        return this.noonNapTime;
    }

    public OsaResultBean getOsaResultBean() {
        return this.osaResultBean;
    }

    public List<Sleep> getPhoneSleepList() {
        return this.phoneSleepList;
    }

    public int getRemSleepScale() {
        return this.remSleepScale;
    }

    public int getScore() {
        return this.score;
    }

    public int getShowAverageBlood() {
        SleepIndex sleepIndex = this.sleepIndex;
        if (sleepIndex != null && rzn.b(sleepIndex.getAvgSleepSpo2()) > 0) {
            return rzn.b(this.sleepIndex.getAvgSleepSpo2());
        }
        SleepBloodDayBean sleepBloodDayBean = this.sleepBloodDayBean;
        if (sleepBloodDayBean != null) {
            return sleepBloodDayBean.getAverageBlood();
        }
        return -1;
    }

    public SleepAdvice getSleepAdvice() {
        return this.sleepAdvice;
    }

    public List<r3j> getSleepFrgBeanList() {
        if (!bwa.a(this.sleepFrgBeanList)) {
            Collections.sort(this.sleepFrgBeanList, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.eyi
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((r3j) obj).j();
                }
            }));
        }
        return this.sleepFrgBeanList;
    }

    public SleepIndex getSleepIndex() {
        return this.sleepIndex;
    }

    public List<SleepIndex> getSleepIndexList() {
        return this.sleepIndexList;
    }

    public List<Sleep> getSleepList() {
        return this.sleepList;
    }

    public int getSleepType() {
        return this.sleepType;
    }

    public List<SleepUnitData> getSleepUnitDataList() {
        return this.sleepUnitDataList;
    }

    public long getStartSleepChartTime() {
        if (this.sleepUnitDataList.isEmpty()) {
            return 0L;
        }
        return this.sleepUnitDataList.get(0).getTimestamp();
    }

    public long getStartSleepTime() {
        if (!this.sleepUnitDataList.isEmpty()) {
            Iterator<SleepUnitData> it = this.sleepUnitDataList.iterator();
            while (it.hasNext()) {
                if (it.next().getDuration() > 1) {
                    return this.sleepUnitDataList.get(0).getTimestamp();
                }
            }
        }
        return 0L;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public long getTotalDeepSleepTime() {
        return this.totalDeepSleepTime;
    }

    public long getTotalLightlySleepTime() {
        return this.totalLightlySleepTime;
    }

    public long getTotalREMSleepTime() {
        return this.totalREMSleepTime;
    }

    public long getTotalSleepTime() {
        return this.totalSleepTime;
    }

    public long getTotalWakeTime() {
        return this.totalWakeTime;
    }

    public boolean hasBloodOxData() {
        SleepBloodDayBean sleepBloodDayBean = this.sleepBloodDayBean;
        return (sleepBloodDayBean == null || sleepBloodDayBean.getBloodOxDataList().isEmpty()) ? false : true;
    }

    public boolean hasRealSleepData() {
        return !sleepDataIsUnreal();
    }

    public void init(long j, long j2) {
        this.curDayStartTime = j;
        this.curDayEndTime = j2;
        setTimestamp(wv8.a.b(j2));
        initTimeParameter(this.curDayStartTime);
    }

    public boolean isCalibration() {
        return this.isCalibration;
    }

    public boolean isHasPhoneSleepData() {
        return this.hasPhoneSleepData;
    }

    public boolean isIWatch() {
        return this.dataVersion == 12;
    }

    public boolean isSupportCalculate() {
        return hasRealSleepData() && this.totalSleepTime >= 120;
    }

    public void setAge(int i) {
        this.age = i;
    }

    public void setBeforeSleepAdvice(SleepAdvice sleepAdvice) {
        this.beforeSleepAdvice = sleepAdvice;
    }

    public void setBeforeSleepIndex(SleepIndex sleepIndex) {
        this.beforeSleepIndex = sleepIndex;
    }

    public void setCalibration(boolean z) {
        this.isCalibration = z;
    }

    public void setDataVersion(int i) {
        this.dataVersion = i;
    }

    public void setHasPhoneSleepData(boolean z) {
        this.hasPhoneSleepData = z;
    }

    public void setHrvStat(PhysicalMentalStat physicalMentalStat) {
        this.hrvStat = physicalMentalStat;
    }

    public void setOsaResultBean(OsaResultBean osaResultBean) {
        this.osaResultBean = osaResultBean;
    }

    public void setPhoneSleepList(List<Sleep> list) {
        this.phoneSleepList = list;
    }

    public void setScore(int i) {
        this.score = i;
    }

    public void setSleepAdvice(SleepAdvice sleepAdvice) {
        this.sleepAdvice = sleepAdvice;
    }

    public void setSleepBloodDayBean(SleepBloodDayBean sleepBloodDayBean) {
        this.sleepBloodDayBean = sleepBloodDayBean;
    }

    public void setSleepIndex(SleepIndex sleepIndex) {
        this.sleepIndex = sleepIndex;
    }

    public void setSleepIndexList(List<SleepIndex> list) {
        this.sleepIndexList = list;
    }

    public void setSleepList(List<Sleep> list) {
        this.sleepList = list;
    }

    public void setSleepUnitDataList(List<SleepUnitData> list) {
        this.sleepUnitDataList = list;
        if (!sleepDataIsUnreal()) {
            if (this.sleepUnitDataList.size() == 1) {
                this.sleepUnitDataList.get(0).setStageSleepEnd(true);
                this.sleepUnitDataList.get(0).setIWatch(isIWatch());
            } else {
                SleepUnitData sleepUnitData = this.sleepUnitDataList.get(0);
                sleepUnitData.setIWatch(isIWatch());
                int i = 1;
                while (i < this.sleepUnitDataList.size()) {
                    SleepUnitData sleepUnitData2 = this.sleepUnitDataList.get(i);
                    if (sleepUnitData2.getTimestamp() != sleepUnitData.getTimestamp() + sleepUnitData.getDuration()) {
                        this.sleepUnitDataList.get(i - 1).setStageSleepEnd(true);
                    }
                    sleepUnitData2.setIWatch(isIWatch());
                    i++;
                    sleepUnitData = sleepUnitData2;
                }
                List<SleepUnitData> list2 = this.sleepUnitDataList;
                list2.get(list2.size() - 1).setStageSleepEnd(true);
            }
        }
        initSectionSleepList();
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setTotalDeepSleepTime(long j) {
        this.totalDeepSleepTime = j;
    }

    public void setTotalLightlySleepTime(long j) {
        this.totalLightlySleepTime = j;
    }

    public void setTotalSleepTime(long j) {
        this.totalSleepTime = j;
    }

    public boolean sleepDataIsUnreal() {
        if (bwa.a(this.sleepUnitDataList)) {
            return true;
        }
        return this.sleepUnitDataList.size() == 2 && this.sleepUnitDataList.get(0).getDuration() <= 0 && this.sleepUnitDataList.get(1).getDuration() <= 0;
    }

    @NonNull
    public String toString() {
        return "SleepDayBean{totalSleepTime=" + j55.b(this.totalSleepTime) + ", totalDeepSleepTime=" + j55.b(this.totalDeepSleepTime) + ", totalLightlySleepTime=" + j55.b(this.totalLightlySleepTime) + ", totalWakeTime=" + j55.b(this.totalWakeTime) + ", wakeCount=" + this.wakeCount + ", nightSleepTime=" + j55.b(this.nightSleepTime) + ", noonSleepTime=" + j55.b(this.noonSleepTime) + ", noonNapTime=" + j55.b(this.noonNapTime) + ", sleepUnitDataList size=" + this.sleepUnitDataList.size() + ", hasRealSleepData =" + hasRealSleepData() + AbstractJsonLexerKt.END_OBJ;
    }
}
