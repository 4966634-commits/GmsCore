package com.oplus.aiunit.vision;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewParent;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/im5;", "", "Lcom/oplus/aiunit/vision/jm5;", "host", "<init>", "(Lcom/oplus/aiunit/vision/jm5;)V", "Landroid/view/MotionEvent;", "ev", "", "c", "(Landroid/view/MotionEvent;)Z", "", "d", "(Landroid/view/MotionEvent;)F", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/jm5;", "Lcom/oplus/aiunit/vision/mm5;", "b", "Lcom/oplus/aiunit/vision/mm5;", "dragSlot", "Z", "trackingOverlayGesture", "", "I", "activePointerId", "e", UserInfo.SEX_FEMALE, "lastX", "f", "lastY", "g", "lastDualAngleRad", "Landroid/view/ScaleGestureDetector;", CmcdData.STREAMING_FORMAT_HLS, "Landroid/view/ScaleGestureDetector;", "scaleDetector", "Landroid/view/GestureDetector;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/GestureDetector;", "gestureDetector", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class im5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final jm5 host;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public DepthOverlaySlot dragSlot;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean trackingOverlayGesture;

    /* renamed from: d, reason: from kotlin metadata */
    public int activePointerId;

    /* renamed from: e, reason: from kotlin metadata */
    public float lastX;

    /* renamed from: f, reason: from kotlin metadata */
    public float lastY;

    /* renamed from: g, reason: from kotlin metadata */
    public float lastDualAngleRad;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ScaleGestureDetector scaleDetector;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final GestureDetector gestureDetector;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/im5$a", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            DepthOverlaySlot depthOverlaySlotL = im5.this.host.l(e.getX(), e.getY());
            if (depthOverlaySlotL == null) {
                return false;
            }
            im5.this.host.setSelectedOverlayId(Long.valueOf(depthOverlaySlotL.getId()));
            im5.this.host.e();
            return im5.this.host.f(depthOverlaySlotL.getId());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/im5$b", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "Landroid/view/ScaleGestureDetector;", "detector", "", "onScale", "(Landroid/view/ScaleGestureDetector;)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public b() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            DepthOverlaySlot depthOverlaySlot = im5.this.dragSlot;
            if (depthOverlaySlot == null) {
                return false;
            }
            depthOverlaySlot.q(RangesKt.coerceIn(depthOverlaySlot.getScale() * detector.getScaleFactor(), 0.25f, 8.0f));
            im5.this.host.a();
            im5.this.host.e();
            return true;
        }
    }

    public im5(@NotNull jm5 host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.activePointerId = -1;
        this.lastDualAngleRad = Float.NaN;
        this.scaleDetector = new ScaleGestureDetector(host.getHostContext(), new b());
        this.gestureDetector = new GestureDetector(host.getHostContext(), new a());
    }

    public final boolean c(@NotNull MotionEvent ev) {
        DepthOverlaySlot depthOverlaySlot;
        int iFindPointerIndex;
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.scaleDetector.onTouchEvent(ev);
        this.gestureDetector.onTouchEvent(ev);
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            DepthOverlaySlot depthOverlaySlotL = this.host.l(ev.getX(), ev.getY());
            if (depthOverlaySlotL == null) {
                this.host.setPendingGestureEditSnapshot(null);
                this.trackingOverlayGesture = false;
                this.dragSlot = null;
                this.activePointerId = -1;
                this.lastDualAngleRad = Float.NaN;
                this.host.setSelectedOverlayId(null);
                this.host.e();
                return false;
            }
            this.trackingOverlayGesture = true;
            this.host.setSelectedOverlayId(Long.valueOf(depthOverlaySlotL.getId()));
            this.dragSlot = depthOverlaySlotL;
            this.activePointerId = ev.getPointerId(0);
            this.lastX = ev.getX(0);
            this.lastY = ev.getY(0);
            this.lastDualAngleRad = Float.NaN;
            jm5 jm5Var = this.host;
            jm5Var.setPendingGestureEditSnapshot(jm5Var.k());
            ViewParent hostParent = this.host.getHostParent();
            if (hostParent != null) {
                hostParent.requestDisallowInterceptTouchEvent(true);
            }
            this.host.e();
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (!this.trackingOverlayGesture || (depthOverlaySlot = this.dragSlot) == null) {
                    return false;
                }
                if (ev.getPointerCount() >= 2) {
                    float fD = d(ev);
                    if (!Float.isNaN(this.lastDualAngleRad) && !Float.isNaN(fD)) {
                        float f = fD - this.lastDualAngleRad;
                        while (f > 3.1415927f) {
                            f -= 6.2831855f;
                        }
                        while (f < -3.1415927f) {
                            f += 6.2831855f;
                        }
                        depthOverlaySlot.p((((depthOverlaySlot.getRotationDeg() + ((f * 180.0f) / 3.1415927f)) % 360.0f) + 360.0f) % 360.0f);
                    }
                    this.lastDualAngleRad = fD;
                    this.host.a();
                    this.host.e();
                    return true;
                }
                if (this.scaleDetector.isInProgress() || (iFindPointerIndex = ev.findPointerIndex(this.activePointerId)) < 0) {
                    return true;
                }
                float x = ev.getX(iFindPointerIndex);
                float y = ev.getY(iFindPointerIndex);
                float f2 = x - this.lastX;
                float f3 = y - this.lastY;
                this.lastX = x;
                this.lastY = y;
                depthOverlaySlot.n(depthOverlaySlot.getOffsetXPx() + f2);
                depthOverlaySlot.o(depthOverlaySlot.getOffsetYPx() + f3);
                this.host.a();
                this.host.e();
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    if (!this.trackingOverlayGesture) {
                        return false;
                    }
                    ViewParent hostParent2 = this.host.getHostParent();
                    if (hostParent2 != null) {
                        hostParent2.requestDisallowInterceptTouchEvent(true);
                    }
                    if (ev.getPointerCount() == 2) {
                        this.lastDualAngleRad = d(ev);
                    }
                    return true;
                }
                if (actionMasked != 6 || !this.trackingOverlayGesture) {
                    return false;
                }
                int actionIndex = ev.getActionIndex();
                if (ev.getPointerCount() == 2) {
                    this.lastDualAngleRad = Float.NaN;
                    int pointerId = ev.getPointerId(actionIndex == 0 ? 1 : 0);
                    this.activePointerId = pointerId;
                    int iFindPointerIndex2 = ev.findPointerIndex(pointerId);
                    if (iFindPointerIndex2 >= 0) {
                        this.lastX = ev.getX(iFindPointerIndex2);
                        this.lastY = ev.getY(iFindPointerIndex2);
                    }
                }
                return true;
            }
        }
        DepthOverlayEditSnapshot pendingGestureEditSnapshot = this.host.getPendingGestureEditSnapshot();
        boolean z = this.trackingOverlayGesture;
        this.trackingOverlayGesture = false;
        this.dragSlot = null;
        this.activePointerId = -1;
        this.lastDualAngleRad = Float.NaN;
        ViewParent hostParent3 = this.host.getHostParent();
        if (hostParent3 != null) {
            hostParent3.requestDisallowInterceptTouchEvent(false);
        }
        if (z && pendingGestureEditSnapshot != null) {
            this.host.p(pendingGestureEditSnapshot);
        }
        this.host.setPendingGestureEditSnapshot(null);
        return z;
    }

    public final float d(MotionEvent ev) {
        float x = ev.getX(0);
        return (float) Math.atan2(ev.getY(1) - ev.getY(0), ev.getX(1) - x);
    }
}
