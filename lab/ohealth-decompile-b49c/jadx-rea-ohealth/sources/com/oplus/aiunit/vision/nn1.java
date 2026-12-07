package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.nzd;
import com.oplus.aiunit.vision.yin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u000b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\u00020\u001c8\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/nn1;", "Lcom/oplus/aiunit/vision/lom;", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", "previous", "current", "Lcom/oplus/aiunit/vision/zyd;", "c", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/zyd;", "Lcom/oplus/aiunit/vision/gyd;", HttpHeaders.CTX, "", "d", "(Lcom/oplus/aiunit/vision/gyd;)V", "Lcom/oplus/aiunit/vision/vyd;", "f", "(Lcom/oplus/aiunit/vision/vyd;)V", "Lcom/oplus/aiunit/vision/jyd;", "", "Lcom/oplus/aiunit/vision/hyd;", "b", "(Lcom/oplus/aiunit/vision/jyd;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "getId", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "", "I", "e", "()I", "stackOrder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBlackPlateChromeOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlackPlateChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/BlackPlateChromeOverlay\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1617#2,9:101\n1869#2:110\n1870#2:112\n1626#2:113\n1#3:111\n*S KotlinDebug\n*F\n+ 1 BlackPlateChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/BlackPlateChromeOverlay\n*L\n80#1:101,9\n80#1:110\n80#1:112\n80#1:113\n80#1:111\n*E\n"})
/* loaded from: classes2.dex */
public final class nn1 implements lom {

    @NotNull
    public static final nn1 a = new nn1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final PackLayerComponentId id = PackLayerComponentId.BIZ_BLACK_PLATE;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int stackOrder = -1;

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
            OverlayBlit overlayBlitC = iyd.c(iyd.a, ((TaggedOverlayExportLayer) it.next()).getLayer(), ctx.i(), ctx.j(), null, 8, null);
            OverlayBlit overlayBlitB = overlayBlitC != null ? OverlayBlit.b(overlayBlitC, null, null, 0.0f, true, false, 23, null) : null;
            if (overlayBlitB != null) {
                arrayList.add(overlayBlitB);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        if (!ctx.h(getId())) {
            return CollectionsKt.emptyList();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(ViewCompat.MEASURED_STATE_MASK);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "apply(...)");
        nzd.Static r4 = new nzd.Static(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.setScale(ctx.getOutWidth(), ctx.getOutHeight());
        return CollectionsKt.listOf(new OverlayBlit(r4, matrix, 0.0f, true, false, 20, null));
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
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ChromeDecision chromeDecisionG = g(ctx.getBuild());
        if (chromeDecisionG.getBind()) {
            View view = new View(ctx.getContext());
            view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            view.setLayoutParams(new FrameLayout.LayoutParams(RangesKt.coerceAtLeast(ctx.getHostWidth(), 1), RangesKt.coerceAtLeast(ctx.getHostHeight(), 1)));
            ctx.getCallbacks().d(ctx.getCallbacks().f(new dzd.CustomView(view, chromeDecisionG.getLayerZ(), 0.0f, false, chromeDecisionG.d(), chromeDecisionG.getTrack(), 12, null), ctx.getHostWidth()));
        }
    }

    @Override // com.oplus.aiunit.vision.lom
    public int e() {
        return stackOrder;
    }

    @Override // com.oplus.aiunit.vision.lom
    public void f(@NotNull vyd ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ChromeDecision chromeDecisionG = g(ctx.getBuild());
        if (chromeDecisionG.getExport() && chromeDecisionG.d()) {
            int iCoerceAtLeast = RangesKt.coerceAtLeast(ctx.getHostWidth(), 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(ctx.getHostHeight(), 1);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.eraseColor(ViewCompat.MEASURED_STATE_MASK);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "apply(...)");
            ctx.a(getId(), new yin.Rasterized(bitmapCreateBitmap, chromeDecisionG.getLayerZ(), 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, iCoerceAtLeast, iCoerceAtLeast2, 0, 0, chromeDecisionG.getTrack()));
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
