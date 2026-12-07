package com.heytap.httpdns.serverHost;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.common.util.TimeUtilKt;
import com.oplus.aiunit.vision.c75;
import com.oplus.aiunit.vision.d75;
import com.oplus.aiunit.vision.jz9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0001@B[\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u000fJ\u0010\u0010\u001d\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJd\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0015J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\u000fJ\u001a\u0010$\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0015\"\u0004\b(\u0010)R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010&\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010)R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010&\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010)R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010)R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u000f\"\u0004\b2\u00103R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00104\u001a\u0004\b5\u0010\u001b\"\u0004\b6\u00107R\"\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00100\u001a\u0004\b8\u0010\u000f\"\u0004\b9\u00103R\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00104\u001a\u0004\b:\u0010\u001b\"\u0004\b;\u00107R\u0011\u0010<\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0011\u0010>\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b>\u0010=¨\u0006A"}, d2 = {"Lcom/heytap/httpdns/serverHost/ServerHostInfo;", "Lcom/oplus/aiunit/vision/jz9;", "", ServerHostInfo.COLUMN_PRESET_HOST, "carrier", ServerHostInfo.COLUMN_SCHEMA, "host", "", "port", "", "expiredAt", "weight", "_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIJ)V", "()I", "", "isMatched$httpdns_release", "(Ljava/lang/String;Ljava/lang/String;)Z", "isMatched", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()J", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIJ)Lcom/heytap/httpdns/serverHost/ServerHostInfo;", "toString", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPresetHost", "setPresetHost", "(Ljava/lang/String;)V", "getCarrier", "setCarrier", "getScheme", "setScheme", "getHost", "setHost", "I", "getPort", "setPort", "(I)V", "J", "getExpiredAt", "setExpiredAt", "(J)V", "getWeight", "setWeight", "get_id", "set_id", "isValid", "()Z", "isExpired", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "httpdns_release"}, k = 1, mv = {1, 4, 0})
@c75(addedVersion = 1, tableName = ServerHostInfo.TABLE)
/* loaded from: classes2.dex */
public final /* data */ class ServerHostInfo implements jz9 {

    @NotNull
    public static final String COLUMN_CARRIER = "carrier";

    @NotNull
    public static final String COLUMN_EXPIRE = "expiredAt";

    @NotNull
    public static final String COLUMN_HOST = "host";

    @NotNull
    public static final String COLUMN_PORT = "port";

    @NotNull
    public static final String COLUMN_PRESET_HOST = "presetHost";

    @NotNull
    public static final String COLUMN_SCHEMA = "scheme";

    @NotNull
    public static final String COLUMN_WEIGHT = "weight";

    @NotNull
    public static final String TABLE = "server_host";
    private long _id;

    @d75(dbColumnName = "carrier")
    @NotNull
    private String carrier;

    @d75(dbColumnName = "expiredAt")
    private long expiredAt;

    @d75(dbColumnName = "host")
    @Nullable
    private String host;

    @d75(dbColumnName = "port")
    private int port;

    @d75(dbColumnName = COLUMN_PRESET_HOST)
    @NotNull
    private String presetHost;

    @d75(dbColumnName = COLUMN_SCHEMA)
    @Nullable
    private String scheme;

    @d75(dbColumnName = "weight")
    private int weight;

    public ServerHostInfo() {
        this(null, null, null, null, 0, 0L, 0, 0L, 255, null);
    }

    public static /* synthetic */ ServerHostInfo copy$default(ServerHostInfo serverHostInfo, String str, String str2, String str3, String str4, int i, long j, int i2, long j2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = serverHostInfo.presetHost;
        }
        if ((i3 & 2) != 0) {
            str2 = serverHostInfo.carrier;
        }
        if ((i3 & 4) != 0) {
            str3 = serverHostInfo.scheme;
        }
        if ((i3 & 8) != 0) {
            str4 = serverHostInfo.host;
        }
        if ((i3 & 16) != 0) {
            i = serverHostInfo.port;
        }
        if ((i3 & 32) != 0) {
            j = serverHostInfo.expiredAt;
        }
        if ((i3 & 64) != 0) {
            i2 = serverHostInfo.weight;
        }
        if ((i3 & 128) != 0) {
            j2 = serverHostInfo._id;
        }
        int i4 = i2;
        long j3 = j;
        String str5 = str4;
        int i5 = i;
        String str6 = str3;
        return serverHostInfo.copy(str, str2, str6, str5, i5, j3, i4, j2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPresetHost() {
        return this.presetHost;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCarrier() {
        return this.carrier;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getScheme() {
        return this.scheme;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* renamed from: component6, reason: from getter */
    public final long getExpiredAt() {
        return this.expiredAt;
    }

    /* renamed from: component7, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    /* renamed from: component8, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    @NotNull
    public final ServerHostInfo copy(@NotNull String presetHost, @NotNull String carrier, @Nullable String scheme, @Nullable String host, int port, long expiredAt, int weight, long _id) {
        Intrinsics.checkNotNullParameter(presetHost, "presetHost");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        return new ServerHostInfo(presetHost, carrier, scheme, host, port, expiredAt, weight, _id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerHostInfo)) {
            return false;
        }
        ServerHostInfo serverHostInfo = (ServerHostInfo) other;
        return Intrinsics.areEqual(this.presetHost, serverHostInfo.presetHost) && Intrinsics.areEqual(this.carrier, serverHostInfo.carrier) && Intrinsics.areEqual(this.scheme, serverHostInfo.scheme) && Intrinsics.areEqual(this.host, serverHostInfo.host) && this.port == serverHostInfo.port && this.expiredAt == serverHostInfo.expiredAt && this.weight == serverHostInfo.weight && this._id == serverHostInfo._id;
    }

    @NotNull
    public final String getCarrier() {
        return this.carrier;
    }

    public final long getExpiredAt() {
        return this.expiredAt;
    }

    @Nullable
    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    @NotNull
    public final String getPresetHost() {
        return this.presetHost;
    }

    @Nullable
    public final String getScheme() {
        return this.scheme;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        String str = this.presetHost;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.carrier;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.scheme;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.host;
        int iHashCode4 = (((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.port) * 31;
        long j = this.expiredAt;
        int i = (((iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31) + this.weight) * 31;
        long j2 = this._id;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final boolean isExpired() {
        return this.expiredAt < TimeUtilKt.b();
    }

    public final boolean isMatched$httpdns_release(@Nullable String presetHost, @Nullable String carrier) {
        return presetHost != null && StringsKt.equals(presetHost, this.presetHost, true) && carrier != null && StringsKt.equals(carrier, this.carrier, true);
    }

    public final boolean isValid() {
        String str;
        String str2 = this.scheme;
        if (str2 == null) {
            return false;
        }
        Intrinsics.checkNotNull(str2);
        if (str2.length() <= 0 || (str = this.host) == null) {
            return false;
        }
        Intrinsics.checkNotNull(str);
        return str.length() > 0 && this.port > 0 && this.weight > 0;
    }

    public final void setCarrier(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.carrier = str;
    }

    public final void setExpiredAt(long j) {
        this.expiredAt = j;
    }

    public final void setHost(@Nullable String str) {
        this.host = str;
    }

    public final void setPort(int i) {
        this.port = i;
    }

    public final void setPresetHost(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.presetHost = str;
    }

    public final void setScheme(@Nullable String str) {
        this.scheme = str;
    }

    public final void setWeight(int i) {
        this.weight = i;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    @NotNull
    public String toString() {
        return "ServerHostInfo(presetHost=" + this.presetHost + ", carrier=" + this.carrier + ", scheme=" + this.scheme + ", host=" + this.host + ", port=" + this.port + ", expiredAt=" + this.expiredAt + ", weight=" + this.weight + ", _id=" + this._id + ")";
    }

    @Override // com.oplus.aiunit.vision.jz9
    public int weight() {
        return this.weight;
    }

    public ServerHostInfo(@NotNull String presetHost, @NotNull String carrier, @Nullable String str, @Nullable String str2, int i, long j, int i2, long j2) {
        Intrinsics.checkNotNullParameter(presetHost, "presetHost");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        this.presetHost = presetHost;
        this.carrier = carrier;
        this.scheme = str;
        this.host = str2;
        this.port = i;
        this.expiredAt = j;
        this.weight = i2;
        this._id = j2;
    }

    public /* synthetic */ ServerHostInfo(String str, String str2, String str3, String str4, int i, long j, int i2, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0L : j, (i3 & 64) != 0 ? 0 : i2, (i3 & 128) != 0 ? 0L : j2);
    }
}
