package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.realtime.SportEndConfirmationState;
import com.heytap.sports.cast.watch.protocol.EndConfirmDecision;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0003R$\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/u8k;", "", "<init>", "()V", "", "sessionId", "", "g", "(J)Z", "Lcom/heytap/sports/cast/watch/protocol/EndConfirmDecision;", "decision", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/watch/protocol/EndConfirmDecision;)Z", "success", "f", "(Z)Z", "e", "", CmcdData.STREAMING_FORMAT_HLS, "b", "Lcom/heytap/sports/cast/realtime/SportEndConfirmationState;", "value", "Lcom/heytap/sports/cast/realtime/SportEndConfirmationState;", "d", "()Lcom/heytap/sports/cast/realtime/SportEndConfirmationState;", "state", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class u8k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public SportEndConfirmationState state = SportEndConfirmationState.IDLE;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Long sessionId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EndConfirmDecision.values().length];
            try {
                iArr[EndConfirmDecision.CONTINUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EndConfirmDecision.END_WITHOUT_SAVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean a(@NotNull EndConfirmDecision decision) {
        SportEndConfirmationState sportEndConfirmationState;
        Intrinsics.checkNotNullParameter(decision, "decision");
        if (this.state != SportEndConfirmationState.PENDING) {
            return false;
        }
        int i = a.$EnumSwitchMapping$0[decision.ordinal()];
        if (i == 1) {
            sportEndConfirmationState = SportEndConfirmationState.RESOLVING_CONTINUE;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            sportEndConfirmationState = SportEndConfirmationState.RESOLVING_END;
        }
        this.state = sportEndConfirmationState;
        return true;
    }

    public final void b() {
        this.sessionId = null;
        this.state = SportEndConfirmationState.IDLE;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Long getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SportEndConfirmationState getState() {
        return this.state;
    }

    public final boolean e(long sessionId) {
        Long l = this.sessionId;
        return l != null && l.longValue() == sessionId;
    }

    public final boolean f(boolean success) {
        SportEndConfirmationState sportEndConfirmationState;
        SportEndConfirmationState sportEndConfirmationState2 = this.state;
        if (sportEndConfirmationState2 != SportEndConfirmationState.RESOLVING_CONTINUE && sportEndConfirmationState2 != SportEndConfirmationState.RESOLVING_END) {
            return false;
        }
        if (success) {
            this.sessionId = null;
            sportEndConfirmationState = SportEndConfirmationState.IDLE;
        } else {
            sportEndConfirmationState = SportEndConfirmationState.PENDING;
        }
        this.state = sportEndConfirmationState;
        return !success;
    }

    public final boolean g(long sessionId) {
        if (sessionId == 0) {
            return false;
        }
        Long l = this.sessionId;
        if (l != null && l.longValue() == sessionId && this.state != SportEndConfirmationState.IDLE) {
            return false;
        }
        this.sessionId = Long.valueOf(sessionId);
        this.state = SportEndConfirmationState.PENDING;
        return true;
    }

    public final void h() {
        this.sessionId = null;
        this.state = SportEndConfirmationState.IDLE;
    }
}
