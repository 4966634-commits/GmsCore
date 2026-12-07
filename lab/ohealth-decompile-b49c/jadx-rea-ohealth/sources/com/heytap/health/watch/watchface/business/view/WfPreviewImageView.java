package com.heytap.health.watch.watchface.business.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.heytap.health.ui.R$styleable;
import com.heytap.health.ui.widget.CircleImageView;
import com.heytap.health.watch.watchface.business.view.a;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.hnp;

/* loaded from: classes2.dex */
public class WfPreviewImageView extends CircleImageView {
    public static final int W = Color.parseColor("#FF4F4F4F");
    public static final int d0 = Color.parseColor("#66000000");
    public Proto.DeviceInfo L;
    public float M;
    public int Q;
    public int R;

    public WfPreviewImageView(Context context) {
        this(context, null);
    }

    private void init() {
        setBorderColor(W);
        setBorderWidth(this.Q);
        setInterBorderColor(d0);
        int iDp2px = DensityUtil.dp2px(getContext(), 6.0f);
        this.R = iDp2px;
        setInterBorderWidth(iDp2px);
        j();
    }

    @Override // android.view.View
    public void getLocationOnScreen(int[] iArr) {
        super.getLocationOnScreen(iArr);
        int i = this.Q + this.R;
        iArr[0] = iArr[0] + i;
        iArr[1] = iArr[1] + i;
    }

    @Override // android.view.View
    public int getMinimumHeight() {
        return Math.max((getHeight() - (this.Q * 2)) - (this.R * 2), 0);
    }

    @Override // android.view.View
    public int getMinimumWidth() {
        return Math.max((getWidth() - (this.Q * 2)) - (this.R * 2), 0);
    }

    public final void i(a.C0424a c0424a) {
        if (c0424a.f) {
            setType(0);
        } else {
            setType(1);
        }
        setRoundRadius((int) c0424a.e);
        j();
    }

    public final void j() {
        if (getDrawable() == null) {
            setImageDrawable(new ColorDrawable(0));
        }
    }

    public a.C0424a k(int i) {
        if (this.L != null) {
            a.C0424a c0424aA = a.a(getContext(), this.L, i, this.Q, this.R);
            hnp.a("WfPreviewImageView", "resolvePreviewMetrics(withDevice): outerIn=" + i + ", measuredOuter=" + c0424aA.a + "x" + c0424aA.b + ", measuredContent=" + c0424aA.c + "x" + c0424aA.d + ", cornerRaw=" + c0424aA.e + ", cornerApplied=" + ((int) c0424aA.e) + ", screenType=" + this.L.getScreenType());
            return c0424aA;
        }
        int iMax = Math.max(i, 1);
        int i2 = (this.Q * 2) + (this.R * 2);
        int iMax2 = Math.max(iMax - i2, 1);
        int i3 = (int) ((iMax2 * this.M) + i2);
        a.C0424a c0424a = new a.C0424a(iMax, Math.max(i3, 1), iMax2, Math.max(i3 - i2, 1), Math.min(iMax2, r7) / 2.0f, true);
        hnp.a("WfPreviewImageView", "resolvePreviewMetrics(noDevice): outerIn=" + i + ", outer=" + c0424a.a + "x" + c0424a.b + ", content=" + c0424a.c + "x" + c0424a.d + ", corner=" + c0424a.e + ", scale=" + this.M);
        return c0424a;
    }

    @Override // com.heytap.health.ui.widget.CircleImageView, android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        a.C0424a c0424aK = k(size);
        i(c0424aK);
        hnp.a("WfPreviewImageView", "onMeasure: requestSize=" + size + ", outer=" + c0424aK.a + "x" + c0424aK.b + ", content=" + c0424aK.c + "x" + c0424aK.d + ", oval=" + c0424aK.f + ", cornerApplied=" + ((int) c0424aK.e) + ", border=" + this.Q + ", interBorder=" + this.R);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(c0424aK.a, 1073741824), View.MeasureSpec.makeMeasureSpec(c0424aK.b, 1073741824));
    }

    @Override // com.heytap.health.ui.widget.CircleImageView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        hnp.a("WfPreviewImageView", "onSizeChanged: view=" + i + "x" + i2 + ", old=" + i3 + "x" + i4 + ", minContent=" + getMinimumWidth() + "x" + getMinimumHeight());
    }

    public void setDeviceInfo(Proto.DeviceInfo deviceInfo) {
        this.L = deviceInfo;
        requestLayout();
    }

    public void setHWScale(float f) {
        this.M = f;
        requestLayout();
    }

    public WfPreviewImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WfPreviewImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Q = context.obtainStyledAttributes(attributeSet, R$styleable.WfPreviewImageView, i, 0).getDimensionPixelSize(R$styleable.WfPreviewImageView_civ_out_border_width, DensityUtil.dp2px(getContext(), 2.0f));
        init();
    }

    private void setDeviceInfo(int i) {
        Proto.DeviceInfo deviceInfo = this.L;
        if (deviceInfo != null) {
            Proto.ScreenType screenType = deviceInfo.getScreenType();
            if (screenType == Proto.ScreenType.SCREEN_TYPE_OVAL) {
                setType(0);
                this.M = 1.0f;
            } else if (screenType == Proto.ScreenType.SCREEN_TYPE_SQUARE) {
                setType(1);
                this.M = this.L.getScreenHeight() / this.L.getScreenWidth();
            }
        }
    }
}
