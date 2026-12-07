package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.sports.cast.watch.protocol.StatsRecordAssembleError;
import com.heytap.sports.cast.watch.protocol.StatsRecordCompletion;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.StatsRecordAssembleResult;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u000235B;\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J)\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#J/\u0010*\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b0\u0010/J\u001f\u00101\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b1\u00102R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R0\u0010=\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0:j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c`;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010<¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/d3k;", "", "Lkotlin/Function0;", "Ljava/io/File;", "cacheDirProvider", "", "clockMs", "", "maxRecordBytes", "sessionTimeoutMs", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;IJ)V", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStatsData;", "stats", "Lcom/oplus/aiunit/vision/y6l;", "f", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStatsData;)Lcom/oplus/aiunit/vision/y6l;", "g", "", "bytes", "correctIndex", "n", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStatsData;[BI)Lcom/oplus/aiunit/vision/y6l;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStatsData;[B)Lcom/oplus/aiunit/vision/y6l;", "sessionId", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStatsData;[BJ)Lcom/oplus/aiunit/vision/y6l;", "Lcom/oplus/aiunit/vision/d3k$a;", "session", "", "shouldSave", "e", "(Lcom/oplus/aiunit/vision/d3k$a;Z)Lcom/oplus/aiunit/vision/y6l;", "j", "(Lcom/oplus/aiunit/vision/d3k$a;)Lcom/oplus/aiunit/vision/y6l;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorResultCode;", "resultCode", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorReceiveState;", "state", "Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;", StravaActivity.ERROR, CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/d3k$a;Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorResultCode;Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorReceiveState;Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;)Lcom/oplus/aiunit/vision/y6l;", "nowMs", "", "k", "(J)V", CmcdData.STREAM_TYPE_LIVE, "o", "(Lcom/oplus/aiunit/vision/d3k$a;[B)Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function0;", "b", "c", "I", "d", "J", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "sessions", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastStatsRecordAssembler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastStatsRecordAssembler.kt\ncom/heytap/sports/cast/watch/protocol/SportCastStatsRecordAssembler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,461:1\n1#2:462\n382#3,7:463\n774#4:470\n865#4,2:471\n1563#4:473\n1634#4,3:474\n1869#4,2:477\n1788#4,4:479\n*S KotlinDebug\n*F\n+ 1 SportCastStatsRecordAssembler.kt\ncom/heytap/sports/cast/watch/protocol/SportCastStatsRecordAssembler\n*L\n160#1:463,7\n303#1:470\n303#1:471,2\n304#1:473\n304#1:474,3\n305#1:477,2\n309#1:479,4\n*E\n"})
/* loaded from: classes7.dex */
public final class d3k {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<File> cacheDirProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Long> clockMs;

    /* renamed from: c, reason: from kotlin metadata */
    public final int maxRecordBytes;

    /* renamed from: d, reason: from kotlin metadata */
    public final long sessionTimeoutMs;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<Long, AssemblySession> sessions;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/d3k$b;", "", "<init>", "()V", "", "bytes", "", "e", "([B)I", "index", Name.LENGTH, "d", "(II)I", "", "c", "()J", "", "CACHE_DIR_NAME", "Ljava/lang/String;", "MAX_CHUNK_BYTES", "I", "DEFAULT_MAX_RECORD_BYTES", "DEFAULT_SESSION_TIMEOUT_MS", "J", "UINT32_MAX", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportCastStatsRecordAssembler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastStatsRecordAssembler.kt\ncom/heytap/sports/cast/watch/protocol/SportCastStatsRecordAssembler$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,461:1\n13479#2,2:462\n*S KotlinDebug\n*F\n+ 1 SportCastStatsRecordAssembler.kt\ncom/heytap/sports/cast/watch/protocol/SportCastStatsRecordAssembler$Companion\n*L\n367#1:462,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.d3k$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long c() {
            try {
                return SystemClock.elapsedRealtime();
            } catch (RuntimeException unused) {
                return System.nanoTime() / 1000000;
            }
        }

        public final int d(int index, int length) {
            return (int) RangesKt.coerceIn(index + length, 0L, 4294967295L);
        }

