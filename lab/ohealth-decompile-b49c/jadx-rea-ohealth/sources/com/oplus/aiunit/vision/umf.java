package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.realtimeui.RealtimeLayout;
import com.heytap.sports.realtimeui.RealtimeLayoutProfile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;)Z", "b", "Lcom/heytap/sports/realtimeui/RealtimeLayout;", TtmlNode.TAG_LAYOUT, "d", "(Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;Lcom/heytap/sports/realtimeui/RealtimeLayout;)Z", "c", "sport_realtime_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class umf {
    public static final boolean a(@NotNull RealtimeLayoutProfile realtimeLayoutProfile) {
        Intrinsics.checkNotNullParameter(realtimeLayoutProfile, "<this>");
        return realtimeLayoutProfile == RealtimeLayoutProfile.TABLET;
    }

    public static final boolean b(@NotNull RealtimeLayoutProfile realtimeLayoutProfile) {
        Intrinsics.checkNotNullParameter(realtimeLayoutProfile, "<this>");
        return realtimeLayoutProfile == RealtimeLayoutProfile.TABLET || realtimeLayoutProfile == RealtimeLayoutProfile.TABLET_PORTRAIT;
    }

    public static final boolean c(@NotNull RealtimeLayoutProfile realtimeLayoutProfile, @NotNull RealtimeLayout layout) {
        Intrinsics.checkNotNullParameter(realtimeLayoutProfile, "<this>");
        Intrinsics.checkNotNullParameter(layout, "layout");
        return b(realtimeLayoutProfile);
    }

    public static final boolean d(@NotNull RealtimeLayoutProfile realtimeLayoutProfile, @NotNull RealtimeLayout layout) {
        Intrinsics.checkNotNullParameter(realtimeLayoutProfile, "<this>");
        Intrinsics.checkNotNullParameter(layout, "layout");
        return realtimeLayoutProfile == RealtimeLayoutProfile.TABLET_PORTRAIT && layout == RealtimeLayout.MAP;
    }
}
