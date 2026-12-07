package com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay;

import android.graphics.Typeface;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.TextChromeOverlay;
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
import com.oplus.aiunit.vision.k6n;
import com.oplus.aiunit.vision.lom;
import com.oplus.aiunit.vision.qyd;
import com.oplus.aiunit.vision.vyd;
import com.oplus.aiunit.vision.yin;
import com.oplus.aiunit.vision.zyd;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00188\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/TextChromeOverlay;", "Lcom/oplus/aiunit/vision/lom;", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", "previous", "current", "Lcom/oplus/aiunit/vision/zyd;", "c", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/zyd;", "Lcom/oplus/aiunit/vision/gyd;", HttpHeaders.CTX, "", "d", "(Lcom/oplus/aiunit/vision/gyd;)V", "Lcom/oplus/aiunit/vision/vyd;", "f", "(Lcom/oplus/aiunit/vision/vyd;)V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "getId", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "", "I", "e", "()I", "stackOrder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextChromeOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/TextChromeOverlay\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n774#2:139\n865#2,2:140\n774#2:142\n865#2,2:143\n1869#2,2:145\n774#2:147\n865#2,2:148\n1869#2,2:150\n*S KotlinDebug\n*F\n+ 1 TextChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/TextChromeOverlay\n*L\n34#1:139\n34#1:140,2\n35#1:142\n35#1:143,2\n36#1:145,2\n62#1:147\n62#1:148,2\n62#1:150,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TextChromeOverlay implements lom {

    @NotNull
    public static final TextChromeOverlay a = new TextChromeOverlay();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final PackLayerComponentId id = PackLayerComponentId.TEXT;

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
        return k6n.a(previous.m(), current.m(), new TextChromeOverlay$refreshDelta$1(ajn.a));
    }

    @Override // com.oplus.aiunit.vision.lom
    public void d(@NotNull final OverlayBindContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ChromeDecision chromeDecisionG = g(ctx.getBuild());
        if (chromeDecisionG.getBind()) {
            TemplatePreviewFrame frame = ctx.getBuild().getFrame();
            List<TemplateTopOverlayData> listM = frame.m();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM) {
                if (ajn.a.c((TemplateTopOverlayData) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList<TemplateTopOverlayData> arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (qyd.a(ctx, (TemplateTopOverlayData) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            for (TemplateTopOverlayData templateTopOverlayData : arrayList2) {
                ImageView imageViewI = d4n.a.i(templateTopOverlayData, frame, ctx.getHostWidth(), ctx.getHostHeight(), new Function0() { // from class: com.oplus.aiunit.vision.j6n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextChromeOverlay.j(ctx);
                    }
                }, ctx.f());
                if (imageViewI != null) {
                    ctx.getCallbacks().h(templateTopOverlayData.y(), ctx.getCallbacks().f(new dzd.CustomView(imageViewI, chromeDecisionG.getLayerZ(), 0.0f, false, chromeDecisionG.d(), chromeDecisionG.getTrack(), 12, null), ctx.getHostWidth()));
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lom
    public int e() {
        return stackOrder;
    }

    @Override // com.oplus.aiunit.vision.lom
    public void f(@NotNull vyd ctx) {
        Typeface typefaceF;
        d4n d4nVar;
        d4n.TextOverlayExportLayout textOverlayExportLayoutY;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ChromeDecision chromeDecisionG = g(ctx.getBuild());
        if (chromeDecisionG.getExport() && chromeDecisionG.d()) {
            TemplatePreviewFrame frame = ctx.getBuild().getFrame();
            List<TemplateTopOverlayData> listM = frame.m();
            ArrayList<TemplateTopOverlayData> arrayList = new ArrayList();
            for (Object obj : listM) {
                if (ajn.a.c((TemplateTopOverlayData) obj)) {
                    arrayList.add(obj);
                }
            }
            for (TemplateTopOverlayData templateTopOverlayData : arrayList) {
                String text = templateTopOverlayData.getText();
                if (text != null && !StringsKt.isBlank(text) && (textOverlayExportLayoutY = (d4nVar = d4n.a).y(templateTopOverlayData, frame, ctx.getHostWidth(), ctx.getHostHeight(), (typefaceF = TemplatePackExportOverlayBinder.a.f(templateTopOverlayData)))) != null) {
                    ctx.a(a.getId(), new yin.Rasterized(d4nVar.s(templateTopOverlayData, textOverlayExportLayoutY.getDisplayText(), textOverlayExportLayoutY.getWidthPx(), textOverlayExportLayoutY.getHeightPx(), textOverlayExportLayoutY.getTextSizePx(), typefaceF, textOverlayExportLayoutY.getSpacingPx()), chromeDecisionG.getLayerZ(), 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, textOverlayExportLayoutY.getWidthPx(), textOverlayExportLayoutY.getHeightPx(), textOverlayExportLayoutY.getLeftPx(), textOverlayExportLayoutY.getTopPx(), chromeDecisionG.getTrack()));
                }
            }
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
