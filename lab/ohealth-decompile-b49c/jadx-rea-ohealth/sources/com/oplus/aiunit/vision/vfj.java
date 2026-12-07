package com.oplus.aiunit.vision;

import com.heytap.health.sleep.bean.SleepDayBean;

/* loaded from: classes11.dex */
public class vfj extends owi {
    public void a() {
        int i = this.b;
        if (i <= 2) {
            this.c = 11;
            this.d = 14;
        } else if (i <= 5) {
            this.c = 10;
            this.d = 13;
        } else if (i <= 13) {
            this.c = 9;
            this.d = 11;
        } else if (i <= 17) {
            this.c = 8;
            this.d = 10;
        } else if (i <= 64) {
            this.c = 7;
            this.d = 9;
        } else {
            this.c = 7;
            this.d = 8;
        }
        int i2 = this.c * 60;
        this.c = i2;
        int i3 = this.d * 60;
        this.d = i3;
        this.e = (i2 + i3) / 2;
        f2b.c("SleepComposite", "minMinute:" + this.c + "maxMinute:" + this.d + "/age:" + this.b + "/centre:" + this.e);
    }

    public int b(SleepDayBean sleepDayBean) {
        this.b = sleepDayBean.getAge();
        a();
        int totalSleepTime = (int) sleepDayBean.getTotalSleepTime();
        int i = this.c;
        if (totalSleepTime < i) {
            return totalSleepTime - i;
        }
        int i2 = this.d;
        if (totalSleepTime <= i2) {
            return 0;
        }
        return totalSleepTime - i2;
    }
}
