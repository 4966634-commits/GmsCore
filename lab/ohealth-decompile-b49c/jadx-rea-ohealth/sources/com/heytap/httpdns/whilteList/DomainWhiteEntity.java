package com.heytap.httpdns.whilteList;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.c75;
import com.oplus.aiunit.vision.d75;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/heytap/httpdns/whilteList/DomainWhiteEntity;", "", "", "host", "", "_id", "<init>", "(Ljava/lang/String;J)V", "component1", "()Ljava/lang/String;", "component2", "()J", "copy", "(Ljava/lang/String;J)Lcom/heytap/httpdns/whilteList/DomainWhiteEntity;", "toString", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHost", "setHost", "(Ljava/lang/String;)V", "J", "get_id", "set_id", "(J)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "httpdns_release"}, k = 1, mv = {1, 4, 0})
@c75(addedVersion = 1, tableName = DomainWhiteEntity.TABLE_NAME)
/* loaded from: classes2.dex */
public final /* data */ class DomainWhiteEntity {

    @NotNull
    public static final String TABLE_NAME = "dn_list";
    private long _id;

    @d75(dbColumnName = "host")
    @NotNull
    private String host;

    public DomainWhiteEntity() {
        this(null, 0L, 3, null);
    }

    public static /* synthetic */ DomainWhiteEntity copy$default(DomainWhiteEntity domainWhiteEntity, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = domainWhiteEntity.host;
        }
        if ((i & 2) != 0) {
            j = domainWhiteEntity._id;
        }
        return domainWhiteEntity.copy(str, j);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* renamed from: component2, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    @NotNull
    public final DomainWhiteEntity copy(@NotNull String host, long _id) {
        Intrinsics.checkNotNullParameter(host, "host");
        return new DomainWhiteEntity(host, _id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainWhiteEntity)) {
            return false;
        }
        DomainWhiteEntity domainWhiteEntity = (DomainWhiteEntity) other;
        return Intrinsics.areEqual(this.host, domainWhiteEntity.host) && this._id == domainWhiteEntity._id;
    }

    @NotNull
    public final String getHost() {
        return this.host;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        String str = this.host;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this._id;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final void setHost(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.host = str;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    @NotNull
    public String toString() {
        return "DomainWhiteEntity(host=" + this.host + ", _id=" + this._id + ")";
    }

    public DomainWhiteEntity(@NotNull String host, long j) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this._id = j;
    }

    public /* synthetic */ DomainWhiteEntity(String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0L : j);
    }
}
