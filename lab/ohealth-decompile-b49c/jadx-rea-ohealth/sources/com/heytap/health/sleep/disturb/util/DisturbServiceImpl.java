package com.heytap.health.sleep.disturb.util;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.DisturbSleep;
import com.heytap.health.health.sleep.DisturbService;
import com.oplus.aiunit.vision.b4e;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jd6;
import com.oplus.aiunit.vision.v4o;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.List;

@Route(path = "/sleep/DisturbService")
/* loaded from: classes11.dex */
public class DisturbServiceImpl implements DisturbService {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.heytap.health.health.sleep.DisturbService
    public List<DisturbSleep> s0(long j, long j2) {
        if (!b4e.g()) {
            jd6.c("DisturbServiceImpl", "no permission to queryDisturbData");
            return Collections.EMPTY_LIST;
        }
        long jC = b4e.c();
        jd6.c("DisturbServiceImpl", "queryDisturbData startTime = " + j + ", endTime = " + j2 + ", authorizeTime = " + jC);
        int hour = LocalDateTime.ofInstant(Instant.ofEpochMilli(jC), ZoneId.systemDefault()).getHour();
        if (h55.r(jC) < h55.r(j)) {
            return v4o.f(j, j2);
        }
        long epochMilli = hour < 20 ? LocalDateTime.ofInstant(Instant.ofEpochMilli(jC), ZoneId.systemDefault()).withHour(20).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() : LocalDateTime.ofInstant(Instant.ofEpochMilli(jC), ZoneId.systemDefault()).plusDays(1L).withHour(20).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        if (j < epochMilli) {
            j = epochMilli;
        }
        return v4o.f(j, j2);
    }
}
