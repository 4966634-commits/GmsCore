package com.oplus.aiunit.vision;

import android.telephony.TelephonyManager;
import androidx.autofill.HintConstants;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/t84;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class t84 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/t84$a;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "", "c", "()Z", "b", "TAG", "Ljava/lang/String;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.t84$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String a() {
            String upperCase;
            if (c()) {
                return b();
            }
            TelephonyManager telephonyManager = (TelephonyManager) jf8.a().getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            f2b.o("CountryUtil", "getCurCountryCode manager null:" + (telephonyManager == null));
            if (telephonyManager != null) {
                f2b.o("CountryUtil", "getCurCountryCode simState:" + telephonyManager.getSimState());
                if (telephonyManager.getSimState() != 5) {
                    upperCase = "";
                } else {
                    String networkCountryIso = telephonyManager.getNetworkCountryIso();
                    Intrinsics.checkNotNullExpressionValue(networkCountryIso, "getNetworkCountryIso(...)");
                    upperCase = networkCountryIso.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                }
                if (upperCase != null) {
                    return upperCase;
                }
            }
            return "";
        }

        public final String b() {
            String strU = hnh.m("ecg_region_control").u("ecg_region_area", "");
            f2b.o("CountryUtil", "getTestCountry : " + strU);
            Intrinsics.checkNotNull(strU);
            return strU;
        }

        public final boolean c() {
            boolean zH = hnh.m("ecg_region_control").h("ecg_region_test_open", false);
            f2b.o("CountryUtil", "isTestCountry:" + zH);
            return zH;
        }

        public Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final String a() {
        return INSTANCE.a();
    }
}
