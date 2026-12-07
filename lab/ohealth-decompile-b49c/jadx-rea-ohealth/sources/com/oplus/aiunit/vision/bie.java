package com.oplus.aiunit.vision;

import android.location.Location;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.a;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.sports.map.model.TrackPoint;
import com.heytap.sports.move.moving.PhoneSportTrackMapViewKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0003J!\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0016\u0010#\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u0016\u0010)\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001e¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/bie;", "", "<init>", "()V", "Lcom/google/android/gms/maps/a;", "map", "Lcom/google/android/gms/maps/MapView;", "mapView", "", "Lcom/heytap/sports/map/model/TrackPoint;", "trackPoints", "Landroid/location/Location;", "location", "", "f", "(Lcom/google/android/gms/maps/a;Lcom/google/android/gms/maps/MapView;Ljava/util/List;Landroid/location/Location;)V", "b", "Lcom/oplus/aiunit/vision/wh8;", "c", "(Lcom/google/android/gms/maps/a;Lcom/google/android/gms/maps/MapView;)Lcom/oplus/aiunit/vision/wh8;", "Lcom/google/android/gms/maps/model/LatLng;", TypedValues.AttributesType.S_TARGET, "", "pointCount", "e", "(Lcom/google/android/gms/maps/a;Lcom/google/android/gms/maps/model/LatLng;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/wh8;", "googleImpl", "", "Z", "configured", "cameraInitialized", "d", "I", "lastPointCount", "", "D", "lastLatitude", "lastLongitude", "g", "disposed", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportTrackMapView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportTrackMapView.kt\ncom/heytap/sports/move/moving/PhoneSportTrackMapRenderer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,288:1\n774#2:289\n865#2,2:290\n*S KotlinDebug\n*F\n+ 1 PhoneSportTrackMapView.kt\ncom/heytap/sports/move/moving/PhoneSportTrackMapRenderer\n*L\n217#1:289\n217#1:290,2\n*E\n"})
/* loaded from: classes7.dex */
public final class bie {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public wh8 googleImpl;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean configured;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean cameraInitialized;

    /* renamed from: d, reason: from kotlin metadata */
    public int lastPointCount;

    /* renamed from: e, reason: from kotlin metadata */
    public double lastLatitude = Double.NaN;

    /* renamed from: f, reason: from kotlin metadata */
    public double lastLongitude = Double.NaN;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean disposed;

    public static final void d(MapView mapView) {
        Object tag = mapView.getTag();
        View view = tag instanceof View ? (View) tag : null;
        if (view == null) {
            return;
        }
        mapView.removeView(view);
        mapView.setTag(null);
    }

    public final void b() {
        this.disposed = true;
        wh8 wh8Var = this.googleImpl;
        if (wh8Var != null) {
            wh8Var.o();
        }
        this.googleImpl = null;
    }

    public final wh8 c(com.google.android.gms.maps.a map, final MapView mapView) {
        if (this.configured) {
            return this.googleImpl;
        }
        wh8 wh8Var = new wh8(map);
        wh8Var.j(false);
        gyn gynVarK = map.k();
        Intrinsics.checkNotNullExpressionValue(gynVarK, "getUiSettings(...)");
        gynVarK.a(false);
        gynVarK.h(true);
        gynVarK.g(false);
        gynVarK.d(false);
        gynVarK.c(false);
        gynVarK.b(false);
        map.r(new a.p() { // from class: com.oplus.aiunit.vision.aie
            @Override // com.google.android.gms.maps.a.p
            public final void a() {
                bie.d(mapView);
            }
        });
        this.googleImpl = wh8Var;
        this.configured = true;
        f2b.o("PhoneSportTrackMapView", "phone realtime map ready");
        return wh8Var;
    }

    public final void e(com.google.android.gms.maps.a map, LatLng target, int pointCount) {
        if (target == null) {
            return;
        }
        boolean z = target.latitude == this.lastLatitude && target.longitude == this.lastLongitude;
        boolean z2 = this.cameraInitialized;
        if (z2 && z && pointCount == this.lastPointCount) {
            return;
        }
        us2 us2VarD = vs2.d(target, z2 ? map.h().zoom : 16.0f);
        Intrinsics.checkNotNullExpressionValue(us2VarD, "newLatLngZoom(...)");
        if (this.cameraInitialized) {
            map.d(us2VarD);
        } else {
            map.l(us2VarD);
        }
        this.cameraInitialized = true;
        this.lastLatitude = target.latitude;
        this.lastLongitude = target.longitude;
        this.lastPointCount = pointCount;
    }

    public final void f(@NotNull com.google.android.gms.maps.a map, @NotNull MapView mapView, @NotNull List<? extends TrackPoint> trackPoints, @Nullable Location location) {
        wh8 wh8VarC;
        LatLng latLng;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        Intrinsics.checkNotNullParameter(trackPoints, "trackPoints");
        if (this.disposed || (wh8VarC = c(map, mapView)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : trackPoints) {
            TrackPoint trackPoint = (TrackPoint) obj;
            if (PhoneSportTrackMapViewKt.F(trackPoint.getLatitude(), trackPoint.getLongitude())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            latLng = (location == null || !PhoneSportTrackMapViewKt.F(location.getLatitude(), location.getLongitude())) ? null : new LatLng(location.getLatitude(), location.getLongitude());
        } else {
            TrackPoint trackPoint2 = (TrackPoint) CollectionsKt.last((List) arrayList);
            latLng = new LatLng(trackPoint2.getLatitude(), trackPoint2.getLongitude());
        }
        if (arrayList.size() > 1) {
            wh8VarC.f(arrayList);
        } else if (latLng != null) {
            wh8VarC.e(latLng);
        }
        e(map, latLng, arrayList.size());
    }
}
