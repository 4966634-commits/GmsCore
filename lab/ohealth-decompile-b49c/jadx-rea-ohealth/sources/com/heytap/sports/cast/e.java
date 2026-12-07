package com.heytap.sports.cast;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.fg7;
import com.oplus.aiunit.vision.rg7;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001:\u0001\"B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001aJE\u0010 \u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0013\u0010\"\u001a\u00020\n*\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J3\u0010(\u001a\u00020\u0007*\u00020\u00072\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010)Jc\u00103\u001a\u00020\u0016*\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u0010H\u0002¢\u0006\u0004\b3\u00104JK\u00109\u001a\u00020\u0016*\u00020\u000e2\u0006\u0010$\u001a\u00020\n2\u0006\u00105\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u00107\u001a\u0002062\u0006\u0010.\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0010H\u0002¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010;R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010;R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010<R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010=R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010>¨\u0006?"}, d2 = {"Lcom/heytap/sports/cast/e;", "", "Landroid/graphics/Paint;", "paint", "bitmapPaint", "Landroid/graphics/Path;", "path", "Landroid/graphics/RectF;", "rectF", "Lkotlin/Function1;", "", "toPx", "<init>", "(Landroid/graphics/Paint;Landroid/graphics/Paint;Landroid/graphics/Path;Landroid/graphics/RectF;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Canvas;", "canvas", "", "trackWidth", "trackHeight", "Lcom/heytap/sports/cast/a;", "weights", "bloomProgress", "", "b", "(Landroid/graphics/Canvas;IILcom/heytap/sports/cast/a;F)V", "e", "(Landroid/graphics/Canvas;II)V", "f", CmcdData.STREAMING_FORMAT_SS, "bloom", "Lcom/heytap/sports/cast/e$a;", "cursors", "d", "(Landroid/graphics/Canvas;IIFLcom/heytap/sports/cast/a;FLcom/heytap/sports/cast/e$a;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F)F", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/RectF;FFFF)Landroid/graphics/RectF;", "visibleWidth", "fixedSpan", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "yCenter", "blurPx", "", "mirrorRight", "color1", "color2", "g", "(Landroid/graphics/Canvas;IIFFFFFZII)V", "width", "Landroid/graphics/Shader;", "shader", "alpha", "c", "(Landroid/graphics/Canvas;FFFFLandroid/graphics/Shader;FI)V", "Landroid/graphics/Paint;", "Landroid/graphics/Path;", "Landroid/graphics/RectF;", "Lkotlin/jvm/functions/Function1;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxType1TrackDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxType1TrackDrawer.kt\ncom/heytap/sports/cast/FatMaxType1TrackDrawer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,327:1\n1#2:328\n*E\n"})
/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Paint bitmapPaint;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Path path;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final RectF rectF;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<Float, Float> toPx;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/sports/cast/e$a;", "", "Landroid/graphics/Bitmap;", "out", "inBg", "inCircle", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "c", "()Landroid/graphics/Bitmap;", "b", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.e$a, reason: from toString */
    public static final /* data */ class CursorBitmaps {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap out;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap inBg;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap inCircle;

        public CursorBitmaps(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @Nullable Bitmap bitmap3) {
            this.out = bitmap;
            this.inBg = bitmap2;
            this.inCircle = bitmap3;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Bitmap getInBg() {
            return this.inBg;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Bitmap getInCircle() {
            return this.inCircle;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final Bitmap getOut() {
            return this.out;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CursorBitmaps)) {
                return false;
            }
            CursorBitmaps cursorBitmaps = (CursorBitmaps) other;
            return Intrinsics.areEqual(this.out, cursorBitmaps.out) && Intrinsics.areEqual(this.inBg, cursorBitmaps.inBg) && Intrinsics.areEqual(this.inCircle, cursorBitmaps.inCircle);
        }

        public int hashCode() {
            Bitmap bitmap = this.out;
            int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            Bitmap bitmap2 = this.inBg;
            int iHashCode2 = (iHashCode + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
            Bitmap bitmap3 = this.inCircle;
            return iHashCode2 + (bitmap3 != null ? bitmap3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CursorBitmaps(out=" + this.out + ", inBg=" + this.inBg + ", inCircle=" + this.inCircle + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull Paint paint, @NotNull Paint bitmapPaint, @NotNull Path path, @NotNull RectF rectF, @NotNull Function1<? super Float, Float> toPx) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(bitmapPaint, "bitmapPaint");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Intrinsics.checkNotNullParameter(toPx, "toPx");
        this.paint = paint;
        this.bitmapPaint = bitmapPaint;
        this.path = path;
        this.rectF = rectF;
        this.toPx = toPx;
    }

    public final float a(float f) {
        return this.toPx.invoke(Float.valueOf(f)).floatValue();
    }

    public final void b(@NotNull Canvas canvas, int trackWidth, int trackHeight, @NotNull FatMaxTrackWeights weights, float bloomProgress) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(weights, "weights");
        Float fValueOf = Float.valueOf(weights.f());
        if (fValueOf.floatValue() <= 0.0f) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue();
            float f = trackWidth;
            float fCoerceAtLeast = RangesKt.coerceAtLeast((weights.getOut() * f) / fFloatValue, 0.0f);
            float gap = (weights.getGap() * f) / fFloatValue;
            float fCoerceAtLeast2 = RangesKt.coerceAtLeast((weights.getCenter() * f) / fFloatValue, 0.0f);
            float f2 = trackHeight / 2.0f;
            float fA = a(2.0f);
            float fA2 = a(1.0f);
            d dVar = d.a;
            float fB = dVar.b(weights);
            float fA3 = a(dVar.i(fB));
            float fA4 = a(2.0f);
            float fCoerceIn = RangesKt.coerceIn(bloomProgress, 0.0f, 1.0f);
            float fK = dVar.k(f, weights);
            g(canvas, trackWidth, trackHeight, fCoerceAtLeast, fK, fA, f2, fA2, false, -342473, -26368);
            g(canvas, trackWidth, trackHeight, fCoerceAtLeast, fK, fA, f2, fA2, true, -342473, -26368);
            if (fCoerceAtLeast2 <= 0.0f) {
                return;
            }
            float f3 = fCoerceAtLeast + gap;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            c(canvas, f3, fCoerceAtLeast2, fA3, f2, new LinearGradient(f3, f2, f3 + fCoerceAtLeast2, f2, new int[]{-26368, -342473, -26368}, (float[]) null, tileMode), a(dVar.h(fCoerceIn)), 255);
            int iCoerceIn = RangesKt.coerceIn((int) (fCoerceIn * 255.0f), 0, 255);
            if (iCoerceIn > 8) {
                float fG = fCoerceAtLeast2 * dVar.g(RangesKt.coerceIn(fB, 0.0f, 1.0f));
                float f4 = f3 + ((fCoerceAtLeast2 - fG) / 2.0f);
                int i = (iCoerceIn << 24) | 16769943;
                c(canvas, f4, fG, fA4, f2, new LinearGradient(f4, f2, f4 + fG, f2, i, i, tileMode), a(dVar.f(fCoerceIn)), iCoerceIn);
            }
        }
    }

    public final void c(Canvas canvas, float f, float f2, float f3, float f4, Shader shader, float f5, int i) {
        if (f2 <= 0.0f || f3 <= 0.0f) {
            return;
        }
        if (f5 < 0.5f) {
            this.paint.setShader(shader);
            this.paint.setAlpha(i);
            float f6 = f3 / 2.0f;
            h(this.rectF, f, f4 - f6, f + f2, f4 + f6);
            canvas.drawRoundRect(this.rectF, f3, f3, this.paint);
            this.paint.setAlpha(255);
            this.paint.setShader(null);
            return;
        }
        Path path = this.path;
        path.reset();
        path.addRoundRect(h(this.rectF, f5, f5, f5 + f2, f5 + f3), f3, f3, Path.Direction.CCW);
        float f7 = 2 * f5;
        Bitmap bitmapB = rg7.b(path, shader, RangesKt.coerceAtLeast((int) Math.ceil(f2 + f7), 1), RangesKt.coerceAtLeast((int) Math.ceil(f7 + f3), 1), f5);
        int alpha = this.bitmapPaint.getAlpha();
        this.bitmapPaint.setAlpha(i);
        canvas.drawBitmap(bitmapB, f - f5, f4 - ((f3 / 2.0f) + f5), this.bitmapPaint);
        this.bitmapPaint.setAlpha(alpha);
        bitmapB.recycle();
    }

    public final void d(@NotNull Canvas canvas, int trackWidth, int trackHeight, float s, @NotNull FatMaxTrackWeights weights, float bloom, @NotNull CursorBitmaps cursors) {
        float f;
        float f2;
        Bitmap out;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(weights, "weights");
        Intrinsics.checkNotNullParameter(cursors, "cursors");
        Float fValueOf = Float.valueOf(weights.f());
        if (fValueOf.floatValue() <= 0.0f) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue();
            float f3 = trackWidth;
            float fG = fg7.a.g(s, f3, weights);
            float f4 = trackHeight / 2.0f;
            float out2 = ((weights.getOut() + weights.getGap()) * f3) / fFloatValue;
            float fCoerceAtLeast = RangesKt.coerceAtLeast((f3 * weights.getCenter()) / fFloatValue, 0.0f);
            float f5 = out2 + fCoerceAtLeast;
            float fA = a(4.0f);
            d dVar = d.a;
            float fC = dVar.c(fG, out2, f5, fA);
            float fD = dVar.d(bloom, fC);
            float fE = dVar.e(bloom, fC);
            if (fE <= 0.01f || (out = cursors.getOut()) == null) {
                f = fCoerceAtLeast;
                f2 = 0.01f;
            } else {
                f2 = 0.01f;
                int alpha = this.bitmapPaint.getAlpha();
                f = fCoerceAtLeast;
                this.bitmapPaint.setAlpha(RangesKt.coerceIn((int) (fE * 255.0f), 0, 255));
                canvas.drawBitmap(out, fG - (out.getWidth() / 2.0f), f4 - (out.getHeight() / 2.0f), this.bitmapPaint);
                this.bitmapPaint.setAlpha(alpha);
            }
            if (fD <= f2 || f <= 0.0f) {
                return;
            }
            int alpha2 = this.bitmapPaint.getAlpha();
            this.bitmapPaint.setAlpha(RangesKt.coerceIn((int) (fD * 255.0f), 0, 255));
            float fA2 = a(dVar.i(dVar.b(weights)));
            Bitmap inBg = cursors.getInBg();
            if (inBg != null) {
                Path path = this.path;
                path.reset();
                float f6 = fA2 / 2.0f;
                h(this.rectF, out2, f4 - f6, f5, f4 + f6);
                path.addRoundRect(this.rectF, f6, f6, Path.Direction.CCW);
                canvas.save();
                canvas.clipPath(path);
                canvas.drawBitmap(inBg, fG - (inBg.getWidth() / 2.0f), f4 - (inBg.getHeight() / 2.0f), this.bitmapPaint);
                canvas.restore();
            }
            Bitmap inCircle = cursors.getInCircle();
            if (inCircle != null) {
                canvas.drawBitmap(inCircle, fG - (inCircle.getWidth() / 2.0f), f4 - (inCircle.getHeight() / 2.0f), this.bitmapPaint);
            }
            this.bitmapPaint.setAlpha(alpha2);
        }
    }

    public final void e(@NotNull Canvas canvas, int trackWidth, int trackHeight) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        b(canvas, trackWidth, trackHeight, FatMaxTrackWeights.INSTANCE.b(), 1.0f);
    }

    public final void f(@NotNull Canvas canvas, int trackWidth, int trackHeight) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        b(canvas, trackWidth, trackHeight, FatMaxTrackWeights.INSTANCE.c(), 0.0f);
    }

    public final void g(Canvas canvas, int i, int i2, float f, float f2, float f3, float f4, float f5, boolean z, int i3, int i4) {
        if (f <= 0.0f || f2 <= 0.0f || f3 <= 0.0f) {
            return;
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f5, 0.01f);
        Path path = this.path;
        path.reset();
        RectF rectFH = h(this.rectF, fCoerceAtLeast, fCoerceAtLeast, fCoerceAtLeast + f2, fCoerceAtLeast + f3);
        path.addRoundRect(rectFH, f3, f3, Path.Direction.CCW);
        LinearGradient linearGradient = z ? new LinearGradient(rectFH.left, rectFH.centerY(), rectFH.right, rectFH.centerY(), i4, i4 & ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP) : new LinearGradient(rectFH.left, rectFH.centerY(), rectFH.right, rectFH.centerY(), i3 & ViewCompat.MEASURED_SIZE_MASK, i4, Shader.TileMode.CLAMP);
        float f6 = 2 * fCoerceAtLeast;
        Bitmap bitmapB = rg7.b(path, linearGradient, RangesKt.coerceAtLeast((int) (f2 + f6), 1), RangesKt.coerceAtLeast((int) (f6 + f3), 1), fCoerceAtLeast);
        canvas.save();
        if (z) {
            float f7 = i;
            canvas.clipRect(f7 - f, 0.0f, f7, i2);
            canvas.drawBitmap(bitmapB, (f7 - f2) - fCoerceAtLeast, f4 - (bitmapB.getHeight() / 2.0f), (Paint) null);
        } else {
            canvas.clipRect(0.0f, 0.0f, f, i2);
            canvas.drawBitmap(bitmapB, -fCoerceAtLeast, f4 - (bitmapB.getHeight() / 2.0f), (Paint) null);
        }
        canvas.restore();
        bitmapB.recycle();
    }

    public final RectF h(RectF rectF, float f, float f2, float f3, float f4) {
        rectF.set(f, f2, f3, f4);
        return rectF;
    }
}
