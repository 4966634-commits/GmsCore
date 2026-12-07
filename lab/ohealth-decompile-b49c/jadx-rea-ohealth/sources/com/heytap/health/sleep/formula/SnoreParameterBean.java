package com.heytap.health.sleep.formula;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengine.model.snore.SnoreRecordTimeInterval;
import com.heytap.health.sleep.formula.formula.OsaSnoreMultiFragBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001a\u001a\u00020\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/sleep/formula/SnoreParameterBean;", "", "<init>", "()V", "firstSnoreTimestamp", "", "getFirstSnoreTimestamp", "()J", "setFirstSnoreTimestamp", "(J)V", "lastSnoreTimestamp", "getLastSnoreTimestamp", "setLastSnoreTimestamp", "recordTimeList", "", "Lcom/heytap/databaseengine/model/snore/SnoreRecordTimeInterval;", "getRecordTimeList", "()Ljava/util/List;", "setRecordTimeList", "(Ljava/util/List;)V", "fragBean", "Lcom/heytap/health/sleep/formula/formula/OsaSnoreMultiFragBean;", "getFragBean", "()Lcom/heytap/health/sleep/formula/formula/OsaSnoreMultiFragBean;", "setFragBean", "(Lcom/heytap/health/sleep/formula/formula/OsaSnoreMultiFragBean;)V", "isEmpty", "", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreParameterBean {
    public static final int $stable = 8;
    private long firstSnoreTimestamp;

    @Nullable
    private OsaSnoreMultiFragBean fragBean;
    private long lastSnoreTimestamp;

    @NotNull
    private List<SnoreRecordTimeInterval> recordTimeList = new ArrayList();

    public final long getFirstSnoreTimestamp() {
        return this.firstSnoreTimestamp;
    }

    @Nullable
    public final OsaSnoreMultiFragBean getFragBean() {
        return this.fragBean;
    }

    public final long getLastSnoreTimestamp() {
        return this.lastSnoreTimestamp;
    }

    @NotNull
    public final List<SnoreRecordTimeInterval> getRecordTimeList() {
        return this.recordTimeList;
    }

    public final boolean isEmpty() {
        return this.fragBean == null;
    }

    public final void setFirstSnoreTimestamp(long j) {
        this.firstSnoreTimestamp = j;
    }

    public final void setFragBean(@Nullable OsaSnoreMultiFragBean osaSnoreMultiFragBean) {
        this.fragBean = osaSnoreMultiFragBean;
    }

    public final void setLastSnoreTimestamp(long j) {
        this.lastSnoreTimestamp = j;
    }

    public final void setRecordTimeList(@NotNull List<SnoreRecordTimeInterval> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recordTimeList = list;
    }
}
