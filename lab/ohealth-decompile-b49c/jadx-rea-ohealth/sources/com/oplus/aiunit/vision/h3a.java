package com.oplus.aiunit.vision;

import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/k3a;", "key", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/k3a;)Ljava/lang/String;", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class h3a {
    @NotNull
    public static final String a(@NotNull ImageResourceKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.getTintColor() == 0) {
            return key.getName();
        }
        String string = Integer.toString(key.getTintColor() & ViewCompat.MEASURED_SIZE_MASK, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        String strPadStart = StringsKt.padStart(string, 6, '0');
        return key.getName() + ".tint_" + strPadStart;
    }
}
