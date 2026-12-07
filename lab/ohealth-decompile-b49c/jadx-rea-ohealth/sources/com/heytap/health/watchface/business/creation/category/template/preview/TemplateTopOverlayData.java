package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b2\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0001\"B\u0087\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0002¢\u0006\u0004\b \u0010!J\u0090\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010!J\u0010\u0010%\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010*\u001a\u0004\b+\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b1\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b3\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b8\u00105\u001a\u0004\b9\u00107R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bB\u00105\u001a\u0004\b>\u00107R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b:\u0010!R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bC\u0010;\u001a\u0004\bD\u0010=R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bE\u0010;\u001a\u0004\bF\u0010=R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bG\u0010;\u001a\u0004\bH\u0010=R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010;\u001a\u0004\bB\u0010=R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bD\u0010;\u001a\u0004\bC\u0010=R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bF\u0010;\u001a\u0004\bG\u0010=R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bI\u0010;\u001a\u0004\bE\u0010=R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b2\u0010!R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010*\u001a\u0004\b4\u0010!R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b9\u0010J\u001a\u0004\bI\u0010KR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b<\u0010;\u001a\u0004\b8\u0010=R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b0\u0010!¨\u0006L"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "", "", "slotId", "Lcom/heytap/health/watchface/business/creation/category/template/preview/OverlayRole;", "overlayRole", "text", "imagePath", "", "tintColor", "textColor", "", "textSize", "Landroid/graphics/Typeface;", "typeface", TtmlNode.ATTR_TTS_FONT_WEIGHT, TtmlNode.ATTR_TTS_FONT_FAMILY, "positionX", "positionY", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "maxFontSize", "minFontSize", "maxTextWidth", "drawableLeftPath", "drawableRightPath", "", "sideDecorNoTint", "drawableSpacing", "align", "<init>", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/OverlayRole;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Landroid/graphics/Typeface;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Float;Ljava/lang/String;)V", "y", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/OverlayRole;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Landroid/graphics/Typeface;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Float;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "toString", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "r", "b", "Lcom/heytap/health/watchface/business/creation/category/template/preview/OverlayRole;", "n", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/OverlayRole;", "c", CmcdData.STREAMING_FORMAT_SS, "d", "j", "e", "Ljava/lang/Integer;", "v", "()Ljava/lang/Integer;", "f", "t", "g", "Ljava/lang/Float;", "u", "()Ljava/lang/Float;", CmcdData.STREAMING_FORMAT_HLS, "Landroid/graphics/Typeface;", "w", "()Landroid/graphics/Typeface;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "k", "o", CmcdData.STREAM_TYPE_LIVE, TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_MANIFEST, "x", "q", "Z", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.k, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateTopOverlayData {

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int x = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String slotId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final OverlayRole overlayRole;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String text;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String imagePath;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer tintColor;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer textColor;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float textSize;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final Typeface typeface;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer fontWeight;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fontFamily;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float positionX;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float positionY;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float width;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float height;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float maxFontSize;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float minFontSize;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float maxTextWidth;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @Nullable
    public final String drawableLeftPath;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @Nullable
    public final String drawableRightPath;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final boolean sideDecorNoTint;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float drawableSpacing;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    public final String align;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/k$a;", "", "<init>", "()V", "", "screenWidth", "", "textSize", "d", "(ILjava/lang/Float;)F", "screenHeight", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "positionX", "b", "positionY", "c", "DEFAULT_TEXT_SIZE_SCREEN_WIDTH_RATIO", UserInfo.SEX_FEMALE, "DEFAULT_BOX_WIDTH_SCREEN_WIDTH_RATIO", "DEFAULT_BOX_HEIGHT_SCREEN_HEIGHT_RATIO", "TEXT_VIEW_HORIZONTAL_PADDING_TEXT_SIZE_RATIO", "TEXT_VIEW_VERTICAL_PADDING_TEXT_SIZE_RATIO", "SCREEN_CENTER_RATIO", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float a(int screenHeight, @Nullable Float height) {
            return height != null ? height.floatValue() : screenHeight * 0.24f;
        }

        public final float b(int screenWidth, @Nullable Float positionX) {
            return positionX != null ? positionX.floatValue() : screenWidth * 0.5f;
        }

        public final float c(int screenHeight, @Nullable Float positionY) {
            return positionY != null ? positionY.floatValue() : screenHeight * 0.5f;
        }

        public final float d(int screenWidth, @Nullable Float textSize) {
            return textSize != null ? textSize.floatValue() : screenWidth * 0.06f;
        }

        public Companion() {
        }
    }

    public TemplateTopOverlayData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 4194303, null);
    }

    public static /* synthetic */ TemplateTopOverlayData b(TemplateTopOverlayData templateTopOverlayData, String str, OverlayRole overlayRole, String str2, String str3, Integer num, Integer num2, Float f, Typeface typeface, Integer num3, String str4, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, String str5, String str6, boolean z, Float f9, String str7, int i, Object obj) {
        String str8;
        Float f10;
        String str9 = (i & 1) != 0 ? templateTopOverlayData.slotId : str;
        OverlayRole overlayRole2 = (i & 2) != 0 ? templateTopOverlayData.overlayRole : overlayRole;
        String str10 = (i & 4) != 0 ? templateTopOverlayData.text : str2;
        String str11 = (i & 8) != 0 ? templateTopOverlayData.imagePath : str3;
        Integer num4 = (i & 16) != 0 ? templateTopOverlayData.tintColor : num;
        Integer num5 = (i & 32) != 0 ? templateTopOverlayData.textColor : num2;
        Float f11 = (i & 64) != 0 ? templateTopOverlayData.textSize : f;
        Typeface typeface2 = (i & 128) != 0 ? templateTopOverlayData.typeface : typeface;
        Integer num6 = (i & 256) != 0 ? templateTopOverlayData.fontWeight : num3;
        String str12 = (i & 512) != 0 ? templateTopOverlayData.fontFamily : str4;
        Float f12 = (i & 1024) != 0 ? templateTopOverlayData.positionX : f2;
        Float f13 = (i & 2048) != 0 ? templateTopOverlayData.positionY : f3;
        Float f14 = (i & 4096) != 0 ? templateTopOverlayData.width : f4;
        Float f15 = (i & 8192) != 0 ? templateTopOverlayData.height : f5;
        String str13 = str9;
        Float f16 = (i & 16384) != 0 ? templateTopOverlayData.maxFontSize : f6;
        Float f17 = (i & 32768) != 0 ? templateTopOverlayData.minFontSize : f7;
        Float f18 = (i & 65536) != 0 ? templateTopOverlayData.maxTextWidth : f8;
        String str14 = (i & 131072) != 0 ? templateTopOverlayData.drawableLeftPath : str5;
        String str15 = (i & 262144) != 0 ? templateTopOverlayData.drawableRightPath : str6;
        boolean z2 = (i & 524288) != 0 ? templateTopOverlayData.sideDecorNoTint : z;
        Float f19 = (i & 1048576) != 0 ? templateTopOverlayData.drawableSpacing : f9;
        if ((i & 2097152) != 0) {
            f10 = f19;
            str8 = templateTopOverlayData.align;
        } else {
            str8 = str7;
            f10 = f19;
        }
        return templateTopOverlayData.a(str13, overlayRole2, str10, str11, num4, num5, f11, typeface2, num6, str12, f12, f13, f14, f15, f16, f17, f18, str14, str15, z2, f10, str8);
    }

    @NotNull
    public final TemplateTopOverlayData a(@NotNull String slotId, @NotNull OverlayRole overlayRole, @Nullable String text, @Nullable String imagePath, @Nullable Integer tintColor, @Nullable Integer textColor, @Nullable Float textSize, @Nullable Typeface typeface, @Nullable Integer fontWeight, @Nullable String fontFamily, @Nullable Float positionX, @Nullable Float positionY, @Nullable Float width, @Nullable Float height, @Nullable Float maxFontSize, @Nullable Float minFontSize, @Nullable Float maxTextWidth, @Nullable String drawableLeftPath, @Nullable String drawableRightPath, boolean sideDecorNoTint, @Nullable Float drawableSpacing, @NotNull String align) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(overlayRole, "overlayRole");
        Intrinsics.checkNotNullParameter(align, "align");
        return new TemplateTopOverlayData(slotId, overlayRole, text, imagePath, tintColor, textColor, textSize, typeface, fontWeight, fontFamily, positionX, positionY, width, height, maxFontSize, minFontSize, maxTextWidth, drawableLeftPath, drawableRightPath, sideDecorNoTint, drawableSpacing, align);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getDrawableLeftPath() {
        return this.drawableLeftPath;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getDrawableRightPath() {
        return this.drawableRightPath;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateTopOverlayData)) {
            return false;
        }
        TemplateTopOverlayData templateTopOverlayData = (TemplateTopOverlayData) other;
        return Intrinsics.areEqual(this.slotId, templateTopOverlayData.slotId) && this.overlayRole == templateTopOverlayData.overlayRole && Intrinsics.areEqual(this.text, templateTopOverlayData.text) && Intrinsics.areEqual(this.imagePath, templateTopOverlayData.imagePath) && Intrinsics.areEqual(this.tintColor, templateTopOverlayData.tintColor) && Intrinsics.areEqual(this.textColor, templateTopOverlayData.textColor) && Intrinsics.areEqual((Object) this.textSize, (Object) templateTopOverlayData.textSize) && Intrinsics.areEqual(this.typeface, templateTopOverlayData.typeface) && Intrinsics.areEqual(this.fontWeight, templateTopOverlayData.fontWeight) && Intrinsics.areEqual(this.fontFamily, templateTopOverlayData.fontFamily) && Intrinsics.areEqual((Object) this.positionX, (Object) templateTopOverlayData.positionX) && Intrinsics.areEqual((Object) this.positionY, (Object) templateTopOverlayData.positionY) && Intrinsics.areEqual((Object) this.width, (Object) templateTopOverlayData.width) && Intrinsics.areEqual((Object) this.height, (Object) templateTopOverlayData.height) && Intrinsics.areEqual((Object) this.maxFontSize, (Object) templateTopOverlayData.maxFontSize) && Intrinsics.areEqual((Object) this.minFontSize, (Object) templateTopOverlayData.minFontSize) && Intrinsics.areEqual((Object) this.maxTextWidth, (Object) templateTopOverlayData.maxTextWidth) && Intrinsics.areEqual(this.drawableLeftPath, templateTopOverlayData.drawableLeftPath) && Intrinsics.areEqual(this.drawableRightPath, templateTopOverlayData.drawableRightPath) && this.sideDecorNoTint == templateTopOverlayData.sideDecorNoTint && Intrinsics.areEqual((Object) this.drawableSpacing, (Object) templateTopOverlayData.drawableSpacing) && Intrinsics.areEqual(this.align, templateTopOverlayData.align);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final Float getDrawableSpacing() {
        return this.drawableSpacing;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final Integer getFontWeight() {
        return this.fontWeight;
    }

    public int hashCode() {
        int iHashCode = ((this.slotId.hashCode() * 31) + this.overlayRole.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imagePath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.tintColor;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.textColor;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f = this.textSize;
        int iHashCode6 = (iHashCode5 + (f == null ? 0 : f.hashCode())) * 31;
        Typeface typeface = this.typeface;
        int iHashCode7 = (iHashCode6 + (typeface == null ? 0 : typeface.hashCode())) * 31;
        Integer num3 = this.fontWeight;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.fontFamily;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f2 = this.positionX;
        int iHashCode10 = (iHashCode9 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.positionY;
        int iHashCode11 = (iHashCode10 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.width;
        int iHashCode12 = (iHashCode11 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.height;
        int iHashCode13 = (iHashCode12 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.maxFontSize;
        int iHashCode14 = (iHashCode13 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.minFontSize;
        int iHashCode15 = (iHashCode14 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.maxTextWidth;
        int iHashCode16 = (iHashCode15 + (f8 == null ? 0 : f8.hashCode())) * 31;
        String str4 = this.drawableLeftPath;
        int iHashCode17 = (iHashCode16 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.drawableRightPath;
        int iHashCode18 = (((iHashCode17 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.sideDecorNoTint)) * 31;
        Float f9 = this.drawableSpacing;
        return ((iHashCode18 + (f9 != null ? f9.hashCode() : 0)) * 31) + this.align.hashCode();
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final Float getHeight() {
        return this.height;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final String getImagePath() {
        return this.imagePath;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final Float getMaxFontSize() {
        return this.maxFontSize;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final Float getMaxTextWidth() {
        return this.maxTextWidth;
    }

    @Nullable
    /* renamed from: m, reason: from getter */
    public final Float getMinFontSize() {
        return this.minFontSize;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final OverlayRole getOverlayRole() {
        return this.overlayRole;
    }

    @Nullable
    /* renamed from: o, reason: from getter */
    public final Float getPositionX() {
        return this.positionX;
    }

    @Nullable
    /* renamed from: p, reason: from getter */
    public final Float getPositionY() {
        return this.positionY;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getSideDecorNoTint() {
        return this.sideDecorNoTint;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    @Nullable
    /* renamed from: s, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: t, reason: from getter */
    public final Integer getTextColor() {
        return this.textColor;
    }

    @NotNull
    public String toString() {
        return "TemplateTopOverlayData(slotId=" + this.slotId + ", overlayRole=" + this.overlayRole + ", text=" + this.text + ", imagePath=" + this.imagePath + ", tintColor=" + this.tintColor + ", textColor=" + this.textColor + ", textSize=" + this.textSize + ", typeface=" + this.typeface + ", fontWeight=" + this.fontWeight + ", fontFamily=" + this.fontFamily + ", positionX=" + this.positionX + ", positionY=" + this.positionY + ", width=" + this.width + ", height=" + this.height + ", maxFontSize=" + this.maxFontSize + ", minFontSize=" + this.minFontSize + ", maxTextWidth=" + this.maxTextWidth + ", drawableLeftPath=" + this.drawableLeftPath + ", drawableRightPath=" + this.drawableRightPath + ", sideDecorNoTint=" + this.sideDecorNoTint + ", drawableSpacing=" + this.drawableSpacing + ", align=" + this.align + ")";
    }

    @Nullable
    /* renamed from: u, reason: from getter */
    public final Float getTextSize() {
        return this.textSize;
    }

    @Nullable
    /* renamed from: v, reason: from getter */
    public final Integer getTintColor() {
        return this.tintColor;
    }

    @Nullable
    /* renamed from: w, reason: from getter */
    public final Typeface getTypeface() {
        return this.typeface;
    }

    @Nullable
    /* renamed from: x, reason: from getter */
    public final Float getWidth() {
        return this.width;
    }

    @NotNull
    public final String y() {
        return this.overlayRole.name() + ":" + this.slotId;
    }

    public TemplateTopOverlayData(@NotNull String slotId, @NotNull OverlayRole overlayRole, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable Float f, @Nullable Typeface typeface, @Nullable Integer num3, @Nullable String str3, @Nullable Float f2, @Nullable Float f3, @Nullable Float f4, @Nullable Float f5, @Nullable Float f6, @Nullable Float f7, @Nullable Float f8, @Nullable String str4, @Nullable String str5, boolean z, @Nullable Float f9, @NotNull String align) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(overlayRole, "overlayRole");
        Intrinsics.checkNotNullParameter(align, "align");
        this.slotId = slotId;
        this.overlayRole = overlayRole;
        this.text = str;
        this.imagePath = str2;
        this.tintColor = num;
        this.textColor = num2;
        this.textSize = f;
        this.typeface = typeface;
        this.fontWeight = num3;
        this.fontFamily = str3;
        this.positionX = f2;
        this.positionY = f3;
        this.width = f4;
        this.height = f5;
        this.maxFontSize = f6;
        this.minFontSize = f7;
        this.maxTextWidth = f8;
        this.drawableLeftPath = str4;
        this.drawableRightPath = str5;
        this.sideDecorNoTint = z;
        this.drawableSpacing = f9;
        this.align = align;
    }

    public /* synthetic */ TemplateTopOverlayData(String str, OverlayRole overlayRole, String str2, String str3, Integer num, Integer num2, Float f, Typeface typeface, Integer num3, String str4, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, String str5, String str6, boolean z, Float f9, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? OverlayRole.TEXT : overlayRole, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : f, (i & 128) != 0 ? null : typeface, (i & 256) != 0 ? null : num3, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : f2, (i & 2048) != 0 ? null : f3, (i & 4096) != 0 ? null : f4, (i & 8192) != 0 ? null : f5, (i & 16384) != 0 ? null : f6, (i & 32768) != 0 ? null : f7, (i & 65536) != 0 ? null : f8, (i & 131072) != 0 ? null : str5, (i & 262144) != 0 ? null : str6, (i & 524288) != 0 ? false : z, (i & 1048576) != 0 ? null : f9, (i & 2097152) != 0 ? FontOption.ALIGN_CENTER : str7);
    }
}
