package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import java.util.List;

/* loaded from: classes2.dex */
public class f7o implements r6o {
    public static int i;
    public static int j;
    public static UserInfo k = new UserInfo();

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ Context i;

        public a(Context context) {
            this.i = context;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getObj() == null) {
                gp4.a("UserInfoPresenter", "userInfo is null!");
                return;
            }
            List list = (List) commonBackBean.getObj();
            if (list.size() == 0) {
                gp4.a("UserInfoPresenter", "userInfo is empty!");
                return;
            }
            f7o.k = (UserInfo) list.get(0);
            f7o.k.setHeight(String.valueOf(f7o.i * 10));
            f7o.k.setWeight(String.valueOf(f7o.j * 1000));
            f7o.k.setModifiedTime(System.currentTimeMillis());
            f7o.this.p0(this.i, f7o.k);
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
            gp4.a("UserInfoPresenter", "writeUserInfoToDBPlateform---errorCode:" + commonBackBean.getErrorCode() + ",obj:" + commonBackBean.getObj());
        }
    }

    public f7o() {
        u1.c().e(this);
    }

    @Override // com.oplus.aiunit.vision.r6o
    public void n() {
    }

    public final void p0(Context context, UserInfo userInfo) {
        if (userInfo == null) {
            gp4.a("UserInfoPresenter", "writeUserInfoToDBPlateform---error, user info is null");
            return;
        }
        userInfo.setInsertDataType(0);
        gp4.a("UserInfoPresenter", "writeUserInfoToDBPlateform---" + userInfo.toString());
        SportHealthDataAPI.getInstance().setUserInfo(userInfo).subscribe(new b(userInfo));
    }

    @Override // com.oplus.aiunit.vision.r6o
    public void y(Context context, int i2, int i3) {
        i = i2;
        j = i3;
        SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).subscribe(new a(context));
    }
}
