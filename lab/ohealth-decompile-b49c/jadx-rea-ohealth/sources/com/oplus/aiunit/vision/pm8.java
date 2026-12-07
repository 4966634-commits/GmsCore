package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.RoundCap;
import com.google.android.gms.maps.model.StrokeStyle;
import com.google.android.gms.maps.model.StyleSpan;
import com.heytap.health.base.task.ThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001%B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010#\u001a\u00020\"2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010,R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010)R\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00100¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/pm8;", "", "Lcom/google/android/gms/maps/a;", "mMap", "Lcom/oplus/aiunit/vision/i05;", "mDataSet", "", "sportMode", "", "fatMode", "<init>", "(Lcom/google/android/gms/maps/a;Lcom/oplus/aiunit/vision/i05;IZ)V", "", "j", "()V", CmcdData.STREAMING_FORMAT_HLS, "()Z", "index", "g", "(I)V", "c", "iconId", "Landroid/graphics/Bitmap;", "f", "(I)Landroid/graphics/Bitmap;", "resId", "Lcom/oplus/aiunit/vision/fm1;", "d", "(I)Lcom/oplus/aiunit/vision/fm1;", "", "Lcom/google/android/gms/maps/model/LatLng;", "points", "fromColor", "toColor", "Lcom/google/android/gms/maps/model/PolylineOptions;", "e", "(Ljava/util/List;II)Lcom/google/android/gms/maps/model/PolylineOptions;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/google/android/gms/maps/a;", "b", "Lcom/oplus/aiunit/vision/i05;", "I", "Z", "", "Ljava/util/List;", "mColors", "mLastIndex", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "animator", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHMapDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HMapDrawer.kt\ncom/heytap/sports/map/modules/map/HMapDrawer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1869#2,2:227\n1#3:229\n*S KotlinDebug\n*F\n+ 1 HMapDrawer.kt\ncom/heytap/sports/map/modules/map/HMapDrawer\n*L\n47#1:227,2\n*E\n"})
/* loaded from: classes7.dex */
public final class pm8 {
    public static final int i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final com.google.android.gms.maps.a mMap;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final i05 mDataSet;

    /* renamed from: c, reason: from kotlin metadata */
    public final int sportMode;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean fatMode;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> mColors;

    /* renamed from: f, reason: from kotlin metadata */
    public int mLastIndex;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator animator;

    public pm8(@NotNull com.google.android.gms.maps.a mMap, @NotNull i05 mDataSet, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(mMap, "mMap");
        Intrinsics.checkNotNullParameter(mDataSet, "mDataSet");
        this.mMap = mMap;
        this.mDataSet = mDataSet;
        this.sportMode = i2;
        this.fatMode = z;
        this.mColors = new ArrayList();
        Iterator<T> it = mDataSet.d().iterator();
        while (it.hasNext()) {
            this.mColors.addAll((List) it.next());
        }
    }

