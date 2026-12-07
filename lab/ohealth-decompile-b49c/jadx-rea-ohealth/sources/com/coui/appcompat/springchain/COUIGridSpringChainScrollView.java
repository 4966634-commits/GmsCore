package com.coui.appcompat.springchain;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.np9;
import com.oplus.aiunit.vision.uxn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RequiresApi(29)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001,B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0014R\u0016\u0010!\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0014R\u0016\u0010$\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0014R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/coui/appcompat/springchain/COUIGridSpringChainScrollView;", "Lcom/coui/appcompat/scrollview/COUIScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onFinishInflate", "()V", "Landroid/view/MotionEvent;", "ev", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", ExifInterface.LONGITUDE_EAST, "()Z", "D", NotificationCompat.CATEGORY_EVENT, UserInfo.SEX_FEMALE, "", "distance", "lastDistance", "C", "(FF)F", "", "r0", "I", "hasReleaseSpring", "s0", "downY", "t0", "curDistance", "u0", "Z", "shouldUpdateDownY", "v0", "inheritDistance", "Lcom/oplus/aiunit/vision/np9;", "w0", "Lcom/oplus/aiunit/vision/np9;", "edgeSpringChainViewGroup", "x0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"LongLogTag"})
/* loaded from: classes9.dex */
public final class COUIGridSpringChainScrollView extends COUIScrollView {

    /* renamed from: r0, reason: collision with root package name and from kotlin metadata */
    public int hasReleaseSpring;

    /* renamed from: s0, reason: from kotlin metadata */
    public float downY;

    /* renamed from: t0, reason: from kotlin metadata */
    public float curDistance;

    /* renamed from: u0, reason: from kotlin metadata */
    public boolean shouldUpdateDownY;

    /* renamed from: v0, reason: from kotlin metadata */
    public float inheritDistance;

    /* renamed from: w0, reason: from kotlin metadata */
    @Nullable
    public np9 edgeSpringChainViewGroup;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COUIGridSpringChainScrollView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setEnableVibrator(false);
        setCustomOverScrollDistFactor(0.3f);
        setOverScrollMode(0);
    }

    public final float C(float distance, float lastDistance) {
        if (lastDistance * distance <= 0.0f) {
            return distance;
        }
        np9 np9Var = this.edgeSpringChainViewGroup;
        return (RangesKt.coerceAtMost(RangesKt.coerceAtLeast(1 - Math.abs(lastDistance / RangesKt.coerceAtMost(RangesKt.coerceAtLeast(((getHeight() * 0.5f) - Math.abs(np9Var != null ? np9Var.e() : 0.0f)) / 0.25f, 0.0f), (getHeight() * 0.5f) / 0.25f)), 0.0f), 1.0f) * (distance - lastDistance)) + lastDistance;
    }

    public final boolean D() {
        View childAt = getChildAt(0);
        return childAt != null && getScrollY() + getHeight() >= childAt.getMeasuredHeight();
    }

    public final boolean E() {
        return getScrollY() <= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean F(MotionEvent event) {
        int iIntValue;
        np9 np9Var;
        float rawY = event.getRawY(uxn.e(event, event.getActionIndex()));
        int action = event.getAction() & 255;
        if (action == 0) {
            this.downY = rawY;
            this.curDistance = 0.0f;
            this.inheritDistance = 0.0f;
            np9 np9Var2 = this.edgeSpringChainViewGroup;
            if ((np9Var2 != null ? Integer.valueOf(np9Var2.a()) : null) != null) {
                np9 np9Var3 = this.edgeSpringChainViewGroup;
                Integer numValueOf = np9Var3 != null ? Integer.valueOf(np9Var3.a()) : null;
                Intrinsics.checkNotNull(numValueOf);
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            this.hasReleaseSpring = iIntValue;
            if (iIntValue != 0 && (np9Var = this.edgeSpringChainViewGroup) != null) {
                np9Var.d();
            }
            Log.d("EdgeSpringChainScrollView", "onEdgeSpringEvent : ACTION_DOWN : hasReleaseSpring=:" + this.hasReleaseSpring);
        } else if (action == 1) {
            this.curDistance = C((rawY - this.downY) + this.inheritDistance, this.curDistance);
            Log.d("EdgeSpringChainScrollView", "onEdgeSpringEvent : ACTION_UP/CANCEL : curDistance=:" + this.curDistance + " ,isReachTopEdge()=:" + E() + " ,isReachBottomEdge()=:" + D() + " ,hasReleaseSpring=:" + this.hasReleaseSpring);
            if (this.curDistance > 0.0f && E()) {
                np9 np9Var4 = this.edgeSpringChainViewGroup;
                if (np9Var4 != null) {
                    np9Var4.c(1);
                }
                return true;
            }
            if (this.curDistance < 0.0f && D()) {
                np9 np9Var5 = this.edgeSpringChainViewGroup;
                if (np9Var5 != null) {
                    np9Var5.c(2);
                }
                return true;
            }
            if (this.hasReleaseSpring != 0) {
                this.downY = rawY;
                np9 np9Var6 = this.edgeSpringChainViewGroup;
                if (np9Var6 != null) {
                    np9Var6.c(0);
                }
            } else {
                this.downY = rawY;
            }
        } else if (action == 2) {
            if (this.shouldUpdateDownY) {
                this.downY = rawY;
                this.shouldUpdateDownY = false;
            }
            float fC = C((rawY - this.downY) + this.inheritDistance, this.curDistance);
            this.curDistance = fC;
            if (fC > 0.0f && E()) {
                np9 np9Var7 = this.edgeSpringChainViewGroup;
                if (np9Var7 != null) {
                    np9Var7.b(this.curDistance, 1);
                }
                return true;
            }
            if (this.curDistance < 0.0f && D()) {
                np9 np9Var8 = this.edgeSpringChainViewGroup;
                if (np9Var8 != null) {
                    np9Var8.b(this.curDistance, 2);
                }
                return true;
            }
            if (this.hasReleaseSpring != 0) {
                this.downY = rawY;
                np9 np9Var9 = this.edgeSpringChainViewGroup;
                if (np9Var9 != null) {
                    np9Var9.b(0.0f, 0);
                }
            } else {
                this.downY = rawY;
            }
        } else if (action != 3) {
            if (action == 5 || action == 6) {
                this.inheritDistance = this.curDistance;
                this.shouldUpdateDownY = true;
                Log.d("EdgeSpringChainScrollView", "onEdgeSpringEvent : ACTION_POINTER_DOWN/UP : inheritDistance=:" + this.inheritDistance);
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() <= 0 || !(getChildAt(0) instanceof np9)) {
            return;
        }
        KeyEvent.Callback childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.coui.appcompat.springchain.ICOUIGridSpringChainViewGroup");
        this.edgeSpringChainViewGroup = (np9) childAt;
    }

    @Override // com.coui.appcompat.scrollview.COUIScrollView, android.widget.ScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        F(ev);
        return super.onTouchEvent(ev);
    }
}
