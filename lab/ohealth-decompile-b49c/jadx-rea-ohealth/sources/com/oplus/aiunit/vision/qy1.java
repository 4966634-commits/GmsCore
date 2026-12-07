package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.yin;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\u00020\u001c8\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/qy1;", "Lcom/oplus/aiunit/vision/lom;", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", "previous", "current", "Lcom/oplus/aiunit/vision/zyd;", "c", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/zyd;", "Lcom/oplus/aiunit/vision/gyd;", HttpHeaders.CTX, "", "d", "(Lcom/oplus/aiunit/vision/gyd;)V", "Lcom/oplus/aiunit/vision/jyd;", "", "Lcom/oplus/aiunit/vision/hyd;", "b", "(Lcom/oplus/aiunit/vision/jyd;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/vyd;", "f", "(Lcom/oplus/aiunit/vision/vyd;)V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "getId", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "", "I", "e", "()I", "stackOrder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBorderChromeOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BorderChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/BorderChromeOverlay\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n1#2:88\n1#2:99\n1617#3,9:89\n1869#3:98\n1870#3:100\n1626#3:101\n*S KotlinDebug\n*F\n+ 1 BorderChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/BorderChromeOverlay\n*L\n52#1:99\n52#1:89,9\n52#1:98\n52#1:100\n52#1:101\n*E\n"})
/* loaded from: classes2.dex */
public final class qy1 implements lom {

    @NotNull
    public static final qy1 a = new qy1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final PackLayerComponentId id = PackLayerComponentId.BIZ_BORDER;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int stackOrder = 200;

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
        for (TaggedOverlayExportLayer taggedOverlayExportLayer : listK) {
            boolean z = taggedOverlayExportLayer.getLayer().getLayerZ() != -4;
            OverlayBlit overlayBlitC = iyd.c(iyd.a, taggedOverlayExportLayer.getLayer(), ctx.i(), ctx.j(), null, 8, null);
            OverlayBlit overlayBlitB = overlayBlitC != null ? OverlayBlit.b(overlayBlitC, null, null, 0.0f, false, z, 15, null) : null;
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
        return mom.a(ry1.a(previous, current));
    }

    @Override // com.oplus.aiunit.vision.lom
    public void d(@NotNull OverlayBindContext ctx) {
        Bitmap borderBitmap;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ChromeDecision chromeDecisionG = g(ctx.getBuild());
        if (chromeDecisionG.getBind() && (borderBitmap = ctx.getBuild().getBorderBitmap()) != null) {
            if (borderBitmap.isRecycled()) {
                borderBitmap = null;
            }
            if (borderBitmap == null) {
                return;
            }
            ImageView imageView = new ImageView(ctx.getContext());
            imageView.setImageBitmap(borderBitmap);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(RangesKt.coerceAtLeast(ctx.getHostWidth(), 1), RangesKt.coerceAtLeast(ctx.getHostHeight(), 1)));
            ctx.getCallbacks().a(ctx.getCallbacks().f(new dzd.CustomView(imageView, chromeDecisionG.getLayerZ(), 0.0f, false, chromeDecisionG.d(), chromeDecisionG.getTrack(), 12, null), ctx.getHostWidth()));
        }
    }

    @Override // com.oplus.aiunit.vision.lom
    public int e() {
        return stackOrder;
    }

    @Override // com.oplus.aiunit.vision.lom
    public void f(@NotNull vyd ctx) {
        Bitmap borderBitmap;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ChromeDecision chromeDecisionG = g(ctx.getBuild());
        if (chromeDecisionG.getExport() && chromeDecisionG.d() && (borderBitmap = ctx.getBuild().getBorderBitmap()) != null) {
            if (borderBitmap.isRecycled()) {
                borderBitmap = null;
            }
            if (borderBitmap == null) {
                return;
            }
            PackLayerComponentId id2 = getId();
            Bitmap.Config config = borderBitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap bitmapCopy = borderBitmap.copy(config, false);
            Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
            ctx.a(id2, new yin.Rasterized(bitmapCopy, chromeDecisionG.getLayerZ(), 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, ctx.getHostWidth(), ctx.getHostHeight(), 0, 0, chromeDecisionG.getTrack()));
        }
    }

    @Override // com.oplus.aiunit.vision.lom
    @NotNull
    public ChromeDecision g(@NotNull OverlayBuildContext overlayBuildContext) {
        return super.g(overlayBuildContext);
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
}
