package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.SportSessionSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/wok;", "snapshot", "", "persistedSportType", "Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", "persistedSource", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/wok;ILcom/heytap/sports/cast/watch/protocol/SportSessionSource;)Lcom/oplus/aiunit/vision/wok;", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class y1k {
    @NotNull
    public static final SportSessionStartSnapshot a(@NotNull SportSessionStartSnapshot snapshot, int i, @NotNull SportSessionSource sportSessionSource) {
        SportSessionSource persistedSource = sportSessionSource;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(persistedSource, "persistedSource");
        int sportType = snapshot.getSportType() > 0 ? snapshot.getSportType() : i;
        SportSessionSource sessionSource = snapshot.getSessionSource();
        SportSessionSource sportSessionSource2 = SportSessionSource.UNKNOWN;
        if (sessionSource != sportSessionSource2) {
            persistedSource = snapshot.getSessionSource();
        } else if (persistedSource == sportSessionSource2) {
            persistedSource = SportSessionSource.WATCH;
        }
        SportSessionSource sportSessionSource3 = persistedSource;
        return (sportType == snapshot.getSportType() && sportSessionSource3 == snapshot.getSessionSource()) ? snapshot : snapshot.a((8181 & 1) != 0 ? snapshot.sessionId : 0L, (8181 & 2) != 0 ? snapshot.sportType : sportType, (8181 & 4) != 0 ? snapshot.sessionOwner : null, (8181 & 8) != 0 ? snapshot.sessionSource : sportSessionSource3, (8181 & 16) != 0 ? snapshot.messageTimestampMs : 0L, (8181 & 32) != 0 ? snapshot.goal : null, (8181 & 64) != 0 ? snapshot.heartRateZones : null, (8181 & 128) != 0 ? snapshot.fatBurnZones : null, (8181 & 256) != 0 ? snapshot.isFatBurnMode : false, (8181 & 512) != 0 ? snapshot.featureConfig : null, (8181 & 1024) != 0 ? snapshot.fatMax : 0, (8181 & 2048) != 0 ? snapshot.operateSource : null, (8181 & 4096) != 0 ? snapshot.sportName : null);
    }
}
