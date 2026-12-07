package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.es5;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0002¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/bcp;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface bcp {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/bcp$a;", "Lcom/oplus/aiunit/vision/bcp$c;", "Lcom/oplus/aiunit/vision/em0;", "", "str", "k6", "(Ljava/lang/String;)Ljava/lang/String;", IDeviceEvent.FLAG_MAC, "", "j0", "(Ljava/lang/String;)I", "", "F5", "()Z", "u4", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWeatherAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeatherAbility.kt\ncom/heytap/wearable/watch/weather/ability/WeatherAbility$DeviceInfo\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,156:1\n31#2,5:157\n31#2,5:162\n31#2,5:167\n31#2,5:172\n*S KotlinDebug\n*F\n+ 1 WeatherAbility.kt\ncom/heytap/wearable/watch/weather/ability/WeatherAbility$DeviceInfo\n*L\n109#1:157,5\n117#1:162,5\n145#1:167,5\n152#1:172,5\n*E\n"})
    public interface a extends c, em0 {
        /* JADX WARN: Multi-variable type inference failed */
        default boolean F5() {
            if (this instanceof DeviceModel) {
                DeviceModel deviceModel = (DeviceModel) this;
                return deviceModel.getWatch3() || deviceModel.I7() || deviceModel.S5() || N0();
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default int j0(@NotNull String mac) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            if (deviceModel.j8() || deviceModel.I7()) {
                return hnh.l().p("band_weather_unit_" + mac, 0);
            }
            if (!deviceModel.S5() && !N0()) {
                return 0;
            }
            int iO = hnh.l().o("band_weather_unit_" + mac);
            if (iO != -1) {
                return iO;
            }
            String strA = nl0.a(jf8.a());
            Intrinsics.checkNotNull(strA);
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = strA.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (TextUtils.equals("US", upperCase)) {
                f2b.o("HtWeather_WeatherAbility", "getWeatherUnit: auto set US");
                hnh.l().z("band_weather_unit_" + mac, 1);
                hep.C().Y();
                return 1;
            }
            f2b.o("HtWeather_WeatherAbility", "getWeatherUnit: auto set not US");
            hnh.l().z("band_weather_unit_" + mac, 0);
            hep.C().Y();
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Nullable
        default String k6(@Nullable String str) {
            if (this instanceof DeviceModel) {
                return ((DeviceModel) this).J7() ? zpl.c(str, 32) : str;
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean u4() {
            if (this instanceof DeviceModel) {
                return ((DeviceModel) this).F7();
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/bcp$b;", "", "<init>", "()V", "", "b", "I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "MODEL_NONE", "c", "MODEL_NOTIFYDEVICE", "d", "MODEL_SENDDATA", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.bcp$b, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        public static final int MODEL_NONE = -1;

        /* renamed from: c, reason: from kotlin metadata */
        public static final int MODEL_NOTIFYDEVICE = 1;

        /* renamed from: d, reason: from kotlin metadata */
        public static final int MODEL_SENDDATA = 2;

        public final int a() {
            return MODEL_NONE;
        }

        public final int b() {
            return MODEL_NOTIFYDEVICE;
        }

        public final int c() {
            return MODEL_SENDDATA;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/bcp$c;", "Lcom/oplus/aiunit/vision/fm0;", "", "T0", "()Z", "N0", "d6", "g3", "c1", "z0", "s5", "", "R0", "()I", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWeatherAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeatherAbility.kt\ncom/heytap/wearable/watch/weather/ability/WeatherAbility$Mode\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,156:1\n31#2,5:157\n31#2,5:162\n31#2,5:167\n31#2,5:172\n31#2,5:177\n31#2,5:182\n31#2,5:187\n31#2,5:192\n*S KotlinDebug\n*F\n+ 1 WeatherAbility.kt\ncom/heytap/wearable/watch/weather/ability/WeatherAbility$Mode\n*L\n49#1:157,5\n53#1:162,5\n61#1:167,5\n65#1:172,5\n69#1:177,5\n73#1:182,5\n77#1:187,5\n85#1:192,5\n*E\n"})
    public interface c extends fm0 {
        /* JADX WARN: Multi-variable type inference failed */
        default boolean N0() {
            if (this instanceof DeviceModel) {
                return ((DeviceModel) this).D8(es5.BaseDevice.a.b.c);
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default int R0() {
            if (this instanceof DeviceModel) {
                DeviceModel deviceModel = (DeviceModel) this;
                return (deviceModel.P7() || N0()) ? bcp.INSTANCE.c() : (deviceModel.F7() || deviceModel.j8() || deviceModel.I7()) ? bcp.INSTANCE.b() : bcp.INSTANCE.a();
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean T0() {
            if (this instanceof DeviceModel) {
                DeviceModel deviceModel = (DeviceModel) this;
                return deviceModel.j8() || deviceModel.I7() || deviceModel.S5() || N0();
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean c1() {
            if (this instanceof DeviceModel) {
                return ((DeviceModel) this).S5() || N0();
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean d6() {
            if (this instanceof DeviceModel) {
                return (((DeviceModel) this).S5() || N0()) ? false : true;
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean g3() {
            if (this instanceof DeviceModel) {
                return ((DeviceModel) this).S5() || N0();
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean s5() {
            if (this instanceof DeviceModel) {
                return ((DeviceModel) this).S5();
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean z0() {
            if (this instanceof DeviceModel) {
                return ((DeviceModel) this).S5() || N0();
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }
    }
}
