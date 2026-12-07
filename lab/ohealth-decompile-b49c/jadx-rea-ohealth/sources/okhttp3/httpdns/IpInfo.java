package okhttp3.httpdns;

import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.common.util.TimeUtilKt;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.c75;
import com.oplus.aiunit.vision.d75;
import com.oplus.aiunit.vision.jz9;
import java.net.InetAddress;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b-\b\u0087\b\u0018\u0000 g2\u00020\u0001:\u0001gB\u00ad\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ%\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b'\u0010\u0018J\u0010\u0010(\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010%J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010%J\u0010\u0010,\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b,\u0010\u0018J\u0010\u0010-\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b-\u0010\u0018J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010%J\u0010\u0010/\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b/\u0010\u0018J\u0010\u00100\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b0\u0010)J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010%J\u0010\u00102\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b2\u0010)J\u0012\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b3\u00104J\u0018\u00105\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b7\u0010)J¶\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b:\u0010\u0018J\u001a\u0010=\u001a\u00020\u00192\b\u0010<\u001a\u0004\u0018\u00010;HÖ\u0003¢\u0006\u0004\b=\u0010>R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010%\"\u0004\bA\u0010BR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010C\u001a\u0004\bD\u0010\u0018\"\u0004\bE\u0010FR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010G\u001a\u0004\bH\u0010)\"\u0004\bI\u0010JR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010?\u001a\u0004\bK\u0010%\"\u0004\bL\u0010BR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010?\u001a\u0004\bM\u0010%\"\u0004\bN\u0010BR\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010C\u001a\u0004\bO\u0010\u0018\"\u0004\bP\u0010FR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010C\u001a\u0004\bQ\u0010\u0018\"\u0004\bR\u0010FR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010?\u001a\u0004\bS\u0010%\"\u0004\bT\u0010BR\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010C\u001a\u0004\bU\u0010\u0018\"\u0004\bV\u0010FR\"\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010G\u001a\u0004\bW\u0010)\"\u0004\bX\u0010JR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010?\u001a\u0004\bY\u0010%\"\u0004\bZ\u0010BR\"\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010G\u001a\u0004\b[\u0010)\"\u0004\b\\\u0010JR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010]\u001a\u0004\b^\u00104\"\u0004\b_\u0010`R*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010a\u001a\u0004\bb\u00106\"\u0004\bc\u0010dR\"\u0010\u0015\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010G\u001a\u0004\be\u0010)\"\u0004\bf\u0010J¨\u0006h"}, d2 = {"Lokhttp3/httpdns/IpInfo;", "Lcom/oplus/aiunit/vision/jz9;", "", "host", "", "dnsType", "", IpInfo.COLUMN_TTL, "carrier", IpInfo.COLUMN_IP, "port", "weight", "dnUnitSet", IpInfo.COLUMN_FAIL_COUNT, IpInfo.COLUMN_FAIL_TIME, IpInfo.COLUMN_FAIL_MSG, "expire", "Ljava/net/InetAddress;", "inetAddress", "Ljava/util/concurrent/CopyOnWriteArrayList;", "inetAddressList", "_id", "<init>", "(Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;IILjava/lang/String;IJLjava/lang/String;JLjava/net/InetAddress;Ljava/util/concurrent/CopyOnWriteArrayList;J)V", "()I", "", "isExpire", "()Z", "markSuccess", NotificationCompat.CATEGORY_MESSAGE, "", "markFailed", "(IJLjava/lang/String;)V", "failExpireTime", "isFailedRecently", "(J)Z", "toString", "()Ljava/lang/String;", "component1", "component2", "component3", "()J", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Ljava/net/InetAddress;", "component14", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "component15", "copy", "(Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;IILjava/lang/String;IJLjava/lang/String;JLjava/net/InetAddress;Ljava/util/concurrent/CopyOnWriteArrayList;J)Lokhttp3/httpdns/IpInfo;", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHost", "setHost", "(Ljava/lang/String;)V", "I", "getDnsType", "setDnsType", "(I)V", "J", "getTtl", "setTtl", "(J)V", "getCarrier", "setCarrier", "getIp", "setIp", "getPort", "setPort", "getWeight", "setWeight", "getDnUnitSet", "setDnUnitSet", "getFailCount", "setFailCount", "getFailTime", "setFailTime", "getFailMsg", "setFailMsg", "getExpire", "setExpire", "Ljava/net/InetAddress;", "getInetAddress", "setInetAddress", "(Ljava/net/InetAddress;)V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getInetAddressList", "setInetAddressList", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "get_id", "set_id", "Companion", "common_release"}, k = 1, mv = {1, 4, 0})
@c75(addedVersion = 1, tableName = IpInfo.TABLE)
/* loaded from: classes12.dex */
public final /* data */ class IpInfo implements jz9 {

    @NotNull
    public static final String COLUMN_CARRIER = "carrier";

    @NotNull
    public static final String COLUMN_DNS_TYPE = "dnsType";

    @NotNull
    public static final String COLUMN_DN_UNIT_SET = "dn_unit_set";

    @NotNull
    public static final String COLUMN_EXPIRED_AT = "expireAt";

    @NotNull
    public static final String COLUMN_FAIL_COUNT = "failCount";

    @NotNull
    public static final String COLUMN_FAIL_MSG = "failMsg";

    @NotNull
    public static final String COLUMN_FAIL_TIME = "failTime";

    @NotNull
    public static final String COLUMN_HOST = "host";

    @NotNull
    public static final String COLUMN_IP = "ip";

    @NotNull
    public static final String COLUMN_PORT = "port";

    @NotNull
    public static final String COLUMN_TTL = "ttl";

    @NotNull
    public static final String COLUMN_WEIGHT = "weight";

    @NotNull
    public static final String TABLE = "ip_list_info";
    private long _id;

    @d75(dbColumnName = "carrier")
    @Nullable
    private String carrier;

    @d75(dbColumnName = "dn_unit_set")
    @Nullable
    private String dnUnitSet;

    @d75(dbColumnName = "dnsType")
    private int dnsType;

    @d75(dbColumnName = COLUMN_EXPIRED_AT)
    private long expire;

    @d75(dbColumnName = COLUMN_FAIL_COUNT)
    private int failCount;

    @d75(dbColumnName = COLUMN_FAIL_MSG)
    @Nullable
    private String failMsg;

    @d75(dbColumnName = COLUMN_FAIL_TIME)
    private long failTime;

    @d75(dbColumnName = "host")
    @NotNull
    private String host;

    @Nullable
    private InetAddress inetAddress;

    @Nullable
    private CopyOnWriteArrayList<InetAddress> inetAddressList;

    @d75(dbColumnName = COLUMN_IP)
    @NotNull
    private String ip;

    @d75(dbColumnName = "port")
    private int port;

    @d75(dbColumnName = COLUMN_TTL)
    private long ttl;

    @d75(dbColumnName = "weight")
    private int weight;

    public IpInfo() {
        this(null, 0, 0L, null, null, 0, 0, null, 0, 0L, null, 0L, null, null, 0L, 32767, null);
    }

    public static /* synthetic */ IpInfo copy$default(IpInfo ipInfo, String str, int i, long j, String str2, String str3, int i2, int i3, String str4, int i4, long j2, String str5, long j3, InetAddress inetAddress, CopyOnWriteArrayList copyOnWriteArrayList, long j4, int i5, Object obj) {
        long j5;
        CopyOnWriteArrayList copyOnWriteArrayList2;
        String str6 = (i5 & 1) != 0 ? ipInfo.host : str;
        int i6 = (i5 & 2) != 0 ? ipInfo.dnsType : i;
        long j6 = (i5 & 4) != 0 ? ipInfo.ttl : j;
        String str7 = (i5 & 8) != 0 ? ipInfo.carrier : str2;
        String str8 = (i5 & 16) != 0 ? ipInfo.ip : str3;
        int i7 = (i5 & 32) != 0 ? ipInfo.port : i2;
        int i8 = (i5 & 64) != 0 ? ipInfo.weight : i3;
        String str9 = (i5 & 128) != 0 ? ipInfo.dnUnitSet : str4;
        int i9 = (i5 & 256) != 0 ? ipInfo.failCount : i4;
        long j7 = (i5 & 512) != 0 ? ipInfo.failTime : j2;
        String str10 = (i5 & 1024) != 0 ? ipInfo.failMsg : str5;
        String str11 = str6;
        int i10 = i6;
        long j8 = (i5 & 2048) != 0 ? ipInfo.expire : j3;
        InetAddress inetAddress2 = (i5 & 4096) != 0 ? ipInfo.inetAddress : inetAddress;
        long j9 = j8;
        CopyOnWriteArrayList copyOnWriteArrayList3 = (i5 & 8192) != 0 ? ipInfo.inetAddressList : copyOnWriteArrayList;
        if ((i5 & 16384) != 0) {
            copyOnWriteArrayList2 = copyOnWriteArrayList3;
            j5 = ipInfo._id;
        } else {
            j5 = j4;
            copyOnWriteArrayList2 = copyOnWriteArrayList3;
        }
        return ipInfo.copy(str11, i10, j6, str7, str8, i7, i8, str9, i9, j7, str10, j9, inetAddress2, copyOnWriteArrayList2, j5);
    }

    public static /* synthetic */ boolean isFailedRecently$default(IpInfo ipInfo, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1800000;
        }
        return ipInfo.isFailedRecently(j);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* renamed from: component10, reason: from getter */
    public final long getFailTime() {
        return this.failTime;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getFailMsg() {
        return this.failMsg;
    }

    /* renamed from: component12, reason: from getter */
    public final long getExpire() {
        return this.expire;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final InetAddress getInetAddress() {
        return this.inetAddress;
    }

    @Nullable
    public final CopyOnWriteArrayList<InetAddress> component14() {
        return this.inetAddressList;
    }

    /* renamed from: component15, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDnsType() {
        return this.dnsType;
    }

    /* renamed from: component3, reason: from getter */
    public final long getTtl() {
        return this.ttl;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getCarrier() {
        return this.carrier;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getIp() {
        return this.ip;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* renamed from: component7, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getDnUnitSet() {
        return this.dnUnitSet;
    }

    /* renamed from: component9, reason: from getter */
    public final int getFailCount() {
        return this.failCount;
    }

    @NotNull
    public final IpInfo copy(@NotNull String host, int dnsType, long ttl, @Nullable String carrier, @NotNull String ip, int port, int weight, @Nullable String dnUnitSet, int failCount, long failTime, @Nullable String failMsg, long expire, @Nullable InetAddress inetAddress, @Nullable CopyOnWriteArrayList<InetAddress> inetAddressList, long _id) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(ip, "ip");
        return new IpInfo(host, dnsType, ttl, carrier, ip, port, weight, dnUnitSet, failCount, failTime, failMsg, expire, inetAddress, inetAddressList, _id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IpInfo)) {
            return false;
        }
        IpInfo ipInfo = (IpInfo) other;
        return Intrinsics.areEqual(this.host, ipInfo.host) && this.dnsType == ipInfo.dnsType && this.ttl == ipInfo.ttl && Intrinsics.areEqual(this.carrier, ipInfo.carrier) && Intrinsics.areEqual(this.ip, ipInfo.ip) && this.port == ipInfo.port && this.weight == ipInfo.weight && Intrinsics.areEqual(this.dnUnitSet, ipInfo.dnUnitSet) && this.failCount == ipInfo.failCount && this.failTime == ipInfo.failTime && Intrinsics.areEqual(this.failMsg, ipInfo.failMsg) && this.expire == ipInfo.expire && Intrinsics.areEqual(this.inetAddress, ipInfo.inetAddress) && Intrinsics.areEqual(this.inetAddressList, ipInfo.inetAddressList) && this._id == ipInfo._id;
    }

    @Nullable
    public final String getCarrier() {
        return this.carrier;
    }

    @Nullable
    public final String getDnUnitSet() {
        return this.dnUnitSet;
    }

    public final int getDnsType() {
        return this.dnsType;
    }

    public final long getExpire() {
        return this.expire;
    }

    public final int getFailCount() {
        return this.failCount;
    }

    @Nullable
    public final String getFailMsg() {
        return this.failMsg;
    }

    public final long getFailTime() {
        return this.failTime;
    }

    @NotNull
    public final String getHost() {
        return this.host;
    }

    @Nullable
    public final InetAddress getInetAddress() {
        return this.inetAddress;
    }

    @Nullable
    public final CopyOnWriteArrayList<InetAddress> getInetAddressList() {
        return this.inetAddressList;
    }

    @NotNull
    public final String getIp() {
        return this.ip;
    }

    public final int getPort() {
        return this.port;
    }

    public final long getTtl() {
        return this.ttl;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        String str = this.host;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.dnsType) * 31;
        long j = this.ttl;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.carrier;
        int iHashCode2 = (i + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.ip;
        int iHashCode3 = (((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.port) * 31) + this.weight) * 31;
        String str4 = this.dnUnitSet;
        int iHashCode4 = (((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.failCount) * 31;
        long j2 = this.failTime;
        int i2 = (iHashCode4 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str5 = this.failMsg;
        int iHashCode5 = (i2 + (str5 != null ? str5.hashCode() : 0)) * 31;
        long j3 = this.expire;
        int i3 = (iHashCode5 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        InetAddress inetAddress = this.inetAddress;
        int iHashCode6 = (i3 + (inetAddress != null ? inetAddress.hashCode() : 0)) * 31;
        CopyOnWriteArrayList<InetAddress> copyOnWriteArrayList = this.inetAddressList;
        int iHashCode7 = (iHashCode6 + (copyOnWriteArrayList != null ? copyOnWriteArrayList.hashCode() : 0)) * 31;
        long j4 = this._id;
        return iHashCode7 + ((int) (j4 ^ (j4 >>> 32)));
    }

    public final boolean isExpire() {
        return this.expire < TimeUtilKt.b();
    }

    public final boolean isFailedRecently(long failExpireTime) {
        return this.failCount > 0 && TimeUtilKt.b() - this.failTime < failExpireTime;
    }

    public final synchronized void markFailed(int failCount, long failTime, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.failCount = failCount;
        this.failTime = failTime;
        this.failMsg = msg;
    }

    public final synchronized boolean markSuccess() {
        if (this.failCount == 0) {
            return false;
        }
        this.failCount = 0;
        this.failTime = 0L;
        this.failMsg = null;
        return true;
    }

    public final void setCarrier(@Nullable String str) {
        this.carrier = str;
    }

    public final void setDnUnitSet(@Nullable String str) {
        this.dnUnitSet = str;
    }

    public final void setDnsType(int i) {
        this.dnsType = i;
    }

    public final void setExpire(long j) {
        this.expire = j;
    }

    public final void setFailCount(int i) {
        this.failCount = i;
    }

    public final void setFailMsg(@Nullable String str) {
        this.failMsg = str;
    }

    public final void setFailTime(long j) {
        this.failTime = j;
    }

    public final void setHost(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.host = str;
    }

    public final void setInetAddress(@Nullable InetAddress inetAddress) {
        this.inetAddress = inetAddress;
    }

    public final void setInetAddressList(@Nullable CopyOnWriteArrayList<InetAddress> copyOnWriteArrayList) {
        this.inetAddressList = copyOnWriteArrayList;
    }

    public final void setIp(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ip = str;
    }

    public final void setPort(int i) {
        this.port = i;
    }

    public final void setTtl(long j) {
        this.ttl = j;
    }

    public final void setWeight(int i) {
        this.weight = i;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    @NotNull
    public String toString() {
        return "IpInfo(host='" + this.host + "', dnsType=" + this.dnsType + ", ttl=" + this.ttl + ", carrier=" + this.carrier + ", ip='" + this.ip + "', port=" + this.port + ", weight=" + this.weight + ", dnUnitSet=" + this.dnUnitSet + ", failCount=" + this.failCount + Consistents.SPLIT_DOS + "failTime=" + this.failTime + ", failMsg=" + this.failMsg + ", expire=" + this.expire + ")";
    }

    @Override // com.oplus.aiunit.vision.jz9
    public int weight() {
        return this.weight;
    }

    public IpInfo(@NotNull String host, int i, long j, @Nullable String str, @NotNull String ip, int i2, int i3, @Nullable String str2, int i4, long j2, @Nullable String str3, long j3, @Nullable InetAddress inetAddress, @Nullable CopyOnWriteArrayList<InetAddress> copyOnWriteArrayList, long j4) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(ip, "ip");
        this.host = host;
        this.dnsType = i;
        this.ttl = j;
        this.carrier = str;
        this.ip = ip;
        this.port = i2;
        this.weight = i3;
        this.dnUnitSet = str2;
        this.failCount = i4;
        this.failTime = j2;
        this.failMsg = str3;
        this.expire = j3;
        this.inetAddress = inetAddress;
        this.inetAddressList = copyOnWriteArrayList;
        this._id = j4;
        if (j3 <= 0) {
            this.expire = TimeUtilKt.b() + (this.ttl * 1000);
        }
    }

    public /* synthetic */ IpInfo(String str, int i, long j, String str2, String str3, int i2, int i3, String str4, int i4, long j2, String str5, long j3, InetAddress inetAddress, CopyOnWriteArrayList copyOnWriteArrayList, long j4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? 0 : i, (i5 & 4) != 0 ? 0L : j, (i5 & 8) != 0 ? "" : str2, (i5 & 16) != 0 ? "" : str3, (i5 & 32) != 0 ? 0 : i2, (i5 & 64) != 0 ? 0 : i3, (i5 & 128) != 0 ? "" : str4, (i5 & 256) == 0 ? i4 : 0, (i5 & 512) != 0 ? 0L : j2, (i5 & 1024) == 0 ? str5 : "", (i5 & 2048) != 0 ? 0L : j3, (i5 & 4096) != 0 ? null : inetAddress, (i5 & 8192) == 0 ? copyOnWriteArrayList : null, (i5 & 16384) != 0 ? 0L : j4);
    }
}
