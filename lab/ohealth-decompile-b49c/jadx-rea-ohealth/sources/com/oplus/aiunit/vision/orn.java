package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/orn;", "", "<init>", "()V", "", "sportMode", "", "hasGpsCapability", "b", "(IZ)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Z", "", "Ljava/util/Set;", "GPS_SPORT_MODES", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class orn {

    @NotNull
    public static final orn a = new orn();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<Integer> GPS_SPORT_MODES = SetsKt.setOf((Object[]) new Integer[]{2, 1, 3, 13, 15, 17, 40, 41, 44, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.PLAYGROUND_RUN_VALUE), 22, 36, 37, 506, 905, 705});
    public static final int c = 8;

    public final boolean a(int sportMode) {
        return GPS_SPORT_MODES.contains(Integer.valueOf(sportMode));
    }

    public final boolean b(int sportMode, boolean hasGpsCapability) {
        return hasGpsCapability && a(sportMode);
    }
}
