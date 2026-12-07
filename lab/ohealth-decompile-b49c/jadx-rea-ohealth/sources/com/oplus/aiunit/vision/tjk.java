package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.realtime.SportCastVisualTheme;
import com.heytap.sports.cast.realtime.SportRealtimeLayoutProfile;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "smallestScreenWidthDp", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Z", "screenWidthDp", "screenHeightDp", "Lcom/heytap/sports/cast/realtime/SportRealtimeLayoutProfile;", "c", "(III)Lcom/heytap/sports/cast/realtime/SportRealtimeLayoutProfile;", "Lcom/heytap/sports/cast/realtime/SportCastVisualTheme;", "theme", "systemIsDark", "b", "(Lcom/heytap/sports/cast/realtime/SportCastVisualTheme;Z)Z", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class tjk {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportCastVisualTheme.values().length];
            try {
                iArr[SportCastVisualTheme.SYSTEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportCastVisualTheme.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportCastVisualTheme.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean a(int i) {
        return i >= 600;
    }

    public static final boolean b(@NotNull SportCastVisualTheme theme, boolean z) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        int i = a.$EnumSwitchMapping$0[theme.ordinal()];
        if (i == 1) {
            return z;
        }
        if (i == 2) {
            return false;
        }
        if (i == 3) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final SportRealtimeLayoutProfile c(int i, int i2, int i3) {
        return (i < 600 || i2 <= i3) ? i >= 600 ? SportRealtimeLayoutProfile.TABLET_PORTRAIT : SportRealtimeLayoutProfile.PHONE : SportRealtimeLayoutProfile.TABLET;
    }
}
