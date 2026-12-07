package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.oplus.aiunit.vision.j41;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class i75 extends j41 {
    public String a;

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ j41.a i;
        public final /* synthetic */ SportHealthSetting j;
        public final /* synthetic */ Context k;

        public a(j41.a aVar, SportHealthSetting sportHealthSetting, Context context) {
            this.i = aVar;
            this.j = sportHealthSetting;
            this.k = context;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (this.i == null) {
                f2b.c("DbPlatformHelper", "getValue callback is null item.name()=" + this.j.name());
                return;
            }
            if (commonBackBean.getErrorCode() != 0) {
                f2b.g("DbPlatformHelper", "userGoalInfo errorCode : " + commonBackBean.getErrorCode() + " item.name()=" + this.j.name());
                this.i.a();
                return;
            }
            ArrayList arrayList = (ArrayList) commonBackBean.getObj();
            if (arrayList != null && arrayList.size() != 0) {
                f2b.o("DbPlatformHelper", "userGoalInfo.getValue():" + ((UserGoalInfo) arrayList.get(0)).getValue() + " item.name()=" + this.j.name());
                this.i.b(((UserGoalInfo) arrayList.get(0)).getValue());
                return;
            }
            i75 i75Var = i75.this;
            Context context = this.k;
            SportHealthSetting sportHealthSetting = this.j;
            i75Var.c(context, sportHealthSetting, bbo.o(sportHealthSetting), null);
            f2b.o("DbPlatformHelper", "userGoalInfo == null item.name()=" + this.j.name());
        }
    }

    public class b extends yv0<CommonBackBean> {
        public final /* synthetic */ j41.a i;
        public final /* synthetic */ Context j;
        public final /* synthetic */ SportHealthSetting k;

        public b(j41.a aVar, Context context, SportHealthSetting sportHealthSetting) {
            this.i = aVar;
            this.j = context;
            this.k = sportHealthSetting;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (this.i == null) {
                f2b.c("DbPlatformHelper", "getValue callback is null");
                return;
            }
            if (commonBackBean.getErrorCode() != 0) {
                f2b.g("DbPlatformHelper", "userGoalInfo errorCode : " + commonBackBean.getErrorCode());
                this.i.a();
                return;
            }
            ArrayList arrayList = (ArrayList) commonBackBean.getObj();
            if (arrayList == null || arrayList.size() == 0) {
                i75 i75Var = i75.this;
                Context context = this.j;
                SportHealthSetting sportHealthSetting = this.k;
                i75Var.c(context, sportHealthSetting, bbo.o(sportHealthSetting), null);
                f2b.o("DbPlatformHelper", "caloriesGoalInfo == null");
                return;
            }
            String value = ((UserGoalInfo) arrayList.get(0)).getValue();
            f2b.c("DbPlatformHelper", "caloriesGoalInfo.getValue():" + value);
            this.i.b(bbo.s(bbo.v(value) / 1000));
        }
    }

    public class c extends yv0<CommonBackBean> {
        public final /* synthetic */ j41.a i;
        public final /* synthetic */ Context j;

        public c(j41.a aVar, Context context) {
            this.i = aVar;
            this.j = context;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (this.i == null) {
                f2b.c("DbPlatformHelper", "getValue callback is null");
                return;
            }
            if (commonBackBean.getErrorCode() == 0) {
                f2b.g("DbPlatformHelper", "userGoalInfo birth success");
                ArrayList arrayList = (ArrayList) commonBackBean.getObj();
                if (arrayList != null && arrayList.size() != 0) {
                    String value = ((UserPreference) arrayList.get(0)).getValue();
                    if (!TextUtils.isEmpty(value)) {
                        this.i.b(value);
                        return;
                    }
                }
            }
            i75.this.b((LifecycleOwner) this.j, this.i);
        }
    }

    public class d extends yv0<CommonBackBean> {
        public final /* synthetic */ j41.a i;
        public final /* synthetic */ Context j;
        public final /* synthetic */ SportHealthSetting k;

        public d(j41.a aVar, Context context, SportHealthSetting sportHealthSetting) {
            this.i = aVar;
            this.j = context;
            this.k = sportHealthSetting;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (this.i == null) {
                f2b.c("DbPlatformHelper", "getValue callback is null");
                return;
            }
            if (commonBackBean.getErrorCode() != 0) {
                f2b.g("DbPlatformHelper", "userGoalInfo errorCode : " + commonBackBean.getErrorCode());
                if (commonBackBean.getErrorCode() != 101002) {
                    this.i.a();
                    return;
                }
                i75 i75Var = i75.this;
                Context context = this.j;
                SportHealthSetting sportHealthSetting = this.k;
                i75Var.c(context, sportHealthSetting, bbo.o(sportHealthSetting), null);
                this.i.b(bbo.o(this.k));
                return;
            }
            ArrayList arrayList = (ArrayList) commonBackBean.getObj();
            if (arrayList.size() != 0) {
                f2b.c("DbPlatformHelper", "preferences.get(0).getValue():" + ((UserPreference) arrayList.get(0)).getValue());
                this.i.b(((UserPreference) arrayList.get(0)).getValue());
                return;
            }
            i75 i75Var2 = i75.this;
            Context context2 = this.j;
            SportHealthSetting sportHealthSetting2 = this.k;
            i75Var2.c(context2, sportHealthSetting2, bbo.o(sportHealthSetting2), null);
            this.i.b(bbo.o(this.k));
        }
    }

    public class e extends yv0<CommonBackBean> {
        public final /* synthetic */ j41.a i;
        public final /* synthetic */ String j;

        public e(j41.a aVar, String str) {
            this.i = aVar;
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (this.i == null) {
                f2b.c("DbPlatformHelper", "setValue callback is null");
                return;
            }
            f2b.c("DbPlatformHelper", "setStepGoal  ErrorCode:" + commonBackBean.getErrorCode());
            if (commonBackBean.getErrorCode() == 0) {
                this.i.b(this.j);
            } else {
                this.i.a();
            }
        }
    }

    public class f extends yv0<CommonBackBean> {
        public final /* synthetic */ j41.a i;
        public final /* synthetic */ String j;

        public f(j41.a aVar, String str) {
            this.i = aVar;
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (this.i == null) {
                f2b.c("DbPlatformHelper", "setValue callback is null");
                return;
            }
            f2b.c("DbPlatformHelper", "setStepGoal  ErrorCode:" + commonBackBean.getErrorCode());
            if (commonBackBean.getErrorCode() == 0) {
                this.i.b(this.j);
            } else {
                this.i.a();
            }
        }
    }

    public class g extends yv0<CommonBackBean> {
        public final /* synthetic */ j41.a i;
        public final /* synthetic */ String j;

        public g(j41.a aVar, String str) {
            this.i = aVar;
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (this.i == null) {
                f2b.c("DbPlatformHelper", "setValue callback is null");
            } else if (commonBackBean.getErrorCode() == 0) {
                f2b.o("DbPlatformHelper", "setValue succeed");
                this.i.b(this.j);
            } else {
                f2b.g("DbPlatformHelper", "setValue failed");
                this.i.a();
            }
        }
    }

    public class h extends yv0<CommonBackBean> {
        public final /* synthetic */ j41.a i;

        public h(j41.a aVar) {
            this.i = aVar;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) {
                f2b.c("DbPlatformHelper", "queryHWeightValues fail");
            } else {
                ArrayList arrayList = (ArrayList) commonBackBean.getObj();
                if (arrayList.get(0) != null) {
                    String birthday = ((UserInfo) arrayList.get(0)).getBirthday();
                    if (!TextUtils.isEmpty(birthday)) {
                        this.i.b(bbo.k(SportHealthSetting.HIGH_RATE_VALUE, bbo.j(birthday)));
                        return;
                    }
                } else {
                    f2b.c("DbPlatformHelper", "queryHWeightValues fail");
                }
            }
            this.i.b(bbo.o(SportHealthSetting.HIGH_RATE_VALUE));
            f2b.c("DbPlatformHelper", "queryHWeightValues finish");
        }
    }

    public i75(String str) {
        this.a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(Context context, SportHealthSetting sportHealthSetting, j41.a aVar) {
        if (context == 0) {
            return;
        }
        f2b.o("DbPlatformHelper", "getValue:" + sportHealthSetting.name());
        if (sportHealthSetting == SportHealthSetting.STEP_GOAL_VALUE) {
            ((wdd) SportHealthDataAPI.getInstance().getUserGoalInfo(bm.a().getSsoid(), 0).D0(mqh.d()).h0(oc0.b()).P0(kfh.b((LifecycleOwner) context))).subscribe(new a(aVar, sportHealthSetting, context));
            return;
        }
        if (sportHealthSetting == SportHealthSetting.CALORIE_GOAL_VALUE) {
            ((wdd) SportHealthDataAPI.getInstance().getUserGoalInfo(bm.a().getSsoid(), 5).D0(mqh.d()).h0(oc0.b()).P0(kfh.b((LifecycleOwner) context))).subscribe(new b(aVar, context, sportHealthSetting));
            return;
        }
        if (sportHealthSetting == SportHealthSetting.HIGH_RATE_VALUE) {
            ((wdd) SportHealthDataAPI.getInstance().getUserPreference(bm.a().getSsoid(), this.a + "/" + sportHealthSetting.name()).D0(mqh.d()).h0(oc0.b()).P0(kfh.b((LifecycleOwner) context))).subscribe(new c(aVar, context));
            return;
        }
        ((wdd) SportHealthDataAPI.getInstance().getUserPreference(bm.a().getSsoid(), this.a + "/" + sportHealthSetting.name()).D0(mqh.d()).h0(oc0.b()).P0(kfh.b((LifecycleOwner) context))).subscribe(new d(aVar, context, sportHealthSetting));
    }

    public void b(LifecycleOwner lifecycleOwner, j41.a aVar) {
        f2b.c("DbPlatformHelper", "queryHWeightValues start");
        ((wdd) SportHealthDataAPI.getInstance().getUserInfo(hnh.l().t("user_ssoid")).h0(oc0.b()).P0(kfh.b(lifecycleOwner))).subscribe(new h(aVar));
        f2b.c("DbPlatformHelper", "queryHWeightValues end");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(Context context, SportHealthSetting sportHealthSetting, String str, j41.a aVar) {
        if (context == 0) {
            return;
        }
        if (sportHealthSetting == SportHealthSetting.STEP_GOAL_VALUE) {
            ArrayList arrayList = new ArrayList();
            UserGoalInfo userGoalInfo = new UserGoalInfo();
            userGoalInfo.setSsoid(bm.a().getSsoid());
            userGoalInfo.setType(0);
            userGoalInfo.setValue(str);
            userGoalInfo.setSyncStatus(0);
            userGoalInfo.setModifiedTime(System.currentTimeMillis());
            arrayList.add(userGoalInfo);
            ((wdd) SportHealthDataAPI.getInstance().setUserGoalInfo(arrayList).h0(oc0.b()).P0(kfh.b((LifecycleOwner) context))).subscribe(new e(aVar, str));
            return;
        }
        if (sportHealthSetting == SportHealthSetting.CALORIE_GOAL_VALUE) {
            int iV = bbo.v(str) * 1000;
            ArrayList arrayList2 = new ArrayList();
            UserGoalInfo userGoalInfo2 = new UserGoalInfo();
            userGoalInfo2.setSsoid(bm.a().getSsoid());
            userGoalInfo2.setType(5);
            userGoalInfo2.setValue(bbo.s(iV));
            userGoalInfo2.setSyncStatus(0);
            userGoalInfo2.setModifiedTime(System.currentTimeMillis());
            arrayList2.add(userGoalInfo2);
            ((wdd) SportHealthDataAPI.getInstance().setUserGoalInfo(arrayList2).h0(oc0.b()).P0(kfh.b((LifecycleOwner) context))).subscribe(new f(aVar, str));
            return;
        }
        String str2 = this.a + "/" + sportHealthSetting.name();
        UserPreference userPreference = new UserPreference();
        userPreference.setSsoid(bm.a().getSsoid());
        userPreference.setSyncStatus(0);
        userPreference.setModifiedTime(System.currentTimeMillis());
        userPreference.setKey(str2);
        userPreference.setValue(str);
        ((wdd) SportHealthDataAPI.getInstance().setUserPreference(userPreference).D0(mqh.d()).h0(oc0.b()).P0(kfh.b((LifecycleOwner) context))).subscribe(new g(aVar, str));
    }
}
