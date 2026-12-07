package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/vyd;", "", "Lcom/oplus/aiunit/vision/lyd;", "build", "", "hostWidth", "hostHeight", "", "Lcom/oplus/aiunit/vision/yin;", "layers", "Lcom/oplus/aiunit/vision/wjm;", "taggedLayers", "<init>", "(Lcom/oplus/aiunit/vision/lyd;IILjava/util/List;Ljava/util/List;)V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "componentId", "layer", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;Lcom/oplus/aiunit/vision/yin;)V", "Lcom/oplus/aiunit/vision/lyd;", "b", "()Lcom/oplus/aiunit/vision/lyd;", "I", "d", "()I", "c", "Ljava/util/List;", "e", "()Ljava/util/List;", "f", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class vyd {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final OverlayBuildContext build;

    /* renamed from: b, reason: from kotlin metadata */
    public final int hostWidth;

    /* renamed from: c, reason: from kotlin metadata */
    public final int hostHeight;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<yin> layers;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<TaggedOverlayExportLayer> taggedLayers;

    public vyd(@NotNull OverlayBuildContext build, int i, int i2, @NotNull List<yin> layers, @NotNull List<TaggedOverlayExportLayer> taggedLayers) {
        Intrinsics.checkNotNullParameter(build, "build");
        Intrinsics.checkNotNullParameter(layers, "layers");
        Intrinsics.checkNotNullParameter(taggedLayers, "taggedLayers");
        this.build = build;
        this.hostWidth = i;
        this.hostHeight = i2;
        this.layers = layers;
        this.taggedLayers = taggedLayers;
    }

    public final void a(@NotNull PackLayerComponentId componentId, @NotNull yin layer) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.layers.add(layer);
        this.taggedLayers.add(new TaggedOverlayExportLayer(componentId, layer));
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final OverlayBuildContext getBuild() {
        return this.build;
    }

    /* renamed from: c, reason: from getter */
    public final int getHostHeight() {
        return this.hostHeight;
    }

    /* renamed from: d, reason: from getter */
    public final int getHostWidth() {
        return this.hostWidth;
    }

    @NotNull
    public final List<yin> e() {
        return this.layers;
    }

    @NotNull
    public final List<TaggedOverlayExportLayer> f() {
        return this.taggedLayers;
    }

    public /* synthetic */ vyd(OverlayBuildContext overlayBuildContext, int i, int i2, List list, List list2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(overlayBuildContext, i, i2, list, (i3 & 16) != 0 ? new ArrayList() : list2);
    }
}
