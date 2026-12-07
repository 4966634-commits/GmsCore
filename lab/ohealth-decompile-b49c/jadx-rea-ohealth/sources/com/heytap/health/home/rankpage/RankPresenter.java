package com.heytap.health.home.rankpage;

import android.os.CountDownTimer;
import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.home.datacard.DataPresenter;
import com.heytap.health.home.datacard.UserRankBean;
import com.heytap.health.home.rankpage.RankPresenter;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.flf;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hlf;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ilf;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.yb1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class RankPresenter implements hlf {
    public BaseActivity i;
    public ilf j;
    public CountDownTimer k;
    public boolean l = false;

    @Keep
    public static class RankListParams {

        @SerializedName("ssoid")
        String mSsoid;

        public RankListParams(String str) {
            this.mSsoid = str;
        }
    }

    public class a extends yb1<UserRankBean> {
        public final /* synthetic */ int i;

        public a(int i) {
            this.i = i;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void a(BaseResponse baseResponse) {
            if (baseResponse != null) {
                super.a(baseResponse);
                f2b.c("RankPresenter", "onErrorResponse: " + baseResponse.getBody());
                if (baseResponse.getErrorCode() != 21001) {
                    RankPresenter.this.u0();
                    return;
                }
                if (RankPresenter.this.l) {
                    return;
                }
                try {
                    UserRankBean userRankBean = (UserRankBean) baseResponse.getBody();
                    userRankBean.setRankStep(this.i);
                    RankPresenter.this.t0(userRankBean);
                } catch (Exception e) {
                    f2b.g("RankPresenter", e.getMessage());
                }
            }
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.c("RankPresenter", "reportRegion(...) Fail Throwable | errMsg" + th.getMessage() + " | " + str);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(UserRankBean userRankBean) {
            if (RankPresenter.this.l) {
                return;
            }
            f2b.c("RankPresenter", "Rank onSuccess : " + userRankBean.getUserRank() + " " + userRankBean.isListResult());
            userRankBean.setRankStep(this.i);
            RankPresenter.this.t0(userRankBean);
        }
    }

    public class b extends yb1<RankListBean> {
        public final /* synthetic */ UserRankBean i;

        public b(UserRankBean userRankBean) {
            this.i = userRankBean;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.c("RankPresenter", "queryRegionRank(...) onFailure" + str);
            RankPresenter.this.u0();
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(RankListBean rankListBean) {
            f2b.c("RankPresenter", "queryRegionRank(...) onSuccess");
            if (RankPresenter.this.l) {
                return;
            }
            if (RankPresenter.this.k != null) {
                RankPresenter.this.k.cancel();
            }
            RankPresenter.this.j.Q2(rankListBean);
            hnh.l().B("home_rank_list", new Gson().toJson(rankListBean));
            hnh.l().B("home_rank_ranking", new Gson().toJson(this.i));
            hnh.l().z("home_rank_date", h55.i(System.currentTimeMillis()));
            RankPresenter.this.j.K0(false);
        }
    }

    public class c extends CountDownTimer {
        public c(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            RankPresenter.this.l = true;
            RankPresenter.this.u0();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
        }
    }

    public RankPresenter(BaseActivity baseActivity, ilf ilfVar) {
        this.i = baseActivity;
        this.j = ilfVar;
        ilfVar.setPresenter(this);
    }

    public static /* synthetic */ udd u(CommonBackBean commonBackBean) {
        ArrayList arrayList = new ArrayList();
        if (commonBackBean.getErrorCode() == 0) {
            f2b.o("RankPresenter", "get User Info Success");
            return ocd.d0((List) commonBackBean.getObj());
        }
        f2b.g("RankPresenter", "get User Info error : " + commonBackBean.getErrorCode());
        return ocd.d0(arrayList);
    }

    @Override // com.oplus.aiunit.vision.hlf
    public void G() {
        f2b.c("RankPresenter", "fetchUserInfo()");
        ((wdd) SportHealthDataAPI.getInstance().getUserInfo(hnh.l().t("user_ssoid")).N(new g98() { // from class: com.oplus.aiunit.vision.jlf
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return RankPresenter.u((CommonBackBean) obj);
            }
        }).h0(oc0.b()).P0(kfh.a(this.i))).d(new a04() { // from class: com.oplus.aiunit.vision.klf
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.s0((List) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.hlf
    public void K(String str, int i) {
        if (hnh.l().p("home_rank_date", 0) != h55.i(System.currentTimeMillis())) {
            f2b.g("RankPresenter", "reportAndQueryRank() : RANK OUT OF DATE !");
            this.l = true;
            hnh.l().B("home_rank_location", "");
            hnh.l().B("home_rank_city", "");
            hnh.l().B("home_rank_adcode", "");
            hnh.l().B("home_rank_ranking", "");
            hnh.l().B("home_rank_list", "");
            hnh.l().z("home_rank_date", 0);
            u0();
            return;
        }
        v0();
        f2b.c("RankPresenter", "reportAndQueryRank() : " + str + " | " + i);
        this.j.K0(true);
        DataPresenter.RankReqParams rankReqParams = new DataPresenter.RankReqParams(hnh.l().t("user_ssoid"), str, i, System.currentTimeMillis());
        f2b.c("RankPresenter", "push " + rankReqParams.toString());
        ((wdd) ((flf) k3h.b(flf.class)).a(rankReqParams).D0(mqh.d()).h0(oc0.b()).P0(kfh.a(this.i))).subscribe(new a(i));
    }

    @Override // com.oplus.aiunit.vision.hlf
    public void f() {
    }

    @Override // com.oplus.aiunit.vision.hlf
    public void onDestroy() {
        this.i = null;
        CountDownTimer countDownTimer = this.k;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.oplus.aiunit.vision.hlf
    public void s(int i, String str, String str2, String str3) {
        u1.c().a("/home/RankShareActivity").withInt("rank_step", i).withString("rank_name", str).withString("rank_info", str2).withString("rank_avatar", str3).navigation();
    }

    public final /* synthetic */ void s0(List list) throws Throwable {
        if (list.isEmpty()) {
            this.l = true;
            return;
        }
        String userName = ((UserInfo) list.get(0)).getUserName();
        String avatar = ((UserInfo) list.get(0)).getAvatar();
        f2b.c("RankPresenter", "name | avatar : " + userName + " | " + avatar);
        this.j.L8(userName, avatar);
    }

    @Override // com.oplus.aiunit.vision.bd1
    public void start() {
        dxg.f("10201");
    }

    public final void t0(UserRankBean userRankBean) {
        RankListParams rankListParams = new RankListParams(hnh.l().t("user_ssoid"));
        f2b.c("RankPresenter", "Rank List req Json : " + rankListParams.toString());
        ((wdd) ((flf) k3h.b(flf.class)).b(rankListParams).D0(mqh.d()).h0(oc0.b()).P0(kfh.a(this.i))).subscribe(new b(userRankBean));
    }

    public final void u0() {
        f2b.c("RankPresenter", "showRankFail()");
        CountDownTimer countDownTimer = this.k;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        RankListBean rankListBean = (RankListBean) new Gson().fromJson(hnh.l().t("home_rank_list"), RankListBean.class);
        this.j.K0(false);
        if (rankListBean == null) {
            this.j.K1(false);
            this.j.Q2(null);
        } else {
            this.j.K1(true);
            this.j.Q2(rankListBean);
        }
    }

    public final void v0() {
        CountDownTimer countDownTimer = this.k;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.k = new c(5000L, 1000L).start();
    }
}
