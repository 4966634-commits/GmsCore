package com.heytap.health.home.datacard;

import android.app.Activity;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import androidx.lifecycle.LifecycleOwner;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.health.core.provider.ProviderConstant;
import com.heytap.health.home.rankpage.RankListBean;
import com.heytap.health.operations.router.MedalPublicService;
import com.heytap.health.sport.location.ILocationSource;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.flf;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.iv9;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.ov8;
import com.oplus.aiunit.vision.pw4;
import com.oplus.aiunit.vision.qs9;
import com.oplus.aiunit.vision.qw4;
import com.oplus.aiunit.vision.sza;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vyk;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.xye;
import com.oplus.aiunit.vision.yb1;
import com.oplus.aiunit.vision.ymd;
import java.util.Stack;

/* loaded from: classes10.dex */
public class DataPresenter implements pw4 {
    public MedalPublicService C;
    public Context i;
    public qw4 j;
    public String p;
    public String q;
    public String r;
    public int s;
    public int k = 0;
    public int l = ov8.a;
    public double m = AudioStats.AUDIO_AMPLITUDE_NONE;
    public double n = AudioStats.AUDIO_AMPLITUDE_NONE;
    public double o = -1.0d;
    public io.reactivex.rxjava3.disposables.a t = null;
    public int u = 0;
    public long v = 0;
    public boolean w = false;
    public c x = new c(new Handler());
    public ILocationSource y = (ILocationSource) u1.c().a("/lib_core/GoogleLocation").navigation();
    public qs9 z = new a();
    public int A = 0;
    public long B = 0;
    public boolean D = false;

    @Keep
    public static class RankReqParams {

        @SerializedName("modifyTime")
        long mModifyTime;

        @SerializedName("region")
        String mRegion;

        @SerializedName("ssoid")
        String mSsoid;

        @SerializedName("totalSteps")
        int mTotalSteps;

        public RankReqParams(String str, String str2, int i, long j) {
            this.mSsoid = str;
            this.mRegion = str2;
            this.mTotalSteps = i;
            this.mModifyTime = j;
        }
    }

