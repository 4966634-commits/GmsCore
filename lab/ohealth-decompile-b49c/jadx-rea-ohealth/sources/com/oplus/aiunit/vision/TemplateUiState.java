package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b.\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012 \b\u0002\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00120\u0012\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u0012\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b#\u0010$J\u009c\u0002\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00102 \b\u0002\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00120\u00122\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010/\u001a\u0004\b0\u0010(R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010/\u001a\u0004\b5\u0010(R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u0010/\u001a\u0004\bE\u0010(R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bA\u0010*R#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b3\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b0\u0010G\u001a\u0004\bK\u0010*R/\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00120\u00128\u0006¢\u0006\f\n\u0004\b?\u0010H\u001a\u0004\bL\u0010JR#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u00128\u0006¢\u0006\f\n\u0004\bM\u0010H\u001a\u0004\bM\u0010JR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\b6\u0010PR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bC\u0010Q\u001a\u0004\bR\u0010SR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bL\u0010T\u001a\u0004\bF\u0010UR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\bK\u0010V\u001a\u0004\b=\u0010WR\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bX\u0010/\u001a\u0004\bY\u0010(R\u0019\u0010!\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b;\u0010/\u001a\u0004\bN\u0010(R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u0010/\u001a\u0004\bX\u0010(¨\u0006Z"}, d2 = {"Lcom/oplus/aiunit/vision/x2n;", "", "", "templateId", "Lcom/oplus/aiunit/vision/qnm;", "template", "dataSourceCategoryId", "Lcom/oplus/aiunit/vision/oum;", "image", "Lcom/oplus/aiunit/vision/j2n;", "timeRender", "Lcom/oplus/aiunit/vision/f2n;", "text", "", "textSlots", "selectedTextSlotId", "", "selectedPreviewPageIndex", "", "Lcom/oplus/aiunit/vision/c0n;", "timeToolColorByImageKey", "timeColorPickSource", "textToolColorByImageKey", "textColorPickSourceBySlotId", "Lcom/oplus/aiunit/vision/ltm;", TypedValues.AttributesType.S_FRAME, "Lcom/oplus/aiunit/vision/z4n;", "widget", "Lcom/oplus/aiunit/vision/x1n;", "sticker", "Lcom/oplus/aiunit/vision/ivm;", "multiComposite", "uiIgnore", "textColorStyleCurrent", "timeColorStyleCurrent", "<init>", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;Lcom/oplus/aiunit/vision/oum;Lcom/oplus/aiunit/vision/j2n;Lcom/oplus/aiunit/vision/f2n;Ljava/util/List;Ljava/lang/String;ILjava/util/Map;ILjava/util/Map;Ljava/util/Map;Lcom/oplus/aiunit/vision/ltm;Lcom/oplus/aiunit/vision/z4n;Lcom/oplus/aiunit/vision/x1n;Lcom/oplus/aiunit/vision/ivm;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;Lcom/oplus/aiunit/vision/oum;Lcom/oplus/aiunit/vision/j2n;Lcom/oplus/aiunit/vision/f2n;Ljava/util/List;Ljava/lang/String;ILjava/util/Map;ILjava/util/Map;Ljava/util/Map;Lcom/oplus/aiunit/vision/ltm;Lcom/oplus/aiunit/vision/z4n;Lcom/oplus/aiunit/vision/x1n;Lcom/oplus/aiunit/vision/ivm;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/x2n;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "k", "b", "Lcom/oplus/aiunit/vision/qnm;", "j", "()Lcom/oplus/aiunit/vision/qnm;", "c", "d", "Lcom/oplus/aiunit/vision/oum;", "e", "()Lcom/oplus/aiunit/vision/oum;", "Lcom/oplus/aiunit/vision/j2n;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/j2n;", "f", "Lcom/oplus/aiunit/vision/f2n;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/oplus/aiunit/vision/f2n;", "g", "Ljava/util/List;", "o", "()Ljava/util/List;", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "Ljava/util/Map;", "t", "()Ljava/util/Map;", "q", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_MANIFEST, "n", "Lcom/oplus/aiunit/vision/ltm;", "()Lcom/oplus/aiunit/vision/ltm;", "Lcom/oplus/aiunit/vision/z4n;", "v", "()Lcom/oplus/aiunit/vision/z4n;", "Lcom/oplus/aiunit/vision/x1n;", "()Lcom/oplus/aiunit/vision/x1n;", "Lcom/oplus/aiunit/vision/ivm;", "()Lcom/oplus/aiunit/vision/ivm;", "r", "u", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.x2n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String templateId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final qnm template;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String dataSourceCategoryId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageState image;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateTimeRenderState timeRender;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateTextState text;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateTextState> textSlots;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String selectedTextSlotId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int selectedPreviewPageIndex;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, TemplateScopedTimeColor> timeToolColorByImageKey;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int timeColorPickSource;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Map<String, String>> textToolColorByImageKey;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Integer> textColorPickSourceBySlotId;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateFrameState frame;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateWidgetState widget;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @Nullable
    public final TemplateStickerLayer sticker;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateMultiCompositeState multiComposite;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uiIgnore;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @Nullable
    public final String textColorStyleCurrent;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @Nullable
    public final String timeColorStyleCurrent;

    public TemplateUiState() {
        this(null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public static /* synthetic */ TemplateUiState b(TemplateUiState templateUiState, String str, qnm qnmVar, String str2, TemplateImageState oumVar, TemplateTimeRenderState j2nVar, TemplateTextState f2nVar, List list, String str3, int i, Map map, int i2, Map map2, Map map3, TemplateFrameState ltmVar, TemplateWidgetState z4nVar, TemplateStickerLayer x1nVar, TemplateMultiCompositeState templateMultiCompositeState, String str4, String str5, String str6, int i3, Object obj) {
        String str7;
        String str8;
        String str9 = (i3 & 1) != 0 ? templateUiState.templateId : str;
        qnm qnmVar2 = (i3 & 2) != 0 ? templateUiState.template : qnmVar;
        String str10 = (i3 & 4) != 0 ? templateUiState.dataSourceCategoryId : str2;
        TemplateImageState oumVar2 = (i3 & 8) != 0 ? templateUiState.image : oumVar;
        TemplateTimeRenderState j2nVar2 = (i3 & 16) != 0 ? templateUiState.timeRender : j2nVar;
        TemplateTextState f2nVar2 = (i3 & 32) != 0 ? templateUiState.text : f2nVar;
        List list2 = (i3 & 64) != 0 ? templateUiState.textSlots : list;
        String str11 = (i3 & 128) != 0 ? templateUiState.selectedTextSlotId : str3;
        int i4 = (i3 & 256) != 0 ? templateUiState.selectedPreviewPageIndex : i;
        Map map4 = (i3 & 512) != 0 ? templateUiState.timeToolColorByImageKey : map;
        int i5 = (i3 & 1024) != 0 ? templateUiState.timeColorPickSource : i2;
        Map map5 = (i3 & 2048) != 0 ? templateUiState.textToolColorByImageKey : map2;
        Map map6 = (i3 & 4096) != 0 ? templateUiState.textColorPickSourceBySlotId : map3;
        TemplateFrameState ltmVar2 = (i3 & 8192) != 0 ? templateUiState.frame : ltmVar;
        String str12 = str9;
        TemplateWidgetState z4nVar2 = (i3 & 16384) != 0 ? templateUiState.widget : z4nVar;
        TemplateStickerLayer x1nVar2 = (i3 & 32768) != 0 ? templateUiState.sticker : x1nVar;
        TemplateMultiCompositeState templateMultiCompositeState2 = (i3 & 65536) != 0 ? templateUiState.multiComposite : templateMultiCompositeState;
        String str13 = (i3 & 131072) != 0 ? templateUiState.uiIgnore : str4;
        String str14 = (i3 & 262144) != 0 ? templateUiState.textColorStyleCurrent : str5;
        if ((i3 & 524288) != 0) {
            str8 = str14;
            str7 = templateUiState.timeColorStyleCurrent;
        } else {
            str7 = str6;
            str8 = str14;
        }
        return templateUiState.a(str12, qnmVar2, str10, oumVar2, j2nVar2, f2nVar2, list2, str11, i4, map4, i5, map5, map6, ltmVar2, z4nVar2, x1nVar2, templateMultiCompositeState2, str13, str8, str7);
    }

    @NotNull
    public final TemplateUiState a(@Nullable String templateId, @Nullable qnm template, @Nullable String dataSourceCategoryId, @NotNull TemplateImageState image, @NotNull TemplateTimeRenderState timeRender, @NotNull TemplateTextState text, @NotNull List<TemplateTextState> textSlots, @Nullable String selectedTextSlotId, int selectedPreviewPageIndex, @NotNull Map<String, TemplateScopedTimeColor> timeToolColorByImageKey, int timeColorPickSource, @NotNull Map<String, ? extends Map<String, String>> textToolColorByImageKey, @NotNull Map<String, Integer> textColorPickSourceBySlotId, @NotNull TemplateFrameState frame, @NotNull TemplateWidgetState widget, @Nullable TemplateStickerLayer sticker, @NotNull TemplateMultiCompositeState multiComposite, @NotNull String uiIgnore, @Nullable String textColorStyleCurrent, @Nullable String timeColorStyleCurrent) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(timeRender, "timeRender");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textSlots, "textSlots");
        Intrinsics.checkNotNullParameter(timeToolColorByImageKey, "timeToolColorByImageKey");
        Intrinsics.checkNotNullParameter(textToolColorByImageKey, "textToolColorByImageKey");
        Intrinsics.checkNotNullParameter(textColorPickSourceBySlotId, "textColorPickSourceBySlotId");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(multiComposite, "multiComposite");
        Intrinsics.checkNotNullParameter(uiIgnore, "uiIgnore");
        return new TemplateUiState(templateId, template, dataSourceCategoryId, image, timeRender, text, textSlots, selectedTextSlotId, selectedPreviewPageIndex, timeToolColorByImageKey, timeColorPickSource, textToolColorByImageKey, textColorPickSourceBySlotId, frame, widget, sticker, multiComposite, uiIgnore, textColorStyleCurrent, timeColorStyleCurrent);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getDataSourceCategoryId() {
        return this.dataSourceCategoryId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TemplateFrameState getFrame() {
        return this.frame;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TemplateImageState getImage() {
        return this.image;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateUiState)) {
            return false;
        }
        TemplateUiState templateUiState = (TemplateUiState) other;
        return Intrinsics.areEqual(this.templateId, templateUiState.templateId) && Intrinsics.areEqual(this.template, templateUiState.template) && Intrinsics.areEqual(this.dataSourceCategoryId, templateUiState.dataSourceCategoryId) && Intrinsics.areEqual(this.image, templateUiState.image) && Intrinsics.areEqual(this.timeRender, templateUiState.timeRender) && Intrinsics.areEqual(this.text, templateUiState.text) && Intrinsics.areEqual(this.textSlots, templateUiState.textSlots) && Intrinsics.areEqual(this.selectedTextSlotId, templateUiState.selectedTextSlotId) && this.selectedPreviewPageIndex == templateUiState.selectedPreviewPageIndex && Intrinsics.areEqual(this.timeToolColorByImageKey, templateUiState.timeToolColorByImageKey) && this.timeColorPickSource == templateUiState.timeColorPickSource && Intrinsics.areEqual(this.textToolColorByImageKey, templateUiState.textToolColorByImageKey) && Intrinsics.areEqual(this.textColorPickSourceBySlotId, templateUiState.textColorPickSourceBySlotId) && Intrinsics.areEqual(this.frame, templateUiState.frame) && Intrinsics.areEqual(this.widget, templateUiState.widget) && Intrinsics.areEqual(this.sticker, templateUiState.sticker) && Intrinsics.areEqual(this.multiComposite, templateUiState.multiComposite) && Intrinsics.areEqual(this.uiIgnore, templateUiState.uiIgnore) && Intrinsics.areEqual(this.textColorStyleCurrent, templateUiState.textColorStyleCurrent) && Intrinsics.areEqual(this.timeColorStyleCurrent, templateUiState.timeColorStyleCurrent);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TemplateMultiCompositeState getMultiComposite() {
        return this.multiComposite;
    }

    /* renamed from: g, reason: from getter */
    public final int getSelectedPreviewPageIndex() {
        return this.selectedPreviewPageIndex;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final String getSelectedTextSlotId() {
        return this.selectedTextSlotId;
    }

    public int hashCode() {
        String str = this.templateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        qnm qnmVar = this.template;
        int iHashCode2 = (iHashCode + (qnmVar == null ? 0 : qnmVar.hashCode())) * 31;
        String str2 = this.dataSourceCategoryId;
        int iHashCode3 = (((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.image.hashCode()) * 31) + this.timeRender.hashCode()) * 31) + this.text.hashCode()) * 31) + this.textSlots.hashCode()) * 31;
        String str3 = this.selectedTextSlotId;
        int iHashCode4 = (((((((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.selectedPreviewPageIndex)) * 31) + this.timeToolColorByImageKey.hashCode()) * 31) + Integer.hashCode(this.timeColorPickSource)) * 31) + this.textToolColorByImageKey.hashCode()) * 31) + this.textColorPickSourceBySlotId.hashCode()) * 31) + this.frame.hashCode()) * 31) + this.widget.hashCode()) * 31;
        TemplateStickerLayer x1nVar = this.sticker;
        int iHashCode5 = (((((iHashCode4 + (x1nVar == null ? 0 : x1nVar.hashCode())) * 31) + this.multiComposite.hashCode()) * 31) + this.uiIgnore.hashCode()) * 31;
        String str4 = this.textColorStyleCurrent;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.timeColorStyleCurrent;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final TemplateStickerLayer getSticker() {
        return this.sticker;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final qnm getTemplate() {
        return this.template;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final TemplateTextState getText() {
        return this.text;
    }

    @NotNull
    public final Map<String, Integer> m() {
        return this.textColorPickSourceBySlotId;
    }

    @Nullable
    /* renamed from: n, reason: from getter */
    public final String getTextColorStyleCurrent() {
        return this.textColorStyleCurrent;
    }

    @NotNull
    public final List<TemplateTextState> o() {
        return this.textSlots;
    }

    @NotNull
    public final Map<String, Map<String, String>> p() {
        return this.textToolColorByImageKey;
    }

    /* renamed from: q, reason: from getter */
    public final int getTimeColorPickSource() {
        return this.timeColorPickSource;
    }

    @Nullable
    /* renamed from: r, reason: from getter */
    public final String getTimeColorStyleCurrent() {
        return this.timeColorStyleCurrent;
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final TemplateTimeRenderState getTimeRender() {
        return this.timeRender;
    }

    @NotNull
    public final Map<String, TemplateScopedTimeColor> t() {
        return this.timeToolColorByImageKey;
    }

    @NotNull
    public String toString() {
        return "TemplateUiState(templateId=" + this.templateId + ", template=" + this.template + ", dataSourceCategoryId=" + this.dataSourceCategoryId + ", image=" + this.image + ", timeRender=" + this.timeRender + ", text=" + this.text + ", textSlots=" + this.textSlots + ", selectedTextSlotId=" + this.selectedTextSlotId + ", selectedPreviewPageIndex=" + this.selectedPreviewPageIndex + ", timeToolColorByImageKey=" + this.timeToolColorByImageKey + ", timeColorPickSource=" + this.timeColorPickSource + ", textToolColorByImageKey=" + this.textToolColorByImageKey + ", textColorPickSourceBySlotId=" + this.textColorPickSourceBySlotId + ", frame=" + this.frame + ", widget=" + this.widget + ", sticker=" + this.sticker + ", multiComposite=" + this.multiComposite + ", uiIgnore=" + this.uiIgnore + ", textColorStyleCurrent=" + this.textColorStyleCurrent + ", timeColorStyleCurrent=" + this.timeColorStyleCurrent + ")";
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final String getUiIgnore() {
        return this.uiIgnore;
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final TemplateWidgetState getWidget() {
        return this.widget;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateUiState(@Nullable String str, @Nullable qnm qnmVar, @Nullable String str2, @NotNull TemplateImageState image, @NotNull TemplateTimeRenderState timeRender, @NotNull TemplateTextState text, @NotNull List<TemplateTextState> textSlots, @Nullable String str3, int i, @NotNull Map<String, TemplateScopedTimeColor> timeToolColorByImageKey, int i2, @NotNull Map<String, ? extends Map<String, String>> textToolColorByImageKey, @NotNull Map<String, Integer> textColorPickSourceBySlotId, @NotNull TemplateFrameState frame, @NotNull TemplateWidgetState widget, @Nullable TemplateStickerLayer x1nVar, @NotNull TemplateMultiCompositeState multiComposite, @NotNull String uiIgnore, @Nullable String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(timeRender, "timeRender");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textSlots, "textSlots");
        Intrinsics.checkNotNullParameter(timeToolColorByImageKey, "timeToolColorByImageKey");
        Intrinsics.checkNotNullParameter(textToolColorByImageKey, "textToolColorByImageKey");
        Intrinsics.checkNotNullParameter(textColorPickSourceBySlotId, "textColorPickSourceBySlotId");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(multiComposite, "multiComposite");
        Intrinsics.checkNotNullParameter(uiIgnore, "uiIgnore");
        this.templateId = str;
        this.template = qnmVar;
        this.dataSourceCategoryId = str2;
        this.image = image;
        this.timeRender = timeRender;
        this.text = text;
        this.textSlots = textSlots;
        this.selectedTextSlotId = str3;
        this.selectedPreviewPageIndex = i;
        this.timeToolColorByImageKey = timeToolColorByImageKey;
        this.timeColorPickSource = i2;
        this.textToolColorByImageKey = textToolColorByImageKey;
        this.textColorPickSourceBySlotId = textColorPickSourceBySlotId;
        this.frame = frame;
        this.widget = widget;
        this.sticker = x1nVar;
        this.multiComposite = multiComposite;
        this.uiIgnore = uiIgnore;
        this.textColorStyleCurrent = str4;
        this.timeColorStyleCurrent = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TemplateUiState(String str, qnm qnmVar, String str2, TemplateImageState oumVar, TemplateTimeRenderState j2nVar, TemplateTextState f2nVar, List list, String str3, int i, Map map, int i2, Map map2, Map map3, TemplateFrameState ltmVar, TemplateWidgetState z4nVar, TemplateStickerLayer x1nVar, TemplateMultiCompositeState templateMultiCompositeState, String str4, String str5, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        TemplateImageState oumVar2;
        String str7;
        TemplateFrameState ltmVar2;
        TemplateWidgetState z4nVar2;
        List list2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        String str8 = (i3 & 1) != 0 ? null : str;
        qnm qnmVar2 = (i3 & 2) != 0 ? null : qnmVar;
        String str9 = (i3 & 4) != 0 ? null : str2;
        int i4 = 1;
        if ((i3 & 8) != 0) {
            oumVar2 = new TemplateImageState(list2, i4, objArr6 == true ? 1 : 0);
        } else {
            oumVar2 = oumVar;
        }
        TemplateTimeRenderState j2nVar2 = (i3 & 16) != 0 ? new TemplateTimeRenderState(null, null, null, null, 15, null) : j2nVar;
        TemplateTextState f2nVar2 = (i3 & 32) != 0 ? new TemplateTextState(null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554431, null) : f2nVar;
        List listEmptyList = (i3 & 64) != 0 ? CollectionsKt.emptyList() : list;
        String str10 = (i3 & 128) != 0 ? null : str3;
        int i5 = (i3 & 256) != 0 ? 0 : i;
        Map mapEmptyMap = (i3 & 512) != 0 ? MapsKt.emptyMap() : map;
        int i6 = (i3 & 1024) == 0 ? i2 : 0;
        Map mapEmptyMap2 = (i3 & 2048) != 0 ? MapsKt.emptyMap() : map2;
        Map mapEmptyMap3 = (i3 & 4096) != 0 ? MapsKt.emptyMap() : map3;
        if ((i3 & 8192) != 0) {
            str7 = str8;
            ltmVar2 = new TemplateFrameState(objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, 3, objArr3 == true ? 1 : 0);
        } else {
            str7 = str8;
            ltmVar2 = ltmVar;
        }
        if ((i3 & 16384) != 0) {
            z4nVar2 = new TemplateWidgetState(objArr2 == true ? 1 : 0, 1, objArr == true ? 1 : 0);
        } else {
            z4nVar2 = z4nVar;
        }
        this(str7, qnmVar2, str9, oumVar2, j2nVar2, f2nVar2, listEmptyList, str10, i5, mapEmptyMap, i6, mapEmptyMap2, mapEmptyMap3, ltmVar2, z4nVar2, (i3 & 32768) != 0 ? null : x1nVar, (i3 & 65536) != 0 ? new TemplateMultiCompositeState(null, null, null, 0L, null, 31, null) : templateMultiCompositeState, (i3 & 131072) != 0 ? "" : str4, (i3 & 262144) != 0 ? null : str5, (i3 & 524288) != 0 ? null : str6);
    }
}
