package com.heytap.sports.move.moving;

import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.google.android.material.timepicker.TimeModel;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.sport.IDialogService;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.health.sport.moving.ISportLifecycle;
import com.heytap.health.sport.moving.MoveLifecycleManager;
import com.heytap.health.sport.services.PhoneSportCastSurfaceService;
import com.heytap.health.sport.services.PhoneSportFloatWindowResult;
import com.heytap.health.ui.R$layout;
import com.heytap.health.ui.widget.listselector.BaseListSelector;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$string;
import com.heytap.sports.map.service.LockScreenService;
import com.heytap.sports.map.ui.home.GpsPowerView;
import com.heytap.sports.move.activity.MovingSettingsActivity;
import com.heytap.sports.move.moving.MovingControlPanel;
import com.heytap.sports.move.moving.PhoneRealtimeCommand;
import com.oplus.aiunit.vision.bhe;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.my0;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.pfc;
import com.oplus.aiunit.vision.q84;
import com.oplus.aiunit.vision.qfc;
import com.oplus.aiunit.vision.rfc;
import com.oplus.aiunit.vision.sfe;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ygc;
import com.oplus.aiunit.vision.yyk;
import com.oplus.aiunit.vision.zre;

@Route(path = "/sports/MovingActivity")
/* loaded from: classes7.dex */
public class MovingActivity extends BaseActivity implements rfc, DialogInterface.OnClickListener, MovingControlPanel.i {
    public Intent A;
    public MovingControlPanel B;
    public PhoneSportCastSurfaceService C;
    public PhoneSportRealtimeUiHost D;
    public boolean E;
    public boolean F;
    public String G;
    public zre I;
    public q84 L;
    public RelativeLayout i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public COUIHorizontalProgressBar w;
    public GpsPowerView x;
    public AlertDialog y;
    public qfc z;
    public MovingGoal H = null;
    public ServiceConnection M = new a();

    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public class b implements View.OnClickListener {

        public class a implements DialogInterface.OnClickListener {
            public final /* synthetic */ int[] i;
            public final /* synthetic */ BaseListSelector j;

            public a(int[] iArr, BaseListSelector baseListSelector) {
                this.i = iArr;
                this.j = baseListSelector;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                f2b.c("MovingActivity", "which:" + i);
                MovingActivity.this.U(this.i[this.j.getValue()]);
            }
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            View viewInflate = LayoutInflater.from(MovingActivity.this).inflate(R$layout.lib_core_list_select_dialog_view, (ViewGroup) null);
            BaseListSelector baseListSelector = (BaseListSelector) viewInflate;
            baseListSelector.setDisplayedValues(new String[]{"无", "弱", "强"});
            baseListSelector.setMaxValue(2);
            baseListSelector.setMinValue(0);
            AlertDialog.Builder builder = new AlertDialog.Builder(MovingActivity.this);
            builder.setTitle("GPS强度选择").setView(viewInflate).setNegativeButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("确定", new a(new int[]{-1, 0, 1}, baseListSelector));
            builder.create().show();
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PhoneRealtimeCommand.values().length];
            a = iArr;
            try {
                iArr[PhoneRealtimeCommand.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PhoneRealtimeCommand.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[PhoneRealtimeCommand.LOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[PhoneRealtimeCommand.UNLOCK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[PhoneRealtimeCommand.SWITCH_TO_FLOAT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[PhoneRealtimeCommand.OPEN_SETTINGS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[PhoneRealtimeCommand.REQUEST_END.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[PhoneRealtimeCommand.COUNTDOWN_COMPLETE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private void Aa() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        MovingGoal movingGoal = (MovingGoal) intent.getParcelableExtra("EXTRA_KEY_MOVEMENT_GOAL");
        if (movingGoal != null) {
            this.H = movingGoal;
            return;
        }
        if (hnh.l().h("is_in_motion", false)) {
            this.H = (MovingGoal) nk8.a(hnh.l().t("user_moving_goal"), MovingGoal.class);
            f2b.c("MovingActivity", "parseIntent: restore in-motion goal, result=" + this.H);
        }
    }

    private void Ea(boolean z) throws NumberFormatException {
        if (this.v == null || TextUtils.isEmpty(this.G)) {
            f2b.o("MovingActivity", "mTvStep == null || TextUtils.isEmpty(stepText)");
            return;
        }
        String string = this.v.getText().toString();
        if (TextUtils.isEmpty(string)) {
            this.v.setText(this.G);
            return;
        }
        if (this.v.getText().equals(this.G)) {
            return;
        }
        if (z) {
            this.v.setText(this.G);
            return;
        }
        try {
            if (Integer.parseInt(this.G) - Integer.parseInt(string) > 8) {
                this.v.setText(this.G);
            }
        } catch (NumberFormatException e) {
            f2b.o("MovingActivity", e.getMessage());
            this.v.setText(this.G);
        }
    }

    private void initView() {
        this.i = (RelativeLayout) findViewById(R$id.rl_moving_root);
        this.j = (TextView) findViewById(R$id.tv_goal);
        this.k = (TextView) findViewById(R$id.tv_goal_des);
        this.l = (TextView) findViewById(R$id.tv_moving_data_1);
        this.n = (TextView) findViewById(R$id.tv_moving_data_2);
        this.p = (TextView) findViewById(R$id.tv_moving_data_3);
        this.m = (TextView) findViewById(R$id.tv_moving_data_des_1);
        this.o = (TextView) findViewById(R$id.tv_moving_data_des_2);
        this.q = (TextView) findViewById(R$id.tv_moving_data_des_3);
        za();
        MovingControlPanel movingControlPanel = (MovingControlPanel) findViewById(R$id.mcp);
        this.B = movingControlPanel;
        movingControlPanel.setOnActionTriggeredListener(this);
        this.w = (COUIHorizontalProgressBar) findViewById(R$id.pb_goal);
        this.x = (GpsPowerView) findViewById(R$id.gps_power_view);
        sa();
        va();
        this.L = new q84(this, (LottieAnimationView) findViewById(R$id.lav_countdown), this);
    }

    private void ua() {
        ygc ygcVar = new ygc(this, this.H);
        this.z = ygcVar;
        bhe.a.a(ygcVar);
        if (hnh.l().g("is_in_motion")) {
            this.z.l();
            Ca();
        } else {
            this.z.l();
            ra();
            this.D.C();
            this.L.b();
        }
    }

    private void za() {
        if (bra.k("my")) {
            this.j.setTextSize(60.0f);
        }
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void A6() {
        iin.e(getString(R$string.sports_toast_no_locate_permission));
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void B9(String str, boolean z) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s.setText(str);
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = this.D;
        if (phoneSportRealtimeUiHost != null) {
            phoneSportRealtimeUiHost.J(str);
        }
        Ea(z);
    }

    public final void Ba(Intent intent) {
        if (intent != null && intent.getBooleanExtra("extra_phone_sport_switch_to_float", false)) {
            this.E = true;
            intent.removeExtra("extra_phone_sport_switch_to_float");
        }
    }

    public void Ca() {
        f2b.o("MovingActivity", "showView");
        if (ml0.o(this)) {
            this.i.setBackgroundResource(R$drawable.sports_moving_activity_dark_bg);
        } else {
            this.i.setBackgroundResource(R$drawable.sports_moving_activity_bg);
        }
        this.L.c(8);
        if (this.H.getSportMode() != 10) {
            this.x.setVisibility(0);
        }
        this.B.setVisibility(0);
        findViewById(R$id.layout_moving_data).setVisibility(0);
        findViewById(R$id.layout_moving_goal).setVisibility(0);
        ra();
        this.z.start();
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void D9(String str) {
        this.k.setText(str);
    }

    public final void Da() {
        PhoneSportCastSurfaceService phoneSportCastSurfaceServiceTa = ta();
        if (phoneSportCastSurfaceServiceTa == null) {
            return;
        }
        phoneSportCastSurfaceServiceTa.i3(true);
        if (!this.E) {
            phoneSportCastSurfaceServiceTa.V0();
            return;
        }
        phoneSportCastSurfaceServiceTa.I2();
        PhoneSportFloatWindowResult phoneSportFloatWindowResultM2 = phoneSportCastSurfaceServiceTa.M2();
        if (phoneSportFloatWindowResultM2 == PhoneSportFloatWindowResult.SHOWN) {
            this.E = false;
            this.F = false;
            phoneSportCastSurfaceServiceTa.i3(false);
            moveTaskToBack(true);
            return;
        }
        if (phoneSportFloatWindowResultM2 != PhoneSportFloatWindowResult.PERMISSION_REQUIRED) {
            this.E = false;
            this.F = false;
            return;
        }
        if (this.F) {
            this.E = false;
            this.F = false;
            return;
        }
        this.F = true;
        try {
            startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())));
        } catch (Exception e) {
            f2b.g("MovingActivity", "open overlay permission failed: " + e.getMessage());
            this.E = false;
            this.F = false;
        }
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void J8(double d) {
        String strD = yyk.d(fwk.c(Double.valueOf(d)).doubleValue());
        this.r.setText(strD);
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = this.D;
        if (phoneSportRealtimeUiHost != null) {
            phoneSportRealtimeUiHost.H(strD);
        }
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void K3() {
        this.B.showLockAnimation();
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = this.D;
        if (phoneSportRealtimeUiHost != null) {
            phoneSportRealtimeUiHost.w(true);
        }
    }

    @Override // com.heytap.sports.move.moving.MovingControlPanel.i
    public void M8() {
        my0.d(this.H.getSportMode());
        this.z.stop();
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void N(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.u) == null) {
            return;
        }
        textView.setText(str);
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = this.D;
        if (phoneSportRealtimeUiHost != null) {
            phoneSportRealtimeUiHost.N(str);
        }
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void O() {
        if (this.H.getGoalType() != 2) {
            this.o.setText(R$string.sports_time_duration_hour_and_minute);
        }
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void O0() {
        if (this.y == null) {
            this.y = ((IDialogService) u1.c().a("/sports/IDialogService").navigation()).m2(this.H.getSportMode(), this, this);
        }
        this.y.show();
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void T7(final pfc pfcVar) {
        this.B.showPauseAnimation(new pfc() { // from class: com.oplus.aiunit.vision.ffc
            @Override // com.oplus.aiunit.vision.pfc
            public final void a() {
                this.a.xa(pfcVar);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void U(int i) {
        GpsPowerView gpsPowerView = this.x;
        if (gpsPowerView == null) {
            return;
        }
        gpsPowerView.a(i);
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = this.D;
        if (phoneSportRealtimeUiHost != null) {
            phoneSportRealtimeUiHost.L(i);
        }
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void U3(final pfc pfcVar) {
        this.B.showRecoverAnimation(new pfc() { // from class: com.oplus.aiunit.vision.gfc
            @Override // com.oplus.aiunit.vision.pfc
            public final void a() {
                this.a.ya(pfcVar);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.rfc
    public boolean b5() {
        return this.H.getSportMode() != 10;
    }

    @Override // com.heytap.sports.move.moving.MovingControlPanel.i
    public void c1() {
        this.z.lock();
    }

    @Override // com.oplus.aiunit.vision.rfc
    public MovingGoal f6() {
        return this.H;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void i2(String str, Boolean bool) throws NumberFormatException {
        if (this.v == null) {
            return;
        }
        this.G = str;
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = this.D;
        if (phoneSportRealtimeUiHost != null) {
            phoneSportRealtimeUiHost.R(str);
        }
        Ea(bool.booleanValue());
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void i8() {
        iin.e(getString(R$string.sports_toast_locate_service_disable));
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.oplus.aiunit.vision.v31
    public boolean isNavigationBarColorTransparent() {
        return true;
    }

    @Override // com.heytap.sports.move.moving.MovingControlPanel.i
    public void j8() {
        my0.f(this.H.getSportMode());
        this.z.pause();
    }

    @Override // com.heytap.sports.move.moving.MovingControlPanel.i
    public void n6() {
        this.z.c();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.z.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i == -1) {
            this.z.resume();
        } else if (i == -2) {
            this.z.Y();
        }
        this.y = null;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f2b.o("MovingActivity", "onConfigurationChanged");
        AlertDialog alertDialog = this.y;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.y = null;
            O0();
        }
        Ca();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.heytap.sports.R$layout.sports_activity_moving);
        Aa();
        Ba(getIntent());
        initView();
        ua();
        zre zreVar = new zre(this, this);
        this.I = zreVar;
        zreVar.c();
        Intent intent = new Intent(this, (Class<?>) LockScreenService.class);
        this.A = intent;
        intent.putExtra("EXTRA_KEY_MOVEMENT_GOAL", this.H);
        bindService(this.A, this.M, 1);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.I.e();
        this.L.a();
        bhe.a.b(this.z);
        PhoneSportCastSurfaceService phoneSportCastSurfaceService = this.C;
        if (phoneSportCastSurfaceService != null) {
            phoneSportCastSurfaceService.i3(false);
        }
        this.z.f0();
        unbindService(this.M);
        this.B.destroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        MovingGoal movingGoal;
        super.onNewIntent(intent);
        if (intent != null && intent.getParcelableExtra("EXTRA_KEY_MOVEMENT_GOAL") == null && (movingGoal = this.H) != null) {
            intent.putExtra("EXTRA_KEY_MOVEMENT_GOAL", movingGoal);
        }
        setIntent(intent);
        Ba(intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        PhoneSportCastSurfaceService phoneSportCastSurfaceServiceTa = ta();
        if (phoneSportCastSurfaceServiceTa != null) {
            phoneSportCastSurfaceServiceTa.i3(false);
        }
        this.z.l0();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public void onRestoreInstanceState(@NonNull Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        try {
            this.H = (MovingGoal) bundle.getParcelable("EXTRA_KEY_MOVEMENT_GOAL");
            boolean z = bundle.getBoolean("EXTRA_KEY_MOVEMENT_LOCK");
            if (z) {
                this.z.lock();
            }
            boolean z2 = bundle.getBoolean("EXTRA_KEY_MOVEMENT_PAUSE");
            if (z2) {
                this.z.pause();
            }
            f2b.o("MovingActivity", "onRestoreInstanceState | isLock=" + z + " isPause=" + z2);
        } catch (BadParcelableException unused) {
            f2b.g("MovingActivity", "exception occur when trying to instantiate Parcelable");
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Da();
        this.z.X();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("EXTRA_KEY_MOVEMENT_GOAL", this.H);
        bundle.putBoolean("EXTRA_KEY_MOVEMENT_LOCK", this.z.g0());
        bundle.putBoolean("EXTRA_KEY_MOVEMENT_PAUSE", this.z.z());
        this.z.q();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.z.P();
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void q9() {
        this.B.showUnlockAnimation();
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = this.D;
        if (phoneSportRealtimeUiHost != null) {
            phoneSportRealtimeUiHost.w(false);
        }
    }

    public final void ra() {
        if (this.D != null || this.H == null) {
            return;
        }
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = new PhoneSportRealtimeUiHost(this, this.H, new sfe() { // from class: com.oplus.aiunit.vision.hfc
            @Override // com.oplus.aiunit.vision.sfe
            public final void a(PhoneRealtimeCommand phoneRealtimeCommand) {
                this.a.wa(phoneRealtimeCommand);
            }
        });
        this.D = phoneSportRealtimeUiHost;
        this.i.addView(phoneSportRealtimeUiHost.p());
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void s7(int i, int i2) {
        if (i2 != this.w.getMax()) {
            this.w.setMax(i2);
        }
        if (i != this.w.getProgress()) {
            this.w.setProgress(i);
        }
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = this.D;
        if (phoneSportRealtimeUiHost != null) {
            phoneSportRealtimeUiHost.P(i, i2);
        }
    }

    public final void sa() {
        if (hnh.m("sport_debug_mode_sp").h("sport_debug_isGps", false)) {
            this.x.setOnClickListener(new b());
        }
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void stop() {
        MoveLifecycleManager.a.k(ISportLifecycle.State.STOP, this.H.getSportMode());
        finish();
    }

    @Override // com.heytap.sports.move.moving.MovingControlPanel.i
    public void t9() {
        my0.c(this.H.getSportMode());
        this.z.resume();
    }

    public final PhoneSportCastSurfaceService ta() {
        if (this.C == null) {
            Object objNavigation = u1.c().a("/sport_cast/PhoneSportCastSurfaceService").navigation();
            if (objNavigation instanceof PhoneSportCastSurfaceService) {
                this.C = (PhoneSportCastSurfaceService) objNavigation;
            }
        }
        return this.C;
    }

    public final void va() {
        MovingGoal movingGoal = this.H;
        if (movingGoal != null) {
            int sportMode = movingGoal.getSportMode();
            if (sportMode == 1) {
                this.q.setText(R$string.sports_walk_step);
                TextView textView = this.p;
                this.v = textView;
                textView.setText(String.format(TimeModel.NUMBER_FORMAT, 0));
            } else if (sportMode == 2) {
                this.u = this.p;
            } else if (sportMode == 10) {
                this.u = this.p;
                this.B.hideMapButton();
                this.x.setVisibility(8);
            }
            int goalType = this.H.getGoalType();
            if (goalType == -1) {
                if (this.H.getSportMode() == 1) {
                    if (fwk.L()) {
                        this.k.setText(R$string.sports_walking_mileage_goal_mile);
                    } else {
                        this.k.setText(R$string.sports_walking_mileage_goal_default);
                    }
                } else if (fwk.L()) {
                    this.k.setText(R$string.sports_running_mileage_goal_mile);
                } else {
                    this.k.setText(R$string.sports_running_mileage_goal_default);
                }
                this.w.setVisibility(8);
                this.r = this.j;
                this.t = this.l;
                this.s = this.n;
                this.m.setText(cwk.a());
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.k.getLayoutParams();
                layoutParams.topMargin = 0;
                this.k.setLayoutParams(layoutParams);
                return;
            }
            if (goalType == 0) {
                this.r = this.j;
                this.t = this.l;
                this.s = this.n;
                this.w.setVisibility(0);
                this.m.setText(cwk.a());
                return;
            }
            if (goalType == 1) {
                this.w.setVisibility(0);
                this.t = this.j;
                this.r = this.l;
                this.s = this.n;
                this.m.setText(cwk.c());
                return;
            }
            if (goalType != 2) {
                return;
            }
            this.s = this.j;
            this.r = this.l;
            this.t = this.n;
            this.m.setText(cwk.c());
            this.o.setText(cwk.a());
            this.w.setVisibility(0);
        }
    }

    public final /* synthetic */ void wa(PhoneRealtimeCommand phoneRealtimeCommand) {
        switch (c.a[phoneRealtimeCommand.ordinal()]) {
            case 1:
                j8();
                break;
            case 2:
                t9();
                break;
            case 3:
                c1();
                break;
            case 4:
                x6();
                break;
            case 5:
                this.E = true;
                Da();
                break;
            case 6:
                Intent intent = new Intent(this, (Class<?>) MovingSettingsActivity.class);
                intent.putExtra("EXTRA_KEY_MOVEMENT_TYPE", this.H.getSportMode());
                startActivity(intent);
                break;
            case 7:
                M8();
                break;
            case 8:
                Ca();
                break;
        }
    }

    @Override // com.heytap.sports.move.moving.MovingControlPanel.i
    public void x6() {
        this.z.I();
    }

    public final /* synthetic */ void xa(pfc pfcVar) {
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = this.D;
        if (phoneSportRealtimeUiHost != null) {
            phoneSportRealtimeUiHost.y(true);
        }
        pfcVar.a();
    }

    public final /* synthetic */ void ya(pfc pfcVar) {
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = this.D;
        if (phoneSportRealtimeUiHost != null) {
            phoneSportRealtimeUiHost.y(false);
        }
        pfcVar.a();
    }

    @Override // com.oplus.aiunit.vision.rfc
    public void z5(int i) {
        this.t.setText(String.valueOf(i));
        PhoneSportRealtimeUiHost phoneSportRealtimeUiHost = this.D;
        if (phoneSportRealtimeUiHost != null) {
            phoneSportRealtimeUiHost.F(String.valueOf(i));
        }
    }
}
