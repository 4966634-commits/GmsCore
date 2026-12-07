package com.google.android.libraries.wear.protogen;

import androidx.annotation.Keep;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.libraries.wear.protogen.SettingSpec;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Keep
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u0006*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0003\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/google/android/libraries/wear/protogen/SettingSpec;", "<init>", "()V", "Builder", "Companion", "Factory", "java.com.google.android.libraries.wear.protogen_protogen"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class WatchSpecificSetting<T> extends SettingSpec<T> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Keep
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting$Builder;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/google/android/libraries/wear/protogen/SettingSpec$Builder;", "<init>", "()V", "build", "Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting;", "java.com.google.android.libraries.wear.protogen_protogen"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Builder<T> extends SettingSpec.Builder<T, Builder<T>> {
        public abstract WatchSpecificSetting<T> build();
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\b\u0002H\u00060\bH\u0007ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b9¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting$Companion;", "", "<init>", "()V", "builder", "Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting$Builder;", ExifInterface.GPS_DIRECTION_TRUE, "payloadType", "Ljava/lang/Class;", "java.com.google.android.libraries.wear.protogen_protogen"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
            throw null;
        }

        @JvmStatic
        @Keep
        public final <T> Builder<T> builder(Class<T> payloadType) {
            Intrinsics.checkNotNullParameter(payloadType, "payloadType");
            return new c().setPayloadType(payloadType);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\u0010\u000fJK\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0002\u0010\u0012JF\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0007JK\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0002\u0010\u0016JK\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting$Factory;", "", "<init>", "()V", "intSetting", "Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting;", "", "name", "", "featureName", "readers", "", "Lcom/google/android/libraries/wear/protogen/App;", "writers", "fallbackValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting;", "booleanSetting", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting;", "stringSetting", "floatSetting", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Float;)Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting;", "longSetting", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;)Lcom/google/android/libraries/wear/protogen/WatchSpecificSetting;", "java.com.google.android.libraries.wear.protogen_protogen"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Factory {
        public static final Factory INSTANCE = new Factory();

        private Factory() {
        }

        @JvmStatic
        @JvmOverloads
        public static final WatchSpecificSetting<Boolean> booleanSetting(String name, String featureName, List<? extends App> readers, List<? extends App> writers) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            Intrinsics.checkNotNullParameter(readers, "readers");
            Intrinsics.checkNotNullParameter(writers, "writers");
            return booleanSetting$default(name, featureName, readers, writers, null, 16, null);
        }

        public static /* synthetic */ WatchSpecificSetting booleanSetting$default(String str, String str2, List list, List list2, Boolean bool, int i, Object obj) {
            if ((i & 16) != 0) {
                bool = null;
            }
            return booleanSetting(str, str2, list, list2, bool);
        }

        @JvmStatic
        @JvmOverloads
        public static final WatchSpecificSetting<Float> floatSetting(String name, String featureName, List<? extends App> readers, List<? extends App> writers) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            Intrinsics.checkNotNullParameter(readers, "readers");
            Intrinsics.checkNotNullParameter(writers, "writers");
            return floatSetting$default(name, featureName, readers, writers, null, 16, null);
        }

        public static /* synthetic */ WatchSpecificSetting floatSetting$default(String str, String str2, List list, List list2, Float f, int i, Object obj) {
            if ((i & 16) != 0) {
                f = null;
            }
            return floatSetting(str, str2, list, list2, f);
        }

        @JvmStatic
        @JvmOverloads
        public static final WatchSpecificSetting<Integer> intSetting(String name, String featureName, List<? extends App> readers, List<? extends App> writers) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            Intrinsics.checkNotNullParameter(readers, "readers");
            Intrinsics.checkNotNullParameter(writers, "writers");
            return intSetting$default(name, featureName, readers, writers, null, 16, null);
        }

        public static /* synthetic */ WatchSpecificSetting intSetting$default(String str, String str2, List list, List list2, Integer num, int i, Object obj) {
            if ((i & 16) != 0) {
                num = null;
            }
            return intSetting(str, str2, list, list2, num);
        }

        @JvmStatic
        @JvmOverloads
        public static final WatchSpecificSetting<Long> longSetting(String name, String featureName, List<? extends App> readers, List<? extends App> writers) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            Intrinsics.checkNotNullParameter(readers, "readers");
            Intrinsics.checkNotNullParameter(writers, "writers");
            return longSetting$default(name, featureName, readers, writers, null, 16, null);
        }

        public static /* synthetic */ WatchSpecificSetting longSetting$default(String str, String str2, List list, List list2, Long l, int i, Object obj) {
            if ((i & 16) != 0) {
                l = null;
            }
            return longSetting(str, str2, list, list2, l);
        }

        @JvmStatic
        @JvmOverloads
        public static final WatchSpecificSetting<String> stringSetting(String name, String featureName, List<? extends App> readers, List<? extends App> writers) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            Intrinsics.checkNotNullParameter(readers, "readers");
            Intrinsics.checkNotNullParameter(writers, "writers");
            return stringSetting$default(name, featureName, readers, writers, null, 16, null);
        }

        public static /* synthetic */ WatchSpecificSetting stringSetting$default(String str, String str2, List list, List list2, String str3, int i, Object obj) {
            if ((i & 16) != 0) {
                str3 = null;
            }
            return stringSetting(str, str2, list, list2, str3);
        }

        @JvmStatic
        @JvmOverloads
        public static final WatchSpecificSetting<Boolean> booleanSetting(String name, String featureName, List<? extends App> readers, List<? extends App> writers, Boolean fallbackValue) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            Intrinsics.checkNotNullParameter(readers, "readers");
            Intrinsics.checkNotNullParameter(writers, "writers");
            e eVar = SettingSpec.Companion;
            Builder<T> builder = WatchSpecificSetting.INSTANCE.builder(Boolean.TYPE);
            eVar.a(builder, name, featureName, readers, writers, fallbackValue);
            return builder.build();
        }

        @JvmStatic
        @JvmOverloads
        public static final WatchSpecificSetting<Float> floatSetting(String name, String featureName, List<? extends App> readers, List<? extends App> writers, Float fallbackValue) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            Intrinsics.checkNotNullParameter(readers, "readers");
            Intrinsics.checkNotNullParameter(writers, "writers");
            e eVar = SettingSpec.Companion;
            Builder<T> builder = WatchSpecificSetting.INSTANCE.builder(Float.TYPE);
            eVar.a(builder, name, featureName, readers, writers, fallbackValue);
            return builder.build();
        }

        @JvmStatic
        @JvmOverloads
        public static final WatchSpecificSetting<Integer> intSetting(String name, String featureName, List<? extends App> readers, List<? extends App> writers, Integer fallbackValue) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            Intrinsics.checkNotNullParameter(readers, "readers");
            Intrinsics.checkNotNullParameter(writers, "writers");
            e eVar = SettingSpec.Companion;
            Builder<T> builder = WatchSpecificSetting.INSTANCE.builder(Integer.TYPE);
            eVar.a(builder, name, featureName, readers, writers, fallbackValue);
            return builder.build();
        }

        @JvmStatic
        @JvmOverloads
        public static final WatchSpecificSetting<Long> longSetting(String name, String featureName, List<? extends App> readers, List<? extends App> writers, Long fallbackValue) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            Intrinsics.checkNotNullParameter(readers, "readers");
            Intrinsics.checkNotNullParameter(writers, "writers");
            e eVar = SettingSpec.Companion;
            Builder<T> builder = WatchSpecificSetting.INSTANCE.builder(Long.TYPE);
            eVar.a(builder, name, featureName, readers, writers, fallbackValue);
            return builder.build();
        }

        @JvmStatic
        @JvmOverloads
        public static final WatchSpecificSetting<String> stringSetting(String name, String featureName, List<? extends App> readers, List<? extends App> writers, String fallbackValue) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            Intrinsics.checkNotNullParameter(readers, "readers");
            Intrinsics.checkNotNullParameter(writers, "writers");
            e eVar = SettingSpec.Companion;
            Builder<T> builder = WatchSpecificSetting.INSTANCE.builder(String.class);
            eVar.a(builder, name, featureName, readers, writers, fallbackValue);
            return builder.build();
        }
    }

    public WatchSpecificSetting() {
        super(null);
    }

    @JvmStatic
    @Keep
    public static final <T> Builder<T> builder(Class<T> cls) {
        return INSTANCE.builder(cls);
    }
}
