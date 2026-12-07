package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Message;
import androidx.camera.video.AudioStats;
import androidx.media3.common.C;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.provider.SportHealthProvider;
import com.oplus.aiunit.vision.fp0;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* loaded from: classes7.dex */
public class yd5 extends vxk {
    public static int s;
    public static int t;
    public long c;
    public double d;
    public double e;
    public long f;
    public c8l g;
    public long h;
    public int i;
    public long j;
    public long k;
    public vyk l;
    public double m;
    public double n;
    public boolean o;
    public long p;
    public JobScheduler q;
    public BroadcastReceiver r;

    public class a extends yv0<CommonBackBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.o("DefaultMode2", "getCurrentDayTotalStepsFromDb ： errorCode =" + commonBackBean.getErrorCode());
            f2b.c("DefaultMode2", "getCurrentDayTotalStepsFromDb ： data = " + commonBackBean.getObj());
            List list = (List) commonBackBean.getObj();
            if (list == null || list.size() <= 0) {
                return;
            }
            if (hnh.l().h("open_phone_step_counter", true)) {
                yd5.this.O(list);
            } else {
                yd5.this.P(list);
            }
        }
    }

    public class b extends yv0<Integer> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(Integer num) {
            f2b.c("DefaultMode2", "getCurStepGoal() : " + num);
            hnh.l().z("cur_step_goal", num.intValue());
            if (num.intValue() != yd5.this.l.e()) {
                yd5.this.l.j(num.intValue());
                yd5.this.c0(num.intValue());
            }
            yd5.this.A();
        }
    }

    public class c extends yv0<CommonBackBean> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.g("DefaultMode2", "insertSportDataDetail errorCode is: " + commonBackBean.getErrorCode());
            f2b.c("DefaultMode2", "insertSportDataDetail Object is: " + commonBackBean.getObj().toString());
            if (commonBackBean.getErrorCode() == 0 && bdl.i().n()) {
                yd5.this.f++;
                yd5 yd5Var = yd5.this;
                yd5Var.N(yd5Var.f);
            }
        }
    }

    public class d extends yv0<CommonBackBean> {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.o("DefaultMode2", "syncStepStat onResult");
            f2b.o("DefaultMode2", "syncStepStat errorCode:" + commonBackBean.getErrorCode());
        }
    }

    public class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            f2b.c("DefaultMode2", "mScreenOffReceiver onReceive()");
            String action = intent.getAction();
            action.getClass();
            switch (action) {
                case "android.intent.action.SCREEN_OFF":
                    yd5.this.o = false;
                    break;
                case "android.intent.action.SCREEN_ON":
                    yd5.this.o = true;
                    yd5.this.L(true);
                    break;
                case "com.heytap.health.action_data_refresh":
                    if (1 == intent.getIntExtra("refresh_type", 0)) {
                        yd5.this.a.removeMessages(3);
                        yd5.this.a.sendEmptyMessageDelayed(3, 1000L);
                        break;
                    }
                    break;
            }
        }
    }

    public class f implements fp0.a {
        public final /* synthetic */ boolean a;

        public f(boolean z) {
            this.a = z;
        }

        @Override // com.oplus.aiunit.vision.fp0.a
        public void a(int i) {
            f2b.o("DefaultMode2", "getStepFromAssScreen step: " + i + "mLastUpdateStep: " + yd5.this.i);
            long j = (long) i;
            if (j > yd5.this.l.d()) {
                double dC = kel.c(j, 0, AudioStats.AUDIO_AMPLITUDE_NONE);
                double dF = kel.f(j, 0);
                yd5.this.c = j;
                if (dF > yd5.this.l.b()) {
                    yd5.this.e = dF;
                }
                if (dC > yd5.this.d) {
                    yd5.this.d = dC;
                }
                if (!this.a) {
                    yd5.this.i = i;
                    f2b.c("DefaultMode2", "getStepFromAssScreen mLastUpdateStep: " + yd5.this.i);
                }
                yd5 yd5Var = yd5.this;
                yd5Var.V(yd5Var.c, yd5.this.e, yd5.this.d);
                yd5.this.L(true);
                f2b.c("DefaultMode2", "getStepFromAssScreen mLastMinStep: " + yd5.this.c + "; mLastMinDis: " + yd5.this.e + "; mLastMinCal: " + yd5.this.d + "; mLastMinDuration: " + yd5.this.f);
            }
        }
    }

    public yd5(Context context) {
        super(context);
        this.c = 0L;
        this.d = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.e = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.f = -1L;
        this.g = new c8l();
        this.h = 0L;
        this.i = 0;
        this.j = 0L;
        this.k = 0L;
        this.o = true;
        this.p = 0L;
        this.r = new e();
        this.l = new vyk(0L, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, hnh.l().p("cur_step_goal", 8000), this.f);
        this.i = (int) pve.b(this.b);
        this.a.sendEmptyMessageDelayed(1, 60000 - (System.currentTimeMillis() - h55.h(System.currentTimeMillis())));
        D();
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        this.q = jobScheduler;
        jobScheduler.cancel(8024);
    }

    public static /* synthetic */ udd e(CommonBackBean commonBackBean) {
        return commonBackBean.getErrorCode() == 0 ? (commonBackBean.getObj() == null || ((ArrayList) commonBackBean.getObj()).get(0) == null) ? ocd.d0(0) : ocd.d0(Integer.valueOf(Integer.parseInt(((UserGoalInfo) ((ArrayList) commonBackBean.getObj()).get(0)).getValue()))) : ocd.d0(0);
    }

    public final void A() {
        long jH = h55.h(System.currentTimeMillis());
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(h55.r(System.currentTimeMillis()));
        dataReadOption.setEndTime(jH);
        dataReadOption.setDataTable(1002);
        if (hnh.l().h("open_phone_step_counter", true)) {
            dataReadOption.setReadSportMode(-4);
        } else {
            dataReadOption.setReadSportMode(-3);
        }
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new a());
    }

    public void B(boolean z) {
        if (!hnh.l().h("open_phone_step_counter", false) || bdl.i().n()) {
            return;
        }
        fp0.a(this.b, new f(z));
    }

    public void C(Context context) {
    }

    public final void D() {
        if (this.b != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("com.heytap.health.action_data_refresh");
            orf.a(this.b, this.r, intentFilter, 2);
        }
    }

    public final void E(long j, double d2, double d3, long j2, int i) {
        if (j < 0) {
            j = 0;
        }
        if (d2 < AudioStats.AUDIO_AMPLITUDE_NONE) {
            d2 = 0.0d;
        }
        if (d3 < AudioStats.AUDIO_AMPLITUDE_NONE) {
            d3 = 0.0d;
        }
        ArrayList arrayList = new ArrayList();
        SportDataDetail sportDataDetail = new SportDataDetail();
        sportDataDetail.setSsoid(hnh.l().t("user_ssoid"));
        sportDataDetail.setDeviceUniqueId(xim.i());
        sportDataDetail.setStartTimestamp(h55.h(j2));
        sportDataDetail.setEndTimestamp(h55.h(j2) + 60000);
        sportDataDetail.setSteps((int) j);
        sportDataDetail.setCalories((long) (d2 * 1000.0d));
        sportDataDetail.setDistance((int) (d3 * 1000.0d));
        sportDataDetail.setAltitudeOffset(0);
        sportDataDetail.setSportMode(i);
        sportDataDetail.setDeviceType("Phone");
        arrayList.add(sportDataDetail);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1001);
        dataInsertOption.setDatas(arrayList);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new c());
        M();
    }

    public final void F(int i) {
        long jD = this.l.d() - this.c;
        double dA = this.l.a() - this.d;
        double dB = this.l.b() - this.e;
        f2b.c("DefaultMode2", "入库前  mLastMinStep=" + this.c + ", totalSteps = " + this.l.d());
        if (jD > 0) {
            this.c = this.l.d();
            this.d = this.l.a();
            this.e = this.l.b();
            f2b.c("DefaultMode2", "入库增量 = " + jD + "，热量 = " + dA + ", 距离 = " + dB);
            StringBuilder sb = new StringBuilder();
            sb.append("入库后  mLastMinStep=");
            sb.append(this.c);
            f2b.c("DefaultMode2", sb.toString());
            E(jD, dA, dB, System.currentTimeMillis(), i);
        }
    }

    public boolean G() {
        System.currentTimeMillis();
        return s - this.i > 255;
    }

    public final /* synthetic */ void H(Integer num) throws Throwable {
        b0(this.l.d(), this.l.b(), this.l.a(), this.l.c());
    }

    public void I() {
        Context context = this.b;
        if (context != null) {
            try {
                context.unregisterReceiver(this.r);
            } catch (Exception e2) {
                f2b.g("DefaultMode2", "onDestroy:" + e2.getMessage());
            }
        }
    }

    public void J() {
        f2b.c("DefaultMode2", "onStepCounterClean ");
        s = 0;
        this.i = 0;
        t = 0;
        this.c = 0L;
        this.e = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.d = AudioStats.AUDIO_AMPLITUDE_NONE;
        V(0L, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE);
        hnh.l().B("home_rank_location", "");
        hnh.l().B("home_rank_city", "");
        hnh.l().B("home_rank_adcode", "");
        hnh.l().B("home_rank_ranking", "");
        hnh.l().B("home_rank_list", "");
        B(true);
        if (bdl.i().n()) {
            N(0L);
        } else {
            L(true);
        }
    }

    public void K() {
        if (bdl.i().n()) {
            this.a.sendEmptyMessage(4);
            this.a.removeMessages(4);
        }
    }

    @SuppressLint({"CheckResult"})
    public final void L(boolean z) {
        f2b.c("DefaultMode2", "sendData()");
        if (y(z)) {
            M();
        }
    }

    public final void M() {
        v2b.e("DefaultMode2", "sendData() -- canSendData -- mSportsDisplayData.getStep()" + this.l.d());
        this.a.removeMessages(2);
        ocd.d0(0).D0(mqh.f()).d(new a04() { // from class: com.oplus.aiunit.vision.xd5
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.H((Integer) obj);
            }
        });
        this.j = System.currentTimeMillis();
        this.k = this.l.d();
    }

    public final void N(long j) {
        this.f = j;
        double dDoubleValue = new BigDecimal(String.valueOf(j / 60.0d)).setScale(1, 1).doubleValue();
        f2b.c("DefaultMode2", "setDurationOfSportsDisplayData : durationx = " + dDoubleValue);
        if (dDoubleValue > 23.9d) {
            dDoubleValue = 23.9d;
        }
        this.l.h(dDoubleValue);
        W(this.l.c());
    }

    public final void O(List<SportDataStat> list) {
        long totalDuration = 0;
        long totalSteps = 0;
        double totalDistance = 0.0d;
        double totalCalories = 0.0d;
        for (SportDataStat sportDataStat : list) {
            if (sportDataStat.getSportMode() == -4) {
                totalSteps = sportDataStat.getTotalSteps();
                totalDistance = sportDataStat.getTotalDistance() / 1000.0d;
                totalDuration = sportDataStat.getTotalDuration() / 60000;
                totalCalories = sportDataStat.getTotalCalories() / 1000.0d;
            }
        }
        f2b.o("DefaultMode2", "getCurrentDayTotalStepsFromDb ： duration  " + totalDuration);
        if (bdl.i().n() && totalDuration > this.f) {
            N(totalDuration);
        }
        if (totalSteps < this.l.d()) {
            f2b.o("DefaultMode2", "getCurrentDayTotalStepsFromDb ： steps  " + totalSteps + " mSportsDisplayData.getStep() = " + this.l.d());
            return;
        }
        long j = this.c;
        if (totalSteps <= j && totalCalories <= this.d) {
            if (j <= totalSteps || bdl.i().n() || !hnh.l().h("user_first_sync", true)) {
                return;
            }
            f2b.c("DefaultMode2", "getCurrentDayTotalStepsFromDb() mLastMinStep>steps : " + (this.c - totalSteps));
            System.currentTimeMillis();
            T();
            hnh.l().D("user_first_sync", false);
            return;
        }
        f2b.o("DefaultMode2", "getCurrentDayTotalStepsFromDb ： steps  " + totalSteps);
        long j2 = this.c;
        if (j2 == 0 || j2 < totalSteps || this.d < totalCalories) {
            this.c = totalSteps;
            this.e = totalDistance;
            this.d = totalCalories;
        }
        V(totalSteps, totalDistance, totalCalories);
        f2b.c("DefaultMode2", "getCurrentDayTotalStepsFromDb mLastMinStep: " + this.c + "mLastMinDis: " + this.e + "mLastMinCal: " + this.d);
        StringBuilder sb = new StringBuilder();
        sb.append("getCurrentDayTotalStepsFromDb ： steps  ");
        sb.append(this.l.toString());
        f2b.c("DefaultMode2", sb.toString());
        L(true);
    }

    public final void P(List<SportDataStat> list) {
        long totalSteps = 0;
        double totalDistance = 0.0d;
        double totalCalories = 0.0d;
        for (SportDataStat sportDataStat : list) {
            if (sportDataStat.getSportMode() == -3) {
                totalSteps = sportDataStat.getTotalSteps();
                totalCalories = sportDataStat.getTotalCalories() / 1000.0d;
                totalDistance = sportDataStat.getTotalDistance() / 1000.0d;
            }
        }
        this.c = totalSteps;
        this.e = totalDistance;
        this.d = totalCalories;
        V(totalSteps, totalDistance, totalCalories);
        f2b.c("DefaultMode2", "getCurrentDayTotalStepsFromDb device mLastMinStep: " + this.c + "mLastMinDis: " + this.e + "mLastMinCal: " + this.d);
        StringBuilder sb = new StringBuilder();
        sb.append("getCurrentDayTotalStepsFromDb ：device steps  ");
        sb.append(this.l.toString());
        f2b.c("DefaultMode2", sb.toString());
        L(true);
    }

    public void Q() {
        if (!bdl.i().n() || t == 10) {
            return;
        }
        this.a.sendEmptyMessageDelayed(4, 60000L);
    }

    public void R() {
        if (bdl.i().n()) {
            this.a.removeMessages(4);
            hnh.m("extend_step_sp").A("extendstep_last_insert_data2db_time", System.currentTimeMillis());
        }
    }

    public void S() {
        f2b.c("DefaultMode2", "syncDataDelay enter");
        z();
    }

    public final void T() {
        f2b.o("DefaultMode2", "enter syncStepStat");
        if (!pve.h(this.b).equals(h55.g("yyyy-MM-dd"))) {
            f2b.o("DefaultMode2", "syncStepStat  return");
            return;
        }
        SportDataStat sportDataStat = new SportDataStat();
        sportDataStat.setSsoid(bm.a().getSsoid());
        Calendar calendar = Calendar.getInstance();
        int i = (calendar.get(1) * 10000) + ((calendar.get(2) + 1) * 100) + calendar.get(5);
        f2b.o("DefaultMode2", "syncStepStat date =" + i);
        sportDataStat.setDeviceUniqueId(xim.i());
        sportDataStat.setDate(i);
        sportDataStat.setSportMode(-2);
        sportDataStat.setSyncStatus(0);
        sportDataStat.setTotalSteps((int) this.l.d());
        sportDataStat.setTotalDistance((int) (this.l.b() * 1000.0d));
        sportDataStat.setTotalCalories((long) (this.l.a() * 1000.0d));
        DataInsertOption dataInsertOption = new DataInsertOption();
        ArrayList arrayList = new ArrayList();
        arrayList.add(sportDataStat);
        dataInsertOption.setDatas(arrayList);
        dataInsertOption.setDataTable(1002);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new d());
    }

    public void U(int i, int i2) {
        f2b.o("DefaultMode2", "收到传感器的步数上报 mLastUpdateStep: " + this.i);
        long j = (long) (i - this.i);
        if (j <= 0) {
            s = i;
            t = i2;
            this.i = i;
            this.h = System.currentTimeMillis();
            f2b.c("DefaultMode2", "收到传感器的步数上报 increment <= 0：step = " + i + ", mLastUpdateStep = " + this.i);
            return;
        }
        s = i;
        t = i2;
        this.i = i;
        this.h = System.currentTimeMillis();
        f2b.o("DefaultMode2", "收到传感器的步数上报：step = " + i + ", state = " + i2);
        StringBuilder sb = new StringBuilder();
        sb.append("收到传感器的步数上报：increment = ");
        sb.append(j);
        f2b.c("DefaultMode2", sb.toString());
        this.m = kel.c(j, i2, AudioStats.AUDIO_AMPLITUDE_NONE);
        this.n = kel.f(j, i2);
        f2b.c("DefaultMode2", "当前总量 = " + i + "，热量 = " + this.l.a() + ", 距离 = " + this.l.b());
        V(j + this.l.d(), this.n + this.l.b(), this.m + this.l.a());
        L(false);
    }

    public final void V(long j, double d2, double d3) {
        if (j > 99999) {
            j = 99999;
        }
        if (d2 > 999.9d) {
            d2 = 999.9d;
        }
        if (d3 > 9999.0d) {
            d3 = 9999.0d;
        }
        this.l.i(j);
        this.l.g(d2);
        this.l.f(d3);
    }

    public final void W(double d2) {
        b0(this.l.d(), this.l.b(), this.l.a(), d2);
    }

    public void X() {
    }

    public void Y(int i) {
        f2b.c("DefaultMode2", "updateNotification step:" + i);
        s = i;
        if (bdl.i().n()) {
            this.i = i;
        }
    }

    public void Z(int i) {
        this.l.j(i);
        hnh.l().z("cur_step_goal", i);
    }

    public void a0(int i, int i2, double d2) {
        int i3 = i - this.i;
        s = i;
        t = i2;
        this.h = System.currentTimeMillis();
        this.i = i;
        f2b.c("DefaultMode2", "收到传感器的步数上报：step = " + i + ", state = " + i2 + "，disIncrement = " + d2);
        this.m = kel.d(d2, i2, AudioStats.AUDIO_AMPLITUDE_NONE);
        this.n = d2;
        V(((long) i3) + this.l.d(), this.n + this.l.b(), this.m + this.l.a());
        L(false);
    }

    @Override // com.oplus.aiunit.vision.vxk
    public void b(Message message) {
        int i;
        int i2 = message.what;
        if (i2 == 1) {
            this.a.removeMessages(1);
            if (bdl.i().n()) {
                return;
            }
            T();
            this.a.sendEmptyMessageDelayed(1, 60000L);
            return;
        }
        if (i2 == 2) {
            M();
            return;
        }
        if (i2 == 3) {
            z();
        } else if (i2 == 4 && bdl.i().n() && (i = t) != 10) {
            F(i);
            this.a.sendEmptyMessageDelayed(4, 60000L);
        }
    }

    public final void b0(long j, double d2, double d3, double d4) {
        f2b.c("DefaultMode2", "updateSportProvider---step: " + j + ",distance: " + d2 + ",calorie: " + d3);
        double dDoubleValue = new BigDecimal(String.valueOf(d2)).setScale(2, 1).doubleValue();
        double dDoubleValue2 = new BigDecimal(String.valueOf(d3)).setScale(0, 1).doubleValue();
        ContentValues contentValues = new ContentValues();
        contentValues.put("step", Long.valueOf(j));
        contentValues.put("distance", Double.valueOf(dDoubleValue));
        contentValues.put("calorie", Double.valueOf(dDoubleValue2));
        contentValues.put("duration", Double.valueOf(d4));
        SportHealthProvider.updateSportData(v9k.a(), contentValues);
    }

    public final void c0(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("stepGoal", Integer.valueOf(i));
        SportHealthProvider.updateSportData(v9k.a(), contentValues);
    }

    public final boolean y(boolean z) {
        f2b.g("DefaultMode2", "canSendData");
        this.a.removeMessages(2);
        this.a.sendEmptyMessageDelayed(2, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        return (((((System.currentTimeMillis() - this.j) > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS ? 1 : ((System.currentTimeMillis() - this.j) == C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS ? 0 : -1)) > 0) || (((this.l.d() - this.k) > 8L ? 1 : ((this.l.d() - this.k) == 8L ? 0 : -1)) > 0)) && this.o) || z;
    }

    public final void z() {
        SportHealthDataAPI.getInstance().getUserGoalInfo(hnh.l().t("user_ssoid"), 0).N(new g98() { // from class: com.oplus.aiunit.vision.wd5
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return yd5.e((CommonBackBean) obj);
            }
        }).h0(oc0.b()).subscribe(new b());
    }
}
