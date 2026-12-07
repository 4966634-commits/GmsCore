package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.heytap.sports.map.model.TrackPoint;
import com.oplus.aiunit.vision.g8k;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;

/* loaded from: classes7.dex */
public class bfc implements yec, g8k.b {
    public zec i;
    public int j = 100;
    public int k = (int) Math.round(oth.d(v9k.a()) * 0.72d);
    public int l = oth.e(v9k.a()) - this.j;
    public g8k m;
    public int n;
    public DecimalFormat o;
    public afc p;
    public Location q;

    public bfc(zec zecVar, int i, Location location) {
        this.n = 2;
        this.i = zecVar;
        this.p = new afc(zecVar);
        this.n = i;
        this.q = location;
        O();
        f2b.o("MovementTrackPresenter", "MovementTrackPresenter mMapLocation=" + this.q);
    }

    private void O() {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance();
        this.o = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.o.setMaximumFractionDigits(2);
        this.o.setRoundingMode(RoundingMode.DOWN);
    }

    private void b(double d) {
        if (d >= 100.0d) {
            this.o.setMinimumFractionDigits(1);
            this.o.setMaximumFractionDigits(1);
        } else {
            this.o.setMinimumFractionDigits(2);
            this.o.setMaximumFractionDigits(2);
        }
    }

    @Override // com.oplus.aiunit.vision.yec
    public void A() {
        f2b.c("MovementTrackPresenter", "onActivityDestroyed");
        this.p.c();
        if (this.m != null) {
            this.m = null;
        }
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void B3(int i, vyk vykVar) {
        f2b.o("MovementTrackPresenter", "onDataChange: ");
        this.i.J0(yyk.r(i), i % 2 == 0);
        if (i >= 36000) {
            this.i.O();
        }
        if (vykVar != null) {
            b(vykVar.b());
            f2b.c("MovementTrackPresenter", this.o.format(vykVar.b()));
            this.i.Q1(this.o, Double.valueOf(vykVar.b()));
            this.i.r2(yyk.i((int) vykVar.d()));
        }
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void I9() {
        this.i.U(0);
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void J2() {
        this.i.U(0);
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void L5() {
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void Q8() {
    }

    @Override // com.oplus.aiunit.vision.yec
    public View b0(Context context, Bundle bundle) {
        g8k g8kVarC0 = g8k.c0();
        this.m = g8kVarC0;
        return this.p.a(context, bundle, g8kVarC0.getHistoryLatLng());
    }

    @Override // com.oplus.aiunit.vision.yec
    public void m() {
        this.p.b();
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void o7(Location location) {
        this.p.i(this.m.a0(), this.l, this.k, this.j, location);
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void onGpsStatusChanged(int i) {
        this.i.U(i);
    }

    @Override // com.oplus.aiunit.vision.yec
    public void onPause() {
        this.p.d();
    }

    @Override // com.oplus.aiunit.vision.yec
    public void onResume() {
        this.p.e();
    }

    @Override // com.oplus.aiunit.vision.yec
    public void onSaveInstanceState(Bundle bundle) {
        this.p.f(bundle);
    }

    @Override // com.oplus.aiunit.vision.yec
    public void onStop() {
        this.p.g();
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void q7(int i) {
        if (this.n == 2) {
            this.i.N(yyk.q(i));
        }
    }

    @Override // com.oplus.aiunit.vision.yec, com.oplus.aiunit.vision.bd1
    public void start() {
        if (this.m == null) {
            this.m = g8k.c0();
        }
        this.m.addSportDataChangeListener(this);
        b(this.m.X());
        this.i.Q1(this.o, Double.valueOf(this.m.X()));
        this.i.U(this.m.getGpsSignal());
        f2b.c("MovementTrackPresenter", this.m.getDuration() + "");
        String strR = yyk.r(this.m.getDuration());
        this.i.J0(strR, true);
        if (this.n == 2) {
            this.i.N(yyk.q(this.m.f0()));
        } else {
            this.i.r2(yyk.i((int) this.m.W()));
        }
        if (TextUtils.equals(strR, ((Context) this.i).getString(com.heytap.sports.R$string.sports_time_duration_hour_and_minute))) {
            this.i.O();
        }
        List<TrackPoint> listA0 = this.m.a0();
        u(listA0);
        f2b.c("MovementTrackPresenter", "onstart coord size = " + listA0.size() + " mMapLocation=" + this.q);
        this.p.h(listA0, this.l, this.k, this.j);
        if (this.q == null || listA0.size() >= 2) {
            return;
        }
        o7(this.q);
    }

    @Override // com.oplus.aiunit.vision.yec
    public void stop() {
        f2b.c("MovementTrackPresenter", "onstop");
        if (this.m == null) {
            this.m = g8k.c0();
        }
        this.m.removeSportDataChangeListener(this);
    }

    public final void u(List<TrackPoint> list) {
        Intent intent;
        Location location;
        if (list == null || list.size() != 0 || (intent = ((Activity) this.i).getIntent()) == null || !intent.hasExtra("EXTRA_KEY_MOVEMENT_LOCATION") || (location = (Location) intent.getParcelableExtra("EXTRA_KEY_MOVEMENT_LOCATION")) == null) {
            return;
        }
        this.m.d(location);
    }
}
