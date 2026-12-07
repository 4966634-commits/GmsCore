package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.CastFailureReason;
import com.heytap.sports.cast.watch.reverse.ReverseStartFailureAction;
import com.heytap.sports.cast.watch.reverse.ReverseStartFailureKind;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/w3h;", "", "<init>", "()V", "Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;", "reason", "Lcom/oplus/aiunit/vision/v3h;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;)Lcom/oplus/aiunit/vision/v3h;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class w3h {

    @NotNull
    public static final w3h a = new w3h();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CastFailureReason.values().length];
            try {
                iArr[CastFailureReason.ALREADY_RECORDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CastFailureReason.UNSUPPORTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CastFailureReason.IN_LOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CastFailureReason.LACK_PERMISSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CastFailureReason.LOCATION_DISABLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CastFailureReason.TIMEOUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CastFailureReason.REMOTE_REJECTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CastFailureReason.UNKNOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final ReverseStartFailureDecision a(@NotNull CastFailureReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        switch (a.$EnumSwitchMapping$0[reason.ordinal()]) {
            case 1:
                return new ReverseStartFailureDecision(ReverseStartFailureKind.WATCH_ALREADY_RECORDING, CollectionsKt.listOf(ReverseStartFailureAction.CLOSE), true);
            case 2:
                return new ReverseStartFailureDecision(ReverseStartFailureKind.UNSUPPORTED_LINKAGE, CollectionsKt.listOf((Object[]) new ReverseStartFailureAction[]{ReverseStartFailureAction.CLOSE, ReverseStartFailureAction.SHOW_BASELINE_DEVICE_PICKER}), true);
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return new ReverseStartFailureDecision(ReverseStartFailureKind.RETRYABLE_ON_PHONE, CollectionsKt.listOf((Object[]) new ReverseStartFailureAction[]{ReverseStartFailureAction.CLOSE, ReverseStartFailureAction.START_ON_PHONE_ONLY}), true);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
