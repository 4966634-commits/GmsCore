package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageContentItem;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageMatchedInfo;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageTextOverlay;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0082\u00012\u00020\u0001:\u0001\nB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001e\u0010\u0010R\u0019\u0010\"\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010\u000e\u001a\u0004\b!\u0010\u0010R\u0017\u0010(\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010+\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u0017\u00100\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b$\u0010/R\u0017\u00102\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b)\u0010/R\u0017\u00104\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b-\u0010/R\u0017\u00108\u001a\u0002058\u0006¢\u0006\f\n\u0004\b*\u00106\u001a\u0004\b3\u00107R\u0017\u00109\u001a\u0002058\u0006¢\u0006\f\n\u0004\b!\u00106\u001a\u0004\b1\u00107R\u0017\u0010;\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b:\u0010'R\u0017\u0010<\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010A\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b>\u0010@R\u0019\u0010B\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b \u0010\u0010R\u0017\u0010E\u001a\u0002058\u0006¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\bD\u00107R\u0019\u0010H\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bF\u0010\u000e\u001a\u0004\bG\u0010\u0010R\u0019\u0010J\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bI\u0010\u000e\u001a\u0004\b\r\u0010\u0010R\u0017\u0010M\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bK\u0010%\u001a\u0004\bL\u0010'R\u0019\u0010O\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bN\u0010\u000e\u001a\u0004\bF\u0010\u0010R\u0019\u0010Q\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bD\u0010\u000e\u001a\u0004\bP\u0010\u0010R\u0019\u0010S\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bR\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010T\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bG\u0010%\u001a\u0004\bC\u0010'R\u0017\u0010U\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bL\u0010%\u001a\u0004\bN\u0010'R\u0019\u0010W\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bV\u0010\u000e\u001a\u0004\bR\u0010\u0010R\u0019\u0010X\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010[\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bY\u0010\u000e\u001a\u0004\bZ\u0010\u0010R\u0019\u0010\\\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bP\u0010\u000e\u001a\u0004\b6\u0010\u0010R\u0019\u0010]\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u0010\u000e\u001a\u0004\b.\u0010\u0010R\u0019\u0010_\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b^\u0010\u000e\u001a\u0004\b^\u0010\u0010R\u0017\u0010a\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bZ\u0010%\u001a\u0004\b`\u0010'R\u0019\u0010c\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b6\u0010\u000e\u001a\u0004\bb\u0010\u0010R\u0019\u0010d\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bb\u0010\u000e\u001a\u0004\bY\u0010\u0010R\u0019\u0010g\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\be\u0010\u000e\u001a\u0004\bf\u0010\u0010R\u0019\u0010k\u001a\u0004\u0018\u00010h8\u0006¢\u0006\f\n\u0004\b`\u0010i\u001a\u0004\bV\u0010jR\u0017\u0010n\u001a\u0002058\u0006¢\u0006\f\n\u0004\bl\u00106\u001a\u0004\bm\u00107R\u0017\u0010q\u001a\u0002058\u0006¢\u0006\f\n\u0004\bo\u00106\u001a\u0004\bp\u00107R\u0017\u0010s\u001a\u0002058\u0006¢\u0006\f\n\u0004\br\u00106\u001a\u0004\be\u00107R\u0017\u0010u\u001a\u0002058\u0006¢\u0006\f\n\u0004\bt\u00106\u001a\u0004\bK\u00107R\u0019\u0010{\u001a\u0004\u0018\u00010v8\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0019\u0010~\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b|\u0010\u000e\u001a\u0004\b}\u0010\u0010R\u001f\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0\u00128\u0006¢\u0006\r\n\u0005\b\u0080\u0001\u0010\u0014\u001a\u0004\bI\u0010\u0016¨\u0006\u0083\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/p3a;", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageContentItem;", ResourcesUtil.ResourceType.RAW, "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageContentItem;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "dataSourceId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageContentItem;", "b", "Ljava/lang/String;", "C", "()Ljava/lang/String;", "relatedId", "", "c", "Ljava/util/List;", "getSrcList", "()Ljava/util/List;", "srcList", "d", "r", "defaultSrcRel", "e", "f", "defaultBgRel", TtmlNode.TAG_P, "defaultFgRel", "g", "n", "defaultDofBitmapRel", "", CmcdData.STREAMING_FORMAT_HLS, "Z", "o", "()Z", "defaultDofEnabled", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_MANIFEST, "defaultCutoutEnabled", "", "j", UserInfo.SEX_FEMALE, "()F", "defaultContentScale", "k", "defaultContentTranslateX", CmcdData.STREAM_TYPE_LIVE, "defaultContentTranslateY", "", "I", "()I", "defaultContentViewWidth", "defaultContentViewHeight", "getDefaultUserImageReplaced", "defaultUserImageReplaced", "defaultBgColorHex", "Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;", "q", "Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;", "defaultMatchedColor", "defaultBgShadeMaskRel", CmcdData.STREAMING_FORMAT_SS, "x", "maxCount", "t", "z", "overlayMaskRel", "u", "bgMaskRel", "v", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "penetrationEnabled", "w", "fgMaskRel", ExifInterface.LONGITUDE_EAST, "videoFgMaskRel", "y", "borderRel", "edgeLimit", "locked", "B", "mediaType", "coverRel", "D", "H", "videoMaskUriRel", "videoStrokeMaskUriRel", "videoFusedUriRel", "G", "videoFusionModeName", "L", "isVideoSlot", "J", "widgetId", "titleId", "K", "getText", "text", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "rect", "M", "getCenterX", "centerX", "N", "getCenterY", "centerY", UserInfo.SEX_OTHER, "widthPx", "P", "heightPx", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageTextOverlay;", "Q", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageTextOverlay;", "getTextOverlay", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageTextOverlay;", "textOverlay", "R", "getTextOverlayText", "textOverlayText", "Lcom/oplus/aiunit/vision/zum;", "S", "guideLines", ExifInterface.GPS_DIRECTION_TRUE, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSlot.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
/* loaded from: classes2.dex */
public final class p3a {
    public static final int U = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public final boolean locked;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public final String mediaType;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public final String coverRel;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public final String videoMaskUriRel;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public final String videoStrokeMaskUriRel;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public final String videoFusedUriRel;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public final String videoFusionModeName;

