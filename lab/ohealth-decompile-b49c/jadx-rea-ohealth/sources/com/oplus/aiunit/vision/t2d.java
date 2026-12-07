package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.nearx.track.internal.common.ntp.TimeStamp;
import java.net.DatagramPacket;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0006\n\u0002\b\u0018\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0006R\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R$\u0010(\u001a\u00020\t2\u0006\u0010(\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010+R$\u0010,\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010\u001f\"\u0004\b.\u0010+R$\u0010/\u001a\u00020\t2\u0006\u0010/\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010+R$\u00102\u001a\u00020\t2\u0006\u00102\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b3\u0010\u001f\"\u0004\b4\u0010+R$\u00105\u001a\u00020\t2\u0006\u00105\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u0010+R$\u0010;\u001a\u00020\t2\u0006\u00108\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b9\u0010\u001f\"\u0004\b:\u0010+R$\u0010?\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b=\u0010\u001f\"\u0004\b>\u0010+R\u0014\u0010C\u001a\u00020@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR$\u0010G\u001a\u00020\t2\u0006\u0010D\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u0010\u001f\"\u0004\bF\u0010+R\u0014\u0010I\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0006R\u0014\u0010L\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR(\u0010N\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b%\u0010K\"\u0004\bM\u0010\u0018R(\u0010Q\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bO\u0010K\"\u0004\bP\u0010\u0018R(\u0010W\u001a\u0004\u0018\u00010$2\b\u0010R\u001a\u0004\u0018\u00010$8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006X"}, d2 = {"Lcom/oplus/aiunit/vision/t2d;", "Lcom/oplus/aiunit/vision/u2d;", "<init>", "()V", "", "u", "()Ljava/lang/String;", "v", "t", "", "index", "g", "(I)I", "Lcom/oplus/nearx/track/internal/common/ntp/TimeStamp;", "r", "(I)Lcom/oplus/nearx/track/internal/common/ntp/TimeStamp;", "", CmcdData.STREAMING_FORMAT_HLS, "(I)J", "", "w", "(ILcom/oplus/nearx/track/internal/common/ntp/TimeStamp;)V", "ts", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/nearx/track/internal/common/ntp/TimeStamp;)V", "", "obj", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "", "[B", "buf", "Ljava/net/DatagramPacket;", "b", "Ljava/net/DatagramPacket;", "dp", "mode", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", "(I)V", "poll", "j", "setPoll", "precision", "k", "setPrecision", "version", CmcdData.STREAMING_FORMAT_SS, "setVersion", "stratum", "q", "setStratum", "delay", "n", "setRootDelay", "rootDelay", "dispersion", "o", "setRootDispersion", "rootDispersion", "", TtmlNode.TAG_P, "()D", "rootDispersionInMillisDouble", "refId", CmcdData.STREAM_TYPE_LIVE, "setReferenceId", "referenceId", CmcdData.OBJECT_TYPE_MANIFEST, "referenceIdString", "f", "()Lcom/oplus/nearx/track/internal/common/ntp/TimeStamp;", "transmitTimeStamp", "setOriginateTimeStamp", "originateTimeStamp", "e", "setReceiveTimeStamp", "receiveTimeStamp", "srcDp", "d", "()Ljava/net/DatagramPacket;", "setDatagramPacket", "(Ljava/net/DatagramPacket;)V", "datagramPacket", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class t2d implements u2d {

    /* renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final byte[] buf = new byte[48];

    /* renamed from: b, reason: from kotlin metadata */
    public volatile DatagramPacket dp;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\fR\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\fR\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\fR\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\fR\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\fR\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\fR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/t2d$a;", "", "<init>", "()V", "", "b", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(B)I", "", "(B)J", "LI_INDEX", "I", "LI_SHIFT", "MODE_INDEX", "MODE_SHIFT", "ORIGINATE_TIMESTAMP_INDEX", "POLL_INDEX", "PRECISION_INDEX", "RECEIVE_TIMESTAMP_INDEX", "REFERENCE_ID_INDEX", "REFERENCE_TIMESTAMP_INDEX", "ROOT_DELAY_INDEX", "ROOT_DISPERSION_INDEX", "STRATUM_INDEX", "TRANSMIT_TIMESTAMP_INDEX", "VERSION_INDEX", "VERSION_SHIFT", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.t2d$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final int a(byte b) {
            return b & 255;
        }

        public final long b(byte b) {
            return b & 255;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.oplus.aiunit.vision.u2d
    public void a(@Nullable TimeStamp ts) {
        w(40, ts);
    }

    @Override // com.oplus.aiunit.vision.u2d
    @Nullable
    public TimeStamp b() {
        return r(24);
    }

    @Override // com.oplus.aiunit.vision.u2d
    public void c(int i) {
        byte[] bArr = this.buf;
        bArr[0] = (byte) ((i | (bArr[0] & 248)) & 7);
    }

    @Override // com.oplus.aiunit.vision.u2d
    @Nullable
    public synchronized DatagramPacket d() {
        try {
            if (this.dp == null) {
                byte[] bArr = this.buf;
                this.dp = new DatagramPacket(bArr, bArr.length);
                DatagramPacket datagramPacket = this.dp;
                if (datagramPacket == null) {
                    Intrinsics.throwNpe();
                }
                datagramPacket.setPort(123);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.dp;
    }

    @Override // com.oplus.aiunit.vision.u2d
    @Nullable
    public TimeStamp e() {
        return r(32);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(t2d.class, obj.getClass())) {
            return false;
        }
        return Arrays.equals(this.buf, ((t2d) obj).buf);
    }

    @Override // com.oplus.aiunit.vision.u2d
    @NotNull
    public TimeStamp f() {
        return r(40);
    }

    public final int g(int index) {
        Companion companion = INSTANCE;
        return companion.a(this.buf[index + 3]) | (companion.a(this.buf[index]) << 24) | (companion.a(this.buf[index + 1]) << 16) | (companion.a(this.buf[index + 2]) << 8);
    }

    public final long h(int index) {
        Companion companion = INSTANCE;
        return companion.b(this.buf[index + 7]) | (companion.b(this.buf[index]) << 56) | (companion.b(this.buf[index + 1]) << 48) | (companion.b(this.buf[index + 2]) << 40) | (companion.b(this.buf[index + 3]) << 32) | (companion.b(this.buf[index + 4]) << 24) | (companion.b(this.buf[index + 5]) << 16) | (companion.b(this.buf[index + 6]) << 8);
    }

    public int hashCode() {
        return Arrays.hashCode(this.buf);
    }

    public int i() {
        return INSTANCE.a(this.buf[0]) & 7;
    }

    public int j() {
        return this.buf[2];
    }

    public int k() {
        return this.buf[3];
    }

    public int l() {
        return g(12);
    }

    @NotNull
    public String m() {
        int iS = s();
        int iQ = q();
        if (iS == 3 || iS == 4) {
            if (iQ == 0 || iQ == 1) {
                return v();
            }
            if (iS == 4) {
                return t();
            }
        }
        return iQ >= 2 ? u() : t();
    }

    public int n() {
        return g(4);
    }

    public int o() {
        return g(8);
    }

    public double p() {
        return o() / 65.536d;
    }

    public int q() {
        return INSTANCE.a(this.buf[1]);
    }

    public final TimeStamp r(int index) {
        return new TimeStamp(h(index));
    }

    public int s() {
        return (INSTANCE.a(this.buf[0]) >> 3) & 7;
    }

    @Override // com.oplus.aiunit.vision.u2d
    public void setVersion(int i) {
        byte[] bArr = this.buf;
        bArr[0] = (byte) (((i & 7) << 3) | (bArr[0] & 199));
    }

    public final String t() {
        String hexString = Integer.toHexString(l());
        Intrinsics.checkExpressionValueIsNotNull(hexString, "Integer.toHexString(referenceId)");
        return hexString;
    }

    @NotNull
    public String toString() {
        return "[version:" + s() + ", mode:" + i() + ", poll:" + j() + ", precision:" + k() + ", delay:" + n() + ", dispersion(ms):" + p() + ", id:" + m() + ", xmitTime:" + f().toDateString() + " ]";
    }

    public final String u() {
        StringBuilder sb = new StringBuilder();
        Companion companion = INSTANCE;
        sb.append(String.valueOf(companion.a(this.buf[12])));
        sb.append(".");
        sb.append(companion.a(this.buf[13]));
        sb.append(".");
        sb.append(companion.a(this.buf[14]));
        sb.append(".");
        sb.append(companion.a(this.buf[15]));
        return sb.toString();
    }

    public final String v() {
        char c;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= 3 && (c = (char) this.buf[i + 12]) != 0; i++) {
            sb.append(c);
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "id.toString()");
        return string;
    }

    public final void w(int index, TimeStamp t) {
        long ntpTime = t != null ? t.getNtpTime() : 0L;
        for (int i = 7; i >= 0; i--) {
            this.buf[index + i] = (byte) (255 & ntpTime);
            ntpTime >>>= 8;
        }
    }
}
