package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.health.base.router.ConsumeUnit;
import com.heytap.health.base.router.TemperatureUnit;
import com.heytap.health.base.router.UnitSystem;
import com.heytap.health.device_settings.health.SportHealthSetting;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class jhh {
    public final String a = "SHS-SHSetDBRepository";
    public final String b;
    public final String c;

    public jhh(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    public static /* synthetic */ void f(Boolean bool) {
    }

    public static /* synthetic */ void i(Boolean bool) {
    }

    public static /* synthetic */ void n(Boolean bool) {
    }

    public static /* synthetic */ void p(Boolean bool) {
    }

    public static /* synthetic */ void s(Boolean bool) {
    }

    public final /* synthetic */ bgh A(SportHealthSetting sportHealthSetting, CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean.getErrorCode() != 0) {
            String strP = bbo.p(sportHealthSetting, this.c);
            f2b.g("SHS-SHSetDBRepository", "Read preference fail, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP + ", errorCode=" + commonBackBean.getErrorCode());
            return new bgh(sportHealthSetting, strP, (int) (System.currentTimeMillis() / 1000));
        }
        ArrayList arrayList = (ArrayList) commonBackBean.getObj();
        if (arrayList == null || arrayList.size() == 0 || TextUtils.isEmpty(((UserGoalInfo) arrayList.get(0)).getValue())) {
            String strP2 = bbo.p(sportHealthSetting, this.c);
            f2b.o("SHS-SHSetDBRepository", "Read preference is empty, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP2);
            return new bgh(sportHealthSetting, strP2, (int) (System.currentTimeMillis() / 1000));
        }
        long modifiedTime = ((UserGoalInfo) arrayList.get(0)).getModifiedTime();
        if (modifiedTime <= 1 && apk.a(this.b).b()) {
            W("10", modifiedTime).b(new a04() { // from class: com.oplus.aiunit.vision.ghh
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    jhh.s((Boolean) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.hhh
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.z((Throwable) obj);
                }
            });
            f2b.o("SHS-SHSetDBRepository", " use activity new goal defaults");
            return new bgh(sportHealthSetting, "10", (int) modifiedTime);
        }
        int iV = bbo.v(((UserGoalInfo) arrayList.get(0)).getValue());
        f2b.o("SHS-SHSetDBRepository", "Read preference success, name=" + sportHealthSetting.name() + ", value=" + iV);
        if (iV != 0) {
            return new bgh(sportHealthSetting, bbo.s(iV), (int) (modifiedTime / 1000));
        }
        String strP3 = bbo.p(sportHealthSetting, this.c);
        f2b.o("SHS-SHSetDBRepository", "Read preference is 0, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP3);
        return new bgh(sportHealthSetting, strP3, (int) (modifiedTime / 1000));
    }

    public final /* synthetic */ void B(Throwable th) throws Throwable {
        f2b.o("SHS-SHSetDBRepository", "Change device setting success, save to db fail=" + th);
    }

    public final /* synthetic */ bgh C(SportHealthSetting sportHealthSetting, CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean.getErrorCode() != 0) {
            String strP = bbo.p(sportHealthSetting, this.c);
            f2b.g("SHS-SHSetDBRepository", "Read preference fail, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP + ", errorCode=" + commonBackBean.getErrorCode());
            return new bgh(sportHealthSetting, strP, (int) (System.currentTimeMillis() / 1000));
        }
        ArrayList arrayList = (ArrayList) commonBackBean.getObj();
        if (arrayList == null || arrayList.size() == 0 || TextUtils.isEmpty(((UserGoalInfo) arrayList.get(0)).getValue())) {
            String strP2 = bbo.p(sportHealthSetting, this.c);
            f2b.o("SHS-SHSetDBRepository", "Read preference is empty, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP2);
            return new bgh(sportHealthSetting, strP2, (int) (System.currentTimeMillis() / 1000));
        }
        long modifiedTime = ((UserGoalInfo) arrayList.get(0)).getModifiedTime();
        if (modifiedTime <= 1 && apk.a(this.b).b()) {
            X("300", modifiedTime).b(new a04() { // from class: com.oplus.aiunit.vision.ugh
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    jhh.f((Boolean) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.vgh
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.B((Throwable) obj);
                }
            });
            f2b.o("SHS-SHSetDBRepository", " use calorie new goal defaults");
            return new bgh(sportHealthSetting, "300", (int) modifiedTime);
        }
        int iV = bbo.v(((UserGoalInfo) arrayList.get(0)).getValue()) / 1000;
        f2b.o("SHS-SHSetDBRepository", "Read preference success, name=" + sportHealthSetting.name() + ", value=" + iV);
        if (iV != 0) {
            return new bgh(sportHealthSetting, bbo.s(iV), (int) (modifiedTime / 1000));
        }
        String strP3 = bbo.p(sportHealthSetting, this.c);
        f2b.o("SHS-SHSetDBRepository", "Read preference is 0, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP3);
        return new bgh(sportHealthSetting, strP3, (int) (System.currentTimeMillis() / 1000));
    }

    public final /* synthetic */ void D(Throwable th) throws Throwable {
        f2b.o("SHS-SHSetDBRepository", "Change device setting success, save to db fail=" + th);
    }

    public final /* synthetic */ udd E(SportHealthSetting sportHealthSetting, CommonBackBean commonBackBean) throws Throwable {
        jhh jhhVar;
        SportHealthSetting sportHealthSetting2;
        if (commonBackBean.getErrorCode() != 0) {
            jhhVar = this;
            sportHealthSetting2 = sportHealthSetting;
        } else {
            if (apk.a(this.b).V4() && sportHealthSetting == SportHealthSetting.HEART_RATE_TYPE) {
                String strP = bbo.p(sportHealthSetting, this.c);
                f2b.o("SHS-SHSetDBRepository", "Read preference , name=" + sportHealthSetting.name() + ", use defaultValue=" + strP);
                Y(sportHealthSetting, strP, System.currentTimeMillis(), true).b(new a04() { // from class: com.oplus.aiunit.vision.qgh
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) {
                        jhh.n((Boolean) obj);
                    }
                }, new a04() { // from class: com.oplus.aiunit.vision.rgh
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) throws Throwable {
                        this.i.D((Throwable) obj);
                    }
                });
                return ocd.d0(new bgh(sportHealthSetting, strP, (int) (System.currentTimeMillis() / 1000)));
            }
            jhhVar = this;
            sportHealthSetting2 = sportHealthSetting;
            ArrayList arrayList = (ArrayList) commonBackBean.getObj();
            if (arrayList != null && arrayList.size() != 0 && !TextUtils.isEmpty(((UserPreference) arrayList.get(0)).getValue())) {
                String value = ((UserPreference) arrayList.get(0)).getValue();
                String strI = bbo.i(sportHealthSetting2, value, jhhVar.c);
                f2b.o("SHS-SHSetDBRepository", "Read preference success, name=" + sportHealthSetting2.name() + ", value=" + value + " valueToShow=" + strI);
                return ocd.d0(new bgh(sportHealthSetting2, strI, (int) (((UserPreference) arrayList.get(0)).getModifiedTime() / 1000)));
            }
        }
        if (sportHealthSetting2 == SportHealthSetting.HIGH_RATE_VALUE || sportHealthSetting2 == SportHealthSetting.FALL_DOWN_ENABLE) {
            return jhhVar.x(sportHealthSetting2);
        }
        String strP2 = bbo.p(sportHealthSetting2, jhhVar.c);
        f2b.o("SHS-SHSetDBRepository", "Read preference fail, name=" + sportHealthSetting2.name() + ", use defaultValue=" + strP2);
        return ocd.d0(new bgh(sportHealthSetting2, strP2, 0));
    }

    public final /* synthetic */ bgh F(SportHealthSetting sportHealthSetting, CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean.getErrorCode() != 0) {
            String strP = bbo.p(sportHealthSetting, this.c);
            f2b.g("SHS-SHSetDBRepository", "Read preference fail, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP + ", errorCode=" + commonBackBean.getErrorCode());
            return new bgh(sportHealthSetting, strP, (int) (System.currentTimeMillis() / 1000));
        }
        ArrayList arrayList = (ArrayList) commonBackBean.getObj();
        if (arrayList == null || arrayList.size() == 0 || TextUtils.isEmpty(((UserGoalInfo) arrayList.get(0)).getValue())) {
            String strP2 = bbo.p(sportHealthSetting, this.c);
            f2b.o("SHS-SHSetDBRepository", "Read preference is empty, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP2);
            return new bgh(sportHealthSetting, strP2, (int) (System.currentTimeMillis() / 1000));
        }
        long modifiedTime = ((UserGoalInfo) arrayList.get(0)).getModifiedTime();
        if (modifiedTime <= 1 && apk.a(this.b).b()) {
            Z("10", modifiedTime).b(new a04() { // from class: com.oplus.aiunit.vision.ngh
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    jhh.i((Boolean) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.ogh
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.G((Throwable) obj);
                }
            });
            f2b.o("SHS-SHSetDBRepository", " use exercise time new goal defaults");
            return new bgh(sportHealthSetting, "10", (int) modifiedTime);
        }
        int iV = bbo.v(((UserGoalInfo) arrayList.get(0)).getValue());
        f2b.o("SHS-SHSetDBRepository", "Read preference success, name=" + sportHealthSetting.name() + ", value=" + iV);
        if (iV != 0) {
            return new bgh(sportHealthSetting, bbo.s(iV), (int) (modifiedTime / 1000));
        }
        String strP3 = bbo.p(sportHealthSetting, this.c);
        f2b.o("SHS-SHSetDBRepository", "Read preference is 0, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP3);
        return new bgh(sportHealthSetting, strP3, (int) (modifiedTime / 1000));
    }

    public final /* synthetic */ void G(Throwable th) throws Throwable {
        f2b.o("SHS-SHSetDBRepository", "Change device setting success, save to db fail=" + th);
    }

    public final /* synthetic */ void H(Throwable th) throws Throwable {
        f2b.o("SHS-SHSetDBRepository", "Change device setting success, save to db fail=" + th);
    }

    public final /* synthetic */ bgh I(SportHealthSetting sportHealthSetting, CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean.getErrorCode() != 0) {
            String strP = bbo.p(sportHealthSetting, this.c);
            f2b.g("SHS-SHSetDBRepository", "Read preference success, name=" + sportHealthSetting.name() + ", use default value=" + strP + ", errorCode=" + commonBackBean.getErrorCode());
            return new bgh(sportHealthSetting, strP, (int) (System.currentTimeMillis() / 1000));
        }
        ArrayList arrayList = (ArrayList) commonBackBean.getObj();
        if (arrayList == null || arrayList.size() == 0 || TextUtils.isEmpty(((UserGoalInfo) arrayList.get(0)).getValue())) {
            String strP2 = bbo.p(sportHealthSetting, this.c);
            f2b.o("SHS-SHSetDBRepository", "Read preference is empty, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP2);
            return new bgh(sportHealthSetting, strP2, (int) (System.currentTimeMillis() / 1000));
        }
        long modifiedTime = ((UserGoalInfo) arrayList.get(0)).getModifiedTime();
        if (modifiedTime <= 1 && apk.a(this.b).b()) {
            d0(UserGoalInfo.DEVICE_STEPS_GOAL_DEFAULT, modifiedTime).b(new a04() { // from class: com.oplus.aiunit.vision.sgh
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    jhh.p((Boolean) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.tgh
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.H((Throwable) obj);
                }
            });
            f2b.o("SHS-SHSetDBRepository", " use step new goal defaults");
            return new bgh(sportHealthSetting, UserGoalInfo.DEVICE_STEPS_GOAL_DEFAULT, (int) modifiedTime);
        }
        String value = ((UserGoalInfo) arrayList.get(0)).getValue();
        if (bbo.v(value) != 0) {
            f2b.o("SHS-SHSetDBRepository", "Read preference success, name=" + sportHealthSetting.name() + ", value=" + value);
            return new bgh(sportHealthSetting, value, (int) (modifiedTime / 1000));
        }
        String strP3 = bbo.p(sportHealthSetting, this.c);
        f2b.o("SHS-SHSetDBRepository", "Read preference is empty, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP3);
        return new bgh(sportHealthSetting, strP3, (int) (System.currentTimeMillis() / 1000));
    }

    public final /* synthetic */ void J(SportHealthSetting sportHealthSetting, String str, Boolean bool) throws Throwable {
        f2b.c("SHS-SHSetDBRepository", "Save preference result, isSuccess=" + bool + " name=" + sportHealthSetting.name() + " value=" + str);
    }

    public final /* synthetic */ void K(SportHealthSetting sportHealthSetting, String str, Throwable th) throws Throwable {
        f2b.g("SHS-SHSetDBRepository", "Save preference fail, name=" + sportHealthSetting.name() + " value=" + str + ", error=" + th);
    }

    public final ocd<bgh> L(final SportHealthSetting sportHealthSetting) {
        return SportHealthDataAPI.getInstance().getUserGoalInfo(bm.a().getSsoid(), 10).D0(mqh.d()).e0(new g98() { // from class: com.oplus.aiunit.vision.mgh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.A(sportHealthSetting, (CommonBackBean) obj);
            }
        });
    }

    public final ocd<bgh> M(final SportHealthSetting sportHealthSetting) {
        return SportHealthDataAPI.getInstance().getUserGoalInfo(bm.a().getSsoid(), 5).D0(mqh.d()).e0(new g98() { // from class: com.oplus.aiunit.vision.dhh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.C(sportHealthSetting, (CommonBackBean) obj);
            }
        });
    }

    public final ocd<bgh> N(final SportHealthSetting sportHealthSetting, boolean z) {
        String strName;
        if (z) {
            strName = sportHealthSetting.name();
        } else {
            strName = this.b + "/" + sportHealthSetting.name();
        }
        return SportHealthDataAPI.getInstance().getUserPreferenceNew(bm.a().getSsoid(), strName, "", z).D0(mqh.d()).N(new g98() { // from class: com.oplus.aiunit.vision.fhh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.E(sportHealthSetting, (CommonBackBean) obj);
            }
        });
    }

    public final ocd<bgh> O() {
        return ocd.d0(new bgh(SportHealthSetting.CONSUME_UNIT_VALUE, r1o.a.a() == ConsumeUnit.K_CALORIE ? "1" : "2", (int) (System.currentTimeMillis() / 1000))).h0(mqh.d());
    }

    public final ocd<bgh> P(final SportHealthSetting sportHealthSetting) {
        return SportHealthDataAPI.getInstance().getUserGoalInfo(bm.a().getSsoid(), 9).D0(mqh.d()).e0(new g98() { // from class: com.oplus.aiunit.vision.xgh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.F(sportHealthSetting, (CommonBackBean) obj);
            }
        });
    }

    public final ocd<bgh> Q() {
        return ocd.d0(new bgh(SportHealthSetting.HEIGHT_UNIT_VALUE, r1o.a.d(jf8.a()) == UnitSystem.METRIC_SYSTEM ? "1" : "2", (int) (System.currentTimeMillis() / 1000))).h0(mqh.d());
    }

    public final ocd<bgh> R() {
        return ocd.d0(new bgh(SportHealthSetting.METRIC_IMPERIAL_UNIT_VALUE, r1o.a.e(jf8.a()) == UnitSystem.METRIC_SYSTEM ? "1" : "2", (int) (System.currentTimeMillis() / 1000))).h0(mqh.d());
    }

    public ocd<bgh> S(SportHealthSetting sportHealthSetting, boolean z) {
        f2b.o("SHS-SHSetDBRepository", "Start read preference, name=" + sportHealthSetting.name() + " saveToCloud=" + z);
        return sportHealthSetting == SportHealthSetting.STEP_GOAL_VALUE ? T(sportHealthSetting) : sportHealthSetting == SportHealthSetting.CALORIE_GOAL_VALUE ? M(sportHealthSetting) : sportHealthSetting == SportHealthSetting.EXERCISE_TIME_GOAL_VALUE ? P(sportHealthSetting) : sportHealthSetting == SportHealthSetting.ACTIVITY_GOAL_VALUE ? L(sportHealthSetting) : sportHealthSetting == SportHealthSetting.CONSUME_UNIT_VALUE ? O() : sportHealthSetting == SportHealthSetting.METRIC_IMPERIAL_UNIT_VALUE ? R() : sportHealthSetting == SportHealthSetting.WEIGHT_UNIT_VALUE ? V() : sportHealthSetting == SportHealthSetting.HEIGHT_UNIT_VALUE ? Q() : sportHealthSetting == SportHealthSetting.TEMPERATURE_UNIT_VALUE ? U() : N(sportHealthSetting, z);
    }

    public final ocd<bgh> T(final SportHealthSetting sportHealthSetting) {
        return SportHealthDataAPI.getInstance().getUserGoalInfo(bm.a().getSsoid(), 0).D0(mqh.d()).e0(new g98() { // from class: com.oplus.aiunit.vision.ehh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.I(sportHealthSetting, (CommonBackBean) obj);
            }
        });
    }

    public final ocd<bgh> U() {
        return ocd.d0(new bgh(SportHealthSetting.TEMPERATURE_UNIT_VALUE, r1o.a.f(jf8.a()) == TemperatureUnit.CELSIUS ? "1" : "2", (int) (System.currentTimeMillis() / 1000))).h0(mqh.d());
    }

    public final ocd<bgh> V() {
        return ocd.d0(new bgh(SportHealthSetting.WEIGHT_UNIT_VALUE, r1o.a.g(jf8.a()) == UnitSystem.METRIC_SYSTEM ? "1" : "2", (int) (System.currentTimeMillis() / 1000))).h0(mqh.d());
    }

    public final ocd<Boolean> W(String str, long j) {
        int iV = bbo.v(str);
        ArrayList arrayList = new ArrayList();
        UserGoalInfo userGoalInfo = new UserGoalInfo();
        userGoalInfo.setSsoid(bm.a().getSsoid());
        userGoalInfo.setType(10);
        userGoalInfo.setValue(bbo.s(iV));
        userGoalInfo.setSyncStatus(0);
        userGoalInfo.setModifiedTime(j);
        arrayList.add(userGoalInfo);
        return SportHealthDataAPI.getInstance().setUserGoalInfo(arrayList).e0(new g98() { // from class: com.oplus.aiunit.vision.zgh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.valueOf(((CommonBackBean) obj).getErrorCode() == 0);
            }
        });
    }

    public final ocd<Boolean> X(String str, long j) {
        int iV = bbo.v(str) * 1000;
        ArrayList arrayList = new ArrayList();
        UserGoalInfo userGoalInfo = new UserGoalInfo();
        userGoalInfo.setSsoid(bm.a().getSsoid());
        userGoalInfo.setType(5);
        userGoalInfo.setValue(bbo.s(iV));
        userGoalInfo.setSyncStatus(0);
        userGoalInfo.setModifiedTime(j);
        arrayList.add(userGoalInfo);
        return SportHealthDataAPI.getInstance().setUserGoalInfo(arrayList).e0(new g98() { // from class: com.oplus.aiunit.vision.ygh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.valueOf(((CommonBackBean) obj).getErrorCode() == 0);
            }
        });
    }

    public final ocd<Boolean> Y(SportHealthSetting sportHealthSetting, String str, long j, boolean z) {
        String strName;
        if (z) {
            strName = sportHealthSetting.name();
        } else {
            strName = this.b + "/" + sportHealthSetting.name();
        }
        String strI = bbo.i(sportHealthSetting, str, this.c);
        UserPreference userPreference = new UserPreference();
        userPreference.setSsoid(bm.a().getSsoid());
        userPreference.setSyncStatus(0);
        userPreference.setModifiedTime(j);
        userPreference.setKey(strName);
        userPreference.setValue(strI);
        userPreference.setPushToCloud(z);
        f2b.o("SHS-SHSetDBRepository", "Start save preference, name=" + sportHealthSetting.name() + ", saveValue=" + strI + " saveToCloud=" + z);
        return SportHealthDataAPI.getInstance().setUserPreference(userPreference).D0(mqh.d()).e0(new g98() { // from class: com.oplus.aiunit.vision.ihh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.valueOf(((CommonBackBean) obj).getErrorCode() == 0);
            }
        });
    }

    public final ocd<Boolean> Z(String str, long j) {
        int iV = bbo.v(str);
        ArrayList arrayList = new ArrayList();
        UserGoalInfo userGoalInfo = new UserGoalInfo();
        userGoalInfo.setSsoid(bm.a().getSsoid());
        userGoalInfo.setType(9);
        userGoalInfo.setValue(bbo.s(iV));
        userGoalInfo.setSyncStatus(0);
        userGoalInfo.setModifiedTime(j);
        arrayList.add(userGoalInfo);
        return SportHealthDataAPI.getInstance().setUserGoalInfo(arrayList).e0(new g98() { // from class: com.oplus.aiunit.vision.pgh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.valueOf(((CommonBackBean) obj).getErrorCode() == 0);
            }
        });
    }

    public ocd<Boolean> a0(SportHealthSetting sportHealthSetting, String str, long j, boolean z) {
        f2b.o("SHS-SHSetDBRepository", "Start save preference, name=" + sportHealthSetting.name() + ", value=" + str + " saveToCloud=" + z);
        return sportHealthSetting == SportHealthSetting.STEP_GOAL_VALUE ? d0(str, j) : sportHealthSetting == SportHealthSetting.CALORIE_GOAL_VALUE ? X(str, j) : sportHealthSetting == SportHealthSetting.EXERCISE_TIME_GOAL_VALUE ? Z(str, j) : sportHealthSetting == SportHealthSetting.ACTIVITY_GOAL_VALUE ? W(str, j) : Y(sportHealthSetting, str, j, z);
    }

    @SuppressLint({"CheckResult"})
    public final void b0(final SportHealthSetting sportHealthSetting, final String str, long j, boolean z) {
        a0(sportHealthSetting, str, j, z).b(new a04() { // from class: com.oplus.aiunit.vision.bhh
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.J(sportHealthSetting, str, (Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.chh
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.K(sportHealthSetting, str, (Throwable) obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public void c0(SportHealthSetting sportHealthSetting, String str, long j, boolean z) {
        b0(sportHealthSetting, str, j, z);
    }

    public final ocd<Boolean> d0(String str, long j) {
        int iV = bbo.v(str);
        ArrayList arrayList = new ArrayList();
        UserGoalInfo userGoalInfo = new UserGoalInfo();
        userGoalInfo.setSsoid(bm.a().getSsoid());
        userGoalInfo.setType(0);
        userGoalInfo.setValue(bbo.s(iV));
        userGoalInfo.setSyncStatus(0);
        userGoalInfo.setModifiedTime(j);
        arrayList.add(userGoalInfo);
        return SportHealthDataAPI.getInstance().setUserGoalInfo(arrayList).e0(new g98() { // from class: com.oplus.aiunit.vision.wgh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.valueOf(((CommonBackBean) obj).getErrorCode() == 0);
            }
        });
    }

    public final udd<bgh> x(final SportHealthSetting sportHealthSetting) {
        return SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).e0(new g98() { // from class: com.oplus.aiunit.vision.ahh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.y(sportHealthSetting, (CommonBackBean) obj);
            }
        });
    }

    public final /* synthetic */ bgh y(SportHealthSetting sportHealthSetting, CommonBackBean commonBackBean) throws Throwable {
        ArrayList arrayList;
        if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null && (arrayList = (ArrayList) commonBackBean.getObj()) != null && arrayList.size() > 0 && arrayList.get(0) != null) {
            UserInfo userInfo = (UserInfo) arrayList.get(0);
            String birthday = userInfo.getBirthday();
            if (!TextUtils.isEmpty(birthday)) {
                int iJ = bbo.j(birthday);
                String strQ = bbo.q(sportHealthSetting, iJ);
                f2b.c("SHS-SHSetDBRepository", "Read preference by Age success, name=" + sportHealthSetting.name() + ", value=" + strQ + ", age=" + iJ);
                return new bgh(sportHealthSetting, strQ, (int) (userInfo.getModifiedTime() / 1000));
            }
        }
        String strP = bbo.p(sportHealthSetting, this.c);
        f2b.o("SHS-SHSetDBRepository", "Read preference by Age fail, no user info, name=" + sportHealthSetting.name() + ", use defaultValue=" + strP);
        return new bgh(sportHealthSetting, strP, 0);
    }

    public final /* synthetic */ void z(Throwable th) throws Throwable {
        f2b.o("SHS-SHSetDBRepository", "Change device setting success, save to db fail=" + th);
    }
}