    /* renamed from: H, reason: from kotlin metadata */
    public final boolean isVideoSlot;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public final String widgetId;

    /* renamed from: J, reason: from kotlin metadata */
    @Nullable
    public final String titleId;

    /* renamed from: K, reason: from kotlin metadata */
    @Nullable
    public final String text;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public final TemplateRect rect;

    /* renamed from: M, reason: from kotlin metadata */
    public final int centerX;

    /* renamed from: N, reason: from kotlin metadata */
    public final int centerY;

    /* renamed from: O, reason: from kotlin metadata */
    public final int widthPx;

    /* renamed from: P, reason: from kotlin metadata */
    public final int heightPx;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public final ImageTextOverlay textOverlay;

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public final String textOverlayText;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public final List<TemplateLine> guideLines;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ImageContentItem raw;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final String relatedId;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<String> srcList;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final String defaultSrcRel;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final String defaultBgRel;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final String defaultFgRel;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final String defaultDofBitmapRel;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean defaultDofEnabled;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean defaultCutoutEnabled;

    /* renamed from: j, reason: from kotlin metadata */
    public final float defaultContentScale;

    /* renamed from: k, reason: from kotlin metadata */
    public final float defaultContentTranslateX;

    /* renamed from: l, reason: from kotlin metadata */
    public final float defaultContentTranslateY;

    /* renamed from: m, reason: from kotlin metadata */
    public final int defaultContentViewWidth;

    /* renamed from: n, reason: from kotlin metadata */
    public final int defaultContentViewHeight;

    /* renamed from: o, reason: from kotlin metadata */
    public final boolean defaultUserImageReplaced;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final String defaultBgColorHex;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MatchedColorInfo defaultMatchedColor;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public final String defaultBgShadeMaskRel;

    /* renamed from: s, reason: from kotlin metadata */
    public final int maxCount;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public final String overlayMaskRel;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public final String bgMaskRel;

    /* renamed from: v, reason: from kotlin metadata */
    public final boolean penetrationEnabled;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public final String fgMaskRel;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public final String videoFgMaskRel;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public final String borderRel;

    /* renamed from: z, reason: from kotlin metadata */
    public final boolean edgeLimit;

