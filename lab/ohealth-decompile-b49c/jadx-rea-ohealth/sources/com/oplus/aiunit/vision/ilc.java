package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.model.OverlaySlotSplitPass;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u000b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\u00020\u001f8\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/ilc;", "Lcom/oplus/aiunit/vision/lom;", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", "previous", "current", "Lcom/oplus/aiunit/vision/zyd;", "c", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/zyd;", "Lcom/oplus/aiunit/vision/gyd;", HttpHeaders.CTX, "", "d", "(Lcom/oplus/aiunit/vision/gyd;)V", "Lcom/oplus/aiunit/vision/vyd;", "f", "(Lcom/oplus/aiunit/vision/vyd;)V", "Lcom/oplus/aiunit/vision/jyd;", "", "Lcom/oplus/aiunit/vision/hyd;", "b", "(Lcom/oplus/aiunit/vision/jyd;)Ljava/util/List;", "Lcom/heytap/health/video/model/OverlaySlotSplitPass;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/jyd;)Lcom/heytap/health/video/model/OverlaySlotSplitPass;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "getId", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "", "I", "e", "()I", "stackOrder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtraChromeOverlays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtraChromeOverlays.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/MultiSlotChromeOverlay\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1617#2,9:137\n1869#2:146\n1870#2:148\n1626#2:149\n1#3:147\n*S KotlinDebug\n*F\n+ 1 ExtraChromeOverlays.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/MultiSlotChromeOverlay\n*L\n51#1:137,9\n51#1:146\n51#1:148\n51#1:149\n51#1:147\n*E\n"})
/* loaded from: classes2.dex */
public final class ilc implements lom {

    @NotNull
    public static final ilc a = new ilc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final PackLayerComponentId id = PackLayerComponentId.MULTI_SLOT;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int stackOrder = 40;

    @Override // com.oplus.aiunit.vision.lom
    public boolean a(@NotNull OverlayBuildContext overlayBuildContext) {
        return super.a(overlayBuildContext);
    }

    @Override // com.oplus.aiunit.vision.lom
    @NotNull
    public List<OverlayBlit> b(@NotNull OverlayBlitExpandContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List<TaggedOverlayExportLayer> listK = ctx.k(getId());
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listK.iterator();
        while (it.hasNext()) {
            OverlayBlit overlayBlitB = iyd.a.b(((TaggedOverlayExportLayer) it.next()).getLayer(), ctx.i(), ctx.j(), a.i(ctx));
            if (overlayBlitB != null) {
                arrayList.add(overlayBlitB);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.lom
    @NotNull
    public zyd c(@NotNull TemplatePreviewFrame previous, @NotNull TemplatePreviewFrame current) {
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(current, "current");
        return uc7.b(previous, current);
    }

    @Override // com.oplus.aiunit.vision.lom
    public void d(@NotNull OverlayBindContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @Override // com.oplus.aiunit.vision.lom
    public int e() {
        return stackOrder;
    }

    @Override // com.oplus.aiunit.vision.lom
    public void f(@NotNull vyd ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @Override // com.oplus.aiunit.vision.lom
    @NotNull
    public PackLayerComponentId getId() {
        return id;
    }

    @Override // com.oplus.aiunit.vision.lom
    public boolean h(@NotNull OverlayBuildContext overlayBuildContext) {
        return super.h(overlayBuildContext);
    }

    public final OverlaySlotSplitPass i(OverlayBlitExpandContext ctx) {
        boolean zD = ctx.getAssignment().d(getId());
        boolean zF = ctx.getAssignment().f(getId());
        return (zF && ctx.getTrack() == ExportFrameTrack.PORTRAIT) ? OverlaySlotSplitPass.COMPOSED : (zD && zF && ctx.getTrack() == ExportFrameTrack.BACKGROUND) ? OverlaySlotSplitPass.SPLIT_BASE : OverlaySlotSplitPass.COMPOSED;
    }
}
