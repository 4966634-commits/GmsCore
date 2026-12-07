package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/lza;", "", "b", "(Lcom/oplus/aiunit/vision/lza;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/lza;", "ROOT_NAME_PLACEHOLDER_TEXT", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class qpl {

    @NotNull
    public static final LocalizedText a = new LocalizedText("\u0001", "\u0001", "\u0001", "\u0001");

    public static final boolean b(@NotNull LocalizedText localizedText) {
        Intrinsics.checkNotNullParameter(localizedText, "<this>");
        return StringsKt.isBlank(localizedText.getCn()) && StringsKt.isBlank(localizedText.getEn()) && StringsKt.isBlank(localizedText.getHk()) && StringsKt.isBlank(localizedText.getTw());
    }
}