    /* JADX WARN: Removed duplicated region for block: B:116:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0289  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p3a(@NotNull ImageContentItem raw) {
        int iIntValue;
        int iIntValue2;
        String text;
        String primaryColor;
        String string;
        String color;
        Intrinsics.checkNotNullParameter(raw, "raw");
        this.raw = raw;
        this.relatedId = raw.getRelatedId();
        List<String> src = raw.getSrc();
        this.srcList = src;
        String str = (String) CollectionsKt.firstOrNull((List) src);
        this.defaultSrcRel = (str == null || StringsKt.isBlank(str)) ? null : str;
        String bgPath = raw.getBgPath();
        this.defaultBgRel = StringsKt.isBlank(bgPath) ? null : bgPath;
        String fgPath = raw.getFgPath();
        this.defaultFgRel = StringsKt.isBlank(fgPath) ? null : fgPath;
        String string2 = StringsKt.trim((CharSequence) raw.getDofBitmapPath()).toString();
        this.defaultDofBitmapRel = StringsKt.isBlank(string2) ? null : string2;
        this.defaultDofEnabled = raw.getDof();
        this.defaultCutoutEnabled = raw.getCutout();
        this.defaultContentScale = raw.getContentScale();
        this.defaultContentTranslateX = raw.getContentTranslateX();
        this.defaultContentTranslateY = raw.getContentTranslateY();
        this.defaultContentViewWidth = raw.getContentViewWidth();
        this.defaultContentViewHeight = raw.getContentViewHeight();
        this.defaultUserImageReplaced = raw.getUserImageReplaced();
        String string3 = StringsKt.trim((CharSequence) raw.getBgColor()).toString();
        this.defaultBgColorHex = StringsKt.isBlank(string3) ? "#000000" : string3;
        ImageMatchedInfo matched = raw.getMatched();
        String time = (matched == null || (time = matched.getTime()) == null || StringsKt.isBlank(time)) ? null : time;
        ImageMatchedInfo matched2 = raw.getMatched();
        String string4 = (matched2 == null || (color = matched2.getColor()) == null || (string4 = StringsKt.trim((CharSequence) color).toString()) == null || StringsKt.isBlank(string4)) ? null : string4;
        ImageMatchedInfo matched3 = raw.getMatched();
        this.defaultMatchedColor = new MatchedColorInfo(time, string4, (matched3 == null || (primaryColor = matched3.getPrimaryColor()) == null || (string = StringsKt.trim((CharSequence) primaryColor).toString()) == null || StringsKt.isBlank(string)) ? null : string);
        String string5 = StringsKt.trim((CharSequence) raw.getBgShadeMask()).toString();
        this.defaultBgShadeMaskRel = StringsKt.isBlank(string5) ? null : string5;
        Integer numValueOf = Integer.valueOf(raw.getMaxCount());
        numValueOf = numValueOf.intValue() <= 0 ? null : numValueOf;
        this.maxCount = numValueOf != null ? numValueOf.intValue() : 10;
        String mask = raw.getMask();
        mask = StringsKt.isBlank(mask) ? null : mask;
        this.overlayMaskRel = mask;
        String bgMask = raw.getBgMask();
        bgMask = StringsKt.isBlank(bgMask) ? null : bgMask;
        this.bgMaskRel = bgMask != null ? bgMask : mask;
        this.penetrationEnabled = !StringsKt.isBlank(raw.getFgMask());
        String fgMask = raw.getFgMask();
        this.fgMaskRel = StringsKt.isBlank(fgMask) ? null : fgMask;
        String videoFgMask = raw.getVideoFgMask();
        this.videoFgMaskRel = StringsKt.isBlank(videoFgMask) ? null : videoFgMask;
        String string6 = StringsKt.trim((CharSequence) raw.getBorder()).toString();
        this.borderRel = StringsKt.isBlank(string6) ? null : string6;
        this.edgeLimit = raw.getEdgeLimit();
        this.locked = raw.getLocked();
        String mediaType = raw.getMediaType();
        mediaType = (mediaType == null || StringsKt.isBlank(mediaType)) ? null : mediaType;
        this.mediaType = mediaType;
        String str2 = (String) CollectionsKt.firstOrNull((List) raw.getCovers());
        this.coverRel = (str2 == null || StringsKt.isBlank(str2)) ? null : str2;
        String videoMaskUri = raw.getVideoMaskUri();
        this.videoMaskUriRel = (videoMaskUri == null || StringsKt.isBlank(videoMaskUri)) ? null : videoMaskUri;
        String videoStrokeMaskUri = raw.getVideoStrokeMaskUri();
        this.videoStrokeMaskUriRel = (videoStrokeMaskUri == null || StringsKt.isBlank(videoStrokeMaskUri)) ? null : videoStrokeMaskUri;
        String videoFusedUri = raw.getVideoFusedUri();
        if (videoFusedUri == null) {
            videoFusedUri = raw.getPortraitSplitVideoPath();
            if (videoFusedUri == null || StringsKt.isBlank(videoFusedUri)) {
                videoFusedUri = null;
            }
        } else {
            videoFusedUri = StringsKt.isBlank(videoFusedUri) ? null : videoFusedUri;
            if (videoFusedUri == null) {
            }
        }
        this.videoFusedUriRel = videoFusedUri;
        String videoFusionModeName = raw.getVideoFusionModeName();
        this.videoFusionModeName = (videoFusionModeName == null || StringsKt.isBlank(videoFusionModeName)) ? null : videoFusionModeName;
        this.isVideoSlot = TemplateSlotMediaType.INSTANCE.b(mediaType);
        this.widgetId = raw.getWidgetId();
        String titleId = raw.getTitleId();
        this.titleId = (titleId == null || StringsKt.isBlank(titleId)) ? null : titleId;
        String text2 = raw.getText();
        this.text = text2;
        TemplateRect rect = raw.getRect();
        this.rect = rect;
        this.centerX = rect != null ? rect.getX() + (rect.getW() / 2) : 0;
        this.centerY = rect != null ? rect.getY() + (rect.getH() / 2) : 0;
        if (rect != null) {
            Integer numValueOf2 = Integer.valueOf(rect.getW());
            numValueOf2 = numValueOf2.intValue() <= 0 ? null : numValueOf2;
            iIntValue = numValueOf2 != null ? numValueOf2.intValue() : TemplateImageItem.DEFAULT_WIDTH;
        }
        this.widthPx = iIntValue;
        if (rect != null) {
            Integer numValueOf3 = Integer.valueOf(rect.getH());
            Integer num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
            iIntValue2 = num != null ? num.intValue() : TemplateImageItem.DEFAULT_HEIGHT;
        }
        this.heightPx = iIntValue2;
        ImageTextOverlay textOverlay = raw.getTextOverlay();
        this.textOverlay = textOverlay;
        if (textOverlay != null && (text = textOverlay.getText()) != null) {
            text2 = text;
        }
        this.textOverlayText = text2;
        this.guideLines = raw.getGuideLines();
    }

    /* renamed from: A, reason: from getter */
    public final boolean getPenetrationEnabled() {
        return this.penetrationEnabled;
    }

