package com.oplus.aiunit.vision;

import android.graphics.Typeface;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.R$font;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/font/FontFamily;", "b", "()Landroidx/compose/ui/text/font/FontFamily;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_realtime_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class mof {
    @NotNull
    public static final FontFamily a() {
        return FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.d_din_bold, null, 0, 0, 14, null));
    }

    @NotNull
    public static final FontFamily b() {
        Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
        return AndroidTypeface_androidKt.FontFamily(typefaceCreate);
    }
}
