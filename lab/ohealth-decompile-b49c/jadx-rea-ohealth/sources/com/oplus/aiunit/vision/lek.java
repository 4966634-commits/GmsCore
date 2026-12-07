package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/lek;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "data", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o3p;)I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportLiveAlertFatBurnTrack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportLiveAlertFatBurnTrack.kt\ncom/heytap/sports/cast/notification/SportLiveAlertFatBurnTrack\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
/* loaded from: classes7.dex */
public final class lek {

    @NotNull
    public static final lek a = new lek();

    public final int a(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int iM = HeartRateZoneHelper.a.m(data);
        return iM != 1 ? iM != 2 ? com.heytap.sports.sportcast.R$string.sport_cast_fatburn_livealert_above : com.heytap.sports.sportcast.R$string.sport_cast_fatburn_livealert_optimal : com.heytap.sports.sportcast.R$string.sport_cast_fatburn_livealert_below;
    }
}
