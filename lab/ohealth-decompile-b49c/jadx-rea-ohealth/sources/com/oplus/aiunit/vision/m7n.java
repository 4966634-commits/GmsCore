package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.color.TextColorTab;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0015\u001a\u0004\u0018\u00010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/m7n;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "image", "Lcom/oplus/aiunit/vision/f2n;", "slot", "", "colorStyleCurrent", "", "Lcom/oplus/aiunit/vision/m6n;", "options", "imageItems", "forceTintColor", "Lcom/oplus/aiunit/vision/l6n;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/f2n;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/oplus/aiunit/vision/l6n;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/l6n;", "fallback", "c", "(Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/f2n;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPaintHex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPaintHex.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/color/TextPaintHex\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1#2:56\n295#3,2:57\n*S KotlinDebug\n*F\n+ 1 TextPaintHex.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/color/TextPaintHex\n*L\n52#1:57,2\n*E\n"})
/* loaded from: classes2.dex */
public final class m7n {

    @NotNull
    public static final m7n a = new m7n();

    public final TextColorDecision a(String forceTintColor) {
        if (forceTintColor != null) {
            String str = ColorChoice.INSTANCE.a(forceTintColor) != null ? forceTintColor : null;
            if (str != null) {
                return new TextColorDecision(str, TextColorTab.FIXED, false, false, false, null);
            }
        }
        return null;
    }

    @NotNull
    public final TextColorDecision b(@Nullable TemplateImageItem image, @NotNull TemplateTextState slot, @Nullable String colorStyleCurrent, @NotNull List<TextColorOption> options, @NotNull List<TemplateImageItem> imageItems, @Nullable String forceTintColor) {
        MatchedColorInfo matched;
        MatchedColorInfo matched2;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(imageItems, "imageItems");
        TextColorDecision textColorDecisionA = a(forceTintColor);
        if (textColorDecisionA != null) {
            return textColorDecisionA;
        }
        TemplateImageItem templateImageItemC = c(imageItems, image, slot);
        n6n n6nVar = n6n.a;
        boolean supportColor = slot.getSupportColor();
        String colorHex = slot.getColorHex();
        String primaryColor = null;
        String color = (templateImageItemC == null || (matched2 = templateImageItemC.getMatched()) == null) ? null : matched2.getColor();
        if (templateImageItemC != null && (matched = templateImageItemC.getMatched()) != null) {
            primaryColor = matched.getPrimaryColor();
        }
        return n6nVar.g(supportColor, colorStyleCurrent, options, colorHex, color, primaryColor);
    }

    public final TemplateImageItem c(List<TemplateImageItem> imageItems, TemplateImageItem fallback, TemplateTextState slot) {
        String relatedId = slot.getRelatedId();
        if (relatedId != null) {
            Object obj = null;
            if (StringsKt.isBlank(relatedId)) {
                relatedId = null;
            }
            if (relatedId != null) {
                Iterator<T> it = imageItems.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((TemplateImageItem) next).getRelatedId(), relatedId)) {
                        obj = next;
                        break;
                    }
                }
                TemplateImageItem templateImageItem = (TemplateImageItem) obj;
                if (templateImageItem != null) {
                    return templateImageItem;
                }
            }
        }
        return fallback;
    }
}
