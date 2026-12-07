package com.heytap.sports.cast.fluidcloudlottie;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/sports/cast/fluidcloudlottie/a;", "", "<init>", "()V", "", "sportMode", "", "isFatBurnMode", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IZ)Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    @NotNull
    public final String a(int sportMode, boolean isFatBurnMode) {
        return SportCastFluidCloudLottieStyle.INSTANCE.a(isFatBurnMode).getDirName() + "/sport_cast_" + sportMode + ".json";
    }
}
