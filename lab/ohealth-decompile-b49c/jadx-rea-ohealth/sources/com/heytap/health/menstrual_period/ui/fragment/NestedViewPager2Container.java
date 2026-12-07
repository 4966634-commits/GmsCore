package com.heytap.health.menstrual_period.ui.fragment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\"\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001d¨\u0006#"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/fragment/NestedViewPager2Container;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "", "j", UserInfo.SEX_FEMALE, "startX", "k", "startY", CmcdData.STREAM_TYPE_LIVE, "Z", "isInContainerArea", CmcdData.OBJECT_TYPE_MANIFEST, "isHorizontalScroll", "n", "isScrollStarted", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class NestedViewPager2Container extends FrameLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: j, reason: from kotlin metadata */
    public float startX;

    /* renamed from: k, reason: from kotlin metadata */
    public float startY;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isInContainerArea;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isHorizontalScroll;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isScrollStarted;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NestedViewPager2Container(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean a(MotionEvent event) {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        boolean z = false;
        int i = iArr[0];
        int i2 = iArr[1];
        int width = getWidth();
        int height = getHeight();
        float rawX = event.getRawX();
        float rawY = event.getRawY();
        if (rawX >= i && rawX <= i + width && rawY >= i2 && rawY <= i2 + height) {
            z = true;
        }
        f2b.c(this.TAG, "isTouchInContainer: touchX=" + rawX + ", touchY=" + rawY + ", x=" + i + ", y=" + i2 + ", width=" + width + ", height=" + height + ", result=" + z);
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(@NotNull MotionEvent ev) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.startX = ev.getX();
            this.startY = ev.getY();
            this.isScrollStarted = false;
            this.isHorizontalScroll = false;
            this.isInContainerArea = a(ev);
            f2b.c(this.TAG, "ACTION_DOWN: x=" + ev.getX() + ", y=" + ev.getY() + ", isInContainer=" + this.isInContainerArea);
        } else if (action == 1) {
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
            f2b.c(this.TAG, "ACTION_UP/CANCEL: reset parent interception");
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (this.isInContainerArea && !this.isScrollStarted) {
            float fAbs = Math.abs(ev.getX() - this.startX);
            float fAbs2 = Math.abs(ev.getY() - this.startY);
            if (fAbs > 10.0f || fAbs2 > 10.0f) {
                this.isScrollStarted = true;
                boolean z = fAbs > fAbs2;
                this.isHorizontalScroll = z;
                f2b.c(this.TAG, "Scroll detected: horizontal=" + z + ", deltaX=" + fAbs + ", deltaY=" + fAbs2);
                if (this.isHorizontalScroll) {
                    ViewParent parent3 = getParent();
                    if (parent3 != null) {
                        parent3.requestDisallowInterceptTouchEvent(true);
                    }
                    f2b.c(this.TAG, "Horizontal scroll: block parent interception");
                } else {
                    ViewParent parent4 = getParent();
                    if (parent4 != null) {
                        parent4.requestDisallowInterceptTouchEvent(false);
                    }
                    f2b.c(this.TAG, "Vertical scroll: allow parent interception");
                }
            }
        } else if (this.isScrollStarted && this.isHorizontalScroll && (parent = getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isInContainerArea && this.isScrollStarted && this.isHorizontalScroll) {
            return true;
        }
        return super.onTouchEvent(event);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NestedViewPager2Container(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ NestedViewPager2Container(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NestedViewPager2Container(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "NestedVP2Container";
    }
}
