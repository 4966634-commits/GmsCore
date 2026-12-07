package com.heytap.sports.map.ui.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.circleprogress.CircularSeekBar;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.map.ui.home.GpsPowerView;
import com.heytap.sports.move.moving.MovingActivity;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.g8k;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.v9k;
import com.oplus.aiunit.vision.vyk;
import com.oplus.aiunit.vision.yyk;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/* loaded from: classes7.dex */
public class SportLockScreenActivity extends BaseActivity implements View.OnClickListener, g8k.b {
    public static boolean A = false;
    public MovingGoal i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public COUIHorizontalProgressBar r;
    public ImageButton s;
    public CircularSeekBar t;
    public GpsPowerView u;
    public g8k w;
    public int x;
    public int y;
    public DecimalFormat v = (DecimalFormat) NumberFormat.getInstance();
    public double z = AudioStats.AUDIO_AMPLITUDE_NONE;

    public class a implements CircularSeekBar.c {
        public a() {
        }

        @Override // com.heytap.health.base.view.circleprogress.CircularSeekBar.c
        public void a(CircularSeekBar circularSeekBar) {
        }

        @Override // com.heytap.health.base.view.circleprogress.CircularSeekBar.c
        public void b(CircularSeekBar circularSeekBar) {
        }

        @Override // com.heytap.health.base.view.circleprogress.CircularSeekBar.c
        public void c(CircularSeekBar circularSeekBar, int i, boolean z) {
            if (i == circularSeekBar.getMax()) {
                f2b.c("LockScreenActivity", "onProgressChanged unlock");
                SportLockScreenActivity.this.finish();
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initView() {
        changeStatusBarStyle(this, Color.parseColor("#FFF7F7F7"));
        this.j = (TextView) findViewById(R$id.lock_top_tv);
        this.k = (TextView) findViewById(R$id.lock_top_unit_tv);
        this.l = (TextView) findViewById(R$id.lock_start_tv);
        this.m = (TextView) findViewById(R$id.lock_start_unit_tv);
        this.n = (TextView) findViewById(R$id.lock_mid_tv);
        this.o = (TextView) findViewById(R$id.lock_mid_unit_tv);
        this.p = (TextView) findViewById(R$id.lock_end_tv);
        this.q = (TextView) findViewById(R$id.lock_end_unit_tv);
        this.r = (COUIHorizontalProgressBar) findViewById(R$id.lock_goal_pb);
        this.t = (CircularSeekBar) findViewById(R$id.lock_seek_bar);
        this.s = (ImageButton) findViewById(R$id.lock_lock_btn);
        GpsPowerView gpsPowerView = (GpsPowerView) findViewById(R$id.gps_power_view);
        this.u = gpsPowerView;
        gpsPowerView.setVisibility(8);
        MovingGoal movingGoal = (MovingGoal) getIntent().getParcelableExtra("EXTRA_KEY_MOVEMENT_GOAL");
        this.i = movingGoal;
        this.x = movingGoal != null ? movingGoal.getSportMode() : 2;
        this.y = movingGoal != null ? movingGoal.getGoalType() : -1;
        this.v.setMinimumFractionDigits(2);
        this.v.setMaximumFractionDigits(2);
        this.v.setRoundingMode(RoundingMode.DOWN);
        boolean zK = fwk.K();
        String strA = cwk.a();
        int i = this.x;
        double doubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (i != 1) {
            if (i != 10) {
                this.u.setVisibility(0);
            }
            int i2 = this.y;
            if (i2 == -1) {
                this.r.setVisibility(8);
                this.j.setText(i55.g.format(0L));
                this.k.setText(fwk.L() ? R$string.sports_running_mileage_goal_mile : R$string.sports_running_mileage_goal_default);
                this.l.setText(new DecimalFormat("0").format(0L));
                this.m.setText(strA);
                this.n.setText(yyk.r(0));
                this.o.setText(R$string.sports_time_duration);
                this.p.setText(R$string.sports_pace_none);
                this.q.setText(R$string.sports_realtime_pace);
            } else if (i2 == 0) {
                this.r.setVisibility(0);
                this.j.setText(i55.g.format(0L));
                if (movingGoal != null) {
                    doubleValue = movingGoal.getDoubleValue();
                }
                this.z = doubleValue;
                this.k.setText(getString(fwk.L() ? R$string.sports_run_goal_mileage_mile_value : R$string.sports_run_goal_mileage_value, yyk.f(fwk.c(Double.valueOf(this.z)).doubleValue())));
                this.l.setText(new DecimalFormat("0").format(0L));
                this.m.setText(strA);
                this.n.setText(yyk.r(0));
                this.o.setText(R$string.sports_time_duration);
                this.p.setText(R$string.sports_pace_none);
                this.q.setText(R$string.sports_realtime_pace);
            } else if (i2 == 1) {
                this.r.setVisibility(0);
                TextView textView = this.j;
                DecimalFormat decimalFormat = i55.g;
                textView.setText(decimalFormat.format(0L));
                if (movingGoal != null) {
                    doubleValue = movingGoal.getDoubleValue();
                }
                this.z = doubleValue;
                this.k.setText(getString(zK ? R$string.sports_run_goal_calorie_kj_value : R$string.sports_run_goal_calorie_value, yyk.i(fwk.e((int) doubleValue))));
                this.l.setText(decimalFormat.format(0L));
                this.m.setText(cwk.c());
                this.n.setText(yyk.r(0));
                this.o.setText(R$string.sports_time_duration);
                this.p.setText(R$string.sports_pace_none);
                this.q.setText(R$string.sports_realtime_pace);
            } else if (i2 == 2) {
                this.r.setVisibility(0);
                this.z = (movingGoal != null ? movingGoal.getLongValue() : 0L) * 60;
                this.j.setText(yyk.o(0));
                this.k.setText(getString(R$string.sports_run_goal_duration_value, yyk.o((int) this.z)));
                this.l.setText(i55.g.format(0L));
                this.m.setText(cwk.c());
                this.n.setText(new DecimalFormat("0").format(0L));
                this.o.setText(strA);
                this.p.setText(R$string.sports_pace_none);
                this.q.setText(R$string.sports_realtime_pace);
            }
        } else {
            this.u.setVisibility(0);
            int i3 = this.y;
            if (i3 == -1) {
                this.r.setVisibility(8);
                this.j.setText(i55.g.format(0L));
                this.k.setText(fwk.L() ? R$string.sports_walking_mileage_goal_mile : R$string.sports_walking_mileage_goal_default);
                this.l.setText(new DecimalFormat("0").format(0L));
                this.m.setText(strA);
                this.n.setText(yyk.r(0));
                this.o.setText(R$string.sports_time_duration);
                this.p.setText(new DecimalFormat("0").format(0L));
                this.q.setText(R$string.sports_walk_step);
            } else if (i3 == 1) {
                this.r.setVisibility(0);
                if (movingGoal != null) {
                    doubleValue = movingGoal.getDoubleValue();
                }
                this.z = doubleValue;
                this.j.setText(new DecimalFormat("0").format(0L));
                this.k.setText(getString(zK ? R$string.sports_walk_goal_calorie_kj_value : R$string.sports_walk_goal_calorie_value, yyk.i((int) this.z)));
                this.l.setText(i55.g.format(0L));
                this.m.setText(fwk.L() ? R$string.sports_walking_mileage_goal_mile : R$string.sports_walking_mileage_goal_default);
                this.n.setText(yyk.r(0));
                this.o.setText(R$string.sports_time_duration);
                this.p.setText(new DecimalFormat("0").format(0L));
                this.q.setText(R$string.sports_walk_step);
            }
        }
        this.s.setOnTouchListener(this.t.getInnerViewTouchListener());
        this.t.setOnSeekBarChangeListener(new a());
    }

    private void oa() {
        g8k g8kVar = this.w;
        if (g8kVar != null) {
            g8kVar.removeSportDataChangeListener(this);
            this.w = null;
        }
        g8k g8kVarC0 = g8k.c0();
        this.w = g8kVarC0;
        if (g8kVarC0 != null) {
            g8kVarC0.addSportDataChangeListener(this);
        }
    }

    private void xa() throws NumberFormatException {
        f2b.c("LockScreenActivity", "updateDataNow");
        g8k g8kVar = this.w;
        if (g8kVar != null) {
            ra(g8kVar.X());
            qa(this.w.V());
            ya(true, String.valueOf(this.w.W()));
            sa(this.w.getDuration());
            ua(this.w.f0());
            this.u.a(this.w.getGpsSignal());
        }
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void B3(int i, vyk vykVar) throws NumberFormatException {
        f2b.c("LockScreenActivity", "onDurationUpdate() UPDATE_TIME : " + i);
        sa(i);
        if (vykVar != null) {
            f2b.c("LockScreenActivity", "sportRecord() UPDATE_DIS_CAL_STEP : " + vykVar.b());
            qa(vykVar.a());
            ra(vykVar.b());
            va(vykVar.d());
        }
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void I9() {
        this.u.a(0);
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void J2() {
        this.u.a(0);
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void L5() {
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void Q8() {
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void o7(Location location) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.lock_lock_btn) {
            wa();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws NumberFormatException {
        pa();
        super.onCreate(bundle);
        setContentView(R$layout.sports_activity_track_lockscreen);
        initView();
        oa();
        xa();
        A = true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        g8k g8kVar = this.w;
        if (g8kVar != null) {
            g8kVar.removeSportDataChangeListener(this);
            this.w = null;
        }
        A = false;
        if (bt.j().b(MovingActivity.class)) {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setClass(v9k.a(), MovingActivity.class);
            intent.setFlags(270532608);
            MovingGoal movingGoal = this.i;
            if (movingGoal != null) {
                intent.putExtra("EXTRA_KEY_MOVEMENT_GOAL", movingGoal);
            }
            startActivity(intent);
        }
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void onGpsStatusChanged(int i) {
        this.u.a(i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 3 || keyCode == 4 || keyCode == 82) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) throws NumberFormatException {
        f2b.c("LockScreenActivity", "onNewIntent()");
        super.onNewIntent(intent);
        setIntent(intent);
        initView();
        oa();
        xa();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.w == null) {
            g8k g8kVarC0 = g8k.c0();
            this.w = g8kVarC0;
            if (g8kVarC0 != null) {
                g8kVarC0.addSportDataChangeListener(this);
            }
        }
    }

    public final void pa() {
        getWindow().addFlags(4718592);
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void q7(int i) {
        f2b.c("LockScreenActivity", "onPaceUpdated() UPDATE_SPEED : " + i);
        ua(i);
    }

    public final void qa(double d) {
        double d2 = fwk.d(d);
        String str = new DecimalFormat("0").format((int) d2);
        if (this.x != 1) {
            int i = this.y;
            if (i == -1 || i == 0) {
                this.l.setText(str);
            } else if (i == 1) {
                this.j.setText(str);
            } else if (i == 2) {
                this.n.setText(str);
            }
        } else {
            int i2 = this.y;
            if (i2 == -1) {
                this.l.setText(str);
            } else if (i2 == 1) {
                this.j.setText(str);
            }
        }
        if (this.y == 1) {
            ta(d2);
        }
    }

    public final void ra(double d) {
        String str = this.v.format(fwk.c(Double.valueOf(d)));
        if (this.x != 1) {
            int i = this.y;
            if (i == -1 || i == 0) {
                this.j.setText(str);
            } else if (i == 1 || i == 2) {
                this.l.setText(str);
            }
        } else {
            int i2 = this.y;
            if (i2 == -1) {
                this.j.setText(str);
            } else if (i2 == 1) {
                this.l.setText(str);
            }
        }
        if (this.y == 0) {
            ta(d);
        }
    }

    public final void sa(int i) {
        int i2;
        if (this.x == 1 || (i2 = this.y) == -1 || i2 == 0 || i2 == 1) {
            this.n.setText(yyk.r(i));
        } else if (i2 == 2) {
            this.j.setText(yyk.o(i));
        }
        if (this.y == 2) {
            ta(i);
        }
    }

    public final void ta(double d) {
        this.r.setProgress((int) i55.o(d, this.z, 0, RoundingMode.DOWN));
    }

    public final void ua(int i) {
        String strQ = yyk.q(i);
        if (this.x != 1) {
            this.p.setText(strQ);
        }
    }

    public final void va(long j) throws NumberFormatException {
        if (this.x == 1) {
            ya(false, String.valueOf(j));
        }
    }

    public void wa() {
        finish();
    }

    public final void ya(boolean z, String str) throws NumberFormatException {
        if (this.p == null || TextUtils.isEmpty(str)) {
            f2b.o("LockScreenActivity", "mTvStep == null || TextUtils.isEmpty(stepText)");
            return;
        }
        String string = this.p.getText().toString();
        if (TextUtils.isEmpty(string)) {
            this.p.setText(str);
            return;
        }
        if (this.p.getText().equals(str)) {
            return;
        }
        if (z) {
            this.p.setText(str);
            return;
        }
        try {
            if (Integer.parseInt(str) - Integer.parseInt(string) > 8) {
                this.p.setText(str);
            }
        } catch (NumberFormatException e) {
            f2b.o("LockScreenActivity", e.getMessage());
            this.p.setText(str);
        }
    }
}
