package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/txk;", "", "<init>", "()V", "", "bytes", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseSampleData;", "e", "([B)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseSampleData;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorDataSync;", "b", "([B)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorDataSync;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorStatusNotify;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([B)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorStatusNotify;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStatsData;", CmcdData.STREAMING_FORMAT_HLS, "([B)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStatsData;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorGoalRemindNotify;", "d", "([B)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorGoalRemindNotify;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseControlResponse;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseControlResponse;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseEndResponse;", "c", "([B)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseEndResponse;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStateResponse;", "g", "([B)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStateResponse;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$StartExerciseResponse;", "f", "([B)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$StartExerciseResponse;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class txk {

    @NotNull
    public static final txk a = new txk();

    @NotNull
    public final ScreenMirrorSportProto.ExerciseControlResponse a(@NotNull byte[] bytes) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ScreenMirrorSportProto.ExerciseControlResponse from = ScreenMirrorSportProto.ExerciseControlResponse.parseFrom(bytes);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }

    @NotNull
    public final ScreenMirrorSportProto.ScreenMirrorDataSync b(@NotNull byte[] bytes) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ScreenMirrorSportProto.ScreenMirrorDataSync from = ScreenMirrorSportProto.ScreenMirrorDataSync.parseFrom(bytes);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }

    @NotNull
    public final ScreenMirrorSportProto.ExerciseEndResponse c(@NotNull byte[] bytes) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ScreenMirrorSportProto.ExerciseEndResponse from = ScreenMirrorSportProto.ExerciseEndResponse.parseFrom(bytes);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }

    @NotNull
    public final ScreenMirrorSportProto.ScreenMirrorGoalRemindNotify d(@NotNull byte[] bytes) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ScreenMirrorSportProto.ScreenMirrorGoalRemindNotify from = ScreenMirrorSportProto.ScreenMirrorGoalRemindNotify.parseFrom(bytes);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }

    @NotNull
    public final ScreenMirrorSportProto.ExerciseSampleData e(@NotNull byte[] bytes) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ScreenMirrorSportProto.ExerciseSampleData from = ScreenMirrorSportProto.ExerciseSampleData.parseFrom(bytes);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }

    @NotNull
    public final ScreenMirrorSportProto.StartExerciseResponse f(@NotNull byte[] bytes) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ScreenMirrorSportProto.StartExerciseResponse from = ScreenMirrorSportProto.StartExerciseResponse.parseFrom(bytes);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }

    @NotNull
    public final ScreenMirrorSportProto.ExerciseStateResponse g(@NotNull byte[] bytes) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ScreenMirrorSportProto.ExerciseStateResponse from = ScreenMirrorSportProto.ExerciseStateResponse.parseFrom(bytes);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }

    @NotNull
    public final ScreenMirrorSportProto.ExerciseStatsData h(@NotNull byte[] bytes) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ScreenMirrorSportProto.ExerciseStatsData from = ScreenMirrorSportProto.ExerciseStatsData.parseFrom(bytes);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }

    @NotNull
    public final ScreenMirrorSportProto.ScreenMirrorStatusNotify i(@NotNull byte[] bytes) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ScreenMirrorSportProto.ScreenMirrorStatusNotify from = ScreenMirrorSportProto.ScreenMirrorStatusNotify.parseFrom(bytes);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }
}