    @Nullable
    /* renamed from: B, reason: from getter */
    public final TemplateRect getRect() {
        return this.rect;
    }

    @Nullable
    /* renamed from: C, reason: from getter */
    public final String getRelatedId() {
        return this.relatedId;
    }

    @Nullable
    /* renamed from: D, reason: from getter */
    public final String getTitleId() {
        return this.titleId;
    }

    @Nullable
    /* renamed from: E, reason: from getter */
    public final String getVideoFgMaskRel() {
        return this.videoFgMaskRel;
    }

    @Nullable
    /* renamed from: F, reason: from getter */
    public final String getVideoFusedUriRel() {
        return this.videoFusedUriRel;
    }

    @Nullable
    /* renamed from: G, reason: from getter */
    public final String getVideoFusionModeName() {
        return this.videoFusionModeName;
    }

    @Nullable
    /* renamed from: H, reason: from getter */
    public final String getVideoMaskUriRel() {
        return this.videoMaskUriRel;
    }

    @Nullable
    /* renamed from: I, reason: from getter */
    public final String getVideoStrokeMaskUriRel() {
        return this.videoStrokeMaskUriRel;
    }

    @Nullable
    /* renamed from: J, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* renamed from: K, reason: from getter */
    public final int getWidthPx() {
        return this.widthPx;
    }

