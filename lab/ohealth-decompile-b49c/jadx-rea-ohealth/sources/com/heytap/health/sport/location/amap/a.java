package com.heytap.health.sport.location.amap;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.heytap.health.sport.location.amap.LocationSource;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g0b;
import com.oplus.aiunit.vision.nza;
import com.oplus.aiunit.vision.p98;

/* loaded from: classes11.dex */
public class a extends nza {
    public Context a;
    public LocationSource.a b;
    public p98 c;
    public LocationRequest d;

    public a(Context context, LocationSource.a aVar) {
        this.a = context;
        this.b = aVar;
        this.c = g0b.a(context);
        LocationRequest locationRequest = new LocationRequest();
        this.d = locationRequest;
        locationRequest.setPriority(100);
        this.d.setInterval(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    @Override // com.oplus.aiunit.vision.nza
    public void b(LocationResult locationResult) {
        if (locationResult == null || locationResult.getLastLocation() == null) {
            f2b.v("LocationSource", "GoogleMapLocationSource onLocationResult: locationResult is null!");
            return;
        }
        Location lastLocation = locationResult.getLastLocation();
        if (lastLocation == null) {
            return;
        }
        f2b.c("LocationSource", "GoogleMapLocationSource onLocationResult location.getLatitude() = " + lastLocation.getLatitude() + ", location.getLongitude() = " + lastLocation.getLongitude() + ", location.getAccuracy() = " + lastLocation.getAccuracy());
        this.b.a(lastLocation);
    }

    public void c(int i) {
        f2b.c("GoogleMapLocationSource", "setPriority() called with: priority = [" + i + "]");
        this.d.setPriority(i);
    }

    @SuppressLint({"MissingPermission"})
    public void d() {
        f2b.o("LocationSource", "GoogleMapLocationSource startLocation");
        p98 p98Var = this.c;
        if (p98Var != null) {
            p98Var.c(this.d, this, Looper.getMainLooper());
        }
    }

    public void e() {
        f2b.o("LocationSource", "GoogleMapLocationSource stopLocation");
        p98 p98Var = this.c;
        if (p98Var != null) {
            p98Var.f(this);
        }
    }
}
