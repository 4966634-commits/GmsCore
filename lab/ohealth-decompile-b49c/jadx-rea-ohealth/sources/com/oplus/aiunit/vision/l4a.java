package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.google.common.base.Optional;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.business.album.bean.TimeStyleBitmaps;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.heytap.health.watch.watchface.view.WfPreviewImageView;
import java.io.File;

/* loaded from: classes2.dex */
public class l4a {

    public class a extends vji<Bitmap> {
        public final /* synthetic */ View l;
        public final /* synthetic */ String m;

        public a(View view, String str) {
            this.l = view;
            this.m = str;
        }

        @Override // com.oplus.aiunit.vision.ikm
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void f(@NonNull Bitmap bitmap, @Nullable utn<? super Bitmap> utnVar) {
            if (TextUtils.equals((String) this.l.getTag(), this.m)) {
                l4a.q(this.l, bitmap);
            }
        }
    }

    public static /* synthetic */ void a(hto htoVar, boolean z, TimeStyleBitmaps timeStyleBitmaps) throws Throwable {
        in1.K(timeStyleBitmaps.getUpBitmap(), htoVar.f(true, z, true));
        in1.K(timeStyleBitmaps.getDownBitmap(), htoVar.f(true, z, false));
    }

    public static /* synthetic */ void b(hto htoVar, boolean z, TimeStyleBitmaps timeStyleBitmaps) throws Throwable {
        in1.K(timeStyleBitmaps.getUpBitmap(), htoVar.f(false, z, true));
        in1.K(timeStyleBitmaps.getDownBitmap(), htoVar.f(false, z, false));
    }

    public static /* synthetic */ void e(View view, Optional optional) {
        if (optional.isPresent()) {
            r(view, (Drawable) optional.get());
        }
    }

    public static /* synthetic */ void f(String str, Context context, int i, int i2, add addVar) {
        Bitmap bitmapU = TextUtils.isEmpty(str) ? in1.U(in1.o(BitmapFactory.decodeResource(context.getResources(), com.heytap.health.watch.watchface.R$drawable.watch_face_album_error_photo), i, i2), i, i2) : in1.a(str, i, i2);
        addVar.onNext(new TimeStyleBitmaps(in1.v(bitmapU, BitmapFactory.decodeResource(context.getResources(), com.heytap.health.watch.watchface.R$drawable.watch_face_album_surface_default_up)), in1.v(bitmapU, BitmapFactory.decodeResource(context.getResources(), com.heytap.health.watch.watchface.R$drawable.watch_face_album_surface_default_down))));
    }

    public static String h(String str) {
        return hto.k().j() + "/" + p6b.b(str) + ".jpg";
    }

