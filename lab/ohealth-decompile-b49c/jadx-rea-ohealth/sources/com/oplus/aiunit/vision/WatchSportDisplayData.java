package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sports.cast.data.SportGoalDisplayType;
import com.heytap.sports.cast.data.SportRealtimeMetric;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\bL\b\u0087\b\u0018\u00002\u00020\u0001Bç\u0003\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001a\u0012\b\b\u0002\u0010 \u001a\u00020\u001a\u0012\b\b\u0002\u0010!\u001a\u00020\u001a\u0012\b\b\u0002\u0010\"\u001a\u00020\u001a\u0012\b\b\u0002\u0010#\u001a\u00020\u001a\u0012\b\b\u0002\u0010$\u001a\u00020\u001a\u0012\b\b\u0002\u0010%\u001a\u00020\u001a\u0012\b\b\u0002\u0010&\u001a\u00020\u001a\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010(\u001a\u00020\u001a\u0012\b\b\u0002\u0010)\u001a\u00020\u001a\u0012\b\b\u0002\u0010*\u001a\u00020\u001a\u0012\b\b\u0002\u0010+\u001a\u00020\u0005\u0012\b\b\u0002\u0010,\u001a\u00020\u0005\u0012\b\b\u0002\u0010-\u001a\u00020\u0005\u0012\b\b\u0002\u0010.\u001a\u00020\u0005\u0012\b\b\u0002\u00100\u001a\u00020/\u0012\b\b\u0002\u00101\u001a\u00020\u0005\u0012\b\b\u0002\u00102\u001a\u00020\u0005\u0012\b\b\u0002\u00103\u001a\u00020\u0005\u0012\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020504¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0000¢\u0006\u0004\b9\u0010:Jð\u0003\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u001a2\b\b\u0002\u0010 \u001a\u00020\u001a2\b\b\u0002\u0010!\u001a\u00020\u001a2\b\b\u0002\u0010\"\u001a\u00020\u001a2\b\b\u0002\u0010#\u001a\u00020\u001a2\b\b\u0002\u0010$\u001a\u00020\u001a2\b\b\u0002\u0010%\u001a\u00020\u001a2\b\b\u0002\u0010&\u001a\u00020\u001a2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010(\u001a\u00020\u001a2\b\b\u0002\u0010)\u001a\u00020\u001a2\b\b\u0002\u0010*\u001a\u00020\u001a2\b\b\u0002\u0010+\u001a\u00020\u00052\b\b\u0002\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020\u00052\b\b\u0002\u0010.\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u00052\b\b\u0002\u00103\u001a\u00020\u00052\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020504HÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b?\u0010@J\u001a\u0010B\u001a\u00020\u001a2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bB\u0010CR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010D\u001a\u0004\bE\u0010>R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010D\u001a\u0004\bG\u0010>R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010@R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010D\u001a\u0004\bL\u0010>R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bM\u0010I\u001a\u0004\bN\u0010@R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bO\u0010I\u001a\u0004\bP\u0010@R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bQ\u0010I\u001a\u0004\bR\u0010@R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bS\u0010I\u001a\u0004\bT\u0010@R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bG\u0010I\u001a\u0004\bU\u0010@R\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bJ\u0010I\u001a\u0004\bV\u0010@R\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bE\u0010I\u001a\u0004\bW\u0010@R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bX\u0010D\u001a\u0004\bY\u0010>R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bZ\u0010D\u001a\u0004\b[\u0010>R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010D\u001a\u0004\bK\u0010>R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b]\u0010D\u001a\u0004\b]\u0010>R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b^\u0010D\u001a\u0004\bM\u0010>R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b_\u0010D\u001a\u0004\b`\u0010>R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\ba\u0010D\u001a\u0004\bH\u0010>R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bb\u0010D\u001a\u0004\bc\u0010>R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bd\u0010D\u001a\u0004\be\u0010>R\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bf\u0010I\u001a\u0004\bg\u0010@R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bh\u0010D\u001a\u0004\bQ\u0010>R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bL\u0010i\u001a\u0004\bj\u0010kR\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bN\u0010D\u001a\u0004\bO\u0010>R\u0017\u0010\u001d\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bV\u0010I\u001a\u0004\b_\u0010@R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bT\u0010i\u001a\u0004\bl\u0010kR\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bW\u0010i\u001a\u0004\bI\u0010kR\u0017\u0010 \u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bU\u0010i\u001a\u0004\bm\u0010kR\u0017\u0010!\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bP\u0010i\u001a\u0004\bn\u0010kR\u0017\u0010\"\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bR\u0010i\u001a\u0004\bo\u0010kR\u0017\u0010#\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bp\u0010i\u001a\u0004\bq\u0010kR\u0017\u0010$\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bY\u0010i\u001a\u0004\br\u0010kR\u0017\u0010%\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bo\u0010i\u001a\u0004\bs\u0010kR\u0017\u0010&\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bn\u0010i\u001a\u0004\bt\u0010kR\u0019\u0010'\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bI\u0010u\u001a\u0004\bf\u0010vR\u0017\u0010(\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bm\u0010i\u001a\u0004\bw\u0010kR\u0017\u0010)\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b[\u0010i\u001a\u0004\bx\u0010kR\u0017\u0010*\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bg\u0010i\u001a\u0004\by\u0010kR\u0017\u0010+\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b`\u0010I\u001a\u0004\bZ\u0010@R\u0017\u0010,\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bc\u0010I\u001a\u0004\bX\u0010@R\u0017\u0010-\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\by\u0010I\u001a\u0004\b\\\u0010@R\u0017\u0010.\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bx\u0010I\u001a\u0004\b^\u0010@R\u0017\u00100\u001a\u00020/8\u0006¢\u0006\f\n\u0004\bj\u0010z\u001a\u0004\bb\u0010{R\u0017\u00101\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bw\u0010I\u001a\u0004\bd\u0010@R\u0017\u00102\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b9\u0010I\u001a\u0004\ba\u0010@R\u0017\u00103\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b|\u0010I\u001a\u0004\bp\u0010@R\u001d\u00106\u001a\b\u0012\u0004\u0012\u000205048\u0006¢\u0006\f\n\u0004\b}\u0010~\u001a\u0004\bS\u0010\u007fR\u0012\u0010\u0080\u0001\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\bh\u0010k¨\u0006\u0081\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/o3p;", "", "", "duration", "distance", "", "distanceM", RecordCombinedLineChart.KEY_HEART_RATE, "heartRateZone", "hrWarmupLower", "hrWarmupUpper", "hrFatUpper", "hrStaminaUpper", "hrAnaerobicUpper", "hrLimitUpper", RecordCombinedLineChart.KEY_PACE, RecordCombinedLineChart.KEY_SPEED, "calories", "fatGrams", "carbohydrateGrams", DBTableConstants.DBSportDetailTable.STEPS, "cadence", "trips", "sportType", "sportMode", "deviceSportName", "", "isPaused", "cumulativeAscent", "floorCount", "showCumulativeAscent", "showPace", "showSpeed", "showFatGrams", "showCarbohydrateGrams", "showSteps", "showCadence", "showFloors", "showTrips", "gpsSatelliteCount", "isWatchConnected", "isFatBurnMode", "isCourseFatBurn", "fatBurnSegment", "fatBurnLower", "fatBurnUpper", "fatMax", "Lcom/heytap/sports/cast/data/SportGoalDisplayType;", "goalType", "goalValue", "goalProgress", "hrZonesVersion", "", "Lcom/heytap/sports/cast/data/SportRealtimeMetric;", "deviceUnsupportedMetrics", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;IZZZZZZZZZLjava/lang/Integer;ZZZIIIILcom/heytap/sports/cast/data/SportGoalDisplayType;IIILjava/util/Set;)V", "S", "()Lcom/oplus/aiunit/vision/o3p;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;IZZZZZZZZZLjava/lang/Integer;ZZZIIIILcom/heytap/sports/cast/data/SportGoalDisplayType;IIILjava/util/Set;)Lcom/oplus/aiunit/vision/o3p;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "k", "b", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", "I", "j", "d", "w", "e", "x", "f", "C", "g", "D", CmcdData.STREAMING_FORMAT_HLS, "z", "B", "y", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, CmcdData.STREAM_TYPE_LIVE, UserInfo.SEX_FEMALE, CmcdData.OBJECT_TYPE_MANIFEST, "K", "n", "o", TtmlNode.TAG_P, "q", "M", "r", CmcdData.STREAMING_FORMAT_SS, "N", "t", "getSportType", "u", "L", "v", "Z", "Q", "()Z", "getShowCumulativeAscent", "J", "H", "G", ExifInterface.LONGITUDE_EAST, "getShowSteps", "getShowCadence", "getShowFloors", "getShowTrips", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "R", "P", UserInfo.SEX_OTHER, "Lcom/heytap/sports/cast/data/SportGoalDisplayType;", "()Lcom/heytap/sports/cast/data/SportGoalDisplayType;", ExifInterface.GPS_DIRECTION_TRUE, "U", "Ljava/util/Set;", "()Ljava/util/Set;", "hasGoal", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchSportDisplayData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchSportDisplayData.kt\ncom/heytap/sports/cast/data/WatchSportDisplayData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.o3p, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class WatchSportDisplayData {

    /* renamed from: A, reason: from kotlin metadata and from toString */
    public final boolean showPace;

    /* renamed from: B, reason: from kotlin metadata and from toString */
    public final boolean showSpeed;

    /* renamed from: C, reason: from kotlin metadata and from toString */
    public final boolean showFatGrams;

    /* renamed from: D, reason: from kotlin metadata and from toString */
    public final boolean showCarbohydrateGrams;

    /* renamed from: E, reason: from kotlin metadata and from toString */
    public final boolean showSteps;

    /* renamed from: F, reason: from kotlin metadata and from toString */
    public final boolean showCadence;

    /* renamed from: G, reason: from kotlin metadata and from toString */
    public final boolean showFloors;

    /* renamed from: H, reason: from kotlin metadata and from toString */
    public final boolean showTrips;

    /* renamed from: I, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer gpsSatelliteCount;

    /* renamed from: J, reason: from kotlin metadata and from toString */
    public final boolean isWatchConnected;

    /* renamed from: K, reason: from kotlin metadata and from toString */
    public final boolean isFatBurnMode;

    /* renamed from: L, reason: from kotlin metadata and from toString */
    public final boolean isCourseFatBurn;

    /* renamed from: M, reason: from kotlin metadata and from toString */
    public final int fatBurnSegment;

    /* renamed from: N, reason: from kotlin metadata and from toString */
    public final int fatBurnLower;

    /* renamed from: O, reason: from kotlin metadata and from toString */
    public final int fatBurnUpper;

    /* renamed from: P, reason: from kotlin metadata and from toString */
    public final int fatMax;

    /* renamed from: Q, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportGoalDisplayType goalType;

    /* renamed from: R, reason: from kotlin metadata and from toString */
    public final int goalValue;

    /* renamed from: S, reason: from kotlin metadata and from toString */
    public final int goalProgress;

    /* renamed from: T, reason: from kotlin metadata and from toString */
    public final int hrZonesVersion;

    /* renamed from: U, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<SportRealtimeMetric> deviceUnsupportedMetrics;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String duration;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String distance;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int distanceM;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heartRate;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int heartRateZone;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int hrWarmupLower;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int hrWarmupUpper;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int hrFatUpper;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int hrStaminaUpper;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int hrAnaerobicUpper;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int hrLimitUpper;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pace;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String speed;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String calories;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fatGrams;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final String carbohydrateGrams;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final String steps;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final String cadence;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final String trips;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sportType;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final int sportMode;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    @Nullable
    public final String deviceSportName;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final boolean isPaused;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    @NotNull
    public final String cumulativeAscent;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    public final int floorCount;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    public final boolean showCumulativeAscent;

    public WatchSportDisplayData() {
        this(null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -1, 32767, null);
    }

    public static /* synthetic */ WatchSportDisplayData b(WatchSportDisplayData watchSportDisplayData, String str, String str2, int i, String str3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i9, String str13, boolean z, String str14, int i10, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, Integer num, boolean z11, boolean z12, boolean z13, int i11, int i12, int i13, int i14, SportGoalDisplayType sportGoalDisplayType, int i15, int i16, int i17, Set set, int i18, int i19, Object obj) {
        return watchSportDisplayData.a((i18 & 1) != 0 ? watchSportDisplayData.duration : str, (i18 & 2) != 0 ? watchSportDisplayData.distance : str2, (i18 & 4) != 0 ? watchSportDisplayData.distanceM : i, (i18 & 8) != 0 ? watchSportDisplayData.heartRate : str3, (i18 & 16) != 0 ? watchSportDisplayData.heartRateZone : i2, (i18 & 32) != 0 ? watchSportDisplayData.hrWarmupLower : i3, (i18 & 64) != 0 ? watchSportDisplayData.hrWarmupUpper : i4, (i18 & 128) != 0 ? watchSportDisplayData.hrFatUpper : i5, (i18 & 256) != 0 ? watchSportDisplayData.hrStaminaUpper : i6, (i18 & 512) != 0 ? watchSportDisplayData.hrAnaerobicUpper : i7, (i18 & 1024) != 0 ? watchSportDisplayData.hrLimitUpper : i8, (i18 & 2048) != 0 ? watchSportDisplayData.pace : str4, (i18 & 4096) != 0 ? watchSportDisplayData.speed : str5, (i18 & 8192) != 0 ? watchSportDisplayData.calories : str6, (i18 & 16384) != 0 ? watchSportDisplayData.fatGrams : str7, (i18 & 32768) != 0 ? watchSportDisplayData.carbohydrateGrams : str8, (i18 & 65536) != 0 ? watchSportDisplayData.steps : str9, (i18 & 131072) != 0 ? watchSportDisplayData.cadence : str10, (i18 & 262144) != 0 ? watchSportDisplayData.trips : str11, (i18 & 524288) != 0 ? watchSportDisplayData.sportType : str12, (i18 & 1048576) != 0 ? watchSportDisplayData.sportMode : i9, (i18 & 2097152) != 0 ? watchSportDisplayData.deviceSportName : str13, (i18 & 4194304) != 0 ? watchSportDisplayData.isPaused : z, (i18 & 8388608) != 0 ? watchSportDisplayData.cumulativeAscent : str14, (i18 & 16777216) != 0 ? watchSportDisplayData.floorCount : i10, (i18 & 33554432) != 0 ? watchSportDisplayData.showCumulativeAscent : z2, (i18 & 67108864) != 0 ? watchSportDisplayData.showPace : z3, (i18 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? watchSportDisplayData.showSpeed : z4, (i18 & 268435456) != 0 ? watchSportDisplayData.showFatGrams : z5, (i18 & 536870912) != 0 ? watchSportDisplayData.showCarbohydrateGrams : z6, (i18 & 1073741824) != 0 ? watchSportDisplayData.showSteps : z7, (i18 & Integer.MIN_VALUE) != 0 ? watchSportDisplayData.showCadence : z8, (i19 & 1) != 0 ? watchSportDisplayData.showFloors : z9, (i19 & 2) != 0 ? watchSportDisplayData.showTrips : z10, (i19 & 4) != 0 ? watchSportDisplayData.gpsSatelliteCount : num, (i19 & 8) != 0 ? watchSportDisplayData.isWatchConnected : z11, (i19 & 16) != 0 ? watchSportDisplayData.isFatBurnMode : z12, (i19 & 32) != 0 ? watchSportDisplayData.isCourseFatBurn : z13, (i19 & 64) != 0 ? watchSportDisplayData.fatBurnSegment : i11, (i19 & 128) != 0 ? watchSportDisplayData.fatBurnLower : i12, (i19 & 256) != 0 ? watchSportDisplayData.fatBurnUpper : i13, (i19 & 512) != 0 ? watchSportDisplayData.fatMax : i14, (i19 & 1024) != 0 ? watchSportDisplayData.goalType : sportGoalDisplayType, (i19 & 2048) != 0 ? watchSportDisplayData.goalValue : i15, (i19 & 4096) != 0 ? watchSportDisplayData.goalProgress : i16, (i19 & 8192) != 0 ? watchSportDisplayData.hrZonesVersion : i17, (i19 & 16384) != 0 ? watchSportDisplayData.deviceUnsupportedMetrics : set);
    }

    /* renamed from: A, reason: from getter */
    public final int getHrLimitUpper() {
        return this.hrLimitUpper;
    }

    /* renamed from: B, reason: from getter */
    public final int getHrStaminaUpper() {
        return this.hrStaminaUpper;
    }

    /* renamed from: C, reason: from getter */
    public final int getHrWarmupLower() {
        return this.hrWarmupLower;
    }

    /* renamed from: D, reason: from getter */
    public final int getHrWarmupUpper() {
        return this.hrWarmupUpper;
    }

    /* renamed from: E, reason: from getter */
    public final int getHrZonesVersion() {
        return this.hrZonesVersion;
    }

    @NotNull
    /* renamed from: F, reason: from getter */
    public final String getPace() {
        return this.pace;
    }

    /* renamed from: G, reason: from getter */
    public final boolean getShowCarbohydrateGrams() {
        return this.showCarbohydrateGrams;
    }

    /* renamed from: H, reason: from getter */
    public final boolean getShowFatGrams() {
        return this.showFatGrams;
    }

    /* renamed from: I, reason: from getter */
    public final boolean getShowPace() {
        return this.showPace;
    }

    /* renamed from: J, reason: from getter */
    public final boolean getShowSpeed() {
        return this.showSpeed;
    }

    @NotNull
    /* renamed from: K, reason: from getter */
    public final String getSpeed() {
        return this.speed;
    }

    /* renamed from: L, reason: from getter */
    public final int getSportMode() {
        return this.sportMode;
    }

    @NotNull
    /* renamed from: M, reason: from getter */
    public final String getSteps() {
        return this.steps;
    }

    @NotNull
    /* renamed from: N, reason: from getter */
    public final String getTrips() {
        return this.trips;
    }

    /* renamed from: O, reason: from getter */
    public final boolean getIsCourseFatBurn() {
        return this.isCourseFatBurn;
    }

    /* renamed from: P, reason: from getter */
    public final boolean getIsFatBurnMode() {
        return this.isFatBurnMode;
    }

    /* renamed from: Q, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    /* renamed from: R, reason: from getter */
    public final boolean getIsWatchConnected() {
        return this.isWatchConnected;
    }

    @NotNull
    public final WatchSportDisplayData S() {
        return b(this, "--:--", "---", 0, "--", 0, 0, 0, 0, 0, 0, 0, "--'--\"", "---", "---", "---", "---", "---", "--", "---", null, 0, null, false, "---", 0, false, false, false, false, false, false, false, false, false, null, false, false, false, -1, 0, 0, 0, null, 0, 0, 0, null, -8910876, 32691, null);
    }

    @NotNull
    public final WatchSportDisplayData a(@NotNull String duration, @NotNull String distance, int distanceM, @NotNull String heartRate, int heartRateZone, int hrWarmupLower, int hrWarmupUpper, int hrFatUpper, int hrStaminaUpper, int hrAnaerobicUpper, int hrLimitUpper, @NotNull String pace, @NotNull String speed, @NotNull String calories, @NotNull String fatGrams, @NotNull String carbohydrateGrams, @NotNull String steps, @NotNull String cadence, @NotNull String trips, @NotNull String sportType, int sportMode, @Nullable String deviceSportName, boolean isPaused, @NotNull String cumulativeAscent, int floorCount, boolean showCumulativeAscent, boolean showPace, boolean showSpeed, boolean showFatGrams, boolean showCarbohydrateGrams, boolean showSteps, boolean showCadence, boolean showFloors, boolean showTrips, @Nullable Integer gpsSatelliteCount, boolean isWatchConnected, boolean isFatBurnMode, boolean isCourseFatBurn, int fatBurnSegment, int fatBurnLower, int fatBurnUpper, int fatMax, @NotNull SportGoalDisplayType goalType, int goalValue, int goalProgress, int hrZonesVersion, @NotNull Set<? extends SportRealtimeMetric> deviceUnsupportedMetrics) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(heartRate, "heartRate");
        Intrinsics.checkNotNullParameter(pace, "pace");
        Intrinsics.checkNotNullParameter(speed, "speed");
        Intrinsics.checkNotNullParameter(calories, "calories");
        Intrinsics.checkNotNullParameter(fatGrams, "fatGrams");
        Intrinsics.checkNotNullParameter(carbohydrateGrams, "carbohydrateGrams");
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(cadence, "cadence");
        Intrinsics.checkNotNullParameter(trips, "trips");
        Intrinsics.checkNotNullParameter(sportType, "sportType");
        Intrinsics.checkNotNullParameter(cumulativeAscent, "cumulativeAscent");
        Intrinsics.checkNotNullParameter(goalType, "goalType");
        Intrinsics.checkNotNullParameter(deviceUnsupportedMetrics, "deviceUnsupportedMetrics");
        return new WatchSportDisplayData(duration, distance, distanceM, heartRate, heartRateZone, hrWarmupLower, hrWarmupUpper, hrFatUpper, hrStaminaUpper, hrAnaerobicUpper, hrLimitUpper, pace, speed, calories, fatGrams, carbohydrateGrams, steps, cadence, trips, sportType, sportMode, deviceSportName, isPaused, cumulativeAscent, floorCount, showCumulativeAscent, showPace, showSpeed, showFatGrams, showCarbohydrateGrams, showSteps, showCadence, showFloors, showTrips, gpsSatelliteCount, isWatchConnected, isFatBurnMode, isCourseFatBurn, fatBurnSegment, fatBurnLower, fatBurnUpper, fatMax, goalType, goalValue, goalProgress, hrZonesVersion, deviceUnsupportedMetrics);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getCadence() {
        return this.cadence;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getCalories() {
        return this.calories;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getCarbohydrateGrams() {
        return this.carbohydrateGrams;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchSportDisplayData)) {
            return false;
        }
        WatchSportDisplayData watchSportDisplayData = (WatchSportDisplayData) other;
        return Intrinsics.areEqual(this.duration, watchSportDisplayData.duration) && Intrinsics.areEqual(this.distance, watchSportDisplayData.distance) && this.distanceM == watchSportDisplayData.distanceM && Intrinsics.areEqual(this.heartRate, watchSportDisplayData.heartRate) && this.heartRateZone == watchSportDisplayData.heartRateZone && this.hrWarmupLower == watchSportDisplayData.hrWarmupLower && this.hrWarmupUpper == watchSportDisplayData.hrWarmupUpper && this.hrFatUpper == watchSportDisplayData.hrFatUpper && this.hrStaminaUpper == watchSportDisplayData.hrStaminaUpper && this.hrAnaerobicUpper == watchSportDisplayData.hrAnaerobicUpper && this.hrLimitUpper == watchSportDisplayData.hrLimitUpper && Intrinsics.areEqual(this.pace, watchSportDisplayData.pace) && Intrinsics.areEqual(this.speed, watchSportDisplayData.speed) && Intrinsics.areEqual(this.calories, watchSportDisplayData.calories) && Intrinsics.areEqual(this.fatGrams, watchSportDisplayData.fatGrams) && Intrinsics.areEqual(this.carbohydrateGrams, watchSportDisplayData.carbohydrateGrams) && Intrinsics.areEqual(this.steps, watchSportDisplayData.steps) && Intrinsics.areEqual(this.cadence, watchSportDisplayData.cadence) && Intrinsics.areEqual(this.trips, watchSportDisplayData.trips) && Intrinsics.areEqual(this.sportType, watchSportDisplayData.sportType) && this.sportMode == watchSportDisplayData.sportMode && Intrinsics.areEqual(this.deviceSportName, watchSportDisplayData.deviceSportName) && this.isPaused == watchSportDisplayData.isPaused && Intrinsics.areEqual(this.cumulativeAscent, watchSportDisplayData.cumulativeAscent) && this.floorCount == watchSportDisplayData.floorCount && this.showCumulativeAscent == watchSportDisplayData.showCumulativeAscent && this.showPace == watchSportDisplayData.showPace && this.showSpeed == watchSportDisplayData.showSpeed && this.showFatGrams == watchSportDisplayData.showFatGrams && this.showCarbohydrateGrams == watchSportDisplayData.showCarbohydrateGrams && this.showSteps == watchSportDisplayData.showSteps && this.showCadence == watchSportDisplayData.showCadence && this.showFloors == watchSportDisplayData.showFloors && this.showTrips == watchSportDisplayData.showTrips && Intrinsics.areEqual(this.gpsSatelliteCount, watchSportDisplayData.gpsSatelliteCount) && this.isWatchConnected == watchSportDisplayData.isWatchConnected && this.isFatBurnMode == watchSportDisplayData.isFatBurnMode && this.isCourseFatBurn == watchSportDisplayData.isCourseFatBurn && this.fatBurnSegment == watchSportDisplayData.fatBurnSegment && this.fatBurnLower == watchSportDisplayData.fatBurnLower && this.fatBurnUpper == watchSportDisplayData.fatBurnUpper && this.fatMax == watchSportDisplayData.fatMax && this.goalType == watchSportDisplayData.goalType && this.goalValue == watchSportDisplayData.goalValue && this.goalProgress == watchSportDisplayData.goalProgress && this.hrZonesVersion == watchSportDisplayData.hrZonesVersion && Intrinsics.areEqual(this.deviceUnsupportedMetrics, watchSportDisplayData.deviceUnsupportedMetrics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getCumulativeAscent() {
        return this.cumulativeAscent;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final String getDeviceSportName() {
        return this.deviceSportName;
    }

    @NotNull
    public final Set<SportRealtimeMetric> h() {
        return this.deviceUnsupportedMetrics;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((this.duration.hashCode() * 31) + this.distance.hashCode()) * 31) + Integer.hashCode(this.distanceM)) * 31) + this.heartRate.hashCode()) * 31) + Integer.hashCode(this.heartRateZone)) * 31) + Integer.hashCode(this.hrWarmupLower)) * 31) + Integer.hashCode(this.hrWarmupUpper)) * 31) + Integer.hashCode(this.hrFatUpper)) * 31) + Integer.hashCode(this.hrStaminaUpper)) * 31) + Integer.hashCode(this.hrAnaerobicUpper)) * 31) + Integer.hashCode(this.hrLimitUpper)) * 31) + this.pace.hashCode()) * 31) + this.speed.hashCode()) * 31) + this.calories.hashCode()) * 31) + this.fatGrams.hashCode()) * 31) + this.carbohydrateGrams.hashCode()) * 31) + this.steps.hashCode()) * 31) + this.cadence.hashCode()) * 31) + this.trips.hashCode()) * 31) + this.sportType.hashCode()) * 31) + Integer.hashCode(this.sportMode)) * 31;
        String str = this.deviceSportName;
        int iHashCode2 = (((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isPaused)) * 31) + this.cumulativeAscent.hashCode()) * 31) + Integer.hashCode(this.floorCount)) * 31) + Boolean.hashCode(this.showCumulativeAscent)) * 31) + Boolean.hashCode(this.showPace)) * 31) + Boolean.hashCode(this.showSpeed)) * 31) + Boolean.hashCode(this.showFatGrams)) * 31) + Boolean.hashCode(this.showCarbohydrateGrams)) * 31) + Boolean.hashCode(this.showSteps)) * 31) + Boolean.hashCode(this.showCadence)) * 31) + Boolean.hashCode(this.showFloors)) * 31) + Boolean.hashCode(this.showTrips)) * 31;
        Integer num = this.gpsSatelliteCount;
        return ((((((((((((((((((((((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.isWatchConnected)) * 31) + Boolean.hashCode(this.isFatBurnMode)) * 31) + Boolean.hashCode(this.isCourseFatBurn)) * 31) + Integer.hashCode(this.fatBurnSegment)) * 31) + Integer.hashCode(this.fatBurnLower)) * 31) + Integer.hashCode(this.fatBurnUpper)) * 31) + Integer.hashCode(this.fatMax)) * 31) + this.goalType.hashCode()) * 31) + Integer.hashCode(this.goalValue)) * 31) + Integer.hashCode(this.goalProgress)) * 31) + Integer.hashCode(this.hrZonesVersion)) * 31) + this.deviceUnsupportedMetrics.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getDistance() {
        return this.distance;
    }

    /* renamed from: j, reason: from getter */
    public final int getDistanceM() {
        return this.distanceM;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    /* renamed from: l, reason: from getter */
    public final int getFatBurnLower() {
        return this.fatBurnLower;
    }

    /* renamed from: m, reason: from getter */
    public final int getFatBurnSegment() {
        return this.fatBurnSegment;
    }

    /* renamed from: n, reason: from getter */
    public final int getFatBurnUpper() {
        return this.fatBurnUpper;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getFatGrams() {
        return this.fatGrams;
    }

    /* renamed from: p, reason: from getter */
    public final int getFatMax() {
        return this.fatMax;
    }

    /* renamed from: q, reason: from getter */
    public final int getFloorCount() {
        return this.floorCount;
    }

    /* renamed from: r, reason: from getter */
    public final int getGoalProgress() {
        return this.goalProgress;
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final SportGoalDisplayType getGoalType() {
        return this.goalType;
    }

    /* renamed from: t, reason: from getter */
    public final int getGoalValue() {
        return this.goalValue;
    }

    @NotNull
    public String toString() {
        return "WatchSportDisplayData(duration=" + this.duration + ", distance=" + this.distance + ", distanceM=" + this.distanceM + ", heartRate=" + this.heartRate + ", heartRateZone=" + this.heartRateZone + ", hrWarmupLower=" + this.hrWarmupLower + ", hrWarmupUpper=" + this.hrWarmupUpper + ", hrFatUpper=" + this.hrFatUpper + ", hrStaminaUpper=" + this.hrStaminaUpper + ", hrAnaerobicUpper=" + this.hrAnaerobicUpper + ", hrLimitUpper=" + this.hrLimitUpper + ", pace=" + this.pace + ", speed=" + this.speed + ", calories=" + this.calories + ", fatGrams=" + this.fatGrams + ", carbohydrateGrams=" + this.carbohydrateGrams + ", steps=" + this.steps + ", cadence=" + this.cadence + ", trips=" + this.trips + ", sportType=" + this.sportType + ", sportMode=" + this.sportMode + ", deviceSportName=" + this.deviceSportName + ", isPaused=" + this.isPaused + ", cumulativeAscent=" + this.cumulativeAscent + ", floorCount=" + this.floorCount + ", showCumulativeAscent=" + this.showCumulativeAscent + ", showPace=" + this.showPace + ", showSpeed=" + this.showSpeed + ", showFatGrams=" + this.showFatGrams + ", showCarbohydrateGrams=" + this.showCarbohydrateGrams + ", showSteps=" + this.showSteps + ", showCadence=" + this.showCadence + ", showFloors=" + this.showFloors + ", showTrips=" + this.showTrips + ", gpsSatelliteCount=" + this.gpsSatelliteCount + ", isWatchConnected=" + this.isWatchConnected + ", isFatBurnMode=" + this.isFatBurnMode + ", isCourseFatBurn=" + this.isCourseFatBurn + ", fatBurnSegment=" + this.fatBurnSegment + ", fatBurnLower=" + this.fatBurnLower + ", fatBurnUpper=" + this.fatBurnUpper + ", fatMax=" + this.fatMax + ", goalType=" + this.goalType + ", goalValue=" + this.goalValue + ", goalProgress=" + this.goalProgress + ", hrZonesVersion=" + this.hrZonesVersion + ", deviceUnsupportedMetrics=" + this.deviceUnsupportedMetrics + ")";
    }

    @Nullable
    /* renamed from: u, reason: from getter */
    public final Integer getGpsSatelliteCount() {
        return this.gpsSatelliteCount;
    }

    public final boolean v() {
        return this.goalType != SportGoalDisplayType.NONE && this.goalValue > 0;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final String getHeartRate() {
        return this.heartRate;
    }

    /* renamed from: x, reason: from getter */
    public final int getHeartRateZone() {
        return this.heartRateZone;
    }

    /* renamed from: y, reason: from getter */
    public final int getHrAnaerobicUpper() {
        return this.hrAnaerobicUpper;
    }

    /* renamed from: z, reason: from getter */
    public final int getHrFatUpper() {
        return this.hrFatUpper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WatchSportDisplayData(@NotNull String duration, @NotNull String distance, int i, @NotNull String heartRate, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @NotNull String pace, @NotNull String speed, @NotNull String calories, @NotNull String fatGrams, @NotNull String carbohydrateGrams, @NotNull String steps, @NotNull String cadence, @NotNull String trips, @NotNull String sportType, int i9, @Nullable String str, boolean z, @NotNull String cumulativeAscent, int i10, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @Nullable Integer num, boolean z11, boolean z12, boolean z13, int i11, int i12, int i13, int i14, @NotNull SportGoalDisplayType goalType, int i15, int i16, int i17, @NotNull Set<? extends SportRealtimeMetric> deviceUnsupportedMetrics) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(heartRate, "heartRate");
        Intrinsics.checkNotNullParameter(pace, "pace");
        Intrinsics.checkNotNullParameter(speed, "speed");
        Intrinsics.checkNotNullParameter(calories, "calories");
        Intrinsics.checkNotNullParameter(fatGrams, "fatGrams");
        Intrinsics.checkNotNullParameter(carbohydrateGrams, "carbohydrateGrams");
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(cadence, "cadence");
        Intrinsics.checkNotNullParameter(trips, "trips");
        Intrinsics.checkNotNullParameter(sportType, "sportType");
        Intrinsics.checkNotNullParameter(cumulativeAscent, "cumulativeAscent");
        Intrinsics.checkNotNullParameter(goalType, "goalType");
        Intrinsics.checkNotNullParameter(deviceUnsupportedMetrics, "deviceUnsupportedMetrics");
        this.duration = duration;
        this.distance = distance;
        this.distanceM = i;
        this.heartRate = heartRate;
        this.heartRateZone = i2;
        this.hrWarmupLower = i3;
        this.hrWarmupUpper = i4;
        this.hrFatUpper = i5;
        this.hrStaminaUpper = i6;
        this.hrAnaerobicUpper = i7;
        this.hrLimitUpper = i8;
        this.pace = pace;
        this.speed = speed;
        this.calories = calories;
        this.fatGrams = fatGrams;
        this.carbohydrateGrams = carbohydrateGrams;
        this.steps = steps;
        this.cadence = cadence;
        this.trips = trips;
        this.sportType = sportType;
        this.sportMode = i9;
        this.deviceSportName = str;
        this.isPaused = z;
        this.cumulativeAscent = cumulativeAscent;
        this.floorCount = i10;
        this.showCumulativeAscent = z2;
        this.showPace = z3;
        this.showSpeed = z4;
        this.showFatGrams = z5;
        this.showCarbohydrateGrams = z6;
        this.showSteps = z7;
        this.showCadence = z8;
        this.showFloors = z9;
        this.showTrips = z10;
        this.gpsSatelliteCount = num;
        this.isWatchConnected = z11;
        this.isFatBurnMode = z12;
        this.isCourseFatBurn = z13;
        this.fatBurnSegment = i11;
        this.fatBurnLower = i12;
        this.fatBurnUpper = i13;
        this.fatMax = i14;
        this.goalType = goalType;
        this.goalValue = i15;
        this.goalProgress = i16;
        this.hrZonesVersion = i17;
        this.deviceUnsupportedMetrics = deviceUnsupportedMetrics;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WatchSportDisplayData(String str, String str2, int i, String str3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i9, String str13, boolean z, String str14, int i10, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, Integer num, boolean z11, boolean z12, boolean z13, int i11, int i12, int i13, int i14, SportGoalDisplayType sportGoalDisplayType, int i15, int i16, int i17, Set set, int i18, int i19, DefaultConstructorMarker defaultConstructorMarker) {
        String str15 = (i18 & 1) != 0 ? "00:00" : str;
        this(str15, (i18 & 2) != 0 ? "0.00" : str2, (i18 & 4) != 0 ? 0 : i, (i18 & 8) != 0 ? "--" : str3, (i18 & 16) != 0 ? 0 : i2, (i18 & 32) != 0 ? 0 : i3, (i18 & 64) != 0 ? 0 : i4, (i18 & 128) != 0 ? 0 : i5, (i18 & 256) != 0 ? 0 : i6, (i18 & 512) != 0 ? 0 : i7, (i18 & 1024) != 0 ? 0 : i8, (i18 & 2048) != 0 ? "--" : str4, (i18 & 4096) != 0 ? "--" : str5, (i18 & 8192) != 0 ? "0" : str6, (i18 & 16384) != 0 ? "0" : str7, (i18 & 32768) != 0 ? "0" : str8, (i18 & 65536) != 0 ? "0" : str9, (i18 & 131072) == 0 ? str10 : "--", (i18 & 262144) != 0 ? "0" : str11, (i18 & 524288) != 0 ? "" : str12, (i18 & 1048576) != 0 ? 0 : i9, (i18 & 2097152) != 0 ? null : str13, (i18 & 4194304) != 0 ? false : z, (i18 & 8388608) == 0 ? str14 : "0", (i18 & 16777216) != 0 ? 0 : i10, (i18 & 33554432) != 0 ? false : z2, (i18 & 67108864) != 0 ? false : z3, (i18 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? false : z4, (i18 & 268435456) != 0 ? false : z5, (i18 & 536870912) != 0 ? false : z6, (i18 & 1073741824) != 0 ? false : z7, (i18 & Integer.MIN_VALUE) != 0 ? false : z8, (i19 & 1) != 0 ? false : z9, (i19 & 2) != 0 ? false : z10, (i19 & 4) == 0 ? num : null, (i19 & 8) != 0 ? true : z11, (i19 & 16) != 0 ? false : z12, (i19 & 32) != 0 ? false : z13, (i19 & 64) != 0 ? -1 : i11, (i19 & 128) != 0 ? 0 : i12, (i19 & 256) != 0 ? 0 : i13, (i19 & 512) != 0 ? 0 : i14, (i19 & 1024) != 0 ? SportGoalDisplayType.NONE : sportGoalDisplayType, (i19 & 2048) != 0 ? 0 : i15, (i19 & 4096) != 0 ? 0 : i16, (i19 & 8192) != 0 ? 0 : i17, (i19 & 16384) != 0 ? SetsKt.emptySet() : set);
    }
}
