package com.heytap.health.watchpair.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchpair.R$color;
import com.heytap.health.watchpair.R$styleable;
import com.oplus.aiunit.vision.oth;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010*¨\u0006C"}, d2 = {"Lcom/heytap/health/watchpair/view/MaterialLoadingProgress;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "progress", "d", "(I)V", "c", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "b", "(II)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "", "j", UserInfo.SEX_FEMALE, "circleRadius", "k", "strokeWidth", CmcdData.STREAM_TYPE_LIVE, "I", "strokeColor", CmcdData.OBJECT_TYPE_MANIFEST, "shadowColor", "Landroid/graphics/RectF;", "n", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/Paint;", "o", "Landroid/graphics/Paint;", "paint", TtmlNode.TAG_P, "Landroid/graphics/Canvas;", "bufferCanvas", "Landroid/graphics/Bitmap;", "q", "Landroid/graphics/Bitmap;", "bufferBitmap", "Landroid/graphics/Matrix;", "r", "Landroid/graphics/Matrix;", "bufferMatrix", CmcdData.STREAMING_FORMAT_SS, "currProgress", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class MaterialLoadingProgress extends View {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: j, reason: from kotlin metadata */
    public float circleRadius;

    /* renamed from: k, reason: from kotlin metadata */
    public float strokeWidth;

    /* renamed from: l, reason: from kotlin metadata */
    public int strokeColor;

    /* renamed from: m, reason: from kotlin metadata */
    public int shadowColor;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final RectF rectF;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Canvas bufferCanvas;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Bitmap bufferBitmap;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Matrix bufferMatrix;

    /* renamed from: s, reason: from kotlin metadata */
    public int currProgress;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MaterialLoadingProgress(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(int progress) {
        Bitmap bitmap = this.bufferBitmap;
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() >> 1;
        RectF rectF = this.rectF;
        float f = measuredWidth;
        float f2 = this.circleRadius;
        float f3 = measuredHeight;
        rectF.set(f - f2, f3 - f2, f + f2, f3 + f2);
        c();
        float f4 = ((progress * 1.0f) / 100.0f) * LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        Log.i(this.TAG, "drawFrame: " + (90.0f + f4) + " " + f4 + " ");
        Canvas canvas = this.bufferCanvas;
        if (canvas != null) {
            canvas.drawArc(this.rectF, -90.0f, f4, false, this.paint);
        }
        invalidate();
    }

    public final void b(int width, int height) {
        if (width == 0 || height == 0) {
            return;
        }
        this.bufferBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Bitmap bitmap = this.bufferBitmap;
        Intrinsics.checkNotNull(bitmap);
        this.bufferCanvas = new Canvas(bitmap);
        this.circleRadius = (RangesKt.coerceAtMost(width, height) / 2) - (this.strokeWidth / 2);
    }

    public final void c() {
        this.paint.setColor(this.strokeColor);
    }

    public final void d(int progress) {
        int i;
        if (getMeasuredWidth() <= 0 || getMeasuredHeight() <= 0 || (i = this.currProgress) == progress || progress < i) {
            return;
        }
        this.currProgress = progress;
        a(progress);
        setVisibility(0);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() >> 1;
        this.paint.setColor(this.shadowColor);
        canvas.drawCircle(measuredWidth, measuredHeight, this.circleRadius, this.paint);
        c();
        Bitmap bitmap = this.bufferBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, this.bufferMatrix, this.paint);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        b(w, h);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MaterialLoadingProgress(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MaterialLoadingProgress(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [T, android.content.res.TypedArray] */
    @JvmOverloads
    public MaterialLoadingProgress(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        Object objM4889constructorimpl;
        TypedArray typedArray;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "MaterialLoadingProgress";
        this.circleRadius = oth.a(context, 24.0f);
        this.strokeWidth = oth.a(context, 4.0f);
        this.strokeColor = ContextCompat.getColor(context, R$color.colorPrimary);
        this.shadowColor = ContextCompat.getColor(context, R$color.transeparnet);
        this.rectF = new RectF();
        this.paint = new Paint();
        this.bufferMatrix = new Matrix();
        this.currProgress = -1;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            Result.Companion companion = Result.INSTANCE;
            ?? ObtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.MaterialLoadingProgress);
            this.strokeWidth = ObtainAttributes.getDimension(R$styleable.MaterialLoadingProgress_loadingProgress_strokeWidth, this.strokeWidth);
            int color = ObtainAttributes.getColor(R$styleable.MaterialLoadingProgress_loadingProgress_strokeColor, this.strokeColor);
            this.strokeColor = color;
            this.shadowColor = ObtainAttributes.getColor(R$styleable.MaterialLoadingProgress_loadingProgress_shadowColor, color);
            objectRef.element = ObtainAttributes;
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null && (typedArray = (TypedArray) objectRef.element) != null) {
            typedArray.recycle();
        }
        this.paint.setStrokeWidth(this.strokeWidth);
        this.paint.setColor(this.strokeColor);
        this.paint.setStrokeCap(Paint.Cap.ROUND);
        this.paint.setStyle(Paint.Style.STROKE);
    }
}
