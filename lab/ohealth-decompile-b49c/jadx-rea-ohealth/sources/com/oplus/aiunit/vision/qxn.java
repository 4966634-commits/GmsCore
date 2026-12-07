package com.oplus.aiunit.vision;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.DrawableCompat;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.helper.exception.MsgException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class qxn {
    public static GradientDrawable a(TextView textView, float f, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setColor(0);
        if (i == 0) {
            gradientDrawable.setColor(i2);
        } else {
            gradientDrawable.setStroke(i, i2);
        }
        textView.setTextColor(i3);
        textView.setBackground(gradientDrawable);
        return gradientDrawable;
    }

    public static void b(Toolbar toolbar, @ColorInt int i) {
        if (toolbar != null) {
            if (toolbar.isForceDarkAllowed()) {
                toolbar.setForceDarkAllowed(false);
            }
            for (int i2 = 0; i2 < toolbar.getMenu().size(); i2++) {
                MenuItem item = toolbar.getMenu().getItem(i2);
                if (item.getIcon() != null) {
                    DrawableCompat.setTint(item.getIcon(), i);
                }
            }
            Drawable navigationIcon = toolbar.getNavigationIcon();
            if (navigationIcon != null) {
                DrawableCompat.setTint(navigationIcon, i);
            }
            Drawable overflowIcon = toolbar.getOverflowIcon();
            if (overflowIcon != null) {
                DrawableCompat.setTint(overflowIcon, i);
            }
        }
    }

    public static String c(Throwable th) {
        if (th instanceof UnknownHostException) {
            return jf8.a().getString(com.heytap.health.base.R$string.lib_base_http_exception_network_unavailable);
        }
        if (th instanceof SocketTimeoutException) {
            return jf8.a().getString(com.heytap.health.base.R$string.lib_base_http_exception_network_timeout);
        }
        if (th instanceof RuntimeException) {
            if (wrc.f(jf8.a())) {
                return th.getMessage();
            }
            return null;
        }
        if (th instanceof MsgException) {
            return th.getMessage();
        }
        if (th instanceof JSONException) {
            return jf8.a().getString(com.heytap.health.base.R$string.lib_base_http_exception_data_parse_error);
        }
        return null;
    }

    public static void d(Activity activity) {
        e(activity.getWindow());
    }

    public static void e(Window window) {
        window.getDecorView().setSystemUiVisibility(3846);
    }

    public static void f(Throwable th) {
        iha.i(th);
        String strC = c(th);
        if (TextUtils.isEmpty(strC)) {
            xt7.m(xt7.f(com.heytap.health.base.R$string.lib_base_share_network_not_connected));
        } else {
            xt7.m(strC);
        }
    }

    public static ImageView g(ImageView imageView, Object obj) {
        return h(imageView, obj, com.heytap.health.ui.R$drawable.fit_default_img_holder);
    }

    public static ImageView h(ImageView imageView, Object obj, int i) {
        hxg<Drawable> hxgVarW = com.bumptech.glide.a.u(imageView).w(obj);
        if (i != 0) {
            hxgVarW = (hxg) hxgVarW.d0(i);
        }
        hxgVarW.f(ta6.a).j(com.heytap.health.ui.R$drawable.fit_default_img_holder).I0(imageView);
        return imageView;
    }

    public static JViewHolder i(JViewHolder jViewHolder, @IdRes int i, Object obj) {
        if (obj != null) {
            g((ImageView) jViewHolder.getView(i), obj);
        }
        return jViewHolder;
    }
}
