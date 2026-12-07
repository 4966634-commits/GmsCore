package com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.WidgetBackgroundChromeOverlay;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.oplus.aiunit.vision.ChromeDecision;
import com.oplus.aiunit.vision.OverlayBindContext;
import com.oplus.aiunit.vision.OverlayBlit;
import com.oplus.aiunit.vision.OverlayBlitExpandContext;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.ajn;
import com.oplus.aiunit.vision.d4n;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.jym;
import com.oplus.aiunit.vision.k6n;
import com.oplus.aiunit.vision.lom;
import com.oplus.aiunit.vision.o63;
import com.oplus.aiunit.vision.qyd;
import com.oplus.aiunit.vision.vyd;
import com.oplus.aiunit.vision.yin;
import com.oplus.aiunit.vision.zyd;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\u00020\u001f8\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/WidgetBackgroundChromeOverlay;", "Lcom/oplus/aiunit/vision/lom;", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", "previous", "current", "Lcom/oplus/aiunit/vision/zyd;", "c", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/zyd;", "Lcom/oplus/aiunit/vision/gyd;", HttpHeaders.CTX, "", "d", "(Lcom/oplus/aiunit/vision/gyd;)V", "Lcom/oplus/aiunit/vision/vyd;", "f", "(Lcom/oplus/aiunit/vision/vyd;)V", "Lcom/oplus/aiunit/vision/lyd;", "build", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "overlay", "Lcom/oplus/aiunit/vision/n63;", "k", "(Lcom/oplus/aiunit/vision/lyd;Lcom/heytap/health/watchface/business/creation/category/template/preview/k;)Lcom/oplus/aiunit/vision/n63;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "getId", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "", "I", "e", "()I", "stackOrder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetChromeOverlays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetChromeOverlays.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/WidgetBackgroundChromeOverlay\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,252:1\n774#2:253\n865#2,2:254\n774#2:256\n865#2,2:257\n1878#2,3:259\n774#2:262\n865#2,2:263\n1869#2,2:265\n*S KotlinDebug\n*F\n+ 1 WidgetChromeOverlays.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/WidgetBackgroundChromeOverlay\n*L\n32#1:253\n32#1:254,2\n33#1:256\n33#1:257,2\n34#1:259,3\n68#1:262\n68#1:263,2\n68#1:265,2\n*E\n"})
/* loaded from: classes2.dex */
public final class WidgetBackgroundChromeOverlay implements lom {

    @NotNull
    public static final WidgetBackgroundChromeOverlay a = new WidgetBackgroundChromeOverlay();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final PackLayerComponentId id = PackLayerComponentId.WIDGET_BG;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int stackOrder = 300;

    public static final ImageView j(OverlayBindContext overlayBindContext) {
        return new ImageView(overlayBindContext.getContext());
    }

    @Override // com.oplus.aiunit.vision.lom
    public boolean a(@NotNull OverlayBuildContext overlayBuildContext) {
        return super.a(overlayBuildContext);
    }

    @Override // com.oplus.aiunit.vision.lom
    @NotNull
    public List<OverlayBlit> b(@NotNull OverlayBlitExpandContext overlayBlitExpandContext) {
        return super.b(overlayBlitExpandContext);
    }

    @Override // com.oplus.aiunit.vision.lom
    @NotNull
    public zyd c(@NotNull TemplatePreviewFrame previous, @NotNull TemplatePreviewFrame current) {
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(current, "current");
        return k6n.a(previous.m(), current.m(), new WidgetBackgroundChromeOverlay$refreshDelta$1(ajn.a));
    }

    @Override // com.oplus.aiunit.vision.lom
    public void d(@NotNull final OverlayBindContext ctx) throws Throwable {
        ImageView imageViewB;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        TemplatePreviewFrame frame = ctx.getBuild().getFrame();
        List<TemplateTopOverlayData> listM = frame.m();
        ajn ajnVar = ajn.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            if (ajnVar.e((TemplateTopOverlayData) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (qyd.a(ctx, (TemplateTopOverlayData) obj2)) {
                arrayList2.add(obj2);
            }
        }
        int i = 0;
        for (Object obj3 : arrayList2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateTopOverlayData templateTopOverlayData = (TemplateTopOverlayData) obj3;
            ChromeDecision chromeDecisionK = a.k(ctx.getBuild(), templateTopOverlayData);
            if (chromeDecisionK.getBind() && (imageViewB = d4n.a.b(templateTopOverlayData, frame, ctx.getHostWidth(), ctx.getHostHeight(), new Function0() { // from class: com.oplus.aiunit.vision.dpp
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WidgetBackgroundChromeOverlay.j(ctx);
                }
            })) != null) {
                if (chromeDecisionK.d()) {
                    o63 o63Var = o63.a;
                    imageView = imageViewB;
                    Context context = ctx.getContext();
                    Drawable drawable = imageView.getDrawable();
                    BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                    o63Var.a(context, imageView, bitmapDrawable != null ? bitmapDrawable.getBitmap() : null, null, "widget_bg_" + i);
                } else {
                    imageView = imageViewB;
                }
                ctx.getCallbacks().h(templateTopOverlayData.y(), ctx.getCallbacks().f(new dzd.CustomView(imageView, chromeDecisionK.getLayerZ(), 0.0f, false, chromeDecisionK.d(), chromeDecisionK.getTrack(), 12, null), ctx.getHostWidth()));
            }
            i = i2;
        }
    }

    @Override // com.oplus.aiunit.vision.lom
    public int e() {
        return stackOrder;
    }

    @Override // com.oplus.aiunit.vision.lom
    public void f(@NotNull vyd ctx) {
        d4n.WidgetImageRender widgetImageRenderA;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        TemplatePreviewFrame frame = ctx.getBuild().getFrame();
        List<TemplateTopOverlayData> listM = frame.m();
        ajn ajnVar = ajn.a;
        ArrayList<TemplateTopOverlayData> arrayList = new ArrayList();
        for (Object obj : listM) {
            if (ajnVar.e((TemplateTopOverlayData) obj)) {
                arrayList.add(obj);
            }
        }
        for (TemplateTopOverlayData templateTopOverlayData : arrayList) {
            WidgetBackgroundChromeOverlay widgetBackgroundChromeOverlay = a;
            ChromeDecision chromeDecisionK = widgetBackgroundChromeOverlay.k(ctx.getBuild(), templateTopOverlayData);
            if (chromeDecisionK.getExport() && chromeDecisionK.d() && (widgetImageRenderA = d4n.a.A(templateTopOverlayData, frame, ctx.getHostWidth(), ctx.getHostHeight())) != null) {
                ctx.a(widgetBackgroundChromeOverlay.getId(), new yin.Rasterized(widgetImageRenderA.getBitmap(), chromeDecisionK.getLayerZ(), 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, widgetImageRenderA.getLayout().getWidthPx(), widgetImageRenderA.getLayout().getHeightPx(), widgetImageRenderA.getLayout().getLeftPx(), widgetImageRenderA.getLayout().getTopPx(), chromeDecisionK.getTrack()));
            }
        }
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

    public final ChromeDecision k(OverlayBuildContext build, TemplateTopOverlayData overlay) {
        return jym.a.I0(overlay, OverlayBuildContext.b(build, null, TemplatePreviewFrame.c(build.getFrame(), null, null, 0, 0, null, false, null, 0L, null, CollectionsKt.listOf(overlay), null, 1535, null), null, null, null, false, false, false, false, 509, null));
    }
}
