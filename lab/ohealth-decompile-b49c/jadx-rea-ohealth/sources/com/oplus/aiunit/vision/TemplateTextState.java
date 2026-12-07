package com.oplus.aiunit.vision;

import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\b\u0087\b\u0018\u0000 Q2\u00020\u0001:\u0001&B¥\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b$\u0010%J®\u0002\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00142\b\b\u0002\u0010\u001e\u001a\u00020\u0014HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010-\u001a\u00020\u00142\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b0\u0010)R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b2\u0010)R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010/\u001a\u0004\b9\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b;\u0010/\u001a\u0004\b8\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010/\u001a\u0004\b=\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u0010/\u001a\u0004\b?\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b=\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b?\u0010C\u001a\u0004\bD\u0010ER\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bA\u0010C\u001a\u0004\bF\u0010ER\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bH\u0010ER\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b7\u0010C\u001a\u0004\bI\u0010ER\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bJ\u0010C\u001a\u0004\bK\u0010ER\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\b5\u0010NR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bO\u0010C\u001a\u0004\bG\u0010ER\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bP\u0010C\u001a\u0004\bL\u0010ER\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bK\u0010C\u001a\u0004\bJ\u0010ER\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u0010/\u001a\u0004\b;\u0010)R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010/\u001a\u0004\b<\u0010)R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\b>\u0010ER\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b3\u0010)R\u0017\u0010\u001d\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b0\u0010M\u001a\u0004\bQ\u0010NR\u0017\u0010\u001e\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b2\u0010M\u001a\u0004\bR\u0010NR\u0013\u0010T\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\bS\u0010BR\u0013\u0010U\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\bO\u0010ER\u0013\u0010V\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\bP\u0010E¨\u0006W"}, d2 = {"Lcom/oplus/aiunit/vision/f2n;", "", "", "slotId", "slotName", "relatedId", "", "maxLength", "dataSourceId", "text", "colorHex", TtmlNode.ATTR_TTS_FONT_FAMILY, "fontId", TtmlNode.ATTR_TTS_FONT_WEIGHT, "", "textSize", "rectX", "rectY", "rectW", "rectH", "", "changed", "maxFontSize", "minFontSize", "maxWidth", "drawableLeftPath", "drawableRightPath", "drawableSpacing", "align", "supportColor", "forceNoTint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;ZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZZ)V", "Landroid/graphics/Typeface;", "typeface", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "D", "(Landroid/graphics/Typeface;)Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;ZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZZ)Lcom/oplus/aiunit/vision/f2n;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "x", "b", "y", "c", "w", "d", "I", "n", "e", "f", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "g", CmcdData.STREAMING_FORMAT_HLS, "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "k", "Ljava/lang/Integer;", CmcdData.STREAM_TYPE_LIVE, "()Ljava/lang/Integer;", "Ljava/lang/Float;", "C", "()Ljava/lang/Float;", "u", CmcdData.OBJECT_TYPE_MANIFEST, "v", "t", "o", CmcdData.STREAMING_FORMAT_SS, TtmlNode.TAG_P, "Z", "()Z", "q", "r", "z", "getForceNoTint", "B", "textColor", "positionX", "positionY", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateUiState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateUiState.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateTextState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,347:1\n1#2:348\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.f2n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateTextState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String slotId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String slotName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String relatedId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int maxLength;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String dataSourceId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String text;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String colorHex;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fontFamily;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fontId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer fontWeight;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float textSize;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float rectX;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float rectY;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float rectW;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float rectH;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final boolean changed;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float maxFontSize;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float minFontSize;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float maxWidth;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @Nullable
    public final String drawableLeftPath;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    @Nullable
    public final String drawableRightPath;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float drawableSpacing;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    public final String align;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final boolean supportColor;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    public final boolean forceNoTint;

    public TemplateTextState() {
        this(null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554431, null);
    }

    public static /* synthetic */ TemplateTextState b(TemplateTextState templateTextState, String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8, Integer num, Float f, Float f2, Float f3, Float f4, Float f5, boolean z, Float f6, Float f7, Float f8, String str9, String str10, Float f9, String str11, boolean z2, boolean z3, int i2, Object obj) {
        boolean z4;
        boolean z5;
        String str12 = (i2 & 1) != 0 ? templateTextState.slotId : str;
        String str13 = (i2 & 2) != 0 ? templateTextState.slotName : str2;
        String str14 = (i2 & 4) != 0 ? templateTextState.relatedId : str3;
        int i3 = (i2 & 8) != 0 ? templateTextState.maxLength : i;
        String str15 = (i2 & 16) != 0 ? templateTextState.dataSourceId : str4;
        String str16 = (i2 & 32) != 0 ? templateTextState.text : str5;
        String str17 = (i2 & 64) != 0 ? templateTextState.colorHex : str6;
        String str18 = (i2 & 128) != 0 ? templateTextState.fontFamily : str7;
        String str19 = (i2 & 256) != 0 ? templateTextState.fontId : str8;
        Integer num2 = (i2 & 512) != 0 ? templateTextState.fontWeight : num;
        Float f10 = (i2 & 1024) != 0 ? templateTextState.textSize : f;
        Float f11 = (i2 & 2048) != 0 ? templateTextState.rectX : f2;
        Float f12 = (i2 & 4096) != 0 ? templateTextState.rectY : f3;
        Float f13 = (i2 & 8192) != 0 ? templateTextState.rectW : f4;
        String str20 = str12;
        Float f14 = (i2 & 16384) != 0 ? templateTextState.rectH : f5;
        boolean z6 = (i2 & 32768) != 0 ? templateTextState.changed : z;
        Float f15 = (i2 & 65536) != 0 ? templateTextState.maxFontSize : f6;
        Float f16 = (i2 & 131072) != 0 ? templateTextState.minFontSize : f7;
        Float f17 = (i2 & 262144) != 0 ? templateTextState.maxWidth : f8;
        String str21 = (i2 & 524288) != 0 ? templateTextState.drawableLeftPath : str9;
        String str22 = (i2 & 1048576) != 0 ? templateTextState.drawableRightPath : str10;
        Float f18 = (i2 & 2097152) != 0 ? templateTextState.drawableSpacing : f9;
        String str23 = (i2 & 4194304) != 0 ? templateTextState.align : str11;
        boolean z7 = (i2 & 8388608) != 0 ? templateTextState.supportColor : z2;
        if ((i2 & 16777216) != 0) {
            z5 = z7;
            z4 = templateTextState.forceNoTint;
        } else {
            z4 = z3;
            z5 = z7;
        }
        return templateTextState.a(str20, str13, str14, i3, str15, str16, str17, str18, str19, num2, f10, f11, f12, f13, f14, z6, f15, f16, f17, str21, str22, f18, str23, z5, z4);
    }

    @Nullable
    /* renamed from: A, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final Integer B() {
        return ColorChoice.INSTANCE.a(this.colorHex);
    }

    @Nullable
    /* renamed from: C, reason: from getter */
    public final Float getTextSize() {
        return this.textSize;
    }

    @Nullable
    public final TemplateTopOverlayData D(@Nullable Typeface typeface) {
        String str = this.text;
        if (str != null) {
            String str2 = str.length() > 0 ? str : null;
            if (str2 != null) {
                return new TemplateTopOverlayData(this.slotId, null, str2, null, null, B(), this.textSize, typeface, this.fontWeight, this.fontFamily, getRectX(), getRectY(), this.rectW, this.rectH, this.maxFontSize, this.minFontSize, this.maxWidth, this.drawableLeftPath, this.drawableRightPath, this.forceNoTint, this.drawableSpacing, this.align, 26, null);
            }
        }
        return null;
    }

    @NotNull
    public final TemplateTextState a(@NotNull String slotId, @NotNull String slotName, @Nullable String relatedId, int maxLength, @Nullable String dataSourceId, @Nullable String text, @Nullable String colorHex, @Nullable String fontFamily, @Nullable String fontId, @Nullable Integer fontWeight, @Nullable Float textSize, @Nullable Float rectX, @Nullable Float rectY, @Nullable Float rectW, @Nullable Float rectH, boolean changed, @Nullable Float maxFontSize, @Nullable Float minFontSize, @Nullable Float maxWidth, @Nullable String drawableLeftPath, @Nullable String drawableRightPath, @Nullable Float drawableSpacing, @NotNull String align, boolean supportColor, boolean forceNoTint) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(align, "align");
        return new TemplateTextState(slotId, slotName, relatedId, maxLength, dataSourceId, text, colorHex, fontFamily, fontId, fontWeight, textSize, rectX, rectY, rectW, rectH, changed, maxFontSize, minFontSize, maxWidth, drawableLeftPath, drawableRightPath, drawableSpacing, align, supportColor, forceNoTint);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getChanged() {
        return this.changed;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getColorHex() {
        return this.colorHex;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateTextState)) {
            return false;
        }
        TemplateTextState templateTextState = (TemplateTextState) other;
        return Intrinsics.areEqual(this.slotId, templateTextState.slotId) && Intrinsics.areEqual(this.slotName, templateTextState.slotName) && Intrinsics.areEqual(this.relatedId, templateTextState.relatedId) && this.maxLength == templateTextState.maxLength && Intrinsics.areEqual(this.dataSourceId, templateTextState.dataSourceId) && Intrinsics.areEqual(this.text, templateTextState.text) && Intrinsics.areEqual(this.colorHex, templateTextState.colorHex) && Intrinsics.areEqual(this.fontFamily, templateTextState.fontFamily) && Intrinsics.areEqual(this.fontId, templateTextState.fontId) && Intrinsics.areEqual(this.fontWeight, templateTextState.fontWeight) && Intrinsics.areEqual((Object) this.textSize, (Object) templateTextState.textSize) && Intrinsics.areEqual((Object) this.rectX, (Object) templateTextState.rectX) && Intrinsics.areEqual((Object) this.rectY, (Object) templateTextState.rectY) && Intrinsics.areEqual((Object) this.rectW, (Object) templateTextState.rectW) && Intrinsics.areEqual((Object) this.rectH, (Object) templateTextState.rectH) && this.changed == templateTextState.changed && Intrinsics.areEqual((Object) this.maxFontSize, (Object) templateTextState.maxFontSize) && Intrinsics.areEqual((Object) this.minFontSize, (Object) templateTextState.minFontSize) && Intrinsics.areEqual((Object) this.maxWidth, (Object) templateTextState.maxWidth) && Intrinsics.areEqual(this.drawableLeftPath, templateTextState.drawableLeftPath) && Intrinsics.areEqual(this.drawableRightPath, templateTextState.drawableRightPath) && Intrinsics.areEqual((Object) this.drawableSpacing, (Object) templateTextState.drawableSpacing) && Intrinsics.areEqual(this.align, templateTextState.align) && this.supportColor == templateTextState.supportColor && this.forceNoTint == templateTextState.forceNoTint;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getDataSourceId() {
        return this.dataSourceId;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final String getDrawableLeftPath() {
        return this.drawableLeftPath;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final String getDrawableRightPath() {
        return this.drawableRightPath;
    }

    public int hashCode() {
        int iHashCode = ((this.slotId.hashCode() * 31) + this.slotName.hashCode()) * 31;
        String str = this.relatedId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.maxLength)) * 31;
        String str2 = this.dataSourceId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.colorHex;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fontFamily;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.fontId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.fontWeight;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.textSize;
        int iHashCode9 = (iHashCode8 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.rectX;
        int iHashCode10 = (iHashCode9 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.rectY;
        int iHashCode11 = (iHashCode10 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.rectW;
        int iHashCode12 = (iHashCode11 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.rectH;
        int iHashCode13 = (((iHashCode12 + (f5 == null ? 0 : f5.hashCode())) * 31) + Boolean.hashCode(this.changed)) * 31;
        Float f6 = this.maxFontSize;
        int iHashCode14 = (iHashCode13 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.minFontSize;
        int iHashCode15 = (iHashCode14 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.maxWidth;
        int iHashCode16 = (iHashCode15 + (f8 == null ? 0 : f8.hashCode())) * 31;
        String str7 = this.drawableLeftPath;
        int iHashCode17 = (iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.drawableRightPath;
        int iHashCode18 = (iHashCode17 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Float f9 = this.drawableSpacing;
        return ((((((iHashCode18 + (f9 != null ? f9.hashCode() : 0)) * 31) + this.align.hashCode()) * 31) + Boolean.hashCode(this.supportColor)) * 31) + Boolean.hashCode(this.forceNoTint);
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final Float getDrawableSpacing() {
        return this.drawableSpacing;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final String getFontId() {
        return this.fontId;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final Integer getFontWeight() {
        return this.fontWeight;
    }

    @Nullable
    /* renamed from: m, reason: from getter */
    public final Float getMaxFontSize() {
        return this.maxFontSize;
    }

    /* renamed from: n, reason: from getter */
    public final int getMaxLength() {
        return this.maxLength;
    }

    @Nullable
    /* renamed from: o, reason: from getter */
    public final Float getMaxWidth() {
        return this.maxWidth;
    }

    @Nullable
    /* renamed from: p, reason: from getter */
    public final Float getMinFontSize() {
        return this.minFontSize;
    }

    @Nullable
    /* renamed from: q, reason: from getter */
    public final Float getRectX() {
        return this.rectX;
    }

    @Nullable
    /* renamed from: r, reason: from getter */
    public final Float getRectY() {
        return this.rectY;
    }

    @Nullable
    /* renamed from: s, reason: from getter */
    public final Float getRectH() {
        return this.rectH;
    }

    @Nullable
    /* renamed from: t, reason: from getter */
    public final Float getRectW() {
        return this.rectW;
    }

    @NotNull
    public String toString() {
        return "TemplateTextState(slotId=" + this.slotId + ", slotName=" + this.slotName + ", relatedId=" + this.relatedId + ", maxLength=" + this.maxLength + ", dataSourceId=" + this.dataSourceId + ", text=" + this.text + ", colorHex=" + this.colorHex + ", fontFamily=" + this.fontFamily + ", fontId=" + this.fontId + ", fontWeight=" + this.fontWeight + ", textSize=" + this.textSize + ", rectX=" + this.rectX + ", rectY=" + this.rectY + ", rectW=" + this.rectW + ", rectH=" + this.rectH + ", changed=" + this.changed + ", maxFontSize=" + this.maxFontSize + ", minFontSize=" + this.minFontSize + ", maxWidth=" + this.maxWidth + ", drawableLeftPath=" + this.drawableLeftPath + ", drawableRightPath=" + this.drawableRightPath + ", drawableSpacing=" + this.drawableSpacing + ", align=" + this.align + ", supportColor=" + this.supportColor + ", forceNoTint=" + this.forceNoTint + ")";
    }

    @Nullable
    public final Float u() {
        return this.rectX;
    }

    @Nullable
    public final Float v() {
        return this.rectY;
    }

    @Nullable
    /* renamed from: w, reason: from getter */
    public final String getRelatedId() {
        return this.relatedId;
    }

    @NotNull
    /* renamed from: x, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    @NotNull
    /* renamed from: y, reason: from getter */
    public final String getSlotName() {
        return this.slotName;
    }

    /* renamed from: z, reason: from getter */
    public final boolean getSupportColor() {
        return this.supportColor;
    }

    public TemplateTextState(@NotNull String slotId, @NotNull String slotName, @Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Integer num, @Nullable Float f, @Nullable Float f2, @Nullable Float f3, @Nullable Float f4, @Nullable Float f5, boolean z, @Nullable Float f6, @Nullable Float f7, @Nullable Float f8, @Nullable String str7, @Nullable String str8, @Nullable Float f9, @NotNull String align, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(align, "align");
        this.slotId = slotId;
        this.slotName = slotName;
        this.relatedId = str;
        this.maxLength = i;
        this.dataSourceId = str2;
        this.text = str3;
        this.colorHex = str4;
        this.fontFamily = str5;
        this.fontId = str6;
        this.fontWeight = num;
        this.textSize = f;
        this.rectX = f2;
        this.rectY = f3;
        this.rectW = f4;
        this.rectH = f5;
        this.changed = z;
        this.maxFontSize = f6;
        this.minFontSize = f7;
        this.maxWidth = f8;
        this.drawableLeftPath = str7;
        this.drawableRightPath = str8;
        this.drawableSpacing = f9;
        this.align = align;
        this.supportColor = z2;
        this.forceNoTint = z3;
    }

    public /* synthetic */ TemplateTextState(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8, Integer num, Float f, Float f2, Float f3, Float f4, Float f5, boolean z, Float f6, Float f7, Float f8, String str9, String str10, Float f9, String str11, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) == 0 ? str2 : "", (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? 6 : i, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? null : str8, (i2 & 512) != 0 ? null : num, (i2 & 1024) != 0 ? null : f, (i2 & 2048) != 0 ? null : f2, (i2 & 4096) != 0 ? null : f3, (i2 & 8192) != 0 ? null : f4, (i2 & 16384) != 0 ? null : f5, (i2 & 32768) != 0 ? false : z, (i2 & 65536) != 0 ? null : f6, (i2 & 131072) != 0 ? null : f7, (i2 & 262144) != 0 ? null : f8, (i2 & 524288) != 0 ? null : str9, (i2 & 1048576) != 0 ? null : str10, (i2 & 2097152) != 0 ? null : f9, (i2 & 4194304) != 0 ? FontOption.ALIGN_CENTER : str11, (i2 & 8388608) != 0 ? false : z2, (i2 & 16777216) != 0 ? false : z3);
    }
}
