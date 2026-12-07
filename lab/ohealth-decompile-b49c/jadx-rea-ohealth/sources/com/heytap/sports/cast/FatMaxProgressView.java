package com.heytap.sports.cast;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.cast.FatMaxProgressView;
import com.heytap.sports.cast.c;
import com.heytap.sports.cast.e;
import com.heytap.sports.sportcast.R$drawable;
import com.oplus.aiunit.vision.ProgressBackgroundKey;
import com.oplus.aiunit.vision.ec2;
import com.oplus.aiunit.vision.mi7;
import com.oplus.aiunit.vision.rg7;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rJ5\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\"\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\tH\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0013H\u0014¢\u0006\u0004\b&\u0010%J\r\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010%J\r\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010%J\u000f\u0010'\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010%J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b+\u0010\u001dJ\u000f\u0010,\u001a\u00020\u0013H\u0002¢\u0006\u0004\b,\u0010%J\u000f\u0010-\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010%J\u0013\u0010.\u001a\u00020\u0013*\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010\u001dJ\u0013\u0010/\u001a\u00020\u0013*\u00020\u001aH\u0002¢\u0006\u0004\b/\u0010\u001dJ\u0013\u00100\u001a\u00020\u0013*\u00020\u001aH\u0002¢\u0006\u0004\b0\u0010\u001dJ\u0013\u00101\u001a\u00020\u0013*\u00020\u001aH\u0002¢\u0006\u0004\b1\u0010\u001dJ\u000f\u00103\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u000202H\u0002¢\u0006\u0004\b5\u00104J\u0013\u00106\u001a\u00020\u000e*\u00020\u000eH\u0002¢\u0006\u0004\b6\u00107J3\u0010=\u001a\u000208*\u0002082\u0006\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000eH\u0002¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\u0013*\u0004\u0018\u00010?H\u0002¢\u0006\u0004\b@\u0010AR\u0016\u0010\u0012\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010BR\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010CR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010CR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010CR\u0018\u0010F\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010MR\u0014\u0010P\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010OR\u0014\u0010S\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010RR\u0014\u0010V\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010JR\u0018\u0010Y\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010JR\u0018\u0010Z\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010JR\u0018\u0010[\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010JR\u0018\u0010\\\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010JR\u0018\u0010]\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010JR\u0016\u0010`\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001b\u0010j\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001b\u0010m\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010g\u001a\u0004\bk\u0010lR\u001b\u0010p\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010g\u001a\u0004\bo\u0010lR\u0014\u0010s\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006t"}, d2 = {"Lcom/heytap/sports/cast/FatMaxProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "data", "dataLow", "dataHigh", "type", "", "t", "(FFFI)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "v", "Lcom/oplus/aiunit/vision/z0f;", "getProgressBackgroundKey", "()Lcom/oplus/aiunit/vision/z0f;", TtmlNode.TAG_P, "q", "x", "j", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "o", "", "r", "()Z", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(F)F", "Landroid/graphics/RectF;", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "C", "(Landroid/graphics/RectF;FFFF)Landroid/graphics/RectF;", "Landroid/graphics/Bitmap;", "y", "(Landroid/graphics/Bitmap;)V", "I", UserInfo.SEX_FEMALE, "k", "Ljava/lang/Boolean;", "visualOptimal", "n", "Lcom/oplus/aiunit/vision/z0f;", "progressBackgroundKey", "Landroid/graphics/Bitmap;", "progressBackgroundBitmap", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "commonPath", "Landroid/graphics/RectF;", "commonRectF", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "textRect", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "bitmapPaint", "cursorCircleBitmap", "u", "cursorBgBitmap", "cursorCircleStretchedBitmap", "windowCursorOutBitmap", "windowCursorInBgBitmap", "windowCursorInCircleBitmap", "z", "Z", "cursorAssetsLoaded", "Lcom/heytap/sports/cast/c;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/sports/cast/c;", "type1Controller", "Lcom/heytap/sports/cast/e;", "B", "Lkotlin/Lazy;", "getType1Drawer", "()Lcom/heytap/sports/cast/e;", "type1Drawer", "getTextPaint", "()Landroid/graphics/Paint;", "textPaint", "D", "getPaint", "paint", "getTextColor", "()I", "textColor", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxProgressView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxProgressView.kt\ncom/heytap/sports/cast/FatMaxProgressView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,694:1\n1#2:695\n90#3,6:696\n*S KotlinDebug\n*F\n+ 1 FatMaxProgressView.kt\ncom/heytap/sports/cast/FatMaxProgressView\n*L\n203#1:696,6\n*E\n"})
/* loaded from: classes7.dex */
public final class FatMaxProgressView extends View {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final c type1Controller;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Lazy type1Drawer;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy textPaint;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy paint;

