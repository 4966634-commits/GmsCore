package com.heytap.health.watch.watchface.business.main.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.VideoView;
import com.heytap.health.watch.watchface.R$dimen;

/* loaded from: classes2.dex */
public class WatchFaceVideoView extends VideoView {

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) throws Resources.NotFoundException {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), WatchFaceVideoView.this.getResources().getDimensionPixelSize(R$dimen.watch_face_radius_20));
        }
    }

    public WatchFaceVideoView(Context context) {
        this(context, null);
    }

    public final void a() {
        setOutlineProvider(new a());
        setClipToOutline(true);
    }

    @Override // android.widget.VideoView, android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.getDefaultSize(getWidth(), i), View.getDefaultSize(getHeight(), i2));
    }

    public WatchFaceVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WatchFaceVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
