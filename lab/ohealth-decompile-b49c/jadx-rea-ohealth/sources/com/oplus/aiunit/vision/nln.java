package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.sports.R$array;
import com.heytap.sports.map.model.TrackPoint;
import com.oplus.aiunit.vision.kln;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001\u0016B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u0016\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u000f*\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u000f*\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/nln;", "", "Lcom/oplus/aiunit/vision/i05;", "mDataSet", "", "sportMode", "", "mIndexDistance", "", "fatMode", "<init>", "(Lcom/oplus/aiunit/vision/i05;IDZ)V", "", "Lcom/heytap/sports/map/model/TrackPoint;", "trackPoints", "", "b", "(Ljava/util/List;)V", "", "latLngIndexDisMap", "", "speedList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Ljava/util/Map;Ljava/util/List;)I", "c", "(Lcom/oplus/aiunit/vision/i05;)V", "lineMaxCount", "e", "(Lcom/oplus/aiunit/vision/i05;I)V", "Lcom/oplus/aiunit/vision/i05;", "I", "D", "d", "Z", "", "[I", "mTrackColors", "f", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTraceSegment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TraceSegment.kt\ncom/heytap/sports/map/modules/map/TraceSegment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,297:1\n1#2:298\n1878#3,3:299\n*S KotlinDebug\n*F\n+ 1 TraceSegment.kt\ncom/heytap/sports/map/modules/map/TraceSegment\n*L\n213#1:299,3\n*E\n"})
/* loaded from: classes7.dex */
public final class nln {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final i05 mDataSet;

    /* renamed from: b, reason: from kotlin metadata */
    public final int sportMode;