    public class a implements qs9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.qs9
        public void a(sza szaVar) {
            String strC = szaVar.c();
            String strA = szaVar.a();
            String strB = szaVar.b();
            f2b.c("DataPresenter", "mLocationGlobalListener newLoc = " + strC + ",newAdCode = " + strA + ",newCity = " + strB);
            hnh.l().B("home_rank_latitude", szaVar.d());
            hnh.l().B("home_rank_longtitude", szaVar.e());
            DataPresenter.this.p = hnh.l().u("home_rank_location", "");
            DataPresenter.this.q = hnh.l().u("home_rank_city", "");
            DataPresenter.this.r = hnh.l().u("home_rank_adcode", "");
            if (!DataPresenter.this.r.equals(strA) && !strA.equals("") && ((!DataPresenter.this.p.equals(strC) && !strC.equals("")) || (!DataPresenter.this.q.equals(strB) && !strB.equals("")))) {
                DataPresenter.this.B0(h55.i(System.currentTimeMillis()));
                hnh.l().B("home_rank_adcode", strA);
                hnh.l().B("home_rank_location", strC);
                hnh.l().B("home_rank_city", strB);
                hnh.l().z("home_rank_date", h55.i(System.currentTimeMillis()));
                DataPresenter.this.r = strA;
                DataPresenter.this.p = strC;
                DataPresenter.this.q = strB;
            }
            DataPresenter dataPresenter = DataPresenter.this;
            dataPresenter.y.a0(dataPresenter.z);
            DataPresenter.this.y.I3();
            f2b.c("DataPresenter", "mAdcode = " + DataPresenter.this.r + ",mLocation = " + DataPresenter.this.p + ",mCity = " + DataPresenter.this.q);
            if (TextUtils.isEmpty(DataPresenter.this.r)) {
                DataPresenter.this.j.v5(null, null, null);
                return;
            }
            if (TextUtils.isEmpty(DataPresenter.this.p) && TextUtils.isEmpty(DataPresenter.this.q)) {
                DataPresenter.this.j.v5(null, null, null);
            } else if (TextUtils.isEmpty(DataPresenter.this.p)) {
                DataPresenter dataPresenter2 = DataPresenter.this;
                dataPresenter2.D0(dataPresenter2.q, DataPresenter.this.r, DataPresenter.this.k);
            } else {
                DataPresenter dataPresenter3 = DataPresenter.this;
                dataPresenter3.D0(dataPresenter3.p, DataPresenter.this.r, DataPresenter.this.k);
            }
        }
    }

    public class b extends yb1<UserRankBean> {
        public final /* synthetic */ int i;
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;

        public b(int i, String str, String str2) {
            this.i = i;
            this.j = str;
            this.k = str2;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.c("DataPresenter", "reportRegion(...) Fail Throwable e | errMsg : " + th.getMessage() + " | " + str);
            DataPresenter.this.j.v5(this.j, this.k, (UserRankBean) new Gson().fromJson(hnh.l().u("home_rank_ranking", ""), UserRankBean.class));
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(UserRankBean userRankBean) {
            f2b.c("DataPresenter", "Rank onSuccess : " + userRankBean.getUserRank() + " " + userRankBean.isListResult());
            userRankBean.setRankStep(this.i);
            DataPresenter.this.s = userRankBean.getUserRank();
            DataPresenter.this.j.v5(this.j, this.k, userRankBean);
            hnh.l().B("home_rank_ranking", new Gson().toJson(userRankBean));
            hnh.l().z("home_rank_date", h55.i(System.currentTimeMillis()));
            DataPresenter.this.u = this.i;
        }
    }

    public class c extends ContentObserver {
        public c(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            DataPresenter.this.L0(false, false);
        }
    }

    public DataPresenter(Context context, qw4 qw4Var) {
        this.i = context;
        this.j = qw4Var;
        qw4Var.setPresenter(this);
        this.C = (MedalPublicService) u1.c().a(ymd.a()).navigation();
    }

    public final void B0(int i) {
        hnh.l().B("home_rank_location", "");
        hnh.l().B("home_rank_city", "");
        hnh.l().B("home_rank_adcode", "");
        hnh.l().B("home_rank_ranking", "");
        hnh.l().B("home_rank_list", "");
        hnh.l().z("home_rank_date", i);
    }

    public final boolean C0() {
        if (bt.j().e("MainActivity")) {
            return true;
        }
        Stack<Activity> stackM = bt.j().m();
        return stackM.size() >= 2 && stackM.get(stackM.size() - 2).getClass().getSimpleName().equals("MainActivity") && stackM.get(stackM.size() - 1).getClass().getSimpleName().equals("LaunchActivity");
    }

    public final void D0(String str, String str2, int i) {
        f2b.c("DataPresenter", "getRank()---loc: " + str + ", adcode: " + str2);
        if (i1f.c()) {
            return;
        }
        ((wdd) ((flf) k3h.b(flf.class)).a(new RankReqParams(hnh.l().t("user_ssoid"), str2, i, System.currentTimeMillis())).D0(mqh.d()).h0(oc0.b()).P0(kfh.b((LifecycleOwner) this.i))).subscribe(new b(i, str, str2));
    }

    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public final void H0() {
        dxg.f("10201");
        u1.c().a("/home/RankPage").withString("city", this.q).withString("area", this.p).withInt("step", this.k).withString("adcode", this.r).navigation();
        this.w = true;
    }

    public final boolean F0() {
        return k48.k().l() && bt.j().e("MainActivity") && !this.D;
    }

    public boolean G0() {
        try {
            RankListBean rankListBean = (RankListBean) new Gson().fromJson(hnh.l().t("home_rank_list"), RankListBean.class);
            if (rankListBean != null) {
                if (rankListBean.getRank() != this.s) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            f2b.g("DataPresenter", th.getMessage());
            return false;
        }
    }

    public final /* synthetic */ void I0(add addVar) throws Throwable {
        Cursor cursorQuery = this.i.getContentResolver().query(Uri.parse(ProviderConstant.SPORT_URI), new String[]{"step", "distance", "calorie", "stepGoal", "duration"}, null, null, null);
        if (cursorQuery != null) {
            cursorQuery.moveToFirst();
            String[] columnNames = cursorQuery.getColumnNames();
            long j = cursorQuery.getLong(0);
            double d = cursorQuery.getDouble(1);
            double d2 = cursorQuery.getDouble(2);
            long j2 = cursorQuery.getLong(3) == 0 ? ov8.a : cursorQuery.getLong(3);
            double d3 = cursorQuery.getDouble(4);
            f2b.c("DataPresenter", "querySportProvider---columnNames.length: " + columnNames.length);
            f2b.c("DataPresenter", "querySportProvider---step: " + j + ",distance: " + d + ",calorie: " + d2 + ",stepGoal: " + j2 + ",duration: " + d3);
            cursorQuery.close();
            addVar.onNext(new vyk(j, d, d2, (int) j2, d3));
        }
    }

    public final /* synthetic */ void J0(boolean z, boolean z2, vyk vykVar) throws Throwable {
        if (this.j != null) {
            M0(z, z2, vykVar);
        }
    }

    public final void K0(boolean z, int i) {
        if (!N0()) {
            f2b.o("DataPresenter", "do not show medal pop");
            return;
        }
        if (i == 0 && !z) {
            f2b.o("DataPresenter", "step change is 0");
            return;
        }
        int i2 = i - this.A;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.B;
        f2b.c("DataPresenter", "steps:" + i2 + "--timeDiff:" + j);
        if (z || j > 60000 || i2 >= 100) {
            this.A = i;
            this.B = jCurrentTimeMillis;
            this.C.p2(false);
        }
    }

    public final void L0(final boolean z, final boolean z2) {
        f2b.c("DataPresenter", "updateSportProvider");
        this.t = ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.rz4
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.I0(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).p0().P0(kfh.b((LifecycleOwner) this.i))).d(new a04() { // from class: com.oplus.aiunit.vision.sz4
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.J0(z, z2, (vyk) obj);
            }
        });
    }

    public final void M0(boolean z, boolean z2, vyk vykVar) {
        if ((((int) vykVar.d()) == 0 && this.k > 0) || hnh.l().p("home_rank_date", h55.i(System.currentTimeMillis())) != h55.i(System.currentTimeMillis())) {
            B0(0);
            z2 = true;
        }
        this.k = (int) vykVar.d();
        this.m = vykVar.b();
        this.n = vykVar.a();
        this.l = vykVar.e();
        this.o = vykVar.c();
        if (F0() || z) {
            this.j.Y0(vykVar);
        }
        r(z2);
        K0(z, this.k);
    }

    public final boolean N0() {
        return C0() && !this.D;
    }

    @Override // com.oplus.aiunit.vision.pw4
    public void e0() {
        L0(true, this.w && G0());
        this.w = false;
    }

    @Override // com.oplus.aiunit.vision.pw4
    public void f() {
    }

    @Override // com.oplus.aiunit.vision.pw4
    public void k(boolean z) {
        if (z) {
            f2b.o("DataPresenter", "mCumulativeSteps------hidden----");
            this.D = true;
            this.i.getContentResolver().unregisterContentObserver(this.x);
        } else {
            f2b.o("DataPresenter", "mCumulativeSteps------onHiddenChanged----");
            this.i.getContentResolver().registerContentObserver(Uri.parse(ProviderConstant.SPORT_URI), true, this.x);
            L0(true, false);
            this.D = false;
        }
    }

    @Override // com.oplus.aiunit.vision.pw4
    public void m0() {
        f2b.c("DataPresenter", "onRefresh() time:" + this.o);
        u1.c().a("/step/StepHistoryActivity").withInt("goal", this.l).withInt("cur_step", this.k).withDouble("cur_dis", this.m).withDouble("cur_cal", this.n).withDouble("cur_time", this.o).navigation();
    }

    @Override // com.oplus.aiunit.vision.pw4
    public void o() {
        if (!xye.f()) {
            H0();
        } else {
            xye.g(new iv9() { // from class: com.oplus.aiunit.vision.tz4
                @Override // com.oplus.aiunit.vision.iv9
                public final void a() {
                    this.a.H0();
                }
            });
            xye.i();
        }
    }

    @Override // com.oplus.aiunit.vision.pw4
    public void onDestroy() {
        this.y.a0(this.z);
        this.y.I3();
        this.y.F3();
        this.y = null;
        this.z = null;
        this.j = null;
        this.i.getContentResolver().unregisterContentObserver(this.x);
        io.reactivex.rxjava3.disposables.a aVar = this.t;
        if (aVar != null) {
            aVar.dispose();
            this.t = null;
        }
    }

    @Override // com.oplus.aiunit.vision.pw4
    public void onPause() {
        f2b.o("DataPresenter", "mCumulativeSteps------onPause----" + k48.k().l());
    }

    @Override // com.oplus.aiunit.vision.pw4
    public void onRefresh() {
        f2b.c("DataPresenter", "onRefresh()");
        L0(true, true);
    }

    @Override // com.oplus.aiunit.vision.pw4
    public void r(boolean z) {
        if (i1f.c()) {
            return;
        }
        if (!PermissionsUtil.b(jf8.a(), "android.permission.ACCESS_FINE_LOCATION")) {
            f2b.v("DataPresenter", "rankRefresh does not have permission!");
            return;
        }
        if (z) {
            this.y.H1(this.z);
            this.y.l();
            this.j.K5();
            return;
        }
        int i = this.k;
        int i2 = this.u;
        if (i - i2 < 0) {
            this.y.H1(this.z);
            this.y.l();
        } else {
            if (((i2 != 0 || i <= 0) && i - i2 <= 500) || System.currentTimeMillis() - this.v < 300000) {
                return;
            }
            f2b.c("DataPresenter", "rankRefresh() startLocation ");
            this.y.H1(this.z);
            this.v = System.currentTimeMillis();
            this.y.l();
        }
    }

    @Override // com.oplus.aiunit.vision.bd1
    public void start() {
        f2b.o("DataPresenter", "start()...");
        ILocationSource iLocationSource = (ILocationSource) u1.c().a("/lib_core/GoogleLocation").navigation(this.i);
        this.y = iLocationSource;
        iLocationSource.h(true);
        this.i.getContentResolver().registerContentObserver(Uri.parse(ProviderConstant.SPORT_URI), true, this.x);
        L0(false, true);
    }
}
