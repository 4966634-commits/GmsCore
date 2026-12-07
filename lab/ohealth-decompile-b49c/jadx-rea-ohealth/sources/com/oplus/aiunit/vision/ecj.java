package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.device.sleep.SleepModeRepository;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings2.SleepSettingEntity;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wsport.data.SleepSettingBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

/* loaded from: classes11.dex */
public class ecj {
    public static Map<String, ecj> j = new HashMap();
    public final String g;
    public String h;
    public final CopyOnWriteArrayList<sw9> b = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<qw9> c = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<rw9> d = new CopyOnWriteArrayList<>();
    public final SleepSettingEntity e = new SleepSettingEntity();
    public final List<SportHealthSetting> f = new ArrayList();
    public boolean i = false;
    public final pbj a = new pbj();

    public ecj(String str) {
        this.g = str;
    }

    public static /* synthetic */ void e(AtomicInteger atomicInteger, CountDownLatch countDownLatch, sw9 sw9Var, SportHealthSetting sportHealthSetting, Throwable th) {
        f2b.o("Sleep-Setting", "Change Sleep setting success, save to db fail=" + th);
        atomicInteger.addAndGet(1);
        countDownLatch.countDown();
        if (countDownLatch.getCount() == 0) {
            sw9Var.d(sportHealthSetting, 2);
        }
    }

    public static ecj m(String str) {
        ecj ecjVar = j.get(str);
        if (ecjVar != null) {
            return ecjVar;
        }
        ecj ecjVar2 = new ecj(str);
        j.put(str, ecjVar2);
        return ecjVar2;
    }

    public void A(sw9 sw9Var) {
        f2b.o("Sleep-Setting", "removeSettingChangedListener" + sw9Var.toString());
        this.b.remove(sw9Var);
    }

