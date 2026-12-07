package com.oplus.aiunit.vision;

import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;

/* loaded from: classes9.dex */
public class ua2 {
    public static final float[] a = {0.9f, 1.0f, 1.15f, 1.35f, 1.6f};

    public static void a(Paint paint, boolean z) {
        if (paint != null) {
            if (th2.c() < 12) {
                paint.setFakeBoldText(z);
            } else {
                paint.setTypeface(z ? Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0) : Typeface.DEFAULT);
            }
        }
    }

    public static void b(TextView textView, boolean z) {
        if (textView != null) {
            if (th2.c() < 12) {
                textView.getPaint().setFakeBoldText(z);
            } else {
                textView.setTypeface(z ? Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0) : Typeface.DEFAULT);
            }
        }
    }

    public static void c(@NonNull TextView textView, int i) {
        float textSize = textView.getTextSize();
        Configuration configuration = textView.getResources().getConfiguration();
        textView.getResources().getDisplayMetrics();
        float f = configuration.fontScale;
        int i2 = configuration.densityDpi;
        if (i2 == 300 || i2 == 296 || configuration.smallestScreenWidthDp <= 210) {
            f = 1.0f;
        }
        textView.setTextSize(0, g(textSize, f, i));
    }

    public static int d(TextView textView, int i, int i2, int i3, int i4) {
        if (i <= 0) {
            sd2.c("COUIChangeTextUtil", "Line count should be greater than 0!");
            return 0;
        }
        if (i2 < 0 || i3 < 0) {
            sd2.c("COUIChangeTextUtil", "Width should be greater than 0!");
            return 0;
        }
        if (i2 > i3) {
            sd2.c("COUIChangeTextUtil", "Max width should be greater than min width!");
            return 0;
        }
        if (i4 < 0) {
            sd2.c("COUIChangeTextUtil", "Padding should be greater than 0!");
            return 0;
        }
        int i5 = i2 - i4;
        int i6 = i3 - i4;
        if (i5 < 0) {
            sd2.c("COUIChangeTextUtil", "Min width should be greater than horizontal padding!");
            return 0;
        }
        int i7 = (i5 + i6) / 2;
        while (i5 <= i6) {
            i7 = (i5 + i6) / 2;
            int iH = h(textView, i7, 0);
            int i8 = i7 - 1;
            int iH2 = h(textView, i8, 0);
            if (iH <= i && iH2 > i) {
                break;
            }
            if (iH2 <= i) {
                i6 = i8;
            } else {
                i5 = i7 + 1;
            }
        }
        return i7 + i4;
    }

    public static float e(float f, float f2) {
        return f2 < 1.15f ? f * 1.0f : f * 1.15f;
    }

    public static float f(float f, float f2) {
        float fRound = Math.round(f / f2);
        return f2 <= 1.0f ? f : f2 < 1.6f ? fRound * 1.15f : fRound * 1.15f;
    }

    public static float g(float f, float f2, int i) {
        if (i < 2) {
            return f;
        }
        float[] fArr = a;
        if (i > fArr.length) {
            i = fArr.length;
        }
        float fRound = Math.round(f / f2);
        if (i == 2) {
            return f2 < 1.15f ? fRound * 1.0f : fRound * 1.15f;
        }
        if (i == 3) {
            return f2 < 1.15f ? fRound * 1.0f : f2 < 1.6f ? fRound * 1.15f : fRound * 1.35f;
        }
        float f3 = fArr[i - 1];
        return f2 > f3 ? fRound * f3 : fRound * f2;
    }

    public static int h(TextView textView, int i, int i2) {
        if (i2 < 0 || i <= i2) {
            sd2.c("COUIChangeTextUtil", "Illegal width or padding!");
            return 0;
        }
        if (textView == null) {
            return 0;
        }
        return StaticLayout.Builder.obtain(textView.getText(), 0, textView.getText().length(), textView.getPaint(), i - i2).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).build().getLineCount();
    }
}
