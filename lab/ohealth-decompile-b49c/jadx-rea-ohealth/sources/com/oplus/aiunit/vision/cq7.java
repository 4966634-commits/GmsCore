package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes2.dex */
public class cq7 {

    public interface a {
        void a(Drawable drawable, int i);
    }

    public static /* synthetic */ void a(a aVar, int i, Drawable drawable) {
        if (aVar != null) {
            aVar.a(drawable, i);
        }
    }

    public static /* synthetic */ void b(Context context, Bitmap bitmap, add addVar) {
        Drawable drawableD = d(context, c(context, bitmap));
        if (addVar.isDisposed()) {
            f2b.c("FindImageViewUtil", "setBlurBackground() has disposed.");
        } else if (drawableD != null) {
            addVar.onNext(drawableD);
            addVar.onComplete();
        }
    }

    public static Bitmap c(Context context, Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        return ay1.a(context, Bitmap.createBitmap(bitmap, (width * 353) / 1486, (height * 80) / 1760, (width * 780) / 1486, (height * 1597) / 1760), 17.0f);
    }

    public static Drawable d(Context context, Bitmap bitmap) {
        if (context == null || bitmap == null) {
            return null;
        }
        return new LayerDrawable(new Drawable[]{new BitmapDrawable(context.getResources(), bitmap), context.getDrawable(com.heytap.health.watch.watchface.R$drawable.watch_face_find_mask)});
    }

    public static void e(FragmentActivity fragmentActivity, final Bitmap bitmap, final int i, final a aVar) {
        if (fragmentActivity == null) {
            return;
        }
        final Context applicationContext = fragmentActivity.getApplicationContext();
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.zp7
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                cq7.b(applicationContext, bitmap, addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(fragmentActivity))).d(new a04() { // from class: com.oplus.aiunit.vision.bq7
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                cq7.a(aVar, i, (Drawable) obj);
            }
        });
    }
}
