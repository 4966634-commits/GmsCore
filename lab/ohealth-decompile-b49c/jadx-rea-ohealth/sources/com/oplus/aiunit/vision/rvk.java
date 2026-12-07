package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.RoundCap;
import com.heytap.sports.cast.realtime.SportTrackMapViewKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 (2\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0003J+\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 JK\u0010(\u001a\u0004\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J!\u0010*\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010\u0003J\u0013\u0010-\u001a\u00020\u0013*\u00020\tH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b/\u00100J5\u00102\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00109R\u0016\u0010>\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010@R\u0016\u0010B\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010=R\u0016\u0010D\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u00107R\u0016\u0010K\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010=¨\u0006L"}, d2 = {"Lcom/oplus/aiunit/vision/rvk;", "", "<init>", "()V", "Lcom/google/android/gms/maps/a;", "map", "Landroid/content/Context;", "context", "", "Lcom/oplus/aiunit/vision/h13;", "sourcePoints", "", "cameraFitToken", "mapWidthPx", "mapHeightPx", "", "g", "(Lcom/google/android/gms/maps/a;Landroid/content/Context;Ljava/util/List;III)V", "c", "Lcom/google/android/gms/maps/model/LatLng;", "segments", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/google/android/gms/maps/a;Ljava/util/List;)V", "b", "(Lcom/google/android/gms/maps/a;)V", "points", "Lcom/google/android/gms/maps/model/PolylineOptions;", "f", "(Ljava/util/List;)Lcom/google/android/gms/maps/model/PolylineOptions;", "Lcom/oplus/aiunit/vision/awk;", "endpoints", "n", "(Lcom/google/android/gms/maps/a;Landroid/content/Context;Lcom/oplus/aiunit/vision/awk;)V", "Lcom/oplus/aiunit/vision/n9b;", "marker", "position", "drawableRes", "", "anchorX", "anchorY", CmcdData.STREAM_TYPE_LIVE, "(Lcom/google/android/gms/maps/a;Landroid/content/Context;Lcom/oplus/aiunit/vision/n9b;Lcom/google/android/gms/maps/model/LatLng;IFF)Lcom/oplus/aiunit/vision/n9b;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/n9b;Landroid/content/Context;)V", "j", "k", "(Lcom/oplus/aiunit/vision/h13;)Lcom/google/android/gms/maps/model/LatLng;", "e", "(Lcom/google/android/gms/maps/a;)F", "", "d", "(Lcom/google/android/gms/maps/a;Ljava/util/List;II)Z", "", "Lcom/oplus/aiunit/vision/wqe;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "polylines", "Lcom/oplus/aiunit/vision/n9b;", "startMarker", "endPulseMarker", "endCoreMarker", "Z", "configured", "", "Ljava/lang/Long;", "lastSeq", "cameraInitialized", "I", "lastCameraFitToken", "Landroid/animation/ValueAnimator;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/animation/ValueAnimator;", "endMarkerAnimator", "Lcom/oplus/aiunit/vision/fm1;", "endMarkerFrames", "disposed", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportTrackMapView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportTrackMapView.kt\ncom/heytap/sports/cast/realtime/SportTrackMapRenderer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,492:1\n1563#2:493\n1634#2,2:494\n1563#2:496\n1634#2,3:497\n1636#2:500\n774#2:501\n865#2,2:502\n1878#2,3:504\n1869#2,2:507\n*S KotlinDebug\n*F\n+ 1 SportTrackMapView.kt\ncom/heytap/sports/cast/realtime/SportTrackMapRenderer\n*L\n229#1:493\n229#1:494,2\n232#1:496\n232#1:497,3\n229#1:500\n235#1:501\n235#1:502,2\n282#1:504,3\n460#1:507,2\n*E\n"})
/* loaded from: classes7.dex */
public final class rvk {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public n9b startMarker;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public n9b endPulseMarker;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public n9b endCoreMarker;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean configured;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Long lastSeq;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean cameraInitialized;

    /* renamed from: h, reason: from kotlin metadata */
    public int lastCameraFitToken;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator endMarkerAnimator;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean disposed;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<wqe> polylines = new ArrayList();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<fm1> endMarkerFrames = CollectionsKt.emptyList();

    public static final void i(rvk rvkVar, n9b n9bVar, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        n9bVar.d(rvkVar.endMarkerFrames.get(RangesKt.coerceIn(MathKt.roundToInt(CollectionsKt.getLastIndex(rvkVar.endMarkerFrames) * fFloatValue), (ClosedRange<Integer>) CollectionsKt.getIndices(rvkVar.endMarkerFrames))));
        n9bVar.c(0.5f - (fFloatValue * 0.5f));
    }

