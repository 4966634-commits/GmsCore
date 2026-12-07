package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.yin;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00188\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/oel;", "Lcom/oplus/aiunit/vision/lom;", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", "previous", "current", "Lcom/oplus/aiunit/vision/zyd;", "c", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/zyd;", "Lcom/oplus/aiunit/vision/gyd;", HttpHeaders.CTX, "", "d", "(Lcom/oplus/aiunit/vision/gyd;)V", "Lcom/oplus/aiunit/vision/vyd;", "f", "(Lcom/oplus/aiunit/vision/vyd;)V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "getId", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "", "I", "e", "()I", "stackOrder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStickerChromeOverlays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerChromeOverlays.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/StickerChromeOverlay\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
/* loaded from: classes2.dex */
public final class oel implements lom {

    @NotNull
    public static final oel a = new oel();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final PackLayerComponentId id = PackLayerComponentId.STICKER;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int stackOrder = 500;

    public static final Unit j(OverlayBindContext overlayBindContext, long j) {
        overlayBindContext.getCallbacks().c(j);
        return Unit.INSTANCE;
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    @Override // com.oplus.aiunit.vision.lom
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zyd c(@NotNull TemplatePreviewFrame previous, @NotNull TemplatePreviewFrame current) {
        boolean z;
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(current, "current");
        TemplateStickerLayer sticker = previous.getSticker();
        List<StickerSnapshot> listB = sticker != null ? sticker.b() : null;
        TemplateStickerLayer sticker2 = current.getSticker();
        if (Intrinsics.areEqual(listB, sticker2 != null ? sticker2.b() : null)) {
            TemplateStickerLayer sticker3 = previous.getSticker();
            Bitmap bitmap = sticker3 != null ? sticker3.getBitmap() : null;
            TemplateStickerLayer sticker4 = current.getSticker();
            if (bitmap == (sticker4 != null ? sticker4.getBitmap() : null)) {
                z = false;
            }
        } else {
            z = true;
        }
        return mom.a(z);
    }

    @Override // com.oplus.aiunit.vision.lom
    public void d(@NotNull final OverlayBindContext ctx) throws Throwable {
        TemplateStickerLayer sticker;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ChromeDecision chromeDecisionG = g(ctx.getBuild());
        if (chromeDecisionG.getBind() && (sticker = ctx.getBuild().getFrame().getSticker()) != null) {
            pel.b(ctx, sticker, "pack_ov_sticker_preview.png", chromeDecisionG.getTrack(), chromeDecisionG.getLayerZ(), chromeDecisionG.d(), new Function1() { // from class: com.oplus.aiunit.vision.nel
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return oel.j(ctx, ((Long) obj).longValue());
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.lom
    public int e() {
        return stackOrder;
    }

    @Override // com.oplus.aiunit.vision.lom
    public void f(@NotNull vyd ctx) {
        TemplateStickerLayer sticker;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ChromeDecision chromeDecisionG = g(ctx.getBuild());
        if (chromeDecisionG.getExport() && chromeDecisionG.d() && (sticker = ctx.getBuild().getFrame().getSticker()) != null) {
            Bitmap bitmap = sticker.getBitmap();
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap == null) {
                return;
            }
            dzd.RectLayout rectLayoutX = d4n.a.x(bitmap.getWidth(), bitmap.getHeight(), ctx.getHostWidth(), ctx.getHostHeight());
            PackLayerComponentId id2 = getId();
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap bitmapCopy = bitmap.copy(config, false);
            Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
            ctx.a(id2, new yin.Rasterized(bitmapCopy, chromeDecisionG.getLayerZ(), 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, rectLayoutX.getWidthPx(), rectLayoutX.getHeightPx(), rectLayoutX.getLeftPx(), rectLayoutX.getTopPx(), chromeDecisionG.getTrack()));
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