        public final int e(@NotNull byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            int i = 65535;
            for (byte b : bytes) {
                int i2 = (((i << 8) | (i >>> 8)) & 65535) ^ (b & 255);
                int i3 = i2 ^ ((i2 & 255) >>> 4);
                int i4 = i3 ^ (i3 << 12);
                i = (i4 ^ ((i4 & 255) << 5)) & 65535;
            }
            return i & 65535;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d3k(@NotNull Function0<? extends File> cacheDirProvider, @NotNull Function0<Long> clockMs, int i, long j) {
        Intrinsics.checkNotNullParameter(cacheDirProvider, "cacheDirProvider");
        Intrinsics.checkNotNullParameter(clockMs, "clockMs");
        this.cacheDirProvider = cacheDirProvider;
        this.clockMs = clockMs;
        this.maxRecordBytes = i;
        this.sessionTimeoutMs = j;
        this.sessions = new LinkedHashMap<>();
    }

    public static final File c() {
        File file;
        Context contextA = jf8.a();
        if (contextA == null || (file = contextA.getCacheDir()) == null) {
            String property = System.getProperty("java.io.tmpdir");
            if (property == null) {
                property = ".";
            }
            file = new File(property);
        }
        return new File(file, "sport_cast_stats_records");
    }

    public static final long d() {
        return INSTANCE.c();
    }

    public final StatsRecordAssembleResult e(AssemblySession session, boolean shouldSave) {
        session.i(true);
        if (!shouldSave) {
            return StatsRecordAssembleResult.Companion.b(StatsRecordAssembleResult.INSTANCE, session.getCorrectIndex(), null, true, StatsRecordCompletion.NO_RECORD, false, 18, null);
        }
        byte[] bArrA = session.a();
        try {
            return StatsRecordAssembleResult.Companion.b(StatsRecordAssembleResult.INSTANCE, session.getCorrectIndex(), new AssembledSportRecord(o(session, bArrA), bArrA.length, INSTANCE.e(bArrA)), true, StatsRecordCompletion.RECORD_FILE, false, 16, null);
        } catch (Exception unused) {
            return m(session, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_DATA_CLEARED, StatsRecordAssembleError.CACHE_WRITE_FAILED);
        }
    }

    @NotNull
    public final synchronized StatsRecordAssembleResult f(@NotNull ScreenMirrorSportProto.ExerciseStatsData stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        k(this.clockMs.invoke().longValue());
        long sessionId = stats.getHeader().getSessionId() & 4294967295L;
        if (sessionId == 0) {
            return StatsRecordAssembleResult.INSTANCE.d(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_INDEX_ERROR, 0, StatsRecordAssembleError.INVALID_SESSION_ID);
        }
        byte[] byteArray = stats.getData().toByteArray();
        if (stats.getStageValue() == 1) {
            Intrinsics.checkNotNull(byteArray);
            return i(stats, byteArray);
        }
        if (stats.getStageValue() != 2) {
            return StatsRecordAssembleResult.INSTANCE.d(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_UNSUPPORTED, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_UNSUPPORTED, 0, StatsRecordAssembleError.UNSUPPORTED_STAGE);
        }
        AssemblySession assemblySession = this.sessions.get(Long.valueOf(sessionId));
        if (assemblySession == null && stats.getIndex() != 0) {
            return StatsRecordAssembleResult.INSTANCE.c(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_INDEX_ERROR, 0, StatsRecordAssembleError.UNEXPECTED_INDEX);
        }
        int correctIndex = assemblySession != null ? assemblySession.getCorrectIndex() : 0;
        Intrinsics.checkNotNull(byteArray);
        StatsRecordAssembleResult statsRecordAssembleResultN = n(stats, byteArray, correctIndex);
        if (statsRecordAssembleResultN != null) {
            return statsRecordAssembleResultN;
        }
        return h(stats, byteArray, sessionId);
    }

    @Nullable
    public final synchronized StatsRecordAssembleResult g(@NotNull ScreenMirrorSportProto.ExerciseStatsData stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        long jLongValue = this.clockMs.invoke().longValue();
        k(jLongValue);
        long sessionId = stats.getHeader().getSessionId() & 4294967295L;
        if (sessionId == 0) {
            return null;
        }
        AssemblySession assemblySession = this.sessions.get(Long.valueOf(sessionId));
        if (assemblySession != null) {
            if (!assemblySession.getCompleted()) {
                assemblySession = null;
            }
            if (assemblySession != null) {
                if (stats.getStageValue() == 2 && stats.getDataStatusValue() == 1) {
                    byte[] completedFrame = assemblySession.getCompletedFrame();
                    if (completedFrame == null) {
                        return null;
                    }
                    if (!Arrays.equals(completedFrame, stats.toByteArray())) {
                        return null;
                    }
                    assemblySession.l(jLongValue);
                    return StatsRecordAssembleResult.Companion.b(StatsRecordAssembleResult.INSTANCE, assemblySession.getCorrectIndex(), null, true, null, false, 10, null);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final StatsRecordAssembleResult h(ScreenMirrorSportProto.ExerciseStatsData stats, byte[] bytes, long sessionId) {
        boolean z;
        LinkedHashMap<Long, AssemblySession> linkedHashMap = this.sessions;
        Long lValueOf = Long.valueOf(sessionId);
        AssemblySession assemblySession = linkedHashMap.get(lValueOf);
        if (assemblySession == null) {
            AssemblySession assemblySession2 = new AssemblySession(sessionId, null, null, 0, 0, false, this.clockMs.invoke().longValue(), 62, null);
            linkedHashMap.put(lValueOf, assemblySession2);
            assemblySession = assemblySession2;
        }
        AssemblySession assemblySession3 = assemblySession;
        assemblySession3.l(this.clockMs.invoke().longValue());
        int saveTypeValue = stats.getSaveTypeValue();
        if (saveTypeValue == 1) {
            z = false;
        } else {
            if (saveTypeValue != 2) {
                if (saveTypeValue != 3) {
                    return m(assemblySession3, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_UNSUPPORTED, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_UNSUPPORTED, StatsRecordAssembleError.UNSUPPORTED_SAVE_TYPE);
                }
                if (!(bytes.length == 0) || assemblySession3.getTotalBytes() > 0) {
                }
            }
            z = true;
        }
        if (z && bytes.length == 0) {
            return StatsRecordAssembleResult.INSTANCE.c(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_LENGTH_ERROR, assemblySession3.getCorrectIndex(), StatsRecordAssembleError.EMPTY_SAVE_DATA);
        }
        if (!z) {
            if (!(bytes.length == 0)) {
                return m(assemblySession3, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_UNSUPPORTED, StatsRecordAssembleError.UNEXPECTED_NOT_SAVE_DATA);
            }
        }
        boolean z2 = stats.getDataStatusValue() == 1;
        byte[] bArr = assemblySession3.b().get(Integer.valueOf(stats.getIndex()));
        if (bArr != null) {
            if (!Arrays.equals(bArr, bytes)) {
                return j(assemblySession3);
            }
            if (!z2 || assemblySession3.getCompleted()) {
                return StatsRecordAssembleResult.Companion.b(StatsRecordAssembleResult.INSTANCE, assemblySession3.getCorrectIndex(), null, assemblySession3.getCompleted(), (!assemblySession3.getCompleted() || z) ? StatsRecordCompletion.NONE : StatsRecordCompletion.NO_RECORD, false, 2, null);
            }
            assemblySession3.j(stats.toByteArray());
            return e(assemblySession3, z);
        }
        boolean z3 = z;
        if (assemblySession3.getCompleted() || stats.getIndex() != assemblySession3.getCorrectIndex()) {
            return j(assemblySession3);
        }
        if (assemblySession3.getTotalBytes() + bytes.length > this.maxRecordBytes) {
            return m(assemblySession3, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_DATA_CLEARED, StatsRecordAssembleError.SIZE_EXCEEDED);
        }
        assemblySession3.b().put(Integer.valueOf(stats.getIndex()), bytes);
        assemblySession3.m(assemblySession3.getTotalBytes() + bytes.length);
        assemblySession3.k(INSTANCE.d(stats.getIndex(), stats.getLength()));
        if (!z2) {
            return StatsRecordAssembleResult.Companion.b(StatsRecordAssembleResult.INSTANCE, assemblySession3.getCorrectIndex(), null, false, null, false, 30, null);
        }
        assemblySession3.j(stats.toByteArray());
        return e(assemblySession3, z3);
    }

    public final StatsRecordAssembleResult i(ScreenMirrorSportProto.ExerciseStatsData stats, byte[] bytes) {
        StatsRecordAssembleResult statsRecordAssembleResultN = n(stats, bytes, 0);
        if (statsRecordAssembleResultN != null) {
            return statsRecordAssembleResultN;
        }
        try {
            ScreenMirrorSportProto.DataCellArr.parseFrom(bytes);
            return StatsRecordAssembleResult.Companion.b(StatsRecordAssembleResult.INSTANCE, INSTANCE.d(stats.getIndex(), stats.getLength()), null, stats.getDataStatusValue() == 1, null, false, 26, null);
        } catch (InvalidProtocolBufferException unused) {
            return StatsRecordAssembleResult.INSTANCE.d(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_UNSUPPORTED, stats.getIndex(), StatsRecordAssembleError.PRE_END_PARSE_FAILED);
        }
    }

    public final StatsRecordAssembleResult j(AssemblySession session) {
        return StatsRecordAssembleResult.INSTANCE.c(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_INDEX_ERROR, session.getCorrectIndex(), StatsRecordAssembleError.UNEXPECTED_INDEX);
    }

    public final void k(long nowMs) {
        Collection<AssemblySession> collectionValues = this.sessions.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (nowMs - ((AssemblySession) obj).getLastUpdatedMs() > this.sessionTimeoutMs) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((AssemblySession) it.next()).getSessionId()));
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            l(((Number) it2.next()).longValue());
        }
    }

    public final void l(long sessionId) {
        this.sessions.remove(Long.valueOf(sessionId));
    }

    public final StatsRecordAssembleResult m(AssemblySession session, ScreenMirrorSportProto.ScreenMirrorResultCode resultCode, ScreenMirrorSportProto.ScreenMirrorReceiveState state, StatsRecordAssembleError error) {
        l(session.getSessionId());
        return StatsRecordAssembleResult.INSTANCE.d(resultCode, state, 0, error);
    }

    public final StatsRecordAssembleResult n(ScreenMirrorSportProto.ExerciseStatsData stats, byte[] bytes, int correctIndex) {
        if (stats.getLength() != bytes.length || bytes.length > 15360) {
            return StatsRecordAssembleResult.INSTANCE.c(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_LENGTH_ERROR, correctIndex, bytes.length > 15360 ? StatsRecordAssembleError.CHUNK_TOO_LARGE : StatsRecordAssembleError.LENGTH_MISMATCH);
        }
        if ((bytes.length != 0 || stats.getSaveTypeValue() == 2) && INSTANCE.e(bytes) != stats.getCrc16()) {
            return StatsRecordAssembleResult.INSTANCE.c(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_CRC_ERROR, correctIndex, StatsRecordAssembleError.CRC_MISMATCH);
        }
        return null;
    }

    public final File o(AssemblySession session, byte[] bytes) {
        File fileInvoke = this.cacheDirProvider.invoke();
        if (!fileInvoke.exists() && !fileInvoke.mkdirs()) {
            throw new IllegalStateException("unable to create sport record cache directory");
        }
        if (!fileInvoke.isDirectory()) {
            throw new IllegalStateException("sport record cache path is not a directory");
        }
        File file = new File(fileInvoke, "sport_cast_session_" + session.getSessionId() + ".sprt");
        File file2 = new File(fileInvoke, file.getName() + ".tmp");
        FilesKt.writeBytes(file2, bytes);
        if (file2.renameTo(file)) {
            return file;
        }
        file2.delete();
        throw new IllegalStateException("unable to atomically publish sport record cache");
    }

    public /* synthetic */ d3k(Function0 function0, Function0 function02, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new Function0() { // from class: com.oplus.aiunit.vision.b3k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return d3k.c();
            }
        } : function0, (i2 & 2) != 0 ? new Function0() { // from class: com.oplus.aiunit.vision.c3k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(d3k.d());
            }
        } : function02, (i2 & 4) != 0 ? 4194304 : i, (i2 & 8) != 0 ? 60000L : j);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b \b\u0082\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010$R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010%\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010(R\"\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010%\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010(R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b \u0010-\"\u0004\b.\u0010/R\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b+\u0010\u001c\"\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/d3k$a;", "", "", "sessionId", "Ljava/util/TreeMap;", "", "", "chunks", "completedFrame", "totalBytes", "correctIndex", "", "completed", "lastUpdatedMs", "<init>", "(JLjava/util/TreeMap;[BIIZJ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "J", "g", "()J", "b", "Ljava/util/TreeMap;", "()Ljava/util/TreeMap;", "c", "[B", "d", "j", "([B)V", "I", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_MANIFEST, "(I)V", "e", "k", "f", "Z", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Z)V", CmcdData.STREAM_TYPE_LIVE, "(J)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportCastStatsRecordAssembler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastStatsRecordAssembler.kt\ncom/heytap/sports/cast/watch/protocol/SportCastStatsRecordAssembler$AssemblySession\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,461:1\n1869#2,2:462\n*S KotlinDebug\n*F\n+ 1 SportCastStatsRecordAssembler.kt\ncom/heytap/sports/cast/watch/protocol/SportCastStatsRecordAssembler$AssemblySession\n*L\n341#1:462,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.d3k$a, reason: from toString */
    public static final /* data */ class AssemblySession {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long sessionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TreeMap<Integer, byte[]> chunks;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public byte[] completedFrame;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public int totalBytes;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public int correctIndex;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public boolean completed;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public long lastUpdatedMs;

        public AssemblySession(long j, @NotNull TreeMap<Integer, byte[]> chunks, @Nullable byte[] bArr, int i, int i2, boolean z, long j2) {
            Intrinsics.checkNotNullParameter(chunks, "chunks");
            this.sessionId = j;
            this.chunks = chunks;
            this.completedFrame = bArr;
            this.totalBytes = i;
            this.correctIndex = i2;
            this.completed = z;
            this.lastUpdatedMs = j2;
        }

        @NotNull
        public final byte[] a() {
            byte[] bArr = new byte[this.totalBytes];
            Collection<byte[]> collectionValues = this.chunks.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            int length = 0;
            for (byte[] bArr2 : collectionValues) {
                Intrinsics.checkNotNull(bArr2);
                ArraysKt.copyInto$default(bArr2, bArr, length, 0, 0, 12, (Object) null);
                length += bArr2.length;
            }
            return bArr;
        }

        @NotNull
        public final TreeMap<Integer, byte[]> b() {
            return this.chunks;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getCompleted() {
            return this.completed;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final byte[] getCompletedFrame() {
            return this.completedFrame;
        }

        /* renamed from: e, reason: from getter */
        public final int getCorrectIndex() {
            return this.correctIndex;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssemblySession)) {
                return false;
            }
            AssemblySession assemblySession = (AssemblySession) other;
            return this.sessionId == assemblySession.sessionId && Intrinsics.areEqual(this.chunks, assemblySession.chunks) && Intrinsics.areEqual(this.completedFrame, assemblySession.completedFrame) && this.totalBytes == assemblySession.totalBytes && this.correctIndex == assemblySession.correctIndex && this.completed == assemblySession.completed && this.lastUpdatedMs == assemblySession.lastUpdatedMs;
        }

        /* renamed from: f, reason: from getter */
        public final long getLastUpdatedMs() {
            return this.lastUpdatedMs;
        }

        /* renamed from: g, reason: from getter */
        public final long getSessionId() {
            return this.sessionId;
        }

        /* renamed from: h, reason: from getter */
        public final int getTotalBytes() {
            return this.totalBytes;
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.sessionId) * 31) + this.chunks.hashCode()) * 31;
            byte[] bArr = this.completedFrame;
            return ((((((((iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31) + Integer.hashCode(this.totalBytes)) * 31) + Integer.hashCode(this.correctIndex)) * 31) + Boolean.hashCode(this.completed)) * 31) + Long.hashCode(this.lastUpdatedMs);
        }

        public final void i(boolean z) {
            this.completed = z;
        }

        public final void j(@Nullable byte[] bArr) {
            this.completedFrame = bArr;
        }

        public final void k(int i) {
            this.correctIndex = i;
        }

        public final void l(long j) {
            this.lastUpdatedMs = j;
        }

        public final void m(int i) {
            this.totalBytes = i;
        }

        @NotNull
        public String toString() {
            return "AssemblySession(sessionId=" + this.sessionId + ", chunks=" + this.chunks + ", completedFrame=" + Arrays.toString(this.completedFrame) + ", totalBytes=" + this.totalBytes + ", correctIndex=" + this.correctIndex + ", completed=" + this.completed + ", lastUpdatedMs=" + this.lastUpdatedMs + ")";
        }

        public /* synthetic */ AssemblySession(long j, TreeMap treeMap, byte[] bArr, int i, int i2, boolean z, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, (i3 & 2) != 0 ? new TreeMap() : treeMap, (i3 & 4) != 0 ? null : bArr, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? false : z, j2);
        }
    }
}
