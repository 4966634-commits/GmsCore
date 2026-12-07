package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/eth;", "", "<init>", "()V", "", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DataType;", "b", "Ljava/util/List;", "()Ljava/util/List;", "realtimeDataTypes", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "fullDataTypes", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class eth {

    @NotNull
    public static final eth a = new eth();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<ScreenMirrorSportProto.DataType> realtimeDataTypes;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<ScreenMirrorSportProto.DataType> fullDataTypes;
    public static final int d;

    static {
        List<ScreenMirrorSportProto.DataType> listListOf = CollectionsKt.listOf((Object[]) new ScreenMirrorSportProto.DataType[]{ScreenMirrorSportProto.DataType.DETAIL_SEQUENCE, ScreenMirrorSportProto.DataType.DETAIL_TIMESTAMP, ScreenMirrorSportProto.DataType.DETAIL_HEARTRATE, ScreenMirrorSportProto.DataType.DETAIL_SPORT_STATUS, ScreenMirrorSportProto.DataType.DETAIL_DISTANCE, ScreenMirrorSportProto.DataType.DETAIL_PACE, ScreenMirrorSportProto.DataType.DETAIL_STEPS, ScreenMirrorSportProto.DataType.DETAIL_CAL, ScreenMirrorSportProto.DataType.DETAIL_DYNAMIC_CAL, ScreenMirrorSportProto.DataType.DETAIL_FAT_BURNED, ScreenMirrorSportProto.DataType.DETAIL_SUGAR_BURNED, ScreenMirrorSportProto.DataType.DETAIL_SPEED, ScreenMirrorSportProto.DataType.DETAIL_ELLIPTICAL_FREQ, ScreenMirrorSportProto.DataType.DETAIL_CUMULATIVE_ASCENT, ScreenMirrorSportProto.DataType.DETAIL_FLOORS, ScreenMirrorSportProto.DataType.DETAIL_TRIPS_COUNT, ScreenMirrorSportProto.DataType.DETAIL_SPORTS_DURATION, ScreenMirrorSportProto.DataType.DETAIL_CUR_HR_SECTION, ScreenMirrorSportProto.DataType.DETAIL_CUR_FAT_BURN_HR_SECTION, ScreenMirrorSportProto.DataType.GPS_TIMESTAMP, ScreenMirrorSportProto.DataType.GPS_STATUS, ScreenMirrorSportProto.DataType.GPS_LATITUDE, ScreenMirrorSportProto.DataType.GPS_LONGTITUDE, ScreenMirrorSportProto.DataType.GPS_NUM_OF_STAR, ScreenMirrorSportProto.DataType.GPS_DRAW_STATUS});
        realtimeDataTypes = listListOf;
        fullDataTypes = listListOf;
        d = 8;
    }

    @NotNull
    public final List<ScreenMirrorSportProto.DataType> a() {
        return fullDataTypes;
    }

    @NotNull
    public final List<ScreenMirrorSportProto.DataType> b() {
        return realtimeDataTypes;
    }
}
