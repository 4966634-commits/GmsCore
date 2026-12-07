package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.PlayerPresentationShape;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/cwe;", "", "<init>", "()V", "Lcom/heytap/health/video/model/PlayerPresentationShape;", "shape", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/video/model/PlayerPresentationShape;)I", "", "b", "(Lcom/heytap/health/video/model/PlayerPresentationShape;)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class cwe {

    @NotNull
    public static final cwe a = new cwe();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlayerPresentationShape.values().length];
            try {
                iArr[PlayerPresentationShape.RECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerPresentationShape.CIRCLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerPresentationShape.CORNER_PATH_RECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int a(@NotNull PlayerPresentationShape shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        int i = a.$EnumSwitchMapping$0[shape.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean b(@NotNull PlayerPresentationShape shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        return shape != PlayerPresentationShape.RECT;
    }
}