    public static final void i(pm8 pm8Var) {
        ValueAnimator valueAnimator = pm8Var.animator;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    public static final void k(pm8 pm8Var, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        pm8Var.g(((Integer) animatedValue).intValue());
    }

    public final void c() {
        LatLng latLng;
        fm1 fm1VarD = d(this.fatMode ? com.heytap.sports.R$drawable.sports_ic_line_finish_fat_mat : com.heytap.sports.R$drawable.ic_line_finish);
        if (fm1VarD == null || (latLng = (LatLng) CollectionsKt.lastOrNull((List) this.mDataSet.c())) == null) {
            return;
        }
        this.mMap.a(new MarkerOptions().position(latLng).zIndex(1.0f).anchor(0.5f, 0.8f).icon(fm1VarD));
    }

    public final fm1 d(int resId) {
        Drawable drawable = AppCompatResources.getDrawable(jf8.a(), resId);
        if (drawable == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast(drawable.getIntrinsicWidth(), 1), RangesKt.coerceAtLeast(drawable.getIntrinsicHeight(), 1), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return gm1.a(bitmapCreateBitmap);
    }

    public final PolylineOptions e(List<LatLng> points, int fromColor, int toColor) {
        PolylineOptions polylineOptionsEndCap = new PolylineOptions().addAll(points).width(15.0f).zIndex(999.0f).startCap(new RoundCap()).endCap(new RoundCap());
        Intrinsics.checkNotNullExpressionValue(polylineOptionsEndCap, "endCap(...)");
        polylineOptionsEndCap.color(Color.parseColor("#FF2AD181"));
        polylineOptionsEndCap.addSpan(new StyleSpan(StrokeStyle.gradientBuilder(fromColor, toColor).a()));
        return polylineOptionsEndCap;
    }

    public final Bitmap f(int iconId) {
        Context contextA = jf8.a();
        Drawable drawable = AppCompatResources.getDrawable(contextA, this.fatMode ? com.heytap.sports.R$drawable.sports_ic_line_start_bg_fat_max : com.heytap.sports.R$drawable.sports_ic_line_start_bg);
        Intrinsics.checkNotNull(drawable);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(drawable.getIntrinsicWidth(), 1);
        drawable.setBounds(0, 0, iCoerceAtLeast, iCoerceAtLeast);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.draw(canvas);
        int i2 = (iCoerceAtLeast * 50) / 100;
        int i3 = ((iCoerceAtLeast * 50) / 100) / 2;
        Drawable drawable2 = AppCompatResources.getDrawable(contextA, iconId);
        Intrinsics.checkNotNull(drawable2);
        Drawable drawableMutate = drawable2.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, -1);
        int i4 = i2 + i3;
        drawableMutate.setBounds(i3, i3, i4, i4);
        drawableMutate.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int index) {
        int i2 = this.mLastIndex;
        Integer num = 0;
        int i3 = i2 == 0 ? 0 : i2 - 1;
        List<LatLng> listSubList = this.mDataSet.c().subList(i3, index);
        List<Boolean> listSubList2 = this.mDataSet.g().subList(i3, index);
        if (listSubList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<LatLng> arrayList2 = new ArrayList<>();
        int size = listSubList2.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            if (!arrayList2.isEmpty()) {
                int i6 = i5 - 1;
                if (listSubList2.get(i5).booleanValue() == listSubList2.get(i6).booleanValue()) {
                    arrayList2.add(listSubList.get(i5));
                } else {
                    List<Integer> list = this.mColors;
                    int i7 = this.mLastIndex + i4;
                    int iIntValue = ((i7 < 0 || i7 >= list.size()) ? num : list.get(i7)).intValue();
                    List<Integer> list2 = this.mColors;
                    int i8 = this.mLastIndex + i4 + i5;
                    PolylineOptions polylineOptionsE = e(arrayList2, iIntValue, ((i8 < 0 || i8 >= list2.size()) ? num : list2.get(i8)).intValue());
                    if (listSubList2.get(i6).booleanValue()) {
                        arrayList.add(polylineOptionsE);
                    }
                    arrayList2.clear();
                    arrayList2.add(listSubList.get(i5));
                    i4 = i5;
                }
            }
        }
        if (!arrayList2.isEmpty() && ((Boolean) CollectionsKt.last((List) listSubList2)).booleanValue()) {
            List<Integer> list3 = this.mColors;
            int i9 = this.mLastIndex + i4;
            int iIntValue2 = ((i9 < 0 || i9 >= list3.size()) ? num : list3.get(i9)).intValue();
            List<Integer> list4 = this.mColors;
            if (index >= 0 && index < list4.size()) {
                num = list4.get(index);
            }
            arrayList.add(e(arrayList2, iIntValue2, num.intValue()));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.mMap.b((PolylineOptions) it.next());
        }
        if (index == CollectionsKt.getLastIndex(this.mDataSet.c())) {
            c();
        }
        this.mLastIndex = index;
    }

    public final boolean h() {
        ValueAnimator valueAnimator = this.animator;
        Boolean boolValueOf = valueAnimator != null ? Boolean.valueOf(valueAnimator.isRunning()) : null;
        f2b.o("HMapDrawer", "force end animator! isRunning:" + boolValueOf + " thread:" + ThreadUtils.getName() + " looper:" + Looper.myLooper());
        ValueAnimator valueAnimator2 = this.animator;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            return false;
        }
        if (Looper.myLooper() == null) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.om8
                @Override // java.lang.Runnable
                public final void run() {
                    pm8.i(this.i);
                }
            });
        } else {
            ValueAnimator valueAnimator3 = this.animator;
            if (valueAnimator3 != null) {
                valueAnimator3.end();
            }
        }
        return true;
    }

    public final void j() {
        Integer numD = fuf.d(this.sportMode);
        this.mMap.a(new MarkerOptions().position((LatLng) CollectionsKt.first((List) this.mDataSet.c())).zIndex(1.0f).anchor(0.5f, 0.8f).icon(gm1.a(f(numD != null ? numD.intValue() : fuf.a.a()))));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, CollectionsKt.getLastIndex(this.mDataSet.c()));
        valueAnimatorOfInt.setDuration(4000L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.nm8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                pm8.k(this.i, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
        this.animator = valueAnimatorOfInt;
    }
}
