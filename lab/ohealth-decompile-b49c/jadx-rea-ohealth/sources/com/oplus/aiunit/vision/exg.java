package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.track.data.TraceStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0013\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0002\u0010\u0004\u001a\u0004\b\u0005\u0010\u0003\"\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"", "Lcom/heytap/sports/track/data/TraceStyle;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "Ljava/util/List;", "getTrackStyles", "setTrackStyles", "(Ljava/util/List;)V", "trackStyles", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class exg {

    @NotNull
    public static List<TraceStyle> a = CollectionsKt.listOf((Object[]) new TraceStyle[]{new TraceStyle(0, null, null, null, null, 0.0f, 0.0f, null, 255, null), new TraceStyle(1, "#FFC30E", "track_guagua_marker", "track_guagua_marker", "track_guagua_cover", 0.5f, 0.5f, "sports_track_style_guaguaya"), new TraceStyle(2, "#FF6738", "track_jqcc_start_marker", "track_jqcc_end_marker", "track_jqcc_cover", 0.2f, 0.9f, "sports_track_style_jqcc"), new TraceStyle(3, "#86D81E", "track_go_start_marker", "track_go_end_marker", "track_go_cover", 0.5f, 0.5f, "sports_track_style_go")});

    @NotNull
    public static final List<TraceStyle> a() {
        return TextUtils.isEmpty(com.heytap.sports.track.e.a().getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.AVATAR java.lang.String()) ? a : a;
    }
}
