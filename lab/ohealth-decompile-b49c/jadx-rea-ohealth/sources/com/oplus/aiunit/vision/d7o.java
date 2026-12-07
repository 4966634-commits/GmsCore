package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.watchpair.setting.userinfo.HeightActivity;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public class d7o {
    public static String a = "UserInfoGuideUtil";

    public class a extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getObj() == null) {
                gp4.a(d7o.a, "userInfo is null!");
                return;
            }
            List list = (List) commonBackBean.getObj();
            if (list.size() == 0) {
                gp4.a(d7o.a, "userInfo is empty!");
                return;
            }
            UserInfo userInfo = (UserInfo) list.get(0);
            gp4.a(d7o.a, "userInfo is " + userInfo.toString());
            mz0.h().k(v9k.a());
            mz0.h().q(d5c.k(userInfo.getBirthday().replace("-", ""), d7o.g(userInfo.getHeight()) / 10, d7o.g(userInfo.getWeight()) / 1000, !UserInfo.SEX_FEMALE.equals(userInfo.getSex()) ? 1 : 0, d7o.g(userInfo.getWeight()), userInfo.getModifiedTime(), userInfo.getBloodPressureType()));
        }
    }

    public static void b() {
        h(c() | 2);
    }

    public static int c() {
        String ssoid = bm.a().getSsoid();
        try {
            ssoid = u1q.c(ssoid);
        } catch (IOException e) {
            gp4.b(a, e.getMessage());
        }
        return hnh.m(LaunchConstant.OOBE_NAME).p(LaunchConstant.USER_INFO_GUIDE_FLAG + ssoid, 0);
    }

    public static boolean d(int i) {
        return e(i) && f(i);
    }

    public static boolean e(int i) {
        return (i & 1) == 1;
    }

    public static boolean f(int i) {
        return (i & 2) == 2;
    }

    public static int g(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            f2b.g(a, "parseString2Int e = " + e.getMessage());
            return 0;
        }
    }

    public static void h(int i) {
        String ssoid = bm.a().getSsoid();
        try {
            ssoid = u1q.c(ssoid);
        } catch (IOException e) {
            gp4.b(a, e.getMessage());
        }
        hnh.m(LaunchConstant.OOBE_NAME).z(LaunchConstant.USER_INFO_GUIDE_FLAG + ssoid, i);
    }

    public static void i(Context context, String str, String str2) {
        int iC = c();
        if (d(iC)) {
            gp4.d(a, "startNextConfigurationPage,SetSyncActivity");
            j();
            return;
        }
        gp4.d(a, "startNextConfigurationPage,flag=" + iC);
        if (f(iC)) {
            return;
        }
        gp4.d(a, "startNextConfigurationPage,HeightActivity");
        Intent intent = new Intent(context, (Class<?>) HeightActivity.class);
        intent.addFlags(335544320);
        context.startActivity(intent);
    }

    public static void j() {
        SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).subscribe(new a());
    }
}
