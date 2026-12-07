package com.heytap.health.band.watchface.album;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;

/* loaded from: classes8.dex */
public class BandAlbumDialView extends FrameLayout {
    public ImageView i;
    public ImageView j;

    public BandAlbumDialView(Context context) {
        this(context, null);
    }

    public void setAlbumBg(Bitmap bitmap) {
        this.j.setImageBitmap(bitmap);
    }

    public void setStyleImage(@DrawableRes int i) {
        this.i.setImageResource(i);
    }

    public BandAlbumDialView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setAlbumBg(@DrawableRes int i) {
        this.j.setImageResource(i);
    }

    public BandAlbumDialView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.band_album_dial, this);
        this.i = (ImageView) findViewById(R$id.iv_album_style);
        this.j = (ImageView) findViewById(R$id.iv_album_background);
    }
}
