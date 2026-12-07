package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.heytap.health.watch.watchface.business.watchfacecenter.view.ClipImageView;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class kc4 {
    public String a;
    public float[] b;
    public Bitmap c;
    public ClipImageView.CropParams d;

    public kc4(String str, float[] fArr, Bitmap bitmap, ClipImageView.CropParams cropParams) {
        this.a = str;
        this.b = fArr;
        this.c = bitmap;
        this.d = cropParams;
    }

    public Bitmap a() {
        return this.c;
    }

    public ClipImageView.CropParams b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public float[] d() {
        return this.b;
    }

    public String toString() {
        return "CropViewTransInfo{mPath='" + this.a + "', mScaleMatrix=" + Arrays.toString(this.b) + ", mBitmap=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
