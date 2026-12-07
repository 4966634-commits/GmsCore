package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u000e\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/b5c;", "", "", "text", "Landroidx/compose/ui/unit/TextUnit;", TtmlNode.ATTR_TTS_FONT_SIZE, "Landroidx/compose/ui/unit/Dp;", "marginTop", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/text/font/FontFamily;", TtmlNode.ATTR_TTS_FONT_FAMILY, "<init>", "(Ljava/lang/String;JFJLandroidx/compose/ui/text/font/FontFamily;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "b", "J", "c", "()J", UserInfo.SEX_FEMALE, "d", "()F", "Landroidx/compose/ui/text/font/FontFamily;", "()Landroidx/compose/ui/text/font/FontFamily;", "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class b5c {
    public static final int f = 0;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata */
    public final long fontSize;

    /* renamed from: c, reason: from kotlin metadata */
    public final float marginTop;

    /* renamed from: d, reason: from kotlin metadata */
    public final long color;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final FontFamily fontFamily;

    public /* synthetic */ b5c(String str, long j, float f2, long j2, FontFamily fontFamily, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, f2, j2, fontFamily);
    }

    /* renamed from: a, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FontFamily getFontFamily() {
        return this.fontFamily;
    }

    /* renamed from: c, reason: from getter */
    public final long getFontSize() {
        return this.fontSize;
    }

    /* renamed from: d, reason: from getter */
    public final float getMarginTop() {
        return this.marginTop;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public b5c(String text, long j, float f2, long j2, FontFamily fontFamily) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        this.text = text;
        this.fontSize = j;
        this.marginTop = f2;
        this.color = j2;
        this.fontFamily = fontFamily;
    }

    public /* synthetic */ b5c(String str, long j, float f2, long j2, FontFamily fontFamily, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? TextUnit.INSTANCE.m4572getUnspecifiedXSAIIZE() : j, (i & 4) != 0 ? Dp.INSTANCE.m4390getUnspecifiedD9Ej5fM() : f2, (i & 8) != 0 ? Color.INSTANCE.m2095getUnspecified0d7_KjU() : j2, (i & 16) != 0 ? FontFamily.INSTANCE.getDefault() : fontFamily, null);
    }
}
