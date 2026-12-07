package com.oplus.aiunit.vision;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.platform.account.webview.constant.Constants;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0080\b\u0018\u0000 #2\u00020\u0001:\u0002\u0017\u001aBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\"\u0010\u000f¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/drn;", "", "", Constants.KEY_WEB_URL, "", "header", com.heytap.accessory.constant.Constants.EXTRA_PARAMS, "configs", "", TtmlNode.TAG_BODY, "requestMethod", "sign", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;[BLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "g", "b", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "d", "e", "[B", "()[B", "f", CmcdData.STREAMING_FORMAT_HLS, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.drn, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class TrackRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String url;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> header;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> params;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Object> configs;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final byte[] body;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String requestMethod;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String sign;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0012J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dR&\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010!R&\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b#\u0010!R&\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b$\u0010!R$\u0010+\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00101\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00104\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100¨\u00065"}, d2 = {"Lcom/oplus/aiunit/vision/drn$a;", "", "<init>", "()V", "", "value", "d", "([B)Lcom/oplus/aiunit/vision/drn$a;", "", "key", "b", "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/drn$a;", "", com.heytap.accessory.constant.Constants.EXTRA_PARAMS, "c", "(Ljava/util/Map;)Lcom/oplus/aiunit/vision/drn$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "f", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/drn$a;", "", "connectTime", "readTimeout", "writeTimeOut", "g", "(III)Lcom/oplus/aiunit/vision/drn$a;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, Constants.KEY_WEB_URL, "Lcom/oplus/aiunit/vision/drn;", "e", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/drn;", "", "Ljava/util/Map;", "getHeader$core_statistics_release", "()Ljava/util/Map;", "header", "getParams$core_statistics_release", "getConfigs$core_statistics_release", "configs", "[B", "getBody$core_statistics_release", "()[B", "setBody$core_statistics_release", "([B)V", TtmlNode.TAG_BODY, "Ljava/lang/String;", "getRequestMethod$core_statistics_release", "()Ljava/lang/String;", "setRequestMethod$core_statistics_release", "(Ljava/lang/String;)V", "requestMethod", "getSign$core_statistics_release", "setSign$core_statistics_release", "sign", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.drn$a */
    public static final class a {

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public byte[] body;

        /* renamed from: f, reason: from kotlin metadata */
        @Nullable
        public String sign;

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Map<String, String> header = new LinkedHashMap();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Map<String, String> params = new LinkedHashMap();

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Map<String, Object> configs = new LinkedHashMap();

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public String requestMethod = ShareTarget.METHOD_POST;

        public static /* synthetic */ a h(a aVar, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = 5000;
            }
            if ((i4 & 2) != 0) {
                i2 = 5000;
            }
            if ((i4 & 4) != 0) {
                i3 = 5000;
            }
            return aVar.g(i, i2, i3);
        }

        @NotNull
        public final a a(@NotNull String key, @NotNull String value) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            Intrinsics.checkParameterIsNotNull(value, "value");
            this.configs.put(key, value);
            return this;
        }

        @NotNull
        public final a b(@NotNull String key, @NotNull String value) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            Intrinsics.checkParameterIsNotNull(value, "value");
            this.header.put(key, value);
            return this;
        }

        @NotNull
        public final a c(@NotNull Map<String, String> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.params.putAll(params);
            return this;
        }

        @NotNull
        public final a d(@NotNull byte[] value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            this.body = value;
            return this;
        }

        @NotNull
        public final TrackRequest e(@NotNull String url) {
            Intrinsics.checkParameterIsNotNull(url, "url");
            return new TrackRequest(url, this.header, this.params, this.configs, this.body, this.requestMethod, this.sign);
        }

        @NotNull
        public final a f(@NotNull String value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            if (!Intrinsics.areEqual(value, ShareTarget.METHOD_POST) && !Intrinsics.areEqual(value, ShareTarget.METHOD_GET)) {
                throw new IllegalArgumentException("You should set requestMethod 'POST' or 'GET'");
            }
            this.requestMethod = value;
            return this;
        }

        @NotNull
        public final a g(int connectTime, int readTimeout, int writeTimeOut) {
            if (connectTime > 0) {
                this.configs.put("CONNECT_TIME_OUT", Integer.valueOf(connectTime));
            }
            if (readTimeout > 0) {
                this.configs.put("READ_TIME_OUT", Integer.valueOf(readTimeout));
            }
            if (writeTimeOut > 0) {
                this.configs.put("WRITE_TIME_OUT", Integer.valueOf(writeTimeOut));
            }
            return this;
        }

        @NotNull
        public final a i(@NotNull String value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            this.sign = value;
            return this;
        }
    }

    public TrackRequest(@NotNull String url, @NotNull Map<String, String> header, @NotNull Map<String, String> params, @NotNull Map<String, Object> configs, @Nullable byte[] bArr, @NotNull String requestMethod, @Nullable String str) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(header, "header");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(configs, "configs");
        Intrinsics.checkParameterIsNotNull(requestMethod, "requestMethod");
        this.url = url;
        this.header = header;
        this.params = params;
        this.configs = configs;
        this.body = bArr;
        this.requestMethod = requestMethod;
        this.sign = str;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final byte[] getBody() {
        return this.body;
    }

    @NotNull
    public final Map<String, Object> b() {
        return this.configs;
    }

    @NotNull
    public final Map<String, String> c() {
        return this.header;
    }

    @NotNull
    public final Map<String, String> d() {
        return this.params;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getRequestMethod() {
        return this.requestMethod;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackRequest)) {
            return false;
        }
        TrackRequest trackRequest = (TrackRequest) other;
        return Intrinsics.areEqual(this.url, trackRequest.url) && Intrinsics.areEqual(this.header, trackRequest.header) && Intrinsics.areEqual(this.params, trackRequest.params) && Intrinsics.areEqual(this.configs, trackRequest.configs) && Intrinsics.areEqual(this.body, trackRequest.body) && Intrinsics.areEqual(this.requestMethod, trackRequest.requestMethod) && Intrinsics.areEqual(this.sign, trackRequest.sign);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getSign() {
        return this.sign;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, String> map = this.header;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Map<String, String> map2 = this.params;
        int iHashCode3 = (iHashCode2 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map<String, Object> map3 = this.configs;
        int iHashCode4 = (iHashCode3 + (map3 != null ? map3.hashCode() : 0)) * 31;
        byte[] bArr = this.body;
        int iHashCode5 = (iHashCode4 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        String str2 = this.requestMethod;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.sign;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TrackRequest(url=" + this.url + ", header=" + this.header + ", params=" + this.params + ", configs=" + this.configs + ", body=" + Arrays.toString(this.body) + ", requestMethod=" + this.requestMethod + ", sign=" + this.sign + ")";
    }
}
