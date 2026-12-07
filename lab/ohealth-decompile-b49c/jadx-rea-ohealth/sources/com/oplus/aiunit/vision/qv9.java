package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.platform.account.webview.constant.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0012\u0018\u0000 \u000f2\u00020\u0001:\u0002\f\u0011BM\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/qv9;", "", "", Constants.KEY_WEB_URL, "", "header", com.heytap.accessory.constant.Constants.EXTRA_PARAMS, "configs", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", ExifInterface.GPS_DIRECTION_TRUE, "key", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/Object;", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "b", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "d", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class qv9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> header;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> params;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> configs;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0015R#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00168\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/qv9$a;", "", "<init>", "()V", "", Constants.KEY_WEB_URL, "e", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/qv9$a;", "key", "value", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/qv9$a;", "", "connectTime", "readTimeout", "writeTimeOut", "d", "(III)Lcom/oplus/aiunit/vision/qv9$a;", "Lcom/oplus/aiunit/vision/qv9;", "b", "()Lcom/oplus/aiunit/vision/qv9;", "Ljava/lang/String;", "", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "header", com.heytap.accessory.constant.Constants.EXTRA_PARAMS, "configs", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public String url;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Map<String, String> header = new ConcurrentHashMap();

        /* renamed from: c, reason: from kotlin metadata */
        public final Map<String, String> params = new ConcurrentHashMap();

        /* renamed from: d, reason: from kotlin metadata */
        public final Map<String, Object> configs = new ConcurrentHashMap();

        @NotNull
        public final a a(@NotNull String key, @NotNull String value) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            Intrinsics.checkParameterIsNotNull(value, "value");
            this.header.put(key, value);
            return this;
        }

        @NotNull
        public final qv9 b() {
            String str = this.url;
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("make sure you have correct url ..., current is null");
            }
            String str2 = this.url;
            if (str2 == null) {
                str2 = "";
            }
            return new qv9(str2, this.header, this.params, this.configs, null);
        }

        @NotNull
        public final Map<String, String> c() {
            return this.header;
        }

        @NotNull
        public final a d(int connectTime, int readTimeout, int writeTimeOut) {
            if (connectTime > 0) {
                this.configs.put("OKHTTP_CONNECT_TIME_OUT", Integer.valueOf(connectTime));
            }
            if (readTimeout > 0) {
                this.configs.put("OKHTTP_READ_TIME_OUT", Integer.valueOf(readTimeout));
            }
            if (writeTimeOut > 0) {
                this.configs.put("OKHTTP_WRITE_TIME_OUT", Integer.valueOf(writeTimeOut));
            }
            return this;
        }

        @NotNull
        public final a e(@NotNull String url) {
            Intrinsics.checkParameterIsNotNull(url, "url");
            this.url = url;
            return this;
        }
    }

    public qv9(String str, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3) {
        this.url = str;
        this.header = map;
        this.params = map2;
        this.configs = map3;
    }

    public final <T> T a(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Map<String, Object> map = this.configs;
        if (map != null) {
            return (T) map.get(key);
        }
        return null;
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
    public final String getUrl() {
        return this.url;
    }

    public /* synthetic */ qv9(String str, Map map, Map map2, Map map3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, map2, map3);
    }
}
