package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.widget.ImageView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.album.bean.TimeStyleBitmaps;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import java.io.File;

/* loaded from: classes2.dex */
public class m4a {
    public static /* synthetic */ void a(vfl vflVar, boolean z, TimeStyleBitmaps timeStyleBitmaps) throws Throwable {
        jn1.s(timeStyleBitmaps.getUpBitmap(), vflVar.l(z, true));
        jn1.s(timeStyleBitmaps.getDownBitmap(), vflVar.l(z, false));
    }

    public static /* synthetic */ void b(String str, Context context, int i, int i2, Proto.DeviceInfo deviceInfo, add addVar) {
        Bitmap bitmapDecodeResource;
        hnp.d("ImageUtil", "generateMergeRoundImage: " + str);
        if (TextUtils.isEmpty(str)) {
            bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), com.heytap.health.watch0.watchface.R$drawable.watch_face_album_error_photo);
        } else {
            try {
                bitmapDecodeResource = BitmapFactory.decodeFile(str);
            } catch (Exception e) {
                hnp.d("ImageUtil", "[generateMergeRoundImage] FileNotFoundException " + e.getMessage());
                bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), com.heytap.health.watch0.watchface.R$drawable.watch_face_album_error_photo);
            }
        }
        Bitmap bitmapG = jn1.g(bitmapDecodeResource, i, i2);
        Bitmap bitmapT = jn1.t(bitmapG, i, i2);
        deviceInfo.getScreenType();
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(context.getResources(), com.heytap.health.watch0.watchface.R$drawable.watch_face_album_surface_rs_default_up);
        Bitmap bitmapJ = jn1.j(bitmapT, bitmapDecodeResource2);
        Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource(context.getResources(), com.heytap.health.watch0.watchface.R$drawable.watch_face_album_surface_rs_default_down);
        Bitmap bitmapJ2 = jn1.j(bitmapT, bitmapDecodeResource3);
        jn1.n(bitmapT);
        jn1.n(bitmapG);
        jn1.n(bitmapDecodeResource2);
        jn1.n(bitmapDecodeResource3);
        addVar.onNext(new TimeStyleBitmaps(bitmapJ, bitmapJ2));
    }

    public static String c(String str, vfl vflVar) {
        return vflVar.p() + "/" + q6b.a(str) + ".jpg";
    }

    public static ocd d(Context context, final boolean z, String str, Proto.DeviceInfo deviceInfo, final vfl vflVar) {
        return e(context, deviceInfo, str, deviceInfo.getScreenWidth(), deviceInfo.getScreenHeight()).E(new a04() { // from class: com.oplus.aiunit.vision.d4a
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                m4a.a(vflVar, z, (TimeStyleBitmaps) obj);
            }
        });
    }

    public static ocd e(final Context context, final Proto.DeviceInfo deviceInfo, final String str, final int i, final int i2) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.f4a
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                m4a.b(str, context, i, i2, deviceInfo, addVar);
            }
        });
    }

    public static void f(Context context, String str, ImageView imageView) {
        com.bumptech.glide.a.t(context).x(str).a(new xyg().f(ta6.b).j(com.heytap.health.watch0.watchface.R$drawable.watch_face_album_error_photo)).I0(imageView);
    }

    public static void g(Context context, String str, ImageView imageView, vfl vflVar) {
        String strC = c(str, vflVar);
        if (new File(strC).exists()) {
            str = strC;
        }
        com.bumptech.glide.a.t(context).w(str).j(com.heytap.health.watch0.watchface.R$drawable.watch_face_album_error_photo).I0(imageView);
    }

    public static void h(ImageView imageView, BaseWatchFaceBean baseWatchFaceBean) {
        if (imageView == null || baseWatchFaceBean == null) {
            hnp.b("ImageUtil", "[showWf] --> imageView == null || bean == null");
        } else if (baseWatchFaceBean instanceof WatchFaceBean) {
            imageView.setImageBitmap(((WatchFaceBean) baseWatchFaceBean).getBitmap());
        } else {
            hf8.d(jf8.a(), baseWatchFaceBean.getCurrentPreviewUrl(), com.heytap.health.watch0.watchface.R$drawable.watch_face_rs_default_img, imageView);
        }
    }

    public static void i(ImageView imageView, String str) {
        if (imageView == null || str == null) {
            hnp.b("ImageUtil", "[showWfStyle] --> imageView == null || url == null");
        } else {
            hf8.d(jf8.a(), str, com.heytap.health.watch0.watchface.R$drawable.watch_face_rs_default_img, imageView);
        }
    }
}
