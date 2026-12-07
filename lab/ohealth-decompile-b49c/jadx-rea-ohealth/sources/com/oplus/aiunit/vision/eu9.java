package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public abstract class eu9 {
    public final czg a;
    public final cd1 b;

    public eu9(Context context, czg czgVar) {
        zlf zlfVar = new zlf();
        this.b = zlfVar;
        zlfVar.a(context);
        this.a = czgVar;
    }

    public abstract <T> ocd<T> a(Bitmap bitmap);
}
