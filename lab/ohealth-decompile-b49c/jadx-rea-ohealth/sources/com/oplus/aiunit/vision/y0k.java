package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.fluidcloudlottie.SportCastFluidCloudLottieStyle;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/y0k;", "", "<init>", "()V", "Ljava/io/File;", "resourceRoot", "", "relativePath", "b", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastFluidCloudLottieResPathResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastFluidCloudLottieResPathResolver.kt\ncom/heytap/sports/cast/fluidcloudlottie/SportCastFluidCloudLottieResPathResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1#2:29\n*E\n"})
/* loaded from: classes7.dex */
public final class y0k {

    @NotNull
    public static final y0k a = new y0k();

    public final boolean a(@NotNull File resourceRoot) {
        Intrinsics.checkNotNullParameter(resourceRoot, "resourceRoot");
        for (SportCastFluidCloudLottieStyle sportCastFluidCloudLottieStyle : SportCastFluidCloudLottieStyle.getEntries()) {
            if (new File(resourceRoot, sportCastFluidCloudLottieStyle.getDirName()).isDirectory() || new File(new File(resourceRoot, "sport_cast_fc_lottie"), sportCastFluidCloudLottieStyle.getDirName()).isDirectory()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final File b(@NotNull File resourceRoot, @NotNull String relativePath) {
        Intrinsics.checkNotNullParameter(resourceRoot, "resourceRoot");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        File file = new File(resourceRoot, relativePath);
        if (file.exists()) {
            return file;
        }
        File file2 = new File(new File(resourceRoot, "sport_cast_fc_lottie"), relativePath);
        if (file2.exists()) {
            return file2;
        }
        return null;
    }
}
