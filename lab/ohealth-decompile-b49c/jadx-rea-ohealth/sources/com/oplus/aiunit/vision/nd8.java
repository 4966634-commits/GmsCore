package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;

/* loaded from: classes9.dex */
public class nd8 extends zk6<GifDrawable> implements x6a {
    public nd8(GifDrawable gifDrawable) {
        super(gifDrawable);
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    public Class<GifDrawable> a() {
        return GifDrawable.class;
    }

    @Override // com.oplus.aiunit.vision.d0h
    public int getSize() {
        return ((GifDrawable) this.i).i();
    }

    @Override // com.oplus.aiunit.vision.zk6, com.oplus.aiunit.vision.x6a
    public void initialize() {
        ((GifDrawable) this.i).e().prepareToDraw();
    }

    @Override // com.oplus.aiunit.vision.d0h
    public void recycle() {
        ((GifDrawable) this.i).stop();
        ((GifDrawable) this.i).k();
    }
}
