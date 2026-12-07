package com.heytap.health.watch.watchface.network.bean.share;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/QueryMyShareCodesReq;", "", "lastShareId", "", "size", "", "<init>", "(Ljava/lang/Long;I)V", "getLastShareId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSize", "()I", "component1", "component2", "copy", "(Ljava/lang/Long;I)Lcom/heytap/health/watch/watchface/network/bean/share/QueryMyShareCodesReq;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class QueryMyShareCodesReq {
    public static final int $stable = 0;

    @Nullable
    private final Long lastShareId;
    private final int size;

    /* JADX WARN: Multi-variable type inference failed */
    public QueryMyShareCodesReq() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ QueryMyShareCodesReq copy$default(QueryMyShareCodesReq queryMyShareCodesReq, Long l, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l = queryMyShareCodesReq.lastShareId;
        }
        if ((i2 & 2) != 0) {
            i = queryMyShareCodesReq.size;
        }
        return queryMyShareCodesReq.copy(l, i);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getLastShareId() {
        return this.lastShareId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    @NotNull
    public final QueryMyShareCodesReq copy(@Nullable Long lastShareId, int size) {
        return new QueryMyShareCodesReq(lastShareId, size);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryMyShareCodesReq)) {
            return false;
        }
        QueryMyShareCodesReq queryMyShareCodesReq = (QueryMyShareCodesReq) other;
        return Intrinsics.areEqual(this.lastShareId, queryMyShareCodesReq.lastShareId) && this.size == queryMyShareCodesReq.size;
    }

    @Nullable
    public final Long getLastShareId() {
        return this.lastShareId;
    }

    public final int getSize() {
        return this.size;
    }

    public int hashCode() {
        Long l = this.lastShareId;
        return ((l == null ? 0 : l.hashCode()) * 31) + Integer.hashCode(this.size);
    }

    @NotNull
    public String toString() {
        return "QueryMyShareCodesReq(lastShareId=" + this.lastShareId + ", size=" + this.size + ")";
    }

    public QueryMyShareCodesReq(@Nullable Long l, int i) {
        this.lastShareId = l;
        this.size = i;
    }

    public /* synthetic */ QueryMyShareCodesReq(Long l, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l, (i2 & 2) != 0 ? 20 : i);
    }
}
