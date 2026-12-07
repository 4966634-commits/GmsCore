package com.heytap.health.data_migration.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.data_migration.R$color;
import com.heytap.health.data_migration.R$styleable;
import com.heytap.health.data_migration.ui.view.MaterialLoading;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.y6a;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001GB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J\u0017\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010 R\u0016\u0010#\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\"R\u0016\u0010$\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010.R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00130;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/heytap/health/data_migration/ui/view/MaterialLoading;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", CmcdData.STREAM_TYPE_LIVE, "()V", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/data_migration/ui/view/MaterialLoading$a;", "task", "f", "(Lcom/heytap/health/data_migration/ui/view/MaterialLoading$a;)V", CmcdData.STREAMING_FORMAT_HLS, "o", "g", "k", "", "x", "j", "(F)F", "", "Ljava/lang/String;", "TAG", UserInfo.SEX_FEMALE, "circleRadius", "strokeWidth", "I", "strokeColor", CmcdData.OBJECT_TYPE_MANIFEST, "shadowColor", "Landroid/graphics/RectF;", "n", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", TtmlNode.TAG_P, "Landroid/graphics/Canvas;", "bufferCanvas", "Landroid/graphics/Bitmap;", "q", "Landroid/graphics/Bitmap;", "bufferBitmap", "Landroid/graphics/Matrix;", "r", "Landroid/graphics/Matrix;", "bufferMatrix", "Ljava/util/LinkedList;", CmcdData.STREAMING_FORMAT_SS, "Ljava/util/LinkedList;", "taskList", "Ljava/util/Timer;", "t", "Ljava/util/Timer;", "timer", "", "u", "Z", "showing", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MaterialLoading extends View {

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
    public Canvas bufferCanvas;

    /* renamed from: q, reason: from kotlin metadata */
    public Bitmap bufferBitmap;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Matrix bufferMatrix;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<AnimTask> taskList;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public Timer timer;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean showing;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/data_migration/ui/view/MaterialLoading$b", "Ljava/util/TimerTask;", "", "run", "()V", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends TimerTask {
        public b() {
        }

        public static final void b(AnimTask animTask) {
            animTask.e().invoke(animTask);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (MaterialLoading.this.taskList.isEmpty()) {
                return;
            }
            Iterator it = MaterialLoading.this.taskList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                final AnimTask animTask = (AnimTask) next;
                animTask.l(animTask.getProgress() + 17);
                if (animTask.getProgress() > animTask.getDuration()) {
                    animTask.l(animTask.getDuration());
                }
                if (animTask.getProgress() == animTask.getDuration()) {
                    if (!animTask.getConvert()) {
                        animTask.n(animTask.getStartAngle() - 40);
                        if (animTask.getStartAngle() < 0) {
                            animTask.n(animTask.getStartAngle() + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE);
                        }
                    }
                    animTask.l(0);
                    animTask.i(!animTask.getConvert());
                }
                animTask.m(animTask.getProgress() / animTask.getDuration());
                animTask.k(MaterialLoading.this.j(animTask.getProgress() / animTask.getDuration()));
                animTask.j((int) (y6a.PRIORITY_HIGH_20 * animTask.getInterpolatorProgress()));
                MaterialLoading.this.post(new Runnable() { // from class: com.oplus.aiunit.vision.hib
                    @Override // java.lang.Runnable
                    public final void run() {
                        MaterialLoading.b.b(animTask);
                    }
                });
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MaterialLoading(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit m(MaterialLoading materialLoading, AnimTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        materialLoading.f(it);
        return Unit.INSTANCE;
    }

    public static final Unit n(MaterialLoading materialLoading, AnimTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        materialLoading.g(it);
        return Unit.INSTANCE;
    }

    public final void e() {
        if (this.showing) {
            k();
            this.showing = false;
            setVisibility(8);
        }
    }

    public final void f(AnimTask task) {
        Canvas canvas;
        Canvas canvas2;
        Bitmap bitmap = this.bufferBitmap;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bufferBitmap");
            bitmap = null;
        }
        bitmap.eraseColor(0);
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() >> 1;
        RectF rectF = this.rectF;
        float f = measuredWidth;
        float f2 = this.circleRadius;
        float f3 = measuredHeight;
        rectF.set(f - f2, f3 - f2, f + f2, f3 + f2);
        i();
        if (task.getConvert()) {
            Canvas canvas3 = this.bufferCanvas;
            if (canvas3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bufferCanvas");
                canvas2 = null;
            } else {
                canvas2 = canvas3;
            }
            canvas2.drawArc(this.rectF, task.getStartAngle(), -(320.0f - task.getCurrentAngle()), false, this.paint);
        } else {
            Canvas canvas4 = this.bufferCanvas;
            if (canvas4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bufferCanvas");
                canvas = null;
            } else {
                canvas = canvas4;
            }
            canvas.drawArc(this.rectF, task.getStartAngle(), task.getCurrentAngle(), false, this.paint);
        }
        invalidate();
    }

    public final void g(AnimTask task) {
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() >> 1;
        this.bufferMatrix.reset();
        this.bufferMatrix.postRotate(task.getProgressFloat() * 360.0f, measuredWidth, measuredHeight);
        Canvas canvas = this.bufferCanvas;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bufferCanvas");
            canvas = null;
        }
        canvas.setMatrix(this.bufferMatrix);
    }

    public final void h() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        this.bufferBitmap = bitmapCreateBitmap;
        Bitmap bitmap = this.bufferBitmap;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bufferBitmap");
            bitmap = null;
        }
        this.bufferCanvas = new Canvas(bitmap);
        this.circleRadius = (Math.min(getMeasuredWidth(), getMeasuredHeight()) / 2) - (this.strokeWidth / 2);
    }

    public final void i() {
        this.paint.setColor(this.strokeColor);
    }

    public final float j(float x) {
        return x * x * (3 - (2 * x));
    }

    public final void k() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            timer.purge();
        }
        this.timer = null;
        this.taskList.clear();
    }

    public final void l() {
        if (this.showing) {
            return;
        }
        if (this.bufferBitmap == null) {
            h();
        }
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i = 0;
        int i2 = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        boolean z = false;
        int i3 = 0;
        this.taskList.add(new AnimTask(i, 0, i2, f, f2, z, i3, new Function1() { // from class: com.oplus.aiunit.vision.dib
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MaterialLoading.m(this.i, (MaterialLoading.AnimTask) obj);
            }
        }, 127, defaultConstructorMarker));
        this.taskList.add(new AnimTask(i, 5000, i2, f, f2, z, i3, new Function1() { // from class: com.oplus.aiunit.vision.fib
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MaterialLoading.n(this.i, (MaterialLoading.AnimTask) obj);
            }
        }, 125, defaultConstructorMarker));
        o();
        this.showing = true;
        setVisibility(0);
    }

    public final void o() {
        Timer timer = new Timer();
        timer.schedule(new b(), 0L, 20L);
        this.timer = timer;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() >> 1;
        this.paint.setColor(this.shadowColor);
        canvas.drawCircle(measuredWidth, measuredHeight, this.circleRadius, this.paint);
        i();
        Bitmap bitmap = this.bufferBitmap;
        if (bitmap != null) {
            if (bitmap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bufferBitmap");
                bitmap = null;
            }
            canvas.drawBitmap(bitmap, this.bufferMatrix, this.paint);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MaterialLoading(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MaterialLoading(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [T, android.content.res.TypedArray] */
    @JvmOverloads
    public MaterialLoading(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        Object objM4889constructorimpl;
        TypedArray typedArray;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "MaterialLoading";
        this.circleRadius = oth.a(context, 24.0f);
        this.strokeWidth = oth.a(context, 4.0f);
        this.strokeColor = ContextCompat.getColor(context, R$color.colorPrimary);
        this.shadowColor = ContextCompat.getColor(context, R$color.transeparnet);
        this.rectF = new RectF();
        this.paint = new Paint();
        this.bufferMatrix = new Matrix();
        this.taskList = new LinkedList<>();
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

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \b\u0082\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010&R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010*\u001a\u0004\b\u0019\u0010+\"\u0004\b,\u0010-R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001a\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b.\u0010\u001dR#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010/\u001a\u0004\b'\u00100¨\u00061"}, d2 = {"Lcom/heytap/health/data_migration/ui/view/MaterialLoading$a;", "", "", "startAngle", "duration", "progress", "", "interpolatorProgress", "progressFloat", "", "convert", "currentAngle", "Lkotlin/Function1;", "", "onProgress", "<init>", "(IIIFFZILkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", CmcdData.STREAMING_FORMAT_HLS, "n", "(I)V", "b", "c", "f", CmcdData.STREAM_TYPE_LIVE, "d", UserInfo.SEX_FEMALE, "()F", "k", "(F)V", "e", "g", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Z)V", "j", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.data_migration.ui.view.MaterialLoading$a, reason: from toString */
    public static final /* data */ class AnimTask {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public int startAngle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int duration;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public int progress;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public float interpolatorProgress;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public float progressFloat;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public boolean convert;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public int currentAngle;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<AnimTask, Unit> onProgress;

        /* JADX WARN: Multi-variable type inference failed */
        public AnimTask(int i, int i2, int i3, float f, float f2, boolean z, int i4, @NotNull Function1<? super AnimTask, Unit> onProgress) {
            Intrinsics.checkNotNullParameter(onProgress, "onProgress");
            this.startAngle = i;
            this.duration = i2;
            this.progress = i3;
            this.interpolatorProgress = f;
            this.progressFloat = f2;
            this.convert = z;
            this.currentAngle = i4;
            this.onProgress = onProgress;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getConvert() {
            return this.convert;
        }

        /* renamed from: b, reason: from getter */
        public final int getCurrentAngle() {
            return this.currentAngle;
        }

        /* renamed from: c, reason: from getter */
        public final int getDuration() {
            return this.duration;
        }

        /* renamed from: d, reason: from getter */
        public final float getInterpolatorProgress() {
            return this.interpolatorProgress;
        }

        @NotNull
        public final Function1<AnimTask, Unit> e() {
            return this.onProgress;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnimTask)) {
                return false;
            }
            AnimTask animTask = (AnimTask) other;
            return this.startAngle == animTask.startAngle && this.duration == animTask.duration && this.progress == animTask.progress && Float.compare(this.interpolatorProgress, animTask.interpolatorProgress) == 0 && Float.compare(this.progressFloat, animTask.progressFloat) == 0 && this.convert == animTask.convert && this.currentAngle == animTask.currentAngle && Intrinsics.areEqual(this.onProgress, animTask.onProgress);
        }

        /* renamed from: f, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }

        /* renamed from: g, reason: from getter */
        public final float getProgressFloat() {
            return this.progressFloat;
        }

        /* renamed from: h, reason: from getter */
        public final int getStartAngle() {
            return this.startAngle;
        }

        public int hashCode() {
            return (((((((((((((Integer.hashCode(this.startAngle) * 31) + Integer.hashCode(this.duration)) * 31) + Integer.hashCode(this.progress)) * 31) + Float.hashCode(this.interpolatorProgress)) * 31) + Float.hashCode(this.progressFloat)) * 31) + Boolean.hashCode(this.convert)) * 31) + Integer.hashCode(this.currentAngle)) * 31) + this.onProgress.hashCode();
        }

        public final void i(boolean z) {
            this.convert = z;
        }

        public final void j(int i) {
            this.currentAngle = i;
        }

        public final void k(float f) {
            this.interpolatorProgress = f;
        }

        public final void l(int i) {
            this.progress = i;
        }

        public final void m(float f) {
            this.progressFloat = f;
        }

        public final void n(int i) {
            this.startAngle = i;
        }

        @NotNull
        public String toString() {
            return "AnimTask(startAngle=" + this.startAngle + ", duration=" + this.duration + ", progress=" + this.progress + ", interpolatorProgress=" + this.interpolatorProgress + ", progressFloat=" + this.progressFloat + ", convert=" + this.convert + ", currentAngle=" + this.currentAngle + ", onProgress=" + this.onProgress + ")";
        }

        public /* synthetic */ AnimTask(int i, int i2, int i3, float f, float f2, boolean z, int i4, Function1 function1, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? TypedValues.TransitionType.TYPE_DURATION : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0.0f : f, (i5 & 16) != 0 ? 0.0f : f2, (i5 & 32) != 0 ? false : z, (i5 & 64) != 0 ? 0 : i4, function1);
        }
    }
}
