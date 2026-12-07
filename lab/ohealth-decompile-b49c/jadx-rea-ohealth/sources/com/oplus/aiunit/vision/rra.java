package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.health.launch.LaunchActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class rra {
    public static final String[] i = {"android.permission.READ_PHONE_STATE"};
    public int a = hnh.m(LaunchConstant.OOBE_NAME).p(LaunchConstant.LAST_VERSION_CODE, 0);
    public boolean b = hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_FIRST_LAUNCH, true);
    public boolean c = hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_HAVE_INTERNET, false);
    public boolean d;
    public LaunchActivity e;
    public boolean f;
    public boolean g;
    public boolean h;

    public rra(LaunchActivity launchActivity) {
        this.h = false;
        WeakReference weakReference = new WeakReference(launchActivity);
        if (weakReference.get() != null) {
            this.e = (LaunchActivity) weakReference.get();
        }
        this.f = wrc.f(launchActivity.getApplicationContext());
        boolean zB = PermissionsUtil.b(launchActivity, i);
        boolean zH = hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false);
        this.g = hnh.m(LaunchConstant.OOBE_NAME).p(LaunchConstant.PROTOCOL_VERSION, 0) < 5;
        f2b.o("LaunchOptions", "LaunchOptions | isPermissionGrant=" + zB + " isProtocolGrant=" + zH);
        this.d = zH;
        Intent intent = launchActivity.getIntent();
        if (intent != null) {
            this.h = intent.getIntExtra("launchType", -1) != -1;
        }
    }

    public void a(rra rraVar) {
        Intent intentB = j63.b(this.e);
        f2b.c("LaunchOptions", "goToUserAgreement hashLaunchType:" + this.h);
        if (rraVar.h) {
            intentB.putExtra("HAS_DEEPLINK", true);
            Bundle extras = this.e.getIntent().getExtras();
            if (extras != null) {
                intentB.putExtras(extras);
            }
            intentB.setData(this.e.getIntent().getData());
        }
        this.e.startActivity(intentB);
        this.e.finish();
    }

    public void b() {
        this.c = hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_HAVE_INTERNET, false);
    }
}
