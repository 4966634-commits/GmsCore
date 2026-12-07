package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.AccountInfo;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.account.IAccount;
import com.heytap.health.account.oppo.LoginBean;
import com.heytap.health.account.oppo.OppoAccountBean;
import com.heytap.health.account_impl.ChooseBrandDialog;
import com.heytap.health.account_impl.manager.WatchTicketDelegate;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.router.health.StepCleanService;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.accountsdk.base.account.AcAccountManager;
import com.oplus.accountsdk.base.account.ILogoutCallback;
import com.oplus.accountsdk.base.account.beans.AcAccountToken;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.account.config.AcOpenAccountConfig;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.platform.account.webview.util.AccountLogLevel;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public class apd implements IAccount, ILogoutCallback {
    public static final boolean s = ml0.n();
    public static final boolean t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final apd y;
    public long b;
    public boolean c;
    public volatile boolean m;
    public volatile long n;
    public long q;
    public String a = "";
    public String d = "";
    public volatile String e = "";
    public volatile String f = "";
    public volatile String g = "";
    public int h = 0;
    public final mtc i = new mtc();
    public final WatchTicketDelegate j = new WatchTicketDelegate(new Runnable() { // from class: com.oplus.aiunit.vision.tod
        @Override // java.lang.Runnable
        public final void run() {
            this.i.M0();
        }
    });
    public MutableLiveData<AccountUserInfo> k = new MutableLiveData<>();
    public final CopyOnWriteArrayList<xs9> l = new CopyOnWriteArrayList<>();
    public final AtomicBoolean o = new AtomicBoolean(false);
    public UserInfo p = new UserInfo();
    public volatile boolean r = false;

    public class a extends yb1<OppoAccountBean> {
        public final /* synthetic */ int i;
        public final /* synthetic */ boolean j;

        public a(int i, boolean z) {
            this.i = i;
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.h("OppoAccountManager", "requestUserInfo onFailure: " + str, th);
            if (apd.this.h == 2) {
                if (this.j) {
                    apd.this.P0(str);
                }
                apd.this.h = 0;
            } else {
                apd.this.h++;
                apd.this.a1(this.i, this.j);
            }
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(OppoAccountBean oppoAccountBean) throws PackageManager.NameNotFoundException {
            oppoAccountBean.setSsoid(apd.this.d);
            f2b.c("OppoAccountManager", "requestCloudUserInfo---onResponse +++++: " + oppoAccountBean);
            apd apdVar = apd.this;
            apdVar.p = apdVar.j0(oppoAccountBean);
            dxg.j(apd.this.d0(), apd.this.p.getSsoid());
            apd apdVar2 = apd.this;
            apdVar2.m1(apdVar2.p, this.i, this.j);
            apd.this.h = 0;
        }
    }

    public class b implements AcLogUtil.IAcLogImpl {
        public b() {
        }

        @Override // com.oplus.accountsdk.base.common.util.AcLogUtil.IAcLogImpl
        public void d(@NonNull String str, @NonNull String str2) {
            f2b.c(str, str2);
        }

        @Override // com.oplus.accountsdk.base.common.util.AcLogUtil.IAcLogImpl
        public void e(@NonNull String str, @NonNull String str2) {
            f2b.c(str, str2);
        }

        @Override // com.oplus.accountsdk.base.common.util.AcLogUtil.IAcLogImpl
        public void i(@NonNull String str, @NonNull String str2) {
            f2b.c(str, str2);
        }

        @Override // com.oplus.accountsdk.base.common.util.AcLogUtil.IAcLogImpl
        public void w(@NonNull String str, @NonNull String str2) {
            f2b.c(str, str2);
        }
    }

    public class c extends yv0<CommonBackBean> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("OppoAccountManager", " setUserInfo " + commonBackBean.getErrorCode());
        }
    }

    public class d extends yv0<CommonBackBean> {
        public final /* synthetic */ int i;
        public final /* synthetic */ boolean j;

        public d(int i, boolean z) {
            this.i = i;
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() != 0 || this.i != 1) {
                f2b.c("OppoAccountManager", "Database setUserInfo login failed");
                return;
            }
            f2b.c("OppoAccountManager", "Database setUserInfo login success");
            if (this.j) {
                apd.this.Q0();
            }
        }
    }

    public class e implements ChooseBrandDialog.a {
        public e() {
        }

        @Override // com.heytap.health.account_impl.ChooseBrandDialog.a
        public void a() {
            apd.this.i.s();
        }

        @Override // com.heytap.health.account_impl.ChooseBrandDialog.a
        public void b(IAccount.HealthBrand healthBrand) {
            apd.this.a0(healthBrand);
        }

        @Override // com.heytap.health.account_impl.ChooseBrandDialog.a
        public void c() {
        }
    }

    public class f extends yv0<CommonBackBean> {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.g("OppoAccountManager", "Database logout error login=" + apd.this.isLogin());
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("OppoAccountManager", "Database logout success code=" + commonBackBean.getErrorCode() + " login=" + apd.this.isLogin());
        }
    }

    static {
        boolean zT = ml0.t();
        t = zT;
        String strA = uy6.a(jf8.a(), tg0.E);
        u = strA;
        String strA2 = uy6.a(jf8.a(), tg0.F);
        v = strA2;
        if (zT) {
            strA = "12142519";
        }
        w = strA;
        if (zT) {
            strA2 = "8a71fd6af3dc497da5d3e000d93215f8";
        }
        x = strA2;
        y = new apd();
    }

    public apd() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        r0();
        s0();
        f2b.c("OppoAccountManager", "OppoAccountManager | TEST is " + t);
    }

    public static /* synthetic */ udd A(ocd ocdVar, BaseResponse baseResponse) {
        return ocdVar;
    }

    public static /* synthetic */ Integer b(CommonBackBean commonBackBean) {
        try {
        } catch (Exception e2) {
            f2b.g("OppoAccountManager", e2.getMessage());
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

    public static apd n0() {
        return y;
    }

    public static boolean x0(String str) {
        return (TextUtils.isEmpty(str) || "-1".equals(str)) ? false : true;
    }

    public final /* synthetic */ void A0(final fo9 fo9Var, AcApiResponse acApiResponse) {
        f2b.c("OppoAccountManager", "login call() called with: loginAcApiResponse = [" + acApiResponse + "]");
        StringBuilder sb = new StringBuilder();
        sb.append("login code is ");
        sb.append(acApiResponse.getCode());
        f2b.o("OppoAccountManager", sb.toString());
        hnh.l().z("flag_token_exist", 1);
        if (acApiResponse.getCode() == -200) {
            final long jP0 = p0();
            ThreadUtils.doInBackground("login", new Runnable() { // from class: com.oplus.aiunit.vision.yod
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.z0(fo9Var, jP0);
                }
            });
        } else if (acApiResponse.getCode() == -208) {
            O0();
        } else {
            P0(acApiResponse.getMsg());
        }
    }

    public final /* synthetic */ void B0() {
        AcAccountInfo data;
        AcApiResponse<AcAccountInfo> accountInfo = m0().getAccountInfo();
        if (accountInfo.getCode() == -200 && (data = accountInfo.getData()) != null) {
            this.f = data.getAccountName();
            this.g = data.getAvatarUrl();
            this.e = data.getUserName();
        }
        AccountUserInfo accountUserInfo = new AccountUserInfo();
        accountUserInfo.accountName = v();
        accountUserInfo.avatarUrl = u();
        accountUserInfo.ssoid = getSsoid();
        accountUserInfo.userName = i();
        this.k.postValue(accountUserInfo);
    }

    public final /* synthetic */ void C0(final IAccount.b bVar) {
        final String ssoid = getSsoid();
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.qod
            @Override // java.lang.Runnable
            public final void run() {
                bVar.onSuccess(ssoid);
            }
        });
    }

    public final /* synthetic */ void F0(long j) {
        boolean zIsLogin;
        this.r = true;
        fo9 fo9VarM0 = m0();
        if (fo9VarM0 != null) {
            zIsLogin = fo9VarM0.isLogin();
            k1(j, zIsLogin);
        } else {
            zIsLogin = false;
        }
        f2b.c("OppoAccountManager", "refreshTokenExistFlag isTokenExist is " + zIsLogin + ", client " + fo9VarM0);
        this.r = false;
    }

    public final /* synthetic */ void G0() {
        AcApiResponse<AcAccountInfo> accountInfo = m0().getAccountInfo();
        f2b.c("OppoAccountManager", "refreshUCName call() called with: acAccountInfoAcApiResponse = [" + accountInfo + "]");
        int code = accountInfo.getCode();
        if (code != -200) {
            if (code == 4042 || code == 4043 || code == 44001) {
                f2b.g("OppoAccountManager", "refreshUCName tokenInvalid code " + code);
                i1();
                c0f.j(d0(), "login");
                M0();
                return;
            }
            return;
        }
        AcAccountInfo data = accountInfo.getData();
        if (data != null) {
            e1(data);
            String userName = data.getUserName();
            String accountName = data.getAccountName();
            String avatarUrl = data.getAvatarUrl();
            this.e = userName;
            this.f = accountName;
            this.g = avatarUrl;
            Iterator<xs9> it = this.l.iterator();
            while (it.hasNext()) {
                it.next().Z5();
            }
        }
    }

    public final /* synthetic */ void H0() {
        fo9 fo9VarM0 = m0();
        AcApiResponse<AcAccountToken> accountToken = fo9VarM0.getAccountToken();
        f2b.c("OppoAccountManager", "login getAccountToken=" + accountToken);
        if (!accountToken.isSuccess()) {
            f2b.v("OppoAccountManager", "get acAccountToken fail. code=" + accountToken.getCode());
            P0("get acAccountToken fail");
            return;
        }
        if ("HEYTAP".equalsIgnoreCase(accountToken.getData().getAccountType())) {
            U0("oppo");
        } else {
            U0("oneplus");
        }
        AcApiResponse<AcAccountInfo> accountInfo = fo9VarM0.getAccountInfo();
        if (!accountInfo.isSuccess()) {
            f2b.v("OppoAccountManager", "get acAccountInfo fail. code=" + accountInfo.getCode());
            P0("get acAccountInfo fail");
            return;
        }
        AcAccountInfo data = accountInfo.getData();
        hnh.l().B("key_account_country", data.getCountry());
        String ssoid = data.getSsoid();
        String str = Objects.equals(f(), "RU") ? "000000000" : ssoid;
        hnh.l().B("user_ssoid", str);
        hnh.l().B("user_real_ssoid", ssoid);
        f2b.c("OppoAccountManager", "login call() ssoid = " + str);
    }

    public final /* synthetic */ boolean I0(BaseResponse baseResponse) throws Throwable {
        f2b.c("OppoAccountManager", "requestCloudUserInfo: loginBeanBaseResponse is " + baseResponse);
        boolean zIsEmpty = TextUtils.isEmpty(((LoginBean) baseResponse.getBody()).getSsoid());
        boolean z = zIsEmpty ^ true;
        if (!zIsEmpty) {
            String ssoid = ((LoginBean) baseResponse.getBody()).getSsoid();
            String ssoid2 = getSsoid();
            this.d = ssoid;
            hnh.l().B("user_ssoid", ssoid);
            f2b.c("OppoAccountManager", "assembly cloudSsoid is " + ssoid + ", ssoid is " + ssoid2);
        }
        return z;
    }

    public final /* synthetic */ void J0(AtomicReference atomicReference, boolean z, boolean z2, final boolean z3, final Activity activity) {
        AcApiResponse<AcAccountInfo> accountInfo = m0().getAccountInfo();
        f2b.c("OppoAccountManager", "getAccountFromClient call() called with: acAccountInfoAcApiResponse = [" + accountInfo + "]");
        int code = accountInfo.getCode();
        if (code == -200) {
            atomicReference.set(accountInfo.getData());
            e1((AcAccountInfo) atomicReference.get());
            if (z) {
                c0f.j(d0(), "login");
                Iterator<xs9> it = this.l.iterator();
                while (it.hasNext()) {
                    it.next().n5();
                }
            }
        } else {
            if (code == 4042 || code == 4043 || code == 44001) {
                M0();
                return;
            }
            atomicReference.set(k0());
        }
        if (atomicReference.get() == null) {
            P0("");
        } else {
            String userName = ((AcAccountInfo) atomicReference.get()).getUserName();
            String accountName = ((AcAccountInfo) atomicReference.get()).getAccountName();
            String avatarUrl = ((AcAccountInfo) atomicReference.get()).getAvatarUrl();
            this.e = userName;
            this.f = accountName;
            this.g = avatarUrl;
        }
        if (!z2) {
            if (code == -1000) {
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.kod
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.L0(activity);
                    }
                });
                return;
            } else {
                a1(1, z3);
                return;
            }
        }
        if (code == -200 && c0f.b(d0()) && TextUtils.isEmpty(V0())) {
            a();
        }
        ThreadUtils.doInBackground("nativeUser", new Runnable() { // from class: com.oplus.aiunit.vision.jod
            @Override // java.lang.Runnable
            public final void run() throws PackageManager.NameNotFoundException {
                this.i.K0(z3);
            }
        }, 300L);
    }

    public final /* synthetic */ void L0(Activity activity) {
        h1(activity, false);
    }

    public final void M0() {
        f2b.c("OppoAccountManager", "login");
        fo9 fo9VarM0 = m0();
        if (fo9VarM0 == null) {
            f2b.g("OppoAccountManager", "login() called with: client = [null]");
            return;
        }
        long jZ0 = Z0();
        if (jZ0 <= 0) {
            f0(fo9VarM0);
            return;
        }
        f2b.o("OppoAccountManager", "login() delay " + jZ0 + "ms after AcAccountManager.init");
        if (this.o.compareAndSet(false, true)) {
            T0(jZ0);
        }
    }

    public final void N0(String str) {
        f2b.c("OppoAccountManager", "noticeDbLogout() called with: ssoid = [" + str + "]");
        ((StepCleanService) u1.c().a("/lib_base/stepClean").navigation()).q3();
        AccountInfo accountInfo = new AccountInfo();
        accountInfo.setLogin(false);
        accountInfo.setSsoid(str);
        SportHealthDataAPI.getInstance().logout(accountInfo).subscribe(new f());
    }

    public void O0() {
        f2b.c("OppoAccountManager", "notifyLogCancelEvent()");
        Iterator<xs9> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().M5();
        }
    }

    public void P0(String str) {
        f2b.c("OppoAccountManager", "notifyLoginFailed() errMsg=" + str);
        Iterator<xs9> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().G1(str);
        }
    }

    public void Q0() {
        f2b.c("OppoAccountManager", "notifyLoginSuccess()");
        Iterator<xs9> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().Q6();
        }
    }

    public final void R0() {
        Iterator<xs9> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().Z5();
        }
    }

    public void S0(OppoAccountBean oppoAccountBean, int i, boolean z) throws PackageManager.NameNotFoundException {
        this.p = j0(oppoAccountBean);
        dxg.j(d0(), this.p.getSsoid());
        m1(this.p, i, z);
        f2b.c("OppoAccountManager", "onAccountReq() called with: bean = [" + oppoAccountBean + "], type = [" + i + "], notifyLoginListener = [" + z + "]");
    }

    public final void T0(long j) {
        if (ThreadUtils.isMainThread()) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.sod
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.e0();
                }
            }, j);
        } else {
            ThreadUtils.doInBackground("loginDelay", new Runnable() { // from class: com.oplus.aiunit.vision.sod
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.e0();
                }
            }, j);
        }
    }

    public final synchronized void U0(String str) {
        f2b.c("OppoAccountManager", "putBrand " + str);
        hnh.l().B("SP_KEY_BRAND", str);
    }

    public final String V0() {
        if (!v0()) {
            return "";
        }
        String strU = hnh.l().u("account_token", "");
        return x0(strU) ? strU : "";
    }

    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final void E0(long j, String str) {
        try {
            fo9 fo9VarM0 = m0();
            acApiResponseRefresh = fo9VarM0 != null ? fo9VarM0.refresh() : null;
            if (acApiResponseRefresh != null) {
                f2b.o("OppoAccountManager", "refresh code is " + acApiResponseRefresh.getCode());
                boolean zIsSuccess = acApiResponseRefresh.isSuccess();
                if (zIsSuccess || acApiResponseRefresh.getCode() == -219) {
                    String strG0 = u0(j) ? g0(fo9VarM0) : "";
                    if (zIsSuccess || (x0(str) && x0(strG0) && !TextUtils.equals(str, strG0))) {
                        if (h0(j, true, strG0)) {
                            Q0();
                            return;
                        }
                        return;
                    }
                }
            }
        } catch (RuntimeException e2) {
            f2b.w("OppoAccountManager", "account token refresh failed", e2);
        }
        if (h0(j, false, "")) {
            if (acApiResponseRefresh == null) {
                P0("account token refresh unavailable");
            } else if (k48.k().l()) {
                M0();
            } else {
                P0(acApiResponseRefresh.getMsg());
            }
        }
    }

    public final void X(UserInfo userInfo, OppoAccountBean oppoAccountBean) {
        if (l1(this.d)) {
            return;
        }
        if (oppoAccountBean.getCheckStatus() != 1) {
            if (w0(oppoAccountBean.getHeight()) && w0(oppoAccountBean.getWeight())) {
                Y(this.d);
                return;
            }
            return;
        }
        userInfo.setSex(oppoAccountBean.getSex());
        userInfo.setBirthday(oppoAccountBean.getBirthday());
        userInfo.setHeight(oppoAccountBean.getHeight());
        userInfo.setWeight(oppoAccountBean.getWeight());
        g1(this.d);
    }

    public final void X0(final long j) {
        f2b.c("OppoAccountManager", "refreshTokenExistFlag mTokenExistRefreshing is " + this.r);
        if (this.r) {
            return;
        }
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.rod
            @Override // java.lang.Runnable
            public final void run() {
                this.i.F0(j);
            }
        });
    }

    public final void Y(String str) {
        try {
            str = u1q.c(str);
        } catch (IOException e2) {
            f2b.g("OppoAccountManager", e2.getMessage());
        }
        int iP = hnh.m(LaunchConstant.OOBE_NAME).p(LaunchConstant.USER_INFO_GUIDE_FLAG + str, 0) | 2;
        hnh.m(LaunchConstant.OOBE_NAME).z(LaunchConstant.USER_INFO_GUIDE_FLAG + str, iP);
    }

    public final void Y0() {
        ThreadUtils.doInBackground("refreshUser", new Runnable() { // from class: com.oplus.aiunit.vision.xod
            @Override // java.lang.Runnable
            public final void run() {
                this.i.H0();
            }
        });
    }

    public void Z(Activity activity, boolean z) {
        boolean zIsLogin = isLogin();
        f2b.c("OppoAccountManager", "bindAccountSDK() called login is " + zIsLogin + ", onLaunch = " + z);
        if (zIsLogin) {
            M0();
        } else {
            h1(activity, z);
        }
    }

    public final long Z0() {
        long j = this.n;
        if (j <= 0) {
            return 0L;
        }
        return Math.max(0L, 500 - (System.currentTimeMillis() - j));
    }

    @Override // com.heytap.health.account.IAccount
    public String a() {
        if (!c0f.b(d0())) {
            return V0();
        }
        if (!v0()) {
            c0();
            return "";
        }
        final long jP0 = p0();
        if (jP0 < 0) {
            return "";
        }
        if (!t0()) {
            return this.i.a();
        }
        if (!ThreadUtils.isMainThread()) {
            return D0(jP0);
        }
        ThreadUtils.doInBackground("getToken", new Runnable() { // from class: com.oplus.aiunit.vision.uod
            @Override // java.lang.Runnable
            public final void run() {
                this.i.D0(jP0);
            }
        });
        return l0(jP0);
    }

    public final synchronized void a0(IAccount.HealthBrand healthBrand) {
        try {
            f2b.c("OppoAccountManager", "brandChosen() called with: brand = [" + healthBrand + "]");
            c0();
            if (healthBrand == IAccount.HealthBrand.OPPO) {
                U0("oppo");
            } else {
                U0("oneplus");
            }
            this.m = false;
            M0();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a1(int i, boolean z) {
        String strA = a();
        HashMap map = new HashMap();
        map.put(zzfjs.zzad, strA);
        map.put("appPackage", d0().getPackageName());
        f2b.c("OppoAccountManager", "requestCloudUserInfo | params=" + map);
        f2b.c("OppoAccountManager", "requestCloudUserInfo() called with: token = [" + strA + "], type = [" + i + "], notifyLoginListener = [" + z + "]");
        ocd<BaseResponse<LoginBean>> ocdVarB = ((mm) k3h.b(mm.class)).b(map);
        final ocd<BaseResponse<OppoAccountBean>> ocdVarA = ((mm) k3h.b(mm.class)).a(map);
        ocdVarB.L(new vse() { // from class: com.oplus.aiunit.vision.nod
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return this.i.I0((BaseResponse) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.ood
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return apd.A(ocdVarA, (BaseResponse) obj);
            }
        }).D0(mqh.d()).subscribe(new a(i, z));
    }

    public final void b0(fo9 fo9Var, long j) {
        if (c0f.b(d0())) {
            synchronized (this) {
                if (j == this.b && v0()) {
                    c0();
                    this.c = true;
                    i0(this.b, g0(fo9Var));
                }
            }
        }
    }

    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public final void K0(boolean z) throws PackageManager.NameNotFoundException {
        f2b.c("OppoAccountManager", "requestNativeUserInfo() called");
        OppoAccountBean oppoAccountBean = new OppoAccountBean();
        oppoAccountBean.setSsoid("000000000");
        oppoAccountBean.setUserName(this.e);
        oppoAccountBean.setAccountName(this.f);
        oppoAccountBean.setAvatar(this.g);
        oppoAccountBean.setCountry(f());
        S0(oppoAccountBean, 1, z);
    }

    public final synchronized void c0() {
        this.b++;
        this.c = false;
        this.a = "";
        if (c0f.b(d0())) {
            hnh.l().B("account_token", "");
        }
    }

    public final void c1(final Activity activity, final boolean z, final boolean z2) {
        final boolean zEquals = Objects.equals(f(), "RU");
        final AtomicReference atomicReference = new AtomicReference(k0());
        if (atomicReference.get() != null) {
            String userName = ((AcAccountInfo) atomicReference.get()).getUserName();
            String accountName = ((AcAccountInfo) atomicReference.get()).getAccountName();
            String avatarUrl = ((AcAccountInfo) atomicReference.get()).getAvatarUrl();
            this.e = userName;
            this.f = accountName;
            this.g = avatarUrl;
        }
        f2b.c("OppoAccountManager", "requestUserInfo() called notCloud is " + zEquals);
        ThreadUtils.doInBackground("requestUser", new Runnable() { // from class: com.oplus.aiunit.vision.wod
            @Override // java.lang.Runnable
            public final void run() {
                this.i.J0(atomicReference, z2, zEquals, z, activity);
            }
        });
    }

    public final Context d0() {
        return jf8.a();
    }

    public void d1(boolean z, boolean z2) {
        if (v0()) {
            c1(null, z, z2);
        }
    }

    public final void e0() {
        if (!this.m) {
            this.o.set(false);
            f2b.o("OppoAccountManager", "delayed login skipped, account sdk needs re-init");
            return;
        }
        long jZ0 = Z0();
        if (jZ0 > 0) {
            f2b.o("OppoAccountManager", "delayed login wait another " + jZ0 + "ms after re-init");
            T0(jZ0);
            return;
        }
        fo9 fo9VarM0 = m0();
        this.o.set(false);
        if (fo9VarM0 == null) {
            f2b.g("OppoAccountManager", "delayed login skipped, client = [null]");
        } else {
            f0(fo9VarM0);
        }
    }

    public final void e1(AcAccountInfo acAccountInfo) {
        hnh.l().B("SP_NAME_ACCOUNT_INFO", nk8.g(acAccountInfo));
    }

    @Override // com.heytap.health.account.IAccount
    public String f() {
        String strT = hnh.l().t("key_account_country");
        f2b.c("OppoAccountManager", "accountCountry() called SPUtils country=" + strT);
        if (!TextUtils.isEmpty(strT)) {
            return strT;
        }
        String strT2 = hnh.l().t("statement_region_key");
        f2b.c("OppoAccountManager", "accountCountry() called STATEMENT country is " + strT2);
        return strT2;
    }

    public final void f0(final fo9 fo9Var) {
        Context contextN = bt.j().n();
        if (contextN == null) {
            contextN = d0();
        }
        fo9Var.login(contextN, new o9() { // from class: com.oplus.aiunit.vision.vod
            @Override // com.oplus.aiunit.vision.o9
            public final void call(Object obj) {
                this.a.A0(fo9Var, (AcApiResponse) obj);
            }
        });
    }

    public final void f1() {
        f2b.c("OppoAccountManager", "sendLoginBroadcastDelay() called");
        Intent intent = new Intent("health.action.account.login");
        intent.setPackage(d0().getPackageName());
        d0().sendBroadcast(intent);
    }

    @Override // com.heytap.health.account.IAccount
    public void g(Activity activity) {
        f2b.c("OppoAccountManager", "startLogout() called");
        if (isLogin()) {
            j(activity);
        } else {
            onLogout();
        }
    }

    public final String g0(fo9 fo9Var) {
        AcApiResponse<AcAccountToken> v1Token;
        AcAccountToken data = null;
        if (fo9Var == null) {
            v1Token = null;
        } else {
            try {
                v1Token = fo9Var.getV1Token();
            } catch (RuntimeException e2) {
                f2b.w("OppoAccountManager", "getV1Token failed", e2);
                return "";
            }
        }
        if (v1Token != null && v1Token.isSuccess()) {
            data = v1Token.getData();
        }
        String token = data == null ? "" : data.getToken();
        return x0(token) ? token : "";
    }

    public final void g1(String str) {
        try {
            str = u1q.c(str);
        } catch (IOException e2) {
            f2b.g("OppoAccountManager", e2.getMessage());
        }
        hnh.m(LaunchConstant.OOBE_NAME).z(LaunchConstant.USER_INFO_GUIDE_FLAG + str, 3);
    }

    @Override // com.heytap.health.account.IAccount
    @SuppressLint({"CheckResult"})
    public ocd<Integer> getAge() {
        return SportHealthDataAPI.getInstance().getUserInfo(getSsoid()).e0(new g98() { // from class: com.oplus.aiunit.vision.pod
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return apd.b((CommonBackBean) obj);
            }
        });
    }

    @Override // com.heytap.health.account.IAccount
    public String getSsoid() {
        if (zoh.INSTANCE.b(jf8.a())) {
            f2b.o("OppoAccountManager", "getSsoid(), oplus feature");
            return this.i.getSsoid();
        }
        if (!v0()) {
            return "";
        }
        if (!isLogin()) {
            f2b.o("OppoAccountManager", "getSsoid() isLogin is false");
            return this.i.getSsoid();
        }
        this.d = hnh.l().t("user_ssoid");
        f2b.c("OppoAccountManager", "getSsoid() called mSsoid is " + this.d);
        return this.d;
    }

    @Override // com.heytap.health.account.IAccount
    public void h() {
        final String strV0;
        final long j;
        f2b.c("OppoAccountManager", "reLogin() called");
        if (c0f.b(d0())) {
            synchronized (this) {
                strV0 = V0();
                i1();
                this.c = true;
                j = this.b;
            }
            ThreadUtils.doInBackground("reLogin", new Runnable() { // from class: com.oplus.aiunit.vision.hod
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.E0(j, strV0);
                }
            });
        }
    }

    public final synchronized boolean h0(long j, boolean z, String str) {
        if (!i0(j, str)) {
            return false;
        }
        if (z) {
            hnh.l().D("flag_login", true);
            hnh.l().z("flag_token_exist", 2);
        }
        return true;
    }

    public final void h1(Activity activity, boolean z) {
        ChooseBrandDialog.m(activity, new e(), z);
    }

    @Override // com.heytap.health.account.IAccount
    public String i() {
        f2b.c("OppoAccountManager", "getUserName() called");
        return this.e;
    }

    public final synchronized boolean i0(long j, String str) {
        long j2 = this.b;
        if (j == j2 && this.c) {
            this.b = j2 + 1;
            this.c = false;
            if (!v0()) {
                return false;
            }
            if (x0(str)) {
                j1(str);
            }
            return true;
        }
        return false;
    }

    public synchronized void i1() {
        f2b.o("OppoAccountManager", "tokenInvalid");
        c0();
        hnh.l().D("flag_login", false);
    }

    @Override // com.heytap.health.account.IAccount
    public boolean isLogin() {
        if (!v0()) {
            return false;
        }
        if (m0() == null) {
            f2b.o("OppoAccountManager", "isLogin() client is null");
            return false;
        }
        if (hnh.l().g("flag_login")) {
            f2b.c("OppoAccountManager", "isLogin FLAG_LOGIN");
            return true;
        }
        boolean zT0 = t0();
        f2b.c("OppoAccountManager", "isLogin() called login is " + zT0);
        return zT0;
    }

    @Override // com.heytap.health.account.IAccount
    public void j(Activity activity) {
        if (System.currentTimeMillis() - this.q < 1000) {
            return;
        }
        this.q = System.currentTimeMillis();
        if (!isLogin()) {
            h1(activity, false);
            return;
        }
        Intent accountSettingIntent = AcAccountManager.getAccountSettingIntent(d0());
        f2b.c("OppoAccountManager", "doJump2UserCenter() called " + activity + ", intent is " + accountSettingIntent);
        if (accountSettingIntent == null || activity == null) {
            return;
        }
        activity.startActivity(accountSettingIntent);
    }

    public final UserInfo j0(OppoAccountBean oppoAccountBean) {
        this.e = oppoAccountBean.getUserName();
        this.f = oppoAccountBean.getAccountName();
        this.g = oppoAccountBean.getAvatar();
        this.p.setSsoid(getSsoid());
        this.p.setUserName(oppoAccountBean.getUserName());
        this.p.setAccountName(oppoAccountBean.getAccountName());
        this.p.setUserNameNeedModify(oppoAccountBean.isUserNameNeedModify());
        this.p.setCountry(oppoAccountBean.getCountry());
        this.p.setStatus(oppoAccountBean.getStatus());
        this.p.setBirthday(oppoAccountBean.getBirthday());
        this.p.setSex(oppoAccountBean.getSex());
        this.p.setUploadAvatar(oppoAccountBean.isUploadAvatar());
        this.p.setAvatar(oppoAccountBean.getAvatar());
        X(this.p, oppoAccountBean);
        hnh.l().B("user_ssoid", getSsoid());
        hnh.l().B("user_accoutname", oppoAccountBean.getAccountName());
        hnh.l().B(DBTableConstants.DBFamilyMemberInfoTable.USER_NAME, oppoAccountBean.getUserName());
        hnh.l().B("user_avatar", oppoAccountBean.getAvatar());
        if (!"0".equals(oppoAccountBean.getHeight())) {
            hnh.l().B("user_metric_height", oppoAccountBean.getHeight());
        }
        if (!"0".equals(oppoAccountBean.getWeight())) {
            hnh.l().B("user_metric_weight", oppoAccountBean.getWeight());
        }
        f2b.c("OppoAccountManager", "weight1 = " + hnh.l().u("user_metric_weight", "60000"));
        this.p.setCreateTime(oppoAccountBean.getCreateTime());
        this.p.setModifiedTime(oppoAccountBean.getModifiedTime());
        R0();
        return this.p;
    }

    public final void j1(String str) {
        this.a = str;
        if (x0(str)) {
            hnh.l().B("account_token", str);
        }
    }

    @Override // com.heytap.health.account.IAccount
    public void k(Activity activity) {
        Z(activity, false);
    }

    public final AcAccountInfo k0() {
        AcAccountInfo acAccountInfo = (AcAccountInfo) nk8.a(hnh.l().t("SP_NAME_ACCOUNT_INFO"), AcAccountInfo.class);
        f2b.c("OppoAccountManager", "getAccountInfoFromSp() called acAccountInfo is " + acAccountInfo);
        return acAccountInfo;
    }

    public final synchronized void k1(long j, boolean z) {
        if (j == this.b && !this.c) {
            hnh.l().z("flag_token_exist", z ? 2 : 4);
            if (!z && c0f.b(d0())) {
                c0();
            }
        }
    }

    @Override // com.heytap.health.account.IAccount
    public void l(Activity activity, IAccount.HealthBrand healthBrand) {
        if (isLogin()) {
            M0();
        } else {
            a0(healthBrand);
        }
    }

    public final synchronized String l0(long j) {
        if (j == this.b && v0()) {
            if (x0(this.a)) {
                return this.a;
            }
            String strV0 = V0();
            if (TextUtils.isEmpty(strV0)) {
                strV0 = this.a;
            }
            return strV0;
        }
        return "";
    }

    public final boolean l1(String str) {
        try {
            str = u1q.c(str);
        } catch (IOException e2) {
            f2b.g("OppoAccountManager", e2.getMessage());
        }
        int iP = hnh.m(LaunchConstant.OOBE_NAME).p(LaunchConstant.USER_INFO_GUIDE_FLAG + str, 0);
        return (iP & 1) == 1 && (iP & 2) == 2;
    }

    @Override // com.heytap.health.account.IAccount
    public MutableLiveData<AccountUserInfo> m() {
        if (isLogin()) {
            ThreadUtils.doInBackground("getSignInAcc", new Runnable() { // from class: com.oplus.aiunit.vision.zod
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.B0();
                }
            });
        } else {
            AccountUserInfo accountUserInfo = new AccountUserInfo();
            accountUserInfo.accountName = v();
            accountUserInfo.avatarUrl = u();
            accountUserInfo.ssoid = getSsoid();
            accountUserInfo.userName = i();
            this.k.postValue(accountUserInfo);
        }
        return this.k;
    }

    public final fo9 m0() {
        s0();
        return AcAccountManager.getClient(w);
    }

    public final void m1(UserInfo userInfo, int i, boolean z) {
        if (userInfo == null) {
            f2b.c("OppoAccountManager", "writeUserInfoToDBPlateform---error, user info is null");
            return;
        }
        f2b.c("OppoAccountManager", "writeUserInfoToDBPlateform---userInfo = " + userInfo.toString());
        AccountInfo accountInfo = new AccountInfo();
        accountInfo.setSsoid(userInfo.getSsoid());
        accountInfo.setLogin(true);
        userInfo.setInsertDataType(1);
        SportHealthDataAPI.getInstance().login(accountInfo).subscribe(new c());
        SportHealthDataAPI.getInstance().setUserInfo(userInfo).subscribe(new d(i, z));
        dxg.e();
        hnh.l().D("flag_login", true);
    }

    @Override // com.heytap.health.account.IAccount
    public String n() {
        return this.i.getSsoid();
    }

    @Override // com.heytap.health.account.IAccount
    public void o(Activity activity) {
        if (v0()) {
            f2b.c("OppoAccountManager", "silentUpdateUserInfo() called");
            if (!isLogin()) {
                this.i.A(false);
            } else {
                Y0();
                c1(activity, false, false);
            }
        }
    }

    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public final String D0(long j) {
        if (j != p0()) {
            return "";
        }
        String strG0 = g0(m0());
        synchronized (this) {
            try {
                if (j == this.b && v0()) {
                    j1(strG0);
                    return this.a;
                }
                return "";
            } finally {
            }
        }
    }

    @Override // com.oplus.accountsdk.base.account.ILogoutCallback
    public void onLogout() {
        f2b.c("OppoAccountManager", "onLogout() called");
        q0();
        if (c0f.b(d0())) {
            this.i.A(false);
        }
    }

    @Override // com.heytap.health.account.IAccount
    public void p() {
        q0();
    }

    public final synchronized long p0() {
        return this.c ? -1L : this.b;
    }

    @Override // com.heytap.health.account.IAccount
    public void q(final IAccount.b bVar) {
        if (bVar == null) {
            f2b.v("OppoAccountManager", "getSsoidAsync() callback is null");
        } else if (ThreadUtils.isMainThread()) {
            ThreadUtils.doInBackground("getSsoidAsyn", new Runnable() { // from class: com.oplus.aiunit.vision.mod
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.C0(bVar);
                }
            });
        } else {
            bVar.onSuccess(getSsoid());
        }
    }

    public final void q0() {
        if (c0f.b(d0())) {
            i1();
            N0(this.d);
            hnh.l().B("user_real_ssoid", "");
            hnh.l().B("key_account_country", "");
            if ("CN".equalsIgnoreCase(hnh.l().t("statement_region_key"))) {
                hnh.l().B("statement_region_key", "");
            }
            hnh.l().z("flag_token_exist", 1);
        } else {
            c0();
        }
        this.d = this.i.getSsoid();
        this.m = false;
        this.f = "";
        this.e = "";
        this.g = "";
        Iterator<xs9> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().onLogout();
        }
    }

    @Override // com.heytap.health.account.IAccount
    public void r() {
        if (isLogin()) {
            f2b.c("OppoAccountManager", "refreshUCName() called");
            ThreadUtils.doInBackground("refreshName", new Runnable() { // from class: com.oplus.aiunit.vision.iod
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.G0();
                }
            });
        }
    }

    public final void r0() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (ml0.n()) {
            AcLogUtil.switchDebug(true);
        } else {
            lm.g(d0());
            lm.j(AccountLogLevel.LEVEL_NONE);
            for (Field field : lm.class.getDeclaredFields()) {
                Class<?> type = field.getType();
                if ("java.lang.Boolean".equals(type.getCanonicalName()) || TypedValues.Custom.S_BOOLEAN.equals(type.getCanonicalName())) {
                    field.setAccessible(true);
                    try {
                        field.set(null, Boolean.FALSE);
                    } catch (IllegalAccessException e2) {
                        f2b.g("OppoAccountManager", e2.getMessage());
                    }
                }
            }
        }
        AcLogUtil.setLogImpl(new b());
    }

    @Override // com.heytap.health.account.IAccount
    public void s() {
        if (!zoh.INSTANCE.b(jf8.a()) && v0()) {
            d1(true, false);
        }
    }

    public final synchronized void s0() {
        try {
            boolean zV0 = v0();
            String strF = f();
            String strU = hnh.l().u("SP_KEY_BRAND", "oppo");
            boolean z = false;
            f2b.c("OppoAccountManager", "OppoAccountManager | isPrivacyPolicyAgree is " + zV0 + ", mInited is " + this.m + ", isOverseaOp is " + (!"oppo".equalsIgnoreCase(strU)) + ", test is " + s + ", country is " + strF);
            if (zV0 && !this.m) {
                if (TextUtils.isEmpty(strF)) {
                    return;
                }
                boolean zB = c0f.b(d0());
                if (zB && ml0.n()) {
                    z = true;
                }
                AcOpenAccountConfig.Brand brand = "oppo".equalsIgnoreCase(strU) ? AcOpenAccountConfig.Brand.BRAND_OPPO : AcOpenAccountConfig.Brand.BRAND_ONEPLUS;
                f2b.c("OppoAccountManager", "initAccountSDK | country is " + strF + ", brand is " + strU + ", acBrand = " + brand + ", openWebDebug " + z + ", host " + zB);
                if ("CN".equalsIgnoreCase(strF)) {
                    strF = "SG";
                }
                AcAccountManager.init(d0(), new AcOpenAccountConfig.Builder().setAppI(w).setAppK(x).setBrand(brand).setCountry(strF).setHost(Boolean.valueOf(zB)).create());
                this.n = System.currentTimeMillis();
                this.m = true;
                AcAccountManager.unregisterLogoutCallback(this);
                AcAccountManager.registerLogoutCallback(this);
            }
        } finally {
        }
    }

    @Override // com.heytap.health.account.IAccount
    public synchronized void t(xs9 xs9Var) {
        f2b.c("OppoAccountManager", "removeLoginListener() called with: listener = [" + xs9Var + "]");
        this.l.remove(xs9Var);
        this.i.t(xs9Var);
    }

    public final boolean t0() {
        long jP0 = p0();
        fo9 fo9VarM0 = m0();
        if (fo9VarM0 == null) {
            return false;
        }
        int iP = hnh.l().p("flag_token_exist", 1);
        if ((iP & 4) == 4) {
            X0(jP0);
            return false;
        }
        if ((iP & 2) == 2) {
            X0(jP0);
            return true;
        }
        boolean zIsLogin = fo9VarM0.isLogin();
        k1(jP0, zIsLogin);
        return zIsLogin;
    }

    @Override // com.heytap.health.account.IAccount
    public String u() {
        f2b.c("OppoAccountManager", "getAvatar() called");
        return this.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean u0(long j) {
        boolean z;
        if (j != this.b || !this.c) {
            z = false;
        } else if (v0()) {
            z = true;
        }
        return z;
    }

    @Override // com.heytap.health.account.IAccount
    public String v() {
        f2b.c("OppoAccountManager", "getAccountName() called");
        return this.f;
    }

    public boolean v0() {
        return hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false);
    }

    @Override // com.heytap.health.account.IAccount
    public synchronized void w(xs9 xs9Var) {
        f2b.c("OppoAccountManager", "addLoginListener() called with: listener = [" + xs9Var + "]");
        if (this.l.contains(xs9Var)) {
            return;
        }
        this.l.add(xs9Var);
        this.i.w(xs9Var);
    }

    public final boolean w0(String str) {
        boolean z = (str == null || "0".equals(str)) ? false : true;
        f2b.c("OppoAccountManager", "isValidHweight | valid=" + z + " hweight=" + str);
        return z;
    }

    @Override // com.heytap.health.account.IAccount
    public IAccount.HealthBrand x() {
        return !isLogin() ? IAccount.HealthBrand.NONE : "oneplus".equalsIgnoreCase(hnh.l().u("SP_KEY_BRAND", "oppo")) ? IAccount.HealthBrand.ONEPLUS : IAccount.HealthBrand.OPPO;
    }

    @Override // com.heytap.health.account.IAccount
    public String y() {
        if (!v0() || !isLogin()) {
            return "";
        }
        String strT = hnh.l().t("user_real_ssoid");
        if (TextUtils.isEmpty(strT)) {
            strT = getSsoid();
        }
        f2b.c("OppoAccountManager", "realAccountSsoid " + strT);
        return strT;
    }

    public final /* synthetic */ void y0() {
        d1(true, true);
    }

    @Override // com.heytap.health.account.IAccount
    public void z(Activity activity, String str, IAccount.a<nm> aVar, boolean z) {
        this.j.c(activity, m0(), w, x, str, aVar, false, z);
    }

    public final /* synthetic */ void z0(fo9 fo9Var, long j) {
        AcApiResponse<AcAccountToken> accountToken = fo9Var.getAccountToken();
        f2b.c("OppoAccountManager", "login getAccountToken=" + accountToken);
        if (!accountToken.isSuccess()) {
            f2b.v("OppoAccountManager", "get acAccountToken fail. code=" + accountToken.getCode());
            P0("get acAccountToken fail");
            return;
        }
        if ("HEYTAP".equalsIgnoreCase(accountToken.getData().getAccountType())) {
            U0("oppo");
        } else {
            U0("oneplus");
        }
        AcApiResponse<AcAccountInfo> accountInfo = fo9Var.getAccountInfo();
        if (!accountInfo.isSuccess()) {
            f2b.v("OppoAccountManager", "get acAccountInfo fail. code=" + accountInfo.getCode());
            P0("get acAccountInfo fail");
            return;
        }
        AcAccountInfo data = accountInfo.getData();
        hnh.l().B("key_account_country", data.getCountry());
        String ssoid = data.getSsoid();
        String str = Objects.equals(f(), "RU") ? "000000000" : ssoid;
        hnh.l().B("user_ssoid", str);
        hnh.l().B("user_real_ssoid", ssoid);
        this.d = str;
        b0(fo9Var, j);
        f1();
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.lod
            @Override // java.lang.Runnable
            public final void run() {
                this.i.y0();
            }
        }, 200L);
        f2b.q(d0());
        hnh.l().D("flag_login", true);
        f2b.c("OppoAccountManager", "login call() ssoid = " + str);
        if (zoh.INSTANCE.b(jf8.a())) {
            f2b.o("OppoAccountManager", "getSsoid(), oplus feature");
            hnh.l().B("user_ssoid", this.i.getSsoid());
        }
    }
}
