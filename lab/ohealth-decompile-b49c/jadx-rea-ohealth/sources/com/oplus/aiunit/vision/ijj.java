package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreResultBean;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.snore.DBOsaResult;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbBuff;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreResult;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class ijj extends e8k<DBSnoreDbBuff, SnoreDbBuff> {
    public final ajj d = this.c.G0();
    public final aqd e = this.c.i0();
    public final rpj f = this.c.M0();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<SnoreDbBuff> list) {
        if (l80.b(list)) {
            wm4.d("SnoreDbBuffStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SnoreDbBuffStore", "saveSportHealthData size is " + list.size());
        List<DBSnoreDbBuff> listD = nk8.d(nk8.g(list), DBSnoreDbBuff.class);
        if (l80.b(listD)) {
            wm4.d("SnoreDbBuffStore", "save data change to db data list is null or empty!");
            return 101001;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList<DBSnoreDbBuff> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
        for (DBSnoreDbBuff dBSnoreDbBuff : listD) {
            dBSnoreDbBuff.setDate(h55.i(h55.p(dBSnoreDbBuff.getUtcTimestamp())));
            int mode = dBSnoreDbBuff.getMode();
            if (mode == 1) {
                copyOnWriteArrayList2.add(dBSnoreDbBuff);
            } else if (mode == 2) {
                copyOnWriteArrayList.add(dBSnoreDbBuff);
            }
        }
        return (o(copyOnWriteArrayList) && n(copyOnWriteArrayList2)) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SnoreDbBuff> g(List<DBSnoreDbBuff> list, DataReadOption dataReadOption) {
        return i25.a.H(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSnoreDbBuff> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int readSportMode = dataReadOption.getReadSportMode();
        wm4.c("SnoreDbBuffStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SnoreDbBuffStore", sb.toString());
        return this.d.b(ssoid, readSportMode, startTime, endTime);
    }

    public final boolean n(CopyOnWriteArrayList<DBSnoreDbBuff> copyOnWriteArrayList) {
        if (l80.b(copyOnWriteArrayList)) {
            return true;
        }
        String ssoid = copyOnWriteArrayList.get(0).getSsoid();
        int date = copyOnWriteArrayList.get(0).getDate();
        List<DBSnoreDbBuff> listN = this.d.n(ssoid, 1, date, date);
        if (!l80.b(listN)) {
            this.d.j(listN);
        }
        return this.d.a(copyOnWriteArrayList).size() > 0;
    }

    public final boolean o(List<DBSnoreDbBuff> list) {
        if (!l80.b(list)) {
            String ssoid = list.get(0).getSsoid();
            int date = list.get(0).getDate();
            int i = h55.i(System.currentTimeMillis());
            boolean z = this.d.a(list).size() > 0;
            DBSnoreResult dBSnoreResultF = this.f.f(ssoid, date);
            if (dBSnoreResultF != null && date == i) {
                List listD = nk8.d(dBSnoreResultF.getSnoreDbBuff(), SnoreDbBuff.class);
                if (l80.b(listD)) {
                    wm4.d("SnoreDbBuffStore", "saveSecondData snoreDbBuffs from dbSnoreResult is null or empty!");
                    return false;
                }
                List<DBSnoreDbBuff> listE = this.d.e(ssoid, date, date);
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                for (DBSnoreDbBuff dBSnoreDbBuff : listE) {
                    if (2 == dBSnoreDbBuff.getMode()) {
                        Iterator it = listD.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                copyOnWriteArrayList.add(dBSnoreDbBuff);
                                break;
                            }
                            SnoreDbBuff snoreDbBuff = (SnoreDbBuff) it.next();
                            if (snoreDbBuff.getUtcTimestamp() > dBSnoreDbBuff.getUtcTimestamp() || dBSnoreDbBuff.getUtcTimestamp() > snoreDbBuff.getUtcTimestamp() + 60000) {
                            }
                        }
                    }
                }
                if (!l80.b(copyOnWriteArrayList)) {
                    this.d.j(copyOnWriteArrayList);
                    listE.removeAll(copyOnWriteArrayList);
                }
                p(ssoid, date, dBSnoreResultF, listE);
                return z;
            }
            wm4.d("SnoreDbBuffStore", "saveSecondData dbSnoreResult is null or data not belongs today!");
        }
        return true;
    }

    public final void p(String str, int i, DBSnoreResult dBSnoreResult, List<DBSnoreDbBuff> list) {
        DBOsaResult dBOsaResultD = this.e.d(str, i);
        List<SnoreDbBuff> listD = nk8.d(nk8.g(list), SnoreDbBuff.class);
        if (listD == null) {
            listD = new ArrayList<>();
        }
        wm4.b("SnoreDbBuffStore", "数据库查到的SnoreBuffer:" + listD.size());
        dBSnoreResult.setSnoreDbBuff(nk8.g(listD));
        this.f.b(dBSnoreResult);
        SnoreResultBean snoreResultBean = new SnoreResultBean();
        snoreResultBean.setSsoid(dBSnoreResult.getSsoid());
        snoreResultBean.setDate(dBSnoreResult.getDate());
        snoreResultBean.setTimezone(dBSnoreResult.getTimezone());
        snoreResultBean.setSnoreDbBuff(listD);
        snoreResultBean.setSnoreDbBuffLen(dBSnoreResult.getSnoreDbBuffLen());
        snoreResultBean.setSnoreMeanDb(dBSnoreResult.getSnoreMeanDb());
        snoreResultBean.setSnoreMaxDb(dBSnoreResult.getSnoreMaxDb());
        snoreResultBean.setSnoreSumTimeMs(dBSnoreResult.getSnoreSumTimeMs());
        snoreResultBean.setSnoreSumNum(dBSnoreResult.getSnoreSumNum());
        snoreResultBean.setExtension(dBSnoreResult.getExtension());
        if (dBOsaResultD != null) {
            dBOsaResultD.setSnoreResultBean(cgl.h(nk8.g(snoreResultBean)));
            dBOsaResultD.setUpdated(1);
            this.e.m(dBOsaResultD);
        }
    }
}
