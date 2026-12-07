package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import androidx.camera.video.AudioStats;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.health.sport.location.amap.LocationSource;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.health.sport.moving.ISportLifecycle;
import com.heytap.health.sport.moving.MoveLifecycleManager;
import com.heytap.sports.map.managers.LocatePermissionHelper;
import com.heytap.sports.map.ui.movement.MovementTrackActivity;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.oplus.aiunit.vision.g8k;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/* loaded from: classes7.dex */
public class ygc extends neh implements qfc, g8k.b {
    public static final String C = "ygc";
    public boolean A;
    public boolean B;
    public rfc l;
    public g8k m;
    public MovingGoal n;
    public io.reactivex.rxjava3.disposables.a p;
    public double q;
    public DecimalFormat r;
    public LocatePermissionHelper s;
    public boolean t;
    public Location y;
    public Context z;
    public boolean o = false;
    public boolean u = true;
    public final String v = "1";
    public final String w = "2";
    public final String x = "3";

    public class a implements pfc {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.pfc
        public void a() {
            if (ygc.this.m != null) {
                ygc.this.m.w0(bdl.i().j().a());
                MoveLifecycleManager.a.k(ISportLifecycle.State.PAUSE, ygc.this.n.getSportMode());
            }
        }
    }

    public class b implements pfc {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.pfc
        public void a() {
            if (ygc.this.m != null) {
                ygc.this.m.C0(bdl.i().j().a());
                MoveLifecycleManager.a.k(ISportLifecycle.State.RECOVERY, ygc.this.n.getSportMode());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ygc(rfc rfcVar, MovingGoal movingGoal) {
        this.t = false;
        this.l = rfcVar;
        this.n = movingGoal;
        this.z = (Activity) rfcVar;
        y0();
        z0(this.z);
        if (movingGoal.getSportMode() != 10) {
            LocatePermissionHelper locatePermissionHelper = new LocatePermissionHelper((Activity) this.z);
            this.s = locatePermissionHelper;
            locatePermissionHelper.i(true);
            this.s.h();
        }
        this.t = hnh.m("sport_debug_mode_sp").h("sport_debug_isGps", false);
        if (movingGoal.getGoalType() == 2) {
            rfcVar.B9(yyk.o(0), true);
        } else {
            rfcVar.B9(yyk.r(0), true);
        }
        rfcVar.z5(0);
        rfcVar.J8(AudioStats.AUDIO_AMPLITUDE_NONE);
        rfcVar.N(v9k.a().getString(com.heytap.sports.R$string.sports_pace_none));
    }

    public final boolean A0() {
        return new BigDecimal(this.m.X()).setScale(2, 1).doubleValue() >= 0.2d;
    }

    public final void B0(double d) {
        if (this.n.getGoalType() == 1) {
            this.l.s7((int) fwk.d(d * 10.0d), (int) (this.n.getDoubleValue() * 10.0d));
            return;
        }
        if (this.n.getGoalType() == 0) {
            int i = (int) (d * 1000.0d);
            this.l.s7(i, (int) (this.n.getDoubleValue() * 1000.0d));
            String str = C;
            f2b.c(str, "parseAndUpdateProgress progress:" + i);
            f2b.c(str, "parseAndUpdateProgress max:" + ((int) (this.n.getDoubleValue() * 1000.0d)));
        }
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void B3(int i, vyk vykVar) {
        f2b.c(C, "onDataChange: " + this.q + "");
        boolean z = i % 2 == 0;
        if (this.n.getGoalType() == 2) {
            C0(i);
            this.l.B9(yyk.o(i), z);
        } else {
            this.l.B9(yyk.r(i), z);
            if (i >= 36000) {
                this.l.O();
            }
        }
        if (vykVar != null) {
            x0(vykVar);
            this.q = vykVar.b();
            f2b.c("DISTANCE_ZGD", this.q + "");
            w0(this.q);
            f2b.c("DISTANCE_ZGD", this.r.format(this.q));
            this.l.J8(this.q);
            this.l.z5((int) fwk.d(vykVar.a()));
            if (this.n.getSportMode() == 1) {
                this.l.i2(yyk.i((int) vykVar.d()), Boolean.FALSE);
            }
        }
    }

    public final void C0(int i) {
        this.l.s7(i, (int) (this.n.getLongValue() * 60));
    }

    public final void D0() {
        if (this.n.getSportMode() == 1) {
            dxg.h("20101", "2");
        } else if (this.n.getSportMode() == 2) {
            dxg.h("20101", "1");
        } else if (this.n.getSportMode() == 10) {
            dxg.h("20101", "3");
        }
    }

    public final void E0() {
        if (this.n.getSportMode() == 1) {
            dxg.h("20102", "2");
        } else if (this.n.getSportMode() == 2) {
            dxg.h("20102", "1");
        } else if (this.n.getSportMode() == 10) {
            dxg.h("20102", "3");
        }
    }

    public final void F0() {
        f2b.c(C, "updateDataNow");
        g8k g8kVar = this.m;
        if (g8kVar != null) {
            w0(g8kVar.X());
            this.l.J8(this.m.X());
            this.l.z5((int) fwk.d(this.m.V()));
            if (this.n.getSportMode() == 1) {
                this.l.i2(yyk.i((int) this.m.W()), Boolean.TRUE);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void I() {
        this.l.q9();
        this.A = false;
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void I9() {
        this.l.U(0);
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void J2() {
        pause();
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void L5() {
        if (this.m != null) {
            if (!A0()) {
                Y();
            } else {
                f2b.c(C, "stop sport");
                this.m.L0(bdl.i().j().a(), true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void P() {
        this.u = false;
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void Q8() {
        resume();
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void X() {
        F0();
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void Y() {
        g8k g8kVar = this.m;
        if (g8kVar != null) {
            g8kVar.M0(bdl.i().j().a());
        }
        this.l.stop();
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void c() {
        if (!this.s.g()) {
            this.l.i8();
            return;
        }
        if (!LocatePermissionHelper.f(this.z)) {
            this.l.A6();
            return;
        }
        Intent intent = new Intent((Context) this.l, (Class<?>) MovementTrackActivity.class);
        intent.putExtra("EXTRA_KEY_MOVEMENT_TYPE", this.n);
        intent.putExtra("EXTRA_KEY_MOVEMENT_LOCATION", this.y);
        ((Context) this.l).startActivity(intent);
        E0();
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void f0() {
        LocatePermissionHelper locatePermissionHelper = this.s;
        if (locatePermissionHelper != null) {
            locatePermissionHelper.l();
        }
        io.reactivex.rxjava3.disposables.a aVar = this.p;
        if (aVar != null) {
            aVar.dispose();
        }
        g8k g8kVar = this.m;
        if (g8kVar != null) {
            g8kVar.D0();
            this.m.removeSportDataChangeListener(this);
            this.m = null;
            bdl.i().j().j(null);
        }
    }

    @Override // com.oplus.aiunit.vision.qfc
    public boolean g0() {
        return this.A;
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void l() {
        if (this.n.getSportMode() != 10) {
            if (j0b.a().b() == null) {
                j0b.a().c(new LocationSource((Context) this.l));
                j0b.a().b().h(false);
                f2b.c(C, "startLocation setLocationSource");
            }
            j0b.a().b().l();
            f2b.c(C, "startLocation");
        }
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void l0() {
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void lock() {
        this.l.K3();
        D0();
        this.A = true;
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void o7(Location location) {
        if (location != null) {
            this.y = location;
        }
    }

    @Override // com.oplus.aiunit.vision.qfc
    public boolean onBackPressed() {
        g8k g8kVar = this.m;
        if (g8kVar == null) {
            return true;
        }
        if (g8kVar.getIsPause()) {
            iin.e(((Activity) this.l).getString(com.heytap.sports.R$string.sports_toast_long_press_plz));
            return true;
        }
        iin.e(((Activity) this.l).getString(com.heytap.sports.R$string.sports_toast_pause_plz));
        return true;
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void onGpsStatusChanged(int i) {
        this.l.U(i);
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void pause() {
        this.l.U(0);
        if (this.n.getSportMode() != 10) {
            j0b.a().b().I3();
            f2b.c(C, "pause | stopLocation");
        }
        this.l.T7(new a());
        this.l.N(v9k.a().getString(com.heytap.sports.R$string.sports_pace_none));
        this.B = true;
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void q() {
        g8k g8kVar = this.m;
        if (g8kVar != null) {
            g8kVar.H0(true);
        }
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void q7(int i) {
        f2b.c(C, "onPaceUpdated:" + i);
        if (this.n.getSportMode() == 1) {
            return;
        }
        this.l.N(yyk.q(i));
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void resume() {
        if (this.n.getSportMode() != 10) {
            j0b.a().b().l();
        }
        this.l.U3(new b());
        this.B = false;
    }

    @Override // com.oplus.aiunit.vision.neh
    public void s0(Object obj) {
        Intent intent = new Intent((Activity) this.l, (Class<?>) RecordDetailsActivity.class);
        intent.putExtra("EXTRA_KEY_RECORD_IS_NEW", true);
        isn.a().c((OneTimeSport) obj);
        ((Activity) this.l).startActivity(intent);
        this.l.stop();
    }

    @Override // com.oplus.aiunit.vision.qfc, com.oplus.aiunit.vision.bd1
    public void start() {
        if (this.m != null) {
            return;
        }
        this.p = heh.b().d("SPORT_BUS_TYPE_SPORT_TRACK", this);
        g8k g8kVarC0 = g8k.c0();
        this.m = g8kVarC0;
        g8kVarC0.g0(v9k.a(), this.n);
        this.m.addSportDataChangeListener(this);
        this.m.K0();
        MoveLifecycleManager.a.k(ISportLifecycle.State.START, this.n.getSportMode());
    }

    @Override // com.oplus.aiunit.vision.qfc
    public void stop() {
        if (this.m != null) {
            if (!A0()) {
                this.l.O0();
            } else {
                f2b.c(C, "stop sport");
                this.m.L0(bdl.i().j().a(), true);
            }
        }
    }

    public final void w0(double d) {
        if (d >= 100.0d) {
            this.r.setMinimumFractionDigits(1);
            this.r.setMaximumFractionDigits(1);
        } else {
            this.r.setMinimumFractionDigits(2);
            this.r.setMaximumFractionDigits(2);
        }
    }

    public final void x0(vyk vykVar) {
        int goalType = this.n.getGoalType();
        if (goalType == 0) {
            B0(this.q);
        } else {
            if (goalType != 1) {
                return;
            }
            B0(vykVar.a());
        }
    }

    public final void y0() {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance();
        this.r = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.r.setMaximumFractionDigits(2);
        this.r.setRoundingMode(RoundingMode.DOWN);
    }

    @Override // com.oplus.aiunit.vision.qfc
    public boolean z() {
        return this.B;
    }

    public final void z0(Context context) {
        int goalType = this.n.getGoalType();
        if (goalType == 0) {
            this.l.D9(context.getString(fwk.L() ? com.heytap.sports.R$string.sports_run_goal_mileage_mile_value : com.heytap.sports.R$string.sports_run_goal_mileage_value, yyk.f(fwk.c(Double.valueOf(this.n.getDoubleValue())).doubleValue())));
            B0(AudioStats.AUDIO_AMPLITUDE_NONE);
            return;
        }
        if (goalType != 1) {
            if (goalType != 2) {
                return;
            }
            this.l.D9(context.getString(com.heytap.sports.R$string.sports_run_goal_duration_value, yyk.o(((int) this.n.getLongValue()) * 60)));
            C0(0);
            return;
        }
        boolean zK = fwk.K();
        if (this.n.getSportMode() == 1) {
            this.l.D9(context.getString(zK ? com.heytap.sports.R$string.sports_walk_goal_calorie_kj_value : com.heytap.sports.R$string.sports_walk_goal_calorie_value, yyk.i((int) this.n.getDoubleValue())));
        } else {
            this.l.D9(context.getString(zK ? com.heytap.sports.R$string.sports_run_goal_calorie_kj_value : com.heytap.sports.R$string.sports_run_goal_calorie_value, yyk.i((int) this.n.getDoubleValue())));
        }
        B0(AudioStats.AUDIO_AMPLITUDE_NONE);
    }
}