    /* renamed from: i, reason: from kotlin metadata */
    public int type;

    /* renamed from: j, reason: from kotlin metadata */
    public float dataLow;

    /* renamed from: k, reason: from kotlin metadata */
    public float dataHigh;

    /* renamed from: l, reason: from kotlin metadata */
    public float data;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Boolean visualOptimal;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public ProgressBackgroundKey progressBackgroundKey;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Bitmap progressBackgroundBitmap;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Path commonPath;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final RectF commonRectF;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Rect textRect;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Paint bitmapPaint;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public Bitmap cursorCircleBitmap;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Bitmap cursorBgBitmap;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Bitmap cursorCircleStretchedBitmap;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public Bitmap windowCursorOutBitmap;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public Bitmap windowCursorInBgBitmap;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public Bitmap windowCursorInCircleBitmap;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean cursorAssetsLoaded;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/cast/FatMaxProgressView$a", "Lcom/heytap/sports/cast/c$b;", "", "clearBackgroundCache", "", "b", "(Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements c.b {
        public a() {
        }

        @Override // com.heytap.sports.cast.c.b
        public void a() {
            FatMaxProgressView.this.v();
            FatMaxProgressView.this.invalidate();
        }

        @Override // com.heytap.sports.cast.c.b
        public void b(boolean clearBackgroundCache) {
            if (clearBackgroundCache) {
                FatMaxProgressView.this.h();
            }
            FatMaxProgressView.this.invalidate();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FatMaxProgressView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final e A(final FatMaxProgressView fatMaxProgressView) {
        return new e(fatMaxProgressView.getPaint(), fatMaxProgressView.bitmapPaint, fatMaxProgressView.commonPath, fatMaxProgressView.commonRectF, new Function1() { // from class: com.oplus.aiunit.vision.qg7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(FatMaxProgressView.B(this.i, ((Float) obj).floatValue()));
            }
        });
    }

    public static final float B(FatMaxProgressView fatMaxProgressView, float f) {
        return fatMaxProgressView.i(f);
    }

    private final Paint getPaint() {
        return (Paint) this.paint.getValue();
    }

    private final ProgressBackgroundKey getProgressBackgroundKey() {
        return new ProgressBackgroundKey(getWidth(), getHeight(), this.type, this.type == 1 ? this.type1Controller.getAndroidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.S_FRAME java.lang.String().f() : r());
    }

    private final int getTextColor() {
        return r() ? -867368960 : -342473;
    }

    private final Paint getTextPaint() {
        return (Paint) this.textPaint.getValue();
    }

    private final e getType1Drawer() {
        return (e) this.type1Drawer.getValue();
    }

    public static final Bitmap k(Path path, float f, float f2, float f3, Canvas canvas, float f4, float f5, Shader shader) {
        Intrinsics.checkNotNullParameter(shader, "shader");
        float f6 = 2 * f2;
        Bitmap bitmapB = rg7.b(path, shader, (int) (f + f6), (int) (f3 + f6), f2);
        canvas.drawBitmap(bitmapB, f5, f4 - (bitmapB.getHeight() / 2.0f), (Paint) null);
        bitmapB.recycle();
        return bitmapB;
    }

    public static final Bitmap n(Path path, float f, float f2, float f3, Canvas canvas, float f4, float f5, Shader shader) {
        Intrinsics.checkNotNullParameter(shader, "shader");
        float f6 = 2 * f2;
        Bitmap bitmapB = rg7.b(path, shader, (int) (f + f6), (int) (f3 + f6), f2);
        canvas.drawBitmap(bitmapB, f5, f4 - (bitmapB.getHeight() / 2.0f), (Paint) null);
        bitmapB.recycle();
        return bitmapB;
    }

    public static final Paint u() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        return paint;
    }

    public static final Paint z(FatMaxProgressView fatMaxProgressView) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Context context = fatMaxProgressView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        paint.setTextSize(TypedValue.applyDimension(2, 12.0f, ec2.b(context)));
        paint.setTypeface(Typeface.create(null, TypedValues.TransitionType.TYPE_DURATION, false));
        return paint;
    }

