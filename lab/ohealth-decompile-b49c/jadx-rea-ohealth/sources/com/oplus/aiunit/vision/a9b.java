package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.map.model.TrackPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 '2\u00020\u0001:\u0003\u001b\u000b\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00152\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0016\u0010$\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0016\u0010&\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010!¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/a9b;", "", "<init>", "()V", "", "viewWidth", "viewHeight", "", "strokeWidth", "lineColor", "Landroid/graphics/Bitmap;", "c", "(IIFI)Landroid/graphics/Bitmap;", "", "Lcom/heytap/sports/map/model/TrackPoint;", "tracks", "", "d", "(Ljava/util/List;)Z", Name.LENGTH, "viewLength", "Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FF)Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/a9b$b;", "var0", "var1", "b", "(Lcom/oplus/aiunit/vision/a9b$b;Lcom/oplus/aiunit/vision/a9b$b;)F", "", "Lcom/oplus/aiunit/vision/a9b$c;", "Ljava/util/List;", "xyList", UserInfo.SEX_FEMALE, "xPointLeft", "xPointRight", "yPointTop", "e", "yPointBottom", "f", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapTracksBitmap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapTracksBitmap.kt\ncom/heytap/sports/map/modules/map/MapTracksBitmap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n1563#2:256\n1634#2,3:257\n*S KotlinDebug\n*F\n+ 1 MapTracksBitmap.kt\ncom/heytap/sports/map/modules/map/MapTracksBitmap\n*L\n165#1:256\n165#1:257,3\n*E\n"})
/* loaded from: classes7.dex */
public final class a9b {
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<XY> xyList = new ArrayList();

    /* renamed from: b, reason: from kotlin metadata */
    public float xPointLeft;

    /* renamed from: c, reason: from kotlin metadata */
    public float xPointRight;

    /* renamed from: d, reason: from kotlin metadata */
    public float yPointTop;

    /* renamed from: e, reason: from kotlin metadata */
    public float yPointBottom;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/a9b$b;", "", "", "lat", "lng", "", "pause", "<init>", "(DDZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "D", "()D", "setLat", "(D)V", "b", "setLng", "c", "Z", "()Z", "setPause", "(Z)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.a9b$b, reason: from toString */
    public static final /* data */ class Point {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public double lat;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public double lng;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public boolean pause;

        public Point() {
            this(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, false, 7, null);
        }

        /* renamed from: a, reason: from getter */
        public final double getLat() {
            return this.lat;
        }

        /* renamed from: b, reason: from getter */
        public final double getLng() {
            return this.lng;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getPause() {
            return this.pause;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Point)) {
                return false;
            }
            Point point = (Point) other;
            return Double.compare(this.lat, point.lat) == 0 && Double.compare(this.lng, point.lng) == 0 && this.pause == point.pause;
        }

        public int hashCode() {
            return (((Double.hashCode(this.lat) * 31) + Double.hashCode(this.lng)) * 31) + Boolean.hashCode(this.pause);
        }

        @NotNull
        public String toString() {
            return "Point(lat=" + this.lat + ", lng=" + this.lng + ", pause=" + this.pause + ")";
        }

        public Point(double d, double d2, boolean z) {
            this.lat = d;
            this.lng = d2;
            this.pause = z;
        }

        public /* synthetic */ Point(double d, double d2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0d : d, (i & 2) != 0 ? 0.0d : d2, (i & 4) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0012\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/a9b$c;", "", "", "x", "y", "", "pause", "<init>", "(FFZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "b", "()F", "setX", "(F)V", "c", "setY", "Z", "()Z", "setPause", "(Z)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.a9b$c, reason: from toString */
    public static final /* data */ class XY {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public float x;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public float y;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public boolean pause;

        public XY() {
            this(0.0f, 0.0f, false, 7, null);
        }

        /* renamed from: a, reason: from getter */
        public final boolean getPause() {
            return this.pause;
        }

        /* renamed from: b, reason: from getter */
        public final float getX() {
            return this.x;
        }

        /* renamed from: c, reason: from getter */
        public final float getY() {
            return this.y;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof XY)) {
                return false;
            }
            XY xy = (XY) other;
            return Float.compare(this.x, xy.x) == 0 && Float.compare(this.y, xy.y) == 0 && this.pause == xy.pause;
        }

        public int hashCode() {
            return (((Float.hashCode(this.x) * 31) + Float.hashCode(this.y)) * 31) + Boolean.hashCode(this.pause);
        }

        @NotNull
        public String toString() {
            return "XY(x=" + this.x + ", y=" + this.y + ", pause=" + this.pause + ")";
        }

        public XY(float f, float f2, boolean z) {
            this.x = f;
            this.y = f2;
            this.pause = z;
        }

        public /* synthetic */ XY(float f, float f2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? false : z);
        }
    }

