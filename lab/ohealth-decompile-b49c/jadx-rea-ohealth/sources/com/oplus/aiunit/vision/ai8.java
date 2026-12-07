package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import android.graphics.Color;
import androidx.camera.video.AudioStats;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.RoundCap;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.heytap.sports.map.model.TrackPoint;
import com.oplus.aiunit.vision.zh8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class ai8 implements zh8.b {
    public final com.google.android.gms.maps.a a;
    public zh8 e;
    public boolean g;
    public scn h;
    public n9b b = null;
    public n9b c = null;
    public n9b d = null;
    public boolean f = true;
    public final List<wqe> i = new ArrayList();

    public ai8(com.google.android.gms.maps.a aVar) {
        this.a = aVar;
    }

    @Override // com.oplus.aiunit.vision.zh8.b
    public void a(fm1 fm1Var, float f) {
        this.c.d(fm1Var);
        this.c.c(f);
    }

    public final void b(LatLng latLng, int i) {
        if ((latLng.longitude < 1.0d) || (latLng.latitude < 1.0d)) {
            return;
        }
        n9b n9bVar = this.b;
        if (n9bVar != null) {
            n9bVar.b();
            this.b = null;
        }
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.position(latLng);
        markerOptions.draggable(false);
        markerOptions.zIndex(5.0f);
        markerOptions.anchor(0.5f, 0.5f);
        markerOptions.icon(gm1.a(BitmapFactory.decodeResource(v9k.a().getResources(), i)));
        this.b = this.a.a(markerOptions);
    }

    public void c(List<TrackPoint> list) {
        if (list.size() > 1) {
            f(list);
        }
    }

    public LatLngBounds d(List<TrackPoint> list, double d) {
        if (list == null || list.size() == 0) {
            return null;
        }
        double latitude = -1000.0d;
        double latitude2 = 1000.0d;
        double longitude = 1000.0d;
        double longitude2 = -1000.0d;
        for (TrackPoint trackPoint : list) {
            LatLng location = trackPoint.getLocation();
            if (location.latitude > latitude) {
                latitude = trackPoint.getLatitude();
            }
            if (location.latitude < latitude2) {
                latitude2 = trackPoint.getLatitude();
            }
            if (location.longitude > longitude2) {
                longitude2 = trackPoint.getLongitude();
            }
            if (location.longitude < longitude) {
                longitude = trackPoint.getLongitude();
            }
        }
        if (!((latitude2 != AudioStats.AUDIO_AMPLITUDE_NONE) & (longitude != AudioStats.AUDIO_AMPLITUDE_NONE) & (latitude != AudioStats.AUDIO_AMPLITUDE_NONE)) || !(longitude2 != AudioStats.AUDIO_AMPLITUDE_NONE)) {
            return null;
        }
        f2b.c("MovementTrackPresenter", "getLatLngBounds southwestLatitude=" + latitude2 + " southwestLongitude=" + longitude + " northeastLatitude=" + latitude + " northeastLongitude=" + longitude2);
        double dAbs = Math.abs(latitude - latitude2) * d;
        return new LatLngBounds(new LatLng(latitude2 - dAbs, longitude), new LatLng(latitude - dAbs, longitude2));
    }

    public void e() {
        scn scnVar = this.h;
        if (scnVar == null) {
            this.h = this.a.c(new TileOverlayOptions().tileProvider(new jya()));
        } else {
            scnVar.a(true);
        }
    }

    public void f(List<TrackPoint> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (TrackPoint trackPoint : list) {
            if (!trackPoint.isPause()) {
                arrayList2.add(trackPoint);
            } else if (!arrayList2.isEmpty()) {
                arrayList2.add(trackPoint);
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(arrayList2);
        }
        if (!arrayList.isEmpty()) {
            List<TrackPoint> list2 = arrayList.get(0);
            if (!list2.isEmpty()) {
                TrackPoint trackPoint2 = list2.get(0);
                b(new LatLng(trackPoint2.getLatitude(), trackPoint2.getLongitude()), v8b.b());
            }
        }
        k(arrayList);
        if (arrayList.isEmpty()) {
            return;
        }
        List<TrackPoint> list3 = arrayList.get(arrayList.size() - 1);
        if (list3.isEmpty()) {
            return;
        }
        TrackPoint trackPoint3 = list3.get(list3.size() - 1);
        i(new LatLng(trackPoint3.getLatitude(), trackPoint3.getLongitude()));
    }

    public void g(boolean z) {
        this.f = z;
    }

    public void h() {
        scn scnVar = this.h;
        if (scnVar != null) {
            scnVar.a(false);
        }
    }

    public void i(LatLng latLng) {
        if (latLng == null) {
            return;
        }
        f2b.c("MovementTrackPresenter", "startBreatheAnimation");
        if (this.c == null) {
            this.c = this.a.a(new MarkerOptions().position(latLng).zIndex(1.0f).anchor(0.5f, 0.5f).icon(gm1.b(com.heytap.sports.R$drawable.sports_marker_icon_cycle)));
            this.d = this.a.a(new MarkerOptions().position(latLng).zIndex(2.0f).anchor(0.5f, 0.5f).icon(gm1.b(com.heytap.sports.R$drawable.sports_marker_icon_cycle_0)));
            zh8 zh8Var = new zh8(this);
            this.e = zh8Var;
            zh8Var.c(v8b.a());
        }
        this.c.e(latLng);
        this.d.e(latLng);
        if (!this.f || this.g) {
            return;
        }
        this.e.d();
        this.c.g(true);
        this.g = true;
    }

    public void j() {
        f2b.c("MovementTrackPresenter", "stopBreatheAnimation");
        if (this.c != null) {
            this.e.b();
            this.c.g(false);
            this.g = false;
        }
    }

    public final void k(List<List<TrackPoint>> list) {
        int i = 0;
        for (List<TrackPoint> list2 : list) {
            ArrayList arrayList = new ArrayList(list2.size());
            for (TrackPoint trackPoint : list2) {
                arrayList.add(new LatLng(trackPoint.getLocation().latitude, trackPoint.getLocation().longitude));
            }
            if (i < this.i.size()) {
                this.i.get(i).f(arrayList);
            } else {
                PolylineOptions polylineOptions = new PolylineOptions();
                polylineOptions.width(15.0f);
                polylineOptions.zIndex(999.0f);
                polylineOptions.addAll(arrayList);
                polylineOptions.color(Color.parseColor("#FF2AD181"));
                wqe wqeVarB = this.a.b(polylineOptions);
                wqeVarB.e(2);
                wqeVarB.g(new RoundCap());
                wqeVarB.d(new RoundCap());
                this.i.add(wqeVarB);
            }
            i++;
        }
        while (this.i.size() > list.size()) {
            this.i.remove(r0.size() - 1).c();
        }
    }
}
