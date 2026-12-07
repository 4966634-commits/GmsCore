package com.oplus.aiunit.vision;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u00128\b\u0002\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aRD\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010,¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/fzm;", "", "Landroid/view/View;", "targetView", "Lkotlin/Function0;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "sessionProvider", "", "onTransformChanged", "onGestureEnded", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "x", "y", "onSingleTap", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "j", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "b", "Lkotlin/jvm/functions/Function0;", "c", "d", "e", "Lkotlin/jvm/functions/Function2;", "", "f", "Z", "gestureActive", "Landroid/view/ScaleGestureDetector;", "g", "Landroid/view/ScaleGestureDetector;", "scaleDetector", "Landroid/view/GestureDetector;", CmcdData.STREAMING_FORMAT_HLS, "Landroid/view/GestureDetector;", "gestureDetector", "Landroid/view/View$OnTouchListener;", "Landroid/view/View$OnTouchListener;", "touchListener", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class fzm {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View targetView;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<com.heytap.health.watchface.business.creation.category.template.preview.session.a> sessionProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onTransformChanged;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onGestureEnded;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<Float, Float, Unit> onSingleTap;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean gestureActive;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ScaleGestureDetector scaleDetector;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final GestureDetector gestureDetector;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final View.OnTouchListener touchListener;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/oplus/aiunit/vision/fzm$a", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onDown", "(Landroid/view/MotionEvent;)Z", "onSingleTapUp", "e1", "e2", "", "distanceX", "distanceY", "onScroll", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            fzm.this.gestureActive = true;
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
            Intrinsics.checkNotNullParameter(e2, "e2");
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) fzm.this.sessionProvider.invoke();
            if (aVar == null) {
                return false;
            }
            int width = fzm.this.targetView.getWidth();
            int height = fzm.this.targetView.getHeight();
            if (width <= 0 || height <= 0) {
                return false;
            }
            aVar.b0((-distanceX) / width, (-distanceY) / height);
            fzm.this.onTransformChanged.invoke();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            fzm.this.onSingleTap.invoke(Float.valueOf(e.getX()), Float.valueOf(e.getY()));
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/fzm$b", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "Landroid/view/ScaleGestureDetector;", "detector", "", "onScaleBegin", "(Landroid/view/ScaleGestureDetector;)Z", "onScale", "", "onScaleEnd", "(Landroid/view/ScaleGestureDetector;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public b() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) fzm.this.sessionProvider.invoke();
            if (aVar == null) {
                return false;
            }
            float scaleFactor = detector.getScaleFactor();
            if (scaleFactor == 1.0f) {
                return true;
            }
            aVar.f0(scaleFactor);
            fzm.this.onTransformChanged.invoke();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            fzm.this.gestureActive = true;
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            if (fzm.this.gestureActive) {
                fzm.this.gestureActive = false;
                fzm.this.onGestureEnded.invoke();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fzm(@NotNull View targetView, @NotNull Function0<? extends com.heytap.health.watchface.business.creation.category.template.preview.session.a> sessionProvider, @NotNull Function0<Unit> onTransformChanged, @NotNull Function0<Unit> onGestureEnded, @NotNull Function2<? super Float, ? super Float, Unit> onSingleTap) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(sessionProvider, "sessionProvider");
        Intrinsics.checkNotNullParameter(onTransformChanged, "onTransformChanged");
        Intrinsics.checkNotNullParameter(onGestureEnded, "onGestureEnded");
        Intrinsics.checkNotNullParameter(onSingleTap, "onSingleTap");
        this.targetView = targetView;
        this.sessionProvider = sessionProvider;
        this.onTransformChanged = onTransformChanged;
        this.onGestureEnded = onGestureEnded;
        this.onSingleTap = onSingleTap;
        this.scaleDetector = new ScaleGestureDetector(targetView.getContext(), new b());
        this.gestureDetector = new GestureDetector(targetView.getContext(), new a());
        this.touchListener = new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.ezm
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return fzm.l(this.i, view, motionEvent);
            }
        };
    }

    public static final boolean l(fzm fzmVar, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            ViewParent parent = fzmVar.targetView.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            ViewParent parent2 = fzmVar.targetView.getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
            fzmVar.k();
        }
        fzmVar.scaleDetector.onTouchEvent(motionEvent);
        fzmVar.gestureDetector.onTouchEvent(motionEvent);
        return true;
    }

    public final void i() {
        this.targetView.setOnTouchListener(this.touchListener);
    }

    public final void j() {
        this.targetView.setOnTouchListener(null);
    }

    public final void k() {
        if (this.gestureActive) {
            this.gestureActive = false;
            this.onGestureEnded.invoke();
        }
    }
}