    /* renamed from: L, reason: from getter */
    public final boolean getIsVideoSlot() {
        return this.isVideoSlot;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem a(@NotNull TemplateImageItem item, @Nullable String dataSourceId) {
        Intrinsics.checkNotNullParameter(item, "item");
        String bgColor = item.getBgColor();
        if (bgColor == null) {
            bgColor = this.defaultBgColorHex;
        }
        String str = bgColor;
        String widgetId = item.getWidgetId();
        if (widgetId == null) {
            widgetId = this.widgetId;
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null) {
            }
        }
        String str2 = widgetId;
        String str3 = this.relatedId;
        String str4 = dataSourceId == null ? str3 : dataSourceId;
        String str5 = this.textOverlayText;
        TemplateRect templateRect = this.rect;
        int x = templateRect != null ? templateRect.getX() : item.getPositionX();
        TemplateRect templateRect2 = this.rect;
        int y = templateRect2 != null ? templateRect2.getY() : item.getPositionY();
        int widthPx = this.rect != null ? this.widthPx : item.getWidthPx();
        int heightPx = this.rect != null ? this.heightPx : item.getHeightPx();
        String bgShadeMask = item.getBgShadeMask();
        return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, x, y, widthPx, heightPx, str2, str3, str4, str5, null, null, false, null, null, false, false, this.penetrationEnabled, item.getBehindTime(), null, this.locked, this.edgeLimit, false, 0.0f, 0.0f, 0.0f, 0, 0, str, null, (bgShadeMask == null || StringsKt.isBlank(bgShadeMask)) ? null : bgShadeMask, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1614790657, -1284, 3, null);
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getBgMaskRel() {
        return this.bgMaskRel;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getBorderRel() {
        return this.borderRel;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getCoverRel() {
        return this.coverRel;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getDefaultBgColorHex() {
        return this.defaultBgColorHex;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getDefaultBgRel() {
        return this.defaultBgRel;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final String getDefaultBgShadeMaskRel() {
        return this.defaultBgShadeMaskRel;
    }

    /* renamed from: h, reason: from getter */
    public final float getDefaultContentScale() {
        return this.defaultContentScale;
    }

    /* renamed from: i, reason: from getter */
    public final float getDefaultContentTranslateX() {
        return this.defaultContentTranslateX;
    }

    /* renamed from: j, reason: from getter */
    public final float getDefaultContentTranslateY() {
        return this.defaultContentTranslateY;
    }

    /* renamed from: k, reason: from getter */
    public final int getDefaultContentViewHeight() {
        return this.defaultContentViewHeight;
    }

    /* renamed from: l, reason: from getter */
    public final int getDefaultContentViewWidth() {
        return this.defaultContentViewWidth;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getDefaultCutoutEnabled() {
        return this.defaultCutoutEnabled;
    }

    @Nullable
    /* renamed from: n, reason: from getter */
    public final String getDefaultDofBitmapRel() {
        return this.defaultDofBitmapRel;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getDefaultDofEnabled() {
        return this.defaultDofEnabled;
    }

    @Nullable
    /* renamed from: p, reason: from getter */
    public final String getDefaultFgRel() {
        return this.defaultFgRel;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final MatchedColorInfo getDefaultMatchedColor() {
        return this.defaultMatchedColor;
    }

    @Nullable
    /* renamed from: r, reason: from getter */
    public final String getDefaultSrcRel() {
        return this.defaultSrcRel;
    }

    /* renamed from: s, reason: from getter */
    public final boolean getEdgeLimit() {
        return this.edgeLimit;
    }

    @Nullable
    /* renamed from: t, reason: from getter */
    public final String getFgMaskRel() {
        return this.fgMaskRel;
    }

    @NotNull
    public final List<TemplateLine> u() {
        return this.guideLines;
    }

    /* renamed from: v, reason: from getter */
    public final int getHeightPx() {
        return this.heightPx;
    }

    /* renamed from: w, reason: from getter */
    public final boolean getLocked() {
        return this.locked;
    }

    /* renamed from: x, reason: from getter */
    public final int getMaxCount() {
        return this.maxCount;
    }

    @Nullable
    /* renamed from: y, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    @Nullable
    /* renamed from: z, reason: from getter */
    public final String getOverlayMaskRel() {
        return this.overlayMaskRel;
    }
}
