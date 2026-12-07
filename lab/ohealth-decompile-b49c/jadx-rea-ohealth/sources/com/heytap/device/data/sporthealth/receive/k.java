package com.heytap.device.data.sporthealth.receive;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import com.heytap.health.device_data_sync.IWsportService;
import com.heytap.sportwatch.proto.GpsData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gz0;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.n1e;
import com.oplus.aiunit.vision.u1;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class k implements LocationListener {
    public final LocationManager a;
    public final Context b;
    public final String c;
    public GpsData.GpsConfig d;
    public String f;
    public OnNmeaMessageListener h;
    public Location k;
    public a l;
    public final List<GpsData.LcaDetail> e = new LinkedList();
    public int g = 0;
    public int i = 0;
    public final Handler j = new Handler(Looper.getMainLooper());
    public final Runnable m = new Runnable() { // from class: com.oplus.aiunit.vision.oza
        @Override // java.lang.Runnable
        public final void run() {
            this.i.t();
        }
    };
    public final Runnable n = new Runnable() { // from class: com.oplus.aiunit.vision.pza
        @Override // java.lang.Runnable
        public final void run() {
            this.i.o();
        }
    };
    public int o = 0;
    public final Runnable p = new Runnable() { // from class: com.oplus.aiunit.vision.qza
        @Override // java.lang.Runnable
        public final void run() {
            this.i.p();
        }
    };

    public interface a {
        void a(k kVar);
    }

    public k(String str) {
        this.c = str;
        Context contextA = jf8.a();
        this.b = contextA;
        this.a = (LocationManager) contextA.getSystemService("location");
    }

    public final void A() {
        f2b.o("LocationSession", "Update group send interval checker, interval second=" + this.d.getGroupSendInterval());
        this.j.removeCallbacks(this.p);
        this.j.postDelayed(this.p, ((long) this.d.getGroupSendInterval()) * 1000);
    }

    public void B(int i) {
        this.i = i;
        z();
    }

    public final float d(Location location) {
        if (this.k == null) {
            return 0.0f;
        }
        f2b.c("LocationSession", "calDistance location Latitude=" + location.getLatitude() + ",Longitude=" + location.getLongitude());
        return this.k.distanceTo(location);
    }

    public final boolean e(GpsData.GpsConfig gpsConfig) {
        if (gpsConfig.getInfoBitmap() == 0) {
            f2b.o("LocationSession", "Info bitmap must > 0");
            return false;
        }
        if (gpsConfig.getSendType() == 2) {
            if (gpsConfig.getGroupSendCount() == 0) {
                f2b.o("LocationSession", "Group send count must > 0");
                return false;
            }
            if (gpsConfig.getGroupSendInterval() == 0) {
                f2b.o("LocationSession", "Group send interval must > 0");
                return false;
            }
        }
        this.d = gpsConfig;
        return true;
    }

    public final void f() {
        String str;
        if (this.g != 1 || (str = this.f) == null || this.a.isProviderEnabled(str)) {
            return;
        }
        f2b.o("LocationSession", "On provider=" + this.f + " disabled, send error and stop location");
        w(3, 119003);
        y();
    }

    public final void g(Location location) {
        int infoBitmap = this.d.getInfoBitmap();
        GpsData.LcaDetail.Builder builderNewBuilder = GpsData.LcaDetail.newBuilder();
        if ((infoBitmap & 1) == 1) {
            builderNewBuilder.setTimestamp((int) (location.getTime() / 1000)).setLatitude(n(location.getLatitude())).setLongitude(n(location.getLongitude()));
        }
        if (((infoBitmap >> 1) & 1) == 1) {
            builderNewBuilder.setAccuracy((int) location.getAccuracy());
        }
        if (((infoBitmap >> 2) & 1) == 1) {
            builderNewBuilder.setAltitude((int) location.getAltitude());
        }
        if (((infoBitmap >> 3) & 1) == 1) {
            builderNewBuilder.setSpeed(location.getSpeed());
        }
        if (((infoBitmap >> 4) & 1) == 1 && this.k != null) {
            builderNewBuilder.setDistance(d(location));
        }
        if (((infoBitmap >> 6) & 1) == 1) {
            builderNewBuilder.setBearing(location.getBearing());
        }
        this.e.add(builderNewBuilder.build());
    }

    public String h() {
        return this.c;
    }

    public final String i(GpsData.GpsConfig gpsConfig) {
        int provider = gpsConfig.getProvider();
        return (provider == 1 || provider != 2) ? "gps" : "network";
    }

    public final boolean j() {
        Context contextA = jf8.a();
        boolean z = ContextCompat.checkSelfPermission(contextA, "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(contextA, "android.permission.ACCESS_COARSE_LOCATION") == 0;
        boolean z2 = ContextCompat.checkSelfPermission(contextA, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0;
        f2b.o("LocationSession", "Location permission=" + z + ",backGroundPermission =" + z2);
        return z && z2;
    }

    public final boolean k(Location location) {
        if (location.getAccuracy() >= 35.0f) {
            f2b.o("LocationSession", "Ignore location, check accuracy fail, accuracy >= 35, location=" + location);
            return false;
        }
        if (this.k == null) {
            return true;
        }
        float fD = d(location);
        double d = fD;
        if (d < 0.5d) {
            return true;
        }
        double time = (location.getTime() - this.k.getTime()) / 1000.0d;
        float f = (float) (d / time);
        f2b.o("LocationSession", "Check location speed = " + f + " interval=" + time + " distance=" + fD);
        return f < 25.0f;
    }

    public final boolean l(int i, int i2) {
        if (!m(i2)) {
            w(i, 119003);
            return false;
        }
        if (j()) {
            return true;
        }
        w(i, 119002);
        return false;
    }

    public final boolean m(int i) {
        boolean zIsProviderEnabled = this.a.isProviderEnabled("gps");
        boolean zIsProviderEnabled2 = this.a.isProviderEnabled("network");
        if (i == 1) {
            return zIsProviderEnabled;
        }
        if (i == 2) {
            return zIsProviderEnabled2;
        }
        f2b.o("LocationSession", "Location provider gps=" + zIsProviderEnabled + ", network=" + zIsProviderEnabled2);
        return zIsProviderEnabled || zIsProviderEnabled2;
    }

    public final float n(double d) {
        return ((long) (d * 1000000.0d)) / 1000000.0f;
    }

    public final /* synthetic */ void o() {
        f2b.o("LocationSession", "On location enable msg timeout, send error and stop location");
        w(2, 119006);
        y();
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        f2b.c("LocationSession", "On location changed=" + location + ",Latitude =" + location.getLatitude() + ",Longitude=" + location.getLongitude());
        this.o = 0;
        if ("gps".equals(this.f) ? k(location) : true) {
            g(location);
            this.k = new Location(location);
            if (this.d.getSendType() != 2) {
                f2b.o("LocationSession", "Send data by point type");
                u();
            } else if (this.e.size() == this.d.getGroupSendCount()) {
                f2b.o("LocationSession", "Send group data, size full, size=" + this.e.size() + ", configSize=" + this.d.getGroupSendCount());
                u();
                A();
            }
        }
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        f2b.o("LocationSession", "On provider disabled, provider=" + str + ", current use provider=" + this.f);
        f();
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        f2b.o("LocationSession", "On provider enabled, provider=" + str);
        f();
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
    }

    public final /* synthetic */ void p() {
        f2b.o("LocationSession", "On group send check");
        if (this.e.size() > 0) {
            f2b.o("LocationSession", "Send group data by interval checker");
            u();
            A();
            return;
        }
        int i = this.o + 1;
        this.o = i;
        if (i > 3) {
            f2b.o("LocationSession", "After 3 times no gps data, send error and stop location");
            w(3, 119006);
            y();
        }
    }

    public final boolean q(GpsData.GpsConfig gpsConfig) {
        String string = new StringBuffer(Integer.toBinaryString(gpsConfig.getInfoBitmap())).reverse().toString();
        boolean z = string.length() > 5 && string.charAt(5) == '1';
        f2b.o("LocationSession", "Use nmea data=" + z);
        return z;
    }

    public void r(GpsData.GpsConfig gpsConfig) {
        f2b.o("LocationSession", "On location config msg=" + n1e.a(gpsConfig));
        if (!l(1, gpsConfig.getProvider())) {
            t();
            return;
        }
        boolean zE = e(gpsConfig);
        w(1, zE ? 119005 : 119001);
        if (zE) {
            this.j.postDelayed(this.m, 10000L);
        } else {
            t();
        }
    }

    public void s(GpsData.GpsSwitch gpsSwitch) {
        this.j.removeCallbacks(this.m);
        f2b.o("LocationSession", "On location request msg=" + n1e.a(gpsSwitch));
        if (gpsSwitch.getGpsEnable() == 2) {
            f2b.o("LocationSession", "On receive stop location msg");
            y();
            return;
        }
        if (this.d == null) {
            f2b.g("LocationSession", "Gps config not set, use default");
            this.d = GpsData.GpsConfig.newBuilder().setCriteria(1).setProvider(1).setSendType(1).setSampleInterval(3).setDistanceThreshold(0).setInfoBitmap(95).setSupportOptimize(0).build();
        }
        if (!l(2, this.d.getProvider())) {
            t();
        } else {
            this.i = gpsSwitch.getTimeout() * 60;
            x(this.d);
        }
    }

    public void setOnStopListener(a aVar) {
        this.l = aVar;
    }

    public void t() {
        f2b.o("LocationSession", "Release location service, clientId=" + h());
        y();
    }

    public final void u() {
        f2b.c("LocationSession", "Send location data=" + n1e.a(this.e));
        GpsData.LocationRsp.Builder builderAddAllLocations = GpsData.LocationRsp.newBuilder().setCode(119005).addAllLocations(this.e);
        String str = this.c;
        if (str != null) {
            builderAddAllLocations.setSessionId(str);
        }
        gz0.s().K(new MessageEvent(25, 3, builderAddAllLocations.build().toByteArray()));
        this.e.clear();
    }

    public final void v(String str, long j) {
        f2b.o("LocationSession", "On NMEA data, time=" + j + ", nmea=" + str);
        GpsData.NmeaRsp.Builder code = GpsData.NmeaRsp.newBuilder().setCode(119005);
        String str2 = this.c;
        if (str2 != null) {
            code.setSessionId(str2);
        }
        code.addAllData(Collections.singletonList(GpsData.NmeaData.newBuilder().setTimestamp((int) (j / 1000)).setMessage(str).build()));
        gz0.s().K(new MessageEvent(25, 9, code.build().toByteArray()));
    }

    public final void w(int i, int i2) {
        f2b.o("LocationSession", "Send result code, cmd=" + i + ", code=" + i2);
        GpsData.GpsResultCode.Builder code = GpsData.GpsResultCode.newBuilder().setCode(i2);
        String str = this.c;
        if (str != null) {
            code.setSessionId(str);
        }
        code.setSupportBackgroundLocation(1);
        gz0.s().K(new MessageEvent(25, i, code.build().toByteArray()));
    }

    @SuppressLint({"MissingPermission"})
    public final void x(GpsData.GpsConfig gpsConfig) {
        if (this.g == 1) {
            w(2, 119005);
            z();
            f2b.o("LocationSession", "Location is started");
            return;
        }
        if (!j()) {
            f2b.o("LocationSession", "No location permission");
            w(2, 119002);
            t();
            return;
        }
        this.g = 1;
        this.f = i(this.d);
        int sampleInterval = this.d.getSampleInterval() * 1000;
        int distanceThreshold = this.d.getDistanceThreshold();
        if (this.f == null) {
            this.f = "gps";
        }
        w(2, 119005);
        f2b.o("LocationSession", "Start request location，useProvider=" + this.f + " interval=" + sampleInterval + " distance=" + distanceThreshold);
        this.a.requestLocationUpdates(this.f, (long) sampleInterval, (float) distanceThreshold, this);
        ((IWsportService) u1.c().g(IWsportService.class)).h2(true);
        if (q(gpsConfig)) {
            if (this.h == null) {
                this.h = new OnNmeaMessageListener() { // from class: com.oplus.aiunit.vision.rza
                    @Override // android.location.OnNmeaMessageListener
                    public final void onNmeaMessage(String str, long j) {
                        this.a.v(str, j);
                    }
                };
            }
            this.a.addNmeaListener(this.h);
        }
        z();
        if (gpsConfig.getSendType() == 2) {
            A();
        }
    }

    public final void y() {
        if (this.g == 1) {
            this.a.removeUpdates(this);
            this.g = 2;
        }
        OnNmeaMessageListener onNmeaMessageListener = this.h;
        if (onNmeaMessageListener != null) {
            this.a.removeNmeaListener(onNmeaMessageListener);
            this.h = null;
        }
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(this);
        }
        this.k = null;
        this.e.clear();
        this.j.removeCallbacks(this.n);
        this.j.removeCallbacks(this.p);
        ((IWsportService) u1.c().g(IWsportService.class)).h2(false);
    }

    public final void z() {
        f2b.o("LocationSession", "Update client timeout checker, timeout second=" + this.i);
        this.j.removeCallbacks(this.n);
        this.j.postDelayed(this.n, ((long) this.i) * 1000);
    }
}
