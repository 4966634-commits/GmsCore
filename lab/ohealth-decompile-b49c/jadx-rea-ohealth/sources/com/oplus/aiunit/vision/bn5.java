package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.depth.DepthPreviewStage;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u001a7\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a9\u0010\r\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a7\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/video/depth/DepthPreviewStage;", "", "userMaskEffectEnabled", "", "bgMaskTextureId", "fgMaskTextureId", "Lkotlin/Pair;", "c", "(Lcom/heytap/health/video/depth/DepthPreviewStage;ZII)Lkotlin/Pair;", "slotMaskModeOn", "cutoutEnabled", "depthEffectEnabled", "staticBgPortraitVideoHybrid", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZIZZZ)Z", "fgTextureId", "g", "(ZZZI)Z", "e", "(ZZZ)Z", "d", "(ZZZII)Z", "f", "(ZZ)Z", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class bn5 {
    public static final boolean a(boolean z, int i, boolean z2, boolean z3, boolean z4) {
        if (z4 || !z || i == 0 || z3) {
            return false;
        }
        return !z2 || z3;
    }

    public static /* synthetic */ boolean b(boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z4 = false;
        }
        return a(z, i, z2, z3, z4);
    }

    @NotNull
    public static final Pair<Boolean, Boolean> c(@NotNull DepthPreviewStage depthPreviewStage, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(depthPreviewStage, "<this>");
        if (!z) {
            Boolean bool = Boolean.FALSE;
            return TuplesKt.to(bool, bool);
        }
        boolean z2 = false;
        boolean z3 = i != 0;
        boolean z4 = i2 != 0;
        Boolean boolValueOf = Boolean.valueOf(z3);
        if (z3 && z4) {
            z2 = true;
        }
        return TuplesKt.to(boolValueOf, Boolean.valueOf(z2));
    }

    public static final boolean d(boolean z, boolean z2, boolean z3, int i, int i2) {
        return e(z, z2, z3) ? i != 0 : z3 && i2 != 0;
    }

    public static final boolean e(boolean z, boolean z2, boolean z3) {
        return !z && z2 && z3;
    }

    public static final boolean f(boolean z, boolean z2) {
        return false;
    }

    public static final boolean g(boolean z, boolean z2, boolean z3, int i) {
        if (z) {
            return true;
        }
        return z2 && z3 && i != 0;
    }
}
