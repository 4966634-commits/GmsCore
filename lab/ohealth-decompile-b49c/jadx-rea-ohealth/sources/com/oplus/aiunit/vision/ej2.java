package com.oplus.aiunit.vision;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TextAppearanceSpan;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.bean.CSStatData;
import com.heytap.health.core.widget.charts.utils.UIExtensionKt;
import com.oplus.aiunit.vision.t45;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010%\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\u0004\b%\u0010&\"\u001b\u0010,\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u001b\u0010/\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+¨\u00060"}, d2 = {"Ljava/time/LocalDate;", "startDate", "endDate", "", "n", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/lang/String;", "o", "Lcom/heytap/health/cervical_vertebra/bean/CSStatData;", "csStatData", "", "g", "(Lcom/heytap/health/cervical_vertebra/bean/CSStatData;)I", "", "beforeChart", "lowercase", "j", "(ZLjava/time/LocalDate;Ljava/time/LocalDate;Z)Ljava/lang/String;", TtmlNode.TAG_P, "(Lcom/heytap/health/cervical_vertebra/bean/CSStatData;)Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_MANIFEST, "()I", "", "timeSeconds", "e", "(J)Ljava/lang/String;", "", "textSize", "Landroid/text/SpannableString;", "f", "(JF)Landroid/text/SpannableString;", "startTime", "enTime", "", "Lcom/heytap/health/cervical_vertebra/bean/CSData;", "csDataList", "q", "(JJLjava/util/List;)Lcom/heytap/health/cervical_vertebra/bean/CSStatData;", "Ljava/text/DecimalFormat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/text/DecimalFormat;", "CS_DECIMAL_FORMAT", "b", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "CS_DECIMAL_FORMAT_1", "cervical_vertebra_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCSExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSExtension.kt\ncom/heytap/health/cervical_vertebra/util/CSExtensionKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,359:1\n1869#2,2:360\n*S KotlinDebug\n*F\n+ 1 CSExtension.kt\ncom/heytap/health/cervical_vertebra/util/CSExtensionKt\n*L\n335#1:360,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ej2 {

    @NotNull
    public static final Lazy a;

    @NotNull
    public static final Lazy b;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        a = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.cj2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ej2.d();
            }
        });
        b = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.dj2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ej2.c();
            }
        });
    }

    public static final DecimalFormat c() {
        DecimalFormat decimalFormat = new DecimalFormat("0.#", DecimalFormatSymbols.getInstance());
        decimalFormat.setRoundingMode(RoundingMode.HALF_EVEN);
        return decimalFormat;
    }

    public static final DecimalFormat d() {
        DecimalFormat decimalFormat = new DecimalFormat("0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_EVEN);
        return decimalFormat;
    }

    @NotNull
    public static final String e(long j) {
        if (j <= 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String strF = xt7.f(com.heytap.health.health_base.R$string.health_base_minute);
            Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
            String str = String.format(strF, Arrays.copyOf(new Object[]{"-- "}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (j < 3600) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String strF2 = xt7.f(com.heytap.health.health_base.R$string.health_base_minute);
            Intrinsics.checkNotNullExpressionValue(strF2, "findString(...)");
            String str2 = String.format(strF2, Arrays.copyOf(new Object[]{h().format(Float.valueOf(j / 60.0f))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        long j2 = j / 3600;
        float f = (j % 3600.0f) / 60;
        if (f <= 0.0f) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String strF3 = xt7.f(com.heytap.health.health_base.R$string.health_base_time_hour);
            Intrinsics.checkNotNullExpressionValue(strF3, "findString(...)");
            String str3 = String.format(strF3, Arrays.copyOf(new Object[]{String.valueOf(j2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        String strF4 = xt7.f(com.heytap.health.health_base.R$string.health_base_hour_minute);
        Intrinsics.checkNotNullExpressionValue(strF4, "findString(...)");
        String str4 = String.format(strF4, Arrays.copyOf(new Object[]{String.valueOf(j2), h().format(Float.valueOf(f))}, 2));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        return str4;
    }

    @NotNull
    public static final SpannableString f(long j, float f) {
        float f2 = j / 60.0f;
        if (j <= 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String strF = xt7.f(com.heytap.health.health_base.R$string.health_base_hour_minute);
            Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
            String str = String.format(strF, Arrays.copyOf(new Object[]{"--", "--"}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "--", 0, false, 6, (Object) null);
            int i = iIndexOf$default + 2;
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, "--", 0, false, 6, (Object) null);
            int i2 = 2 + iLastIndexOf$default;
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(f), false), iIndexOf$default, i, 33);
            spannableString.setSpan(new TextAppearanceSpan(jf8.a(), 0), iIndexOf$default, i, 33);
            spannableString.setSpan(new StyleSpan(0), iIndexOf$default, i, 33);
            spannableString.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(f), false), iLastIndexOf$default, i2, 33);
            spannableString.setSpan(new TextAppearanceSpan(jf8.a(), 0), iLastIndexOf$default, i2, 33);
            spannableString.setSpan(new StyleSpan(0), iLastIndexOf$default, i2, 33);
            return spannableString;
        }
        if (f2 < 60.0f) {
            String str2 = h().format(Float.valueOf(f2));
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String strF2 = xt7.f(com.heytap.health.health_base.R$string.health_base_minute);
            Intrinsics.checkNotNullExpressionValue(strF2, "findString(...)");
            String str3 = String.format(strF2, Arrays.copyOf(new Object[]{str2}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            Intrinsics.checkNotNull(str2);
            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str3, str2, 0, false, 6, (Object) null);
            int length = str2.length() + iIndexOf$default2;
            SpannableString spannableString2 = new SpannableString(str3);
            spannableString2.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(f), false), iIndexOf$default2, length, 33);
            spannableString2.setSpan(new StyleSpan(0), iIndexOf$default2, length, 33);
            spannableString2.setSpan(new TextAppearanceSpan(jf8.a(), 0), 0, str2.length(), 33);
            spannableString2.setSpan(new StyleSpan(0), 0, str2.length(), 33);
            return spannableString2;
        }
        float f3 = 60;
        String strValueOf = String.valueOf((int) (f2 / f3));
        float f4 = f2 % f3;
        String str4 = h().format(Float.valueOf(f4));
        if (f4 <= 0.0f) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String strF3 = xt7.f(com.heytap.health.health_base.R$string.health_base_time_hour);
            Intrinsics.checkNotNullExpressionValue(strF3, "findString(...)");
            String str5 = String.format(strF3, Arrays.copyOf(new Object[]{strValueOf}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            int iIndexOf$default3 = StringsKt.indexOf$default((CharSequence) str5, strValueOf, 0, false, 6, (Object) null);
            int length2 = strValueOf.length() + iIndexOf$default3;
            SpannableString spannableString3 = new SpannableString(str5);
            spannableString3.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(f), false), iIndexOf$default3, length2, 33);
            spannableString3.setSpan(new TextAppearanceSpan(jf8.a(), 0), iIndexOf$default3, length2, 33);
            spannableString3.setSpan(new StyleSpan(0), iIndexOf$default3, length2, 33);
            return spannableString3;
        }
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        String strF4 = xt7.f(com.heytap.health.health_base.R$string.health_base_hour_minute);
        Intrinsics.checkNotNullExpressionValue(strF4, "findString(...)");
        String str6 = String.format(strF4, Arrays.copyOf(new Object[]{strValueOf, str4}, 2));
        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
        int iIndexOf$default4 = StringsKt.indexOf$default((CharSequence) str6, strValueOf, 0, false, 6, (Object) null);
        int length3 = strValueOf.length() + iIndexOf$default4;
        Intrinsics.checkNotNull(str4);
        int iLastIndexOf$default2 = StringsKt.lastIndexOf$default((CharSequence) str6, str4, 0, false, 6, (Object) null);
        int length4 = str4.length() + iLastIndexOf$default2;
        SpannableString spannableString4 = new SpannableString(str6);
        spannableString4.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(f), false), iIndexOf$default4, length3, 33);
        spannableString4.setSpan(new TextAppearanceSpan(jf8.a(), 0), iIndexOf$default4, length3, 33);
        spannableString4.setSpan(new StyleSpan(0), iIndexOf$default4, length3, 33);
        spannableString4.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(f), false), iLastIndexOf$default2, length4, 33);
        spannableString4.setSpan(new TextAppearanceSpan(jf8.a(), 0), iLastIndexOf$default2, length4, 33);
        spannableString4.setSpan(new StyleSpan(0), iLastIndexOf$default2, length4, 33);
        return spannableString4;
    }

    public static final int g(@NotNull CSStatData csStatData) {
        Intrinsics.checkNotNullParameter(csStatData, "csStatData");
        if (csStatData.getWearingSeconds() < 3600) {
            return 0;
        }
        int goodSeconds = csStatData.getGoodSeconds() + csStatData.getMildSeconds() + csStatData.getHeavySeconds();
        if (csStatData.getGoodSeconds() / (RangesKt.coerceAtLeast(goodSeconds, 1) * 1.0f) >= 0.8f) {
            return 1;
        }
        return ((float) csStatData.getHeavySeconds()) / (((float) RangesKt.coerceAtLeast(goodSeconds, 1)) * 1.0f) >= 0.5f ? 4 : 2;
    }

    @NotNull
    public static final DecimalFormat h() {
        return (DecimalFormat) a.getValue();
    }

    @NotNull
    public static final DecimalFormat i() {
        return (DecimalFormat) b.getValue();
    }

    @NotNull
    public static final String j(boolean z, @NotNull LocalDate startDate, @NotNull LocalDate endDate, boolean z2) {
        String strF;
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        t45.Companion companion = t45.INSTANCE;
        if (companion.a(startDate, endDate) == 6) {
            if (startDate.getDayOfWeek() != DayOfWeek.MONDAY) {
                return n(startDate, endDate);
            }
            if (z) {
                strF = xt7.f(z2 ? com.heytap.health.cervical_vertebra.R$string.health_cs_last_week_lowercase : com.heytap.health.cervical_vertebra.R$string.health_cs_last_week);
            } else {
                strF = xt7.f(z2 ? com.heytap.health.cervical_vertebra.R$string.health_cs_this_week_lowercase : com.heytap.health.cervical_vertebra.R$string.health_cs_this_week);
            }
            Intrinsics.checkNotNull(strF);
            return strF;
        }
        if (companion.b(startDate, endDate) == 11) {
            if (startDate.getMonthValue() != 1) {
                return o(startDate, endDate);
            }
            String strD = op9.d(companion.e(startDate), "yyyy");
            Intrinsics.checkNotNull(strD);
            return strD;
        }
        if (startDate.getDayOfMonth() != 1) {
            return n(startDate, endDate);
        }
        String strD2 = op9.d(companion.e(startDate), "MMM");
        Intrinsics.checkNotNull(strD2);
        return strD2;
    }

    public static /* synthetic */ String k(boolean z, LocalDate localDate, LocalDate localDate2, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        return j(z, localDate, localDate2, z2);
    }

    @NotNull
    public static final String l() {
        return xim.o() > 19 ? "com.oplus.melody" : (Build.VERSION.SDK_INT < 30 || !xim.x()) ? "com.coloros.oppopods" : "com.oneplus.twspods";
    }

    public static final int m() throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            packageInfo = jf8.a().getPackageManager().getPackageInfo(l(), 1);
        } catch (PackageManager.NameNotFoundException unused) {
            f2b.g("CSExtension", "getHeadsetVersionCode not this package");
            packageInfo = null;
        }
        if (packageInfo != null) {
            return packageInfo.versionCode;
        }
        return 0;
    }

    @NotNull
    public static final String n(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        t45.Companion companion = t45.INSTANCE;
        long jE = companion.e(startDate);
        long jE2 = companion.e(endDate);
        return op9.d(jE, "MMMdd") + "-" + op9.d(jE2, "MMMdd");
    }

    @NotNull
    public static final String o(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        t45.Companion companion = t45.INSTANCE;
        long jE = companion.e(startDate);
        long jE2 = companion.e(endDate);
        return op9.d(jE, "yyyyMMM") + "-" + op9.d(jE2, "yyyyMMM");
    }

    @NotNull
    public static final String p(@NotNull CSStatData csStatData) {
        Intrinsics.checkNotNullParameter(csStatData, "csStatData");
        int iG = g(csStatData);
        String strF = 1 == iG ? xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_good) : 4 == iG ? xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_heavy_weight_bearing) : 2 == iG ? xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_light_weight_bearing) : csStatData.getWearingSeconds() > 0 ? e(csStatData.getWearingSeconds()) : xt7.f(com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_card_no_data);
        return strF == null ? "" : strF;
    }

    @NotNull
    public static final CSStatData q(long j, long j2, @NotNull List<CSData> csDataList) {
        Intrinsics.checkNotNullParameter(csDataList, "csDataList");
        CSStatData cSStatData = new CSStatData(j, j2, 0, 0L, 0L, 0, 0, 0, 252, null);
        long wearSeconds = 0;
        int i = 0;
        int goodSeconds = 0;
        int mildSeconds = 0;
        int heavySeconds = 0;
        int i2 = 0;
        int i3 = 0;
        long lowHeadSeconds = 0;
        for (CSData cSData : csDataList) {
            wearSeconds += cSData.getWearSeconds();
            lowHeadSeconds += cSData.getLowHeadSeconds();
            goodSeconds += cSData.getGoodSeconds();
            mildSeconds += cSData.getMildSeconds();
            heavySeconds += cSData.getHeavySeconds();
            i += cSData.getWearSeconds() >= 3600 ? 1 : 0;
            i2 += (cSData.getWearSeconds() < 3600 || !cSData.isGood()) ? 0 : 1;
            if (cSData.getWearSeconds() >= 3600) {
                cSData.isLight();
            }
            i3 += (cSData.getWearSeconds() < 3600 || !cSData.isHeavy()) ? 0 : 1;
        }
        cSStatData.setState(i != 0 ? ((float) (i2 / i)) * 1.0f >= 0.8f ? 1 : ((float) (i3 / i)) * 1.0f >= 0.5f ? 4 : 2 : 0);
        cSStatData.setWearingSeconds(wearSeconds);
        cSStatData.setLowerHeadSeconds(lowHeadSeconds);
        cSStatData.setGoodSeconds(goodSeconds);
        cSStatData.setMildSeconds(mildSeconds);
        cSStatData.setHeavySeconds(heavySeconds);
        return cSStatData;
    }
}
