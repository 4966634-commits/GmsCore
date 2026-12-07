package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0003\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/Function0;", "Lcom/oplus/aiunit/vision/ct6;", "sessionProvider", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/jvm/functions/Function0;)Lcom/oplus/aiunit/vision/ct6;", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class dt6 {
    @NotNull
    public static final EditorSession a(@NotNull Function0<EditorSession> sessionProvider) {
        Intrinsics.checkNotNullParameter(sessionProvider, "sessionProvider");
        EditorSession editorSessionInvoke = sessionProvider.invoke();
        if (editorSessionInvoke != null) {
            return editorSessionInvoke;
        }
        throw new IllegalStateException("请先 loadWatchFace");
    }
}
