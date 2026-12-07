package com.heytap.health.sport.location.amap;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.core.content.PermissionChecker;
import androidx.media3.common.C;
import com.heytap.health.sport.location.amap.LocationSource;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes11.dex */
public class b implements LocationListener {
    public Context a;
    public LocationManager b;
    public LocationSource.a c;

    public b(Context context, LocationSource.a aVar) {
        this.a = context;
        this.c = aVar;
        this.b = (LocationManager) context.getSystemService("location");
    }

    public final boolean a() {
        return PermissionChecker.checkSelfPermission(this.a, "android.permission.ACCESS_FINE_LOCATION") == 0 && PermissionChecker.checkSelfPermission(this.a, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final boolean b() {
        boolean zIsProviderEnabled = this.b.isProviderEnabled("gps");
        f2b.o("LocationSource", "GpsLocationPresenter isGpsLocationEnable isGpsEnable = " + zIsProviderEnabled);
        return zIsProviderEnabled;
    }

    public final boolean c() {
        boolean zIsProviderEnabled = this.b.isProviderEnabled("network");
        f2b.o("LocationSource", "GpsLocationPresenter isGpsLocationEnable isNetworkEnable = " + zIsProviderEnabled);
        return zIsProviderEnabled;
    }

    public void d() {
        f2b.o("LocationSource", "GpsLocationPresenter startLocation");
        if (!a()) {
            f2b.v("LocationSource", "GpsLocationPresenter startLocation has no permission!");
            return;
        }
        this.b.removeUpdates(this);
        if (b()) {
            this.b.requestLocationUpdates("gps", C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 0.0f, this);
        } else if (c()) {
            this.b.requestLocationUpdates("network", C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 0.0f, this);
        }
    }

    public void e() {
        f2b.o("LocationSource", "GpsLocationPresenter stopLocation");
        this.b.removeUpdates(this);
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        if (location == null) {
            f2b.v("LocationSource", "GpsLocationPresenter onLocationChanged location is null");
            return;
        }
        f2b.c("LocationSource", "GpsLocationPresenter onLocationChanged location.getAccuracy() = " + location.getAccuracy() + ", location.getLatitude() = " + location.getLatitude() + ", location.getLongitude() = " + location.getLongitude());
        this.c.a(location);
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
    }
}
