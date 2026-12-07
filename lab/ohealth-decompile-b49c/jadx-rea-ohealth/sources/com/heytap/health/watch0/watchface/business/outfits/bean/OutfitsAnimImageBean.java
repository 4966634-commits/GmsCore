package com.heytap.health.watch0.watchface.business.outfits.bean;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public class OutfitsAnimImageBean {
    private Bitmap mBitmap;
    private int mCenterX;
    private int mCenterY;
    private int mRadius;

    public OutfitsAnimImageBean(Bitmap bitmap, int i, int i2, int i3) {
        this.mBitmap = bitmap;
        this.mRadius = i;
        this.mCenterX = i2;
        this.mCenterY = i3;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public int getCenterX() {
        return this.mCenterX;
    }

    public int getCenterY() {
        return this.mCenterY;
    }

    public int getRadius() {
        return this.mRadius;
    }
}
