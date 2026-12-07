package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseActivity;
import java.util.List;

/* loaded from: classes11.dex */
public class g7o implements s6o {
    public static int l;
    public static int m;
    public static UserInfo n = new UserInfo();
    public BaseActivity i;
    public t6o j;
    public io.reactivex.rxjava3.disposables.a k;

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ BaseActivity i;

        public a(BaseActivity baseActivity) {
            this.i = baseActivity;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getObj() == null) {
                f2b.c("UserInfoPresenter", "userInfo is null!");
                return;
            }
            List list = (List) commonBackBean.getObj();
            if (list.size() == 0) {
                f2b.c("UserInfoPresenter", "userInfo is empty!");
                return;
            }
            g7o.n = (UserInfo) list.get(0);
            g7o.n.setHeight(String.valueOf(g7o.l * 10));
            g7o.n.setWeight(String.valueOf(g7o.m * 1000));
            g7o.n.setModifiedTime(System.currentTimeMillis());
            g7o.this.r0(this.i, g7o.n);
        }
    }

    public class b extends yv0<CommonBackBean> {
        public final /* synthetic */ UserInfo i;

        public b(UserInfo userInfo) {
            this.i = userInfo;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            hnh.l().B("user_metric_height", this.i.getHeight());
            hnh.l().B("user_metric_weight", this.i.getWeight());
            g7o.this.j.V2(g7o.this.k);
            f2b.c("UserInfoPresenter", "writeUserInfoToDBPlateform---errorCode:" + commonBackBean.getErrorCode() + ",obj:" + commonBackBean.getObj());
        }
    }

    public g7o(BaseActivity baseActivity, t6o t6oVar) {
        this.i = baseActivity;
        this.j = t6oVar;
        t6oVar.setPresenter(this);
        u1.c().e(this);
    }

    @Override // com.oplus.aiunit.vision.s6o
    public void V(BaseActivity baseActivity, int i, int i2) {
        l = i;
        m = i2;
        SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).subscribe(new a(baseActivity));
    }

    @Override // com.oplus.aiunit.vision.s6o
    public void n() {
    }

    public final void r0(BaseActivity baseActivity, UserInfo userInfo) {
        if (userInfo == null) {
            f2b.c("UserInfoPresenter", "writeUserInfoToDBPlateform---error, user info is null");
            return;
        }
        userInfo.setInsertDataType(0);
        f2b.c("UserInfoPresenter", "writeUserInfoToDBPlateform---" + userInfo.toString());
        SportHealthDataAPI.getInstance().setUserInfo(userInfo).subscribe(new b(userInfo));
    }
}
