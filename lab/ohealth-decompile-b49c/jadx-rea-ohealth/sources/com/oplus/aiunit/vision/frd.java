package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreRecordTimeInterval;
import com.heytap.databaseengine.model.snore.SnoreResultBean;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.snore.DBOsaResult;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class frd extends e8k<DBOsaResult, OsaResultBean> {
    public final aqd d = this.c.i0();
    public final ypj e = new ypj();
    public final hxn f = new hxn();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<OsaResultBean> list) {
        if (l80.b(list)) {
            wm4.d("OsaResultStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("OsaResultStore", "saveSportHealthData size is " + list.size());
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        Iterator<OsaResultBean> it = list.iterator();
        byte osaLevel = -1;
        boolean z = false;
        int iMax = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            OsaResultBean next = it.next();
            if (next != null) {
                int i = h55.i(System.currentTimeMillis());
                int date = next.getDate();
                DBOsaResult dBOsaResultL = this.d.l(next.getSsoid(), date, next.getVersion());
                boolean z2 = dBOsaResultL != null;
                if (date <= 0) {
                    wm4.d("OsaResultStore", "date is should > 0" + list.size());
                } else if (!z2 || date == i || h55.i(next.getLastSnoreInfoTime()) == h55.i(dBOsaResultL.getLastSnoreInfoTime())) {
                    iMax = Math.max(iMax, date);
                    if (date == iMax) {
                        osaLevel = next.getOsaLevel();
                    }
                    z = date == i;
                    wm4.a("OsaResultStore", "save version:" + next.getVersion() + ", OsaResultBean:" + next);
                    o(next, date);
                    SnoreResultBean snoreResultBean = next.getSnoreResultBean();
                    if (snoreResultBean != null) {
                        this.e.c(Collections.singletonList(snoreResultBean));
                    }
                    List<TypicalFragmentBean> typicalFragmentBeanList = next.getTypicalFragmentBeanList();
                    if (typicalFragmentBeanList != null) {
                        this.f.c(new CopyOnWriteArrayList(typicalFragmentBeanList));
                    }
                    if (dBOsaResultL == null) {
                        DBOsaResult dBOsaResult = new DBOsaResult();
                        dBOsaResult.setSsoid(next.getSsoid());
                        dBOsaResult.setDate(date);
                        dBOsaResult.setTimezone(next.getTimezone());
                        dBOsaResult.setFirstSleepTime(next.getFirstSleepTime());
                        dBOsaResult.setLastSleepTime(next.getLastSleepTime());
                        dBOsaResult.setFirstSpo2Time(next.getFirstSpo2Time());
                        dBOsaResult.setLastSpo2Time(next.getLastSpo2Time());
                        dBOsaResult.setFirstHrvTime(next.getFirstHrvTime());
                        dBOsaResult.setLastHrvTime(next.getLastHrvTime());
                        dBOsaResult.setFirstSnoreInfoTime(next.getFirstSnoreInfoTime());
                        dBOsaResult.setLastSnoreInfoTime(next.getLastSnoreInfoTime());
                        dBOsaResult.setRecordTimeInterval(nk8.g(next.getRecordTimeInterval()));
                        dBOsaResult.setOsaLevel(next.getOsaLevel());
                        dBOsaResult.setAhi(next.getAhi());
                        dBOsaResult.setFromType(next.getFromType());
                        dBOsaResult.setSnoreResultBean(cgl.h(nk8.e(next.getSnoreResultBean())));
                        dBOsaResult.setTypicalFragmentBeanList(cgl.h(nk8.e(next.getTypicalFragmentBeanList())));
                        dBOsaResult.setTypicalFragmentNum(next.getTypicalFragmentNum());
                        dBOsaResult.setOsaFeature(nk8.e(next.getOsaFeature()));
                        dBOsaResult.setSleepBreathType(next.getSleepBreathType());
                        dBOsaResult.setInvalidSpo2Ratio(next.getInvalidSpo2Ratio());
                        dBOsaResult.setSnoreRatio(next.getSnoreRatio());
                        dBOsaResult.setExtension(next.getExtension());
                        dBOsaResult.setSyncStatus(next.getSyncStatus());
                        dBOsaResult.setVersion(next.getVersion());
                        dBOsaResult.setSnoreFileDataIdList(nk8.g(next.getSnoreFileDataIdList()));
                        dBOsaResult.setSilencedRatio(next.getSilencedRatio());
                        dBOsaResult.setSilencedTime(next.getSilencedTime());
                        copyOnWriteArrayList.add(dBOsaResult);
                    } else {
                        dBOsaResultL.setFirstSleepTime(next.getFirstSleepTime());
                        dBOsaResultL.setLastSleepTime(next.getLastSleepTime());
                        dBOsaResultL.setFirstHrvTime(next.getFirstHrvTime());
                        dBOsaResultL.setLastHrvTime(next.getLastHrvTime());
                        dBOsaResultL.setFirstSnoreInfoTime(next.getFirstSnoreInfoTime());
                        dBOsaResultL.setLastSnoreInfoTime(next.getLastSnoreInfoTime());
                        dBOsaResultL.setFirstSpo2Time(next.getFirstSpo2Time());
                        dBOsaResultL.setLastSpo2Time(next.getLastSpo2Time());
                        dBOsaResultL.setRecordTimeInterval(nk8.g(next.getRecordTimeInterval()));
                        dBOsaResultL.setOsaLevel(next.getOsaLevel());
                        dBOsaResultL.setAhi(next.getAhi());
                        dBOsaResultL.setFromType(next.getFromType());
                        dBOsaResultL.setSnoreResultBean(cgl.h(nk8.e(next.getSnoreResultBean())));
                        dBOsaResultL.setTypicalFragmentBeanList(cgl.h(nk8.e(next.getTypicalFragmentBeanList())));
                        dBOsaResultL.setOsaFeature(nk8.e(next.getOsaFeature()));
                        dBOsaResultL.setSleepBreathType(next.getSleepBreathType());
                        dBOsaResultL.setInvalidSpo2Ratio(next.getInvalidSpo2Ratio());
                        dBOsaResultL.setSnoreRatio(next.getSnoreRatio());
                        dBOsaResultL.setExtension(next.getExtension());
                        dBOsaResultL.setSilencedRatio(next.getSilencedRatio());
                        dBOsaResultL.setSilencedTime(next.getSilencedTime());
                        if (dBOsaResultL.getModifiedTimestamp() > 0) {
                            dBOsaResultL.setUpdated(1);
                        }
                        copyOnWriteArrayList.add(dBOsaResultL);
                    }
                    long jA = h55.a(date);
                    n80.b(1).a("", jA, jA, true);
                } else {
                    wm4.d("OsaResultStore", "local has history data! don't save data, date is: " + date);
                }
            }
        }
        if (!(copyOnWriteArrayList.isEmpty() ? true : true ^ this.d.a(copyOnWriteArrayList).isEmpty())) {
            return 101001;
        }
        q42.deviceDataSync.a(osaLevel, iMax);
        if (z) {
            z12.e(this.a, 25);
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<OsaResultBean> g(List<DBOsaResult> list, DataReadOption dataReadOption) {
        if (l80.b(list)) {
            wm4.d("OsaResultStore", "convertList dbList is null or empty!");
            return null;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (DBOsaResult dBOsaResult : list) {
            OsaResultBean osaResultBean = new OsaResultBean();
            osaResultBean.setSsoid(dBOsaResult.getSsoid());
            osaResultBean.setDate(dBOsaResult.getDate());
            osaResultBean.setTimezone(dBOsaResult.getTimezone());
            osaResultBean.setRecordTimeInterval(nk8.d(dBOsaResult.getRecordTimeInterval(), SnoreRecordTimeInterval.class));
            osaResultBean.setOsaLevel(dBOsaResult.getOsaLevel());
            osaResultBean.setAhi(dBOsaResult.getAhi());
            osaResultBean.setFromType(dBOsaResult.getFromType());
            osaResultBean.setSilencedRatio(dBOsaResult.getSilencedRatio());
            osaResultBean.setSilencedTime(dBOsaResult.getSilencedTime());
            osaResultBean.setExtension(dBOsaResult.getExtension());
            osaResultBean.setVersion(dBOsaResult.getVersion());
            if ("osa_incomplete_result".equals(dataReadOption.getDataReadType())) {
                SnoreResultBean snoreResultBean = (SnoreResultBean) nk8.a(cgl.N(dBOsaResult.getSnoreResultBean()), SnoreResultBean.class);
                if (snoreResultBean != null) {
                    snoreResultBean.getSnoreDbBuff().clear();
                }
                osaResultBean.setSnoreResultBean(snoreResultBean);
            } else {
                osaResultBean.setFirstSleepTime(dBOsaResult.getFirstSleepTime());
                osaResultBean.setLastSleepTime(dBOsaResult.getLastSleepTime());
                osaResultBean.setFirstSpo2Time(dBOsaResult.getFirstSpo2Time());
                osaResultBean.setLastSpo2Time(dBOsaResult.getLastSpo2Time());
                osaResultBean.setFirstHrvTime(dBOsaResult.getFirstHrvTime());
                osaResultBean.setLastHrvTime(dBOsaResult.getLastHrvTime());
                osaResultBean.setFirstSnoreInfoTime(dBOsaResult.getFirstSnoreInfoTime());
                osaResultBean.setLastSnoreInfoTime(dBOsaResult.getLastSnoreInfoTime());
                SnoreResultBean snoreResultBean2 = (SnoreResultBean) nk8.a(cgl.N(dBOsaResult.getSnoreResultBean()), SnoreResultBean.class);
                if (snoreResultBean2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (SnoreDbBuff snoreDbBuff : snoreResultBean2.getSnoreDbBuff()) {
                        if (snoreDbBuff.getUtcTimestamp() < dBOsaResult.getFirstSleepTime() || snoreDbBuff.getUtcTimestamp() > dBOsaResult.getLastSleepTime()) {
                            arrayList.add(snoreDbBuff);
                        }
                    }
                    snoreResultBean2.getSnoreDbBuff().removeAll(arrayList);
                }
                osaResultBean.setSnoreResultBean(snoreResultBean2);
                osaResultBean.setTypicalFragmentBeanList(nk8.d(cgl.N(dBOsaResult.getTypicalFragmentBeanList()), TypicalFragmentBean.class));
                osaResultBean.setTypicalFragmentNum(dBOsaResult.getTypicalFragmentNum());
                osaResultBean.setOsaFeature(nk8.d(dBOsaResult.getOsaFeature(), Float.class));
                osaResultBean.setSleepBreathType(dBOsaResult.getSleepBreathType());
                osaResultBean.setInvalidSpo2Ratio(dBOsaResult.getInvalidSpo2Ratio());
                osaResultBean.setSnoreRatio(dBOsaResult.getSnoreRatio());
                osaResultBean.setSyncStatus(dBOsaResult.getSyncStatus());
                osaResultBean.setSnoreFileDataIdList(nk8.d(dBOsaResult.getSnoreFileDataIdList(), String.class));
            }
            copyOnWriteArrayList.add(osaResultBean);
        }
        return copyOnWriteArrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws RemoteException {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int sortOrder = dataReadOption.getSortOrder();
        String dataReadType = dataReadOption.getDataReadType();
        int i2 = h55.i(startTime);
        int i3 = h55.i(endTime);
        int[] intConditionArray = dataReadOption instanceof DataReadOptionV2 ? ((DataReadOptionV2) dataReadOption).getIntConditionArray() : null;
        if (!"osa_level".equals(dataReadType)) {
            super.i(i, list, iDataReadResultListener, dataReadOption);
            return;
        }
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, intConditionArray, i2, i3, sortOrder == 0 ? " asc" : " desc");
        wm4.c("OsaResultStore", "str:" + supportSQLiteQueryN.getQuery());
        wx4.k(i, g(this.d.p(supportSQLiteQueryN), dataReadOption), iDataReadResultListener);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBOsaResult> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int sortOrder = dataReadOption.getSortOrder();
        int count = dataReadOption.getCount();
        String dataReadType = dataReadOption.getDataReadType();
        int[] intConditionArray = dataReadOption instanceof DataReadOptionV2 ? ((DataReadOptionV2) dataReadOption).getIntConditionArray() : null;
        wm4.c("OsaResultStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", dataReadType:" + dataReadType + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime + ", intConditionArray: " + Arrays.toString(intConditionArray));
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("OsaResultStore", sb.toString());
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        if ("osa_level".equals(dataReadType)) {
            return null;
        }
        List<DBOsaResult> listQ = intConditionArray != null ? count > 0 ? this.d.q(ssoid, intConditionArray, i, i2, sortOrder, count) : this.d.n(ssoid, intConditionArray, i, i2) : count > 0 ? this.d.i(ssoid, i, i2, sortOrder, count) : this.d.e(ssoid, i, i2);
        if (l80.b(listQ)) {
            wm4.d("OsaResultStore", "readSportHealthData data is null!");
        }
        return listQ;
    }

    public final SupportSQLiteQuery n(String str, int[] iArr, int i, int i2, String str2) {
        String str3;
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (iArr != null) {
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < iArr.length; i3++) {
                sb.append(iArr[i3]);
                if (i3 < iArr.length - 1) {
                    sb.append(Consistents.CONTACT_DOS);
                }
            }
            str3 = "ssoid = ? and date between ? and ? and version in (" + ((Object) sb) + ")";
        } else {
            str3 = "ssoid = ? and date between ? and ?";
        }
        return SupportSQLiteQueryBuilder.builder("DBOsaResult").columns(new String[]{"date", "ssoid", "osa_level", "ahi", "from_type, version"}).groupBy(e4l.a(4)).orderBy("date" + str2).selection(str3, objArr).create();
    }

    public final void o(OsaResultBean osaResultBean, int i) {
        if (osaResultBean.getSnoreResultBean() != null && !l80.b(osaResultBean.getSnoreResultBean().getSnoreDbBuff())) {
            osaResultBean.getSnoreResultBean().setDate(i);
            Iterator<SnoreDbBuff> it = osaResultBean.getSnoreResultBean().getSnoreDbBuff().iterator();
            while (it.hasNext()) {
                it.next().setDate(i);
            }
        }
        if (l80.b(osaResultBean.getTypicalFragmentBeanList())) {
            return;
        }
        Iterator<TypicalFragmentBean> it2 = osaResultBean.getTypicalFragmentBeanList().iterator();
        while (it2.hasNext()) {
            it2.next().setDate(i);
        }
    }
}
