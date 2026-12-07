package com.oplus.aiunit.vision;

import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\"R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\"R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f8\u0006¢\u0006\f\n\u0004\b.\u0010-\u001a\u0004\b/\u0010\u0018R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b%\u00100\u001a\u0004\b)\u00101R\u0016\u00102\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0016R\u0011\u00103\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b+\u0010\u001aR\u0011\u00104\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b,\u0010\u001aR\u0011\u00105\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\u001aR\u0011\u00106\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b$\u0010\u001aR\u0011\u00107\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b&\u00101R\u0011\u00108\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b(\u0010\u001aR\u0011\u0010:\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b9\u0010\u001aR\u0011\u0010;\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b'\u0010\u001aR\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b*\u0010\u0018¨\u0006="}, d2 = {"Lcom/oplus/aiunit/vision/n78;", "", "", "id", "relatedId", "maskRaw", "previewRaw", "bgMaskRaw", "bgShadeMaskRaw", "fgMaskRaw", "videoFgMaskRaw", "borderRaw", "", "Lcom/oplus/aiunit/vision/zum;", "guideLinesRaw", "Lcom/oplus/aiunit/vision/s78;", "subContents", "", "forceNoTint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)V", "o", "()Lcom/oplus/aiunit/vision/s78;", TtmlNode.TAG_P, "()Ljava/util/List;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "b", CmcdData.STREAM_TYPE_LIVE, "c", "d", "e", "f", "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "Ljava/util/List;", "k", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "()Z", "primarySub", "mask", "preview", "bgMask", "bgShadeMask", "bgShadeNotTint", "fgMask", "n", "videoFgMask", OutlinedTextFieldKt.BorderId, "guideLines", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFramePalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FramePalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/FrameSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.n78, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FrameSlot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String relatedId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String maskRaw;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String previewRaw;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String bgMaskRaw;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String bgShadeMaskRaw;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fgMaskRaw;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String videoFgMaskRaw;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String borderRaw;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateLine> guideLinesRaw;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FrameSubSlot> subContents;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean forceNoTint;

    public FrameSlot(@NotNull String id, @Nullable String str, @NotNull String maskRaw, @NotNull String previewRaw, @NotNull String bgMaskRaw, @NotNull String bgShadeMaskRaw, @NotNull String fgMaskRaw, @NotNull String videoFgMaskRaw, @NotNull String borderRaw, @NotNull List<TemplateLine> guideLinesRaw, @NotNull List<FrameSubSlot> subContents, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(maskRaw, "maskRaw");
        Intrinsics.checkNotNullParameter(previewRaw, "previewRaw");
        Intrinsics.checkNotNullParameter(bgMaskRaw, "bgMaskRaw");
        Intrinsics.checkNotNullParameter(bgShadeMaskRaw, "bgShadeMaskRaw");
        Intrinsics.checkNotNullParameter(fgMaskRaw, "fgMaskRaw");
        Intrinsics.checkNotNullParameter(videoFgMaskRaw, "videoFgMaskRaw");
        Intrinsics.checkNotNullParameter(borderRaw, "borderRaw");
        Intrinsics.checkNotNullParameter(guideLinesRaw, "guideLinesRaw");
        Intrinsics.checkNotNullParameter(subContents, "subContents");
        this.id = id;
        this.relatedId = str;
        this.maskRaw = maskRaw;
        this.previewRaw = previewRaw;
        this.bgMaskRaw = bgMaskRaw;
        this.bgShadeMaskRaw = bgShadeMaskRaw;
        this.fgMaskRaw = fgMaskRaw;
        this.videoFgMaskRaw = videoFgMaskRaw;
        this.borderRaw = borderRaw;
        this.guideLinesRaw = guideLinesRaw;
        this.subContents = subContents;
        this.forceNoTint = z;
    }

    @NotNull
    public final String a() {
        String str = this.bgMaskRaw;
        if (!StringsKt.isBlank(str)) {
            return str;
        }
        FrameSubSlot frameSubSlotK = k();
        String bgMask = frameSubSlotK != null ? frameSubSlotK.getBgMask() : null;
        return bgMask == null ? "" : bgMask;
    }

    @NotNull
    public final String b() {
        String str = this.bgShadeMaskRaw;
        if (!StringsKt.isBlank(str)) {
            return str;
        }
        FrameSubSlot frameSubSlotK = k();
        String bgShadeMask = frameSubSlotK != null ? frameSubSlotK.getBgShadeMask() : null;
        return bgShadeMask == null ? "" : bgShadeMask;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getForceNoTint() {
        return this.forceNoTint;
    }

    @NotNull
    public final String d() {
        String str = this.borderRaw;
        if (!StringsKt.isBlank(str)) {
            return str;
        }
        FrameSubSlot frameSubSlotK = k();
        String border = frameSubSlotK != null ? frameSubSlotK.getBorder() : null;
        return border == null ? "" : border;
    }

    @NotNull
    public final String e() {
        String str = this.fgMaskRaw;
        if (!StringsKt.isBlank(str)) {
            return str;
        }
        FrameSubSlot frameSubSlotK = k();
        String fgMask = frameSubSlotK != null ? frameSubSlotK.getFgMask() : null;
        return fgMask == null ? "" : fgMask;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameSlot)) {
            return false;
        }
        FrameSlot frameSlot = (FrameSlot) other;
        return Intrinsics.areEqual(this.id, frameSlot.id) && Intrinsics.areEqual(this.relatedId, frameSlot.relatedId) && Intrinsics.areEqual(this.maskRaw, frameSlot.maskRaw) && Intrinsics.areEqual(this.previewRaw, frameSlot.previewRaw) && Intrinsics.areEqual(this.bgMaskRaw, frameSlot.bgMaskRaw) && Intrinsics.areEqual(this.bgShadeMaskRaw, frameSlot.bgShadeMaskRaw) && Intrinsics.areEqual(this.fgMaskRaw, frameSlot.fgMaskRaw) && Intrinsics.areEqual(this.videoFgMaskRaw, frameSlot.videoFgMaskRaw) && Intrinsics.areEqual(this.borderRaw, frameSlot.borderRaw) && Intrinsics.areEqual(this.guideLinesRaw, frameSlot.guideLinesRaw) && Intrinsics.areEqual(this.subContents, frameSlot.subContents) && this.forceNoTint == frameSlot.forceNoTint;
    }

    public final boolean f() {
        return this.forceNoTint;
    }

    @NotNull
    public final List<TemplateLine> g() {
        List<TemplateLine> list = this.guideLinesRaw;
        if (list.isEmpty()) {
            FrameSubSlot frameSubSlotK = k();
            List<TemplateLine> listE = frameSubSlotK != null ? frameSubSlotK.e() : null;
            if (listE == null) {
                listE = CollectionsKt.emptyList();
            }
            list = listE;
        }
        return list;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.relatedId;
        return ((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.maskRaw.hashCode()) * 31) + this.previewRaw.hashCode()) * 31) + this.bgMaskRaw.hashCode()) * 31) + this.bgShadeMaskRaw.hashCode()) * 31) + this.fgMaskRaw.hashCode()) * 31) + this.videoFgMaskRaw.hashCode()) * 31) + this.borderRaw.hashCode()) * 31) + this.guideLinesRaw.hashCode()) * 31) + this.subContents.hashCode()) * 31) + Boolean.hashCode(this.forceNoTint);
    }

    @NotNull
    public final String i() {
        String str = this.maskRaw;
        if (StringsKt.isBlank(str)) {
            str = this.previewRaw;
        }
        return StringsKt.isBlank(str) ? "" : str;
    }

    @NotNull
    public final String j() {
        String str = this.previewRaw;
        return StringsKt.isBlank(str) ? i() : str;
    }

    public final FrameSubSlot k() {
        return (FrameSubSlot) CollectionsKt.firstOrNull((List) this.subContents);
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final String getRelatedId() {
        return this.relatedId;
    }

    @NotNull
    public final List<FrameSubSlot> m() {
        return this.subContents;
    }

    @NotNull
    public final String n() {
        String str = this.videoFgMaskRaw;
        if (!StringsKt.isBlank(str)) {
            return str;
        }
        FrameSubSlot frameSubSlotK = k();
        String videoFgMask = frameSubSlotK != null ? frameSubSlotK.getVideoFgMask() : null;
        return videoFgMask == null ? "" : videoFgMask;
    }

    @Nullable
    public final FrameSubSlot o() {
        FrameSubSlot frameSubSlot = new FrameSubSlot(a(), b(), e(), n(), d(), g());
        if (frameSubSlot.g()) {
            return frameSubSlot;
        }
        return null;
    }

    @NotNull
    public final List<FrameSubSlot> p() {
        FrameSubSlot frameSubSlotO = o();
        return frameSubSlotO == null ? CollectionsKt.emptyList() : this.subContents.isEmpty() ? CollectionsKt.listOf(frameSubSlotO) : CollectionsKt.plus((Collection) CollectionsKt.listOf(frameSubSlotO), (Iterable) CollectionsKt.drop(this.subContents, 1));
    }

    @NotNull
    public String toString() {
        return "FrameSlot(id=" + this.id + ", relatedId=" + this.relatedId + ", maskRaw=" + this.maskRaw + ", previewRaw=" + this.previewRaw + ", bgMaskRaw=" + this.bgMaskRaw + ", bgShadeMaskRaw=" + this.bgShadeMaskRaw + ", fgMaskRaw=" + this.fgMaskRaw + ", videoFgMaskRaw=" + this.videoFgMaskRaw + ", borderRaw=" + this.borderRaw + ", guideLinesRaw=" + this.guideLinesRaw + ", subContents=" + this.subContents + ", forceNoTint=" + this.forceNoTint + ")";
    }
}
