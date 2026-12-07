package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.DeviceProfile;
import com.heytap.facekit.converter.context.ImageColorGamut;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "argb", "Lcom/heytap/facekit/converter/context/DeviceProfile;", "profile", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/heytap/facekit/converter/context/DeviceProfile;)I", "", "value", "b", "(Ljava/lang/String;Lcom/heytap/facekit/converter/context/DeviceProfile;)I", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class nr5 {
    public static final int a(int i, @NotNull DeviceProfile profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (i == 0) {
            return 0;
        }
        return profile.getImageColorGamut() != ImageColorGamut.DISPLAY_P3 ? i : rf3.a.a(i);
    }

    public static final int b(@Nullable String str, @NotNull DeviceProfile profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        return a(kf3.a(str), profile);
    }
}
