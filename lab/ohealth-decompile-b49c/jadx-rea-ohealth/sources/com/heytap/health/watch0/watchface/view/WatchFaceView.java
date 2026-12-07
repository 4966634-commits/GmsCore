package com.heytap.health.watch0.watchface.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.R$drawable;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.oplus.aiunit.vision.hf8;
import com.oplus.aiunit.vision.rnp;

/* loaded from: classes2.dex */
public class WatchFaceView extends FrameLayout {
    public final Context i;
    public final ImageView j;
    public final RoundedImageView k;
    public int l;
    public int m;

    public WatchFaceView(Context context) {
        this(context, null);
    }

    public final int a(float f) {
        return ((int) Math.ceil((f * this.i.getResources().getDisplayMetrics().density) + 0.5f)) + 2;
    }

    public void b(Context context, Proto.DeviceInfo deviceInfo) {
        hf8.a(context, rnp.j().g(deviceInfo).k().getIdFilePath(), R$drawable.watch_id_default_rs, this.j);
    }

    public ImageView getIvWatchFaceImage() {
        return this.k;
    }

    public int getLayout() {
        return R$layout.watch_face_op_view_general_watch_face;
    }

    public void setWatchFaceImage(Bitmap bitmap) {
        this.k.setImageBitmap(bitmap);
    }

    public void setWatchFaceInfo(Proto.DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return;
        }
        this.l = a(deviceInfo.getScreenWidth() / 3.0f);
        this.m = a(deviceInfo.getScreenHeight() / 3.0f);
        Proto.ScreenType screenType = deviceInfo.getScreenType();
        if (screenType == Proto.ScreenType.SCREEN_TYPE_OVAL) {
            this.k.setOval(true);
        } else if (screenType == Proto.ScreenType.SCREEN_TYPE_SQUARE) {
            this.k.setOval(false);
        }
        b(this.i, deviceInfo);
    }

    public WatchFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WatchFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = 402;
        this.m = 476;
        View.inflate(context, getLayout(), this);
        this.i = context;
        this.j = (ImageView) findViewById(R$id.iv_watch_face_background);
        this.k = (RoundedImageView) findViewById(R$id.iv_watch_face_content);
    }
}
