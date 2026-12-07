package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.oplus.aiunit.vision.d4n;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.yin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/gpp;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/gyd;", HttpHeaders.CTX, "Lkotlin/Function1;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "", "filter", "Lcom/oplus/aiunit/vision/n63;", "decision", "", "c", "(Lcom/oplus/aiunit/vision/gyd;Lkotlin/jvm/functions/Function1;Lcom/oplus/aiunit/vision/n63;)V", "Lcom/oplus/aiunit/vision/vyd;", "b", "(Lcom/oplus/aiunit/vision/vyd;Lkotlin/jvm/functions/Function1;Lcom/oplus/aiunit/vision/n63;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetChromeOverlays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetChromeOverlays.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/WidgetChromeSupport\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,252:1\n774#2:253\n865#2,2:254\n1878#2,3:256\n774#2:259\n865#2,2:260\n1869#2,2:262\n*S KotlinDebug\n*F\n+ 1 WidgetChromeOverlays.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/WidgetChromeSupport\n*L\n190#1:253\n190#1:254,2\n190#1:256,3\n225#1:259\n225#1:260,2\n225#1:262,2\n*E\n"})
/* loaded from: classes2.dex */
public final class gpp {

    @NotNull
    public static final gpp a = new gpp();

    public static final ImageView d(OverlayBindContext overlayBindContext) {
        return new ImageView(overlayBindContext.getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(@NotNull vyd ctx, @NotNull Function1<? super TemplateTopOverlayData, Boolean> filter, @NotNull ChromeDecision decision) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(decision, "decision");
        TemplatePreviewFrame frame = ctx.getBuild().getFrame();
        List<TemplateTopOverlayData> listM = frame.m();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            if (filter.invoke(obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d4n.WidgetImageRender widgetImageRenderA = d4n.a.A((TemplateTopOverlayData) it.next(), frame, ctx.getHostWidth(), ctx.getHostHeight());
            if (widgetImageRenderA != null) {
                ctx.a(decision.getId(), new yin.Rasterized(widgetImageRenderA.getBitmap(), decision.getLayerZ(), 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, widgetImageRenderA.getLayout().getWidthPx(), widgetImageRenderA.getLayout().getHeightPx(), widgetImageRenderA.getLayout().getLeftPx(), widgetImageRenderA.getLayout().getTopPx(), decision.getTrack()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(@NotNull final OverlayBindContext ctx, @NotNull Function1<? super TemplateTopOverlayData, Boolean> filter, @NotNull ChromeDecision decision) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(decision, "decision");
        TemplatePreviewFrame frame = ctx.getBuild().getFrame();
        List<TemplateTopOverlayData> listM = frame.m();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            if (filter.invoke(obj).booleanValue()) {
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
            ImageView imageViewB = d4n.a.b(templateTopOverlayData, frame, ctx.getHostWidth(), ctx.getHostHeight(), new Function0() { // from class: com.oplus.aiunit.vision.fpp
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return gpp.d(ctx);
                }
            });
            if (imageViewB != null) {
                if (decision.d()) {
                    o63 o63Var = o63.a;
                    imageView = imageViewB;
                    Context context = ctx.getContext();
                    Drawable drawable = imageView.getDrawable();
                    BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                    Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
                    o63Var.a(context, imageView, bitmap, null, "widget_" + decision.getId().name() + "_" + i);
                } else {
                    imageView = imageViewB;
                }
                ctx.getCallbacks().h(templateTopOverlayData.y(), ctx.getCallbacks().f(new dzd.CustomView(imageView, decision.getLayerZ(), 0.0f, false, decision.d(), decision.getTrack(), 12, null), ctx.getHostWidth()));
            }
            i = i2;
        }
    }
}
