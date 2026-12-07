package com.heytap.sports.map.ui.movement;

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.map.ui.home.GpsPowerView;
import com.oplus.aiunit.vision.bfc;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.yec;
import com.oplus.aiunit.vision.zec;
import java.text.DecimalFormat;

/* loaded from: classes7.dex */
public class MovementTrackActivity extends BaseActivity implements zec, View.OnClickListener {
    public GpsPowerView i;
    public MovementDataCardView j;
    public ViewGroup k;
    public yec l;
    public String n;
    public Location p;
    public MovingGoal m = null;
    public int o = fwk.a.intValue();

    private void pa(Intent intent) {
        f2b.o("MovementTrackActivity", "parseIntent()");
        if (intent == null) {
            f2b.o("MovementTrackActivity", "parseIntent no mMovingGoal finish");
            return;
        }
        try {
            Parcelable parcelableExtra = intent.getParcelableExtra("EXTRA_KEY_MOVEMENT_TYPE");
            if (parcelableExtra instanceof MovingGoal) {
                f2b.c("MovementTrackActivity", "parseIntent() [temp instanceof MovingGoal]:" + parcelableExtra);
                this.m = (MovingGoal) parcelableExtra;
            }
            f2b.c("MovementTrackActivity", "parseIntent() mMovingGoal:" + this.m);
            this.p = (Location) intent.getParcelableExtra("EXTRA_KEY_MOVEMENT_LOCATION");
        } catch (Exception e) {
            f2b.g("MovementTrackActivity", e.getMessage());
            finish();
        }
    }

    @Override // com.oplus.aiunit.vision.zec
    public void J0(String str, boolean z) throws NumberFormatException {
        this.j.f(str);
        if (z && this.m.getSportMode() == 1) {
            qa(z);
        }
    }

    @Override // com.oplus.aiunit.vision.zec
    public void N(String str) {
        MovingGoal movingGoal = this.m;
        if (movingGoal == null || movingGoal.getSportMode() != 2) {
            return;
        }
        this.j.d(str);
    }

    @Override // com.oplus.aiunit.vision.zec
    public void O() {
        this.j.g();
    }

    @Override // com.oplus.aiunit.vision.zec
    public void Q1(DecimalFormat decimalFormat, Double d) {
        this.j.c(decimalFormat, d);
    }

    @Override // com.oplus.aiunit.vision.zec
    public void U(int i) {
        GpsPowerView gpsPowerView = this.i;
        if (gpsPowerView == null) {
            return;
        }
        gpsPowerView.a(i);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public void initView() {
        findViewById(R$id.view_back).setOnClickListener(this);
        this.i = (GpsPowerView) findViewById(R$id.gps_power_view);
        this.k = (ViewGroup) findViewById(R$id.rl_map);
        MovementDataCardView movementDataCardView = (MovementDataCardView) findViewById(R$id.data_card_view);
        this.j = movementDataCardView;
        movementDataCardView.b(this.m.getSportMode());
    }

    public void oa(Bundle bundle) {
        bfc bfcVar = new bfc(this, this.m.getSportMode(), this.p);
        this.l = bfcVar;
        this.k.addView(bfcVar.b0(this, bundle));
        this.l.m();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.view_back) {
            finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        changeFullScreenState(true);
        super.onCreate(bundle);
        f2b.c("MovementTrackActivity", "[onCreate]");
        setContentView(R$layout.sports_activity_track_map_layout);
        pa(getIntent());
        initView();
        oa(bundle);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.l.A();
        this.l = null;
        f2b.c("MovementTrackActivity", "[onDestroy]");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        pa(intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.l.onPause();
        this.l.stop();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        yec yecVar = this.l;
        if (yecVar != null) {
            yecVar.onResume();
            this.l.start();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.l.onSaveInstanceState(bundle);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.l.onStop();
    }

    public final void qa(boolean z) throws NumberFormatException {
        this.j.e(this.n, z);
    }

    @Override // com.oplus.aiunit.vision.zec
    public void r2(String str) throws NumberFormatException {
        this.n = str;
        MovingGoal movingGoal = this.m;
        if (movingGoal == null || movingGoal.getSportMode() != 1) {
            return;
        }
        qa(false);
    }

    @Override // com.oplus.aiunit.vision.zec
    public void start() {
        this.l.start();
    }
}
