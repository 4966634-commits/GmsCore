package com.heytap.health.router;

import android.app.ActivityOptions;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.international.R;
import com.heytap.health.launch.LaunchActivity;
import com.heytap.health.main.MainActivity;
import com.heytap.health.sport.IWatchSportAutoJumpService;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.qmd;
import com.oplus.aiunit.vision.rca;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.x31;
import com.oplus.aiunit.vision.xs9;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* loaded from: classes11.dex */
public class RouterActivity extends BaseActivity implements xs9 {
    public AlertDialog i;
    public RelativeLayout j;
    public RelativeLayout k;
    public Button l;
    public final String m = ":settings:fragment_args_key";
    public final String n = "oplus_search_info_personal_profile";
    public final String o = "oplus_search_info_application_protection_settings";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            bm.a().k(RouterActivity.this);
            RouterActivity.this.j.setVisibility(0);
            RouterActivity.this.k.setVisibility(8);
        }
    }

    private void ua(Intent intent) {
        f2b.o("RouterActivity", "handleIntent: " + intent);
        IWatchSportAutoJumpService iWatchSportAutoJumpService = (IWatchSportAutoJumpService) u1.c().g(IWatchSportAutoJumpService.class);
        if (iWatchSportAutoJumpService != null) {
            iWatchSportAutoJumpService.H0(true);
        }
        boolean zHasExtra = intent.hasExtra(":settings:fragment_args_key");
        f2b.o("RouterActivity", "isOPlusSearchLaunch =  " + zHasExtra);
        if (zHasExtra) {
            String stringExtra = intent.getStringExtra(":settings:fragment_args_key");
            f2b.o("RouterActivity", "EXTRA_FRAGMENT_ARG_KEY =  " + stringExtra);
            if (!TextUtils.isEmpty(stringExtra)) {
                va(stringExtra);
                return;
            }
        }
        int iCa = Ca(intent);
        if (iCa == -1) {
            f2b.o("RouterActivity", "handleIntent---launchType: -1");
            finish();
            return;
        }
        f2b.o("RouterActivity", "handleIntent---launchType: " + iCa + "， visitFrom = " + Da(intent, iCa));
        x31.O.set(iCa);
        if (iCa == 0) {
            ya(intent);
        } else if (iCa == 7) {
            xa(intent);
        } else if (iCa != 12) {
            finish();
        } else {
            za(intent);
        }
        if (bt.j().b(LaunchActivity.class)) {
            f2b.g("RouterActivity", "finish routerActivity");
            finish();
        }
    }

    public final int Aa(Uri uri) {
        f2b.o("RouterActivity", "parseHealthapLaunchType---uri: " + uri);
        try {
            String queryParameter = uri.getQueryParameter("extra_launch_type");
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("extra_launch_push_type");
            }
            return Integer.parseInt(queryParameter);
        } catch (Exception e) {
            f2b.o("RouterActivity", "handleIntent--- parseHealthapLaunchType Exception: " + e.getMessage());
            return -1;
        }
    }

    public final int Ba(Uri uri) {
        f2b.o("RouterActivity", "parseHeytapLaunchType---uri: " + uri);
        try {
            String queryParameter = uri.getQueryParameter("extra_launch_type");
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("extra_launch_push_type");
            }
            return Integer.parseInt(queryParameter);
        } catch (Exception e) {
            f2b.g("RouterActivity", "handleIntent---Exception: " + e.getMessage());
            return -1;
        }
    }

    public final int Ca(Intent intent) {
        try {
            Uri data = intent.getData();
            f2b.o("RouterActivity", "parseLaunchTypeByIntent data " + data);
            if (data != null) {
                String scheme = data.getScheme();
                if ("heytap".equalsIgnoreCase(scheme)) {
                    return Ba(data);
                }
                if ("healthap".equalsIgnoreCase(scheme)) {
                    return Aa(data);
                }
            } else {
                boolean zHasExtra = intent.hasExtra("extra_launch_type");
                boolean zHasExtra2 = intent.hasExtra("extra_launch_push_type");
                boolean zHasExtra3 = intent.hasExtra("action_launch_type");
                f2b.c("RouterActivity", "actionType = " + intent.getStringExtra("action_launch_type") + ",schemeUri = " + intent.getStringExtra("extra_scheme_uri"));
                if (zHasExtra) {
                    return intent.getIntExtra("extra_launch_type", -1);
                }
                if (zHasExtra2) {
                    String stringExtra = intent.getStringExtra("extra_launch_push_type");
                    if (!TextUtils.isEmpty(stringExtra)) {
                        return Integer.parseInt(stringExtra);
                    }
                } else if (zHasExtra3 && intent.getStringExtra("action_launch_type").equals("SeedlingCard")) {
                    return 12;
                }
            }
        } catch (Exception e) {
            f2b.g("RouterActivity", "handleIntent---Exception: " + e.getMessage());
        }
        return -1;
    }

    public final int Da(Intent intent, int i) {
        try {
            Uri data = intent.getData();
            if (data != null) {
                String queryParameter = data.getQueryParameter("visit_from");
                if (!TextUtils.isEmpty(queryParameter)) {
                    return Integer.parseInt(queryParameter);
                }
            } else if (intent.hasExtra("visit_from")) {
                String stringExtra = intent.getStringExtra("visit_from");
                return TextUtils.isEmpty(stringExtra) ? intent.getIntExtra("visit_from", i) : Integer.parseInt(stringExtra);
            }
        } catch (Exception e) {
            f2b.o("RouterActivity", "parseVisitFromByIntent---Exception: " + e.getMessage());
        }
        return i;
    }

    public final boolean Ea() {
        f2b.o("RouterActivity", "shouldLaunchImmediately");
        if (wa()) {
            return true;
        }
        f2b.o("RouterActivity", "shouldLaunchImmediately: is not agree protocol");
        return false;
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void G1(String str) {
        f2b.c("RouterActivity", "onLoginFailed,msg=" + str);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void M5() {
        f2b.c("RouterActivity", "onLoginCancel");
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Q6() {
        f2b.c("RouterActivity", "onLoginSuccess");
        throw null;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.oplus.aiunit.vision.v31
    public boolean isNavigationBarColorTransparent() {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 100) {
            if (i2 == -1) {
                throw null;
            }
            finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.app_activity_router);
        this.j = (RelativeLayout) findViewById(R.id.router_default);
        this.k = (RelativeLayout) findViewById(R.id.router_login);
        Button button = (Button) findViewById(R.id.go_on_button);
        this.l = button;
        button.setOnClickListener(new a());
        f2b.c("RouterActivity", "onCreate");
        ua(getIntent());
        bm.a().w(this);
        dxg.f("610106");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AlertDialog alertDialog = this.i;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        bm.a().t(this);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void onLogout() {
        f2b.c("RouterActivity", "onLogout");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        throw null;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    public final void qa(Uri uri, Intent intent) {
        if (Ea()) {
            ra(uri, intent);
        } else {
            sa(7);
        }
    }

    public final void ra(Uri uri, Intent intent) {
        f2b.c("RouterActivity", "doScheme: " + uri);
        try {
            uri = Uri.parse(URLDecoder.decode(uri.toString(), "utf-8"));
        } catch (UnsupportedEncodingException e) {
            f2b.o("RouterActivity", "do scheme parseUri error:" + e.getMessage());
        }
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("enter", true);
        if (bt.j().b(MainActivity.class) || !booleanQueryParameter) {
            f2b.o("RouterActivity", "doScheme jump with MainActivity");
        } else {
            Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setLaunchDisplayId(0);
            startActivity(intent2, activityOptionsMakeBasic.toBundle());
        }
        qmd.c().b(uri, null, intent);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z6h
            @Override // java.lang.Runnable
            public final void run() {
                this.i.finish();
            }
        }, 300L);
    }

    public final void sa(int i) {
        Intent intent = new Intent(this, (Class<?>) LaunchActivity.class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        intent.setData(getIntent().getData());
        intent.putExtra("launchType", i);
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchDisplayId(0);
        startActivity(intent, activityOptionsMakeBasic.toBundle());
    }

    public final void ta(String str) {
        String str2 = rca.a(this, "com.oplus.linker", "is_support_touch_share") ? "com.oplus.linker" : "com.heytap.accessory";
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setPackage(str2);
            intent.addFlags(268435456);
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
                return;
            }
            f2b.g("RouterActivity", "gotoPantaConnect: no activity for " + str);
        } catch (Exception e) {
            f2b.g("RouterActivity", "gotoPantaConnect failed: " + e.getMessage());
        } finally {
            finish();
        }
    }

    public final void va(String str) {
        str.getClass();
        if (str.equals("oplus_search_info_personal_profile")) {
            u1.c().a("/settings/me/HeightWeightActivity").navigation();
        } else if (str.equals("oplus_search_info_application_protection_settings")) {
            u1.c().a("/settings/SportPermissionActivity").navigation();
        } else {
            f2b.o("RouterActivity", "unknown oplus search launch");
        }
    }

    public final boolean wa() {
        return hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false);
    }

    public final void xa(Intent intent) {
        Uri data = intent.getData();
        f2b.o("RouterActivity", "launchDeepLink " + data);
        if (data == null) {
            finish();
            return;
        }
        try {
            data = Uri.parse(URLDecoder.decode(data.toString(), "utf-8"));
        } catch (UnsupportedEncodingException e) {
            f2b.o("RouterActivity", "do scheme parseUri error:" + e.getMessage());
        }
        qa(data, intent);
    }

    public final void ya(Intent intent) {
        try {
            f2b.o("RouterActivity", "launchFastPair " + intent.getExtras());
            if (TextUtils.isEmpty(intent.getStringExtra("hash_key"))) {
                return;
            }
            if (Ea()) {
                u1.c().a("/device_pair/CaptureActivity").navigation();
            } else {
                sa(0);
            }
        } catch (NumberFormatException e) {
            f2b.g("RouterActivity", "launchFastPair e:" + e.getMessage());
            finish();
        }
    }

    public final void za(Intent intent) {
        String stringExtra;
        try {
            stringExtra = intent.getStringExtra("extra_scheme_uri");
        } catch (Exception e) {
            f2b.g("RouterActivity", "Error is " + e.getMessage());
            stringExtra = null;
        }
        if (TextUtils.isEmpty(stringExtra)) {
            f2b.g("RouterActivity", "schemeUri is null, return!");
            finish();
            return;
        }
        f2b.c("RouterActivity", "schemeUri " + stringExtra);
        if (stringExtra.contains("pantaconnect://share/touch")) {
            ta(stringExtra);
            return;
        }
        Uri uri = Uri.parse(stringExtra);
        if (Ea()) {
            qmd.c().a(uri, null);
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) LaunchActivity.class);
        intent2.setData(uri);
        intent2.putExtra("launchType", 12);
        finish();
        startActivity(intent2);
    }
}
