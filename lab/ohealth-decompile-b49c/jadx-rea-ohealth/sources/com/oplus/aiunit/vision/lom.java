package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0003\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/lom;", "", "Lcom/oplus/aiunit/vision/lyd;", HttpHeaders.CTX, "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/lyd;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/n63;", "g", "(Lcom/oplus/aiunit/vision/lyd;)Lcom/oplus/aiunit/vision/n63;", "Lcom/oplus/aiunit/vision/azm;", "previous", "current", "Lcom/oplus/aiunit/vision/zyd;", "c", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/zyd;", "Lcom/oplus/aiunit/vision/gyd;", "", "d", "(Lcom/oplus/aiunit/vision/gyd;)V", "Lcom/oplus/aiunit/vision/vyd;", "f", "(Lcom/oplus/aiunit/vision/vyd;)V", "Lcom/oplus/aiunit/vision/jyd;", "", "Lcom/oplus/aiunit/vision/hyd;", "b", "(Lcom/oplus/aiunit/vision/jyd;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "getId", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "", "e", "()I", "stackOrder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateChromeOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/TemplateChromeOverlay\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1617#2,9:96\n1869#2:105\n1870#2:107\n1626#2:108\n1#3:106\n*S KotlinDebug\n*F\n+ 1 TemplateChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/TemplateChromeOverlay\n*L\n71#1:96,9\n71#1:105\n71#1:107\n71#1:108\n71#1:106\n*E\n"})
/* loaded from: classes2.dex */
public interface lom {
    default boolean a(@NotNull OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return jym.a.H0(getId(), ctx).getExport();
    }

    @NotNull
    default List<OverlayBlit> b(@NotNull OverlayBlitExpandContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List<TaggedOverlayExportLayer> listK = ctx.k(getId());
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listK.iterator();
        while (it.hasNext()) {
            OverlayBlit overlayBlitC = iyd.c(iyd.a, ((TaggedOverlayExportLayer) it.next()).getLayer(), ctx.i(), ctx.j(), null, 8, null);
            if (overlayBlitC != null) {
                arrayList.add(overlayBlitC);
            }
        }
        return arrayList;
    }

    @NotNull
    zyd c(@NotNull TemplatePreviewFrame previous, @NotNull TemplatePreviewFrame current);

    void d(@NotNull OverlayBindContext ctx);

    int e();

    void f(@NotNull vyd ctx);

    @NotNull
    default ChromeDecision g(@NotNull OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return jym.a.H0(getId(), ctx);
    }

    @NotNull
    PackLayerComponentId getId();

    default boolean h(@NotNull OverlayBuildContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return jym.a.H0(getId(), ctx).getBind();
    }
}