    /* renamed from: c, reason: from kotlin metadata */
    public double mIndexDistance;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean fatMode;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final int[] mTrackColors;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/nln$a;", "", "<init>", "()V", "", "Landroid/graphics/Bitmap;", "milesBitmap", "", DataCollection.COUNT, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;I)V", "", "TAG", "Ljava/lang/String;", "DPI", "I", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.nln$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull List<Bitmap> milesBitmap, int count) {
            Intrinsics.checkNotNullParameter(milesBitmap, "milesBitmap");
            Paint paint = new Paint(1);
            paint.setColor(SupportMenu.CATEGORY_MASK);
            paint.setTextSize(32.0f);
            paint.setTextAlign(Paint.Align.CENTER);
            Rect rect = new Rect();
            int i = 0;
            paint.getTextBounds("1", 0, 1, rect);
            int iHeight = rect.height();
            Canvas canvas = new Canvas();
            while (i < count) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(60, 60, Bitmap.Config.ARGB_8888);
                milesBitmap.add(bitmapCreateBitmap);
                canvas.setBitmap(bitmapCreateBitmap);
                float f = 60 / 2.0f;
                paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                Paint.Style style = Paint.Style.FILL;
                paint.setStyle(style);
                canvas.drawCircle(f, f, f, paint);
                paint.setStyle(Paint.Style.STROKE);
                paint.setColor(-1);
                paint.setStrokeWidth(4.0f);
                canvas.drawCircle(f, f, f - 2.0f, paint);
                paint.setStyle(style);
                i++;
                canvas.drawText(String.valueOf(i), canvas.getWidth() / 2.0f, (canvas.getHeight() / 2.0f) + (iHeight / 2.0f), paint);
            }
        }

        public Companion() {
        }
    }

    public nln(@NotNull i05 mDataSet, int i, double d, boolean z) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mDataSet, "mDataSet");
        this.mDataSet = mDataSet;
        this.sportMode = i;
        this.mIndexDistance = d;
        this.fatMode = z;
        String[] stringArray = jf8.a().getResources().getStringArray(R$array.sports_speed_tips_color);
        int length = stringArray.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = Color.parseColor(stringArray[i2]);
        }
        this.mTrackColors = iArr;
    }

    public static final void d(int i, i05 i05Var, Ref.ObjectRef<List<LatLng>> objectRef, nln nlnVar, Ref.ObjectRef<List<Integer>> objectRef2) {
        if (i < i05Var.c().size() && i < i05Var.f().size()) {
            objectRef.element.add(i05Var.c().get(i));
            kln.Companion companion = kln.INSTANCE;
            int iE = nlnVar.fatMode ? companion.e(i, i05Var.f().size()) : (!companion.f(nlnVar.sportMode) || i05Var.f().get(i).doubleValue() <= AudioStats.AUDIO_AMPLITUDE_NONE) ? nlnVar.mTrackColors[0] : companion.d(nlnVar.sportMode, i05Var.f().get(i).doubleValue(), nlnVar.mTrackColors);
            List<Integer> list = objectRef2.element;
            if (!i05Var.g().get(i).booleanValue()) {
                iE = 13421772;
            }
            list.add(Integer.valueOf(iE));
            return;
        }
        f2b.o("TraceSegment", "add LatLng err:i-" + i + " latLngList-" + i05Var.c().size() + " speedList-" + i05Var.f().size());
    }

    public static /* synthetic */ void f(nln nlnVar, i05 i05Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 20;
        }
        nlnVar.e(i05Var, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa A[LOOP:1: B:33:0x00f8->B:34:0x00fa, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(List<? extends TrackPoint> trackPoints, Map<Integer, Double> latLngIndexDisMap, List<Double> speedList) {
        double d;
        int i;
        List<? extends TrackPoint> list = trackPoints;
        int size = list.size();
        LatLng latLng = null;
        TrackPoint trackPoint = null;
        TrackPoint trackPoint2 = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
        long j = 0;
        double d3 = AudioStats.AUDIO_AMPLITUDE_NONE;
        while (i2 < size) {
            TrackPoint trackPoint3 = list.get(i2);
            TrackPoint trackPoint4 = trackPoint3;
            int i5 = size;
            LatLng latLng2 = new LatLng(trackPoint4.getLocation().latitude, trackPoint4.getLocation().longitude);
            this.mDataSet.c().add(latLng2);
            this.mDataSet.g().add(Boolean.valueOf(!trackPoint4.isPause()));
            if (latLng != null) {
                double dA = j9o.a.a(latLng2.latitude, latLng2.longitude, latLng.latitude, latLng.longitude);
                if (dA >= 50.0d) {
                    f2b.o("TraceSegment", "index: " + i2 + " -- distance: " + dA);
                    this.mDataSet.g().set(CollectionsKt.getLastIndex(this.mDataSet.g()), Boolean.FALSE);
                }
                i05 i05Var = this.mDataSet;
                i05Var.j(i05Var.getTotalDistance() + dA);
                d2 += dA;
                i4++;
                long timeStamp = trackPoint == null ? 0L : j + (trackPoint4.getTimeStamp() - trackPoint.getTimeStamp());
                if (i4 != 10 && i2 != trackPoints.size() - 1) {
                    j = timeStamp;
                } else if (d2 == AudioStats.AUDIO_AMPLITUDE_NONE) {
                    d = 0.0d;
                    if (d != AudioStats.AUDIO_AMPLITUDE_NONE || d > 1800.0d) {
                        d = 1800.0d;
                    }
                    for (i = 0; i < i4; i++) {
                        speedList.add(Double.valueOf(d));
                    }
                    d2 = 0.0d;
                    i4 = 0;
                    j = 0;
                } else {
                    d = timeStamp / d2;
                    if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
                    }
                    if (d != AudioStats.AUDIO_AMPLITUDE_NONE) {
                        d = 1800.0d;
                        while (i < i4) {
                        }
                        d2 = 0.0d;
                        i4 = 0;
                        j = 0;
                    }
                }
                TrackPoint trackPoint5 = trackPoint;
                if (trackPoint5 == null || !trackPoint5.isPause() || (trackPoint2 != null && !trackPoint2.isPause())) {
                    d3 += dA;
                    latLngIndexDisMap.put(Integer.valueOf(i2), Double.valueOf(d3));
                    i3 = i2;
                }
            }
            i2++;
            list = trackPoints;
            latLng = latLng2;
            trackPoint2 = trackPoint;
            trackPoint = trackPoint3;
            size = i5;
        }
        return i3;
    }

    public final void b(@NotNull List<? extends TrackPoint> trackPoints) {
        String str;
        boolean z;
        int i;
        char c;
        String str2;
        float f;
        Intrinsics.checkNotNullParameter(trackPoints, "trackPoints");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        int iA = a(trackPoints, linkedHashMap, arrayList);
        if (iA == 0) {
            return;
        }
        String str3 = "TraceSegment";
        if (this.mIndexDistance > AudioStats.AUDIO_AMPLITUDE_NONE) {
            Double d = linkedHashMap.get(Integer.valueOf(iA));
            Intrinsics.checkNotNull(d);
            double dDoubleValue = d.doubleValue();
            double d2 = this.mIndexDistance;
            double d3 = dDoubleValue / d2;
            char c2 = 1000;
            double d4 = 1000;
            int i2 = (int) (d2 / d4);
            Double d5 = linkedHashMap.get(Integer.valueOf(iA));
            Intrinsics.checkNotNull(d5);
            int iDoubleValue = (int) (d5.doubleValue() / d4);
            int size = this.mDataSet.c().size();
            int i3 = 0;
            int i4 = 1;
            while (i3 < size) {
                z = true;
                if (linkedHashMap.containsKey(Integer.valueOf(i3))) {
                    if (i4 <= iDoubleValue || i4 > i2 + 1) {
                        str2 = str3;
                        f = i4;
                    } else {
                        str2 = str3;
                        f = (float) ((i4 - 1) + d3);
                    }
                    Double d6 = linkedHashMap.get(Integer.valueOf(i3));
                    Intrinsics.checkNotNull(d6);
                    i = iDoubleValue;
                    c = 1000;
                    if (d6.doubleValue() >= f * 1000) {
                        str = str2;
                        f2b.c(str, "km icon dis:" + linkedHashMap.get(Integer.valueOf(i3)));
                        this.mDataSet.b().add(this.mDataSet.c().get(i3));
                        i4++;
                        if (i4 > ((int) (this.mIndexDistance / d4))) {
                            break;
                        }
                    } else {
                        str = str2;
                    }
                } else {
                    i = iDoubleValue;
                    c = c2;
                    str = str3;
                }
                i3++;
                str3 = str;
                iDoubleValue = i;
                c2 = c;
            }
            str = str3;
            z = true;
        } else {
            str = str3;
            z = true;
        }
        f2b.c(str, "track-list:" + trackPoints.size() + " speed-list:" + arrayList.size() + " " + this.mDataSet.getTotalDistance());
        this.mDataSet.f().clear();
        this.mDataSet.f().addAll(arrayList);
        kln.Companion companion = kln.INSTANCE;
        if (companion.f(this.sportMode)) {
            companion.a(this.mDataSet);
        }
        c(this.mDataSet);
        INSTANCE.a(this.mDataSet.a(), this.mDataSet.b().size());
        f2b.c(str, "colors:" + this.mDataSet.g().size() + "\npoints:" + this.mDataSet.c().size() + "\nkmIcon.size:" + this.mDataSet.a().size());
        this.mDataSet.i(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v10, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v9, types: [T, java.util.ArrayList] */
    public final void c(i05 i05Var) {
        if (i05Var.g().isEmpty()) {
            return;
        }
        boolean zBooleanValue = i05Var.g().get(0).booleanValue();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new ArrayList();
        int size = i05Var.g().size();
        for (int i = 0; i < size; i++) {
            if (zBooleanValue != i05Var.g().get(i).booleanValue() && !((Collection) objectRef.element).isEmpty()) {
                d(i, i05Var, objectRef, this, objectRef2);
                i05Var.e().add(objectRef.element);
                i05Var.d().add(objectRef2.element);
                objectRef.element = new ArrayList();
                objectRef2.element = new ArrayList();
                zBooleanValue = !zBooleanValue;
            }
            d(i, i05Var, objectRef, this, objectRef2);
        }
        if (!((Collection) objectRef2.element).isEmpty() && !((Collection) objectRef.element).isEmpty()) {
            i05Var.e().add(objectRef.element);
            i05Var.d().add(objectRef2.element);
        }
        f(this, i05Var, 0, 1, null);
    }

    public final void e(i05 i05Var, int i) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        for (Object obj : i05Var.e()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List list = (List) obj;
            if (list.size() > i) {
                double size = list.size();
                int iCeil = (int) (size / Math.ceil((1.0d * size) / i));
                for (int i4 = 0; i4 < list.size(); i4 += iCeil - 1) {
                    int i5 = i4 + iCeil;
                    arrayList.add(list.subList(i4, Math.min(i5, list.size())));
                    arrayList2.add(i05Var.d().get(i2).subList(i4, Math.min(i5, list.size())));
                }
            } else {
                arrayList.add(list);
                arrayList2.add(i05Var.d().get(i2));
            }
            i2 = i3;
        }
        i05Var.e().clear();
        i05Var.d().clear();
        i05Var.e().addAll(arrayList);
        i05Var.d().addAll(arrayList2);
    }
}
