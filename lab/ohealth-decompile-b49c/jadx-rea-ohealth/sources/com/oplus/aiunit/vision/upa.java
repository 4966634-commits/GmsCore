package com.oplus.aiunit.vision;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* loaded from: classes9.dex */
public class upa extends Paint {
    public upa() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(fac.c(i, 0, 255));
        } else {
            setColor((fac.c(i, 0, 255) << 24) | (getColor() & ViewCompat.MEASURED_SIZE_MASK));
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(@NonNull LocaleList localeList) {
    }

    public upa(int i) {
        super(i);
    }

    public upa(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public upa(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }
}