    public final Pair<Float, Float> a(float length, float viewLength) {
        float f = viewLength / length;
        return new Pair<>(Float.valueOf(length * f), Float.valueOf(f));
    }

    public final float b(Point var0, Point var1) {
        if (var0 == null || var1 == null) {
            return 0.0f;
        }
        try {
            double lng = var0.getLng();
            double d = lng * 0.01745329251994329d;
            double lat = var0.getLat() * 0.01745329251994329d;
            double lng2 = var1.getLng() * 0.01745329251994329d;
            double lat2 = var1.getLat() * 0.01745329251994329d;
            double dSin = Math.sin(d);
            double dSin2 = Math.sin(lat);
            double dCos = Math.cos(d);
            double dCos2 = Math.cos(lat);
            double dSin3 = Math.sin(lng2);
            double dSin4 = Math.sin(lat2);
            double dCos3 = Math.cos(lng2);
            double dCos4 = Math.cos(lat2);
            double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
            double[] dArr2 = {dCos3 * dCos4, dCos4 * dSin3, dSin4};
            double d2 = dArr[0];
            double d3 = dArr2[0];
            double d4 = (d2 - d3) * (d2 - d3);
            double d5 = dArr[1];
            double d6 = dArr2[1];
            double d7 = d4 + ((d5 - d6) * (d5 - d6));
            double d8 = dArr[2];
            double d9 = dArr2[2];
            return (float) (Math.asin(Math.sqrt(d7 + ((d8 - d9) * (d8 - d9))) / 2.0d) * 1.27420015798544E7d);
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    @NotNull
    public final Bitmap c(int viewWidth, int viewHeight, float strokeWidth, int lineColor) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        Path path = new Path();
        paint.setColor(lineColor);
        paint.setStrokeWidth(strokeWidth);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewWidth, viewHeight, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        f2b.o("MapTracksBitmap", "onDraw");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.xyList);
        if (arrayList.size() == 0) {
            return bitmapCreateBitmap;
        }
        f2b.o("MapTracksBitmap", "xyListLocal.size: " + arrayList.size());
        if (this.xPointLeft == this.xPointRight || this.yPointTop == this.yPointBottom) {
            f2b.g("MapTracksBitmap", "onDraw: pathWidth or pathHeight is 0, params error");
            arrayList.clear();
            return bitmapCreateBitmap;
        }
        path.reset();
        f2b.o("MapTracksBitmap", "x_point_left: " + this.xPointLeft);
        f2b.o("MapTracksBitmap", "x_point_right: " + this.xPointRight);
        f2b.o("MapTracksBitmap", "y_point_top: " + this.yPointTop);
        f2b.o("MapTracksBitmap", "y_point_bottom: " + this.yPointBottom);
        float f = (float) viewWidth;
        Pair<Float, Float> pairA = a(this.xPointRight - this.xPointLeft, f);
        float f2 = (float) viewHeight;
        Pair<Float, Float> pairA2 = a(this.yPointBottom - this.yPointTop, f2);
        float fFloatValue = pairA.getFirst().floatValue();
        float fFloatValue2 = pairA.getSecond().floatValue();
        float fFloatValue3 = pairA2.getFirst().floatValue();
        float fFloatValue4 = pairA2.getSecond().floatValue();
        float fCoerceAtMost = RangesKt.coerceAtMost(fFloatValue2, fFloatValue4);
        f2b.o("MapTracksBitmap", "scaleNumX: " + fFloatValue2 + " **** scaleNumY: " + fFloatValue4);
        f2b.o("MapTracksBitmap", "view_width: " + viewWidth + " **** view_height: " + viewHeight);
        f2b.o("MapTracksBitmap", "path_width: " + fFloatValue + " **** path_height: " + fFloatValue3);
        float f3 = f / 2.0f;
        float f4 = f2 / 2.0f;
        f2b.c("MapTracksBitmap", "px: " + f3 + ", py: " + f4);
        canvas.scale(0.7f, 0.7f, f3, f4);
        float f5 = (float) 2;
        float f6 = (fFloatValue / f5) - (((this.xPointRight + this.xPointLeft) / f5) * fCoerceAtMost);
        float f7 = (fFloatValue3 / f5) - (((this.yPointTop + this.yPointBottom) / f5) * fCoerceAtMost);
        f2b.o("MapTracksBitmap", "onePointX: " + f6 + ", onePointY: " + f7);
        f2b.o("MapTracksBitmap", "xyListLocal.get(0).x: " + ((XY) arrayList.get(0)).getX() + ", xyListLocal.get(0).y: " + ((XY) arrayList.get(0)).getY());
        canvas.translate(f6, f7);
        try {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                XY xy = (XY) arrayList.get(i);
                XY xy2 = (XY) CollectionsKt.getOrNull(arrayList, i - 1);
                Boolean boolValueOf = xy2 != null ? Boolean.valueOf(xy2.getPause()) : null;
                if (xy == null) {
                    f2b.g("MapTracksBitmap", "list data error, index is " + i);
                } else if (!xy.getPause() && !Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    path.moveTo(xy.getX() * fCoerceAtMost, xy.getY() * fCoerceAtMost);
                } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    path.lineTo(xy.getX() * fCoerceAtMost, xy.getY() * fCoerceAtMost);
                }
            }
        } catch (Exception e) {
            f2b.g("MapTracksBitmap", "onDraw error: " + e);
        }
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    public final synchronized boolean d(@NotNull List<? extends TrackPoint> tracks) {
        try {
            Intrinsics.checkNotNullParameter(tracks, "tracks");
            List<? extends TrackPoint> list = tracks;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (TrackPoint trackPoint : list) {
                arrayList.add(new Point(trackPoint.getLatitude(), trackPoint.getLongitude(), trackPoint.isPause()));
            }
            f2b.o("MapTracksBitmap", "setData pointList size: " + arrayList.size());
            this.xyList.clear();
            Point point = new Point(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, false, 7, null);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (i == 0) {
                    point = new Point(((Point) arrayList.get(i)).getLat(), ((Point) arrayList.get(i)).getLng(), false, 4, null);
                }
                Point point2 = new Point(((Point) arrayList.get(i)).getLat(), point.getLng(), false, 4, null);
                Point point3 = new Point(point.getLat(), ((Point) arrayList.get(i)).getLng(), false, 4, null);
                float fB = b(point, point3);
                float fB2 = b(point, point2);
                if (point.getLng() > point3.getLng()) {
                    fB = 0 - fB;
                }
                if (point.getLat() < point2.getLat()) {
                    fB2 = 0 - fB2;
                }
                float f = fB / 1000.0f;
                float f2 = fB2 / 1000.0f;
                if (this.xPointLeft > f) {
                    this.xPointLeft = f;
                }
                if (this.xPointRight < f) {
                    this.xPointRight = f;
                }
                if (this.yPointTop > f2) {
                    this.yPointTop = f2;
                }
                if (this.yPointBottom < f2) {
                    this.yPointBottom = f2;
                }
                this.xyList.add(new XY(f, f2, ((Point) arrayList.get(i)).getPause()));
            }
            if (this.xPointLeft != this.xPointRight && this.yPointTop != this.yPointBottom) {
                f2b.o("MapTracksBitmap", "setData end");
                return true;
            }
            f2b.g("MapTracksBitmap", "setAndCheckData: pathWidth or pathHeight is 0, params error");
            this.xyList.clear();
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }
}
