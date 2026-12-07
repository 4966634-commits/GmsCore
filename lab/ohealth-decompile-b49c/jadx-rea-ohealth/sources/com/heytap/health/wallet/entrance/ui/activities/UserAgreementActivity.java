package com.heytap.health.wallet.entrance.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ScrollView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.wallet.NfcBaseActivity;
import com.heytap.health.wallet.bean.PrivacyBean;
import com.oplus.aiunit.vision.cso;
import com.oplus.aiunit.vision.jin;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.y1b;
import com.oplus.aiunit.vision.yb1;
import com.oppo.lib.common.R;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class UserAgreementActivity extends NfcBaseActivity {
    public ScrollView j;
    public WebView k;
    public String l;

    public class a extends yb1<PrivacyBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            y1b.b("UserAgreementActivity", "getUserAgreement onFailure()" + str);
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.l5o
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.g();
                }
            });
        }

        public final /* synthetic */ void g() {
            UserAgreementActivity.this.ua();
        }

        public final /* synthetic */ void h(String str) {
            UserAgreementActivity.this.ta(str);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(PrivacyBean privacyBean) {
            y1b.b("UserAgreementActivity", "getUserAgreement onSuccess()");
            final String content = privacyBean.getContent();
            y1b.b("UserAgreementActivity", "getUserAgreement onSuccess(), content: " + content);
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.m5o
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.h(content);
                }
            });
        }
    }

    private void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("");
        initToolbar(this, this.mToolbar, true);
    }

    private void initView() {
        this.j = (ScrollView) findViewById(R.id.sv_user_agreement);
    }

    public static void wa(String str, Context context) {
        Intent intent = new Intent(context, (Class<?>) UserAgreementActivity.class);
        intent.putExtra("app_code", str);
        context.startActivity(intent);
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity
    public int oa() {
        return R.layout.activity_user_agreement;
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_user_agreement);
        initToolbar();
        initView();
        this.k = (WebView) findViewById(R.id.tv_user_agreement);
        try {
            this.l = getIntent().getStringExtra("app_code");
        } catch (Exception e) {
            y1b.c("UserAgreementActivity", Thread.currentThread().getStackTrace()[1].getMethodName() + e.getMessage());
        }
        va();
    }

    public final void ta(String str) {
        if (str != null) {
            this.k.loadDataWithBaseURL(null, str, "text/html", "utf-8", null);
        } else {
            jin.f(this).n(this, R.string.common_network_fail);
            finish();
        }
    }

    public final void ua() {
        jin.f(this).n(this, R.string.common_network_fail);
        finish();
    }

    public final void va() {
        HashMap map = new HashMap();
        map.put("contentType", 0);
        map.put("langCode", "en-US-" + this.l);
        map.put("appPackName", "com.heytap.health.international.wallet");
        map.put("osType", 1);
        ((wdd) ((cso) k3h.c(cso.class)).a(map).D0(pz8.a()).h0(pz8.a()).P0(kfh.a(this))).subscribe(new a());
    }
}