    public final void b(com.google.android.gms.maps.a map) {
        if (this.configured) {
            return;
        }
        map.p(1);
        map.k().g(false);
        map.k().a(false);
        map.k().h(true);
        map.k().d(false);
        map.k().e(false);
        map.k().c(false);
        map.k().b(false);
        map.m(false);
        map.s(false);
        this.configured = true;
    }

    public final void c() {
        this.disposed = true;
        j();
    }

    public final boolean d(com.google.android.gms.maps.a map, List<LatLng> points, int mapWidthPx, int mapHeightPx) {
        Object objM4889constructorimpl;
        if (points.size() < 2 || mapWidthPx <= 0 || mapHeightPx <= 0) {
            return false;
        }
        LatLngBounds.a aVarBuilder = LatLngBounds.builder();
        Iterator<T> it = points.iterator();
        while (it.hasNext()) {
            aVarBuilder.b((LatLng) it.next());
        }
        LatLngBounds latLngBoundsA = aVarBuilder.a();
        Intrinsics.checkNotNullExpressionValue(latLngBoundsA, "build(...)");
        int iMin = Math.min(180, RangesKt.coerceAtLeast((Math.min(mapWidthPx, mapHeightPx) - 1) / 2, 0));
        try {
            Result.Companion companion = Result.INSTANCE;
            map.d(vs2.c(latLngBoundsA, mapWidthPx, mapHeightPx, iMin));
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m4896isSuccessimpl(objM4889constructorimpl);
    }

    public final float e(com.google.android.gms.maps.a map) {
        if (this.cameraInitialized) {
            return map.h().zoom;
        }
        return 17.0f;
    }

    public final PolylineOptions f(List<LatLng> points) {
        PolylineOptions polylineOptions = new PolylineOptions();
        polylineOptions.addAll(points);
        polylineOptions.color(-14162584);
        polylineOptions.width(12.0f);
        polylineOptions.startCap(new RoundCap());
        polylineOptions.endCap(new RoundCap());
        polylineOptions.jointType(2);
        polylineOptions.zIndex(100.0f);
        return polylineOptions;
    }

    public final void g(@NotNull com.google.android.gms.maps.a map, @NotNull Context context, @NotNull List<CastTrackPoint> sourcePoints, int cameraFitToken, int mapWidthPx, int mapHeightPx) {
        LatLng latLng;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourcePoints, "sourcePoints");
        if (this.disposed) {
            return;
        }
        b(map);
        List<CastTrackPoint> listX = SportTrackMapViewKt.x(sourcePoints);
        SportTrackMarkerEndpoints sportTrackMarkerEndpointsY = SportTrackMapViewKt.y(listX);
        List<List<CastTrackPoint>> listA = sqn.a.a(listX);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            List<CastTrackPoint> listD = tqn.a.d((List) it.next(), 3.0d);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
            Iterator<T> it2 = listD.iterator();
            while (it2.hasNext()) {
                arrayList2.add(k((CastTrackPoint) it2.next()));
            }
            arrayList.add(arrayList2);
        }
        List<LatLng> listFlatten = CollectionsKt.flatten(arrayList);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (((List) obj).size() >= 2) {
                arrayList3.add(obj);
            }
        }
        m(map, arrayList3);
        n(map, context, sportTrackMarkerEndpointsY);
        if (listX.isEmpty()) {
            this.lastSeq = null;
            this.cameraInitialized = false;
            this.lastCameraFitToken = 0;
            return;
        }
        CastTrackPoint castTrackPoint = (CastTrackPoint) CollectionsKt.lastOrNull((List) listX);
        Long lValueOf = castTrackPoint != null ? Long.valueOf(castTrackPoint.getSeq()) : null;
        if (listFlatten.size() < 2) {
            if (lValueOf == null || Intrinsics.areEqual(lValueOf, this.lastSeq) || (latLng = (LatLng) CollectionsKt.firstOrNull((List) listFlatten)) == null) {
                return;
            }
            map.l(vs2.d(latLng, e(map)));
            this.cameraInitialized = true;
            this.lastSeq = lValueOf;
            return;
        }
        if (cameraFitToken > 0 && cameraFitToken != this.lastCameraFitToken) {
            if (d(map, listFlatten, mapWidthPx, mapHeightPx)) {
                this.cameraInitialized = true;
                this.lastCameraFitToken = cameraFitToken;
                this.lastSeq = lValueOf;
                return;
            }
            return;
        }
        if (lValueOf == null || Intrinsics.areEqual(lValueOf, this.lastSeq)) {
            return;
        }
        map.d(vs2.d((LatLng) CollectionsKt.last((List) listFlatten), e(map)));
        this.cameraInitialized = true;
        this.lastSeq = lValueOf;
    }

    public final void h(final n9b marker, Context context) {
        if (marker == null) {
            return;
        }
        j();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), com.heytap.sports.sportcast.R$drawable.sport_cast_track_end_pulse);
        if (bitmapDecodeResource == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ArrayList arrayList = new ArrayList(16);
        for (int i = 0; i < 16; i++) {
            float f = ((i / 15) * 2.0f) + 2.0f;
            arrayList.add(gm1.a(Bitmap.createScaledBitmap(bitmapDecodeResource, RangesKt.coerceAtLeast(MathKt.roundToInt(bitmapDecodeResource.getWidth() * f), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(bitmapDecodeResource.getHeight() * f), 1), true)));
        }
        this.endMarkerFrames = arrayList;
        bitmapDecodeResource.recycle();
        marker.c(0.5f);
        marker.g(true);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        valueAnimatorOfFloat.setRepeatCount(25);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.qvk
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                rvk.i(this.i, marker, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
        this.endMarkerAnimator = valueAnimatorOfFloat;
    }

    public final void j() {
        ValueAnimator valueAnimator = this.endMarkerAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.endMarkerAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.endMarkerAnimator = null;
        this.endMarkerFrames = CollectionsKt.emptyList();
    }

    public final LatLng k(CastTrackPoint castTrackPoint) {
        TrackGeoPoint trackGeoPointA = g13.a(castTrackPoint);
        return new LatLng(trackGeoPointA.getLatitude(), trackGeoPointA.getLongitude());
    }

    public final n9b l(com.google.android.gms.maps.a map, Context context, n9b marker, LatLng position, int drawableRes, float anchorX, float anchorY) {
        if (marker != null) {
            marker.e(position);
            return marker;
        }
        MarkerOptions markerOptionsPosition = new MarkerOptions().position(position);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), drawableRes);
        if (bitmapDecodeResource != null) {
            return map.a(markerOptionsPosition.icon(gm1.a(bitmapDecodeResource)).anchor(anchorX, anchorY).draggable(false).flat(false).zIndex(101.0f));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void m(com.google.android.gms.maps.a map, List<? extends List<LatLng>> segments) {
        int i = 0;
        for (Object obj : segments) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List<LatLng> list = (List) obj;
            if (i < this.polylines.size()) {
                this.polylines.get(i).f(list);
            } else {
                List<wqe> list2 = this.polylines;
                wqe wqeVarB = map.b(f(list));
                Intrinsics.checkNotNullExpressionValue(wqeVarB, "addPolyline(...)");
                list2.add(wqeVarB);
            }
            i = i2;
        }
        while (this.polylines.size() > segments.size()) {
            List<wqe> list3 = this.polylines;
            list3.remove(CollectionsKt.getLastIndex(list3)).c();
        }
    }

    public final void n(com.google.android.gms.maps.a map, Context context, SportTrackMarkerEndpoints endpoints) {
        n9b n9bVarL;
        n9b n9bVar = null;
        if (endpoints == null) {
            j();
            n9b n9bVar2 = this.startMarker;
            if (n9bVar2 != null) {
                n9bVar2.b();
            }
            n9b n9bVar3 = this.endPulseMarker;
            if (n9bVar3 != null) {
                n9bVar3.b();
            }
            n9b n9bVar4 = this.endCoreMarker;
            if (n9bVar4 != null) {
                n9bVar4.b();
            }
            this.startMarker = null;
            this.endPulseMarker = null;
            this.endCoreMarker = null;
            return;
        }
        LatLng latLngK = k(endpoints.getEnd());
        CastTrackPoint start = endpoints.getStart();
        if (start == null || (n9bVarL = l(map, context, this.startMarker, k(start), com.heytap.sports.sportcast.R$drawable.sport_cast_track_start_marker, 0.5f, 0.5f)) == null) {
            n9b n9bVar5 = this.startMarker;
            if (n9bVar5 != null) {
                n9bVar5.b();
            }
        } else {
            n9bVar = n9bVarL;
        }
        this.startMarker = n9bVar;
        n9b n9bVar6 = this.endPulseMarker;
        boolean z = n9bVar6 == null;
        this.endPulseMarker = l(map, context, n9bVar6, latLngK, com.heytap.sports.sportcast.R$drawable.sport_cast_track_end_pulse, 0.5f, 0.5f);
        this.endCoreMarker = l(map, context, this.endCoreMarker, latLngK, com.heytap.sports.sportcast.R$drawable.sport_cast_track_end_core, 0.5f, 0.5f);
        if (z) {
            h(this.endPulseMarker, context);
        }
    }
}
