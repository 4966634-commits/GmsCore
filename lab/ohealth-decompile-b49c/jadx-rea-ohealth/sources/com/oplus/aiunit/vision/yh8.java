package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public class yh8 extends nza {
    public Context a;
    public Handler b;
    public HandlerThread c;
    public LocationRequest d;
    public a e;
    public p98 f;

    public interface a {
        void a(boolean z, Location location);
    }

    public yh8(Context context, a aVar) {
        this.a = context;
        this.e = aVar;
        this.f = g0b.a(context);
        LocationRequest locationRequest = new LocationRequest();
        this.d = locationRequest;
        locationRequest.setPriority(100);
        this.d.setInterval(1000L);
        HandlerThread handlerThread = new HandlerThread("google_location_thread");
        this.c = handlerThread;
        handlerThread.start();
        if (this.c.getLooper() == null) {
            return;
        }
        f2b.c("GoogleLocationClient", "Init GoogleLocationClient");
        this.b = new Handler(this.c.getLooper(), new Handler.Callback() { // from class: com.oplus.aiunit.vision.xh8
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.i.f(message);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.nza
    public void b(LocationResult locationResult) {
        h();
        if (locationResult == null || locationResult.getLastLocation() == null) {
            f2b.v("GoogleLocationClient", "GoogleLocationClient onLocationResult: locationResult is null!");
            g(false, null);
        } else {
            f2b.c("GoogleLocationClient", "onLocationChanged");
            g(true, locationResult.getLastLocation());
        }
    }

    public Address d(Context context, Location location) throws IOException {
        Geocoder geocoder = new Geocoder(context);
        try {
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();
            f2b.c("GoogleLocationClient", "getAddressFromLocation() latitude = " + latitude + "  longitude = " + longitude);
            List<Address> fromLocation = geocoder.getFromLocation(latitude, longitude, 1);
            if (fromLocation != null && fromLocation.size() > 0) {
                f2b.c("GoogleLocationClient", "getAddressFromLocation() addressList.size() = " + fromLocation.size());
                Address address = fromLocation.get(0);
                if (!TextUtils.isEmpty(address.getLocality())) {
                    f2b.c("GoogleLocationClient", "getAddressFromLocation() address != null");
                    return address;
                }
            }
        } catch (IOException e) {
            f2b.g("GoogleLocationClient", "getAddressFromLocation() exception = " + e.getMessage());
        }
        f2b.c("GoogleLocationClient", "getAddressFromLocation() return null");
        return null;
    }

    public String e(Address address) {
        if (address == null) {
            return "";
        }
        String subAdminArea = address.getSubAdminArea();
        return TextUtils.isEmpty(subAdminArea) ? address.getLocality() : subAdminArea;
    }

    public final /* synthetic */ boolean f(Message message) {
        f2b.c("GoogleLocationClient", "location time out");
        g(false, null);
        return true;
    }

    public final void g(boolean z, Location location) {
        a aVar = this.e;
        if (aVar != null) {
            aVar.a(z, location);
        }
    }

    public final void h() {
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void i() {
        if (this.f != null) {
            f2b.c("GoogleLocationClient", "start google location");
            Handler handler = this.b;
            handler.sendMessageDelayed(handler.obtainMessage(0), 10000L);
            this.f.c(this.d, this, this.c.getLooper());
        }
    }

    public void j() {
        f2b.c("GoogleLocationClient", "stop google location");
        p98 p98Var = this.f;
        if (p98Var != null) {
            p98Var.f(this);
        }
    }
}
