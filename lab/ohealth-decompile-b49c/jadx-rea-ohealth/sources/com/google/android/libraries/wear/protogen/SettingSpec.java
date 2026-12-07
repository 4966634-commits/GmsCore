package com.google.android.libraries.wear.protogen;

import androidx.annotation.Keep;
import androidx.exifinterface.media.ExifInterface;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.f98;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Keep
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 **\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003+,*B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u00128&X¦\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001f\u001a\u0004\u0018\u00018\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b \u0010\u000eR\"\u0010%\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\"8$X¤\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001c\u0010)\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010&8$X¤\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0001\u0002-.\u0082\u0002\u0004\n\u0002\b9¨\u0006/"}, d2 = {"Lcom/google/android/libraries/wear/protogen/SettingSpec;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "payload", "", "toBytes", "(Ljava/lang/Object;)[B", "bytes", "fromBytes", "([B)Ljava/lang/Object;", "", "getName", "()Ljava/lang/String;", "name", "getFeatureName", "featureName", "Ljava/lang/Class;", "getPayloadType", "()Ljava/lang/Class;", "payloadType", "Lcom/google/common/collect/ImmutableList;", "Lcom/google/android/libraries/wear/protogen/App;", "getReaders", "()Lcom/google/common/collect/ImmutableList;", "readers", "getWriters", "writers", "getFallbackValue", "()Ljava/lang/Object;", "fallbackValue", "getPath", "path", "Lcom/oplus/aiunit/vision/f98;", "getToBytesConverter", "()Lcom/oplus/aiunit/vision/f98;", "toBytesConverter", "Lcom/google/android/libraries/wear/protogen/SettingSpec$FromBytesConverter;", "getFromBytesConverter", "()Lcom/google/android/libraries/wear/protogen/SettingSpec$FromBytesConverter;", "fromBytesConverter", "Companion", "FromBytesConverter", "Builder", "Lcom/google/android/libraries/wear/protogen/SharedSetting;", "Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting;", "java.com.google.android.libraries.wear.protogen_protogen"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class SettingSpec<T> {
    public static final e Companion = new e(null);

    @Keep
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0014\b\u0002\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00028\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00028\u00022\u0006\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\tJ\"\u0010\u000e\u001a\u00028\u00022\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\b\u00028\u00010\fH&ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00028\u00022\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010\"\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00028\u00022\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010\"\u00020\u0011H&¢\u0006\u0004\b\u0016\u0010\u0014J'\u0010\u001a\u001a\u00028\u00022\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00028\u00022\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00028\u00022\u0006\u0010 \u001a\u00028\u0001H&¢\u0006\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b9¨\u0006#"}, d2 = {"Lcom/google/android/libraries/wear/protogen/SettingSpec$Builder;", ExifInterface.GPS_DIRECTION_TRUE, "B", "", "<init>", "()V", "", "name", "setName", "(Ljava/lang/String;)Lcom/google/android/libraries/wear/protogen/SettingSpec$Builder;", "featureName", "setFeatureName", "Ljava/lang/Class;", "payloadClass", "setPayloadType", "(Ljava/lang/Class;)Lcom/google/android/libraries/wear/protogen/SettingSpec$Builder;", "", "Lcom/google/android/libraries/wear/protogen/App;", "readers", "setReaders", "([Lcom/google/android/libraries/wear/protogen/App;)Lcom/google/android/libraries/wear/protogen/SettingSpec$Builder;", "writers", "setWriters", "Lcom/oplus/aiunit/vision/f98;", "", "toBytesConverter", "setToBytesConverter", "(Lcom/oplus/aiunit/vision/f98;)Lcom/google/android/libraries/wear/protogen/SettingSpec$Builder;", "Lcom/google/android/libraries/wear/protogen/SettingSpec$FromBytesConverter;", "fromBytesConverter", "setFromBytesConverter", "(Lcom/google/android/libraries/wear/protogen/SettingSpec$FromBytesConverter;)Lcom/google/android/libraries/wear/protogen/SettingSpec$Builder;", "fallbackValue", "setFallbackValue", "(Ljava/lang/Object;)Lcom/google/android/libraries/wear/protogen/SettingSpec$Builder;", "java.com.google.android.libraries.wear.protogen_protogen"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Builder<T, B extends Builder<T, B>> {
        public abstract B setFallbackValue(T fallbackValue);

        public abstract B setFeatureName(String featureName);

        public abstract B setFromBytesConverter(FromBytesConverter<T> fromBytesConverter);

        public abstract B setName(String name);

        public abstract B setPayloadType(Class<T> payloadClass);

        public abstract B setReaders(App... readers);

        public abstract B setToBytesConverter(f98<T, byte[]> toBytesConverter);

        public abstract B setWriters(App... writers);
    }

    @Keep
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\bg\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/protogen/SettingSpec$FromBytesConverter;", ExifInterface.GPS_DIRECTION_TRUE, "", "parseFrom", "bytes", "", "([B)Ljava/lang/Object;", "java.com.google.android.libraries.wear.protogen_protogen"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface FromBytesConverter<T> {
        T parseFrom(byte[] bytes) throws IOException;
    }

    private SettingSpec() {
    }

    public final T fromBytes(byte[] bytes) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        FromBytesConverter<T> fromBytesConverter = getFromBytesConverter();
        if (fromBytesConverter != null) {
            return fromBytesConverter.parseFrom(bytes);
        }
        return null;
    }

    public abstract T getFallbackValue();

    public abstract String getFeatureName();

    public abstract FromBytesConverter<T> getFromBytesConverter();

    public abstract String getName();

    public final String getPath() {
        String featureName = getFeatureName();
        String name = getName();
        StringBuilder sb = new StringBuilder(String.valueOf(featureName).length() + 19 + String.valueOf(name).length());
        sb.append("/protogensettings/");
        sb.append(featureName);
        sb.append("/");
        sb.append(name);
        return sb.toString();
    }

    public abstract Class<T> getPayloadType();

    public abstract ImmutableList<App> getReaders();

    public abstract f98<T, byte[]> getToBytesConverter();

    public abstract ImmutableList<App> getWriters();

    public final byte[] toBytes(T payload) {
        f98<T, byte[]> toBytesConverter = getToBytesConverter();
        if (toBytesConverter != null) {
            return toBytesConverter.apply(payload);
        }
        return null;
    }

    public /* synthetic */ SettingSpec(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
