package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.AccountInfo;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.account.IAccount;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class mtc implements IAccount {
    public static final mtc c = new mtc();
    public final CopyOnWriteArrayList<xs9> a = new CopyOnWriteArrayList<>();
    public MutableLiveData<AccountUserInfo> b = new MutableLiveData<>();

    public class a extends yv0<CommonBackBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("NoAccountManager", " setUserInfo " + commonBackBean.getErrorCode());
        }
    }

    public class b extends yv0<CommonBackBean> {
        public final /* synthetic */ boolean i;

        public b(boolean z) {
            this.i = z;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("NoAccountManager", "next() called with: result = [" + commonBackBean + "]");
            if (commonBackBean.getErrorCode() != 0) {
                f2b.c("NoAccountManager", "Database setUserInfo login failed");
                return;
            }
            f2b.c("NoAccountManager", "Database setUserInfo login success");
            if (this.i) {
                mtc.this.e();
            }
        }
    }

    public static /* synthetic */ Integer b(CommonBackBean commonBackBean) {
        try {
        } catch (Exception e) {
            f2b.g("NoAccountManager", e.getMessage());
        }
        if (commonBackBean.getObj() == null) {
            return Integer.valueOf(rm.a(UserInfo.BIRTHDAY_DEFAULT));
        }
        List list = (List) commonBackBean.getObj();
        if (list.size() > 0) {
            return Integer.valueOf(rm.a(((UserInfo) list.get(0)).getBirthday()));
        }
        return Integer.valueOf(rm.a(UserInfo.BIRTHDAY_DEFAULT));
    }

    public void A(boolean z) {
        f2b.c("NoAccountManager", "refreshUserInfo() called");
        AccountInfo accountInfo = new AccountInfo();
        accountInfo.setSsoid("13579000");
        accountInfo.setLogin(true);
        SportHealthDataAPI.getInstance().login(accountInfo).subscribe(new a());
        UserInfo userInfo = new UserInfo();
        userInfo.setSsoid("13579000");
        userInfo.setUserName(i());
        userInfo.setAccountName(v());
        userInfo.setUserNameNeedModify(false);
        userInfo.setCountry(f());
        userInfo.setStatus("");
        userInfo.setBirthday("");
        userInfo.setSex("");
        userInfo.setUploadAvatar(false);
        userInfo.setAvatar("");
        hnh.l().B("user_ssoid", getSsoid());
        hnh.l().B("user_accoutname", "");
        hnh.l().B(DBTableConstants.DBFamilyMemberInfoTable.USER_NAME, "");
        hnh.l().B("user_avatar", "");
        f2b.c("NoAccountManager", "weight1 = " + hnh.l().u("user_metric_weight", "60000"));
        userInfo.setCreateTime(System.currentTimeMillis());
        userInfo.setModifiedTime(System.currentTimeMillis());
        userInfo.setInsertDataType(1);
        SportHealthDataAPI.getInstance().setUserInfo(userInfo).subscribe(new b(z));
    }

    @Override // com.heytap.health.account.IAccount
    public String a() {
        return "";
    }

    public void d(Activity activity, boolean z) {
        s();
    }

    public final void e() {
        synchronized (mtc.class) {
            try {
                Iterator<xs9> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().Q6();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.heytap.health.account.IAccount
    public String f() {
        String strT = hnh.l().t("statement_region_key");
        f2b.c("NoAccountManager", "accountCountry() called country = " + strT);
        return strT;
    }

    @Override // com.heytap.health.account.IAccount
    public void g(Activity activity) {
    }

    @Override // com.heytap.health.account.IAccount
    public ocd<Integer> getAge() {
        return SportHealthDataAPI.getInstance().getUserInfo(getSsoid()).e0(new g98() { // from class: com.oplus.aiunit.vision.ltc
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return mtc.b((CommonBackBean) obj);
            }
        });
    }

    @Override // com.heytap.health.account.IAccount
    public String getSsoid() {
        return "13579000";
    }

    @Override // com.heytap.health.account.IAccount
    public void h() {
    }

    @Override // com.heytap.health.account.IAccount
    public String i() {
        return "No Login";
    }

    @Override // com.heytap.health.account.IAccount
    public boolean isLogin() {
        return true;
    }

    @Override // com.heytap.health.account.IAccount
    public void j(Activity activity) {
    }

    @Override // com.heytap.health.account.IAccount
    public void k(Activity activity) {
        d(activity, false);
    }

    @Override // com.heytap.health.account.IAccount
    public void l(Activity activity, IAccount.HealthBrand healthBrand) {
        d(activity, false);
    }

    @Override // com.heytap.health.account.IAccount
    public MutableLiveData<AccountUserInfo> m() {
        AccountUserInfo accountUserInfo = new AccountUserInfo();
        accountUserInfo.accountName = "";
        accountUserInfo.avatarUrl = "";
        accountUserInfo.ssoid = getSsoid();
        accountUserInfo.userName = "";
        this.b.postValue(accountUserInfo);
        return this.b;
    }

    @Override // com.heytap.health.account.IAccount
    public String n() {
        return getSsoid();
    }

    @Override // com.heytap.health.account.IAccount
    public void o(Activity activity) {
    }

    @Override // com.heytap.health.account.IAccount
    public void p() {
    }

    @Override // com.heytap.health.account.IAccount
    public void q(IAccount.b bVar) {
        if (bVar == null) {
            f2b.v("NoAccountManager", "getSsoidAsync() callback is null");
        } else {
            bVar.onSuccess(getSsoid());
        }
    }

    @Override // com.heytap.health.account.IAccount
    public void r() {
    }

    @Override // com.heytap.health.account.IAccount
    public void s() {
        A(true);
    }

    @Override // com.heytap.health.account.IAccount
    public void t(xs9 xs9Var) {
        synchronized (mtc.class) {
            this.a.remove(xs9Var);
        }
    }

    @Override // com.heytap.health.account.IAccount
    public String u() {
        return null;
    }

    @Override // com.heytap.health.account.IAccount
    public String v() {
        return "No Login";
    }

    @Override // com.heytap.health.account.IAccount
    public void w(xs9 xs9Var) {
        synchronized (mtc.class) {
            try {
                if (this.a.contains(xs9Var)) {
                    return;
                }
                this.a.add(xs9Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.heytap.health.account.IAccount
    public IAccount.HealthBrand x() {
        return !isLogin() ? IAccount.HealthBrand.NONE : !"oppo".equalsIgnoreCase(hnh.l().u("SP_KEY_BRAND", "oppo")) ? IAccount.HealthBrand.ONEPLUS : IAccount.HealthBrand.OPPO;
    }

    @Override // com.heytap.health.account.IAccount
    public String y() {
        return getSsoid();
    }

    @Override // com.heytap.health.account.IAccount
    public void z(Activity activity, String str, IAccount.a<nm> aVar, boolean z) {
        f2b.o("NoAccountManager", "generateTicket");
    }
}