    public final RectF C(RectF rectF, float f, float f2, float f3, float f4) {
        rectF.set(f, f2, f3, f4);
        return rectF;
    }

    public final void h() {
        Bitmap bitmap = this.progressBackgroundBitmap;
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.progressBackgroundBitmap = null;
        this.progressBackgroundKey = null;
    }

    public final float i(float f) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return TypedValue.applyDimension(1, f, ec2.b(context));
    }

    public final void j(final Canvas canvas) {
        float f = 2;
        float f2 = (57.0f * f) + 182.0f;
        final float width = (canvas.getWidth() * 53.0f) / f2;
        float width2 = (canvas.getWidth() * 124.0f) / f2;
        float width3 = (canvas.getWidth() * 182.0f) / f2;
        float fI = i(16.0f);
        float fI2 = i(2.0f);
        final float fI3 = i(2.0f);
        final float fI4 = i(4.0f);
        float width4 = canvas.getWidth() / 2.0f;
        final float height = canvas.getHeight() / 2.0f;
        float fI5 = i(2.0f);
        Path path = this.commonPath;
        path.reset();
        RectF rectFC = C(this.commonRectF, 0.0f, fI5, canvas.getWidth(), fI5 + fI4);
        float f3 = rectFC.left;
        float f4 = rectFC.bottom;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(f3, f4 / f, rectFC.right, f4 / f, new int[]{16750848, -342473, 16750848}, (float[]) null, tileMode);
        Path.Direction direction = Path.Direction.CCW;
        path.addRect(rectFC, direction);
        Bitmap bitmapB = rg7.b(path, linearGradient, canvas.getWidth(), (int) (fI4 + (f * fI5)), fI5);
        canvas.drawBitmap(bitmapB, 0.0f, height - (bitmapB.getHeight() / 2.0f), (Paint) null);
        bitmapB.recycle();
        final Path path2 = this.commonPath;
        path2.reset();
        RectF rectFC2 = C(this.commonRectF, fI3, fI3, width + fI3, fI4 + fI3);
        path2.addRoundRect(rectFC2, fI4, fI4, direction);
        float f5 = rectFC2.left;
        float f6 = rectFC2.bottom;
        LinearGradient linearGradient2 = new LinearGradient(f5, f6 / f, rectFC2.right, f6 / f, 16434743, -26368, tileMode);
        float f7 = rectFC2.left;
        float f8 = rectFC2.bottom;
        LinearGradient linearGradient3 = new LinearGradient(f7, f8 / f, rectFC2.right, f8 / f, -26368, 16750848, tileMode);
        Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.og7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FatMaxProgressView.k(path2, width, fI3, fI4, canvas, height, ((Float) obj).floatValue(), (Shader) obj2);
            }
        };
        function2.invoke(Float.valueOf(-fI3), linearGradient2);
        float f9 = width3 / 2.0f;
        float f10 = fI / f;
        RectF rectFC3 = C(this.commonRectF, width4 - f9, height - f10, width4 + f9, height + f10);
        Path path3 = this.commonPath;
        path3.reset();
        path3.addRoundRect(rectFC3, fI, fI, direction);
        Paint paint = getPaint();
        float f11 = rectFC3.left;
        float f12 = rectFC3.bottom;
        paint.setShader(new LinearGradient(f11, f12 / f, rectFC3.right, f12 / f, new int[]{-26368, -342473, -26368}, (float[]) null, tileMode));
        canvas.drawPath(path3, getPaint());
        Path path4 = this.commonPath;
        path4.reset();
        float fI6 = i(4.0f);
        float fI7 = i(3.21f);
        RectF rectFC4 = C(this.commonRectF, fI6, fI6, width2 + fI6, fI2 + fI6);
        float f13 = rectFC4.left;
        float f14 = rectFC4.bottom;
        LinearGradient linearGradient4 = new LinearGradient(f13, f14 / f, rectFC4.right, f14 / f, new int[]{-7273, -7273}, (float[]) null, tileMode);
        path4.addRoundRect(rectFC4, fI7, fI7, direction);
        float f15 = f * fI6;
        Bitmap bitmapB2 = rg7.b(path4, linearGradient4, (int) (width2 + f15), (int) (fI2 + f15), fI6);
        canvas.drawBitmap(bitmapB2, width4 - (bitmapB2.getWidth() / 2.0f), height - (bitmapB2.getHeight() / 2.0f), (Paint) null);
        bitmapB2.recycle();
    }

    public final void l(Canvas canvas) {
        Bitmap bitmap;
        Bitmap bitmap2 = this.cursorCircleBitmap;
        if (bitmap2 == null || (bitmap = this.cursorBgBitmap) == null) {
            return;
        }
        float f = 2;
        float f2 = (57.0f * f) + 182.0f;
        float width = (canvas.getWidth() * 182.0f) / f2;
        float fI = i(16.0f);
        float width2 = canvas.getWidth() / 2.0f;
        float height = canvas.getHeight() / 2.0f;
        float f3 = width / 2.0f;
        float f4 = width2 - f3;
        float f5 = fI / f;
        float f6 = width2 + f3;
        RectF rectFC = C(this.commonRectF, f4, height - f5, f6, f5 + height);
        Path path = this.commonPath;
        path.reset();
        path.addRoundRect(rectFC, fI, fI, Path.Direction.CCW);
        float fI2 = i(10.0f);
        float f7 = this.dataHigh;
        float f8 = this.dataLow;
        float f9 = f7 - f8;
        float f10 = f4 + fI2 + (f9 != 0.0f ? ((width - (fI2 * f)) * (this.data - f8)) / f9 : 0.0f);
        canvas.save();
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, f10 - (bitmap.getWidth() / 2.0f), height - (bitmap.getHeight() / 2.0f), this.bitmapPaint);
        canvas.restore();
        canvas.drawBitmap(bitmap2, f10 - (bitmap2.getWidth() / 2.0f), height - (bitmap2.getHeight() / 2.0f), this.bitmapPaint);
        float width3 = (canvas.getWidth() * 6) / f2;
        String strValueOf = String.valueOf((int) this.dataLow);
        getTextPaint().getTextBounds(strValueOf, 0, strValueOf.length(), this.textRect);
        canvas.drawText(strValueOf, f4 + width3, (this.textRect.height() / 2.0f) + height, getTextPaint());
        String strValueOf2 = String.valueOf((int) this.dataHigh);
        getTextPaint().getTextBounds(strValueOf2, 0, strValueOf2.length(), this.textRect);
        canvas.drawText(strValueOf2, (f6 - width3) - this.textRect.width(), height + (this.textRect.height() / 2.0f), getTextPaint());
    }

    public final void m(final Canvas canvas) {
        float f = 2;
        float f2 = (81.0f * f) + 134.0f;
        final float width = (canvas.getWidth() * 53.0f) / f2;
        float width2 = (canvas.getWidth() * 134.0f) / f2;
        final float fI = i(2.0f);
        final float fI2 = i(4.0f);
        final float height = canvas.getHeight() / 2.0f;
        final Path path = this.commonPath;
        path.reset();
        float f3 = fI2 + fI;
        RectF rectFC = C(this.commonRectF, fI, fI, width + fI, f3);
        Path.Direction direction = Path.Direction.CCW;
        path.addRoundRect(rectFC, fI2, fI2, direction);
        float f4 = rectFC.left;
        float f5 = rectFC.bottom;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(f4, f5 / f, rectFC.right, f5 / f, 16434743, -26368, tileMode);
        float f6 = rectFC.left;
        float f7 = rectFC.bottom;
        LinearGradient linearGradient2 = new LinearGradient(f6, f7 / f, rectFC.right, f7 / f, -26368, 16750848, tileMode);
        Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.pg7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FatMaxProgressView.n(path, width, fI, fI2, canvas, height, ((Float) obj).floatValue(), (Shader) obj2);
            }
        };
        function2.invoke(Float.valueOf(-fI), linearGradient);
        RectF rectFC2 = C(this.commonRectF, fI, fI, width2 + fI, f3);
        Path path2 = this.commonPath;
        path2.reset();
        path2.addRoundRect(rectFC2, fI2, fI2, direction);
        float f8 = rectFC2.left;
        float f9 = rectFC2.bottom;
        LinearGradient linearGradient3 = new LinearGradient(f8, f9 / f, rectFC2.right, f9 / f, new int[]{-342473, -26368}, (float[]) null, tileMode);
        float f10 = f * fI;
        Bitmap bitmapB = rg7.b(path2, linearGradient3, (int) (width2 + f10), (int) (fI2 + f10), fI);
        canvas.drawBitmap(bitmapB, (canvas.getWidth() / 2.0f) - (bitmapB.getWidth() / 2.0f), height - (bitmapB.getHeight() / 2), (Paint) null);
        bitmapB.recycle();
    }

    public final void o(Canvas canvas) {
        float width;
        int width2;
        Bitmap bitmap = this.cursorCircleStretchedBitmap;
        if (bitmap == null) {
            return;
        }
        float f = (81.0f * 2) + 134.0f;
        float width3 = (canvas.getWidth() * 53.0f) / f;
        float width4 = (canvas.getWidth() * 28.0f) / f;
        float height = canvas.getHeight() / 2.0f;
        if (s()) {
            width = canvas.getWidth() - (width3 / 2.0f);
            width2 = bitmap.getWidth();
        } else {
            width = width3 / 2.0f;
            width2 = bitmap.getWidth();
        }
        canvas.drawBitmap(bitmap, width - (width2 / 2.0f), height - (bitmap.getHeight() / 2.0f), this.bitmapPaint);
        String strValueOf = String.valueOf((int) this.dataLow);
        getTextPaint().getTextBounds(strValueOf, 0, strValueOf.length(), this.textRect);
        float f2 = width4 / 2.0f;
        canvas.drawText(strValueOf, (width3 + f2) - (this.textRect.width() / 2.0f), (this.textRect.height() / 2.0f) + height, getTextPaint());
        String strValueOf2 = String.valueOf((int) this.dataHigh);
        getTextPaint().getTextBounds(strValueOf2, 0, strValueOf2.length(), this.textRect);
        canvas.drawText(strValueOf2, ((canvas.getWidth() - width3) - f2) - (this.textRect.width() / 2.0f), height + (this.textRect.height() / 2.0f), getTextPaint());
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.type1Controller.g();
        w();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (canvas.getWidth() <= 0 || canvas.getHeight() <= 0) {
            return;
        }
        q();
        if (this.type == 1) {
            p(canvas);
            return;
        }
        Bitmap bitmap = this.progressBackgroundBitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            v();
        }
        Bitmap bitmap2 = this.progressBackgroundBitmap;
        if (bitmap2 != null) {
            if (bitmap2.isRecycled()) {
                bitmap2 = null;
            }
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, this.bitmapPaint);
                getTextPaint().setColor(getTextColor());
                if (r()) {
                    l(canvas);
                } else {
                    o(canvas);
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i = (int) i(this.type == 0 ? 296.0f : 98.0f);
        int i2 = (int) i(this.type == 0 ? 28.0f : 12.0f);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode == Integer.MIN_VALUE) {
            i = Math.min(i, size);
        } else if (mode == 1073741824) {
            i = size;
        }
        if (mode2 == Integer.MIN_VALUE) {
            i2 = Math.min(i2, size2);
        } else if (mode2 == 1073741824) {
            i2 = size2;
        }
        setMeasuredDimension(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        v();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(Canvas canvas) {
        FatMaxType1Frame fatMaxType1Frame = this.type1Controller.getAndroidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.S_FRAME java.lang.String();
        if (fatMaxType1Frame.g()) {
            getType1Drawer().b(canvas, getWidth(), getHeight(), fatMaxType1Frame.d(), fatMaxType1Frame.getBloom());
        } else {
            Bitmap bitmap = this.progressBackgroundBitmap;
            if (bitmap == null || bitmap.isRecycled()) {
                v();
            }
            Bitmap bitmap2 = this.progressBackgroundBitmap;
            if (bitmap2 == null) {
                getType1Drawer().b(canvas, getWidth(), getHeight(), fatMaxType1Frame.d(), fatMaxType1Frame.getBloom());
            } else {
                if (bitmap2.isRecycled()) {
                    bitmap2 = null;
                }
                if (bitmap2 != null) {
                    canvas.drawBitmap(bitmap2, 0.0f, 0.0f, this.bitmapPaint);
                }
            }
        }
        getType1Drawer().d(canvas, getWidth(), getHeight(), fatMaxType1Frame.getDisplayS(), fatMaxType1Frame.d(), fatMaxType1Frame.getBloom(), new e.CursorBitmaps(this.windowCursorOutBitmap, this.windowCursorInBgBitmap, this.windowCursorInCircleBitmap));
    }

    public final void q() {
        if (this.cursorAssetsLoaded) {
            return;
        }
        this.cursorCircleBitmap = BitmapFactory.decodeResource(getResources(), R$drawable.sport_cast_max_progress_cursor_circle);
        this.cursorBgBitmap = BitmapFactory.decodeResource(getResources(), R$drawable.sport_cast_max_progress_cursor_stretched);
        this.cursorCircleStretchedBitmap = BitmapFactory.decodeResource(getResources(), R$drawable.sport_cast_max_progress_cursor_circle_stretched);
        int i = (int) i(12.0f);
        int i2 = (int) i(6.0f);
        int i3 = (int) i(10.0f);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R$drawable.sport_cast_window_progress_cursor_circle_stretched);
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(getResources(), R$drawable.sport_cast_window_progress_cursor_stretched);
        Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource(getResources(), R$drawable.sport_cast_window_progress_cursor_circle);
        this.windowCursorOutBitmap = bitmapDecodeResource != null ? rg7.c(bitmapDecodeResource, i) : null;
        this.windowCursorInBgBitmap = bitmapDecodeResource2 != null ? rg7.c(bitmapDecodeResource2, i2) : null;
        this.windowCursorInCircleBitmap = bitmapDecodeResource3 != null ? rg7.c(bitmapDecodeResource3, i3) : null;
        if (bitmapDecodeResource != null && bitmapDecodeResource != this.windowCursorOutBitmap) {
            y(bitmapDecodeResource);
        }
        if (bitmapDecodeResource2 != null && bitmapDecodeResource2 != this.windowCursorInBgBitmap) {
            y(bitmapDecodeResource2);
        }
        if (bitmapDecodeResource3 != null && bitmapDecodeResource3 != this.windowCursorInCircleBitmap) {
            y(bitmapDecodeResource3);
        }
        this.cursorAssetsLoaded = true;
    }

    public final boolean r() {
        Boolean bool = this.visualOptimal;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zB = mi7.b(mi7.a, this.data, this.dataLow, this.dataHigh, null, 0.0f, 16, null);
        this.visualOptimal = Boolean.valueOf(zB);
        return zB;
    }

    public final boolean s() {
        return this.data > this.dataHigh;
    }

    public final void t(float data, float dataLow, float dataHigh, int type) {
        ProgressBackgroundKey progressBackgroundKey = getProgressBackgroundKey();
        boolean z = this.type != type;
        this.data = data;
        this.dataLow = dataLow;
        this.dataHigh = dataHigh;
        this.type = type;
        Boolean boolValueOf = Boolean.valueOf(mi7.b(mi7.a, data, dataLow, dataHigh, this.visualOptimal, 0.0f, 16, null));
        this.visualOptimal = boolValueOf;
        if (type == 1) {
            this.type1Controller.f(this.data, this.dataLow, this.dataHigh, Intrinsics.areEqual(boolValueOf, Boolean.TRUE), z || !this.type1Controller.getInitialized());
            return;
        }
        this.type1Controller.j();
        if (!Intrinsics.areEqual(progressBackgroundKey, getProgressBackgroundKey())) {
            v();
        }
        invalidate();
    }

    public final void v() {
        Bitmap bitmap;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        ProgressBackgroundKey progressBackgroundKey = getProgressBackgroundKey();
        if (!Intrinsics.areEqual(this.progressBackgroundKey, progressBackgroundKey) || (bitmap = this.progressBackgroundBitmap) == null || bitmap.isRecycled()) {
            h();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (this.type == 0) {
                if (r()) {
                    j(canvas);
                } else {
                    m(canvas);
                }
            } else if (this.type1Controller.getAndroidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.S_FRAME java.lang.String().f()) {
                getType1Drawer().e(canvas, getWidth(), getHeight());
            } else {
                getType1Drawer().f(canvas, getWidth(), getHeight());
            }
            this.progressBackgroundKey = progressBackgroundKey;
            this.progressBackgroundBitmap = bitmapCreateBitmap;
        }
    }

    public final void w() {
        h();
        x();
    }

    public final void x() {
        y(this.cursorCircleBitmap);
        y(this.cursorBgBitmap);
        y(this.cursorCircleStretchedBitmap);
        y(this.windowCursorOutBitmap);
        y(this.windowCursorInBgBitmap);
        y(this.windowCursorInCircleBitmap);
        this.cursorCircleBitmap = null;
        this.cursorBgBitmap = null;
        this.cursorCircleStretchedBitmap = null;
        this.windowCursorOutBitmap = null;
        this.windowCursorInBgBitmap = null;
        this.windowCursorInCircleBitmap = null;
        this.cursorAssetsLoaded = false;
    }

    public final void y(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FatMaxProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FatMaxProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FatMaxProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataLow = 122.0f;
        this.dataHigh = 143.0f;
        this.data = 123.0f;
        this.commonPath = new Path();
        this.commonRectF = new RectF();
        this.textRect = new Rect();
        this.bitmapPaint = new Paint(1);
        this.type1Controller = new c(new a());
        this.type1Drawer = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lg7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FatMaxProgressView.A(this.i);
            }
        });
        this.textPaint = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mg7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FatMaxProgressView.z(this.i);
            }
        });
        this.paint = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ng7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FatMaxProgressView.u();
            }
        });
    }
}
