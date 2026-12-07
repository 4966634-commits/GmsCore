package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.LottieDrawable;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006R \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR \u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000bR$\u0010\u001a\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000bR \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u000bR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u000bR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u000b¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/d5b;", "", "Lcom/airbnb/lottie/LottieDrawable;", ResourcesUtil.ResourceType.DRAWABLE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/airbnb/lottie/LottieDrawable;)V", "b", "", "Lcom/oplus/aiunit/vision/f5b;", "", "Ljava/util/List;", "intProperties", "Landroid/graphics/PointF;", "pointFProperties", "", "c", "floatProperties", "Lcom/oplus/aiunit/vision/pph;", "d", "scaleProperties", "Landroid/graphics/ColorFilter;", "e", "colorFilterProperties", "", "f", "intArrayProperties", "Landroid/graphics/Typeface;", "g", "typefaceProperties", "Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, "bitmapProperties", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "charSequenceProperties", "lottie-compose_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class d5b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<f5b<Integer>> intProperties;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<f5b<PointF>> pointFProperties;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<f5b<Float>> floatProperties;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<f5b<pph>> scaleProperties;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<f5b<ColorFilter>> colorFilterProperties;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<f5b<Object[]>> intArrayProperties;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<f5b<Typeface>> typefaceProperties;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<f5b<Bitmap>> bitmapProperties;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<f5b<CharSequence>> charSequenceProperties;

    public final void a(@NotNull LottieDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Iterator<T> it = this.intProperties.iterator();
        while (it.hasNext()) {
            f5b f5bVar = (f5b) it.next();
            drawable.s(f5bVar.getKeyPath(), f5bVar.c(), e5b.d(f5bVar.a()));
        }
        Iterator<T> it2 = this.pointFProperties.iterator();
        while (it2.hasNext()) {
            f5b f5bVar2 = (f5b) it2.next();
            drawable.s(f5bVar2.getKeyPath(), f5bVar2.c(), e5b.d(f5bVar2.a()));
        }
        Iterator<T> it3 = this.floatProperties.iterator();
        while (it3.hasNext()) {
            f5b f5bVar3 = (f5b) it3.next();
            drawable.s(f5bVar3.getKeyPath(), f5bVar3.c(), e5b.d(f5bVar3.a()));
        }
        Iterator<T> it4 = this.scaleProperties.iterator();
        while (it4.hasNext()) {
            f5b f5bVar4 = (f5b) it4.next();
            drawable.s(f5bVar4.getKeyPath(), f5bVar4.c(), e5b.d(f5bVar4.a()));
        }
        Iterator<T> it5 = this.colorFilterProperties.iterator();
        while (it5.hasNext()) {
            f5b f5bVar5 = (f5b) it5.next();
            drawable.s(f5bVar5.getKeyPath(), f5bVar5.c(), e5b.d(f5bVar5.a()));
        }
        Iterator<T> it6 = this.intArrayProperties.iterator();
        while (it6.hasNext()) {
            f5b f5bVar6 = (f5b) it6.next();
            drawable.s(f5bVar6.getKeyPath(), f5bVar6.c(), e5b.d(f5bVar6.a()));
        }
        Iterator<T> it7 = this.typefaceProperties.iterator();
        while (it7.hasNext()) {
            f5b f5bVar7 = (f5b) it7.next();
            drawable.s(f5bVar7.getKeyPath(), f5bVar7.c(), e5b.d(f5bVar7.a()));
        }
        Iterator<T> it8 = this.bitmapProperties.iterator();
        while (it8.hasNext()) {
            f5b f5bVar8 = (f5b) it8.next();
            drawable.s(f5bVar8.getKeyPath(), f5bVar8.c(), e5b.d(f5bVar8.a()));
        }
        Iterator<T> it9 = this.charSequenceProperties.iterator();
        while (it9.hasNext()) {
            f5b f5bVar9 = (f5b) it9.next();
            drawable.s(f5bVar9.getKeyPath(), f5bVar9.c(), e5b.d(f5bVar9.a()));
        }
    }

    public final void b(@NotNull LottieDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Iterator<T> it = this.intProperties.iterator();
        while (it.hasNext()) {
            f5b f5bVar = (f5b) it.next();
            drawable.s(f5bVar.getKeyPath(), f5bVar.c(), null);
        }
        Iterator<T> it2 = this.pointFProperties.iterator();
        while (it2.hasNext()) {
            f5b f5bVar2 = (f5b) it2.next();
            drawable.s(f5bVar2.getKeyPath(), f5bVar2.c(), null);
        }
        Iterator<T> it3 = this.floatProperties.iterator();
        while (it3.hasNext()) {
            f5b f5bVar3 = (f5b) it3.next();
            drawable.s(f5bVar3.getKeyPath(), f5bVar3.c(), null);
        }
        Iterator<T> it4 = this.scaleProperties.iterator();
        while (it4.hasNext()) {
            f5b f5bVar4 = (f5b) it4.next();
            drawable.s(f5bVar4.getKeyPath(), f5bVar4.c(), null);
        }
        Iterator<T> it5 = this.colorFilterProperties.iterator();
        while (it5.hasNext()) {
            f5b f5bVar5 = (f5b) it5.next();
            drawable.s(f5bVar5.getKeyPath(), f5bVar5.c(), null);
        }
        Iterator<T> it6 = this.intArrayProperties.iterator();
        while (it6.hasNext()) {
            f5b f5bVar6 = (f5b) it6.next();
            drawable.s(f5bVar6.getKeyPath(), f5bVar6.c(), null);
        }
        Iterator<T> it7 = this.typefaceProperties.iterator();
        while (it7.hasNext()) {
            f5b f5bVar7 = (f5b) it7.next();
            drawable.s(f5bVar7.getKeyPath(), f5bVar7.c(), null);
        }
        Iterator<T> it8 = this.bitmapProperties.iterator();
        while (it8.hasNext()) {
            f5b f5bVar8 = (f5b) it8.next();
            drawable.s(f5bVar8.getKeyPath(), f5bVar8.c(), null);
        }
        Iterator<T> it9 = this.charSequenceProperties.iterator();
        while (it9.hasNext()) {
            f5b f5bVar9 = (f5b) it9.next();
            drawable.s(f5bVar9.getKeyPath(), f5bVar9.c(), null);
        }
    }
}
