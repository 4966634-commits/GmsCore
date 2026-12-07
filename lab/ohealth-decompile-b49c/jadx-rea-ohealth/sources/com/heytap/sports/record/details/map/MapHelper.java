package com.heytap.sports.record.details.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.a;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.sports.R$color;
import com.heytap.sports.map.base.utils.SportRecordDataFormatUtils;
import com.heytap.sports.map.model.TrackPoint;
import com.heytap.sports.record.details.map.MapHelper;
import com.oplus.aiunit.vision.as9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i05;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.nln;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pm8;
import com.oplus.aiunit.vision.v9k;
import com.oplus.aiunit.vision.vs2;
import com.oplus.aiunit.vision.wh8;
import com.oplus.aiunit.vision.yfd;
import com.oplus.aiunit.vision.zs9;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0001\u001cB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u000eJ\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u000eJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010$H\u0096@¢\u0006\u0004\b%\u0010\u001fJ#\u0010)\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&H\u0016¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\u00020\f2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b4\u0010#J\u000f\u00105\u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010\u000eJ%\u00107\u001a\u00020\f2\u0006\u00106\u001a\u00020 2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b7\u00108R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u00109\u001a\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010BR\u0014\u0010F\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010ER\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010ER\u0016\u0010I\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010JR\u001c\u0010N\u001a\n L*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010PR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010RR\u001e\u0010U\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006["}, d2 = {"Lcom/heytap/sports/record/details/map/MapHelper;", "Lcom/oplus/aiunit/vision/yfd;", "Lcom/oplus/aiunit/vision/zs9;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "f", "(Landroid/content/Context;)Landroid/view/View;", "", CmcdData.STREAM_TYPE_LIVE, "()V", "onStart", Constants.JS_ACTION_ON_RESUME, "Landroid/os/Bundle;", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onPause", "onStop", "onDestroy", "c", "d", "k", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/gms/maps/a;", "googleMap", "b", "(Lcom/google/android/gms/maps/a;)V", "Landroid/graphics/Bitmap;", "j", "", "Lcom/heytap/sports/map/model/TrackPoint;", "points", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)Ljava/util/List;", "e", "()Ljava/util/List;", "Lkotlin/Function0;", "listener", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;)V", NotificationCompat.CATEGORY_CALL, "q", "(Z)V", "t", "r", "map", "v", "(Lcom/google/android/gms/maps/a;Ljava/util/List;)V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "getOneTimeSport", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "Lcom/google/android/gms/maps/a;", "mGoogleMap", "Lcom/oplus/aiunit/vision/as9;", "Lcom/oplus/aiunit/vision/as9;", "mIGoogleMap", "Lcom/google/android/gms/maps/MapView;", "Lcom/google/android/gms/maps/MapView;", "mGoogleMapView", "", "I", "mHeight", "mWidth", "Z", "mMapHasLoaded", "Landroid/view/View;", "mLayer", "kotlin.jvm.PlatformType", "Lcom/heytap/sports/map/model/TrackPoint;", "firstPoint", "Lcom/google/android/gms/maps/model/LatLngBounds;", "Lcom/google/android/gms/maps/model/LatLngBounds;", "mBounds", "Ljava/util/List;", "mTrackPoints", "Lkotlin/jvm/functions/Function0;", "mMapLoadedListener", "Lcom/oplus/aiunit/vision/pm8;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/pm8;", "mHMapDrawer", "n", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapHelper.kt\ncom/heytap/sports/record/details/map/MapHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,296:1\n1#2:297\n*E\n"})
/* loaded from: classes7.dex */
public final class MapHelper implements yfd, zs9 {
    public static final int o = 8;
    public static float p = 18.0f;
    public static final int q = oth.a(jf8.a(), 108.0f);
    public static final int r = oth.a(jf8.a(), 28.0f);
    public static final int s = oth.a(jf8.a(), 28.0f);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public a mGoogleMap;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public as9 mIGoogleMap;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public MapView mGoogleMapView;

    /* renamed from: e, reason: from kotlin metadata */
    public final int mHeight;

