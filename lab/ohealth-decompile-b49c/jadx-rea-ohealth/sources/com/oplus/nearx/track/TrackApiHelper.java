package com.oplus.nearx.track;

import android.util.Log;
import com.oplus.aiunit.vision.krg;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0007J\u0006\u0010\b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/nearx/track/TrackApiHelper;", "", "()V", "TAG", "", "checkUserRegion", "regionMark", "checkUserRegion$core_statistics_release", "getRegion", "core-statistics_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes12.dex */
public final class TrackApiHelper {
    public static final TrackApiHelper INSTANCE = new TrackApiHelper();
    private static String TAG = "Track.TrackApiHelper";

    private TrackApiHelper() {
    }

    @NotNull
    public final String checkUserRegion$core_statistics_release(@NotNull String regionMark) {
        Intrinsics.checkParameterIsNotNull(regionMark, "regionMark");
        String string = StringsKt.trim((CharSequence) regionMark).toString();
        Locale locale = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
        if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String upperCase = string.toUpperCase(locale);
        Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        if (new Regex("[A-Z]{2,4}").matches(upperCase)) {
            return upperCase;
        }
        String region = getRegion();
        if (region == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        String string2 = StringsKt.trim((CharSequence) region).toString();
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.getDefault()");
        if (string2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String upperCase2 = string2.toUpperCase(locale2);
        Intrinsics.checkExpressionValueIsNotNull(upperCase2, "(this as java.lang.String).toUpperCase(locale)");
        return upperCase2;
    }

    @NotNull
    public final String getRegion() {
        krg krgVar = krg.b;
        String strB = krgVar.b();
        if (strB.length() > 0) {
            Log.v(TAG, "==== getRegion【" + strB + "】 from RegionMark");
            return strB;
        }
        String strA = krgVar.a();
        if (strA.length() <= 0) {
            return "";
        }
        Log.v(TAG, "==== getRegion【" + strA + "】 from UserRegionCode");
        return strA;
    }
}
