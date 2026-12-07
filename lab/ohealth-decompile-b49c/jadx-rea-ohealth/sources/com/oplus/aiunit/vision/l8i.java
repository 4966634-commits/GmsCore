package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.nzd;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u000b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\u00020\u001c8\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/l8i;", "Lcom/oplus/aiunit/vision/lom;", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", "previous", "current", "Lcom/oplus/aiunit/vision/zyd;", "c", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/zyd;", "Lcom/oplus/aiunit/vision/gyd;", HttpHeaders.CTX, "", "d", "(Lcom/oplus/aiunit/vision/gyd;)V", "Lcom/oplus/aiunit/vision/vyd;", "f", "(Lcom/oplus/aiunit/vision/vyd;)V", "Lcom/oplus/aiunit/vision/jyd;", "", "Lcom/oplus/aiunit/vision/hyd;", "b", "(Lcom/oplus/aiunit/vision/jyd;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "getId", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "", "I", "e", "()I", "stackOrder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShadeChromeOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShadeChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/ShadeChromeOverlay\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1563#2:84\n1634#2,3:85\n1#3:88\n*S KotlinDebug\n*F\n+ 1 ShadeChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/ShadeChromeOverlay\n*L\n39#1:84\n39#1:85,3\n*E\n"})
/* loaded from: classes2.dex */
public final class l8i implements lom {

    @NotNull
    public static final l8i a = new l8i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final PackLayerComponentId id = PackLayerComponentId.BIZ_SHADE_BG;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int stackOrder = 201;

    @Override // com.oplus.aiunit.vision.lom
    public boolean a(@NotNull OverlayBuildContext overlayBuildContext) {
        return super.a(overlayBuildContext);
    }

    @Override // com.oplus.aiunit.vision.lom
    @NotNull
    public List<OverlayBlit> b(@NotNull OverlayBlitExpandContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (!ctx.h(getId())) {
            return CollectionsKt.emptyList();
        }
        Bitmap shadeBackground = ctx.getShadeBackground();
        if (shadeBackground != null) {
            if (shadeBackground.isRecycled()) {
                shadeBackground = null;
            }
            if (shadeBackground != null) {
                float fCoerceAtLeast = RangesKt.coerceAtLeast(shadeBackground.getWidth(), 1);
                float fCoerceAtLeast2 = RangesKt.coerceAtLeast(shadeBackground.getHeight(), 1);
                nzd.Static r3 = new nzd.Static(shadeBackground);
                Matrix matrix = new Matrix();
                matrix.setScale(ctx.getOutWidth() / fCoerceAtLeast, ctx.getOutHeight() / fCoerceAtLeast2);
                return CollectionsKt.listOf(new OverlayBlit(r3, matrix, 0.0f, false, false, 28, null));
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    @Override // com.oplus.aiunit.vision.lom
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zyd c(@NotNull TemplatePreviewFrame previous, @NotNull TemplatePreviewFrame current) {
        boolean z;
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(current, "current");
        if (Intrinsics.areEqual(((TemplateImageItem) CollectionsKt.firstOrNull((List) previous.e())) != null ? Long.valueOf(com.heytap.health.watchface.business.creation.category.template.preview.g.a.e(previous)) : null, ((TemplateImageItem) CollectionsKt.firstOrNull((List) current.e())) != null ? Long.valueOf(com.heytap.health.watchface.business.creation.category.template.preview.g.a.e(current)) : null)) {
            TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) previous.e());
            String bgPath = templateImageItem != null ? templateImageItem.getBgPath() : null;
            TemplateImageItem templateImageItem2 = (TemplateImageItem) CollectionsKt.firstOrNull((List) current.e());
            if (Intrinsics.areEqual(bgPath, templateImageItem2 != null ? templateImageItem2.getBgPath() : null)) {
                List<TemplateImageItem> listD = previous.d();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
                Iterator<T> it = listD.iterator();
                while (it.hasNext()) {
                    arrayList.add(((TemplateImageItem) it.next()).getBgPath());
                }
                List<TemplateImageItem> listD2 = current.d();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD2, 10));
                Iterator<T> it2 = listD2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((TemplateImageItem) it2.next()).getBgPath());
                }
                if (Intrinsics.areEqual(arrayList, arrayList2)) {
                    z = false;
                }
            }
        } else {
            z = true;
        }
        return mom.a(z);
    }

    @Override // com.oplus.aiunit.vision.lom
    public void d(@NotNull OverlayBindContext ctx) {
        Bitmap shadeBackground;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ChromeDecision chromeDecisionG = g(ctx.getBuild());
        if (chromeDecisionG.getBind() && (shadeBackground = ctx.getBuild().getShadeBackground()) != null) {
            if (shadeBackground.isRecycled()) {
                shadeBackground = null;
            }
            if (shadeBackground == null) {
                return;
            }
            ImageView imageView = new ImageView(ctx.getContext());
            imageView.setImageBitmap(shadeBackground);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(RangesKt.coerceAtLeast(ctx.getHostWidth(), 1), RangesKt.coerceAtLeast(ctx.getHostHeight(), 1)));
            ctx.getCallbacks().b(ctx.getCallbacks().f(new dzd.CustomView(imageView, chromeDecisionG.getLayerZ(), 0.0f, false, chromeDecisionG.d(), chromeDecisionG.getTrack(), 12, null), ctx.getHostWidth()));
        }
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
