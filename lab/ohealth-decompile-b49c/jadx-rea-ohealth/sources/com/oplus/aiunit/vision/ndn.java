package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.FilteredTimeOverlayView;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.oplus.aiunit.vision.yin;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00188\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\u00020\u001d8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/ndn;", "Lcom/oplus/aiunit/vision/lom;", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", "previous", "current", "Lcom/oplus/aiunit/vision/zyd;", "c", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/zyd;", "Lcom/oplus/aiunit/vision/gyd;", HttpHeaders.CTX, "", "d", "(Lcom/oplus/aiunit/vision/gyd;)V", "Lcom/oplus/aiunit/vision/vyd;", "f", "(Lcom/oplus/aiunit/vision/vyd;)V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "getId", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "", "I", "e", "()I", "stackOrder", "", "Z", "getPreviewOnlyByDefault", "()Z", "previewOnlyByDefault", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeDigitsChromeOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeDigitsChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/TimeDigitsChromeOverlay\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n256#2,2:97\n1#3:99\n*S KotlinDebug\n*F\n+ 1 TimeDigitsChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/TimeDigitsChromeOverlay\n*L\n55#1:97,2\n*E\n"})
/* loaded from: classes2.dex */
public final class ndn implements lom {

    @NotNull
    public static final ndn a = new ndn();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final PackLayerComponentId id = PackLayerComponentId.TIME_DIGITS;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int stackOrder = 600;

    /* renamed from: d, reason: from kotlin metadata */
    public static final boolean previewOnlyByDefault = true;

    @Override // com.oplus.aiunit.vision.lom
    public boolean a(@NotNull OverlayBuildContext overlayBuildContext) {
        return super.a(overlayBuildContext);
    }

    @Override // com.oplus.aiunit.vision.lom
    @NotNull
    public List<OverlayBlit> b(@NotNull OverlayBlitExpandContext overlayBlitExpandContext) {
        return super.b(overlayBlitExpandContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    @Override // com.oplus.aiunit.vision.lom
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zyd c(@NotNull TemplatePreviewFrame previous, @NotNull TemplatePreviewFrame current) {
        boolean z;
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(current, "current");
        TemplateTimeState time = previous.getTime();
        TemplateTimeState time2 = current.getTime();
        if ((time != null ? time.getTimeBp() : null) != (time2 != null ? time2.getTimeBp() : null)) {
            z = true;
        } else {
            if (Intrinsics.areEqual(time != null ? time.getStartX() : null, time2 != null ? time2.getStartX() : null)) {
                if (Intrinsics.areEqual(time != null ? time.getStartY() : null, time2 != null ? time2.getStartY() : null)) {
                    if (Intrinsics.areEqual(time != null ? time.getWidth() : null, time2 != null ? time2.getWidth() : null)) {
                        if (Intrinsics.areEqual(time != null ? time.getHeight() : null, time2 != null ? time2.getHeight() : null)) {
                            if (Intrinsics.areEqual(time != null ? time.getTimeStyleId() : null, time2 != null ? time2.getTimeStyleId() : null)) {
                                if (Intrinsics.areEqual(time != null ? time.getFontId() : null, time2 != null ? time2.getFontId() : null)) {
                                    if (Intrinsics.areEqual(time != null ? time.getFontWeightId() : null, time2 != null ? time2.getFontWeightId() : null)) {
                                        if (Intrinsics.areEqual(time != null ? time.getFinalColorHex() : null, time2 != null ? time2.getFinalColorHex() : null)) {
                                            z = false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return mom.a(z);
    }

    @Override // com.oplus.aiunit.vision.lom
    public void d(@NotNull OverlayBindContext ctx) {
        TemplatePreviewFrame frame;
        TemplateTimeState time;
        Bitmap timeBp;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ChromeDecision chromeDecisionG = g(ctx.getBuild());
        if (!chromeDecisionG.getBind() || (time = (frame = ctx.getBuild().getFrame()).getTime()) == null || (timeBp = time.getTimeBp()) == null) {
            return;
        }
        float hostWidth = ctx.getHostWidth() / RangesKt.coerceAtLeast(frame.getScreenWidth(), 1.0f);
        float hostHeight = ctx.getHostHeight() / RangesKt.coerceAtLeast(frame.getScreenHeight(), 1.0f);
        Float startX = time.getStartX();
        int iFloatValue = (int) ((startX != null ? startX.floatValue() : 0.0f) * hostWidth);
        Float startY = time.getStartY();
        int iFloatValue2 = (int) ((startY != null ? startY.floatValue() : 0.0f) * hostHeight);
        Float width = time.getWidth();
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) ((width != null ? width.floatValue() : timeBp.getWidth()) * hostWidth), 1);
        Float height = time.getHeight();
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) ((height != null ? height.floatValue() : timeBp.getHeight()) * hostHeight), 1);
        FilteredTimeOverlayView filteredTimeOverlayView = new FilteredTimeOverlayView(ctx.getContext(), null, 0, 6, null);
        filteredTimeOverlayView.setOverlayBitmap(timeBp);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iCoerceAtLeast, iCoerceAtLeast2);
        layoutParams.leftMargin = iFloatValue;
        layoutParams.topMargin = iFloatValue2;
        filteredTimeOverlayView.setLayoutParams(layoutParams);
        filteredTimeOverlayView.setVisibility(0);
        ctx.getCallbacks().g(filteredTimeOverlayView, ctx.getHostWidth(), chromeDecisionG.getTrack(), chromeDecisionG.getLayerZ());
    }

    @Override // com.oplus.aiunit.vision.lom
    public int e() {
        return stackOrder;
    }

    @Override // com.oplus.aiunit.vision.lom
    public void f(@NotNull vyd ctx) {
        TemplatePreviewFrame frame;
        TemplateTimeState time;
        Bitmap timeBp;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ChromeDecision chromeDecisionG = g(ctx.getBuild());
        if (!chromeDecisionG.getExport() || !chromeDecisionG.d() || (time = (frame = ctx.getBuild().getFrame()).getTime()) == null || (timeBp = time.getTimeBp()) == null) {
            return;
        }
        if (timeBp.isRecycled()) {
            timeBp = null;
        }
        if (timeBp == null) {
            return;
        }
        float hostWidth = ctx.getHostWidth() / RangesKt.coerceAtLeast(frame.getScreenWidth(), 1.0f);
        float hostHeight = ctx.getHostHeight() / RangesKt.coerceAtLeast(frame.getScreenHeight(), 1.0f);
        Float startX = time.getStartX();
        int iFloatValue = (int) ((startX != null ? startX.floatValue() : 0.0f) * hostWidth);
        Float startY = time.getStartY();
        int iFloatValue2 = (int) ((startY != null ? startY.floatValue() : 0.0f) * hostHeight);
        Float width = time.getWidth();
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) ((width != null ? width.floatValue() : timeBp.getWidth()) * hostWidth), 1);
        Float height = time.getHeight();
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) ((height != null ? height.floatValue() : timeBp.getHeight()) * hostHeight), 1);
        PackLayerComponentId id2 = getId();
        Bitmap.Config config = timeBp.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCopy = timeBp.copy(config, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
        ctx.a(id2, new yin.Rasterized(bitmapCopy, chromeDecisionG.getLayerZ(), 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, iCoerceAtLeast, iCoerceAtLeast2, iFloatValue, iFloatValue2, chromeDecisionG.getTrack()));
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
