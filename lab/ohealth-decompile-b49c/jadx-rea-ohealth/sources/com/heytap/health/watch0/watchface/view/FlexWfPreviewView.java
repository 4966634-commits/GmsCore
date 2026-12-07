package com.heytap.health.watch0.watchface.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.k1p;

/* loaded from: classes2.dex */
public class FlexWfPreviewView extends RoundedImageView {
    public float A;
    public Proto.DeviceInfo B;

    public FlexWfPreviewView(Context context) {
        super(context);
        this.A = 1.0f;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setDeviceInfo(size);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (size * this.A), 1073741824));
    }

    public void setDeviceInfo(Proto.DeviceInfo deviceInfo) {
        this.B = deviceInfo;
    }

    public void setHWScale(float f) {
        this.A = f;
        requestLayout();
    }

    private void setDeviceInfo(int i) {
        Proto.DeviceInfo deviceInfo = this.B;
        if (deviceInfo != null) {
            Proto.ScreenType screenType = deviceInfo.getScreenType();
            if (screenType == Proto.ScreenType.SCREEN_TYPE_OVAL) {
                setOval(true);
                return;
            }
            if (screenType == Proto.ScreenType.SCREEN_TYPE_SQUARE) {
                setOval(false);
                int screenWidth = this.B.getScreenWidth();
                int screenHeight = this.B.getScreenHeight();
                this.A = screenHeight / screenWidth;
                hnp.a("FlexWfPreviewView", "[setDeviceInfo] screenWidth " + screenWidth + " screenHeight " + screenHeight);
                setCornerRadius(k1p.k(getContext(), this.B, i));
            }
        }
    }

    public FlexWfPreviewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A = 1.0f;
    }

    public FlexWfPreviewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A = 1.0f;
    }
}
