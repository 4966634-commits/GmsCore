package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJx\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b#\u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010\"R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b$\u0010\"R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b&\u0010\u0015R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b'\u0010\u0015¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/m1n;", "", "", "slotIndex", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "", "bgFileNames", "bgKitFileNames", "fgFileNames", "fgConfigFileNames", "bgSpacingMs", "fgSpacingMs", "<init>", "(ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;II)Lcom/oplus/aiunit/vision/m1n;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", CmcdData.STREAMING_FORMAT_HLS, "b", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "g", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "e", "f", "getBgSpacingMs", "getFgSpacingMs", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.m1n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateSlotPackResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int slotIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageItem item;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> bgFileNames;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> bgKitFileNames;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> fgFileNames;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> fgConfigFileNames;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int bgSpacingMs;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int fgSpacingMs;

    public TemplateSlotPackResult(int i, @NotNull TemplateImageItem item, @NotNull List<String> bgFileNames, @NotNull List<String> bgKitFileNames, @NotNull List<String> fgFileNames, @NotNull List<String> fgConfigFileNames, int i2, int i3) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(bgFileNames, "bgFileNames");
        Intrinsics.checkNotNullParameter(bgKitFileNames, "bgKitFileNames");
        Intrinsics.checkNotNullParameter(fgFileNames, "fgFileNames");
        Intrinsics.checkNotNullParameter(fgConfigFileNames, "fgConfigFileNames");
        this.slotIndex = i;
        this.item = item;
        this.bgFileNames = bgFileNames;
        this.bgKitFileNames = bgKitFileNames;
        this.fgFileNames = fgFileNames;
        this.fgConfigFileNames = fgConfigFileNames;
        this.bgSpacingMs = i2;
        this.fgSpacingMs = i3;
    }

    public static /* synthetic */ TemplateSlotPackResult b(TemplateSlotPackResult templateSlotPackResult, int i, TemplateImageItem templateImageItem, List list, List list2, List list3, List list4, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = templateSlotPackResult.slotIndex;
        }
        if ((i4 & 2) != 0) {
            templateImageItem = templateSlotPackResult.item;
        }
        if ((i4 & 4) != 0) {
            list = templateSlotPackResult.bgFileNames;
        }
        if ((i4 & 8) != 0) {
            list2 = templateSlotPackResult.bgKitFileNames;
        }
        if ((i4 & 16) != 0) {
            list3 = templateSlotPackResult.fgFileNames;
        }
        if ((i4 & 32) != 0) {
            list4 = templateSlotPackResult.fgConfigFileNames;
        }
        if ((i4 & 64) != 0) {
            i2 = templateSlotPackResult.bgSpacingMs;
        }
        if ((i4 & 128) != 0) {
            i3 = templateSlotPackResult.fgSpacingMs;
        }
        int i5 = i2;
        int i6 = i3;
        List list5 = list3;
        List list6 = list4;
        return templateSlotPackResult.a(i, templateImageItem, list, list2, list5, list6, i5, i6);
    }

    @NotNull
    public final TemplateSlotPackResult a(int slotIndex, @NotNull TemplateImageItem item, @NotNull List<String> bgFileNames, @NotNull List<String> bgKitFileNames, @NotNull List<String> fgFileNames, @NotNull List<String> fgConfigFileNames, int bgSpacingMs, int fgSpacingMs) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(bgFileNames, "bgFileNames");
        Intrinsics.checkNotNullParameter(bgKitFileNames, "bgKitFileNames");
        Intrinsics.checkNotNullParameter(fgFileNames, "fgFileNames");
        Intrinsics.checkNotNullParameter(fgConfigFileNames, "fgConfigFileNames");
        return new TemplateSlotPackResult(slotIndex, item, bgFileNames, bgKitFileNames, fgFileNames, fgConfigFileNames, bgSpacingMs, fgSpacingMs);
    }

    @NotNull
    public final List<String> c() {
        return this.bgFileNames;
    }

    @NotNull
    public final List<String> d() {
        return this.bgKitFileNames;
    }

    @NotNull
    public final List<String> e() {
        return this.fgConfigFileNames;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateSlotPackResult)) {
            return false;
        }
        TemplateSlotPackResult templateSlotPackResult = (TemplateSlotPackResult) other;
        return this.slotIndex == templateSlotPackResult.slotIndex && Intrinsics.areEqual(this.item, templateSlotPackResult.item) && Intrinsics.areEqual(this.bgFileNames, templateSlotPackResult.bgFileNames) && Intrinsics.areEqual(this.bgKitFileNames, templateSlotPackResult.bgKitFileNames) && Intrinsics.areEqual(this.fgFileNames, templateSlotPackResult.fgFileNames) && Intrinsics.areEqual(this.fgConfigFileNames, templateSlotPackResult.fgConfigFileNames) && this.bgSpacingMs == templateSlotPackResult.bgSpacingMs && this.fgSpacingMs == templateSlotPackResult.fgSpacingMs;
    }

    @NotNull
    public final List<String> f() {
        return this.fgFileNames;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final TemplateImageItem getItem() {
        return this.item;
    }

    /* renamed from: h, reason: from getter */
    public final int getSlotIndex() {
        return this.slotIndex;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.slotIndex) * 31) + this.item.hashCode()) * 31) + this.bgFileNames.hashCode()) * 31) + this.bgKitFileNames.hashCode()) * 31) + this.fgFileNames.hashCode()) * 31) + this.fgConfigFileNames.hashCode()) * 31) + Integer.hashCode(this.bgSpacingMs)) * 31) + Integer.hashCode(this.fgSpacingMs);
    }

    @NotNull
    public String toString() {
        return "TemplateSlotPackResult(slotIndex=" + this.slotIndex + ", item=" + this.item + ", bgFileNames=" + this.bgFileNames + ", bgKitFileNames=" + this.bgKitFileNames + ", fgFileNames=" + this.fgFileNames + ", fgConfigFileNames=" + this.fgConfigFileNames + ", bgSpacingMs=" + this.bgSpacingMs + ", fgSpacingMs=" + this.fgSpacingMs + ")";
    }

    public /* synthetic */ TemplateSlotPackResult(int i, TemplateImageItem templateImageItem, List list, List list2, List list3, List list4, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, templateImageItem, list, (i4 & 8) != 0 ? CollectionsKt.emptyList() : list2, list3, (i4 & 32) != 0 ? CollectionsKt.emptyList() : list4, i2, i3);
    }
}
