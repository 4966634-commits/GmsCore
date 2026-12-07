package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.izm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u000fJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010$¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/izm;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "src", "e", "(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Lcom/oplus/aiunit/vision/izm$a;", "tracker", "", "blurRadius", "c", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/izm$a;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "b", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Landroid/graphics/Canvas;", "canvas", "", "color", "Landroid/graphics/BlendMode;", "blendMode", "alpha", "", "f", "(Landroid/graphics/Canvas;ILandroid/graphics/BlendMode;F)V", "image", "d", "appContext", "Landroid/renderscript/RenderScript;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Landroid/renderscript/RenderScript;", "Ljava/lang/Object;", "rsLock", "Landroid/renderscript/RenderScript;", "sharedRs", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewHeavyBlur.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewHeavyBlur.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewHeavyBlur\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,217:1\n76#2,2:218\n76#2,2:220\n76#2,2:222\n76#2,2:224\n90#2,6:226\n1#3:232\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewHeavyBlur.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewHeavyBlur\n*L\n58#1:218,2\n59#1:220,2\n86#1:222,2\n104#1:224,2\n114#1:226,6\n*E\n"})
/* loaded from: classes2.dex */
public final class izm {

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static volatile RenderScript sharedRs;

    @NotNull
    public static final izm a = new izm();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Object rsLock = new Object();
    public static final int d = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u0003R$\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00040\rj\b\u0012\u0004\u0012\u00020\u0004`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/izm$a;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "c", "(Landroid/graphics/Bitmap;)V", "e", "g", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/ArrayList;", "tracked", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplatePreviewHeavyBlur.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewHeavyBlur.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewHeavyBlur$BitmapTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,217:1\n2746#2,3:218\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewHeavyBlur.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewHeavyBlur$BitmapTracker\n*L\n190#1:218,3\n*E\n"})
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<Bitmap> tracked = new ArrayList<>();

        public static final boolean d(Bitmap bitmap, Bitmap it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it == bitmap;
        }

        public static final boolean f(Bitmap bitmap, Bitmap it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it == bitmap;
        }

        public final void c(@NotNull final Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            CollectionsKt.removeAll((List) this.tracked, new Function1() { // from class: com.oplus.aiunit.vision.gzm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(izm.a.d(bitmap, (Bitmap) obj));
                }
            });
        }

        public final void e(@NotNull final Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            CollectionsKt.removeAll((List) this.tracked, new Function1() { // from class: com.oplus.aiunit.vision.hzm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(izm.a.f(bitmap, (Bitmap) obj));
                }
            });
            if (bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }

        public final void g() {
            Iterator<Bitmap> it = this.tracked.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Bitmap next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Bitmap bitmap = next;
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
            this.tracked.clear();
        }

        @NotNull
        public final Bitmap h(@NotNull Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            ArrayList<Bitmap> arrayList = this.tracked;
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Bitmap) it.next()) == bitmap) {
                        return bitmap;
                    }
                }
            }
            this.tracked.add(bitmap);
            return bitmap;
        }
    }

    public final RenderScript a(Context appContext) {
        RenderScript renderScript = sharedRs;
        if (renderScript != null) {
            return renderScript;
        }
        synchronized (rsLock) {
            RenderScript renderScript2 = sharedRs;
            if (renderScript2 != null) {
                return renderScript2;
            }
            RenderScript renderScriptCreate = RenderScript.create(appContext);
            sharedRs = renderScriptCreate;
            Intrinsics.checkNotNull(renderScriptCreate);
            return renderScriptCreate;
        }
    }

    public final Bitmap b(Bitmap src) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(src.getWidth(), src.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(src, 0.0f, 0.0f, (Paint) null);
        f(canvas, -13421773, BlendMode.COLOR_DODGE, 1.0f);
        f(canvas, -15921907, BlendMode.LUMINOSITY, 0.7f);
        return bitmapCreateBitmap;
    }

    public final Bitmap c(Context context, a tracker, Bitmap src, float blurRadius) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(blurRadius, 0.1f);
        float f = fCoerceAtLeast > 25.0f ? 25.0f / fCoerceAtLeast : 1.0f;
        Bitmap bitmapH = f < 1.0f ? tracker.h(Bitmap.createScaledBitmap(src, Math.max(1, MathKt.roundToInt(src.getWidth() * f)), Math.max(1, MathKt.roundToInt(src.getHeight() * f)), true)) : src;
        float fCoerceIn = RangesKt.coerceIn(Math.min(25.0f, fCoerceAtLeast * f), 0.1f, 25.0f);
        hnp.d("TemplatePreviewHeavyBlur", "heavyBlur src=" + src.getWidth() + "x" + src.getHeight() + " scale=" + f + " small=" + bitmapH.getWidth() + "x" + bitmapH.getHeight() + " rsRadius=" + fCoerceIn);
        Bitmap bitmapH2 = tracker.h(d(context, tracker, bitmapH, fCoerceIn));
        if (bitmapH != src && bitmapH != bitmapH2) {
            tracker.e(bitmapH);
        }
        if (bitmapH2.getWidth() == src.getWidth() && bitmapH2.getHeight() == src.getHeight()) {
            return bitmapH2;
        }
        Bitmap bitmapH3 = tracker.h(Bitmap.createScaledBitmap(bitmapH2, src.getWidth(), src.getHeight(), true));
        if (bitmapH2 != bitmapH3) {
            tracker.e(bitmapH2);
        }
        return bitmapH3;
    }

    public final Bitmap d(Context context, a tracker, Bitmap image, float blurRadius) throws Throwable {
        Bitmap bitmapH;
        Allocation allocation;
        ScriptIntrinsicBlur scriptIntrinsicBlur;
        RenderScript renderScriptA;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate;
        Allocation allocationCreateFromBitmap;
        Bitmap.Config config = image.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2) {
            bitmapH = image;
        } else {
            Bitmap bitmapCopy = image.copy(config2, true);
            if (bitmapCopy == null) {
                bitmapCopy = image;
            }
            bitmapH = tracker.h(bitmapCopy);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapH);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Bitmap bitmapH2 = tracker.h(bitmapCreateBitmap);
        Allocation allocationCreateFromBitmap2 = null;
        try {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            renderScriptA = a(applicationContext);
            scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptA, Element.U8_4(renderScriptA));
            try {
                allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptA, bitmapH);
            } catch (Throwable th) {
                th = th;
                scriptIntrinsicBlur = scriptIntrinsicBlurCreate;
                allocation = null;
            }
        } catch (Throwable th2) {
            th = th2;
            allocation = null;
            scriptIntrinsicBlur = null;
        }
        try {
            allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptA, bitmapH2);
            scriptIntrinsicBlurCreate.setRadius(blurRadius);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapH2);
            if (allocationCreateFromBitmap != null) {
                allocationCreateFromBitmap.destroy();
            }
            allocationCreateFromBitmap2.destroy();
            scriptIntrinsicBlurCreate.destroy();
            if (bitmapH != image) {
                tracker.e(bitmapH);
            }
            return bitmapH2;
        } catch (Throwable th3) {
            th = th3;
            scriptIntrinsicBlur = scriptIntrinsicBlurCreate;
            allocation = allocationCreateFromBitmap2;
            allocationCreateFromBitmap2 = allocationCreateFromBitmap;
            if (allocationCreateFromBitmap2 != null) {
                allocationCreateFromBitmap2.destroy();
            }
            if (allocation != null) {
                allocation.destroy();
            }
            if (scriptIntrinsicBlur != null) {
                scriptIntrinsicBlur.destroy();
            }
            if (bitmapH != image) {
                tracker.e(bitmapH);
            }
            throw th;
        }
    }

    @Nullable
    public final Bitmap e(@NotNull Context context, @NotNull Bitmap src) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(src, "src");
        if (src.isRecycled() || src.getWidth() <= 0 || src.getHeight() <= 0) {
            return null;
        }
        a aVar = new a();
        try {
            Bitmap.Config config = src.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            if (config != config2) {
                Bitmap bitmapCopy = src.copy(config2, false);
                if (bitmapCopy == null) {
                    return null;
                }
                src = aVar.h(bitmapCopy);
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(aVar.h(c(context, aVar, src, 200.0f)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g("TemplatePreviewHeavyBlur", "RS blur failed, fallback to downscaled source: " + thM4892exceptionOrNullimpl.getMessage());
                objM4889constructorimpl = null;
            }
            Bitmap bitmapH = (Bitmap) objM4889constructorimpl;
            if (bitmapH == null) {
                bitmapH = aVar.h(Bitmap.createScaledBitmap(aVar.h(Bitmap.createScaledBitmap(src, Math.max(1, MathKt.roundToInt(src.getWidth() * 0.125f)), Math.max(1, MathKt.roundToInt(src.getHeight() * 0.125f)), true)), src.getWidth(), src.getHeight(), true));
            }
            Bitmap bitmapH2 = aVar.h(b(bitmapH));
            aVar.c(bitmapH2);
            return bitmapH2;
        } catch (Throwable th2) {
            try {
                hnp.g("TemplatePreviewHeavyBlur", "createBlurredDarkBackground failed: " + th2.getMessage());
                return null;
            } finally {
                aVar.g();
            }
        }
    }

    public final void f(Canvas canvas, int color, BlendMode blendMode, float alpha) {
        Paint paint = new Paint(1);
        paint.setColor(color);
        paint.setAlpha(RangesKt.coerceIn(MathKt.roundToInt(alpha * 255.0f), 0, 255));
        paint.setBlendMode(blendMode);
        canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), paint);
    }
}
