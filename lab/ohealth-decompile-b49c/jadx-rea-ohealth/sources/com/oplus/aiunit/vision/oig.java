package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.record.details.cards.BadmintonRacketSpeedIndexCard;
import com.heytap.sports.record.details.cards.CadenceCard;
import com.heytap.sports.record.details.cards.ExerciseIntensityCard;
import com.heytap.sports.record.details.cards.HeaderMapCard;
import com.heytap.sports.record.details.cards.HeartRateCard;
import com.heytap.sports.record.details.cards.OarFrequencyCard;
import com.heytap.sports.record.details.cards.PaceCard;
import com.heytap.sports.record.details.cards.PaceSwimCard;
import com.heytap.sports.record.details.cards.RunningPowerCard;
import com.heytap.sports.record.details.cards.SkiDetailCard;
import com.heytap.sports.record.details.cards.StrokeSpeedDetails2Card;
import com.heytap.sports.record.details.cards.TennisBattingSpeedCard;
import com.heytap.sports.record.details.cards.TreadmillSlopeCard;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\bG\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJA\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001dR\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001dR\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001dR\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u001dR\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001dR\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u001dR\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u001dR\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u001dR\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u001dR\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u001dR\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u001dR\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u001dR\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u001dR\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u001dR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u001dR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u001dR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u001dR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010\u001dR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010\u001dR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\u001dR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010\u001dR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010\u001dR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u001dR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010\u001dR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010\u001dR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010\u001dR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010\u001dR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\u001dR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010\u001d¨\u0006_"}, d2 = {"Lcom/oplus/aiunit/vision/oig;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "", "Lcom/heytap/health/base/view/recyclercard/a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengine/model/OneTimeSport;)Ljava/util/List;", "", "type", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "cardTypeReport", "", "debugUiMode", "b", "(Ljava/lang/String;Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/heytap/databaseengine/model/SportMetaData;Ljava/lang/StringBuilder;Z)Lcom/heytap/health/base/view/recyclercard/a;", "Z", "isDebugUiMode", "", "", "c", "Ljava/util/Set;", "treadmillSlopeSportModes", "d", "Ljava/util/List;", "phoneOutdoorSport", "e", "altitudeSport", "f", "debugCardTypeList", "g", "fitCardTypeList", CmcdData.STREAMING_FORMAT_HLS, "gameTypeList", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "ropeSkippingTypeList", "j", "walkCardTypeList", "k", "runCardTypeList", CmcdData.STREAM_TYPE_LIVE, "physicalRunCardTypeList", CmcdData.OBJECT_TYPE_MANIFEST, "fiveKmRelaxCardTypeList", "n", "fatDeduceRunCardTypeList", "o", "treadmillRunIndoorCardTypeList", TtmlNode.TAG_P, "rideCardTypeList", "q", "marathonCardTypeList", "r", "outdoorCardTypeList", CmcdData.STREAMING_FORMAT_SS, "mountaineeringCardTypeList", "t", "staminaTestingCardTypeList", "u", "customSportCardTypeList", "v", "customWaterSportCardTypeList", "w", "waterTrackSportCardTypeList", "x", "swimV1CardTypeList", "y", "swimV2CardTypeList", "z", "openWaterSwimCardTypeList", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "skiCardTypeList", "B", "skiMergeCardTypeList", "C", "tennisCardTypeList", "D", "pickleballCardTypeList", ExifInterface.LONGITUDE_EAST, "padelTennisCardTypeList", UserInfo.SEX_FEMALE, "badmintonCardTypeList", "G", "rowingMachineCardTypeList", "H", "ellipticalMachineCardTypeList", "I", "gymStrengthTrainingTypeList", "J", "climbCardTypeList", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecordDetailsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordDetailsFactory.kt\ncom/heytap/sports/record/details/RecordDetailsFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1116:1\n827#2:1117\n855#2,2:1118\n1869#2:1120\n1870#2:1122\n827#2:1123\n855#2,2:1124\n1869#2,2:1126\n1#3:1121\n*S KotlinDebug\n*F\n+ 1 RecordDetailsFactory.kt\ncom/heytap/sports/record/details/RecordDetailsFactory\n*L\n866#1:1117\n866#1:1118,2\n868#1:1120\n868#1:1122\n1091#1:1123\n1091#1:1124,2\n1093#1:1126,2\n*E\n"})
/* loaded from: classes7.dex */
public final class oig {

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean isDebugUiMode;

