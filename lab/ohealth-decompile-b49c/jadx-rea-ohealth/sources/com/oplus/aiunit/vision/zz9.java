package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.asm.Opcodes;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes9.dex */
public class zz9 {
    public static final Object d = new Object();

    @Nullable
    public final Context a;
    public final String b;
    public final Map<String, j5b> c;

    public zz9(Drawable.Callback callback, String str, xz9 xz9Var, Map<String, j5b> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.b = str;
        } else {
            this.b = str + '/';
        }
        this.c = map;
        d(xz9Var);
        if (callback instanceof View) {
            this.a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.a = null;
        }
    }

    @Nullable
    public Bitmap a(String str) {
        j5b j5bVar = this.c.get(str);
        if (j5bVar == null) {
            return null;
        }
        Bitmap bitmapB = j5bVar.b();
        if (bitmapB != null) {
            return bitmapB;
        }
        Context context = this.a;
        if (context == null) {
            return null;
        }
        String strC = j5bVar.c();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = Opcodes.IF_ICMPNE;
        if (strC.startsWith("data:") && strC.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strC.substring(strC.indexOf(44) + 1), 0);
                return c(str, t9o.m(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), j5bVar.f(), j5bVar.d()));
            } catch (IllegalArgumentException e) {
                t2b.d("data URL did not have correct base64 format.", e);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.b + strC), null, options);
                if (bitmapDecodeStream != null) {
                    return c(str, t9o.m(bitmapDecodeStream, j5bVar.f(), j5bVar.d()));
                }
                t2b.c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e2) {
                t2b.d("Unable to decode image `" + str + "`.", e2);
                return null;
            }
        } catch (IOException e3) {
            t2b.d("Unable to open asset.", e3);
            return null;
        }
    }

    public boolean b(Context context) {
        if (this.a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.a;
    }

    public final Bitmap c(String str, @Nullable Bitmap bitmap) {
        synchronized (d) {
            this.c.get(str).g(bitmap);
        }
        return bitmap;
    }

    public void d(@Nullable xz9 xz9Var) {
    }
}
