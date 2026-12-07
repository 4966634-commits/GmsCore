package com.oplus.aiunit.vision;

import android.graphics.Typeface;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.R$font;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "style", "Landroidx/compose/ui/text/font/FontFamily;", "d", "(I)Landroidx/compose/ui/text/font/FontFamily;", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroidx/compose/ui/text/font/FontFamily;", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class wyk {
    @NotNull
    public static final FontFamily a() {
        return FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.d_din_bold, null, 0, 0, 14, null));
    }

    @NotNull
    public static final FontFamily b(int i) {
        Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, i);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
        return AndroidTypeface_androidKt.FontFamily(typefaceCreate);
    }

    public static /* synthetic */ FontFamily c(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return b(i);
    }

    @NotNull
    public static final FontFamily d(int i) {
        Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, i);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
        return AndroidTypeface_androidKt.FontFamily(typefaceCreate);
    }

    public static /* synthetic */ FontFamily e(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return d(i);
    }
}
