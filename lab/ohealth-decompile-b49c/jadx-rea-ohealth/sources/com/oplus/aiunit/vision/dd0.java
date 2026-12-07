package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/airbnb/lottie/LottieAnimationView;)V", "walletmain_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class dd0 {
    public static final void a(@Nullable LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView == null) {
            return;
        }
        String strB = dso.b();
        ze0.b(lottieAnimationView, Intrinsics.areEqual(strB, "watchBlackRound") ? "nfc_entrance_identify_scan_round_black.json" : Intrinsics.areEqual(strB, "watchBlackSquare") ? "nfc_entrance_identify_remote_scan_s_black.json" : "nfc_entrance_identify_scan_round.json", "images", -1, -1, true);
    }
}
