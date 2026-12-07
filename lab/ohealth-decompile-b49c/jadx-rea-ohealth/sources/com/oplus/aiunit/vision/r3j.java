package com.oplus.aiunit.vision;

import android.text.format.DateFormat;
import androidx.annotation.NonNull;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class r3j {
    public final long a;
    public final long b;
    public final List<SleepUnitData> c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public long n;
    public long o;
    public Integer p;

    public r3j(long j, long j2, @NonNull List<SleepUnitData> list) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = j;
        this.b = j2;
        arrayList.clear();
        arrayList.addAll(list);
        if (!list.isEmpty()) {
            this.n = list.get(0).getTimestamp();
            this.o = list.get(list.size() - 1).getTimestamp() + list.get(list.size() - 1).getDuration();
            this.p = list.get(0).getDeviceType();
            f2b.c("SleepFrgBean", "init date:" + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j2)) + "/startTime:" + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", this.n)) + "/endTime:" + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", this.o)) + "/deviceType:" + this.p);
        }
        q();
    }

    public final void a() {
        if (this.d > 0) {
            if (this.e > 0) {
                this.k = (int) Math.ceil((r1 * 100.0f) / r0);
            }
            if (this.g > 0) {
                this.m = (int) Math.ceil((r0 * 100.0f) / this.d);
            }
        }
        this.l = (100 - this.k) - this.m;
    }

    public int b() {
        return this.k;
    }

    public Integer c() {
        return this.p;
    }

    public long d() {
        if (this.c.size() <= 0) {
            return 0L;
        }
        SleepUnitData sleepUnitData = this.c.get(r4.size() - 1);
        return sleepUnitData.getTimestamp() + sleepUnitData.getDuration();
    }

    public int e() {
        return this.l;
    }

    public int f() {
        return this.m;
    }

    public long g() {
        return this.n;
    }

    public long h() {
        return this.o;
    }

    public List<SleepUnitData> i() {
        return this.c;
    }

    public long j() {
        if (this.c.size() > 0) {
            return this.c.get(0).getTimestamp();
        }
        return 0L;
    }

    public int k() {
        return this.e;
    }

    public int l() {
        return this.f;
    }

    public int m() {
        return this.g;
    }

    public int n() {
        return this.d;
    }

    public int o() {
        return this.h;
    }

    public int p() {
        return this.i;
    }

    public final void q() {
        int i = 0;
        while (true) {
            if (i >= this.c.size()) {
                break;
            }
            SleepUnitData sleepUnitData = this.c.get(i);
            if (sleepUnitData.getDuration() < 60000) {
                f2b.g("SleepFrgBean", "Sleep time is less than 1 minute");
                break;
            }
            int duration = (int) (sleepUnitData.getDuration() / 60000);
            int type = sleepUnitData.getType();
            if (type == 1) {
                this.e += duration;
            } else if (type == 2) {
                this.f += duration;
            } else if (type == 3) {
                this.g += duration;
            } else if (type == 4) {
                this.h += duration;
                this.i++;
            }
            i++;
        }
        int i2 = this.e + this.f + this.g;
        this.d = i2;
        this.j = i2 < 120;
        a();
    }

    public boolean r() {
        return this.j;
    }

    @NonNull
    public String toString() {
        return "SleepFrgBean{date=" + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", this.b)) + "totalSleepTime=" + this.d + ", totalDeepSleepTime=" + this.e + ", totalLightlySleepTime=" + this.f + ", totalRemSleepTime=" + this.g + ", totalWakeTime=" + this.h + ", wakeCount=" + this.i + AbstractJsonLexerKt.END_OBJ;
    }
}
