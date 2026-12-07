package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/ltm;", "", "", "Lcom/oplus/aiunit/vision/itm;", "items", "selectedItem", "<init>", "(Ljava/util/List;Lcom/oplus/aiunit/vision/itm;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Lcom/oplus/aiunit/vision/itm;)Lcom/oplus/aiunit/vision/ltm;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "Lcom/oplus/aiunit/vision/itm;", "d", "()Lcom/oplus/aiunit/vision/itm;", "setSelectedItem", "(Lcom/oplus/aiunit/vision/itm;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ltm, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateFrameState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateFrameItem> items;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public TemplateFrameItem selectedItem;

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateFrameState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateFrameState b(TemplateFrameState templateFrameState, List list, TemplateFrameItem templateFrameItem, int i, Object obj) {
        if ((i & 1) != 0) {
            list = templateFrameState.items;
        }
        if ((i & 2) != 0) {
            templateFrameItem = templateFrameState.selectedItem;
        }
        return templateFrameState.a(list, templateFrameItem);
    }

    @NotNull
    public final TemplateFrameState a(@NotNull List<TemplateFrameItem> items, @Nullable TemplateFrameItem selectedItem) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new TemplateFrameState(items, selectedItem);
    }

    @NotNull
    public final List<TemplateFrameItem> c() {
        return this.items;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final TemplateFrameItem getSelectedItem() {
        return this.selectedItem;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateFrameState)) {
            return false;
        }
        TemplateFrameState templateFrameState = (TemplateFrameState) other;
        return Intrinsics.areEqual(this.items, templateFrameState.items) && Intrinsics.areEqual(this.selectedItem, templateFrameState.selectedItem);
    }

    public int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        TemplateFrameItem templateFrameItem = this.selectedItem;
        return iHashCode + (templateFrameItem == null ? 0 : templateFrameItem.hashCode());
    }

    @NotNull
    public String toString() {
        return "TemplateFrameState(items=" + this.items + ", selectedItem=" + this.selectedItem + ")";
    }

    public TemplateFrameState(@NotNull List<TemplateFrameItem> items, @Nullable TemplateFrameItem templateFrameItem) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.selectedItem = templateFrameItem;
    }

    public /* synthetic */ TemplateFrameState(List list, TemplateFrameItem templateFrameItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : templateFrameItem);
    }
}
