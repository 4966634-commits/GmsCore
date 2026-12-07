package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.xn0;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes3.dex */
public final class a implements Runnable {
    public a(ImageManager imageManager, @Nullable Uri uri, Bitmap bitmap, boolean z, CountDownLatch countDownLatch) {
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xn0.a("OnBitmapLoadedRunnable must be executed in the main thread");
        throw null;
    }
}
