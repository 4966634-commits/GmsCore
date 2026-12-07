package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/e6l;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "viewW", "viewH", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;II)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "", "ideal", "minT", "maxT", "b", "(FFF)F", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStaticFrameContentClamp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticFrameContentClamp.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/frame/StaticFrameContentClamp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
/* loaded from: classes2.dex */
public final class e6l {

    @NotNull
    public static final e6l a = new e6l();

    @NotNull
    public final TemplateImageItem a(@NotNull TemplateImageItem item, int viewW, int viewH) {
        Bitmap origin;
        Bitmap bgMask;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.isVideoSlot() && (origin = item.getOrigin()) != null) {
            if (origin.isRecycled()) {
                origin = null;
            }
            if (origin != null) {
                float width = origin.getWidth();
                float height = origin.getHeight();
                if (width > 0.0f && height > 0.0f && (bgMask = item.getBgMask()) != null) {
                    if (bgMask.isRecycled()) {
                        bgMask = null;
                    }
                    if (bgMask != null && !c(item)) {
                        Integer numValueOf = Integer.valueOf(item.getContentViewWidth());
                        if (numValueOf.intValue() <= 0) {
                            numValueOf = null;
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : viewW;
                        Integer numValueOf2 = Integer.valueOf(item.getContentViewHeight());
                        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
                        int iIntValue2 = num != null ? num.intValue() : viewH;
                        if (iIntValue > 0 && iIntValue2 > 0) {
                            RectF rectFB = y9b.a.b(bgMask, iIntValue, iIntValue2);
                            if (rectFB == null) {
                                rectFB = new RectF(0.0f, 0.0f, iIntValue, iIntValue2);
                            }
                            if (rectFB.width() > 0.0f && rectFB.height() > 0.0f) {
                                float fCoerceAtLeast = RangesKt.coerceAtLeast(Math.max(item.getContentScale(), Math.max(rectFB.width() / width, rectFB.height() / height)), 0.01f);
                                float f = rectFB.right - (width * fCoerceAtLeast);
                                float f2 = rectFB.left;
                                float f3 = rectFB.bottom - (height * fCoerceAtLeast);
                                float f4 = rectFB.top;
                                float fB = b(item.getContentTranslateX(), f, f2);
                                float fB2 = b(item.getContentTranslateY(), f3, f4);
                                hnp.d("StaticFrameContentClamp", "clamp after frame widgetId=" + item.getWidgetId() + " scale=" + item.getContentScale() + "→" + fCoerceAtLeast + " tx=" + item.getContentTranslateX() + "→" + fB + " ty=" + item.getContentTranslateY() + "→" + fB2 + " clampRect=" + rectFB);
                                if (item.getContentViewWidth() > 0) {
                                    iIntValue = item.getContentViewWidth();
                                }
                                int i = iIntValue;
                                if (item.getContentViewHeight() > 0) {
                                    iIntValue2 = item.getContentViewHeight();
                                }
                                return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, fCoerceAtLeast, fB, fB2, i, iIntValue2, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -249, 3, null);
                            }
                        }
                    }
                }
            }
        }
        return item;
    }

    public final float b(float ideal, float minT, float maxT) {
        return minT <= maxT ? RangesKt.coerceIn(ideal, minT, maxT) : (minT + maxT) * 0.5f;
    }

    public final boolean c(TemplateImageItem item) {
        return item.isUninitializedContentTransform();
    }
}
