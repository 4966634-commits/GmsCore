package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 \u001e2\u00020\u0001:\u0002\u0011 BY\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010$R$\u0010\u0005\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010!\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010$R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010)\u001a\u0004\b \u0010*R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010\u001cR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/sg6;", "", "Lcom/oplus/aiunit/vision/qg6;", "source", "dnsResult", "ipResult", "", "Lokhttp3/httpdns/IpInfo;", "ipInfoList", "", "code", "", "message", "obj", "type", "<init>", "(Lcom/oplus/aiunit/vision/qg6;Lcom/oplus/aiunit/vision/sg6;Lcom/oplus/aiunit/vision/sg6;Ljava/util/List;ILjava/lang/String;Ljava/lang/Object;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/sg6;", "", "j", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/sg6$a;", "k", "()Lcom/oplus/aiunit/vision/sg6$a;", "toString", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/qg6;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/qg6;", "b", "Lcom/oplus/aiunit/vision/sg6;", "c", "setDnsResult", "(Lcom/oplus/aiunit/vision/sg6;)V", "e", "setIpResult", "d", "Ljava/util/List;", "I", "()I", "f", "Ljava/lang/String;", "g", "Ljava/lang/Object;", "()Ljava/lang/Object;", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class sg6 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DnsRequest source;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public sg6 dnsResult;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public sg6 ipResult;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final List<IpInfo> ipInfoList;

    /* renamed from: e, reason: from kotlin metadata */
    public final int code;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String message;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final Object obj;

    public sg6(DnsRequest dnsRequest, sg6 sg6Var, sg6 sg6Var2, List<IpInfo> list, int i, String str, Object obj, int i2) {
        this.source = dnsRequest;
        this.dnsResult = sg6Var;
        this.ipResult = sg6Var2;
        this.ipInfoList = list;
        this.code = i;
        this.message = str;
        this.obj = obj;
        if (i2 == 1) {
            this.dnsResult = this;
        } else {
            if (i2 != 3) {
                return;
            }
            this.ipResult = this;
        }
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final sg6 getDnsResult() {
        return this.dnsResult;
    }

    /* renamed from: b, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final sg6 c() {
        return this.dnsResult;
    }

    @Nullable
    public final List<IpInfo> d() {
        return this.ipInfoList;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final sg6 getIpResult() {
        return this.ipResult;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Object getObj() {
        return this.obj;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final DnsRequest getSource() {
        return this.source;
    }

    @NotNull
    public final List<IpInfo> i() {
        List<IpInfo> list = this.ipInfoList;
        return list != null ? list : new ArrayList();
    }

    public final boolean j() {
        return this.code == 100 && this.dnsResult != null;
    }

    @NotNull
    public final a k() {
        return new a(this);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ code:");
        sb.append(this.code);
        sb.append(", message: ");
        sb.append(this.message);
        sb.append(",  list: <");
        sb.append(this.ipInfoList);
        sb.append(">,");
        sb.append("dnsResult: ");
        sb.append(Intrinsics.areEqual(this.dnsResult, this) ? "self" : this.dnsResult);
        sb.append(Consistents.SPLIT_DOS);
        sb.append("ipResult: ");
        sb.append(Intrinsics.areEqual(this.ipResult, this) ? "self" : this.ipResult);
        sb.append(" }");
        return sb.toString();
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001b\u0010\f\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/sg6$a;", "", "Lcom/oplus/aiunit/vision/qg6;", "source", "<init>", "(Lcom/oplus/aiunit/vision/qg6;)V", "Lcom/oplus/aiunit/vision/sg6;", "result", "(Lcom/oplus/aiunit/vision/sg6;)V", "", "Lokhttp3/httpdns/IpInfo;", "inetAddressList", "d", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/sg6$a;", "", "code", "c", "(I)Lcom/oplus/aiunit/vision/sg6$a;", "", "e", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/sg6$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/sg6;", "b", "Lcom/oplus/aiunit/vision/sg6;", "dnsResult", "ipResult", "Ljava/util/List;", "I", "Ljava/lang/String;", "message", "f", "Ljava/lang/Object;", "obj", "g", "Lcom/oplus/aiunit/vision/qg6;", "getSource", "()Lcom/oplus/aiunit/vision/qg6;", "common_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public sg6 dnsResult;

        /* renamed from: b, reason: from kotlin metadata */
        public sg6 ipResult;

        /* renamed from: c, reason: from kotlin metadata */
        public List<IpInfo> inetAddressList;

        /* renamed from: d, reason: from kotlin metadata */
        public int code;

        /* renamed from: e, reason: from kotlin metadata */
        public String message;

        /* renamed from: f, reason: from kotlin metadata */
        public Object obj;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final DnsRequest source;

        public a(@NotNull DnsRequest source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
            this.code = -1;
            this.message = "";
        }

        @NotNull
        public final sg6 a() {
            if (this.source == null) {
                throw new IllegalStateException("domainUnit == null");
            }
            return new sg6(this.source, this.dnsResult, this.ipResult, this.inetAddressList, this.code, this.message, this.obj, 0, 128, null);
        }

        @NotNull
        public final sg6 b() {
            if (this.source != null) {
                return new sg6(this.source, this.dnsResult, this.ipResult, this.inetAddressList, this.code, this.message, this.obj, 1, null);
            }
            throw new IllegalStateException("domainUnit == null");
        }

        @NotNull
        public final a c(int code) {
            this.code = code;
            return this;
        }

        @NotNull
        public final a d(@NotNull List<IpInfo> inetAddressList) {
            Intrinsics.checkNotNullParameter(inetAddressList, "inetAddressList");
            this.inetAddressList = inetAddressList;
            return this;
        }

        @NotNull
        public final a e(@NotNull String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.message = code;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull sg6 result) {
            this(result.getSource());
            Intrinsics.checkNotNullParameter(result, "result");
            this.dnsResult = result.c();
            this.ipResult = result.getIpResult();
            this.inetAddressList = result.d();
            this.code = result.getCode();
            this.message = result.getMessage();
            this.obj = result.getObj();
        }
    }

    public /* synthetic */ sg6(DnsRequest dnsRequest, sg6 sg6Var, sg6 sg6Var2, List list, int i, String str, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(dnsRequest, sg6Var, sg6Var2, list, i, str, obj, i2);
    }

    public /* synthetic */ sg6(DnsRequest dnsRequest, sg6 sg6Var, sg6 sg6Var2, List list, int i, String str, Object obj, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(dnsRequest, sg6Var, sg6Var2, list, i, str, obj, (i3 & 128) != 0 ? 0 : i2);
    }
}
