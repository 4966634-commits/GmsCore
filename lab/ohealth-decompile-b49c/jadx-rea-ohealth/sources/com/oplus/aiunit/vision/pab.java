package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Size;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.httpdns.serverHost.ServerHostInfo;
import com.oplus.aiunit.vision.xm6;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0011\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/pab;", "", "<init>", "()V", "Landroid/content/Context;", "originalContext", "Landroid/graphics/Bitmap;", "bitmap", "", "isDark", "Lcom/oplus/materialsdk/uxcolor/color/MaterialStyle;", "style", "Lcom/oplus/aiunit/vision/vf3;", "b", "(Landroid/content/Context;Landroid/graphics/Bitmap;ZLcom/oplus/materialsdk/uxcolor/color/MaterialStyle;)Lcom/oplus/aiunit/vision/vf3;", "Lcom/oplus/aiunit/vision/dn6;", ServerHostInfo.COLUMN_SCHEMA, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/dn6;Z)Lcom/oplus/aiunit/vision/vf3;", "app_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes4.dex */
public final class pab {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/pab$a;", "", "app_release"}, k = 1, mv = {1, 4, 2})
    public interface a {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/pab$b;", "", "app_release"}, k = 1, mv = {1, 4, 2})
    public interface b {
    }

    public final ColorMasterData a(dn6 scheme, boolean isDark) {
        zhb zhbVar = new zhb();
        return new ColorMasterData(m6b.e(zhbVar.G().c(scheme), isDark), m6b.d(zhbVar.G().c(scheme), 1.0f), m6b.d(zhbVar.E().c(scheme), 0.9f), m6b.d(zhbVar.E().c(scheme), 0.54f), m6b.d(zhbVar.E().c(scheme), 0.4f), m6b.d(zhbVar.E().c(scheme), 0.26f), m6b.d(zhbVar.E().c(scheme), 0.08f), m6b.d(zhbVar.A().c(scheme), 1.0f), m6b.d(zhbVar.G().c(scheme), 1.0f), m6b.d(zhbVar.J().c(scheme), 1.0f), m6b.d(zhbVar.J().c(scheme), 1.0f), m6b.e(zhbVar.G().c(scheme), isDark), m6b.d(zhbVar.G().c(scheme), 1.0f), m6b.d(zhbVar.E().c(scheme), 0.54f), m6b.d(zhbVar.J().c(scheme), 1.0f));
    }

    @Nullable
    public final ColorMasterData b(@NotNull Context originalContext, @NotNull Bitmap bitmap, boolean isDark, @NotNull MaterialStyle style) {
        String hexString;
        Intrinsics.checkNotNullParameter(originalContext, "originalContext");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(style, "style");
        w1b.c("Material3ColorManager", "setBitmap() isDark=" + isDark + " style=" + style);
        boolean z = false;
        if (bitmap.getWidth() * bitmap.getHeight() > 12544) {
            Size sizeA = m6b.a(bitmap.getWidth(), bitmap.getHeight());
            bitmap = Bitmap.createScaledBitmap(bitmap, sizeA.getWidth(), sizeA.getHeight(), false);
            Intrinsics.checkNotNullExpressionValue(bitmap, "Bitmap.createScaledBitma…* filter */\n            )");
            z = true;
        }
        xm6 xm6VarF = new xm6.c().g(bitmap).f();
        Intrinsics.checkNotNullExpressionValue(xm6VarF, "DynamicColorsOptions.Bui…Source(newBitmap).build()");
        if (z) {
            bitmap.recycle();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("setBitmap() seed = ");
        Integer it = xm6VarF.d();
        if (it != null) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            hexString = Integer.toHexString(it.intValue());
        } else {
            hexString = null;
        }
        sb.append(hexString);
        sb.append(' ');
        w1b.a("Material3ColorManager", sb.toString());
        dn6 dn6VarB = m6b.b(style, isDark, originalContext, xm6VarF);
        if (dn6VarB == null) {
            return null;
        }
        ColorMasterData colorMasterDataA = a(dn6VarB, isDark);
        w1b.c("Material3ColorManager", "setBitmap() ColorMasterData=" + colorMasterDataA);
        return colorMasterDataA;
    }
}
