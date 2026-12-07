package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;

/* loaded from: classes9.dex */
public class ze2 extends RippleDrawable {

    @ColorInt
    public static final int i = Color.parseColor(TemplateImageItem.COOP_VIDEO_TRANSPARENT_BG);

    /* JADX WARN: Illegal instructions before constructor call */
    public ze2(@NonNull Context context, int i2, boolean z) throws Resources.NotFoundException {
        int iA = zb2.a(context, b());
        int i3 = i;
        super(zg2.a(iA, i3), new ColorDrawable(i3), new ye2(i2));
        if (z) {
            a(context);
        }
    }

    public static int b() {
        return Build.VERSION.SDK_INT >= 34 ? com.support.appcompat.R$attr.couiColorPressBackground : com.support.appcompat.R$attr.couiColorRipplePressBackground;
    }

    public final void a(Context context) throws Resources.NotFoundException {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.text_ripple_bg_padding_horizontal);
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.text_ripple_bg_padding_vertical);
        setPadding(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2);
    }
}
