package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.ic4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/ic4;", "Lcom/oplus/aiunit/vision/i9n;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ic4;)Lcom/oplus/aiunit/vision/i9n;", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class jc4 {
    @NotNull
    public static final TextureWindowState a(@NotNull ic4 ic4Var) {
        Intrinsics.checkNotNullParameter(ic4Var, "<this>");
        if (Intrinsics.areEqual(ic4Var, ic4.b.b)) {
            return new TextureWindowState(1.0f, 1.0f, 0.0f, 0.0f);
        }
        if (!(ic4Var instanceof ic4.User)) {
            throw new NoWhenBranchMatchedException();
        }
        ic4.User user = (ic4.User) ic4Var;
        return new TextureWindowState(user.getVisibleWidth(), user.getVisibleHeight(), user.getPanX(), user.getPanY());
    }
}
