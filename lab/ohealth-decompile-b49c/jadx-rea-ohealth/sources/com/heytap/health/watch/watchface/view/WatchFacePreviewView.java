package com.heytap.health.watch.watchface.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.view.SimpleVideoView;
import com.oplus.aiunit.vision.hnp;
import java.io.IOException;

/* loaded from: classes2.dex */
public class WatchFacePreviewView extends FrameLayout {
    public final Context i;
    public final COUIRoundImageView j;
    public final SimpleVideoView k;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
        }
    }

    public class b extends SimpleVideoView.c {
        public b() {
        }

        @Override // com.heytap.health.watch.watchface.view.SimpleVideoView.c
        public void a() {
            hnp.a("WatchFacePreviewView", "onVideoCompleted");
            WatchFacePreviewView.this.setVideoVisible(false);
        }
    }

    public WatchFacePreviewView(Context context) {
        this(context, null);
    }

    public void a(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.k.setVideoUrl(str);
        this.k.n();
    }

    public ImageView getIvWatchFaceImage() {
        return this.j;
    }

    public int getLayout() {
        return R$layout.watch_face_general_preview_view;
    }

    public SimpleVideoView getVideoView() {
        return this.k;
    }

    public void setVideoVisible(boolean z) {
        this.j.setVisibility(z ? 8 : 0);
        this.k.setVisibility(z ? 0 : 8);
    }

    public void setWatchFaceImage(Bitmap bitmap) {
        this.j.setImageBitmap(bitmap);
    }

    public WatchFacePreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WatchFacePreviewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, getLayout(), this);
        this.i = context;
        this.j = (COUIRoundImageView) findViewById(R$id.iv_preview_img);
        SimpleVideoView simpleVideoView = (SimpleVideoView) findViewById(R$id.vb_preview_video);
        this.k = simpleVideoView;
        simpleVideoView.setOutlineProvider(new a());
        simpleVideoView.setClipToOutline(true);
        simpleVideoView.setOnVideoListener(new b());
    }
}
