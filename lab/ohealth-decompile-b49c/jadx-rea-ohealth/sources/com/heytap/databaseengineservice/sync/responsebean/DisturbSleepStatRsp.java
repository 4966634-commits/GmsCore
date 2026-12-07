package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0016R$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/DisturbSleepStatRsp;", "", "<init>", "()V", "dataList", "", "Lcom/heytap/databaseengineservice/sync/responsebean/AppUsageStat;", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "hasMore", "", "getHasMore", "()I", "setHasMore", "(I)V", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DisturbSleepStatRsp {

    @Nullable
    private List<? extends AppUsageStat> dataList;
    private int hasMore;

    @Nullable
    public final List<AppUsageStat> getDataList() {
        return this.dataList;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final void setDataList(@Nullable List<? extends AppUsageStat> list) {
        this.dataList = list;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    @NotNull
    public String toString() {
        return "DisturbSleepStatRsp(dataList=" + this.dataList + ", hasMore=" + this.hasMore + ")";
    }
}
