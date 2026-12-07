package com.heytap.sports.cast.watch.protocol;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sports.cast.watch.routing.CastEndpoint;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.CastTrackBatch;
import com.oplus.aiunit.vision.CastTrackPoint;
import com.oplus.aiunit.vision.EndConditionData;
import com.oplus.aiunit.vision.EndRejection;
import com.oplus.aiunit.vision.GoalRemindSnapshot;
import com.oplus.aiunit.vision.RecordingStateSnapshot;
import com.oplus.aiunit.vision.ReverseStartSportResult;
import com.oplus.aiunit.vision.SportCastFatBurnZone;
import com.oplus.aiunit.vision.SportCastFeatureConfig;
import com.oplus.aiunit.vision.SportCastGoal;
import com.oplus.aiunit.vision.SportCastHeartRateZone;
import com.oplus.aiunit.vision.SportSessionStartSnapshot;
import com.oplus.aiunit.vision.WatchSportStatusNotify;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u001d\u00105\u001a\b\u0012\u0004\u0012\u000204032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b5\u00106JA\u0010>\u001a\u0004\u0018\u0001042\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u00020\u00152\u0006\u0010;\u001a\u00020\u00152\u0006\u0010<\u001a\u00020\u00152\u0006\u0010=\u001a\u00020\u0015H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u0002072\u0006\u00109\u001a\u000207H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u0002072\u0006\u0010B\u001a\u00020\u0015H\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010H\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ5\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010J\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020K2\b\b\u0002\u0010E\u001a\u00020\u001c2\b\b\u0002\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bN\u0010OJ\u0015\u0010S\u001a\u00020R2\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bS\u0010TJ\u0015\u0010W\u001a\u00020V2\u0006\u0010Q\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u0015\u0010\\\u001a\u00020[2\u0006\u0010Z\u001a\u00020Y¢\u0006\u0004\b\\\u0010]J\u0015\u0010_\u001a\u00020^2\u0006\u0010Z\u001a\u00020Y¢\u0006\u0004\b_\u0010`J\u0015\u0010a\u001a\u00020[2\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\ba\u0010bJ\u0015\u0010c\u001a\u00020[2\u0006\u0010Q\u001a\u00020U¢\u0006\u0004\bc\u0010dJ\u0015\u0010g\u001a\u00020[2\u0006\u0010f\u001a\u00020e¢\u0006\u0004\bg\u0010hJ\u0015\u0010k\u001a\u00020j2\u0006\u0010Q\u001a\u00020i¢\u0006\u0004\bk\u0010lJ\u0015\u0010n\u001a\u00020j2\u0006\u0010Q\u001a\u00020m¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u00020,¢\u0006\u0004\bp\u0010qJ\u0015\u0010t\u001a\u00020s2\u0006\u0010Z\u001a\u00020r¢\u0006\u0004\bt\u0010uJ\u001f\u0010x\u001a\u0004\u0018\u00010\u001f2\u0006\u0010v\u001a\u00020\u00152\u0006\u0010w\u001a\u00020\u0015¢\u0006\u0004\bx\u0010yJ\u0019\u0010|\u001a\u0004\u0018\u00010{2\b\u0010z\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b|\u0010}J\u0019\u0010\u007f\u001a\u0004\u0018\u00010{2\b\u0010~\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u007f\u0010}J&\u0010\u0080\u0001\u001a\u0004\u0018\u00010{2\b\u0010z\u001a\u0004\u0018\u00010\u00152\b\u0010~\u001a\u0004\u0018\u00010\u0015¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J*\u0010\u0084\u0001\u001a\u00020\u001c2\u0007\u0010\u0082\u0001\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\u001c2\u0007\u0010\u0083\u0001\u001a\u00020\u0015¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0019\u0010\u0086\u0001\u001a\u00020\u00152\u0007\u0010\u0082\u0001\u001a\u00020\u0015¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0019\u0010\u0089\u0001\u001a\u00020\u00152\u0007\u0010\u0088\u0001\u001a\u00020\u0015¢\u0006\u0006\b\u0089\u0001\u0010\u0087\u0001J'\u0010\u008d\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u008c\u00012\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001d\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J)\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0014\u0010\u0092\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u008c\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001d\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u008f\u00012\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001c\u0010\u0099\u0001\u001a\u0004\u0018\u0001072\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u0015¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006\u009f\u0001"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/a;", "", "<init>", "()V", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DetailReasonCode;", "reasonCode", "Lcom/oplus/aiunit/vision/nx6;", "r", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DetailReasonCode;)Lcom/oplus/aiunit/vision/nx6;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DataCell;", "Lcom/oplus/aiunit/vision/lx6;", "q", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DataCell;)Lcom/oplus/aiunit/vision/lx6;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorSportSource;", "source", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorSportSource;)Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", "k", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorSportSource;)Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", "", "value", "Lcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;", "j", "(I)Lcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;", "state", "", "n", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;)Z", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$GoalConfig;", "goalConfig", "Lcom/oplus/aiunit/vision/g1k;", "y", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$GoalConfig;)Lcom/oplus/aiunit/vision/g1k;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorZoneRange;", "zone", "Lcom/oplus/aiunit/vision/h1k;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorZoneRange;)Lcom/oplus/aiunit/vision/h1k;", "Lcom/oplus/aiunit/vision/u0k;", "w", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorZoneRange;)Lcom/oplus/aiunit/vision/u0k;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorFeatureConfig;", DBTableConstants.BreathRateTable.CONFIG, "Lcom/oplus/aiunit/vision/v0k;", "x", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorFeatureConfig;)Lcom/oplus/aiunit/vision/v0k;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DataMultiCellArr;", "data", "", "Lcom/oplus/aiunit/vision/h13;", "M", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DataMultiCellArr;)Ljava/util/List;", "", "seq", "timestamp", "latitudeE6", "longitudeE6", "statusNumber", "drawStatusNumber", "L", "(JJIIII)Lcom/oplus/aiunit/vision/h13;", TtmlNode.TAG_P, "(J)J", "sessionId", UserInfo.SEX_OTHER, "(I)J", "hasBaseInfo", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorBaseSportInfo;", "baseInfo", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ZLcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorBaseSportInfo;)I", "hasSport", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorSportInfo;", "sport", "", "f", "(ZLcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorSportInfo;ZLcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorBaseSportInfo;)Ljava/lang/String;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$StartExerciseResponse;", "res", "Lcom/oplus/aiunit/vision/z3h;", "K", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$StartExerciseResponse;)Lcom/oplus/aiunit/vision/z3h;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStateResponse;", "Lcom/oplus/aiunit/vision/xmg;", "D", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStateResponse;)Lcom/oplus/aiunit/vision/xmg;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorStatusNotify;", "notify", "Lcom/oplus/aiunit/vision/wok;", "H", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorStatusNotify;)Lcom/oplus/aiunit/vision/wok;", "Lcom/oplus/aiunit/vision/r3p;", "N", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorStatusNotify;)Lcom/oplus/aiunit/vision/r3p;", "I", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$StartExerciseResponse;)Lcom/oplus/aiunit/vision/wok;", UserInfo.SEX_FEMALE, "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStateResponse;)Lcom/oplus/aiunit/vision/wok;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStatsData;", "stats", "G", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStatsData;)Lcom/oplus/aiunit/vision/wok;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseControlResponse;", "Lcom/heytap/sports/cast/watch/protocol/d;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseControlResponse;)Lcom/heytap/sports/cast/watch/protocol/d;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseEndResponse;", "v", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseEndResponse;)Lcom/heytap/sports/cast/watch/protocol/d;", "c", "()Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorFeatureConfig;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorGoalRemindNotify;", "Lcom/oplus/aiunit/vision/bh8;", "z", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorGoalRemindNotify;)Lcom/oplus/aiunit/vision/bh8;", "goalType", "goalValue", "e", "(II)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$GoalConfig;", "distanceMeters", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DataCellArr;", "b", "(Ljava/lang/Integer;)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DataCellArr;", "floorLayers", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DataCellArr;", "sportType", "fatZonesCount", "o", "(IZI)Z", CmcdData.OBJECT_TYPE_MANIFEST, "(I)I", "sportMode", "J", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseSampleData;", "sampleData", "", ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseSampleData;)Ljava/util/Map;", "Lcom/oplus/aiunit/vision/f13;", "B", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseSampleData;)Lcom/oplus/aiunit/vision/f13;", "cellMap", "C", "(Ljava/util/Map;)Lcom/oplus/aiunit/vision/f13;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorDataSync;", "sync", "u", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorDataSync;)Lcom/oplus/aiunit/vision/f13;", "t", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorDataSync;)Ljava/lang/Long;", "resCode", "Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;", CmcdData.STREAMING_FORMAT_HLS, "(I)Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCastProtoMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastProtoMapper.kt\ncom/heytap/sports/cast/watch/protocol/CastProtoMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,822:1\n1563#2:823\n1634#2,3:824\n1563#2:827\n1634#2,3:828\n1563#2:831\n1634#2,3:832\n1563#2:835\n1634#2,3:836\n1563#2:839\n1634#2,3:840\n1563#2:843\n1634#2,3:844\n1193#2,2:847\n1267#2,4:849\n543#2,6:853\n774#2:859\n865#2,2:860\n1617#2,9:862\n1869#2:871\n1870#2:873\n1626#2:874\n1#3:872\n*S KotlinDebug\n*F\n+ 1 CastProtoMapper.kt\ncom/heytap/sports/cast/watch/protocol/CastProtoMapper\n*L\n59#1:823\n59#1:824,3\n60#1:827\n60#1:828,3\n135#1:831\n135#1:832,3\n136#1:835\n136#1:836,3\n160#1:839\n160#1:840,3\n161#1:843\n161#1:844,3\n275#1:847,2\n275#1:849,4\n390#1:853,6\n392#1:859\n392#1:860,2\n537#1:862,9\n537#1:871\n537#1:873\n537#1:874\n537#1:872\n*E\n"})
/* loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.a$a, reason: collision with other inner class name */
    public static final /* synthetic */ class C0485a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[ScreenMirrorSportProto.ExerciseMCUState.values().length];
            try {
                iArr[ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_STATE_ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_STATE_PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_STOPPING_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_PRE_STOP_STATUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_PRE_START_STATUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_STATE_PREPARE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ScreenMirrorSportProto.ScreenMirrorCastState.values().length];
            try {
                iArr2[ScreenMirrorSportProto.ScreenMirrorCastState.SCREEN_MIRROR_CAST_STATE_ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ScreenMirrorSportProto.ScreenMirrorCastState.SCREEN_MIRROR_CAST_STATE_OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ScreenMirrorSportProto.ExerciseEndConfirmDecision.values().length];
            try {
                iArr3[ScreenMirrorSportProto.ExerciseEndConfirmDecision.EXERCISE_END_CONFIRM_DECISION_CONTINUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[ScreenMirrorSportProto.ExerciseEndConfirmDecision.EXERCISE_END_CONFIRM_DECISION_END_WITHOUT_SAVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[ScreenMirrorSportProto.ScreenMirrorGoalRemindType.values().length];
            try {
                iArr4[ScreenMirrorSportProto.ScreenMirrorGoalRemindType.SCREEN_MIRROR_GOAL_REMIND_HALF_GOAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[ScreenMirrorSportProto.ScreenMirrorGoalRemindType.SCREEN_MIRROR_GOAL_REMIND_COMPLETE_GOAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[ScreenMirrorSportProto.ScreenMirrorSportSource.values().length];
            try {
                iArr5[ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr5[ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_SECONDARY_PHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr5[ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_TABLET.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_WATCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[ScreenMirrorSportProto.DataType.values().length];
            try {
                iArr6[ScreenMirrorSportProto.DataType.DETAIL_DISTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr6[ScreenMirrorSportProto.DataType.DETAIL_SPORTS_DURATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr6[ScreenMirrorSportProto.DataType.DETAIL_CAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr6[ScreenMirrorSportProto.DataType.DETAIL_DYNAMIC_CAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr6[ScreenMirrorSportProto.DataType.DETAIL_STATIC_CAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    public static /* synthetic */ String g(a aVar, boolean z, ScreenMirrorSportProto.ScreenMirrorSportInfo screenMirrorSportInfo, boolean z2, ScreenMirrorSportProto.ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            screenMirrorBaseSportInfo = ScreenMirrorSportProto.ScreenMirrorBaseSportInfo.getDefaultInstance();
            Intrinsics.checkNotNullExpressionValue(screenMirrorBaseSportInfo, "getDefaultInstance(...)");
        }
        return aVar.f(z, screenMirrorSportInfo, z2, screenMirrorBaseSportInfo);
    }

    public final SportCastHeartRateZone A(ScreenMirrorSportProto.ScreenMirrorZoneRange zone) {
        int zoneId = zone.getZoneId();
        return new SportCastHeartRateZone(zoneId != 1 ? zoneId != 2 ? zoneId != 3 ? zoneId != 4 ? zoneId != 5 ? HrZoneType.UNKNOWN : HrZoneType.LIMIT : HrZoneType.AEROBIC : HrZoneType.STAMINA : HrZoneType.FAT_BURN : HrZoneType.WARM_UP, zone.getLower(), zone.getUpper());
    }

    @Nullable
    public final CastTrackBatch B(@NotNull ScreenMirrorSportProto.ExerciseSampleData sampleData) {
        Intrinsics.checkNotNullParameter(sampleData, "sampleData");
        return C(E(sampleData));
    }

    @Nullable
    public final CastTrackBatch C(@NotNull Map<Integer, Integer> cellMap) {
        Intrinsics.checkNotNullParameter(cellMap, "cellMap");
        Integer num = cellMap.get(Integer.valueOf(ScreenMirrorSportProto.DataType.DETAIL_SEQUENCE.getNumber()));
        if (num != null) {
            long jIntValue = num.intValue();
            Integer num2 = cellMap.get(Integer.valueOf(ScreenMirrorSportProto.DataType.GPS_TIMESTAMP.getNumber()));
            if (num2 != null) {
                long jIntValue2 = num2.intValue();
                Integer num3 = cellMap.get(Integer.valueOf(ScreenMirrorSportProto.DataType.GPS_LATITUDE.getNumber()));
                if (num3 != null) {
                    int iIntValue = num3.intValue();
                    Integer num4 = cellMap.get(Integer.valueOf(ScreenMirrorSportProto.DataType.GPS_LONGTITUDE.getNumber()));
                    if (num4 != null) {
                        int iIntValue2 = num4.intValue();
                        Integer num5 = cellMap.get(Integer.valueOf(ScreenMirrorSportProto.DataType.GPS_STATUS.getNumber()));
                        if (num5 != null) {
                            int iIntValue3 = num5.intValue();
                            Integer num6 = cellMap.get(Integer.valueOf(ScreenMirrorSportProto.DataType.GPS_DRAW_STATUS.getNumber()));
                            CastTrackPoint castTrackPointL = L(jIntValue, jIntValue2, iIntValue, iIntValue2, iIntValue3, num6 != null ? num6.intValue() : 0);
                            if (castTrackPointL == null) {
                                return null;
                            }
                            return new CastTrackBatch(CollectionsKt.listOf(castTrackPointL), false);
                        }
                    }
                }
            }
        }
        return null;
    }

    @NotNull
    public final RecordingStateSnapshot D(@NotNull ScreenMirrorSportProto.ExerciseStateResponse res) {
        boolean z;
        boolean z2;
        CastEndpoint castEndpoint;
        int i;
        long j;
        Intrinsics.checkNotNullParameter(res, "res");
        boolean z3 = true;
        switch (res.getStateValue()) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                z = true;
                break;
            default:
                z = true;
                z3 = false;
                break;
        }
        ScreenMirrorSportProto.ScreenMirrorSportSource source = res.hasSport() ? res.getSport().getSource() : ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN;
        Intrinsics.checkNotNull(source);
        CastEndpoint castEndpointL = l(source);
        int iM = res.hasSport() ? m(res.getSport().getSportTypeValue()) : 0;
        long jO = O(res.getHeader().getSessionId());
        if (res.getStateValue() == 3) {
            castEndpoint = castEndpointL;
            i = iM;
            j = jO;
            z2 = z;
        } else {
            z2 = false;
            castEndpoint = castEndpointL;
            i = iM;
            j = jO;
        }
        return new RecordingStateSnapshot(z3, castEndpoint, i, j, z2);
    }

    @NotNull
    public final Map<Integer, Integer> E(@NotNull ScreenMirrorSportProto.ExerciseSampleData sampleData) {
        List<ScreenMirrorSportProto.DataCell> dataList;
        Intrinsics.checkNotNullParameter(sampleData, "sampleData");
        ScreenMirrorSportProto.DataCellArr data = sampleData.getData();
        if (data == null || (dataList = data.getDataList()) == null) {
            return MapsKt.emptyMap();
        }
        HashMap map = new HashMap(dataList.size());
        for (ScreenMirrorSportProto.DataCell dataCell : dataList) {
            map.put(Integer.valueOf(dataCell.getDataTypeValue()), Integer.valueOf(dataCell.getValue()));
        }
        return map;
    }

    @NotNull
    public final SportSessionStartSnapshot F(@NotNull ScreenMirrorSportProto.ExerciseStateResponse res) {
        SportCastGoal sportCastGoalY;
        List listEmptyList;
        List listEmptyList2;
        Intrinsics.checkNotNullParameter(res, "res");
        long jO = O(res.getHeader().getSessionId());
        int iM = res.hasSport() ? m(res.getSport().getSportTypeValue()) : 0;
        ScreenMirrorSportProto.ScreenMirrorSportSource source = res.hasSport() ? res.getSport().getSource() : ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN;
        Intrinsics.checkNotNull(source);
        CastEndpoint castEndpointL = l(source);
        ScreenMirrorSportProto.ScreenMirrorSportSource source2 = res.hasSport() ? res.getSport().getSource() : ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN;
        Intrinsics.checkNotNull(source2);
        SportSessionSource sportSessionSourceK = k(source2);
        long jP = p(res.getHeader().getTimestamp());
        if (res.hasBaseInfo() && res.getBaseInfo().hasGoalData()) {
            ScreenMirrorSportProto.GoalConfig goalData = res.getBaseInfo().getGoalData();
            Intrinsics.checkNotNullExpressionValue(goalData, "getGoalData(...)");
            sportCastGoalY = y(goalData);
        } else {
            sportCastGoalY = null;
        }
        if (res.hasBaseInfo()) {
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> hrZonesList = res.getBaseInfo().getHrZonesList();
            Intrinsics.checkNotNullExpressionValue(hrZonesList, "getHrZonesList(...)");
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> list = hrZonesList;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listEmptyList.add(A((ScreenMirrorSportProto.ScreenMirrorZoneRange) it.next()));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list2 = listEmptyList;
        if (res.hasBaseInfo()) {
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> fatZonesList = res.getBaseInfo().getFatZonesList();
            Intrinsics.checkNotNullExpressionValue(fatZonesList, "getFatZonesList(...)");
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> list3 = fatZonesList;
            listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                listEmptyList2.add(w((ScreenMirrorSportProto.ScreenMirrorZoneRange) it2.next()));
            }
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List list4 = listEmptyList2;
        boolean zO = o(res.hasSport() ? m(res.getSport().getSportTypeValue()) : 0, res.hasBaseInfo(), res.hasBaseInfo() ? res.getBaseInfo().getFatZonesCount() : 0);
        boolean zHasBaseInfo = res.hasBaseInfo();
        ScreenMirrorSportProto.ScreenMirrorBaseSportInfo baseInfo = res.getBaseInfo();
        Intrinsics.checkNotNullExpressionValue(baseInfo, "getBaseInfo(...)");
        int i = i(zHasBaseInfo, baseInfo);
        boolean zHasSport = res.hasSport();
        int i2 = iM;
        ScreenMirrorSportProto.ScreenMirrorSportInfo sport = res.getSport();
        Intrinsics.checkNotNullExpressionValue(sport, "getSport(...)");
        boolean zHasBaseInfo2 = res.hasBaseInfo();
        ScreenMirrorSportProto.ScreenMirrorBaseSportInfo baseInfo2 = res.getBaseInfo();
        Intrinsics.checkNotNullExpressionValue(baseInfo2, "getBaseInfo(...)");
        return new SportSessionStartSnapshot(jO, i2, castEndpointL, sportSessionSourceK, jP, sportCastGoalY, list2, list4, zO, null, i, null, f(zHasSport, sport, zHasBaseInfo2, baseInfo2), 2048, null);
    }

    @NotNull
    public final SportSessionStartSnapshot G(@NotNull ScreenMirrorSportProto.ExerciseStatsData stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        long jO = O(stats.getHeader().getSessionId());
        int iM = stats.hasSport() ? m(stats.getSport().getSportTypeValue()) : 0;
        ScreenMirrorSportProto.ScreenMirrorSportSource source = stats.hasSport() ? stats.getSport().getSource() : ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN;
        Intrinsics.checkNotNull(source);
        CastEndpoint castEndpointL = l(source);
        ScreenMirrorSportProto.ScreenMirrorSportSource source2 = stats.hasSport() ? stats.getSport().getSource() : ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN;
        Intrinsics.checkNotNull(source2);
        SportSessionSource sportSessionSourceK = k(source2);
        long jP = p(stats.getHeader().getTimestamp());
        List listEmptyList = CollectionsKt.emptyList();
        List listEmptyList2 = CollectionsKt.emptyList();
        boolean zHasSport = stats.hasSport();
        ScreenMirrorSportProto.ScreenMirrorSportInfo sport = stats.getSport();
        Intrinsics.checkNotNullExpressionValue(sport, "getSport(...)");
        return new SportSessionStartSnapshot(jO, iM, castEndpointL, sportSessionSourceK, jP, null, listEmptyList, listEmptyList2, false, null, 0, null, g(this, zHasSport, sport, false, null, 12, null), ConfigPackage.FRAME_SIZE_4, null);
    }

    @NotNull
    public final SportSessionStartSnapshot H(@NotNull ScreenMirrorSportProto.ScreenMirrorStatusNotify notify) {
        SportCastGoal sportCastGoalY;
        List listEmptyList;
        List listEmptyList2;
        Intrinsics.checkNotNullParameter(notify, "notify");
        long jO = O(notify.getHeader().getSessionId());
        int iM = notify.hasSport() ? m(notify.getSport().getSportTypeValue()) : 0;
        ScreenMirrorSportProto.ScreenMirrorSportSource source = notify.hasSport() ? notify.getSport().getSource() : ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN;
        Intrinsics.checkNotNull(source);
        CastEndpoint castEndpointL = l(source);
        ScreenMirrorSportProto.ScreenMirrorSportSource source2 = notify.hasSport() ? notify.getSport().getSource() : ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN;
        Intrinsics.checkNotNull(source2);
        SportSessionSource sportSessionSourceK = k(source2);
        long jP = p(notify.getHeader().getTimestamp());
        SportCastFeatureConfig sportCastFeatureConfigX = null;
        if (notify.hasBaseInfo() && notify.getBaseInfo().hasGoalData()) {
            ScreenMirrorSportProto.GoalConfig goalData = notify.getBaseInfo().getGoalData();
            Intrinsics.checkNotNullExpressionValue(goalData, "getGoalData(...)");
            sportCastGoalY = y(goalData);
        } else {
            sportCastGoalY = null;
        }
        if (notify.hasBaseInfo()) {
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> hrZonesList = notify.getBaseInfo().getHrZonesList();
            Intrinsics.checkNotNullExpressionValue(hrZonesList, "getHrZonesList(...)");
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> list = hrZonesList;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listEmptyList.add(A((ScreenMirrorSportProto.ScreenMirrorZoneRange) it.next()));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (notify.hasBaseInfo()) {
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> fatZonesList = notify.getBaseInfo().getFatZonesList();
            Intrinsics.checkNotNullExpressionValue(fatZonesList, "getFatZonesList(...)");
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> list2 = fatZonesList;
            listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                listEmptyList2.add(w((ScreenMirrorSportProto.ScreenMirrorZoneRange) it2.next()));
            }
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List list3 = listEmptyList2;
        boolean zO = o(notify.hasSport() ? m(notify.getSport().getSportTypeValue()) : 0, notify.hasBaseInfo(), notify.hasBaseInfo() ? notify.getBaseInfo().getFatZonesCount() : 0);
        if (notify.hasFeatureConfig()) {
            ScreenMirrorSportProto.ScreenMirrorFeatureConfig featureConfig = notify.getFeatureConfig();
            Intrinsics.checkNotNullExpressionValue(featureConfig, "getFeatureConfig(...)");
            sportCastFeatureConfigX = x(featureConfig);
        }
        boolean zHasBaseInfo = notify.hasBaseInfo();
        ScreenMirrorSportProto.ScreenMirrorBaseSportInfo baseInfo = notify.getBaseInfo();
        int i = iM;
        Intrinsics.checkNotNullExpressionValue(baseInfo, "getBaseInfo(...)");
        int i2 = i(zHasBaseInfo, baseInfo);
        SportCastOperateSource sportCastOperateSourceJ = notify.hasOperateSource() ? j(notify.getOperateSourceValue()) : SportCastOperateSource.UNKNOWN;
        boolean zHasSport = notify.hasSport();
        ScreenMirrorSportProto.ScreenMirrorSportInfo sport = notify.getSport();
        Intrinsics.checkNotNullExpressionValue(sport, "getSport(...)");
        boolean zHasBaseInfo2 = notify.hasBaseInfo();
        SportCastOperateSource sportCastOperateSource = sportCastOperateSourceJ;
        ScreenMirrorSportProto.ScreenMirrorBaseSportInfo baseInfo2 = notify.getBaseInfo();
        Intrinsics.checkNotNullExpressionValue(baseInfo2, "getBaseInfo(...)");
        return new SportSessionStartSnapshot(jO, i, castEndpointL, sportSessionSourceK, jP, sportCastGoalY, listEmptyList, list3, zO, sportCastFeatureConfigX, i2, sportCastOperateSource, f(zHasSport, sport, zHasBaseInfo2, baseInfo2));
    }

    @NotNull
    public final SportSessionStartSnapshot I(@NotNull ScreenMirrorSportProto.StartExerciseResponse res) {
        SportCastGoal sportCastGoalY;
        List listEmptyList;
        List listEmptyList2;
        Intrinsics.checkNotNullParameter(res, "res");
        long jO = O(res.getHeader().getSessionId());
        int iM = res.hasSport() ? m(res.getSport().getSportTypeValue()) : 0;
        ScreenMirrorSportProto.ScreenMirrorSportSource source = res.hasSport() ? res.getSport().getSource() : ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN;
        Intrinsics.checkNotNull(source);
        CastEndpoint castEndpointL = l(source);
        ScreenMirrorSportProto.ScreenMirrorSportSource source2 = res.hasSport() ? res.getSport().getSource() : ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN;
        Intrinsics.checkNotNull(source2);
        SportSessionSource sportSessionSourceK = k(source2);
        long jP = p(res.getHeader().getTimestamp());
        SportCastFeatureConfig sportCastFeatureConfigX = null;
        if (res.hasBaseInfo() && res.getBaseInfo().hasGoalData()) {
            ScreenMirrorSportProto.GoalConfig goalData = res.getBaseInfo().getGoalData();
            Intrinsics.checkNotNullExpressionValue(goalData, "getGoalData(...)");
            sportCastGoalY = y(goalData);
        } else {
            sportCastGoalY = null;
        }
        if (res.hasBaseInfo()) {
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> hrZonesList = res.getBaseInfo().getHrZonesList();
            Intrinsics.checkNotNullExpressionValue(hrZonesList, "getHrZonesList(...)");
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> list = hrZonesList;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listEmptyList.add(A((ScreenMirrorSportProto.ScreenMirrorZoneRange) it.next()));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (res.hasBaseInfo()) {
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> fatZonesList = res.getBaseInfo().getFatZonesList();
            Intrinsics.checkNotNullExpressionValue(fatZonesList, "getFatZonesList(...)");
            List<ScreenMirrorSportProto.ScreenMirrorZoneRange> list2 = fatZonesList;
            listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                listEmptyList2.add(w((ScreenMirrorSportProto.ScreenMirrorZoneRange) it2.next()));
            }
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List list3 = listEmptyList2;
        boolean zO = o(res.hasSport() ? m(res.getSport().getSportTypeValue()) : 0, res.hasBaseInfo(), res.hasBaseInfo() ? res.getBaseInfo().getFatZonesCount() : 0);
        if (res.hasFeatureConfig()) {
            ScreenMirrorSportProto.ScreenMirrorFeatureConfig featureConfig = res.getFeatureConfig();
            Intrinsics.checkNotNullExpressionValue(featureConfig, "getFeatureConfig(...)");
            sportCastFeatureConfigX = x(featureConfig);
        }
        boolean zHasBaseInfo = res.hasBaseInfo();
        ScreenMirrorSportProto.ScreenMirrorBaseSportInfo baseInfo = res.getBaseInfo();
        Intrinsics.checkNotNullExpressionValue(baseInfo, "getBaseInfo(...)");
        int i = i(zHasBaseInfo, baseInfo);
        boolean zHasSport = res.hasSport();
        ScreenMirrorSportProto.ScreenMirrorSportInfo sport = res.getSport();
        Intrinsics.checkNotNullExpressionValue(sport, "getSport(...)");
        boolean zHasBaseInfo2 = res.hasBaseInfo();
        ScreenMirrorSportProto.ScreenMirrorBaseSportInfo baseInfo2 = res.getBaseInfo();
        Intrinsics.checkNotNullExpressionValue(baseInfo2, "getBaseInfo(...)");
        return new SportSessionStartSnapshot(jO, iM, castEndpointL, sportSessionSourceK, jP, sportCastGoalY, listEmptyList, list3, zO, sportCastFeatureConfigX, i, null, f(zHasSport, sport, zHasBaseInfo2, baseInfo2), 2048, null);
    }

    public final int J(int sportMode) {
        return sportMode != 40 ? sportMode != 41 ? sportMode : ScreenMirrorSportProto.OPPO_SPORT_TYPE.AUTO_DETECT_WALK.getNumber() : ScreenMirrorSportProto.OPPO_SPORT_TYPE.AUTO_DETECT_RUN.getNumber();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ReverseStartSportResult K(@NotNull ScreenMirrorSportProto.StartExerciseResponse res) {
        SportSessionStartSnapshot sportSessionStartSnapshotI;
        Intrinsics.checkNotNullParameter(res, "res");
        int resultCodeValue = res.getResultCodeValue();
        if (res.getResultCodeValue() == 100000 && O(res.getHeader().getSessionId()) != 0 && res.hasSport()) {
            ScreenMirrorSportProto.ExerciseMCUState status = res.getStatus();
            Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
            if (n(status)) {
                sportSessionStartSnapshotI = I(res);
            }
        } else {
            sportSessionStartSnapshotI = null;
        }
        return new ReverseStartSportResult(resultCodeValue, sportSessionStartSnapshotI);
    }

    public final CastTrackPoint L(long seq, long timestamp, int latitudeE6, int longitudeE6, int statusNumber, int drawStatusNumber) {
        if (timestamp <= 0) {
            return null;
        }
        if (latitudeE6 == 0 && longitudeE6 == 0) {
            return null;
        }
        return new CastTrackPoint(seq, p(timestamp), latitudeE6 / 1000000.0d, longitudeE6 / 1000000.0d, statusNumber, drawStatusNumber == 1);
    }

    public final List<CastTrackPoint> M(ScreenMirrorSportProto.DataMultiCellArr data) {
        List list;
        List list2;
        List list3;
        List list4;
        Integer num;
        HashMap map = new HashMap(data.getDataCount());
        for (ScreenMirrorSportProto.DataMultiCell dataMultiCell : data.getDataList()) {
            map.put(Integer.valueOf(dataMultiCell.getDataTypeValue()), dataMultiCell.getValueList());
        }
        List list5 = (List) map.get(Integer.valueOf(ScreenMirrorSportProto.DataType.DETAIL_SEQUENCE.getNumber()));
        if (list5 != null && (list = (List) map.get(Integer.valueOf(ScreenMirrorSportProto.DataType.GPS_TIMESTAMP.getNumber()))) != null && (list2 = (List) map.get(Integer.valueOf(ScreenMirrorSportProto.DataType.GPS_LATITUDE.getNumber()))) != null && (list3 = (List) map.get(Integer.valueOf(ScreenMirrorSportProto.DataType.GPS_LONGTITUDE.getNumber()))) != null && (list4 = (List) map.get(Integer.valueOf(ScreenMirrorSportProto.DataType.GPS_STATUS.getNumber()))) != null) {
            List list6 = (List) map.get(Integer.valueOf(ScreenMirrorSportProto.DataType.GPS_DRAW_STATUS.getNumber()));
            int iMinOf = ComparisonsKt.minOf(list5.size(), list.size(), list2.size(), list3.size(), list4.size());
            if (iMinOf <= 0) {
                return CollectionsKt.emptyList();
            }
            IntRange intRangeUntil = RangesKt.until(0, iMinOf);
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                CastTrackPoint castTrackPointL = a.L(((Number) list5.get(iNextInt)).intValue(), ((Number) list.get(iNextInt)).intValue(), ((Number) list2.get(iNextInt)).intValue(), ((Number) list3.get(iNextInt)).intValue(), ((Number) list4.get(iNextInt)).intValue(), (list6 == null || (num = (Integer) CollectionsKt.getOrNull(list6, iNextInt)) == null) ? 0 : num.intValue());
                if (castTrackPointL != null) {
                    arrayList.add(castTrackPointL);
                }
            }
            return arrayList;
        }
        return CollectionsKt.emptyList();
    }

    @NotNull
    public final WatchSportStatusNotify N(@NotNull ScreenMirrorSportProto.ScreenMirrorStatusNotify notify) {
        WatchSportLifecycleState watchSportLifecycleState;
        EndRejection endRejectionR;
        Intrinsics.checkNotNullParameter(notify, "notify");
        SportSessionStartSnapshot sportSessionStartSnapshotH = H(notify);
        ScreenMirrorSportProto.ExerciseMCUState status = notify.getStatus();
        switch (status == null ? -1 : C0485a.$EnumSwitchMapping$0[status.ordinal()]) {
            case 1:
                watchSportLifecycleState = WatchSportLifecycleState.ACTIVE;
                break;
            case 2:
                watchSportLifecycleState = WatchSportLifecycleState.PAUSED;
                break;
            case 3:
                watchSportLifecycleState = WatchSportLifecycleState.STOPPING;
                break;
            case 4:
                watchSportLifecycleState = WatchSportLifecycleState.PRE_STOP;
                break;
            case 5:
                watchSportLifecycleState = WatchSportLifecycleState.PRE_START;
                break;
            case 6:
                watchSportLifecycleState = WatchSportLifecycleState.PREPARE;
                break;
            default:
                watchSportLifecycleState = WatchSportLifecycleState.UNKNOWN;
                break;
        }
        ScreenMirrorSportProto.ScreenMirrorCastState castState = notify.getCastState();
        int i = castState == null ? -1 : C0485a.$EnumSwitchMapping$1[castState.ordinal()];
        WatchCastState watchCastState = i != 1 ? i != 2 ? WatchCastState.UNKNOWN : WatchCastState.OFF : WatchCastState.ON;
        EndConfirmDecision endConfirmDecision = null;
        if (notify.hasEndRejectReason()) {
            ScreenMirrorSportProto.DetailReasonCode endRejectReason = notify.getEndRejectReason();
            Intrinsics.checkNotNullExpressionValue(endRejectReason, "getEndRejectReason(...)");
            endRejectionR = r(endRejectReason);
        } else {
            endRejectionR = null;
        }
        if (notify.hasEndConfirmDecision()) {
            ScreenMirrorSportProto.ExerciseEndConfirmDecision endConfirmDecision2 = notify.getEndConfirmDecision();
            int i2 = endConfirmDecision2 != null ? C0485a.$EnumSwitchMapping$2[endConfirmDecision2.ordinal()] : -1;
            if (i2 == 1) {
                endConfirmDecision = EndConfirmDecision.CONTINUE;
            } else if (i2 == 2) {
                endConfirmDecision = EndConfirmDecision.END_WITHOUT_SAVE;
            }
        }
        return new WatchSportStatusNotify(sportSessionStartSnapshotH, watchSportLifecycleState, watchCastState, endRejectionR, endConfirmDecision);
    }

    public final long O(int sessionId) {
        return sessionId & 4294967295L;
    }

    @Nullable
    public final ScreenMirrorSportProto.DataCellArr a(@Nullable Integer distanceMeters, @Nullable Integer floorLayers) {
        if (distanceMeters == null || floorLayers == null) {
            return distanceMeters != null ? b(distanceMeters) : d(floorLayers);
        }
        return null;
    }

    @Nullable
    public final ScreenMirrorSportProto.DataCellArr b(@Nullable Integer distanceMeters) {
        if (distanceMeters == null || distanceMeters.intValue() < 0) {
            return null;
        }
        return ScreenMirrorSportProto.DataCellArr.newBuilder().addData(ScreenMirrorSportProto.DataCell.newBuilder().setDataType(ScreenMirrorSportProto.DataType.DETAIL_DISTANCE).setValue(distanceMeters.intValue())).build();
    }

    @NotNull
    public final ScreenMirrorSportProto.ScreenMirrorFeatureConfig c() {
        ScreenMirrorSportProto.ScreenMirrorFeatureConfig screenMirrorFeatureConfigBuild = ScreenMirrorSportProto.ScreenMirrorFeatureConfig.newBuilder().setGpsSupportOption(1).setCountdown321Option(1).setCalibrationSupportOption(1).setCalibrationDataType(ScreenMirrorSportProto.DataType.DETAIL_DISTANCE).build();
        Intrinsics.checkNotNullExpressionValue(screenMirrorFeatureConfigBuild, "build(...)");
        return screenMirrorFeatureConfigBuild;
    }

    @Nullable
    public final ScreenMirrorSportProto.DataCellArr d(@Nullable Integer floorLayers) {
        if (floorLayers == null || floorLayers.intValue() <= 0) {
            return null;
        }
        return ScreenMirrorSportProto.DataCellArr.newBuilder().addData(ScreenMirrorSportProto.DataCell.newBuilder().setDataType(ScreenMirrorSportProto.DataType.DETAIL_FLOORS).setValue(floorLayers.intValue())).build();
    }

    @Nullable
    public final ScreenMirrorSportProto.GoalConfig e(int goalType, int goalValue) {
        ScreenMirrorSportProto.DataType dataType;
        if (goalType == 0 || goalValue <= 0) {
            return null;
        }
        if (goalType == 1) {
            dataType = ScreenMirrorSportProto.DataType.DETAIL_DISTANCE;
        } else if (goalType == 2) {
            dataType = ScreenMirrorSportProto.DataType.DETAIL_SPORTS_DURATION;
        } else {
            if (goalType != 3) {
                return null;
            }
            dataType = ScreenMirrorSportProto.DataType.DETAIL_CAL;
        }
        return ScreenMirrorSportProto.GoalConfig.newBuilder().addExerciseGoals(ScreenMirrorSportProto.ExerciseGoal.newBuilder().setExerciseGoalType(ScreenMirrorSportProto.ExerciseGoalType.EXERCISE_GOAL_TYPE_ONE_TIME).setDataTypeCondition(ScreenMirrorSportProto.DataTypeCondition.newBuilder().setDataType(dataType).setThreshold(goalValue).setComparisonType(ScreenMirrorSportProto.ComparisonType.COMPARISON_TYPE_GREATER_THAN_OR_EQUAL))).build();
    }

    public final String f(boolean hasSport, ScreenMirrorSportProto.ScreenMirrorSportInfo sport, boolean hasBaseInfo, ScreenMirrorSportProto.ScreenMirrorBaseSportInfo baseInfo) {
        if (hasSport && sport.hasSportName()) {
            String sportName = sport.getSportName();
            Intrinsics.checkNotNullExpressionValue(sportName, "getSportName(...)");
            String string = StringsKt.trim((CharSequence) sportName).toString();
            if (string.length() > 0) {
                return string;
            }
        }
        if (!hasBaseInfo || !baseInfo.hasSportName()) {
            return null;
        }
        String sportName2 = baseInfo.getSportName();
        Intrinsics.checkNotNullExpressionValue(sportName2, "getSportName(...)");
        String string2 = StringsKt.trim((CharSequence) sportName2).toString();
        if (string2.length() > 0) {
            return string2;
        }
        return null;
    }

    @Nullable
    public final CastFailureReason h(int resCode) {
        if (resCode == 100000) {
            return null;
        }
        if (resCode == 100004) {
            return CastFailureReason.UNSUPPORTED;
        }
        if (resCode == 100008) {
            return CastFailureReason.ALREADY_RECORDING;
        }
        switch (resCode) {
            case SCREEN_MIRROR_RESULT_NO_PERMISSION_VALUE:
                return CastFailureReason.LACK_PERMISSION;
            case SCREEN_MIRROR_RESULT_NO_RESPONSE_VALUE:
            case SCREEN_MIRROR_RESULT_TIMEOUT_VALUE:
                break;
            case SCREEN_MIRROR_RESULT_REMOTE_REJECTED_VALUE:
                return CastFailureReason.REMOTE_REJECTED;
            default:
                switch (resCode) {
                    case 123002:
                        return CastFailureReason.ALREADY_RECORDING;
                    case 123003:
                        return CastFailureReason.IN_LOCKED;
                    case 123004:
                        return CastFailureReason.LACK_PERMISSION;
                    case 123005:
                        return CastFailureReason.LOCATION_DISABLED;
                    case 123006:
                        return CastFailureReason.UNSUPPORTED;
                    case 123007:
                        break;
                    default:
                        return CastFailureReason.UNKNOWN;
                }
        }
        return CastFailureReason.TIMEOUT;
    }

    public final int i(boolean hasBaseInfo, ScreenMirrorSportProto.ScreenMirrorBaseSportInfo baseInfo) {
        if (hasBaseInfo && baseInfo.hasFatMax()) {
            return baseInfo.getFatMax();
        }
        return 0;
    }

    public final SportCastOperateSource j(int value) {
        return value != 1 ? value != 2 ? value != 3 ? SportCastOperateSource.UNKNOWN : SportCastOperateSource.APP : SportCastOperateSource.USER : SportCastOperateSource.AUTO;
    }

    public final SportSessionSource k(ScreenMirrorSportProto.ScreenMirrorSportSource source) {
        int i = C0485a.$EnumSwitchMapping$4[source.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? SportSessionSource.UNKNOWN : SportSessionSource.WATCH : SportSessionSource.TABLET : SportSessionSource.SECONDARY_PHONE : SportSessionSource.PHONE;
    }

    public final CastEndpoint l(ScreenMirrorSportProto.ScreenMirrorSportSource source) {
        int i = C0485a.$EnumSwitchMapping$4[source.ordinal()];
        return (i == 1 || i == 2) ? CastEndpoint.PHONE : i != 3 ? CastEndpoint.NONE : CastEndpoint.TABLET;
    }

    public final int m(int sportType) {
        if (sportType == ScreenMirrorSportProto.OPPO_SPORT_TYPE.AUTO_DETECT_RUN.getNumber()) {
            return 40;
        }
        if (sportType == ScreenMirrorSportProto.OPPO_SPORT_TYPE.AUTO_DETECT_WALK.getNumber()) {
            return 41;
        }
        return sportType;
    }

    public final boolean n(ScreenMirrorSportProto.ExerciseMCUState state) {
        int i = C0485a.$EnumSwitchMapping$0[state.ordinal()];
        return i == 1 || i == 2 || i == 5 || i == 6;
    }

    public final boolean o(int sportType, boolean hasBaseInfo, int fatZonesCount) {
        return sportType != 9 && hasBaseInfo && fatZonesCount > 0;
    }

    public final long p(long timestamp) {
        return (1 > timestamp || timestamp >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) ? timestamp : timestamp * 1000;
    }

    public final EndConditionData q(ScreenMirrorSportProto.DataCell dataCell) {
        return new EndConditionData(dataCell.getDataTypeValue(), dataCell.getValue());
    }

    public final EndRejection r(ScreenMirrorSportProto.DetailReasonCode reasonCode) {
        EndConditionData endConditionDataQ;
        EndConditionData endConditionDataQ2;
        EndConditionData endConditionData;
        int errorCodeValue = reasonCode.getErrorCodeValue();
        if (errorCodeValue == 0) {
            return null;
        }
        EndDetailReason endDetailReasonA = EndDetailReason.INSTANCE.a(Integer.valueOf(errorCodeValue));
        String endTintMessage = reasonCode.getEndTintMessage();
        Intrinsics.checkNotNullExpressionValue(endTintMessage, "getEndTintMessage(...)");
        if (reasonCode.hasCurrentData()) {
            ScreenMirrorSportProto.DataCell currentData = reasonCode.getCurrentData();
            Intrinsics.checkNotNullExpressionValue(currentData, "getCurrentData(...)");
            endConditionDataQ = q(currentData);
        } else {
            endConditionDataQ = null;
        }
        if (reasonCode.hasMinSaveData()) {
            ScreenMirrorSportProto.DataCell minSaveData = reasonCode.getMinSaveData();
            Intrinsics.checkNotNullExpressionValue(minSaveData, "getMinSaveData(...)");
            endConditionData = endConditionDataQ;
            endConditionDataQ2 = q(minSaveData);
        } else {
            EndConditionData endConditionData2 = endConditionDataQ;
            endConditionDataQ2 = null;
            endConditionData = endConditionData2;
        }
        return new EndRejection(errorCodeValue, endDetailReasonA, endTintMessage, endConditionData, endConditionDataQ2);
    }

    @NotNull
    public final V1CommandResult s(@NotNull ScreenMirrorSportProto.ExerciseControlResponse res) {
        Intrinsics.checkNotNullParameter(res, "res");
        return new V1CommandResult(res.getResultCodeValue(), null, null, null, 14, null);
    }

    @Nullable
    public final Long t(@NotNull ScreenMirrorSportProto.ScreenMirrorDataSync sync) {
        ScreenMirrorSportProto.DataMultiCell dataMultiCellPrevious;
        List<Integer> valueList;
        Intrinsics.checkNotNullParameter(sync, "sync");
        if (!sync.hasMultiData()) {
            return null;
        }
        List<ScreenMirrorSportProto.DataMultiCell> dataList = sync.getMultiData().getDataList();
        Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
        ListIterator<ScreenMirrorSportProto.DataMultiCell> listIterator = dataList.listIterator(dataList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                dataMultiCellPrevious = null;
                break;
            }
            dataMultiCellPrevious = listIterator.previous();
            if (dataMultiCellPrevious.getDataTypeValue() == ScreenMirrorSportProto.DataType.DETAIL_SEQUENCE.getNumber()) {
                break;
            }
        }
        ScreenMirrorSportProto.DataMultiCell dataMultiCell = dataMultiCellPrevious;
        if (dataMultiCell != null && (valueList = dataMultiCell.getValueList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : valueList) {
                if (((Integer) obj).intValue() >= 0) {
                    arrayList.add(obj);
                }
            }
            if (((Integer) CollectionsKt.maxOrNull((Iterable) arrayList)) != null) {
                return Long.valueOf(r3.intValue());
            }
        }
        return null;
    }

    @Nullable
    public final CastTrackBatch u(@NotNull ScreenMirrorSportProto.ScreenMirrorDataSync sync) {
        Intrinsics.checkNotNullParameter(sync, "sync");
        if (!sync.hasMultiData()) {
            return null;
        }
        ScreenMirrorSportProto.DataMultiCellArr multiData = sync.getMultiData();
        Intrinsics.checkNotNull(multiData);
        List<CastTrackPoint> listM = M(multiData);
        if (listM.isEmpty()) {
            return null;
        }
        return new CastTrackBatch(listM, true);
    }

    @NotNull
    public final V1CommandResult v(@NotNull ScreenMirrorSportProto.ExerciseEndResponse res) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (!res.hasReasonCode()) {
            return new V1CommandResult(res.getResultCodeValue(), null, null, null, 14, null);
        }
        ScreenMirrorSportProto.DetailReasonCode reasonCode = res.getReasonCode();
        Intrinsics.checkNotNullExpressionValue(reasonCode, "getReasonCode(...)");
        return new V1CommandResult(res.getResultCodeValue(), Integer.valueOf(res.getReasonCode().getErrorCodeValue()), EndDetailReason.INSTANCE.a(Integer.valueOf(res.getReasonCode().getErrorCodeValue())), r(reasonCode));
    }

    public final SportCastFatBurnZone w(ScreenMirrorSportProto.ScreenMirrorZoneRange zone) {
        int zoneId = zone.getZoneId();
        return new SportCastFatBurnZone(zoneId != 1 ? zoneId != 2 ? zoneId != 3 ? FatBurnZoneType.UNKNOWN : FatBurnZoneType.ABOVE : FatBurnZoneType.OPTIMAL : FatBurnZoneType.BELOW, zone.getLower(), zone.getUpper());
    }

    public final SportCastFeatureConfig x(ScreenMirrorSportProto.ScreenMirrorFeatureConfig config) {
        return new SportCastFeatureConfig(config.getGpsSupportOption(), config.getCountdown321Option(), config.getCalibrationSupportOption(), config.hasCalibrationDataType() ? Integer.valueOf(config.getCalibrationDataTypeValue()) : null, config.getHrZonesVersion());
    }

    public final SportCastGoal y(ScreenMirrorSportProto.GoalConfig goalConfig) {
        List<ScreenMirrorSportProto.ExerciseGoal> exerciseGoalsList = goalConfig.getExerciseGoalsList();
        Intrinsics.checkNotNullExpressionValue(exerciseGoalsList, "getExerciseGoalsList(...)");
        ScreenMirrorSportProto.ExerciseGoal exerciseGoal = (ScreenMirrorSportProto.ExerciseGoal) CollectionsKt.firstOrNull((List) exerciseGoalsList);
        if (exerciseGoal == null) {
            return null;
        }
        ScreenMirrorSportProto.DataTypeCondition dataTypeCondition = exerciseGoal.getDataTypeCondition();
        ScreenMirrorSportProto.DataType dataType = dataTypeCondition.getDataType();
        int i = dataType == null ? -1 : C0485a.$EnumSwitchMapping$5[dataType.ordinal()];
        return new SportCastGoal(i != 1 ? i != 2 ? (i == 3 || i == 4 || i == 5) ? CastGoalType.CALORIE : CastGoalType.NONE : CastGoalType.DURATION : CastGoalType.DISTANCE, dataTypeCondition.getThreshold(), 0);
    }

    @NotNull
    public final GoalRemindSnapshot z(@NotNull ScreenMirrorSportProto.ScreenMirrorGoalRemindNotify notify) {
        Map mapEmptyMap;
        List<ScreenMirrorSportProto.DataCell> dataList;
        Intrinsics.checkNotNullParameter(notify, "notify");
        int iM = m(notify.getSport().getSportTypeValue());
        ScreenMirrorSportProto.ScreenMirrorGoalRemindType remindType = notify.getRemindType();
        int i = remindType == null ? -1 : C0485a.$EnumSwitchMapping$3[remindType.ordinal()];
        GoalRemindType goalRemindType = i != 1 ? i != 2 ? GoalRemindType.UNKNOWN : GoalRemindType.COMPLETE_GOAL : GoalRemindType.HALF_GOAL;
        ScreenMirrorSportProto.DataCellArr data = notify.getData();
        if (data == null || (dataList = data.getDataList()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            List<ScreenMirrorSportProto.DataCell> list = dataList;
            mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (ScreenMirrorSportProto.DataCell dataCell : list) {
                Pair pair = TuplesKt.to(Integer.valueOf(dataCell.getDataTypeValue()), Integer.valueOf(dataCell.getValue()));
                mapEmptyMap.put(pair.getFirst(), pair.getSecond());
            }
        }
        return new GoalRemindSnapshot(iM, goalRemindType, mapEmptyMap);
    }
}
