package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/d2n;", "", "<init>", "()V", "", ResourcesUtil.ResourceType.RAW, "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "centerX", "rectWidth", "groupWidth", "align", "b", "(FLjava/lang/Float;FLjava/lang/String;)F", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class d2n {

    @NotNull
    public static final d2n a = new d2n();

    public final float a(float centerX, @Nullable Float rectWidth, float groupWidth, @Nullable String align) {
        return b(centerX, rectWidth, groupWidth, align) + (groupWidth / 2.0f);
    }

    public final float b(float centerX, @Nullable Float rectWidth, float groupWidth, @Nullable String align) {
        if (rectWidth != null && rectWidth.floatValue() > 0.0f) {
            float fFloatValue = centerX - (rectWidth.floatValue() / 2.0f);
            float fFloatValue2 = (rectWidth.floatValue() / 2.0f) + centerX;
            String strC = c(align);
            if (Intrinsics.areEqual(strC, FontOption.ALIGN_LEFT)) {
                return fFloatValue;
            }
            if (Intrinsics.areEqual(strC, FontOption.ALIGN_RIGHT)) {
                return fFloatValue2 - groupWidth;
            }
        }
        return centerX - (groupWidth / 2.0f);
    }

    @NotNull
    public final String c(@Nullable String raw) {
        String upperCase;
        String string;
        if (raw == null || (string = StringsKt.trim((CharSequence) raw).toString()) == null) {
            upperCase = null;
        } else {
            upperCase = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        if (upperCase != null) {
            int iHashCode = upperCase.hashCode();
            if (iHashCode != 2332679) {
                if (iHashCode != 77974012) {
                    if (iHashCode == 1984282709) {
                        upperCase.equals(FontOption.ALIGN_CENTER);
                    }
                } else if (upperCase.equals(FontOption.ALIGN_RIGHT)) {
                    return FontOption.ALIGN_RIGHT;
                }
            } else if (upperCase.equals(FontOption.ALIGN_LEFT)) {
                return FontOption.ALIGN_LEFT;
            }
        }
        return FontOption.ALIGN_CENTER;
    }
}
