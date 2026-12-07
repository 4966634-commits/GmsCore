package com.heytap.health.operation.medal.debug;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import com.oplus.aiunit.vision.f2b;
import java.lang.reflect.Field;

@SuppressLint({"AppCompatCustomView", "SoonBlockedPrivateApi"})
/* loaded from: classes10.dex */
public class BaseEditText extends EditText {
    public static Field i = null;
    public static String j = "BaseEditText";

    static {
        if (Build.VERSION.SDK_INT < 34) {
            try {
                Field declaredField = View.class.getDeclaredField("mParent");
                i = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                f2b.g(j, e.getMessage());
            }
        }
    }

    public BaseEditText(Context context) {
        super(context.getApplicationContext());
    }

    @Override // android.view.View
    public void onDetachedFromWindow() throws IllegalAccessException, IllegalArgumentException {
        try {
            Field field = i;
            if (field != null) {
                field.set(this, null);
            }
        } catch (Exception e) {
            f2b.g(j, e.getMessage());
        }
        super.onDetachedFromWindow();
    }

    public BaseEditText(Context context, AttributeSet attributeSet) {
        super(context.getApplicationContext(), attributeSet);
    }

    public BaseEditText(Context context, AttributeSet attributeSet, int i2) {
        super(context.getApplicationContext(), attributeSet, i2);
    }
}
