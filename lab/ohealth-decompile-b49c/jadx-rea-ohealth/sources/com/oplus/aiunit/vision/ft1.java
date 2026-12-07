package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public class ft1 extends tck {
    public static final Object d = new Object();
    public final os1 c = this.b.o();

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        Iterator<SportHealthData> it = list.iterator();
        while (it.hasNext()) {
            d((DBBloodOxygenSaturationDataStat) it.next(), z);
        }
    }

    public final int b(int i, int i2, int i3) {
        return i3 == 0 ? i2 > 0 ? i2 : i : Math.max(i2, i);
    }

    public final int c(int i, int i2, int i3) {
        if (i3 == 0) {
            if (i2 <= 0) {
                return i;
            }
        } else if (i > 0) {
            return Math.min(i2, i);
        }
        return i2;
    }

    public final void d(DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat, boolean z) {
        synchronized (d) {
            try {
                String ssoid = dBBloodOxygenSaturationDataStat.getSsoid();
                int date = dBBloodOxygenSaturationDataStat.getDate();
                DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStatM = this.c.m(ssoid, date);
                wm4.a("BloodOxygenSaturationStatProcess", " insertOrUpdate() db stat data = " + dBBloodOxygenSaturationDataStat + ", date = " + date);
                wm4.a("BloodOxygenSaturationStatProcess", " insertOrUpdate() old data = " + dBBloodOxygenSaturationDataStatM + ", date = " + date);
                if (dBBloodOxygenSaturationDataStatM != null) {
                    if (!cgl.L(Integer.valueOf(dBBloodOxygenSaturationDataStat.getMaxBloodOxygenSaturation())) && dBBloodOxygenSaturationDataStat.getMaxBloodOxygenSaturation() != dBBloodOxygenSaturationDataStatM.getMaxBloodOxygenSaturation()) {
                        dBBloodOxygenSaturationDataStatM.setMaxBloodOxygenSaturation(b(dBBloodOxygenSaturationDataStatM.getMaxBloodOxygenSaturation(), dBBloodOxygenSaturationDataStat.getMaxBloodOxygenSaturation(), dBBloodOxygenSaturationDataStat.getSyncStatus()));
                        z = true;
                    }
                    if (!cgl.L(Integer.valueOf(dBBloodOxygenSaturationDataStat.getMinBloodOxygenSaturation())) && dBBloodOxygenSaturationDataStat.getMinBloodOxygenSaturation() != dBBloodOxygenSaturationDataStatM.getMinBloodOxygenSaturation()) {
                        dBBloodOxygenSaturationDataStatM.setMinBloodOxygenSaturation(c(dBBloodOxygenSaturationDataStatM.getMinBloodOxygenSaturation(), dBBloodOxygenSaturationDataStat.getMinBloodOxygenSaturation(), dBBloodOxygenSaturationDataStat.getSyncStatus()));
                        z = true;
                    }
                    if (!cgl.L(Integer.valueOf(dBBloodOxygenSaturationDataStat.getAverageBloodOxygenSaturation())) && (cgl.L(Integer.valueOf(dBBloodOxygenSaturationDataStatM.getAverageBloodOxygenSaturation())) || dBBloodOxygenSaturationDataStat.getAverageBloodOxygenSaturation() != dBBloodOxygenSaturationDataStatM.getAverageBloodOxygenSaturation())) {
                        dBBloodOxygenSaturationDataStatM.setAverageBloodOxygenSaturation(dBBloodOxygenSaturationDataStat.getAverageBloodOxygenSaturation());
                        z = true;
                    }
                    if (dBBloodOxygenSaturationDataStat.getBloodOxygenSaturationDrop() != 0 && dBBloodOxygenSaturationDataStat.getBloodOxygenSaturationDrop() != dBBloodOxygenSaturationDataStatM.getBloodOxygenSaturationDrop()) {
                        dBBloodOxygenSaturationDataStatM.setBloodOxygenSaturationDrop(dBBloodOxygenSaturationDataStat.getBloodOxygenSaturationDrop());
                        z = true;
                    }
                    if (dBBloodOxygenSaturationDataStat.getLowBloodOxygenSaturationTotalTime() > dBBloodOxygenSaturationDataStatM.getLowBloodOxygenSaturationTotalTime()) {
                        dBBloodOxygenSaturationDataStatM.setLowBloodOxygenSaturationTotalTime(dBBloodOxygenSaturationDataStat.getLowBloodOxygenSaturationTotalTime());
                        z = true;
                    }
                    if (dBBloodOxygenSaturationDataStat.getLowBloodOxygenSaturationDay() != dBBloodOxygenSaturationDataStatM.getLowBloodOxygenSaturationDay()) {
                        dBBloodOxygenSaturationDataStatM.setLowBloodOxygenSaturationDay(dBBloodOxygenSaturationDataStat.getLowBloodOxygenSaturationDay());
                        z = true;
                    }
                    if (TextUtils.isEmpty(dBBloodOxygenSaturationDataStatM.getTimezone())) {
                        dBBloodOxygenSaturationDataStatM.setTimezone(h55.s(null));
                    }
                    if (!Objects.equals(dBBloodOxygenSaturationDataStat.getMetadata(), dBBloodOxygenSaturationDataStatM.getMetadata())) {
                        dBBloodOxygenSaturationDataStatM.setMetadata(cgl.O(dBBloodOxygenSaturationDataStatM.getMetadata(), dBBloodOxygenSaturationDataStat.getMetadata()));
                        z = true;
                    }
                    if (dBBloodOxygenSaturationDataStat.getModifiedTimestamp() > dBBloodOxygenSaturationDataStatM.getModifiedTimestamp()) {
                        dBBloodOxygenSaturationDataStatM.setModifiedTimestamp(dBBloodOxygenSaturationDataStat.getModifiedTimestamp());
                    }
                    wm4.a("BloodOxygenSaturationStatProcess", " insertOrUpdate() old data need update!, date = " + date);
                    if (z && dBBloodOxygenSaturationDataStat.getSyncStatus() == 0) {
                        dBBloodOxygenSaturationDataStatM.setSyncStatus(0);
                        dBBloodOxygenSaturationDataStatM.setUpdated(1);
                        wm4.c("BloodOxygenSaturationStatProcess", "insertOrUpdate() old data need update sync cloud!, date = " + date);
                    }
                    if (!cgl.t(dBBloodOxygenSaturationDataStat.getClientDataId()) && dBBloodOxygenSaturationDataStat.getModifiedTimestamp() > 0) {
                        dBBloodOxygenSaturationDataStatM.setClientDataId(dBBloodOxygenSaturationDataStat.getClientDataId());
                    }
                    this.c.o(dBBloodOxygenSaturationDataStatM);
                } else {
                    if (cgl.t(dBBloodOxygenSaturationDataStat.getClientDataId())) {
                        dBBloodOxygenSaturationDataStat.setClientDataId(cgl.o());
                    }
                    if (TextUtils.isEmpty(dBBloodOxygenSaturationDataStat.getTimezone())) {
                        dBBloodOxygenSaturationDataStat.setTimezone(h55.s(null));
                    }
                    wm4.c("BloodOxygenSaturationStatProcess", " insertOrUpdate() insert result = " + this.c.n(dBBloodOxygenSaturationDataStat).longValue() + ", date = " + date);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
