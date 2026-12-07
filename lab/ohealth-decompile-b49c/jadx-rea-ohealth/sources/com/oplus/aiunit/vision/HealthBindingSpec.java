package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.api.model.style.HealthBoundType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010#R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00068\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u001e\u0010#R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00068\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b$\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/us8;", "", "Lcom/heytap/facekit/api/model/style/HealthBoundType;", "boundType", "", "root", "", "", "endValues", "staticFrames", "compositeStaticFrames", "fgStaticFrames", "<init>", "(Lcom/heytap/facekit/api/model/style/HealthBoundType;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "list", "label", "", "g", "(Ljava/util/List;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/facekit/api/model/style/HealthBoundType;", "()Lcom/heytap/facekit/api/model/style/HealthBoundType;", "b", "Ljava/lang/String;", "e", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "f", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.us8, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class HealthBindingSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final HealthBoundType boundType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String root;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> endValues;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> staticFrames;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> compositeStaticFrames;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> fgStaticFrames;

    public HealthBindingSpec(@NotNull HealthBoundType boundType, @NotNull String root, @NotNull List<Integer> endValues, @NotNull List<String> staticFrames, @NotNull List<String> compositeStaticFrames, @NotNull List<String> fgStaticFrames) {
        Intrinsics.checkNotNullParameter(boundType, "boundType");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(endValues, "endValues");
        Intrinsics.checkNotNullParameter(staticFrames, "staticFrames");
        Intrinsics.checkNotNullParameter(compositeStaticFrames, "compositeStaticFrames");
        Intrinsics.checkNotNullParameter(fgStaticFrames, "fgStaticFrames");
        this.boundType = boundType;
        this.root = root;
        this.endValues = endValues;
        this.staticFrames = staticFrames;
        this.compositeStaticFrames = compositeStaticFrames;
        this.fgStaticFrames = fgStaticFrames;
        if (root.length() == 0) {
            throw new IllegalArgumentException("HealthBindingSpec 必填 root");
        }
        if (endValues.isEmpty()) {
            throw new IllegalArgumentException("HealthBindingSpec endValues 不能为空");
        }
        if (endValues.size() <= 18) {
            g(staticFrames, "staticFrames");
            g(compositeStaticFrames, "compositeStaticFrames");
            g(fgStaticFrames, "fgStaticFrames");
            cpp.INSTANCE.b(endValues);
            return;
        }
        throw new IllegalArgumentException("HealthBindingSpec 段数需在 1..18 之间，实际 " + endValues.size());
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final HealthBoundType getBoundType() {
        return this.boundType;
    }

    @NotNull
    public final List<String> b() {
        return this.compositeStaticFrames;
    }

    @NotNull
    public final List<Integer> c() {
        return this.endValues;
    }

    @NotNull
    public final List<String> d() {
        return this.fgStaticFrames;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getRoot() {
        return this.root;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthBindingSpec)) {
            return false;
        }
        HealthBindingSpec healthBindingSpec = (HealthBindingSpec) other;
        return this.boundType == healthBindingSpec.boundType && Intrinsics.areEqual(this.root, healthBindingSpec.root) && Intrinsics.areEqual(this.endValues, healthBindingSpec.endValues) && Intrinsics.areEqual(this.staticFrames, healthBindingSpec.staticFrames) && Intrinsics.areEqual(this.compositeStaticFrames, healthBindingSpec.compositeStaticFrames) && Intrinsics.areEqual(this.fgStaticFrames, healthBindingSpec.fgStaticFrames);
    }

    @NotNull
    public final List<String> f() {
        return this.staticFrames;
    }

    public final void g(List<String> list, String label) {
        if (list.isEmpty() || list.size() == this.endValues.size()) {
            return;
        }
        throw new IllegalArgumentException("HealthBindingSpec " + label + " 长度须与 endValues 一致：期望 " + this.endValues.size() + "，实际 " + list.size());
    }

    public int hashCode() {
        return (((((((((this.boundType.hashCode() * 31) + this.root.hashCode()) * 31) + this.endValues.hashCode()) * 31) + this.staticFrames.hashCode()) * 31) + this.compositeStaticFrames.hashCode()) * 31) + this.fgStaticFrames.hashCode();
    }

    @NotNull
    public String toString() {
        return "HealthBindingSpec(boundType=" + this.boundType + ", root=" + this.root + ", endValues=" + this.endValues + ", staticFrames=" + this.staticFrames + ", compositeStaticFrames=" + this.compositeStaticFrames + ", fgStaticFrames=" + this.fgStaticFrames + ")";
    }

    public /* synthetic */ HealthBindingSpec(HealthBoundType healthBoundType, String str, List list, List list2, List list3, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(healthBoundType, str, list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? CollectionsKt.emptyList() : list3, (i & 32) != 0 ? CollectionsKt.emptyList() : list4);
    }
}
