package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)I", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class kf3 {
    public static final int a(@Nullable String str) {
        String strRemovePrefix;
        Long longOrNull;
        int iLongValue = 0;
        if (str != null && !StringsKt.isBlank(str) && (longOrNull = StringsKt.toLongOrNull((strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "#")), 16)) != null) {
            iLongValue = (int) longOrNull.longValue();
            if (strRemovePrefix.length() == 6) {
                return (-16777216) | iLongValue;
            }
        }
        return iLongValue;
    }
}
