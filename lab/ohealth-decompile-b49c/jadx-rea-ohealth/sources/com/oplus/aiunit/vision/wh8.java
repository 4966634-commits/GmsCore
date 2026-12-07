package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.camera.core.processing.util.GLUtils;
import com.google.android.gms.maps.b;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.heytap.sports.R$raw;
import com.heytap.sports.map.model.TrackPoint;
import com.oplus.aiunit.vision.zh8;
import java.util.List;

/* loaded from: classes7.dex */
public class wh8 implements as9, com.google.android.gms.maps.b {
    public com.google.android.gms.maps.a a;
    public ai8 b;
    public n9b d;
    public boolean f;
    public zh8 g;
    public b.a h;
    public MapStyleOptions i;
    public MapStyleOptions j;
    public boolean c = true;
    public n9b e = null;

    public class a implements zh8.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zh8.b
        public void a(fm1 fm1Var, float f) {
            wh8.this.e.d(fm1Var);
            wh8.this.e.c(f);
        }
    }

    public wh8(com.google.android.gms.maps.a aVar) {
        this.a = aVar;
        this.b = new ai8(aVar);
    }

    @Override // com.google.android.gms.maps.b
    public void activate(b.a aVar) {
        this.h = aVar;
    }

    public final LatLng b() {
        return new LatLng(Double.parseDouble(hnh.l().u("home_rank_latitude", GLUtils.VERSION_UNKNOWN)), Double.parseDouble(hnh.l().u("home_rank_longtitude", GLUtils.VERSION_UNKNOWN)));
    }

    @Override // com.oplus.aiunit.vision.as9
    public void c() {
        this.b.h();
        if (this.i == null) {
            this.i = l();
        }
        this.a.o(this.i);
    }

    @Override // com.oplus.aiunit.vision.as9
    public void d() {
        this.b.e();
        if (this.j == null) {
            this.j = MapStyleOptions.loadRawResourceStyle(v9k.a(), R$raw.sports_mapstyle_hide_all);
        }
        this.a.o(this.j);
    }

    @Override // com.google.android.gms.maps.b
    public void deactivate() {
        this.h = null;
    }

    @Override // com.oplus.aiunit.vision.as9
    public void e(LatLng latLng) {
        this.b.i(latLng);
    }

    @Override // com.oplus.aiunit.vision.as9
    public void f(List<TrackPoint> list) {
        this.b.c(list);
    }

    @Override // com.oplus.aiunit.vision.as9
    public void g(boolean z) {
        this.b.g(z);
    }

    @Override // com.oplus.aiunit.vision.as9
    public void h(List<TrackPoint> list) {
        this.b.f(list);
    }

    @Override // com.oplus.aiunit.vision.as9
    public LatLngBounds i(List<TrackPoint> list, double d) {
        return this.b.d(list, d);
    }

    @Override // com.oplus.aiunit.vision.as9
    public void j(boolean z) {
        this.c = z;
        this.a.n(this);
        this.a.q(false);
        this.a.s(false);
        this.a.m(false);
        MapStyleOptions mapStyleOptionsL = l();
        this.i = mapStyleOptionsL;
        this.a.o(mapStyleOptionsL);
        gyn gynVarK = this.a.k();
        gynVarK.b(false);
        gynVarK.e(false);
        this.a.d(vs2.e(16.0f));
        if (this.c) {
            LatLng latLngB = b();
            MarkerOptions markerOptionsIcon = new MarkerOptions().zIndex(1.0f).anchor(0.5f, 0.5f).icon(gm1.b(com.heytap.sports.R$drawable.sports_marker_icon_cycle));
            markerOptionsIcon.position(latLngB);
            n9b n9bVarA = this.a.a(markerOptionsIcon);
            this.e = n9bVarA;
            n9bVarA.f(v8b.a());
            MarkerOptions markerOptionsIcon2 = new MarkerOptions().zIndex(2.0f).anchor(0.5f, 0.5f).icon(gm1.b(com.heytap.sports.R$drawable.sports_marker_icon_cycle_0));
            markerOptionsIcon2.position(latLngB);
            this.d = this.a.a(markerOptionsIcon2);
            m();
            n();
        }
    }

    public final void k() {
        zh8 zh8Var = this.g;
        if (zh8Var != null) {
            zh8Var.d();
            this.e.g(true);
        }
    }

    public final MapStyleOptions l() {
        return ml0.o(v9k.a()) ? MapStyleOptions.loadRawResourceStyle(v9k.a(), R$raw.sports_mapstyle_dark) : MapStyleOptions.loadRawResourceStyle(v9k.a(), R$raw.sports_mapstyle_grayscale);
    }

    public final void m() {
        if (this.e.a() instanceof Bitmap) {
            Bitmap bitmap = (Bitmap) this.e.a();
            zh8 zh8Var = new zh8(new a());
            this.g = zh8Var;
            zh8Var.c(bitmap);
        }
    }

    public void n() {
        if (this.c && !this.f) {
            this.f = true;
            k();
        }
    }

    public void o() {
        this.b.j();
        if (this.c && this.f) {
            this.f = false;
            p();
        }
    }

    public final void p() {
        zh8 zh8Var = this.g;
        if (zh8Var != null) {
            zh8Var.b();
        }
        this.e.g(false);
    }
}
