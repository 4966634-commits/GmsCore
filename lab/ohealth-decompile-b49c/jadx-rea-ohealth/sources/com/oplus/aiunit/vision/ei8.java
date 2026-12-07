package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.video.AudioStats;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.a;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.heytap.sports.map.model.TrackPoint;
import java.util.List;

/* loaded from: classes7.dex */
public class ei8 implements ys9, yfd {
    public MapView a = null;
    public as9 b;
    public com.google.android.gms.maps.a c;
    public zec d;
    public View e;

    public ei8(zec zecVar) {
        this.d = zecVar;
    }

    @Override // com.oplus.aiunit.vision.yfd
    public void b(com.google.android.gms.maps.a aVar) {
        f2b.c("GoogleMapPresenter", "onMapReady: ");
        this.c = aVar;
        wh8 wh8Var = new wh8(aVar);
        this.b = wh8Var;
        wh8Var.j(false);
        this.d.start();
        aVar.r(new a.p() { // from class: com.oplus.aiunit.vision.di8
            @Override // com.google.android.gms.maps.a.p
            public final void a() {
                this.a.c();
            }
        });
    }

    public final /* synthetic */ void c() {
        View view = this.e;
        if (view != null) {
            this.a.removeView(view);
            this.e = null;
        }
    }

    @Override // com.oplus.aiunit.vision.ys9
    public void m() {
        MapView mapView = this.a;
        if (mapView != null) {
            mapView.a(this);
            this.a.e();
        }
    }

    @Override // com.oplus.aiunit.vision.ys9
    public View n(Context context, Bundle bundle, LatLng latLng) throws NumberFormatException {
        if (latLng != null) {
            GoogleMapOptions googleMapOptions = new GoogleMapOptions();
            googleMapOptions.camera(new CameraPosition(new LatLng(latLng.latitude, latLng.longitude), 16.0f, 0.0f, 0.0f));
            this.a = new MapView(context, googleMapOptions);
        } else {
            double d = Double.parseDouble(hnh.l().u("home_rank_latitude", GLUtils.VERSION_UNKNOWN));
            double d2 = Double.parseDouble(hnh.l().u("home_rank_longtitude", GLUtils.VERSION_UNKNOWN));
            if ((d > AudioStats.AUDIO_AMPLITUDE_NONE) && (d2 > AudioStats.AUDIO_AMPLITUDE_NONE)) {
                GoogleMapOptions googleMapOptions2 = new GoogleMapOptions();
                googleMapOptions2.camera(new CameraPosition(new LatLng(d, d2), 16.0f, 0.0f, 0.0f));
                this.a = new MapView(context, googleMapOptions2);
            } else {
                this.a = new MapView(context);
            }
        }
        MapView mapView = this.a;
        int i = com.heytap.sports.R$color.sports_mapview_default_bg_color;
        mapView.setBackgroundColor(context.getColor(i));
        this.a.b(bundle);
        if (ml0.o(context)) {
            View view = new View(context);
            this.e = view;
            view.setId(View.generateViewId());
            this.e.setBackgroundColor(context.getColor(i));
            this.a.addView(this.e);
        }
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.ys9
    public void o(List<TrackPoint> list, int i, int i2, int i3, Location location) {
        if (list.size() <= 1) {
            if (this.c != null) {
                f2b.c("GoogleMapPresenter", "onNewLocation getHistoryCoordiates size=" + list.size());
                this.c.l(vs2.a(new CameraPosition(new LatLng(location.getLatitude(), location.getLongitude()), 16.0f, 0.0f, 0.0f)));
                this.b.e(new LatLng(location.getLatitude(), location.getLongitude()));
                return;
            }
            return;
        }
        if (this.c != null) {
            LatLngBounds latLngBoundsI = this.b.i(list, 0.2d);
            if (latLngBoundsI != null) {
                f2b.c("GoogleMapPresenter", "onNewLocation getHistoryCoordiates size=" + list.size());
                this.c.d(vs2.c(latLngBoundsI, i, i2, i3));
            }
            this.b.f(list);
        }
    }

    @Override // com.oplus.aiunit.vision.ys9
    public void onDestroy() {
        MapView mapView = this.a;
        if (mapView != null) {
            mapView.c();
            this.a = null;
        }
    }

    @Override // com.oplus.aiunit.vision.ys9
    public void onPause() {
        MapView mapView = this.a;
        if (mapView != null) {
            mapView.d();
        }
    }

    @Override // com.oplus.aiunit.vision.ys9
    public void onResume() {
        MapView mapView = this.a;
        if (mapView != null) {
            mapView.e();
        }
    }

    @Override // com.oplus.aiunit.vision.ys9
    public void onSaveInstanceState(Bundle bundle) {
        MapView mapView = this.a;
        if (mapView != null) {
            mapView.f(bundle);
        }
    }

    @Override // com.oplus.aiunit.vision.ys9
    public void onStop() {
        MapView mapView = this.a;
        if (mapView != null) {
            mapView.h();
        }
    }

    @Override // com.oplus.aiunit.vision.ys9
    public void p(List<TrackPoint> list, int i, int i2, int i3) {
        if (this.c != null) {
            LatLngBounds latLngBoundsI = this.b.i(list, 0.2d);
            if (latLngBoundsI != null) {
                this.c.l(vs2.c(latLngBoundsI, i, i2, i3));
            }
            this.b.h(list);
        }
    }
}
