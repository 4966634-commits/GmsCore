package com.heytap.health.launch;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.international.R;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.e7o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jrg;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.of7;
import com.oplus.aiunit.vision.pf1;
import com.oplus.aiunit.vision.pra;
import com.oplus.aiunit.vision.tn9;
import com.oplus.aiunit.vision.tra;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xs9;

@Route(path = "/app/LaunchActivity")
/* loaded from: classes10.dex */
public class LaunchActivity extends BaseActivity implements pf1, xs9 {
    public static final String j = "LaunchActivity";
    public pra i;

    /* JADX INFO: Access modifiers changed from: private */
    public void xa() {
        jrg.a(this, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.mra
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.va(dialogInterface, i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void G1(String str) {
        f2b.o(j, "onLoginFailed msg=" + str);
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.lra
            @Override // java.lang.Runnable
            public final void run() {
                this.i.ta();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void M5() {
        f2b.o(j, "onLoginCancel");
        bt.j().i();
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Q6() {
        String str = j;
        f2b.o(str, "onLoginSuccess()");
        bm.a().t(this);
        String strF = bm.a().f();
        f2b.c(str, "UserAgreementActivity onLoginSuccess country is " + strF);
        if ("CN".equalsIgnoreCase(strF)) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.jra
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.xa();
                }
            });
        } else {
            runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.kra
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.ua();
                }
            });
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity
    public void fitStatusBar(boolean z, boolean z2) {
        super.fitStatusBar(true, true);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.app_activity_launch);
        nl0.i();
        this.i = new tra(this);
        ya();
        of7.a.a(getIntent());
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
            return;
        }
        this.i.D();
        bm.a().w(this);
        SportHealthDataAPI.getInstance();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        bm.a().t(this);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void onLogout() {
        f2b.o(j, "onLogout");
        bt.j().i();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        tn9.g().f();
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        boolean zIsLogin = bm.a().isLogin();
        View viewFindViewById = findViewById(R.id.loading_view);
        boolean z = viewFindViewById != null && zIsLogin;
        f2b.o(j, "onRestart() isLogin=" + zIsLogin + " gotoNext=" + z);
        if (z) {
            viewFindViewById.setVisibility(0);
            this.i.F();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    public void setViewContent(View view) {
        setContentView(view);
    }

    public final /* synthetic */ void ta() {
        u1.c().a("/app/ConfirmLoginActivity").navigation();
        finish();
    }

    public final /* synthetic */ void ua() {
        boolean z = (isFinishing() || isDestroyed()) ? false : true;
        f2b.o(j, "onLoginSuccess |  gotoNext=" + z);
        if (z) {
            e7o.h(this);
        }
        hnh.l().D("has_launched", true);
        finish();
    }

    public final /* synthetic */ void va(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        bt.j().i();
        bm.a().g(this);
    }

    public final /* synthetic */ void wa() {
        this.i.F();
    }

    public void ya() {
        f2b.o(j, "showNormalView");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.oplus.aiunit.vision.ira
            @Override // java.lang.Runnable
            public final void run() {
                this.i.wa();
            }
        });
    }
}
