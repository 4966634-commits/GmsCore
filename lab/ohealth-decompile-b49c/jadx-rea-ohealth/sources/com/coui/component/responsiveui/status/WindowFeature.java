package com.coui.component.responsiveui.status;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ0\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/coui/component/responsiveui/status/WindowFeature;", "", "", "Landroidx/window/layout/DisplayFeature;", "displayFeatureList", "Landroidx/window/layout/FoldingFeature;", "foldingFeatureList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lcom/coui/component/responsiveui/status/WindowFeature;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "getDisplayFeatureList", "b", "getFoldingFeatureList", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class WindowFeature {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<DisplayFeature> displayFeatureList;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<FoldingFeature> foldingFeatureList;

    /* JADX WARN: Multi-variable type inference failed */
    public WindowFeature() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WindowFeature copy$default(WindowFeature windowFeature, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = windowFeature.displayFeatureList;
        }
        if ((i & 2) != 0) {
            list2 = windowFeature.foldingFeatureList;
        }
        return windowFeature.copy(list, list2);
    }

    @NotNull
    public final List<DisplayFeature> component1() {
        return this.displayFeatureList;
    }

    @NotNull
    public final List<FoldingFeature> component2() {
        return this.foldingFeatureList;
    }

    @NotNull
    public final WindowFeature copy(@NotNull List<? extends DisplayFeature> displayFeatureList, @NotNull List<? extends FoldingFeature> foldingFeatureList) {
        Intrinsics.checkNotNullParameter(displayFeatureList, "displayFeatureList");
        Intrinsics.checkNotNullParameter(foldingFeatureList, "foldingFeatureList");
        return new WindowFeature(displayFeatureList, foldingFeatureList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WindowFeature)) {
            return false;
        }
        WindowFeature windowFeature = (WindowFeature) other;
        return Intrinsics.areEqual(this.displayFeatureList, windowFeature.displayFeatureList) && Intrinsics.areEqual(this.foldingFeatureList, windowFeature.foldingFeatureList);
    }

    @NotNull
    public final List<DisplayFeature> getDisplayFeatureList() {
        return this.displayFeatureList;
    }

    @NotNull
    public final List<FoldingFeature> getFoldingFeatureList() {
        return this.foldingFeatureList;
    }

    public int hashCode() {
        return (this.displayFeatureList.hashCode() * 31) + this.foldingFeatureList.hashCode();
    }

    @NotNull
    public String toString() {
        return "WindowFeature { displayFeature = " + this.displayFeatureList + ", foldingFeature = " + this.foldingFeatureList + " }";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowFeature(@NotNull List<? extends DisplayFeature> displayFeatureList, @NotNull List<? extends FoldingFeature> foldingFeatureList) {
        Intrinsics.checkNotNullParameter(displayFeatureList, "displayFeatureList");
        Intrinsics.checkNotNullParameter(foldingFeatureList, "foldingFeatureList");
        this.displayFeatureList = displayFeatureList;
        this.foldingFeatureList = foldingFeatureList;
    }

    public /* synthetic */ WindowFeature(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
