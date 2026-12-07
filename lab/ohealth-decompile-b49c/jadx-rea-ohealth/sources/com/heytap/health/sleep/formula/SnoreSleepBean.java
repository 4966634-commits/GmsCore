package com.heytap.health.sleep.formula;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.sleep.formula.formula.OsaSleepBean;
import kotlin.Metadata;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/heytap/health/sleep/formula/SnoreSleepBean;", "Lcom/heytap/health/sleep/formula/formula/OsaSleepBean;", "<init>", "()V", "sleepInTime", "", "getSleepInTime", "()J", "setSleepInTime", "(J)V", "sleepOutTime", "getSleepOutTime", "setSleepOutTime", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreSleepBean extends OsaSleepBean {
    public static final int $stable = 8;
    private long sleepInTime;
    private long sleepOutTime;

    public final long getSleepInTime() {
        return this.sleepInTime;
    }

    public final long getSleepOutTime() {
        return this.sleepOutTime;
    }

    public final void setSleepInTime(long j) {
        this.sleepInTime = j;
    }

    public final void setSleepOutTime(long j) {
        this.sleepOutTime = j;
    }
}
