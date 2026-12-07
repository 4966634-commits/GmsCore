package com.heytap.health.homev4.cards.insight;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/homev4/cards/insight/InsightHomeSp;", "", "<init>", "()V", "lastFetchInsightTime", "", "getLastFetchInsightTime", "()J", "setLastFetchInsightTime", "(J)V", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightHomeSp {
    public static final int $stable = 8;
    private long lastFetchInsightTime = -1;

    public final long getLastFetchInsightTime() {
        return this.lastFetchInsightTime;
    }

    public final void setLastFetchInsightTime(long j) {
        this.lastFetchInsightTime = j;
    }
}
