package com.heytap.health.settings.watch.findwatch;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.br7;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pq7;
import com.oplus.aiunit.vision.rq7;
import com.oplus.aiunit.vision.vh6;
import com.oplus.aiunit.vision.vq7;
import com.oplus.aiunit.vision.wq7;

/* loaded from: classes11.dex */
public class FindWatchActivity extends BaseActivity implements wq7 {
    public vq7 i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public ImageView n;
    public ImageView o;
    public COUIButton p;
    public ImageView q;
    public ImageView r;
    public ImageView s;
    public ImageView t;
    public DevicePageLayout u;
    public RelativeLayout v;
    public AlertDialog w;
    public TextView x;
    public AnimationSet[] y;
    public final float z = 1.0f;
    public final float A = 0.0f;
    public final float B = 0.5f;
    public final int C = 1000;
    public final int D = 1333;
    public final int E = 1417;
    public final float F = 0.9295f;
    public final float G = 1.0f;
    public final float H = 1.51f;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (FindWatchActivity.this.i.M() == 2) {
                FindWatchActivity.this.Aa();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public void Aa() {
        this.r.setVisibility(0);
        this.s.setVisibility(0);
        this.t.setVisibility(0);
        if (this.y == null) {
            AnimationSet[] animationSetArr = new AnimationSet[3];
            this.y = animationSetArr;
            animationSetArr[0] = xa(0.9295f, 1.51f, 1000, 0);
            this.y[1] = xa(1.0f, 1.51f, 1333, 167);
            this.y[2] = xa(1.0f, 1.51f, 1417, 583);
            this.y[2].setAnimationListener(new a());
        }
        this.r.startAnimation(this.y[0]);
        this.s.startAnimation(this.y[1]);
        this.t.startAnimation(this.y[2]);
    }

    public void Ba() {
        this.r.setVisibility(8);
        this.s.setVisibility(8);
        this.t.setVisibility(8);
        AnimationSet[] animationSetArr = this.y;
        if (animationSetArr != null) {
            for (AnimationSet animationSet : animationSetArr) {
                if (animationSet != null) {
                    animationSet.cancel();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.wq7
    public void J3(final int i) {
        if (this.i.M() == i) {
            return;
        }
        this.i.d0();
        this.i.E();
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.sq7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.va(i);
            }
        });
        if (i == 2) {
            this.i.t();
        }
    }

    @Override // com.oplus.aiunit.vision.wq7
    public void K8(boolean z) {
        if (z) {
            this.v.setVisibility(8);
            this.u.setVisibility(0);
        } else {
            this.v.setVisibility(0);
            this.u.setVisibility(8);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public void onBellClick(View view) {
        int iM = this.i.M();
        if (iM == 1) {
            this.i.J(1);
        } else if (iM == 2) {
            this.i.J(0);
        }
        vh6.c(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        try {
            stringExtra = getIntent().getStringExtra("settingsDeviceMac");
        } catch (Exception e) {
            f2b.f(e.getMessage());
            stringExtra = null;
        }
        ya(new br7(this, stringExtra));
        setContentView(R$layout.settings_activity_find_watch);
        sa();
        ua();
        this.i.a0();
        this.i.S(true);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.i.onDestroy();
        ta();
    }

    public final void sa() {
        this.v = (RelativeLayout) findViewById(R$id.layoutContent);
        this.u = (DevicePageLayout) findViewById(R$id.error_page);
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.j = (TextView) findViewById(R$id.tvLinkStatus);
        this.k = (TextView) findViewById(R$id.tvTip);
        this.p = (COUIButton) findViewById(R$id.btnStart);
        this.q = (ImageView) findViewById(R$id.ivDisconnected);
        this.r = (ImageView) findViewById(R$id.ivBellingAnim);
        this.s = (ImageView) findViewById(R$id.ivBellingAnim2);
        this.t = (ImageView) findViewById(R$id.ivBellingAnim3);
        this.l = (TextView) findViewById(R$id.tvCantBellTip);
        this.m = (TextView) findViewById(R$id.tvCantBellTip2);
        this.n = (ImageView) findViewById(R$id.ivBellOut);
        this.o = (ImageView) findViewById(R$id.ivBellIn);
        this.x = (TextView) findViewById(R$id.tv1);
    }

    public void ta() {
        AlertDialog alertDialog = this.w;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.w.dismiss();
    }

    public final void ua() {
        String deviceName;
        pq7 pq7VarA = rq7.a(this.i.getMac());
        this.mToolbar.setTitle(R$string.settings_find_device);
        initToolbar(this.mToolbar, true);
        this.u.setCurrentPageType(pq7VarA.a());
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH != null && (deviceName = userDeviceInfoH.getDeviceName()) != null) {
            this.x.setText(deviceName);
        }
        this.q.setImageResource(pq7VarA.Y1());
        this.o.setImageResource(pq7VarA.D4());
    }

    public final /* synthetic */ void va(int i) {
        if (i == 1) {
            this.p.setVisibility(0);
            this.k.setVisibility(0);
            this.n.setVisibility(0);
            this.o.setVisibility(0);
            this.q.setVisibility(8);
            this.l.setVisibility(8);
            this.m.setVisibility(8);
            ta();
            this.p.setText(R$string.settings_start);
            this.k.setText(rq7.a(this.i.getMac()).U());
            this.j.setText(R$string.settings_device_connected);
            Ba();
        } else if (i == 2) {
            this.p.setVisibility(0);
            this.k.setVisibility(0);
            this.n.setVisibility(0);
            this.o.setVisibility(0);
            this.q.setVisibility(8);
            this.l.setVisibility(8);
            this.m.setVisibility(8);
            this.p.setText(R$string.settings_stop);
            this.k.setText(rq7.a(this.i.getMac()).Z());
            this.j.setText(R$string.settings_device_connected);
            Aa();
            ta();
            if (this.i.M() == 3) {
                iin.e(getString(R$string.settings_watch_disconnect_toast_reconnect_2));
            }
        } else if (i == 3) {
            this.p.setVisibility(8);
            this.k.setVisibility(8);
            this.n.setVisibility(8);
            this.o.setVisibility(8);
            this.q.setVisibility(0);
            this.l.setVisibility(0);
            if (this.i.n0()) {
                this.m.setVisibility(0);
                this.m.setText(rq7.a(this.i.getMac()).g6());
            } else {
                this.m.setVisibility(8);
            }
            za();
            this.j.setText(R$string.settings_device_disconnected);
            Ba();
        }
        this.i.B(i);
    }

    public final /* synthetic */ void wa(DialogInterface dialogInterface) {
        this.w = null;
    }

    public final AnimationSet xa(float f, float f2, int i, int i2) {
        AnimationSet animationSet = new AnimationSet(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.5f, 1, 0.5f);
        long j = i;
        scaleAnimation.setDuration(j);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(j);
        animationSet.setDuration(j);
        animationSet.setStartOffset(i2);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(alphaAnimation);
        return animationSet;
    }

    public void ya(vq7 vq7Var) {
        this.i = vq7Var;
    }

    public void za() {
        AlertDialog alertDialog = this.w;
        if (alertDialog == null || !alertDialog.isShowing()) {
            AlertDialog alertDialogCreate = ((COUIAlertDialogBuilder) new COUIAlertDialogBuilder(this).setTitle(R$string.settings_watch_disconnect_dialog_content_2).setPositiveButton(R$string.settings_watch_disconnect_dialog_positive, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tq7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.uq7
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.i.wa(dialogInterface);
                }
            })).create();
            this.w = alertDialogCreate;
            alertDialogCreate.show();
        }
    }
}
