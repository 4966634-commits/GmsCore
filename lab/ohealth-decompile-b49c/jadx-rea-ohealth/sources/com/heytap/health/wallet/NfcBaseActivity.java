package com.heytap.health.wallet;

import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AlertDialog;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.oplus.aiunit.vision.ed0;
import com.oplus.anim.EffectiveAnimationView;
import com.oppo.lib.common.R;
import com.support.dialog.R$style;

/* loaded from: classes10.dex */
public abstract class NfcBaseActivity extends BaseActivity {
    public AlertDialog i;

    public class a implements ViewTreeObserver.OnWindowAttachListener {
        public final /* synthetic */ EffectiveAnimationView a;

        public a(EffectiveAnimationView effectiveAnimationView) {
            this.a = effectiveAnimationView;
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public void onWindowAttached() {
            this.a.u();
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public void onWindowDetached() {
            this.a.t();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public void l() {
        qa(R.string.loading_view_access_string);
    }

    public abstract int oa();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (oa() != 0) {
            setContentView(oa());
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    public void pa() {
        AlertDialog alertDialog = this.i;
        if (alertDialog == null || !alertDialog.isShowing() || isFinishing()) {
            return;
        }
        this.i.dismiss();
        this.i = null;
    }

    public void qa(int i) {
        if (isFinishing()) {
            return;
        }
        if (this.i == null) {
            this.i = new HealthAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).setTitle(i).f0(17).setCancelable(false).show();
        }
        AlertDialog alertDialog = this.i;
        if (alertDialog != null) {
            ed0.a(alertDialog);
        }
        View decorView = this.i.getWindow().getDecorView();
        if (decorView != null) {
            decorView.getViewTreeObserver().addOnWindowAttachListener(new a((EffectiveAnimationView) decorView.findViewById(com.support.dialog.R$id.progress)));
        }
    }
}
