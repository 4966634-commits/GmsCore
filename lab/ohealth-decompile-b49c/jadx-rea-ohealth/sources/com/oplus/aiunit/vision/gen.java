package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.color.TextColorTab;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJY\u0010\u0016\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/gen;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", TtmlNode.RUBY_BASE, "", "resolvedHex", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "image", "", "supportColor", "colorStyleCurrent", "", "Lcom/oplus/aiunit/vision/m6n;", "options", "fallbackHex", "forceTintColor", "styleDefaultColorHex", "Lcom/oplus/aiunit/vision/l6n;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/l6n;", "b", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/l6n;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePaintHex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePaintHex.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/color/TimePaintHex\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
/* loaded from: classes2.dex */
public final class gen {

    @NotNull
    public static final gen a = new gen();

    @NotNull
    public final TemplateTimeState a(@NotNull TemplateTimeState base, @Nullable String resolvedHex) {
        Integer numC;
        String string;
        Intrinsics.checkNotNullParameter(base, "base");
        String str = (resolvedHex == null || (string = StringsKt.trim((CharSequence) resolvedHex).toString()) == null || string.length() <= 0) ? null : string;
        TemplateTimeState templateTimeStateCopy$default = TemplateTimeState.copy$default(base, null, null, null, str, 0.0f, str, null, null, null, null, null, null, null, null, null, null, null, null, 262103, null);
        if (str != null && (numC = otm.a.c(str)) != null) {
            int iIntValue = numC.intValue();
            Bitmap timeBp = base.getTimeBp();
            if (timeBp != null) {
                Bitmap bitmap = timeBp.isRecycled() ? null : timeBp;
                if (bitmap != null) {
                    return TemplateTimeState.copy$default(templateTimeStateCopy$default, null, null, null, null, 0.0f, null, in1.d(bitmap, iIntValue), null, null, null, null, null, null, null, null, null, null, null, 262079, null);
                }
            }
        }
        return templateTimeStateCopy$default;
    }

    public final TextColorDecision b(String forceTintColor) {
        if (forceTintColor != null) {
            String str = ColorChoice.INSTANCE.a(forceTintColor) != null ? forceTintColor : null;
            if (str != null) {
                return new TextColorDecision(str, TextColorTab.FIXED, false, false, false, null);
            }
        }
        return null;
    }

    @NotNull
    public final TextColorDecision c(@Nullable TemplateImageItem image, boolean supportColor, @Nullable String colorStyleCurrent, @NotNull List<TextColorOption> options, @Nullable String fallbackHex, @Nullable String forceTintColor, @Nullable String styleDefaultColorHex) {
        MatchedColorInfo matched;
        MatchedColorInfo matched2;
        Intrinsics.checkNotNullParameter(options, "options");
        TextColorDecision textColorDecisionB = b(forceTintColor);
        if (textColorDecisionB != null) {
            return textColorDecisionB;
        }
        n6n n6nVar = n6n.a;
        if (!supportColor) {
            fallbackHex = styleDefaultColorHex;
        }
        String primaryColor = null;
        String color = (image == null || (matched2 = image.getMatched()) == null) ? null : matched2.getColor();
        if (image != null && (matched = image.getMatched()) != null) {
            primaryColor = matched.getPrimaryColor();
        }
        return n6nVar.g(supportColor, colorStyleCurrent, options, fallbackHex, color, primaryColor);
    }
}
