package com.oplus.aiunit.vision;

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

/* loaded from: classes7.dex */
public class yz9 {
    public static final Object d = new Object();
    public final Context a;
    public final String b;
    public final Map<String, ou6> c;

    public yz9(Drawable.Callback callback, String str, wz9 wz9Var, Map<String, ou6> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.b = str;
        } else {
            this.b = str + '/';
        }
        this.c = map;
        d(wz9Var);
        if (callback instanceof View) {
            this.a = ((View) callback).getContext().getApplicationContext();
        } else {
            p2b.c("EffectiveAnimationDrawable must be inside of a view for images to work.");
            this.a = null;
        }
    }

    @Nullable
    public Bitmap a(String str) {
        ou6 ou6Var = this.c.get(str);
        if (ou6Var == null) {
            return null;
        }
        Bitmap bitmapA = ou6Var.a();
        if (bitmapA != null) {
            return bitmapA;
        }
        Context context = this.a;
        if (context == null) {
            return null;
        }
        String strB = ou6Var.b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = Opcodes.IF_ICMPNE;
        if (strB.startsWith("data:") && strB.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strB.substring(strB.indexOf(44) + 1), 0);
                return c(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e) {
                p2b.d("data URL did not have correct base64 format.", e);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.b)) {
                p2b.c("Set non folder.");
                return null;
            }
            p2b.c("bitmapForId filename = " + strB + ";imagesFolder = " + this.b);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.b + strB), null, options);
                if (bitmapDecodeStream != null) {
                    return c(str, fao.m(bitmapDecodeStream, ou6Var.e(), ou6Var.c()));
                }
                p2b.c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e2) {
                p2b.d("Unable to decode image `" + str + "`.", e2);
                return null;
            }
        } catch (IOException e3) {
            p2b.d("Unable to open asset.", e3);
            return null;
        }
    }

    public boolean b(Context context) {
        return (context == null && this.a == null) || this.a.equals(context);
    }

    public final Bitmap c(String str, @Nullable Bitmap bitmap) {
        synchronized (d) {
            p2b.c("putBitmap key = " + str);
            this.c.get(str).f(bitmap);
        }
        return bitmap;
    }

    public void d(@Nullable wz9 wz9Var) {
    }
}
