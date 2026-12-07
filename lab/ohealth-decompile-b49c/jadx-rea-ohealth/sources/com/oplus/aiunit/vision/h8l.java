package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class h8l {
    public long b;
    public long c;
    public long d;
    public ArrayList<b> a = new ArrayList<>();
    public final int e = -1;
    public List<TimeStampedData> f = new ArrayList();
    public int g = 0;
    public int h = 0;
    public kal i = new kal();

    public static class a {
        public int a = 0;
        public double b = AudioStats.AUDIO_AMPLITUDE_NONE;
        public double c = AudioStats.AUDIO_AMPLITUDE_NONE;
        public long d;

        @NonNull
        public String toString() {
            return "ElementMinute{step=" + this.a + ", calorie=" + this.b + ", distance=" + this.c + ", timeStamp=" + this.d + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static class b {
        public int a;
        public double b;
        public double c;
        public long d;

        public b(int i, double d, double d2, long j) {
            this.a = i;
            this.c = d2;
            this.b = d;
            this.d = j;
        }

        @NonNull
        public String toString() {
            return "ElementStep{step=" + this.a + ", distance=" + this.b + ", calorie=" + this.c + ", time=" + this.d + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public void a(b bVar) {
        this.a.add(bVar);
        d(bVar);
    }

    public int b() {
        int iMax = 0;
        for (int i = 0; i < this.f.size(); i++) {
            iMax = (int) Math.max(iMax, this.f.get(i).getY());
        }
        return iMax;
    }

    public List<a> c() {
        ArrayList arrayList = new ArrayList();
        a aVar = new a();
        long j = this.a.get(r2.size() - 1).d;
        Iterator<b> it = this.a.iterator();
        b next = it.next();
        int i = 0;
        while (true) {
            long j2 = this.b;
            if ((i * 60) + j2 > j) {
                return arrayList;
            }
            i++;
            long j3 = j2 + (i * 60);
            if (j3 > next.d) {
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                    int i2 = next.a;
                    if (i2 != -1) {
                        if (j3 >= next.d) {
                            aVar.a += i2;
                            aVar.c += next.b;
                            aVar.b += next.c;
                        } else {
                            aVar.d = j3;
                            if (aVar.a != 0) {
                                arrayList.add(aVar);
                            }
                            aVar = new a();
                            aVar.a = next.a;
                            aVar.c = next.b;
                            aVar.b = next.c;
                        }
                    }
                }
            }
        }
    }

    public final void d(b bVar) {
        if (bVar.a == -1) {
            f2b.o("StepDetail", "countStepRate VALUE_PAUSE");
            this.g = (int) (this.g + bVar.d);
            return;
        }
        int i = (int) ((bVar.d - this.b) - this.g);
        if (i == 0 && this.f.isEmpty()) {
            this.f.add(new TimeStampedData(60000L, 0.0f));
            return;
        }
        int size = (((i / 60) + (i % 60 == 0 ? 0 : 1)) - this.f.size()) + this.h;
        f2b.o("StepDetail", "countStepRate mStartTime=" + this.b + " element.time=" + bVar.d + " mPauseTimeAll=" + this.g + " addNum=" + size + " element.step=" + bVar.a);
        for (int i2 = 0; i2 < size; i2++) {
            TimeStampedData timeStampedData = new TimeStampedData();
            List<TimeStampedData> list = this.f;
            timeStampedData.setTimestamp(list.get(list.size() - 1).getTimestamp() + 60000);
            this.f.add(timeStampedData);
        }
        if (this.f.isEmpty()) {
            return;
        }
        List<TimeStampedData> list2 = this.f;
        int y = (int) (list2.get(list2.size() - 1).getY() + bVar.a);
        List<TimeStampedData> list3 = this.f;
        list3.get(list3.size() - 1).setY(y);
    }

    public List<TimeStampedData> e() {
        return this.f;
    }

    public void f() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.c = jCurrentTimeMillis;
        a(new b(0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, jCurrentTimeMillis / 1000));
    }

    public void g() {
        a(new b(-1, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, ((int) (System.currentTimeMillis() - this.c)) / 1000));
    }

    public final void h(int i) {
        if (i == 10 && hnh.l().h("open_phone_step_counter", true)) {
            this.i.a(c(), i);
        }
    }

    public void i() {
        List<TimeStampedData> list = this.f;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f.add(0, new TimeStampedData(0L, (int) this.f.get(0).getY()));
        TimeStampedData timeStampedData = this.f.get(r0.size() - 1);
        int i = ((int) ((this.a.get(r1.size() - 1).d - this.b) - this.g)) % 60;
        if (i == 0) {
            return;
        }
        if (i < 10) {
            this.f.remove(r6.size() - 1);
        } else {
            timeStampedData.setY((int) ((timeStampedData.getY() * 60.0f) / i));
            timeStampedData.setTimestamp(timeStampedData.getTimestamp() - ((60 - i) * 1000));
        }
    }

    public void j(List<TimeStampedData> list) {
        this.f = list;
        this.h = list.size();
    }

    public void k() {
        this.b = System.currentTimeMillis() / 1000;
        this.d = (System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000;
        a(new b(0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, this.b));
    }

    public void l(int i) {
        h(i);
        i();
    }

    public void m(int i, double d, double d2, long j) {
        a(new b(i, d, d2, j + this.d));
    }
}
