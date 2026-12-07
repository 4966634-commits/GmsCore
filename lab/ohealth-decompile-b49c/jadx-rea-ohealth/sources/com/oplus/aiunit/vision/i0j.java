package com.oplus.aiunit.vision;

import android.text.format.DateFormat;
import com.heytap.databaseengine.model.Sleep;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.newsleep.SleepAdvice;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.device_data_sync.data_sync.SleepCalibrationItem;
import com.heytap.health.device_data_sync.data_sync.SleepFixDataItem;
import com.heytap.health.sleep.bean.SleepBloodDayBean;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalBean;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.ToLongFunction;

/* loaded from: classes11.dex */
public class i0j {
    public final int a = 60000;

    public final boolean a(Sleep sleep, List<SleepFixDataItem> list) {
        if (list == null) {
            return false;
        }
        for (SleepFixDataItem sleepFixDataItem : list) {
            if (sleep.getStartTimestamp() / 1000 >= sleepFixDataItem.getSleepOriginalInTime() && sleep.getStartTimestamp() / 1000 < sleepFixDataItem.getSleepInTime()) {
                return true;
            }
            if (sleep.getStartTimestamp() / 1000 > sleepFixDataItem.getSleepOutTime() && sleep.getStartTimestamp() / 1000 <= sleepFixDataItem.getSleepOriginalOutTime()) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(Sleep sleep, List<SleepCalibrationItem> list) {
        if (list == null) {
            return false;
        }
        for (SleepCalibrationItem sleepCalibrationItem : list) {
            if (sleep.getStartTimestamp() / 1000 >= sleepCalibrationItem.getStartTimestamp() && sleep.getStartTimestamp() / 1000 <= sleepCalibrationItem.getEndTimestamp()) {
                return true;
            }
        }
        return false;
    }

    public final List<SleepUnitData> c(List<SleepUnitData> list, SleepDayBean sleepDayBean) {
        if (sleepDayBean.getDataVersion() != 12) {
            return (list.size() <= 1 || sleepDayBean.getDataVersion() == 10 || sleepDayBean.getDataVersion() == 11) ? (list.size() <= 1 || sleepDayBean.getDataVersion() != 11) ? list : e(list, sleepDayBean) : d(list, sleepDayBean);
        }
        f2b.o("SleepDayDataTransform", "device is i watch");
        return list;
    }

    public final List<SleepUnitData> d(List<SleepUnitData> list, SleepDayBean sleepDayBean) {
        f2b.o("SleepDayDataTransform", "addWakeForWatch1AndBand1:" + sleepDayBean.getCurDayEndTime());
        ArrayList arrayList = new ArrayList();
        SleepUnitData sleepUnitData = list.get(0);
        arrayList.add(sleepUnitData);
        int i = 1;
        while (i < list.size()) {
            SleepUnitData sleepUnitData2 = list.get(i);
            long timestamp = sleepUnitData.getTimestamp() + sleepUnitData.getDuration();
            long timestamp2 = sleepUnitData2.getTimestamp() - timestamp;
            if (timestamp2 < 7200000 && timestamp2 >= 60000) {
                SleepUnitData sleepUnitData3 = new SleepUnitData();
                sleepUnitData3.setType(4);
                sleepUnitData3.setTimestamp(timestamp);
                sleepUnitData3.setDuration(timestamp2);
                arrayList.add(sleepUnitData3);
            }
            arrayList.add(sleepUnitData2);
            i++;
            sleepUnitData = sleepUnitData2;
        }
        return arrayList;
    }

    public final List<SleepUnitData> e(List<SleepUnitData> list, SleepDayBean sleepDayBean) {
        SleepUnitData sleepUnitData;
        f2b.o("SleepDayDataTransform", "addWakeForWatch2AndWatchFree:" + sleepDayBean.getCurDayEndTime());
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                sleepUnitData = null;
                break;
            }
            sleepUnitData = list.get(i);
            if (sleepUnitData.getType() != 4) {
                break;
            }
            i++;
        }
        if (sleepUnitData == null) {
            f2b.g("SleepDayDataTransform", "no sleep data!");
            return list;
        }
        arrayList.add(sleepUnitData);
        SleepUnitData sleepUnitData2 = sleepUnitData;
        long duration = 0;
        for (int i2 = i + 1; i2 < list.size(); i2++) {
            if (sleepUnitData.getType() != 4) {
                sleepUnitData2 = sleepUnitData;
                duration = 0;
            }
            sleepUnitData = list.get(i2);
            if (sleepUnitData.getType() == 4) {
                duration = sleepUnitData.getDuration();
            } else {
                long timestamp = sleepUnitData2.getTimestamp() + sleepUnitData2.getDuration();
                long timestamp2 = sleepUnitData.getTimestamp() - timestamp;
                if (timestamp2 >= 60000) {
                    f2b.o("SleepDayDataTransform", "offTime:" + timestamp2);
                    if (timestamp2 <= 1200000) {
                        SleepUnitData sleepUnitData3 = new SleepUnitData();
                        sleepUnitData3.setType(4);
                        sleepUnitData3.setTimestamp(timestamp);
                        sleepUnitData3.setDuration(timestamp2);
                        arrayList.add(sleepUnitData3);
                    } else if (timestamp2 == duration) {
                        SleepUnitData sleepUnitData4 = new SleepUnitData();
                        sleepUnitData4.setType(4);
                        sleepUnitData4.setTimestamp(timestamp);
                        sleepUnitData4.setDuration(timestamp2);
                        arrayList.add(sleepUnitData4);
                    }
                }
                arrayList.add(sleepUnitData);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<SleepDayBean> f(long j, long j2, List<Sleep> list, lvi lviVar, List<Sleep> list2) {
        long j3;
        int i;
        ArrayList arrayList;
        boolean z;
        int i2;
        boolean z2;
        List<SleepCalibrationItem> list3;
        List<SleepFixDataItem> list4;
        Sleep sleep;
        int i3;
        long j4;
        f2b.o("SleepDayDataTransform", "parseSleepUnitData---startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", new Date(j))) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", new Date(j2))));
        Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
        wv8 wv8Var = wv8.a;
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c());
        int i4 = 20;
        LocalDateTime localDateTimeWithNano = localDateTimeOfInstant.getHour() >= 20 ? LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MIN).withHour(20).withMinute(0).withSecond(0).withNano(0) : LocalDateTime.of(localDateTimeOfInstant.toLocalDate().minusDays(1L), LocalTime.MIN).withHour(20).withMinute(0).withSecond(0).withNano(0);
        long epochDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), wv8Var.c()).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - localDateTimeWithNano.toLocalDate().toEpochDay();
        ArrayList arrayList2 = new ArrayList();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            long j5 = i5;
            if (j5 >= epochDay) {
                f2b.g("SleepDayDataTransform", "sleepDayBeanList size:" + arrayList2.size());
                return arrayList2;
            }
            SleepDayBean sleepDayBean = new SleepDayBean();
            List<SleepUnitData> arrayList3 = new ArrayList<>();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            LocalDateTime localDateTimeWithNano2 = localDateTimeWithNano.plusDays(j5).withHour(i4).withMinute(0).withSecond(0).withNano(0);
            wv8 wv8Var2 = wv8.a;
            long epochMilli = localDateTimeWithNano2.atZone(wv8Var2.c()).toInstant().toEpochMilli();
            int i8 = i5 + 1;
            long j6 = epochDay;
            long epochMilli2 = localDateTimeWithNano.plusDays(i8).withHour(i4).withMinute(0).withSecond(0).withNano(0).atZone(wv8Var2.c()).toInstant().toEpochMilli();
            List<SleepFixDataItem> listJ = j(epochMilli2, lviVar.b());
            if (listJ != null) {
                Iterator<SleepFixDataItem> it = listJ.iterator();
                while (it.hasNext()) {
                    f2b.c("SleepDayDataTransform", "fixDataItems:" + it.next().toString());
                    i8 = i8;
                    localDateTimeWithNano = localDateTimeWithNano;
                }
            }
            LocalDateTime localDateTime = localDateTimeWithNano;
            int i9 = i8;
            List<SleepCalibrationItem> listI = i(epochMilli2, lviVar.a());
            if (listI != null) {
                Iterator<SleepCalibrationItem> it2 = listI.iterator();
                while (it2.hasNext()) {
                    f2b.c("SleepDayDataTransform", "sleepCalibrationItems:" + it2.next().toString());
                    it2 = it2;
                    i6 = i6;
                }
            }
            int i10 = i6;
            sleepDayBean.init(epochMilli, epochMilli2);
            if (bwa.a(list)) {
                j3 = epochMilli2;
                i = i7;
                arrayList = arrayList4;
                z = true;
                i6 = i10;
            } else {
                int i11 = i10;
                while (true) {
                    if (i11 >= list.size()) {
                        j3 = epochMilli2;
                        i2 = i11;
                        i = i7;
                        arrayList = arrayList4;
                        break;
                    }
                    j3 = epochMilli2;
                    Sleep sleep2 = list.get(i11);
                    if (sleep2.getSleepState() == 0 || sleep2.getStartTimestamp() - sleep2.getStartTimestamp() < 60000) {
                        list3 = listI;
                        i2 = i11;
                        list4 = listJ;
                        i = i7;
                        arrayList = arrayList4;
                    } else if (bwa.a(listI)) {
                        z2 = true;
                        if (!bwa.a(listJ) && a(sleep2, listJ)) {
                            sleepDayBean.setCalibration(true);
                            list3 = listI;
                            i2 = i11;
                            list4 = listJ;
                            i = i7;
                            arrayList = arrayList4;
                            i11 = i2 + 1;
                            arrayList4 = arrayList;
                            listJ = list4;
                            epochMilli2 = j3;
                            listI = list3;
                            i7 = i;
                        }
                        if (sleep2.getStartTimestamp() >= epochMilli) {
                            list3 = listI;
                            i2 = i11;
                            list4 = listJ;
                            i = i7;
                            arrayList = arrayList4;
                            if (sleep2.getStartTimestamp() >= j3) {
                            }
                        }
                    } else {
                        if (b(sleep2, listI)) {
                            z2 = true;
                            sleepDayBean.setCalibration(true);
                            list3 = listI;
                            i2 = i11;
                            list4 = listJ;
                            i = i7;
                            arrayList = arrayList4;
                            i11 = i2 + 1;
                            arrayList4 = arrayList;
                            listJ = list4;
                            epochMilli2 = j3;
                            listI = list3;
                            i7 = i;
                        }
                        if (sleep2.getStartTimestamp() >= epochMilli || sleep2.getStartTimestamp() > j3) {
                            list3 = listI;
                            i2 = i11;
                            list4 = listJ;
                            i = i7;
                            arrayList = arrayList4;
                            if (sleep2.getStartTimestamp() >= j3) {
                                if (!bwa.a(arrayList3)) {
                                    z = true;
                                    SleepUnitData sleepUnitData = arrayList3.get(arrayList3.size() - 1);
                                    if (sleepUnitData.getType() == 4 || sleepUnitData.getDuration() < 60000) {
                                        arrayList3.remove(sleepUnitData);
                                    }
                                }
                            }
                        } else {
                            arrayList4.add(sleep2);
                            list3 = listI;
                            if (sleep2.getDataVersion() == 11) {
                                sleepDayBean.setDataVersion(11);
                                sleep = sleep2;
                            } else {
                                if (sleep2.getDataVersion() == 10) {
                                    sleep = sleep2;
                                    i3 = 11;
                                    if (sleepDayBean.getDataVersion() != 11) {
                                        sleepDayBean.setDataVersion(10);
                                    }
                                } else {
                                    sleep = sleep2;
                                    i3 = 11;
                                }
                                if (sleepDayBean.getDataVersion() != i3 && sleepDayBean.getDataVersion() != 10) {
                                    sleepDayBean.setDataVersion(sleep.getDataVersion());
                                }
                            }
                            long startTimestamp = sleep.getStartTimestamp() - sleep.getStartTimestamp();
                            int iE = vxi.e(sleep.getSleepState());
                            if (arrayList3.size() > 0) {
                                SleepUnitData sleepUnitData2 = arrayList3.get(arrayList3.size() - 1);
                                long timestamp = sleepUnitData2.getTimestamp() + sleepUnitData2.getDuration();
                                if (sleepUnitData2.getType() == iE && timestamp == sleep.getStartTimestamp()) {
                                    i2 = i11;
                                    list4 = listJ;
                                    sleepUnitData2.setDuration(sleep.getStartTimestamp() - sleepUnitData2.getTimestamp());
                                    arrayList = arrayList4;
                                    sleepDayBean.addData(startTimestamp, iE, sleep.getStartTimestamp());
                                    i = i7;
                                } else {
                                    i2 = i11;
                                    list4 = listJ;
                                    arrayList = arrayList4;
                                    j4 = startTimestamp;
                                }
                            } else {
                                i2 = i11;
                                list4 = listJ;
                                j4 = startTimestamp;
                                arrayList = arrayList4;
                            }
                            SleepUnitData sleepUnitData3 = new SleepUnitData();
                            sleepUnitData3.setType(iE);
                            i = i7;
                            sleepUnitData3.setTimestamp(sleep.getStartTimestamp());
                            sleepUnitData3.setDuration(j4);
                            sleepUnitData3.setDeviceType(sleep.getDeviceType());
                            arrayList3.add(sleepUnitData3);
                            sleepDayBean.addData(j4, iE, sleep.getStartTimestamp());
                        }
                    }
                    i11 = i2 + 1;
                    arrayList4 = arrayList;
                    listJ = list4;
                    epochMilli2 = j3;
                    listI = list3;
                    i7 = i;
                }
                z = true;
                i6 = i2;
            }
            if (bwa.a(list2)) {
                i7 = i;
            } else {
                i7 = i;
                while (i7 < list2.size()) {
                    Sleep sleep3 = list2.get(i7);
                    if (sleep3.getStartTimestamp() >= epochMilli && sleep3.getStartTimestamp() <= j3) {
                        arrayList5.add(sleep3);
                    } else if (sleep3.getStartTimestamp() >= j3) {
                        break;
                    }
                    i7++;
                }
            }
            List<SleepUnitData> listC = c(arrayList3, sleepDayBean);
            Collections.sort(listC, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.h0j
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((SleepUnitData) obj).getTimestamp();
                }
            }));
            k(epochMilli, listC);
            f2b.o("SleepDayDataTransform", "buildSleepDayBean resultList size:" + listC.size());
            sleepDayBean.setSleepList(arrayList);
            sleepDayBean.setPhoneSleepList(arrayList5);
            sleepDayBean.setSleepUnitDataList(listC);
            sleepDayBean.setHasPhoneSleepData(arrayList5.size() > 0 ? z : false);
            arrayList2.add(sleepDayBean);
            epochDay = j6;
            i5 = i9;
            localDateTimeWithNano = localDateTime;
            i4 = 20;
        }
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [java.time.ZonedDateTime] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.time.ZonedDateTime] */
    public List<SleepDayBean> g(long j) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
        wv8 wv8Var = wv8.a;
        LocalDate localDate = LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c()).toLocalDate();
        long epochMilli = localDate.atStartOfDay().atZone(wv8Var.c()).minusDays(1L).withHour(20).withMinute(0).withSecond(0).withNano(0).toInstant().toEpochMilli();
        long epochMilli2 = localDate.atStartOfDay().atZone(wv8Var.c()).withHour(20).withMinute(0).withSecond(0).withNano(0).toInstant().toEpochMilli();
        ArrayList arrayList = new ArrayList();
        SleepDayBean sleepDayBean = new SleepDayBean();
        sleepDayBean.init(epochMilli, epochMilli2);
        ArrayList arrayList2 = new ArrayList();
        SleepUnitData sleepUnitData = new SleepUnitData();
        sleepUnitData.setType(3);
        sleepUnitData.setTimestamp(epochMilli);
        sleepUnitData.setDuration(0L);
        arrayList2.add(sleepUnitData);
        SleepUnitData sleepUnitData2 = new SleepUnitData();
        sleepUnitData2.setType(3);
        sleepUnitData2.setTimestamp(epochMilli2);
        sleepUnitData2.setDuration(0L);
        arrayList2.add(sleepUnitData2);
        sleepDayBean.setSleepUnitDataList(arrayList2);
        arrayList.add(sleepDayBean);
        return arrayList;
    }

    public List<SleepDayBean> h(int i, List<SleepDayBean> list, List<BloodOxygenSaturation> list2, List<SleepDataStat> list3, List<OsaResultBean> list4, List<SleepIndex> list5, List<SleepAdvice> list6, List<PhysicalMentalStat> list7) {
        String str;
        long j;
        int i2;
        Iterator<SleepDayBean> it;
        int i3;
        String str2 = "SleepDayDataTransform";
        f2b.o("SleepDayDataTransform", "start merge sleep data");
        Iterator<SleepDayBean> it2 = list.iterator();
        int i4 = 0;
        int i5 = 0;
        while (it2.hasNext()) {
            SleepDayBean next = it2.next();
            next.setAge(i);
            Instant instantOfEpochMilli = Instant.ofEpochMilli(next.getCurDayEndTime());
            wv8 wv8Var = wv8.a;
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c());
            long epochMilli = LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MIN).atZone(wv8Var.c()).toInstant().toEpochMilli();
            long epochMilli2 = LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MAX).atZone(wv8Var.c()).toInstant().toEpochMilli();
            int iD = wv8Var.d(epochMilli);
            long jB = wv8Var.b(next.getCurDayStartTime());
            int i6 = i4;
            while (i4 < list3.size()) {
                SleepDataStat sleepDataStat = list3.get(i4);
                long jA = h55.a(sleepDataStat.getDate());
                if (jA > epochMilli2) {
                    break;
                }
                if (epochMilli <= jA) {
                    i6++;
                    it = it2;
                    StringBuilder sb = new StringBuilder();
                    sb.append("date");
                    sb.append(sleepDataStat.getDate());
                    sb.append("/");
                    i3 = i4;
                    sb.append(sleepDataStat.getSleepScore());
                    sb.append("/");
                    sb.append(sleepDataStat.getCheckedSleepScore());
                    sb.append("/");
                    sb.append(next.isCalibration());
                    f2b.o(str2, sb.toString());
                    int iIntValue = sleepDataStat.getSleepScore() != null ? sleepDataStat.getSleepScore().intValue() : 0;
                    int iIntValue2 = sleepDataStat.getCheckedSleepScore() != null ? sleepDataStat.getCheckedSleepScore().intValue() : 0;
                    if (next.isCalibration()) {
                        next.setScore(iIntValue2);
                    } else {
                        next.setScore(iIntValue);
                    }
                } else {
                    it = it2;
                    i3 = i4;
                }
                i4 = i3 + 1;
                it2 = it;
            }
            Iterator<SleepDayBean> it3 = it2;
            ArrayList arrayList = new ArrayList();
            int i7 = i5;
            while (true) {
                if (i5 >= list2.size()) {
                    str = str2;
                    break;
                }
                str = str2;
                BloodOxygenSaturation bloodOxygenSaturation = list2.get(i5);
                if (bloodOxygenSaturation.getDataCreatedTimestamp() >= next.getCurDayEndTime()) {
                    break;
                }
                if (next.getCurDayStartTime() <= bloodOxygenSaturation.getDataCreatedTimestamp()) {
                    i7++;
                    arrayList.add(bloodOxygenSaturation);
                }
                i5++;
                str2 = str;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                BloodOxygenSaturation bloodOxygenSaturation2 = (BloodOxygenSaturation) it4.next();
                Iterator it5 = it4;
                TimeStampedData timeStampedData = new TimeStampedData();
                timeStampedData.setTimestamp(bloodOxygenSaturation2.getDataCreatedTimestamp());
                timeStampedData.setY(bloodOxygenSaturation2.getBloodOxygenSaturationValue());
                arrayList2.add(timeStampedData);
                it4 = it5;
                i7 = i7;
            }
            int i8 = i7;
            SleepBloodDayBean sleepBloodDayBean = new SleepBloodDayBean();
            Iterator<TimeStampedData> it6 = arrayList2.iterator();
            TimeStampedData timeStampedData2 = null;
            int i9 = i6;
            int i10 = 0;
            float y = 0.0f;
            boolean z = false;
            int i11 = 0;
            float y2 = 0.0f;
            boolean z2 = false;
            while (true) {
                j = epochMilli;
                if (!it6.hasNext()) {
                    break;
                }
                TimeStampedData next2 = it6.next();
                if (y == 0.0f || next2.getY() < y) {
                    y = next2.getY();
                }
                y2 += next2.getY();
                if (timeStampedData2 != null) {
                    long timestamp = next2.getTimestamp() - timeStampedData2.getTimestamp();
                    if (timestamp > 1440000 && timestamp <= GlobalBean.ACCOUNT_INTERVAL_TIME) {
                        timeStampedData2.setBloodOxDottedFlag(true);
                        next2.setBloodOxDottedFlag(true);
                        i11++;
                        z = true;
                    }
                }
                if (z2 && next2.getY() <= 85.0f) {
                    i10++;
                }
                z2 = next2.getY() > 85.0f;
                if (next2.getBloodOxDottedFlag()) {
                    z = true;
                }
                timeStampedData2 = next2;
                epochMilli = j;
            }
            sleepBloodDayBean.setMinBlood((int) y);
            sleepBloodDayBean.setAverageBlood((arrayList2.isEmpty() || y2 == 0.0f) ? 0 : (int) (y2 / arrayList2.size()));
            sleepBloodDayBean.setBloodOxDataList(arrayList2);
            sleepBloodDayBean.setBelow85Count(i10);
            sleepBloodDayBean.setHasDotBloodLine(z);
            sleepBloodDayBean.setNoDataFor24MinutesCount(i11);
            next.setSleepBloodDayBean(sleepBloodDayBean);
            for (int i12 = 0; i12 < list4.size(); i12++) {
                OsaResultBean osaResultBean = list4.get(i12);
                long jA2 = h55.a(osaResultBean.getDate());
                if (j <= jA2 && jA2 < epochMilli2) {
                    next.setOsaResultBean(osaResultBean);
                }
            }
            for (int i13 = 0; i13 < list5.size(); i13++) {
                SleepIndex sleepIndex = list5.get(i13);
                long dataTimestamp = sleepIndex.getDataTimestamp();
                if (jB == dataTimestamp) {
                    next.setBeforeSleepIndex(sleepIndex);
                }
                if (dataTimestamp >= j && dataTimestamp < epochMilli2) {
                    next.setSleepIndex(sleepIndex);
                }
            }
            next.setSleepIndexList(list5);
            ArrayList arrayList3 = new ArrayList();
            for (int i14 = 0; i14 < list7.size(); i14++) {
                PhysicalMentalStat physicalMentalStat = list7.get(i14);
                if (iD == physicalMentalStat.getDate()) {
                    arrayList3.add(physicalMentalStat);
                }
            }
            if (arrayList3.size() > 1 && next.getSleepIndex() != null) {
                for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                    PhysicalMentalStat physicalMentalStat2 = (PhysicalMentalStat) arrayList3.get(i15);
                    if (physicalMentalStat2.getDeviceUniqueId().equals(next.getSleepIndex().getDeviceUniqueId())) {
                        next.setHrvStat(physicalMentalStat2);
                    }
                }
            }
            if (next.getHrvStat() == null && bwa.b(arrayList3, 1)) {
                i2 = 0;
                next.setHrvStat((PhysicalMentalStat) arrayList3.get(0));
            } else {
                i2 = 0;
            }
            for (int i16 = i2; i16 < list6.size(); i16++) {
                SleepAdvice sleepAdvice = list6.get(i16);
                long dataTimestamp2 = sleepAdvice.getDataTimestamp();
                if (jB == dataTimestamp2) {
                    next.setBeforeSleepAdvice(sleepAdvice);
                }
                if (dataTimestamp2 >= j && dataTimestamp2 < epochMilli2) {
                    next.setSleepAdvice(sleepAdvice);
                }
            }
            it2 = it3;
            str2 = str;
            i5 = i8;
            i4 = i9;
        }
        return list;
    }

    public final List<SleepCalibrationItem> i(long j, Map<String, List<SleepCalibrationItem>> map) {
        return map.get(String.valueOf(h55.i(j)));
    }

    public final List<SleepFixDataItem> j(long j, Map<String, List<SleepFixDataItem>> map) {
        return map.get(String.valueOf(h55.i(j)));
    }

    public final void k(long j, List<SleepUnitData> list) {
        if (!bwa.a(list)) {
            int size = list.size();
            while (true) {
                size--;
                if (size < 0 || list.get(size).getType() != 4) {
                    break;
                }
                f2b.o("SleepDayDataTransform", "remove1:" + list.get(size).toString());
                list.remove(size);
            }
            Iterator<SleepUnitData> it = list.iterator();
            while (it.hasNext()) {
                SleepUnitData next = it.next();
                if (next.getType() != 4) {
                    break;
                }
                f2b.o("SleepDayDataTransform", "remove2:" + next.toString());
                it.remove();
            }
            int i = 0;
            while (i < list.size()) {
                SleepUnitData sleepUnitData = list.get(i);
                if (sleepUnitData.getType() == 4) {
                    SleepUnitData sleepUnitData2 = list.get(i + 1);
                    if (sleepUnitData2.getType() == 4 && sleepUnitData.getTimestamp() + sleepUnitData.getDuration() == sleepUnitData2.getTimestamp()) {
                        sleepUnitData.setDuration(sleepUnitData.getDuration() + sleepUnitData2.getDuration());
                        f2b.o("SleepDayDataTransform", "remove3:" + sleepUnitData2.toString());
                        list.remove(sleepUnitData2);
                        i += -1;
                    }
                }
                i++;
            }
            int i2 = 0;
            while (i2 < list.size()) {
                SleepUnitData sleepUnitData3 = list.get(i2);
                if (sleepUnitData3.getType() == 4) {
                    SleepUnitData sleepUnitData4 = list.get(i2 - 1);
                    SleepUnitData sleepUnitData5 = list.get(i2 + 1);
                    if (sleepUnitData3.getTimestamp() != sleepUnitData4.getTimestamp() + sleepUnitData4.getDuration()) {
                        f2b.o("SleepDayDataTransform", "remove4:" + sleepUnitData3.toString());
                        list.remove(i2);
                    } else if (sleepUnitData3.getTimestamp() + sleepUnitData3.getDuration() != sleepUnitData5.getTimestamp()) {
                        f2b.o("SleepDayDataTransform", "remove5:" + sleepUnitData3.toString());
                        list.remove(i2);
                    }
                    i2--;
                }
                i2++;
            }
        }
        if (bwa.a(list)) {
            SleepUnitData sleepUnitData6 = new SleepUnitData();
            sleepUnitData6.setType(4);
            sleepUnitData6.setTimestamp(j);
            sleepUnitData6.setDuration(0L);
            list.add(0, sleepUnitData6);
            Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
            wv8 wv8Var = wv8.a;
            long epochMilli = LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c()).plusDays(1L).atZone(wv8Var.c()).toInstant().toEpochMilli();
            SleepUnitData sleepUnitData7 = new SleepUnitData();
            sleepUnitData7.setType(4);
            sleepUnitData7.setTimestamp(epochMilli);
            sleepUnitData7.setDuration(0L);
            list.add(sleepUnitData7);
        }
    }
}
