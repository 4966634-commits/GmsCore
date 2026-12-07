package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class pee {
    public static volatile pee b;
    public UserInfo a;

    public class a extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getObj() == null) {
                f2b.g("PersonalInfoManager", "userInfo is null!");
                return;
            }
            List list = (List) commonBackBean.getObj();
            if (list.size() == 0) {
                f2b.g("PersonalInfoManager", "userInfo is empty!");
                return;
            }
            UserInfo userInfo = (UserInfo) list.get(0);
            f2b.c("PersonalInfoManager", "userInfo is " + userInfo.toString());
            mz0.h().k(v9k.a());
            f2b.c("PersonalInfoManager", "syncUserinfoToWatch result=" + mz0.h().p(userInfo.getBirthday().replace("-", ""), pee.l(userInfo.getHeight()) / 10, pee.l(userInfo.getWeight()) / 1000, !UserInfo.SEX_FEMALE.equals(userInfo.getSex()) ? 1 : 0, pee.l(userInfo.getWeight()), userInfo.getModifiedTime(), userInfo.getBloodPressureType()));
        }
    }

    public class b extends yv0<CommonBackBean> {
        public final /* synthetic */ qee i;

        public b(qee qeeVar) {
            this.i = qeeVar;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() != 0) {
                this.i.z1(1700, 60000, "", "");
                f2b.g("PersonalInfoManager", "queryHWeightValues fail. errorCode=" + commonBackBean.getErrorCode());
            } else if (commonBackBean.getObj() != null) {
                ArrayList arrayList = (ArrayList) commonBackBean.getObj();
                if (arrayList.isEmpty() || arrayList.get(0) == null) {
                    this.i.z1(1700, 60000, "", "");
                    f2b.g("PersonalInfoManager", "queryHWeightValues fail. list.get(0) is null");
                } else {
                    pee.this.a = (UserInfo) arrayList.get(0);
                    int i = pee.this.a.getHeight() != null ? Integer.parseInt(pee.this.a.getHeight()) : 1700;
                    int i2 = pee.this.a.getWeight() != null ? Integer.parseInt(pee.this.a.getWeight()) : 60000;
                    String sex = pee.this.a.getSex();
                    String birthday = pee.this.a.getBirthday();
                    if (sex == null || sex.trim().length() == 0) {
                        sex = "M";
                    }
                    if (birthday == null || birthday.trim().length() == 0) {
                        birthday = UserInfo.BIRTHDAY_DEFAULT;
                    }
                    this.i.q3(i, i2, sex, birthday);
                    f2b.c("PersonalInfoManager", "queryHWeightValues success:height = " + i + " weight = " + i2);
                }
            } else {
                this.i.z1(1700, 60000, "", "");
                f2b.g("PersonalInfoManager", "queryHWeightValues fail. commonBackBean.getObj() is null");
            }
            f2b.c("PersonalInfoManager", "queryHWeightValues finish");
        }
    }

    public class c extends yv0<CommonBackBean> {
        public final /* synthetic */ Runnable i;

        public c(Runnable runnable) {
            this.i = runnable;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
                ArrayList arrayList = (ArrayList) commonBackBean.getObj();
                if (!arrayList.isEmpty() && arrayList.get(0) != null && this.i != null) {
                    pee.this.a = (UserInfo) arrayList.get(0);
                    this.i.run();
                }
            }
            f2b.c("PersonalInfoManager", "queryHWeightValues finish");
        }
    }

    public class d extends yv0<CommonBackBean> {
        public final /* synthetic */ qee i;
        public final /* synthetic */ int j;
        public final /* synthetic */ int k;

        public d(qee qeeVar, int i, int i2) {
            this.i = qeeVar;
            this.j = i;
            this.k = i2;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() != 0) {
                this.i.ba();
            } else {
                this.i.n3(this.j, this.k);
                hnh.l().B("user_metric_height", pee.this.a.getHeight());
            }
        }
    }

    public class e extends yv0<CommonBackBean> {
        public final /* synthetic */ qee i;
        public final /* synthetic */ int j;
        public final /* synthetic */ double k;

        public e(qee qeeVar, int i, double d) {
            this.i = qeeVar;
            this.j = i;
            this.k = d;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() != 0) {
                this.i.R1();
            } else {
                this.i.w3(this.j, this.k);
                hnh.l().B("user_metric_weight", pee.this.a.getWeight());
            }
        }
    }

    public class f extends yv0<CommonBackBean> {
        public final /* synthetic */ qee i;
        public final /* synthetic */ String j;

        public f(qee qeeVar, String str) {
            this.i = qeeVar;
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() == 0) {
                this.i.o9(this.j);
            } else {
                this.i.k9();
            }
        }
    }

    public class g extends yv0<CommonBackBean> {
        public final /* synthetic */ qee i;
        public final /* synthetic */ String j;

        public g(qee qeeVar, String str) {
            this.i = qeeVar;
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() == 0) {
                this.i.V6(this.j);
            } else {
                this.i.p2();
            }
        }
    }

    public static pee g() {
        if (b == null) {
            synchronized (pee.class) {
                try {
                    if (b == null) {
                        b = new pee();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static int l(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e2) {
            f2b.g("PersonalInfoManager", "parseString2Int e = " + e2.getMessage());
            return 0;
        }
    }

    public static void s() {
        SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).subscribe(new a());
    }

    public final /* synthetic */ void h(String str, LifecycleOwner lifecycleOwner, qee qeeVar) {
        this.a.setBirthday(str);
        this.a.setModifiedTime(System.currentTimeMillis());
        this.a.setInsertDataType(0);
        ((wdd) SportHealthDataAPI.getInstance().setUserInfo(this.a).h0(oc0.b()).P0(kfh.b(lifecycleOwner))).subscribe(new f(qeeVar, str));
    }

    public final /* synthetic */ void i(String str, LifecycleOwner lifecycleOwner, qee qeeVar) {
        this.a.setSex(str);
        this.a.setModifiedTime(System.currentTimeMillis());
        this.a.setInsertDataType(0);
        ((wdd) SportHealthDataAPI.getInstance().setUserInfo(this.a).h0(oc0.b()).P0(kfh.b(lifecycleOwner))).subscribe(new g(qeeVar, str));
    }

    public final /* synthetic */ void j(int i, LifecycleOwner lifecycleOwner, qee qeeVar, int i2) {
        this.a.setHeight(String.valueOf(i));
        this.a.setModifiedTime(System.currentTimeMillis());
        this.a.setInsertDataType(2);
        ((wdd) SportHealthDataAPI.getInstance().setUserInfo(this.a).h0(oc0.b()).P0(kfh.b(lifecycleOwner))).subscribe(new d(qeeVar, i, i2));
    }

    public final /* synthetic */ void k(int i, LifecycleOwner lifecycleOwner, qee qeeVar, double d2) {
        this.a.setWeight(String.valueOf(i));
        this.a.setModifiedTime(System.currentTimeMillis());
        this.a.setInsertDataType(2);
        ((wdd) SportHealthDataAPI.getInstance().setUserInfo(this.a).h0(oc0.b()).P0(kfh.b(lifecycleOwner))).subscribe(new e(qeeVar, i, d2));
    }

    public void m(LifecycleOwner lifecycleOwner, qee qeeVar) {
        f2b.c("PersonalInfoManager", "queryHWeightValues start");
        ((wdd) SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).h0(oc0.b()).P0(kfh.b(lifecycleOwner))).subscribe(new b(qeeVar));
        f2b.c("PersonalInfoManager", "queryHWeightValues end");
    }

    public final void n(Runnable runnable) {
        f2b.c("PersonalInfoManager", "queryHWeightValuesAndSet");
        SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).h0(oc0.b()).subscribe(new c(runnable));
    }

    public void o(final LifecycleOwner lifecycleOwner, final String str, final qee qeeVar) {
        f2b.c("PersonalInfoManager", "setDayOfBirth= " + str);
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.oee
            @Override // java.lang.Runnable
            public final void run() {
                this.i.h(str, lifecycleOwner, qeeVar);
            }
        };
        if (this.a == null) {
            n(runnable);
        } else {
            runnable.run();
        }
    }

    public void p(final LifecycleOwner lifecycleOwner, final String str, final qee qeeVar) {
        f2b.c("PersonalInfoManager", "setGender= " + str);
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.nee
            @Override // java.lang.Runnable
            public final void run() {
                this.i.i(str, lifecycleOwner, qeeVar);
            }
        };
        if (this.a == null) {
            n(runnable);
        } else {
            runnable.run();
        }
    }

    public void q(final LifecycleOwner lifecycleOwner, final int i, final int i2, final qee qeeVar) {
        f2b.c("PersonalInfoManager", "setHeight");
        f2b.c("PersonalInfoManager", "newHeightMM = " + i);
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.mee
            @Override // java.lang.Runnable
            public final void run() {
                this.i.j(i, lifecycleOwner, qeeVar, i2);
            }
        };
        if (this.a == null) {
            n(runnable);
        } else {
            runnable.run();
        }
    }

    public void r(final LifecycleOwner lifecycleOwner, final int i, final double d2, final qee qeeVar) {
        f2b.c("PersonalInfoManager", "setWeight");
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.lee
            @Override // java.lang.Runnable
            public final void run() {
                this.i.k(i, lifecycleOwner, qeeVar, d2);
            }
        };
        if (this.a == null) {
            n(runnable);
        } else {
            runnable.run();
        }
    }
}
