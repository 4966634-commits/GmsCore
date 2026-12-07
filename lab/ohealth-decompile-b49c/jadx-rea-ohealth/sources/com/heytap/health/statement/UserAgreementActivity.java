package com.heytap.health.statement;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.coui.appcompat.progressbar.COUICircleProgressBar;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.international.R;
import com.heytap.health.router.RouterActivity;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.e7o;
import com.oplus.aiunit.vision.ev9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jrg;
import com.oplus.aiunit.vision.k98;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nrc;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.r2f;
import com.oplus.aiunit.vision.t5o;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xs9;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes11.dex */
public class UserAgreementActivity extends BaseActivity implements xs9, ev9 {
    public static final String o = "UserAgreementActivity";
    public COUICircleProgressBar i;
    public boolean j;
    public r2f k;
    public nrc l;
    public String m;
    public int n;

    private void init() {
        Intent intent = getIntent();
        if (intent != null) {
            this.j = intent.getBooleanExtra("extra_need_login", true);
            this.n = intent.getIntExtra("back_type", 0);
            this.m = intent.getStringExtra("country_code");
            f2b.c(o, "init mCountryCode=" + this.m + ", uri " + intent.getData());
        }
    }

    private void xa() {
        f2b.c(o, "dismissDialog");
        this.l.d();
        this.k.i();
    }

    private void za() throws PackageManager.NameNotFoundException {
        dxg.b();
        dxg.f("90100");
    }

    public final /* synthetic */ void Aa() {
        COUICircleProgressBar cOUICircleProgressBar = this.i;
        if (cOUICircleProgressBar != null) {
            cOUICircleProgressBar.setVisibility(8);
        }
    }

    @Override // com.oplus.aiunit.vision.ev9
    public String B2() {
        return this.m;
    }

    public final /* synthetic */ Boolean Ba(CommonBackBean commonBackBean, CommonBackBean commonBackBean2, CommonBackBean commonBackBean3, CommonBackBean commonBackBean4, CommonBackBean commonBackBean5, CommonBackBean commonBackBean6) throws Throwable {
        return Boolean.valueOf(ua(commonBackBean) || ua(commonBackBean2) || ua(commonBackBean3) || ua(commonBackBean4) || ua(commonBackBean5) || ua(commonBackBean6));
    }

    public final /* synthetic */ void Ca(Boolean bool) throws Throwable {
        f2b.c(o, "hasData | hasData is " + bool);
        bt.j().i();
        bm.a().g(this);
    }

    public final /* synthetic */ void Da() {
        if (this.n == 1) {
            finish();
        } else {
            bt.j().i();
        }
    }

    public final /* synthetic */ void Ea(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ya();
    }