    /* renamed from: f, reason: from kotlin metadata */
    public final int mWidth;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean mMapHasLoaded;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public View mLayer;

    /* renamed from: i, reason: from kotlin metadata */
    public final TrackPoint firstPoint;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public LatLngBounds mBounds;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public List<? extends TrackPoint> mTrackPoints;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> mMapLoadedListener;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public pm8 mHMapDrawer;

    public MapHelper(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
        this.mHeight = oth.a(v9k.a(), 230.0f);
        this.mWidth = oth.e(v9k.a()) - 100;
        this.firstPoint = SportRecordDataFormatUtils.j(oneTimeSport);
    }

    public static final void s(MapHelper mapHelper) {
        f2b.o("Details/Map", "GoogleMapPresenter onCameraIdle.");
        mapHelper.mMapHasLoaded = true;
    }

    public static final void u(MapHelper mapHelper, boolean z) {
        if (mapHelper.mLayer != null) {
            MapView mapView = mapHelper.mGoogleMapView;
            Intrinsics.checkNotNull(mapView);
            mapView.removeView(mapHelper.mLayer);
            mapHelper.mLayer = null;
        }
        Function0<Unit> function0 = mapHelper.mMapLoadedListener;
        if (function0 != null) {
            function0.invoke();
        }
        mapHelper.q(z);
    }

    @Override // com.oplus.aiunit.vision.zs9
    public boolean a() {
        return this.firstPoint != null;
    }

