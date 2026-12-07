package com.heytap.health.base;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.api.TryConnectAutoService;
import com.heytap.health.devicepair.ui.wearospair.PairGuideActivity;
import com.heytap.health.oobe.widget.LinearGradientDrawable;
import com.heytap.health.watchpair.clause.ClauseActivity;
import com.heytap.health.watchpair.setup.OobeStepTracker;
import com.heytap.health.watchpair.view.WatchView;
import com.heytap.health.watchpair.watchconnect.pair.common.datacommon.HandSettingActivity;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hjd;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nxn;
import com.oplus.aiunit.vision.qx9;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wjd;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.xkd;
import com.oplus.aiunit.vision.yim;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public abstract class BaseOobeActivity extends BaseActivity implements wjd {
    public qx9 i;
    public boolean j;
    public String k;
    public String l;
    public AlertDialog m;

    @NotNull
    private String sa() {
        return "BaseOobeActivity";
    }

    public void Aa() {
        getWindow().getDecorView().setForceDarkAllowed(false);
        getWindow().setNavigationBarContrastEnforced(false);
    }

    public void Ba() {
        try {
            getWindow().setBackgroundDrawable(new TransitionDrawable(new Drawable[]{new LinearGradientDrawable(), new ColorDrawable(ViewCompat.MEASURED_STATE_MASK)}));
        } catch (Exception e) {
            gp4.b("BaseOobeActivity", "setupGradientBackground error: " + e.getMessage());
        }
    }

    public void Ca() {
        gp4.b(getClass().getSimpleName(), "setupManagerError!!!! mac:" + d7b.a(this.k) + " model:" + this.l);
        if (this.m == null) {
            AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).setTitle(com.heytap.health.watchpair.R$string.oobe_pair_default).setPositiveButton(com.heytap.health.watchpair.R$string.oobe_setpass_ofwear_connect_again, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ac1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.wa(dialogInterface, i);
                }
            }).create();
            this.m = alertDialogCreate;
            alertDialogCreate.setCancelable(false);
            this.m.setCanceledOnTouchOutside(false);
        }
        if (this.m.isShowing()) {
            return;
        }
        this.m.show();
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (ua()) {
            overridePendingTransition(com.heytap.health.watchpair.R$anim.oobe_quit_fade_in_fast, com.heytap.health.watchpair.R$anim.oobe_quit_fade_out_fast);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity
    public void initToolbar(COUIToolbar cOUIToolbar, boolean z) {
        super.initToolbar(cOUIToolbar, this.j);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        setTheme(com.heytap.health.watchpair.R$style.oobe_ui_theme);
        if (ua()) {
            overridePendingTransition(com.heytap.health.watchpair.R$anim.oobe_enter_fade_in_fast, com.heytap.health.watchpair.R$anim.oobe_enter_fade_out_fast);
        }
        this.l = g5d.d(this);
        this.k = g5d.c(this);
        ((TryConnectAutoService) u1.c().a("/devicesetting/TryConnectAutoService").navigation()).r3();
        qa();
        super.onCreate(bundle);
        if (ua()) {
            hjd.c().a(this);
        }
        this.i = nxn.a(this);
        Aa();
        Ba();
        OobeStepTracker oobeStepTracker = OobeStepTracker.a;
        OobeStepTracker.b(this.l);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        gp4.a("BaseOobeActivity", "onDestroy");
        if (ua()) {
            hjd.c().d(this);
        }
        AlertDialog alertDialog = this.m;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        WatchView watchView = (WatchView) findViewById(com.heytap.health.watchpair.R$id.watchview);
        if (watchView != null) {
            watchView.K();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z = true;
        if (i == 4 && !this.j) {
            return true;
        }
        if (pa() && !super.onKeyDown(i, keyEvent)) {
            z = false;
        }
        if (z) {
            xa();
        }
        return z;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (ua()) {
            hjd.c().a(this);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        boolean z = !pa() || super.onOptionsItemSelected(menuItem);
        if (z) {
            xa();
        }
        return z;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        qa();
    }

    public boolean pa() {
        return true;
    }

    public final void qa() {
        int iYa = ya();
        gp4.a(sa(), "setCurrOobeStatue:" + iYa);
        if (iYa != -1) {
            g5d.k(getApplicationContext(), this.k, iYa);
        }
    }

    public void ra() {
        if (va()) {
            nxn.a(this).a(165, new Intent());
        } else {
            nxn.a(this).a(166, null);
        }
        finish();
        hjd.c().b();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        gp4.a(sa(), "currState:" + getLifecycle().getState() + " startActivity for:" + sa() + " to:" + intent.getComponent());
        super.startActivity(intent);
    }

    public void ta(String str, String str2) {
        this.k = str;
        this.l = str2;
    }

    public boolean ua() {
        return true;
    }

    public boolean va() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        gp4.a("BaseOobeActivity", "isSystemVersionSupported, currSystemVersion = " + xim.o() + ", supportSystemVersion = " + yim.b().c());
        return true;
    }

    public final /* synthetic */ void wa(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this, (Class<?>) PairGuideActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("device_address", this.k);
        intent.putExtra("device_model", this.l);
        if (lo4.managerApi.getBoundDeviceInfoByMac(this.k) != null) {
            intent.putExtra("device_skip_pair", true);
        }
        startActivity(intent);
        dialogInterface.dismiss();
    }

    public void xa() {
        xkd.I(this);
    }

    public int ya() {
        if (this instanceof ClauseActivity) {
            return 20;
        }
        return this instanceof HandSettingActivity ? 34 : -1;
    }

    public void za(boolean z) {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("key_oobe_can_back")) {
            z = intent.getBooleanExtra("key_oobe_can_back", z);
        }
        this.j = z;
    }
}
