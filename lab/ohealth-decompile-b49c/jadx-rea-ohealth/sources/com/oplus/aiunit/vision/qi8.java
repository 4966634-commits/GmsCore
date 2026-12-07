package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.GnssStatus;
import android.location.LocationManager;
import com.heytap.sports.map.managers.LocatePermissionHelper;
import com.oplus.aiunit.vision.ba1;

/* loaded from: classes7.dex */
public class qi8 extends ba1 {
    public GnssStatus.Callback d;

    public class a extends GnssStatus.Callback {
        public a() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i) {
            super.onFirstFix(i);
            f2b.o("BaseGpsStatusPresenter", "GpsStatusForNPresenter onFirstFix");
            qi8.this.a();
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            super.onSatelliteStatusChanged(gnssStatus);
            f2b.o("BaseGpsStatusPresenter", "GpsStatusForNPresenter onSatelliteStatusChanged");
            qi8 qi8Var = qi8.this;
            if (qi8Var.b == null) {
                return;
            }
            if (!LocatePermissionHelper.f(qi8Var.a)) {
                f2b.o("BaseGpsStatusPresenter", "GpsStatusForNPresenter onSatelliteStatusChanged no permission!");
                return;
            }
            if (gnssStatus == null) {
                qi8.this.b(ba1.f(0));
                f2b.v("BaseGpsStatusPresenter", "GpsStatusForNPresenter onSatelliteStatusChanged status is null!");
                return;
            }
            int satelliteCount = gnssStatus.getSatelliteCount();
            int i = 0;
            for (int i2 = 0; i2 < satelliteCount; i2++) {
                if (gnssStatus.usedInFix(i2)) {
                    i++;
                }
            }
            f2b.o("BaseGpsStatusPresenter", "GpsStatusForNPresenter onSatelliteStatusChanged count = " + satelliteCount + ", inUseCount = " + i);
            qi8.this.b(ba1.f(i));
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            super.onStarted();
            f2b.c("BaseGpsStatusPresenter", "GpsStatusForNPresenter onStarted");
            qi8.this.c();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            super.onStopped();
            f2b.c("BaseGpsStatusPresenter", "GpsStatusForNPresenter onStopped");
            qi8.this.d();
        }
    }

    public qi8(Context context, ba1.a aVar) {
        super(context, aVar);
        this.d = new a();
    }

    @Override // com.oplus.aiunit.vision.ba1
    public void e() {
        g();
        if (!LocatePermissionHelper.f(this.a)) {
            f2b.o("BaseGpsStatusPresenter", "GpsStatusForNPresenter register no permission!");
            return;
        }
        f2b.o("BaseGpsStatusPresenter", "GpsStatusForNPresenter register");
        LocationManager locationManager = (LocationManager) this.a.getSystemService("location");
        this.c = locationManager;
        try {
            locationManager.registerGnssStatusCallback(this.d);
        } catch (SecurityException e) {
            f2b.p("BaseGpsStatusPresenter", e.getMessage(), e);
        }
    }

    @Override // com.oplus.aiunit.vision.ba1
    public void g() {
        if (this.c == null) {
            return;
        }
        f2b.o("BaseGpsStatusPresenter", "GpsStatusForNPresenter unregister");
        this.c.unregisterGnssStatusCallback(this.d);
        this.c = null;
    }
}