    public void B(final SportHealthSetting sportHealthSetting, Map<SportHealthSetting, String> map) {
        f2b.o("Sleep-Setting", "sendDataToDevices data type =  " + sportHealthSetting.name());
        if (o()) {
            nbj.b(n(), sportHealthSetting, map, new ci3() { // from class: com.oplus.aiunit.vision.ybj
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    f2b.o("Sleep-Setting", "changeSleepSetting2Devices type=" + sportHealthSetting.name() + ", result =" + ((Integer) obj));
                }
            });
        } else {
            f2b.o("Sleep-Setting", "Devices no connect,please try again");
        }
    }

    public void C(String str) {
        this.h = str;
    }

    public void f(qw9 qw9Var) {
        if (this.c.contains(qw9Var)) {
            return;
        }
        this.c.add(qw9Var);
    }

    public void g(rw9 rw9Var) {
        if (this.d.contains(rw9Var)) {
            return;
        }
        this.d.add(rw9Var);
        if (this.i) {
            rw9Var.onLoadComplete();
        }
    }

    public void h(sw9 sw9Var) {
        if (this.b.contains(sw9Var)) {
            return;
        }
        this.b.add(sw9Var);
    }

    @SuppressLint({"CheckResult"})
    public void i(SportHealthSetting sportHealthSetting, Map<SportHealthSetting, String> map, @NonNull sw9 sw9Var) {
        y(sportHealthSetting, map, sw9Var);
        B(sportHealthSetting, map);
    }

    @SuppressLint({"CheckResult"})
    public void j(Map<SportHealthSetting, String> map, @NonNull final pw9 pw9Var) {
        y(SportHealthSetting.USER_REST_NEW, map, new sw9() { // from class: com.oplus.aiunit.vision.dcj
            @Override // com.oplus.aiunit.vision.sw9
            public final void d(SportHealthSetting sportHealthSetting, int i) {
                this.i.p(pw9Var, sportHealthSetting, i);
            }
        });
    }

    public final synchronized void k(SportHealthSetting sportHealthSetting) {
        this.f.remove(sportHealthSetting);
        if (this.f.isEmpty()) {
            this.i = true;
            w();
        }
    }

    public final List<SportHealthSetting> l() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(SportHealthSetting.USER_REST_NEW);
        arrayList.add(SportHealthSetting.BED_TIME);
        arrayList.add(SportHealthSetting.BED_TIME_SWITCH);
        arrayList.add(SportHealthSetting.STAY_UP_BED_TIME);
        arrayList.add(SportHealthSetting.STAY_UP_BED_TIME_SWITCH);
        arrayList.add(SportHealthSetting.SLEEP_MODEL_SETTINGS);
        arrayList.add(SportHealthSetting.CLOSE_MUSIC);
        arrayList.add(SportHealthSetting.SLEEP_GOAL);
        return arrayList;
    }

    public SleepSettingBean n() {
        return this.e.a();
    }

    public final boolean o() {
        String strQ = jz0.n().q();
        if (strQ != null) {
            return strQ.equals(this.g) || strQ.equals(this.h);
        }
        return false;
    }

    public final /* synthetic */ void p(pw9 pw9Var, SportHealthSetting sportHealthSetting, int i) {
        x(SportHealthSetting.USER_REST_NEW, i);
        pw9Var.a(i);
    }

    public final /* synthetic */ void r(SportHealthSetting sportHealthSetting, CountDownLatch countDownLatch, Map map, AtomicInteger atomicInteger, SportHealthSetting sportHealthSetting2, sw9 sw9Var, Boolean bool) throws Throwable {
        synchronized (this.e) {
            try {
                f2b.o("Sleep-Setting", "Change DB device setting Success, Save to db type=" + sportHealthSetting.name() + ", result=" + bool);
                countDownLatch.countDown();
                if (bool.booleanValue()) {
                    this.e.c(sportHealthSetting, (String) map.get(sportHealthSetting));
                } else {
                    atomicInteger.addAndGet(1);
                }
                int i = 0;
                x(sportHealthSetting2, 0);
                if (countDownLatch.getCount() == 0) {
                    if (!bool.booleanValue() || atomicInteger.get() != 0) {
                        i = 2;
                    }
                    sw9Var.d(sportHealthSetting2, i);
                    SleepModeRepository.INSTANCE.q(sportHealthSetting, "com.heytap.health.ACTION_SLEEP_SETTING_CHANGED");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public void s() {
        f2b.o("Sleep-Setting", "start load All Sleep Setting");
        this.f.clear();
        this.i = false;
        List<SportHealthSetting> listL = l();
        this.f.addAll(listL);
        Iterator<SportHealthSetting> it = listL.iterator();
        while (it.hasNext()) {
            u(it.next());
        }
    }

    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final void q(SportHealthSetting sportHealthSetting) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = sportHealthSetting == SportHealthSetting.USER_REST_NEW ? fcj.b() : fcj.a(sportHealthSetting, true);
        if (strB.isEmpty()) {
            k(sportHealthSetting);
            f2b.g("Sleep-Setting", "Read preference error, name=" + sportHealthSetting.name() + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return;
        }
        String strB2 = this.e.b(sportHealthSetting);
        f2b.o("Sleep-Setting", "Read preference name=" + sportHealthSetting.name() + " Success, cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        this.e.c(sportHealthSetting, strB);
        x(sportHealthSetting, 0);
        if (strB2 != null && !TextUtils.equals(strB2, strB)) {
            f2b.o("Sleep-Setting", "sleep setting change item: " + sportHealthSetting.name() + ", oldValue: " + strB2 + ", newValue: " + strB);
            v(sportHealthSetting);
        }
        k(sportHealthSetting);
    }

    @SuppressLint({"CheckResult"})
    public void u(final SportHealthSetting sportHealthSetting) {
        ThreadUtils.doInBackground("SleepSet", new Runnable() { // from class: com.oplus.aiunit.vision.bcj
            @Override // java.lang.Runnable
            public final void run() {
                this.i.q(sportHealthSetting);
            }
        });
    }

    public void v(SportHealthSetting sportHealthSetting) {
        Iterator<qw9> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().h(sportHealthSetting);
        }
    }

    public void w() {
        new ArrayList(this.d).forEach(new Consumer() { // from class: com.oplus.aiunit.vision.ccj
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((rw9) obj).onLoadComplete();
            }
        });
    }

    public void x(SportHealthSetting sportHealthSetting, int i) {
        Iterator<sw9> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().d(sportHealthSetting, i);
        }
    }

    @SuppressLint({"CheckResult"})
    public void y(final SportHealthSetting sportHealthSetting, final Map<SportHealthSetting, String> map, @NonNull final sw9 sw9Var) {
        final CountDownLatch countDownLatch = new CountDownLatch(map.size());
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        f2b.o("Sleep-Setting", "data size = " + map.size() + Consistents.CONTACT_DOS + map.get(sportHealthSetting));
        for (final SportHealthSetting sportHealthSetting2 : map.keySet()) {
            f2b.o("Sleep-Setting", " start save =" + map.get(sportHealthSetting2));
            final ecj ecjVar = this;
            this.a.b(sportHealthSetting2, map.get(sportHealthSetting2)).b(new a04() { // from class: com.oplus.aiunit.vision.zbj
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.r(sportHealthSetting, countDownLatch, map, atomicInteger, sportHealthSetting2, sw9Var, (Boolean) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.acj
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    ecj.e(atomicInteger, countDownLatch, sw9Var, sportHealthSetting2, (Throwable) obj);
                }
            });
            this = ecjVar;
        }
    }

    public void z(rw9 rw9Var) {
        this.d.remove(rw9Var);
    }
}