    @Override // com.oplus.aiunit.vision.yfd
    public void b(@NotNull a googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "googleMap");
        f2b.o("Details/Map", "GoogleMapPresenter onMapReady.");
        t(googleMap);
        final boolean zO = ml0.o(jf8.a());
        googleMap.r(new a.p() { // from class: com.oplus.aiunit.vision.w8b
            @Override // com.google.android.gms.maps.a.p
            public final void a() {
                MapHelper.u(this.a, zO);
            }
        });
        q(!zO);
    }

    @Override // com.oplus.aiunit.vision.zs9
    public void c() {
        as9 as9Var = this.mIGoogleMap;
        if (as9Var != null) {
            Intrinsics.checkNotNull(as9Var);
            as9Var.c();
        }
    }

    @Override // com.oplus.aiunit.vision.zs9
    public void d() {
        as9 as9Var = this.mIGoogleMap;
        if (as9Var != null) {
            Intrinsics.checkNotNull(as9Var);
            as9Var.d();
        }
    }

    @Override // com.oplus.aiunit.vision.zs9
    @Nullable
    public List<TrackPoint> e() {
        return this.mTrackPoints;
    }

    @Override // com.oplus.aiunit.vision.zs9
    @NotNull
    public View f(@Nullable Context context) {
        MapView mapView;
        if (this.firstPoint != null) {
            GoogleMapOptions googleMapOptions = new GoogleMapOptions();
            googleMapOptions.camera(new CameraPosition(new LatLng(this.firstPoint.getLatitude(), this.firstPoint.getLongitude()), 16.0f, 0.0f, 0.0f));
            Intrinsics.checkNotNull(context);
            mapView = new MapView(context, googleMapOptions);
        } else {
            Intrinsics.checkNotNull(context);
            mapView = new MapView(context);
        }
        this.mGoogleMapView = mapView;
        Intrinsics.checkNotNull(mapView);
        int i = R$color.sports_mapview_default_bg_color;
        mapView.setBackgroundColor(context.getColor(i));
        MapView mapView2 = this.mGoogleMapView;
        Intrinsics.checkNotNull(mapView2);
        mapView2.b(null);
        if (ml0.o(context)) {
            View view = new View(context);
            this.mLayer = view;
            Intrinsics.checkNotNull(view);
            view.setId(View.generateViewId());
            View view2 = this.mLayer;
            Intrinsics.checkNotNull(view2);
            view2.setBackgroundColor(context.getColor(i));
            MapView mapView3 = this.mGoogleMapView;
            Intrinsics.checkNotNull(mapView3);
            mapView3.addView(this.mLayer);
        }
        MapView mapView4 = this.mGoogleMapView;
        Intrinsics.checkNotNull(mapView4);
        return mapView4;
    }

    @Override // com.oplus.aiunit.vision.zs9
    @Nullable
    public Object g(@NotNull Continuation<? super Unit> continuation) {
        r();
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.zs9
    @NotNull
    public List<TrackPoint> h(@NotNull List<? extends TrackPoint> points) {
        Intrinsics.checkNotNullParameter(points, "points");
        f2b.o("Details/Map", "removePausePoint:" + points.size());
        if (points.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = points.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            if (!points.get(i2).isPause()) {
                i = i2;
                break;
            }
            i2++;
        }
        int size2 = points.size() - 1;
        int i3 = size2;
        while (true) {
            if (-1 >= i3) {
                break;
            }
            if (!points.get(i3).isPause()) {
                size2 = i3;
                break;
            }
            i3--;
        }
        f2b.o("Details/Map", "firstValidPoint(" + i + ")/lastValidPoint(" + size2 + ")");
        if (i <= size2) {
            int i4 = i;
            while (true) {
                if (i4 == i || i4 == size2 || !points.get(i4).isPause() || !points.get(i4 - 1).isPause() || !points.get(i4 + 1).isPause()) {
                    arrayList.add(points.get(i4));
                }
                if (i4 == size2) {
                    break;
                }
                i4++;
            }
        }
        f2b.o("Details/Map", "removePausePoint--end-" + arrayList.size() + "-");
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.zs9
    public void i(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mMapLoadedListener = listener;
    }

    @Override // com.oplus.aiunit.vision.zs9
    @Nullable
    public Object j(@NotNull Continuation<? super Bitmap> continuation) {
        if (this.mMapHasLoaded) {
            return BuildersKt.withContext(Dispatchers.getDefault(), new MapHelper$getMapScreenShot$2(this, null), continuation);
        }
        f2b.c("Details/Map", "GoogleMapPresenter shareShortMap. MapHasLoaded:false");
        return null;
    }

    @Override // com.oplus.aiunit.vision.zs9
    public void k() {
        pm8 pm8Var = this.mHMapDrawer;
        if (pm8Var != null) {
            pm8Var.h();
        }
    }

    @Override // com.oplus.aiunit.vision.zs9
    public void l() {
        f2b.o("Details/Map", "GoogleMapPresenter initMapView");
        MapView mapView = this.mGoogleMapView;
        Intrinsics.checkNotNull(mapView);
        mapView.a(this);
    }

    @Override // com.oplus.aiunit.vision.zs9
    public void onDestroy() {
        f2b.c("Details/Map", "GoogleMapPresenter onDestroy.");
        MapView mapView = this.mGoogleMapView;
        if (mapView != null) {
            Intrinsics.checkNotNull(mapView);
            mapView.c();
        }
    }

    @Override // com.oplus.aiunit.vision.zs9
    public void onPause() {
        f2b.c("Details/Map", "GoogleMapPresenter onPause.");
        MapView mapView = this.mGoogleMapView;
        if (mapView != null) {
            Intrinsics.checkNotNull(mapView);
            mapView.d();
        }
    }

    @Override // com.oplus.aiunit.vision.zs9
    public void onResume() {
        f2b.c("Details/Map", "GoogleMapPresenter onResume.");
        MapView mapView = this.mGoogleMapView;
        if (mapView != null) {
            Intrinsics.checkNotNull(mapView);
            mapView.e();
        }
    }

    @Override // com.oplus.aiunit.vision.zs9
    public void onSaveInstanceState(@Nullable Bundle outState) {
        f2b.c("Details/Map", "GoogleMapPresenter onSaveInstanceState.");
        MapView mapView = this.mGoogleMapView;
        if (mapView != null) {
            Intrinsics.checkNotNull(mapView);
            Intrinsics.checkNotNull(outState);
            mapView.f(outState);
        }
    }

    @Override // com.oplus.aiunit.vision.zs9
    public void onStart() {
        f2b.c("Details/Map", "GoogleMapPresenter onStart.");
        MapView mapView = this.mGoogleMapView;
        if (mapView != null) {
            Intrinsics.checkNotNull(mapView);
            mapView.g();
        }
    }

    @Override // com.oplus.aiunit.vision.zs9
    public void onStop() {
        f2b.c("Details/Map", "GoogleMapPresenter onStop.");
        MapView mapView = this.mGoogleMapView;
        if (mapView != null) {
            Intrinsics.checkNotNull(mapView);
            mapView.h();
        }
    }

    public final void q(boolean call) {
        List<? extends TrackPoint> list = this.mTrackPoints;
        Intrinsics.checkNotNull(list);
        if (list.isEmpty() || !call) {
            return;
        }
        a aVar = this.mGoogleMap;
        Intrinsics.checkNotNull(aVar);
        List<? extends TrackPoint> list2 = this.mTrackPoints;
        Intrinsics.checkNotNull(list2);
        v(aVar, list2);
    }

    public final void r() {
        a aVar = this.mGoogleMap;
        if (aVar == null) {
            f2b.o("Details/Map", "mGoogleMap null");
            return;
        }
        if (this.mBounds != null) {
            Intrinsics.checkNotNull(aVar);
            LatLngBounds latLngBounds = this.mBounds;
            Intrinsics.checkNotNull(latLngBounds);
            aVar.l(vs2.c(latLngBounds, this.mWidth, this.mHeight, 100));
            a aVar2 = this.mGoogleMap;
            Intrinsics.checkNotNull(aVar2);
            aVar2.setOnCameraIdleListener(new a.d() { // from class: com.oplus.aiunit.vision.x8b
                @Override // com.google.android.gms.maps.a.d
                public final void a() {
                    MapHelper.s(this.a);
                }
            });
        }
        a aVar3 = this.mGoogleMap;
        Intrinsics.checkNotNull(aVar3);
        float f = aVar3.h().zoom;
        a aVar4 = this.mGoogleMap;
        Intrinsics.checkNotNull(aVar4);
        if (f == aVar4.i()) {
            a aVar5 = this.mGoogleMap;
            Intrinsics.checkNotNull(aVar5);
            aVar5.l(vs2.e(18.5f));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(a googleMap) {
        this.mIGoogleMap = new wh8(googleMap);
        this.mGoogleMap = googleMap;
        Intrinsics.checkNotNull(googleMap);
        googleMap.k().a(true);
        a aVar = this.mGoogleMap;
        Intrinsics.checkNotNull(aVar);
        aVar.k().f(true);
        as9 as9Var = this.mIGoogleMap;
        Intrinsics.checkNotNull(as9Var);
        as9Var.j(true);
        as9 as9Var2 = this.mIGoogleMap;
        Intrinsics.checkNotNull(as9Var2);
        as9Var2.g(false);
        List<TrackPoint> listF = SportRecordDataFormatUtils.f(this.oneTimeSport);
        Intrinsics.checkNotNullExpressionValue(listF, "getTrackListFromData(...)");
        List<TrackPoint> listH = h(listF);
        this.mTrackPoints = listH;
        f2b.c("Details/Map", "GoogleMapPresenter initGoogleMap list.size() = " + (listH != null ? Integer.valueOf(listH.size()) : null));
        as9 as9Var3 = this.mIGoogleMap;
        Intrinsics.checkNotNull(as9Var3);
        this.mBounds = as9Var3.i(this.mTrackPoints, 0.3d);
        r();
    }

    public final void v(a map, List<? extends TrackPoint> points) {
        Integer fatMode;
        i05 i05Var = new i05();
        TrackMetaData trackMetaData = (TrackMetaData) nk8.a(this.oneTimeSport.getMetaData(), TrackMetaData.class);
        int totalDistance = trackMetaData.getTotalDistance();
        RunExtra runExtra = (RunExtra) nk8.a(trackMetaData.getRunExtra(), RunExtra.class);
        boolean z = (runExtra == null || (fatMode = runExtra.getFatMode()) == null || fatMode.intValue() != 1) ? false : true;
        new nln(i05Var, 2, totalDistance, z).b(points);
        pm8 pm8Var = new pm8(map, i05Var, this.oneTimeSport.getSportMode(), z);
        pm8Var.j();
        this.mHMapDrawer = pm8Var;
    }
}