    public final void Fa() {
        String strF = bm.a().f();
        f2b.c(o, "UserAgreementActivity onLoginSuccess country is " + strF);
        if ("CN".equalsIgnoreCase(strF)) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.g5o
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.Ga();
                }
            });
        } else {
            Ha();
        }
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void G1(String str) throws NumberFormatException {
        String str2 = o;
        f2b.c(str2, "onLoginFailed");
        if (!str.contains(":")) {
            f2b.o(str2, "onLogin fail,go to confirm login");
            u1.c().a("/app/ConfirmLoginActivity").navigation();
            finish();
            return;
        }
        String str3 = str.split(":")[0];
        if (str3 != null) {
            try {
                int i = Integer.parseInt(str3);
                if (i == 10102 || i == 22300) {
                    f2b.o(str2, "http time zone error");
                } else {
                    f2b.o(str2, "http common error,go to confirm login");
                    u1.c().a("/app/ConfirmLoginActivity").navigation();
                    finish();
                }
            } catch (NumberFormatException unused) {
                f2b.g(o, "onLogin fail, number format exception");
            }
        }
    }

    public final void Ga() {
        jrg.a(this, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.i5o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Ea(dialogInterface, i);
            }
        });
    }

    public final void Ha() {
        bm.a().t(this);
        e7o.h(this);
        Ia();
        hnh.l().D("has_launched", true);
        finish();
    }

    public final void Ia() {
        Intent intent = getIntent();
        if (intent != null) {
            boolean booleanExtra = intent.getBooleanExtra("HAS_DEEPLINK", false);
            f2b.c(o, "startRouterIfNeed hasDeeplink " + booleanExtra + ", uri " + intent.getData());
            if (booleanExtra) {
                Intent intent2 = new Intent(this, (Class<?>) RouterActivity.class);
                intent2.setData(intent.getData());
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    intent2.putExtras(extras);
                }
                startActivity(intent2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void M5() {
        f2b.c(o, "onLoginCancel");
        bt.j().i();
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Q6() {
        Fa();
    }

    @Override // com.oplus.aiunit.vision.ev9
    public void V3() {
        if (this.k.k() != null) {
            this.k.k().show();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        f2b.o(o, "onBackPress");
        xa();
        finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws PackageManager.NameNotFoundException {
        super.onCreate(bundle);
        init();
        setContentView(R.layout.app_activity_user_agreement);
        this.i = (COUICircleProgressBar) findViewById(R.id.ua_loading_view);
        if (this.j) {
            f2b.o(o, "onCreate need login");
            bm.a().w(this);
        }
        this.k = new r2f(this);
        this.l = new nrc(this);
        boolean zH = hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false);
        boolean z = hnh.m(LaunchConstant.OOBE_NAME).p(LaunchConstant.PROTOCOL_VERSION, 0) < 5;
        if (!zH || z) {
            f2b.o(o, "create or show health protocol statement");
            this.k.q(this, getString(R.string.app_back), new Runnable() { // from class: com.oplus.aiunit.vision.f5o
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.Da();
                }
            });
        } else {
            f2b.o(o, "agree protocol, check permission");
            va();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        xa();
        bm.a().t(this);
        this.k.h();
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void onLogout() {
        bt.j().i();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onRequestPermissionsResult(i, strArr, iArr);
        f2b.o(o, "onRequestPermissionsResult");
        PermissionsUtil.e(i, strArr, iArr, this);
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        boolean zIsLogin = bm.a().isLogin();
        f2b.o(o, "onRestart() isLogin=" + zIsLogin);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        COUICircleProgressBar cOUICircleProgressBar = this.i;
        if (cOUICircleProgressBar != null) {
            cOUICircleProgressBar.setVisibility(0);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        COUICircleProgressBar cOUICircleProgressBar = this.i;
        if (cOUICircleProgressBar != null) {
            cOUICircleProgressBar.setVisibility(0);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        COUICircleProgressBar cOUICircleProgressBar = this.i;
        if (cOUICircleProgressBar != null) {
            cOUICircleProgressBar.setVisibility(8);
        }
    }

    public final boolean ua(CommonBackBean commonBackBean) {
        f2b.c(o, "checkCommonData() called with: commonBackBean = [" + commonBackBean + "]");
        if (commonBackBean.getErrorCode() != 0) {
            return true;
        }
        return commonBackBean.getObj() != null && ((List) commonBackBean.getObj()).size() > 0;
    }

    public final void va() throws PackageManager.NameNotFoundException {
        if (isFinishing()) {
            return;
        }
        za();
        COUICircleProgressBar cOUICircleProgressBar = this.i;
        if (cOUICircleProgressBar != null) {
            cOUICircleProgressBar.setVisibility(0);
        }
        if (!this.j) {
            f2b.o(o, "need login is false");
            setResult(-1);
            finish();
            return;
        }
        boolean zIsLogin = bm.a().isLogin();
        String str = o;
        f2b.o(str, "checkNeedLogin | is login=" + zIsLogin);
        if (zIsLogin) {
            f2b.o(str, "account is login");
            Fa();
        } else {
            Ha();
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.h5o
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.Aa();
                }
            }, 50L);
        }
    }

    public final DataReadOption wa(int i) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSortOrder(1);
        dataReadOption.setCount(1);
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setDataTable(i);
        return dataReadOption;
    }

    @Override // com.oplus.aiunit.vision.ev9
    public void x9() throws PackageManager.NameNotFoundException {
        f2b.c(o, "onProtocolAgreed");
        va();
        t5o.g();
    }

    @SuppressLint({"CheckResult", "AutoDispose"})
    public final void ya() {
        ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(wa(1002));
        ocd<CommonBackBean> sportHealthData2 = SportHealthDataAPI.getInstance().readSportHealthData(wa(1005));
        ocd.a1(sportHealthData, SportHealthDataAPI.getInstance().readSportHealthData(wa(1018)), SportHealthDataAPI.getInstance().readSportHealthData(wa(1009)), SportHealthDataAPI.getInstance().readSportHealthData(wa(1011)), SportHealthDataAPI.getInstance().readSportHealthData(wa(1015)), sportHealthData2, new k98() { // from class: com.oplus.aiunit.vision.j5o
            @Override // com.oplus.aiunit.vision.k98
            public final Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return this.a.Ba((CommonBackBean) obj, (CommonBackBean) obj2, (CommonBackBean) obj3, (CommonBackBean) obj4, (CommonBackBean) obj5, (CommonBackBean) obj6);
            }
        }).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.k5o
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Ca((Boolean) obj);
            }
        });
    }
}
