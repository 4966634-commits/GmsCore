package com.oplus.aiunit.vision;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import android.util.Size;
import androidx.core.graphics.ColorUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/m6b;", "", "<init>", "()V", "", "colorInt", "", "isDark", "e", "(IZ)I", "", "alpha", "d", "(IF)I", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Landroid/util/Size;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)Landroid/util/Size;", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)F", "Lcom/oplus/materialsdk/uxcolor/color/MaterialStyle;", "style", "originalContext", "Lcom/oplus/aiunit/vision/xm6;", "dynamicColorsOptions", "Lcom/oplus/aiunit/vision/dn6;", "b", "(Lcom/oplus/materialsdk/uxcolor/color/MaterialStyle;ZLandroid/content/Context;Lcom/oplus/aiunit/vision/xm6;)Lcom/oplus/aiunit/vision/dn6;", "app_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes4.dex */
public final class m6b {

    @NotNull
    public static final m6b a = new m6b();

    @JvmStatic
    @NotNull
    public static final Size a(int width, int height) {
        int i = width * height;
        double dSqrt = i > 12544 ? Math.sqrt(12544 / i) : 1.0d;
        int i2 = (int) (width * dSqrt);
        int i3 = (int) (height * dSqrt);
        if (i2 == 0) {
            i2 = 1;
        }
        if (i3 == 0) {
            i3 = 1;
        }
        return new Size(i2, i3);
    }

    @JvmStatic
    @Nullable
    public static final dn6 b(@NotNull MaterialStyle style, boolean isDark, @NotNull Context originalContext, @NotNull xm6 dynamicColorsOptions) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(originalContext, "originalContext");
        Intrinsics.checkNotNullParameter(dynamicColorsOptions, "dynamicColorsOptions");
        dp8 dp8VarB = null;
        switch (l6b.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1:
                Integer it = dynamicColorsOptions.d();
                if (it != null) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    dp8VarB = dp8.b(it.intValue());
                }
                return new zqh(dp8VarB, isDark, c(originalContext));
            case 2:
                Integer it2 = dynamicColorsOptions.d();
                if (it2 != null) {
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    dp8VarB = dp8.b(it2.intValue());
                }
                return new arh(dp8VarB, isDark, c(originalContext));
            case 3:
                Integer it3 = dynamicColorsOptions.d();
                if (it3 != null) {
                    Intrinsics.checkNotNullExpressionValue(it3, "it");
                    dp8VarB = dp8.b(it3.intValue());
                }
                return new brh(dp8VarB, isDark, c(originalContext));
            case 4:
                Integer it4 = dynamicColorsOptions.d();
                if (it4 != null) {
                    Intrinsics.checkNotNullExpressionValue(it4, "it");
                    dp8VarB = dp8.b(it4.intValue());
                }
                return new crh(dp8VarB, isDark, c(originalContext));
            case 5:
                Integer it5 = dynamicColorsOptions.d();
                if (it5 != null) {
                    Intrinsics.checkNotNullExpressionValue(it5, "it");
                    dp8VarB = dp8.b(it5.intValue());
                }
                return new frh(dp8VarB, isDark, c(originalContext));
            case 6:
                Integer it6 = dynamicColorsOptions.d();
                if (it6 != null) {
                    Intrinsics.checkNotNullExpressionValue(it6, "it");
                    dp8VarB = dp8.b(it6.intValue());
                }
                return new grh(dp8VarB, isDark, c(originalContext));
            case 7:
                Integer it7 = dynamicColorsOptions.d();
                if (it7 != null) {
                    Intrinsics.checkNotNullExpressionValue(it7, "it");
                    dp8VarB = dp8.b(it7.intValue());
                }
                return new irh(dp8VarB, isDark, c(originalContext));
            case 8:
                Integer it8 = dynamicColorsOptions.d();
                if (it8 != null) {
                    Intrinsics.checkNotNullExpressionValue(it8, "it");
                    dp8VarB = dp8.b(it8.intValue());
                }
                return new fsh(dp8VarB, isDark, c(originalContext));
            case 9:
                Integer it9 = dynamicColorsOptions.d();
                if (it9 != null) {
                    Intrinsics.checkNotNullExpressionValue(it9, "it");
                    dp8VarB = dp8.b(it9.intValue());
                }
                return new gsh(dp8VarB, isDark, c(originalContext));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @JvmStatic
    public static final float c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("uimode");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.UiModeManager");
        }
        UiModeManager uiModeManager = (UiModeManager) systemService;
        if (Build.VERSION.SDK_INT < 34) {
            return 0.0f;
        }
        return uiModeManager.getContrast();
    }

    @JvmStatic
    public static final int d(int colorInt, float alpha) {
        return ColorUtils.setAlphaComponent(colorInt, (int) (alpha * 255.0f));
    }

    @JvmStatic
    public static final int e(int colorInt, boolean isDark) {
        float[] fArr = new float[3];
        ColorUtils.colorToHSL(colorInt, fArr);
        fArr[1] = 0.95f;
        fArr[2] = isDark ? 0.55f : 0.35f;
        return ColorUtils.HSLToColor(fArr);
    }
}
