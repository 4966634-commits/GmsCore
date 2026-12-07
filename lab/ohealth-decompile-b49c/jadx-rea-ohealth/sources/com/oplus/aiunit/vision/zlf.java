package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.health.watch.watchface.business.outfits.transfor.algorithm.StripeSVMClassifier;

/* loaded from: classes2.dex */
public class zlf extends cd1 {
    public StripeSVMClassifier a;

    @Override // com.oplus.aiunit.vision.cd1
    public int a(Context context) {
        StripeSVMClassifier stripeSVMClassifierD = StripeSVMClassifier.d();
        this.a = stripeSVMClassifierD;
        stripeSVMClassifierD.e(context);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.cd1
    public int b(Bitmap bitmap) {
        if (rg3.n(bitmap, 30, 0.7f)) {
            return 6;
        }
        return j13.a(this.a.f(bitmap));
    }
}