    public static void i(Context context, View view, int i, String str) {
        Bitmap bitmapDecodeResource;
        view.setTag(str);
        try {
            bitmapDecodeResource = BitmapFactory.decodeFile(str);
        } catch (Exception e) {
            hnp.g("ImageUtil", "[directLoadPreviewPic] Exception " + e.getMessage() + ",path:" + str);
            bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i);
        }
        if (TextUtils.equals((String) view.getTag(), str)) {
            q(view, bitmapDecodeResource);
        }
    }

    public static ocd j(Context context, final boolean z, String str) {
        final hto htoVarK = hto.k();
        return k(context, str, htoVarK.w(), htoVarK.v()).N(new g98() { // from class: com.oplus.aiunit.vision.h4a
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                TimeStyleBitmaps timeStyleBitmaps = (TimeStyleBitmaps) obj;
                return ocd.d0(new TimeStyleBitmaps(in1.E(timeStyleBitmaps.getUpBitmap(), 0.0f), in1.E(timeStyleBitmaps.getDownBitmap(), 0.0f)));
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.i4a
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                l4a.a(htoVarK, z, (TimeStyleBitmaps) obj);
            }
        });
    }

    public static ocd k(final Context context, final String str, final int i, final int i2) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.k4a
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                l4a.f(str, context, i, i2, addVar);
            }
        });
    }

    public static ocd l(Context context, final boolean z, String str) {
        final hto htoVarK = hto.k();
        Resources resources = context.getResources();
        return k(context, str, resources.getDimensionPixelSize(com.heytap.health.watch.watchface.R$dimen.watch_face_base_surface_big_watch_face_width), resources.getDimensionPixelSize(com.heytap.health.watch.watchface.R$dimen.watch_face_base_surface_big_watch_face_height)).N(new g98() { // from class: com.oplus.aiunit.vision.e4a
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                TimeStyleBitmaps timeStyleBitmaps = (TimeStyleBitmaps) obj;
                return ocd.d0(new TimeStyleBitmaps(in1.E(timeStyleBitmaps.getUpBitmap(), 0.0f), in1.E(timeStyleBitmaps.getDownBitmap(), 0.0f)));
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.g4a
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                l4a.b(htoVarK, z, (TimeStyleBitmaps) obj);
            }
        });
    }

    public static void m(Context context, View view, int i, String str) {
        view.setTag(str);
        if8.f(context, str, i, new a(view, str));
    }

    public static void n(Context context, String str, ImageView imageView) {
        com.bumptech.glide.a.t(context).x(str).a(new xyg().f(ta6.b).j(com.heytap.health.watch.watchface.R$drawable.watch_face_album_error_photo)).I0(imageView);
    }

    public static void o(Context context, String str, ImageView imageView, ufl uflVar) {
        File file = new File(str);
        if (!file.exists()) {
            file = new File(uflVar.m() + "/" + p6b.b(str) + ".jpg");
        }
        com.bumptech.glide.a.t(context).u(file).a(new xyg().f(ta6.d).j(com.heytap.health.watch.watchface.R$drawable.watch_face_album_error_photo)).I0(imageView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void p(Context context, String str, ImageView imageView) {
        File file = new File(h(str));
        if (file.exists()) {
            str = file;
        }
        com.bumptech.glide.a.t(context).w(str).j(com.heytap.health.watch.watchface.R$drawable.watch_face_album_error_photo).I0(imageView);
    }

    public static void q(View view, @NonNull Bitmap bitmap) {
        if (view instanceof RoundedImageView) {
            ((RoundedImageView) view).setImageBitmap(bitmap);
            return;
        }
        if (view instanceof WfPreviewImageView) {
            ((WfPreviewImageView) view).setImageBitmap(bitmap);
            return;
        }
        if (view instanceof WatchFaceView) {
            ((WatchFaceView) view).setWatchFaceImage(bitmap);
            return;
        }
        hnp.b("ImageUtil", "[showWfStyle] --> not support ImageView Type " + view);
    }

    public static void r(View view, @NonNull Drawable drawable) {
        if (view instanceof RoundedImageView) {
            ((RoundedImageView) view).setImageDrawable(drawable);
            return;
        }
        if (view instanceof WfPreviewImageView) {
            ((WfPreviewImageView) view).setImageDrawable(drawable);
            return;
        }
        if (view instanceof WatchFaceView) {
            ((WatchFaceView) view).setWatchFaceDrawable(drawable);
            return;
        }
        hnp.b("ImageUtil", "[showWfStyle] --> not support ImageView Type " + view);
    }

    public static void s(ImageView imageView, String str) {
        if (imageView == null || str == null) {
            hnp.b("ImageUtil", "[showImage] --> imageView == null || url == null");
        } else {
            com.bumptech.glide.a.t(jf8.a()).x(str).f(ta6.d).I0(imageView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void t(Context context, Proto.DeviceInfo deviceInfo, final View view, BaseWatchFaceBean baseWatchFaceBean) {
        if (view == null || baseWatchFaceBean == null) {
            hnp.b("ImageUtil", "[showWfAndStyle] --> imageView == null || bean == null");
            return;
        }
        hnp.a("ImageUtil", "[showWfAndStyle] --> bean " + baseWatchFaceBean);
        int i = com.heytap.health.watch.watchface.R$drawable.watch_face_default_bg;
        WatchFace companionWatchFace = baseWatchFaceBean.getCompanionWatchFace();
        if (companionWatchFace != null) {
            companionWatchFace.getRecyclablePreview().get().toLiveData().observe((LifecycleOwner) context, new Observer() { // from class: com.oplus.aiunit.vision.j4a
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    l4a.e(view, (Optional) obj);
                }
            });
            return;
        }
        String currentPreviewUrl = baseWatchFaceBean.getCurrentPreviewUrl();
        if (TextUtils.isEmpty(currentPreviewUrl)) {
            q(view, BitmapFactory.decodeResource(context.getResources(), i));
            return;
        }
        hnp.a("ImageUtil", "showWfAndStyle previewUrl " + currentPreviewUrl);
        if (nto.h(baseWatchFaceBean.getWfUnique(), baseWatchFaceBean.getWfPkgName())) {
            i(context, view, i, currentPreviewUrl);
        } else {
            m(context, view, i, currentPreviewUrl);
        }
    }

    public static void u(ImageView imageView, StyleBean styleBean, Proto.DeviceInfo deviceInfo) {
        if (imageView == null || styleBean == null) {
            hnp.b("ImageUtil", "[showWfStyle] --> imageView == null || url == null");
        } else if (styleBean.getPreviewDrawable() != null) {
            r(imageView, styleBean.getPreviewDrawable());
        } else {
            w(imageView, styleBean.getPreviewUrl(), com.heytap.health.watch.watchface.R$drawable.watch_face_default_bg);
        }
    }

    public static void v(ImageView imageView, String str) {
        if (imageView == null || str == null) {
            hnp.b("ImageUtil", "[showWfStyle] --> imageView == null || url == null");
        } else {
            w(imageView, str, com.heytap.health.watch.watchface.R$drawable.watch_face_default_bg);
        }
    }

    public static void w(ImageView imageView, String str, int i) {
        if (imageView == null || str == null) {
            hnp.b("ImageUtil", "[showWfStyle] --> imageView == null || url == null");
        } else {
            if8.e(jf8.a(), str, i, imageView);
        }
    }

    public static void x(ImageView imageView, String str, int i, Proto.DeviceInfo deviceInfo) {
        if (imageView == null || str == null) {
            hnp.b("ImageUtil", "[showWfStyle] --> imageView == null || url == null");
        } else {
            if8.i(jf8.a(), str, i, deviceInfo.getScreenWidth(), deviceInfo.getScreenHeight(), imageView);
        }
    }

    public static void y(ImageView imageView, String str, Proto.DeviceInfo deviceInfo) {
        if (imageView == null || str == null) {
            hnp.b("ImageUtil", "[showWfStyle] --> imageView == null || url == null");
        } else {
            w(imageView, str, com.heytap.health.watch.watchface.R$drawable.watch_face_default_bg);
        }
    }
}
