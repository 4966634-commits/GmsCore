package com.heytap.httpdns.dnsList;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.c75;
import com.oplus.aiunit.vision.d75;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b0\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0001?BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J^\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0014J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u0016J\u001a\u0010$\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010)R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010-R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b.\u0010\u0014\"\u0004\b/\u0010)R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u0019\"\u0004\b2\u00103R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00104\u001a\u0004\b5\u0010\u001b\"\u0004\b6\u00107R$\u0010\f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00108\u001a\u0004\b9\u0010\u001d\"\u0004\b:\u0010;R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00100\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u00103¨\u0006@"}, d2 = {"Lcom/heytap/httpdns/dnsList/AddressInfo;", "", "", "host", "", "dnsType", "carrier", "", "timestamp", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lokhttp3/httpdns/IpInfo;", "ipList", "latelyIp", "_id", "<init>", "(Ljava/lang/String;ILjava/lang/String;JLjava/util/concurrent/CopyOnWriteArrayList;Lokhttp3/httpdns/IpInfo;J)V", "", "isAddressAvailable", "()Z", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "()J", "component5", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "component6", "()Lokhttp3/httpdns/IpInfo;", "component7", "copy", "(Ljava/lang/String;ILjava/lang/String;JLjava/util/concurrent/CopyOnWriteArrayList;Lokhttp3/httpdns/IpInfo;J)Lcom/heytap/httpdns/dnsList/AddressInfo;", "toString", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHost", "setHost", "(Ljava/lang/String;)V", "I", "getDnsType", "setDnsType", "(I)V", "getCarrier", "setCarrier", "J", "getTimestamp", "setTimestamp", "(J)V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getIpList", "setIpList", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "Lokhttp3/httpdns/IpInfo;", "getLatelyIp", "setLatelyIp", "(Lokhttp3/httpdns/IpInfo;)V", "get_id", "set_id", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "httpdns_release"}, k = 1, mv = {1, 4, 0})
@c75(addedVersion = 1, tableName = AddressInfo.TABLE)
/* loaded from: classes2.dex */
public final /* data */ class AddressInfo {

    @NotNull
    public static final String COLUMN_CARRIER = "carrier";

    @NotNull
    public static final String COLUMN_DNS_TYPE = "dnsType";

    @NotNull
    public static final String COLUMN_HOST = "host";

    @NotNull
    public static final String COLUMN_TIMESTAMP = "timestamp";

    @NotNull
    public static final String TABLE = "address_info";
    private long _id;

    @d75(dbColumnName = "carrier")
    @NotNull
    private String carrier;

    @d75(dbColumnName = "dnsType")
    private int dnsType;

    @d75(dbColumnName = "host")
    @NotNull
    private String host;

    @NotNull
    private CopyOnWriteArrayList<IpInfo> ipList;

    @Nullable
    private volatile IpInfo latelyIp;

    @d75(dbColumnName = "timestamp")
    private long timestamp;
    private static final float AVALIABLE_WEIGHT = 0.75f;

    public AddressInfo() {
        this(null, 0, null, 0L, null, null, 0L, 127, null);
    }

    public static /* synthetic */ AddressInfo copy$default(AddressInfo addressInfo, String str, int i, String str2, long j, CopyOnWriteArrayList copyOnWriteArrayList, IpInfo ipInfo, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = addressInfo.host;
        }
        if ((i2 & 2) != 0) {
            i = addressInfo.dnsType;
        }
        if ((i2 & 4) != 0) {
            str2 = addressInfo.carrier;
        }
        if ((i2 & 8) != 0) {
            j = addressInfo.timestamp;
        }
        if ((i2 & 16) != 0) {
            copyOnWriteArrayList = addressInfo.ipList;
        }
        if ((i2 & 32) != 0) {
            ipInfo = addressInfo.latelyIp;
        }
        if ((i2 & 64) != 0) {
            j2 = addressInfo._id;
        }
        long j3 = j;
        String str3 = str2;
        return addressInfo.copy(str, i, str3, j3, copyOnWriteArrayList, ipInfo, j2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDnsType() {
        return this.dnsType;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCarrier() {
        return this.carrier;
    }

    /* renamed from: component4, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final CopyOnWriteArrayList<IpInfo> component5() {
        return this.ipList;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final IpInfo getLatelyIp() {
        return this.latelyIp;
    }

    /* renamed from: component7, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    @NotNull
    public final AddressInfo copy(@NotNull String host, int dnsType, @NotNull String carrier, long timestamp, @NotNull CopyOnWriteArrayList<IpInfo> ipList, @Nullable IpInfo latelyIp, long _id) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        Intrinsics.checkNotNullParameter(ipList, "ipList");
        return new AddressInfo(host, dnsType, carrier, timestamp, ipList, latelyIp, _id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressInfo)) {
            return false;
        }
        AddressInfo addressInfo = (AddressInfo) other;
        return Intrinsics.areEqual(this.host, addressInfo.host) && this.dnsType == addressInfo.dnsType && Intrinsics.areEqual(this.carrier, addressInfo.carrier) && this.timestamp == addressInfo.timestamp && Intrinsics.areEqual(this.ipList, addressInfo.ipList) && Intrinsics.areEqual(this.latelyIp, addressInfo.latelyIp) && this._id == addressInfo._id;
    }

    @NotNull
    public final String getCarrier() {
        return this.carrier;
    }

    public final int getDnsType() {
        return this.dnsType;
    }

    @NotNull
    public final String getHost() {
        return this.host;
    }

    @NotNull
    public final CopyOnWriteArrayList<IpInfo> getIpList() {
        return this.ipList;
    }

    @Nullable
    public final IpInfo getLatelyIp() {
        return this.latelyIp;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        String str = this.host;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.dnsType) * 31;
        String str2 = this.carrier;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.timestamp;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        CopyOnWriteArrayList<IpInfo> copyOnWriteArrayList = this.ipList;
        int iHashCode3 = (i + (copyOnWriteArrayList != null ? copyOnWriteArrayList.hashCode() : 0)) * 31;
        IpInfo ipInfo = this.latelyIp;
        int iHashCode4 = (iHashCode3 + (ipInfo != null ? ipInfo.hashCode() : 0)) * 31;
        long j2 = this._id;
        return iHashCode4 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final boolean isAddressAvailable() {
        if (this.ipList.size() <= 0) {
            return false;
        }
        Iterator<IpInfo> it = this.ipList.iterator();
        while (it.hasNext()) {
            if (!IpInfo.isFailedRecently$default(it.next(), 0L, 1, null)) {
                return true;
            }
        }
        return false;
    }

    public final void setCarrier(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.carrier = str;
    }

    public final void setDnsType(int i) {
        this.dnsType = i;
    }

    public final void setHost(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.host = str;
    }

    public final void setIpList(@NotNull CopyOnWriteArrayList<IpInfo> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<set-?>");
        this.ipList = copyOnWriteArrayList;
    }

    public final void setLatelyIp(@Nullable IpInfo ipInfo) {
        this.latelyIp = ipInfo;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    @NotNull
    public String toString() {
        return "AddressInfo(host=" + this.host + ", dnsType=" + this.dnsType + ", carrier=" + this.carrier + ", timestamp=" + this.timestamp + ", ipList=" + this.ipList + ", latelyIp=" + this.latelyIp + ", _id=" + this._id + ")";
    }

    public AddressInfo(@NotNull String host, int i, @NotNull String carrier, long j, @NotNull CopyOnWriteArrayList<IpInfo> ipList, @Nullable IpInfo ipInfo, long j2) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        Intrinsics.checkNotNullParameter(ipList, "ipList");
        this.host = host;
        this.dnsType = i;
        this.carrier = carrier;
        this.timestamp = j;
        this.ipList = ipList;
        this.latelyIp = ipInfo;
        this._id = j2;
    }

    public /* synthetic */ AddressInfo(String str, int i, String str2, long j, CopyOnWriteArrayList copyOnWriteArrayList, IpInfo ipInfo, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? 0L : j, (i2 & 16) != 0 ? new CopyOnWriteArrayList() : copyOnWriteArrayList, (i2 & 32) != 0 ? null : ipInfo, (i2 & 64) != 0 ? 0L : j2);
    }
}
