package com.heytap.health.watch0.watchface.business.main.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.heytap.health.base.view.TextureVideoView;
import com.heytap.health.watch0.watchface.R$dimen;

/* loaded from: classes2.dex */
public class WatchFaceVideoView extends TextureVideoView {

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) throws Resources.NotFoundException {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), WatchFaceVideoView.this.getResources().getDimensionPixelSize(R$dimen.watch_face_margin_26));
        }
    }

    public WatchFaceVideoView(Context context) {
        this(context, null);
    }

    public final void A() {
        setOutlineProvider(new a());
        setClipToOutline(true);
    }

    public WatchFaceVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WatchFaceVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A();
    }
}
