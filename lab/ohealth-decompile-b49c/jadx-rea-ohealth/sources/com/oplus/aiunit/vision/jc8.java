package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import java.util.List;

/* loaded from: classes11.dex */
public class jc8 implements bd1 {

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        public a(String str, String str2) {
            this.i = str;
            this.j = str2;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getObj() == null) {
                f2b.c("GenderBirthPresenter", "userInfo is null!");
                return;
            }
            List list = (List) commonBackBean.getObj();
            if (list.size() == 0) {
                f2b.c("GenderBirthPresenter", "userInfo is empty!");
                return;
            }
            UserInfo userInfo = (UserInfo) list.get(0);
            userInfo.setBirthday(this.i);
            userInfo.setSex(this.j);
            userInfo.setModifiedTime(System.currentTimeMillis());
            jc8.this.O(userInfo);
        }
    }

    public class b extends yv0<CommonBackBean> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("GenderBirthPresenter", "writeUserInfoToDBPlateform---errorCode:" + commonBackBean.getErrorCode() + ",obj:" + commonBackBean.getObj());
        }
    }

    public final void O(UserInfo userInfo) {
        if (userInfo == null) {
            f2b.c("GenderBirthPresenter", "writeUserInfoToDBPlateform---error, user info is null");
            return;
        }
        userInfo.setInsertDataType(0);
        f2b.c("GenderBirthPresenter", "writeUserInfoToDBPlateform---" + userInfo.toString());
        SportHealthDataAPI.getInstance().setUserInfo(userInfo).subscribe(new b());
    }

    public void u(String str, String str2) {
        String ssoid = bm.a().getSsoid();
        f2b.c("GenderBirthPresenter", "syncGenderBirth | ssoid=" + ssoid);
        SportHealthDataAPI.getInstance().getUserInfo(ssoid).subscribe(new a(str2, str));
    }
}
