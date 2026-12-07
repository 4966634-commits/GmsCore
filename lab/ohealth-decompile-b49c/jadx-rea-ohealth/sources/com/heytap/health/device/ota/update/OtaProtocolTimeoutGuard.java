package com.heytap.health.device.ota.update;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/device/ota/update/OtaProtocolTimeoutGuard;", "", "<init>", "()V", "", "nowElapsed", "intervalMs", "", "remainingAttempts", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJI)V", "Lcom/heytap/health/device/ota/update/OtaProtocolTimeoutGuard$Decision;", "c", "(J)Lcom/heytap/health/device/ota/update/OtaProtocolTimeoutGuard$Decision;", "b", "", "Z", "armed", "J", "attemptStartElapsed", "expectedElapsed", "d", "e", "I", "f", "Decision", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OtaProtocolTimeoutGuard {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean armed;

    /* renamed from: b, reason: from kotlin metadata */
    public long attemptStartElapsed;

    /* renamed from: c, reason: from kotlin metadata */
    public long expectedElapsed;

    /* renamed from: d, reason: from kotlin metadata */
    public long intervalMs;

    /* renamed from: e, reason: from kotlin metadata */
    public int remainingAttempts;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/device/ota/update/OtaProtocolTimeoutGuard$Decision;", "", "<init>", "(Ljava/lang/String;I)V", "IGNORE", "ON_TIME", "FAIL_BUDGET_EXCEEDED", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Decision {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Decision[] $VALUES;
        public static final Decision IGNORE = new Decision("IGNORE", 0);
        public static final Decision ON_TIME = new Decision("ON_TIME", 1);
        public static final Decision FAIL_BUDGET_EXCEEDED = new Decision("FAIL_BUDGET_EXCEEDED", 2);

        private static final /* synthetic */ Decision[] $values() {
            return new Decision[]{IGNORE, ON_TIME, FAIL_BUDGET_EXCEEDED};
        }

        static {
            Decision[] decisionArr$values = $values();
            $VALUES = decisionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(decisionArr$values);
        }

        private Decision(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Decision> getEntries() {
            return $ENTRIES;
        }

        public static Decision valueOf(String str) {
            return (Decision) Enum.valueOf(Decision.class, str);
        }

        public static Decision[] values() {
            return (Decision[]) $VALUES.clone();
        }
    }

    public final synchronized void a(long nowElapsed, long intervalMs, int remainingAttempts) {
        this.intervalMs = intervalMs;
        this.remainingAttempts = remainingAttempts;
        this.attemptStartElapsed = nowElapsed;
        this.expectedElapsed = nowElapsed + intervalMs;
        this.armed = true;
    }

    public final synchronized void b() {
        this.armed = false;
        this.attemptStartElapsed = 0L;
        this.expectedElapsed = 0L;
        this.intervalMs = 0L;
        this.remainingAttempts = 0;
    }

    @NotNull
    public final synchronized Decision c(long nowElapsed) {
        if (!this.armed) {
            return Decision.IGNORE;
        }
        long j = this.intervalMs * this.remainingAttempts;
        if (nowElapsed < this.expectedElapsed - 1000) {
            return Decision.IGNORE;
        }
        if (nowElapsed - this.attemptStartElapsed > j) {
            return Decision.FAIL_BUDGET_EXCEEDED;
        }
        return Decision.ON_TIME;
    }
}