    @NotNull
    public static final oig a = new oig();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Set<Integer> treadmillSlopeSportModes = SetsKt.setOf((Object[]) new Integer[]{14, 18, 19, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE)});

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<Integer> phoneOutdoorSport = CollectionsKt.listOf((Object[]) new Integer[]{3, 2});

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<Integer> altitudeSport = CollectionsKt.listOf((Object[]) new Integer[]{1, 41, 2, 40, 13, 44, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.PLAYGROUND_RUN_VALUE), 15, 17, 3, 22, 505, 905, 36, 37, 506, 1001, 1003, 705, 5});

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<String> debugCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "action_details", "altitude", "badminton_hitting_distribution", "badminton_performance_index", "badminton_swing_speed_index", "cadence", "heart_rate", "HEART_RATE_RECOVERY", "km5_evaluation", "km5_seg_pace", "oar_frequency", RecordCombinedLineChart.KEY_PACE, "permission_tips", RecordCombinedLineChart.KEY_REAL_TIME_SPEED, "record_demo", "rope_skipping_speed", "fat_max_analysis", "advanced", "running_posture", "running_power", "segment", "ski_detail", "sport_medal", "step_rate", RecordCombinedLineChart.KEY_STRIDE, "swim_grade", "tennis_batting_speed", "tennis_detail", "pickleball_detail", "padel_tennis_detail", "training_record", "coach_tips", "stroke_count_details", "stroke_speed_details", "stroke_speed_details2", "swolf_details", RecordCombinedLineChart.KEY_CLIMB_SPEED, "pace_100m", "treadmill_slope"});

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<String> fitCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "heart_rate", "action_details"});

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<String> gameTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "heart_rate"});

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<String> ropeSkippingTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "rope_skipping_speed", "heart_rate"});

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<String> walkCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", RecordCombinedLineChart.KEY_PACE, "heart_rate", "HEART_RATE_RECOVERY", "step_rate", "altitude", "treadmill_slope"});

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<String> runCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "running_posture", "fat_max_analysis", "advanced", "coach_tips", "segment", RecordCombinedLineChart.KEY_PACE, "heart_rate", "HEART_RATE_RECOVERY", "step_rate", RecordCombinedLineChart.KEY_STRIDE, "running_power", "altitude"});

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<String> physicalRunCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "running_posture", "fat_max_analysis", "advanced", "coach_tips", "segment", RecordCombinedLineChart.KEY_PACE, "heart_rate", "HEART_RATE_RECOVERY", "step_rate", RecordCombinedLineChart.KEY_STRIDE, "running_power", "altitude", "treadmill_slope"});

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<String> fiveKmRelaxCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "running_posture", "fat_max_analysis", "advanced", "coach_tips", "segment", "km5_evaluation", "km5_seg_pace", "heart_rate", "step_rate", RecordCombinedLineChart.KEY_STRIDE, "running_power", "altitude", "treadmill_slope"});

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<String> fatDeduceRunCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "running_posture", "fat_max_analysis", "advanced", "coach_tips", "segment", RecordCombinedLineChart.KEY_PACE, "heart_rate", "HEART_RATE_RECOVERY", "step_rate", RecordCombinedLineChart.KEY_STRIDE, "running_power", "altitude"});

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<String> treadmillRunIndoorCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", RecordCombinedLineChart.KEY_PACE, "heart_rate", "step_rate"});

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<String> rideCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", RecordCombinedLineChart.KEY_REAL_TIME_SPEED, "heart_rate", "altitude"});

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<String> marathonCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "running_posture", "fat_max_analysis", "advanced", "coach_tips", "segment", RecordCombinedLineChart.KEY_PACE, "heart_rate", "HEART_RATE_RECOVERY", "step_rate", RecordCombinedLineChart.KEY_STRIDE, "running_power", "altitude"});

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<String> outdoorCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "heart_rate", "altitude", "step_rate", RecordCombinedLineChart.KEY_PACE});

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<String> mountaineeringCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "altitude", "step_rate", "heart_rate", RecordCombinedLineChart.KEY_PACE});

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<String> staminaTestingCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "advanced", "segment", RecordCombinedLineChart.KEY_PACE, "heart_rate", "step_rate"});

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<String> customSportCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", RecordCombinedLineChart.KEY_PACE, RecordCombinedLineChart.KEY_REAL_TIME_SPEED, "heart_rate", "step_rate", "altitude"});

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<String> customWaterSportCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "heart_rate", "altitude"});

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<String> waterTrackSportCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"fat_max_analysis", "heart_rate"});

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<String> swimV1CardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "heart_rate", "action_details"});

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<String> swimV2CardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "swim_grade", "fat_max_analysis", "advanced", "segment", "heart_rate", "stroke_count_details", "stroke_speed_details", "swolf_details"});

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<String> openWaterSwimCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "advanced", "segment", "pace_100m", "heart_rate", "stroke_speed_details2"});

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<String> skiCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "ski_detail", "heart_rate", RecordCombinedLineChart.KEY_REAL_TIME_SPEED, "altitude"});

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<String> skiMergeCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"fat_max_analysis", "ski_detail"});

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<String> tennisCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "tennis_detail", "tennis_batting_speed", "heart_rate"});

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<String> pickleballCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "pickleball_detail", "heart_rate"});

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<String> padelTennisCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "padel_tennis_detail", "heart_rate"});

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<String> badmintonCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "badminton_performance_index", "badminton_hitting_distribution", "badminton_swing_speed_index", "heart_rate"});

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final List<String> rowingMachineCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "oar_frequency", "heart_rate"});

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final List<String> ellipticalMachineCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "cadence", "heart_rate"});

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final List<String> gymStrengthTrainingTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "training_record", "heart_rate"});

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public static final List<String> climbCardTypeList = CollectionsKt.listOf((Object[]) new String[]{"exercise_intensity", "fat_max_analysis", "segment", "heart_rate", "altitude"});
    public static final int K = 8;

    public static /* synthetic */ com.heytap.health.base.view.recyclercard.a c(oig oigVar, String str, OneTimeSport oneTimeSport, SportMetaData sportMetaData, StringBuilder sb, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return oigVar.b(str, oneTimeSport, sportMetaData, sb, z);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x0111. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0114. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:55:0x0117. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:56:0x011a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x024c  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<com.heytap.health.base.view.recyclercard.a> a(@Nullable OneTimeSport oneTimeSport) {
        List<String> list;
        boolean z;
        if (oneTimeSport == null) {
            return CollectionsKt.emptyList();
        }
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSport.getMetaData(), SportMetaData.class);
        ArrayList arrayList = new ArrayList();
        isDebugUiMode = hnh.m("sport_debug_mode_sp").h("sport_debug_isOpen", false);
        StringBuilder sb = new StringBuilder();
        if (isDebugUiMode) {
            List<String> list2 = debugCardTypeList;
            ArrayList<String> arrayList2 = new ArrayList();
            for (Object obj : list2) {
                if (!Intrinsics.areEqual((String) obj, "treadmill_slope") || treadmillSlopeSportModes.contains(Integer.valueOf(oneTimeSport.getSportMode()))) {
                    arrayList2.add(obj);
                }
            }
            for (String str : arrayList2) {
                f2b.o("RecordDetailsFactory", "createCard params:" + str);
                com.heytap.health.base.view.recyclercard.a aVarB = a.b(str, oneTimeSport, sportMetaData, sb, true);
                if (aVarB != null) {
                    f2b.o("RecordDetailsFactory", "createCard add(card) = " + arrayList.add(aVarB));
                } else {
                    f2b.o("RecordDetailsFactory", "createCard " + str + ": result = null");
                }
            }
            arrayList.add(0, new HeaderMapCard(oneTimeSport, sportMetaData));
            return arrayList;
        }
        int sportMode = oneTimeSport.getSportMode();
        if (sportMode == 1) {
            list = walkCardTypeList;
            z = true;
        } else if (sportMode == 2) {
            list = runCardTypeList;
            z = true;
        } else {
            if (sportMode != 3) {
                if (sportMode == 5) {
                    list = climbCardTypeList;
                } else if (sportMode == 7) {
                    list = pkg.a.x(sportMetaData != null ? sportMetaData.getRunExtra() : null) ? swimV2CardTypeList : swimV1CardTypeList;
                } else if (sportMode == 21) {
                    list = treadmillRunIndoorCardTypeList;
                } else if (sportMode == 22) {
                    list = marathonCardTypeList;
                } else if (sportMode != 40) {
                    if (sportMode != 41) {
                        if (sportMode == 43) {
                            list = physicalRunCardTypeList;
                        } else if (sportMode == 44) {
                            list = physicalRunCardTypeList;
                        } else if (sportMode == 505) {
                            list = outdoorCardTypeList;
                        } else if (sportMode == 506) {
                            list = mountaineeringCardTypeList;
                        } else if (sportMode == 612) {
                            list = pkg.a.z(oneTimeSport.getMetaData()) ? pickleballCardTypeList : fitCardTypeList;
                        } else if (sportMode != 613) {
                            switch (sportMode) {
                                case 7:
                                    break;
                                case 10:
                                    list = runCardTypeList;
                                    break;
                                case 13:
                                case PLAYGROUND_RUN_VALUE:
                                    break;
                                case 14:
                                    break;
                                case 15:
                                    list = fiveKmRelaxCardTypeList;
                                    break;
                                case 16:
                                    list = fiveKmRelaxCardTypeList;
                                    break;
                                case 17:
                                    list = fatDeduceRunCardTypeList;
                                    break;
                                case 18:
                                    list = fatDeduceRunCardTypeList;
                                    break;
                                case 19:
                                case TREADMILL_CLIMB_VALUE:
                                    list = walkCardTypeList;
                                    break;
                                case 127:
                                    list = staminaTestingCardTypeList;
                                    break;
                                case 290:
                                    list = gymStrengthTrainingTypeList;
                                    break;
                                case 610:
                                    if (pkg.a.I(oneTimeSport.getMetaData())) {
                                        list = tennisCardTypeList;
                                        break;
                                    } else {
                                        list = fitCardTypeList;
                                        break;
                                    }
                                case 705:
                                    if (pkg.a.D(oneTimeSport.getMetaData())) {
                                        if (Intrinsics.areEqual(oneTimeSport.getDeviceType(), "merge")) {
                                            list = skiMergeCardTypeList;
                                            break;
                                        } else {
                                            list = skiCardTypeList;
                                            break;
                                        }
                                    } else {
                                        list = fitCardTypeList;
                                        break;
                                    }
                                case OPEN_WATER_SWIMMING_VALUE:
                                    list = openWaterSwimCardTypeList;
                                    break;
                                case 905:
                                    break;
                                case 908:
                                    if (pkg.a.C(sportMetaData != null ? sportMetaData.getRunExtra() : null)) {
                                        list = ropeSkippingTypeList;
                                        break;
                                    } else {
                                        list = fitCardTypeList;
                                        break;
                                    }
                                case 1001:
                                    list = customSportCardTypeList;
                                    break;
                                case 1002:
                                    list = customSportCardTypeList;
                                    break;
                                case 1003:
                                    list = customWaterSportCardTypeList;
                                    break;
                                default:
                                    switch (sportMode) {
                                        case 31:
                                            if (pkg.a.R(sportMetaData != null ? sportMetaData.getRunExtra() : null) > 0) {
                                                list = badmintonCardTypeList;
                                                break;
                                            } else {
                                                list = fitCardTypeList;
                                                break;
                                            }
                                        case 32:
                                            if (pkg.a.K(sportMetaData != null ? sportMetaData.getRunExtra() : null)) {
                                                list = ellipticalMachineCardTypeList;
                                                break;
                                            } else {
                                                list = fitCardTypeList;
                                                break;
                                            }
                                        case 33:
                                            if (pkg.a.M(sportMetaData != null ? sportMetaData.getRunExtra() : null)) {
                                                list = rowingMachineCardTypeList;
                                                break;
                                            } else {
                                                list = fitCardTypeList;
                                                break;
                                            }
                                        default:
                                            switch (sportMode) {
                                                case 36:
                                                case 37:
                                                    break;
                                                case 38:
                                                    list = gameTypeList;
                                                    break;
                                                default:
                                                    switch (sportMode) {
                                                        case SAILBOAT_VALUE:
                                                        case MOTORBOAT_VALUE:
                                                        case CANOE_AND_KAYAK_VALUE:
                                                        case DRIFTING_VALUE:
                                                        case ROWING_VALUE:
                                                            if ((sportMetaData != null ? sportMetaData.getTotalDistance() : 0) > 0) {
                                                                list = waterTrackSportCardTypeList;
                                                                break;
                                                            } else {
                                                                list = fitCardTypeList;
                                                                break;
                                                            }
                                                        default:
                                                            list = fitCardTypeList;
                                                            break;
                                                    }
                                            }
                                    }
                            }
                        } else {
                            list = pkg.a.y(oneTimeSport.getMetaData()) ? padelTennisCardTypeList : fitCardTypeList;
                        }
                    }
                }
                z = false;
            } else {
                list = rideCardTypeList;
            }
            z = true;
        }
        ArrayList<String> arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (!(Intrinsics.areEqual((String) obj2, "treadmill_slope") && !treadmillSlopeSportModes.contains(Integer.valueOf(oneTimeSport.getSportMode())))) {
                arrayList3.add(obj2);
            }
        }
        for (String str2 : arrayList3) {
            f2b.o("RecordDetailsFactory", "createCard params:" + str2);
            com.heytap.health.base.view.recyclercard.a aVarC = c(a, str2, oneTimeSport, sportMetaData, sb, false, 16, null);
            if (aVarC != null) {
                f2b.o("RecordDetailsFactory", "createCard add(card) = " + arrayList.add(aVarC));
            } else {
                f2b.o("RecordDetailsFactory", "createCard " + str2 + ": result = null");
            }
        }
        arrayList.add(0, z ? new HeaderMapCard(oneTimeSport, sportMetaData) : new com.heytap.sports.record.details.cards.q(oneTimeSport, sportMetaData));
        pqc.d().a("moduleid", -1).a("element", sb).b();
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final com.heytap.health.base.view.recyclercard.a b(String type, OneTimeSport oneTimeSport, SportMetaData metaData, StringBuilder cardTypeReport, boolean debugUiMode) {
        switch (type.hashCode()) {
            case -2080463220:
                if (type.equals("exercise_intensity")) {
                    String deviceType = oneTimeSport.getDeviceType();
                    if (deviceType != null && deviceType.length() != 0) {
                        String[] PHONE_DEVICE = o56.j;
                        Intrinsics.checkNotNullExpressionValue(PHONE_DEVICE, "PHONE_DEVICE");
                        if (!ArraysKt.contains(PHONE_DEVICE, oneTimeSport.getDeviceType())) {
                            cardTypeReport.append("ExerciseIntensityCard");
                            cardTypeReport.append(Consistents.CONTACT_DOS);
                            return new ExerciseIntensityCard();
                        }
                    }
                    return null;
                }
                break;
            case -1963804368:
                if (type.equals("padel_tennis_detail")) {
                    cardTypeReport.append("PadelTennisDetailCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.u(oneTimeSport);
                }
                break;
            case -1759080899:
                if (type.equals(RecordCombinedLineChart.KEY_CLIMB_SPEED)) {
                    cardTypeReport.append("ClimbSpeedCard");
                    return null;
                }
                break;
            case -1621520472:
                if (type.equals("permission_tips")) {
                    return null;
                }
                break;
            case -1563577537:
                if (type.equals("ski_detail")) {
                    cardTypeReport.append("SkiDetailCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new SkiDetailCard();
                }
                break;
            case -1504574176:
                if (type.equals("badminton_swing_speed_index")) {
                    cardTypeReport.append("BadmintonRacketSpeedIndexCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new BadmintonRacketSpeedIndexCard(oneTimeSport);
                }
                break;
            case -1301855961:
                if (type.equals("tennis_batting_speed")) {
                    cardTypeReport.append("TennisBattingSpeedCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new TennisBattingSpeedCard(oneTimeSport);
                }
                break;
            case -1192204235:
                if (type.equals("ai_analyze")) {
                    return null;
                }
                break;
            case -1016201539:
                if (type.equals("fat_max_analysis")) {
                    cardTypeReport.append("FatMaxAnalysisCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.j();
                }
                break;
            case -1001887613:
                if (type.equals("stroke_speed_details")) {
                    return null;
                }
                break;
            case -993744881:
                if (type.equals("stroke_speed_details2")) {
                    cardTypeReport.append("StrokeSpeedDetails2Card");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new StrokeSpeedDetails2Card();
                }
                break;
            case -972770806:
                if (type.equals("badminton_performance_index")) {
                    cardTypeReport.append("BadmintonPerformanceIndexCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.f(oneTimeSport);
                }
                break;
            case -891986215:
                if (type.equals(RecordCombinedLineChart.KEY_STRIDE)) {
                    cardTypeReport.append("StrideCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.g0(oneTimeSport);
                }
                break;
            case -718837726:
                if (type.equals("advanced")) {
                    cardTypeReport.append("RunningAdvancedCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.b0();
                }
                break;
            case -631545803:
                if (type.equals("tennis_detail")) {
                    cardTypeReport.append("TennisDetailCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.h0(oneTimeSport);
                }
                break;
            case -534274825:
                if (type.equals("pickleball_detail")) {
                    cardTypeReport.append("PickleBallDetailCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.x(oneTimeSport);
                }
                break;
            case -357990087:
                if (type.equals("action_details")) {
                    cardTypeReport.append("ActionDetailsCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.a(oneTimeSport);
                }
                break;
            case -355625130:
                if (type.equals("training_record")) {
                    return null;
                }
                break;
            case -306747461:
                if (type.equals("HEART_RATE_RECOVERY")) {
                    cardTypeReport.append("HeartRateRecoveryCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.r(oneTimeSport);
                }
                break;
            case -277966228:
                if (type.equals("sport_medal")) {
                    return null;
                }
                break;
            case -41062069:
                if (type.equals("stroke_count_details")) {
                    return null;
                }
                break;
            case 3432979:
                if (type.equals(RecordCombinedLineChart.KEY_PACE)) {
                    cardTypeReport.append("PaceCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new PaceCard();
                }
                break;
            case 21930984:
                if (type.equals("km5_evaluation")) {
                    cardTypeReport.append("FiveKMEvaluationCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.l(oneTimeSport, metaData);
                }
                break;
            case 22131099:
                if (type.equals("badminton_hitting_distribution")) {
                    cardTypeReport.append("BadmintonHittingDistributionCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.e(oneTimeSport);
                }
                break;
            case 273446533:
                if (type.equals("running_power")) {
                    if (!v56.a.d(oneTimeSport.getDeviceType())) {
                        return null;
                    }
                    cardTypeReport.append("RunningPowerCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new RunningPowerCard();
                }
                break;
            case 430003026:
                if (type.equals("treadmill_slope")) {
                    cardTypeReport.append("TreadmillSlopeCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new TreadmillSlopeCard(oneTimeSport);
                }
                break;
            case 541048721:
                if (type.equals("cadence")) {
                    cardTypeReport.append("CadenceCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new CadenceCard();
                }
                break;
            case 704021734:
                if (type.equals("rope_skipping_speed")) {
                    cardTypeReport.append("RopeSkippingSpeedCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.a0(oneTimeSport);
                }
                break;
            case 785872456:
                if (type.equals("running_posture")) {
                    cardTypeReport.append("RunningPostureCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.c0(oneTimeSport);
                }
                break;
            case 1130304918:
                if (type.equals(RecordCombinedLineChart.KEY_REAL_TIME_SPEED)) {
                    cardTypeReport.append("RealTimeSpeedCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.y(oneTimeSport, metaData);
                }
                break;
            case 1175164093:
                if (type.equals("oar_frequency")) {
                    cardTypeReport.append("OarFrequencyCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new OarFrequencyCard();
                }
                break;
            case 1247205309:
                if (type.equals("coach_tips")) {
                    return null;
                }
                break;
            case 1316967697:
                if (type.equals("record_demo")) {
                    return null;
                }
                break;
            case 1344953971:
                if (type.equals("step_rate")) {
                    cardTypeReport.append("StepRateCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.f0(oneTimeSport);
                }
                break;
            case 1396824392:
                if (type.equals("swolf_details")) {
                    return null;
                }
                break;
            case 1626778440:
                if (type.equals("pace_100m")) {
                    cardTypeReport.append("PaceSwimCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new PaceSwimCard();
                }
                break;
            case 1915563872:
                if (type.equals("swim_grade")) {
                    com.heytap.health.base.view.recyclercard.a aVarM = rfa.a().m();
                    if (aVarM == null) {
                        return null;
                    }
                    cardTypeReport.append("SwimGradeCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return aVarM;
                }
                break;
            case 1930449209:
                if (type.equals("heart_rate")) {
                    cardTypeReport.append("HeartRateCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new HeartRateCard();
                }
                break;
            case 1936237417:
                if (type.equals("km5_seg_pace")) {
                    if (metaData == null) {
                        return null;
                    }
                    cardTypeReport.append("FiveKMSegPaceCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.m(metaData);
                }
                break;
            case 1973722931:
                if (type.equals("segment")) {
                    cardTypeReport.append("SegmentDetailCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.d0();
                }
                break;
            case 2036550306:
                if (type.equals("altitude")) {
                    if (!debugUiMode && (!v56.a.a(oneTimeSport.getDeviceType()) || !altitudeSport.contains(Integer.valueOf(oneTimeSport.getSportMode())) || oneTimeSport.getVersion() <= 1)) {
                        return null;
                    }
                    cardTypeReport.append("AltitudeCard");
                    cardTypeReport.append(Consistents.CONTACT_DOS);
                    return new com.heytap.sports.record.details.cards.c(oneTimeSport);
                }
                break;
        }
        f2b.o("RecordDetailsFactory", "no found sport detail card!" + oneTimeSport.getSportMode() + ":" + type);
        return null;
    }
}
