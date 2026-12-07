package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.sports.map.model.TrackPoint;
import java.util.List;

/* loaded from: classes7.dex */
public class afc {
    public zec a;
    public ys9 b;

    public afc(zec zecVar) {
        this.a = zecVar;
        this.b = new ei8(zecVar);
    }

    public View a(Context context, Bundle bundle, LatLng latLng) {
        return this.b.n(context, bundle, latLng);
    }

    public void b() {
        this.b.m();
    }

    public void c() {
        this.b.onDestroy();
    }

    public void d() {
        this.b.onPause();
    }

    public void e() {
        this.b.onResume();
    }

    public void f(Bundle bundle) {
        this.b.onSaveInstanceState(bundle);
    }

    public void g() {
        this.b.onStop();
    }

    public void h(List<TrackPoint> list, int i, int i2, int i3) {
        this.b.p(list, i, i2, i3);
    }

    public void i(List<TrackPoint> list, int i, int i2, int i3, Location location) {
        this.b.o(list, i, i2, i3, location);
    }
}
