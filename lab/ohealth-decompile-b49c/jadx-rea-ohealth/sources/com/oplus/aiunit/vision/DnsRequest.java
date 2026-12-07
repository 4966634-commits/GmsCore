package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.platform.account.webview.constant.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b \u0010%R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b#\u0010\u0016R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010'\u001a\u0004\b&\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/qg6;", "", "", "id", "Lcom/oplus/aiunit/vision/kg6;", "dnsIndex", Constants.KEY_WEB_URL, "", "isHttpRetry", "<init>", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/kg6;Ljava/lang/String;Z)V", "key", "value", "", "f", "(Ljava/lang/String;Ljava/lang/String;)V", "default", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Z)Z", "e", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "", "Ljava/util/Map;", "configs", "b", "Ljava/lang/String;", "getId", "c", "Lcom/oplus/aiunit/vision/kg6;", "()Lcom/oplus/aiunit/vision/kg6;", "d", "Z", "()Z", "g", "(Z)V", "common_release"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.qg6, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class DnsRequest {

    /* renamed from: a, reason: from kotlin metadata */
    public final Map<String, Object> configs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final DnsIndex dnsIndex;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String url;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public boolean isHttpRetry;

    public DnsRequest(@NotNull String id, @NotNull DnsIndex dnsIndex, @NotNull String url, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(dnsIndex, "dnsIndex");
        Intrinsics.checkNotNullParameter(url, "url");
        this.id = id;
        this.dnsIndex = dnsIndex;
        this.url = url;
        this.isHttpRetry = z;
        this.configs = new LinkedHashMap();
    }

    public final boolean a(@NotNull String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.configs.get(key);
        return (obj == null || !(obj instanceof Boolean)) ? z : ((Boolean) obj).booleanValue();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DnsIndex getDnsIndex() {
        return this.dnsIndex;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsHttpRetry() {
        return this.isHttpRetry;
    }

    public final void e(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.configs.put(key, Boolean.valueOf(value));
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsRequest)) {
            return false;
        }
        DnsRequest dnsRequest = (DnsRequest) other;
        return Intrinsics.areEqual(this.id, dnsRequest.id) && Intrinsics.areEqual(this.dnsIndex, dnsRequest.dnsIndex) && Intrinsics.areEqual(this.url, dnsRequest.url) && this.isHttpRetry == dnsRequest.isHttpRetry;
    }

    public final void f(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.configs.put(key, value);
    }

    public final void g(boolean z) {
        this.isHttpRetry = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        DnsIndex dnsIndex = this.dnsIndex;
        int iHashCode2 = (iHashCode + (dnsIndex != null ? dnsIndex.hashCode() : 0)) * 31;
        String str2 = this.url;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.isHttpRetry;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode3 + i;
    }

    @NotNull
    public String toString() {
        return "DnsRequest(id=" + this.id + ", dnsIndex=" + this.dnsIndex + ", url=" + this.url + ", isHttpRetry=" + this.isHttpRetry + ")";
    }

    public /* synthetic */ DnsRequest(String str, DnsIndex dnsIndex, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, dnsIndex, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? false : z);
    }
}
