package com.heytap.sports.recommend.util;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.recommend.bean.DisabledCountriesCache;
import com.heytap.sports.recommend.util.FeatureAvailabilityPolicy;
import com.heytap.sportwatch.proto.RecommendProto;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010 \u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/heytap/sports/recommend/util/FeatureAvailabilityPolicy;", "", "<init>", "()V", "", "countryCode", "e", "(Ljava/lang/String;)Ljava/lang/String;", "", "countries", "f", "(Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/sports/recommend/bean/DisabledCountriesCache;", "cache", "", "nowMillis", "", "d", "(Lcom/heytap/sports/recommend/bean/DisabledCountriesCache;J)Z", "accountCountry", "disabledCountries", "Lkotlin/Function2;", "codesEqual", "b", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function2;)Z", "disabledByRegion", "Lcom/heytap/sportwatch/proto/RecommendProto$feature_availability_info;", CmcdData.STREAMING_FORMAT_HLS, "(Z)Lcom/heytap/sportwatch/proto/RecommendProto$feature_availability_info;", "isActive", "isConnected", "supportsAiCoach", "c", "(ZZZ)Z", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeatureAvailabilityPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureAvailabilityPolicy.kt\ncom/heytap/sports/recommend/util/FeatureAvailabilityPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1761#2,3:69\n*S KotlinDebug\n*F\n+ 1 FeatureAvailabilityPolicy.kt\ncom/heytap/sports/recommend/util/FeatureAvailabilityPolicy\n*L\n40#1:69,3\n*E\n"})
/* loaded from: classes7.dex */
public final class FeatureAvailabilityPolicy {

    @NotNull
    public static final FeatureAvailabilityPolicy a = new FeatureAvailabilityPolicy();

    public static final boolean g(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }

    public final boolean b(@NotNull String accountCountry, @NotNull List<String> disabledCountries, @NotNull Function2<? super String, ? super String, Boolean> codesEqual) {
        Intrinsics.checkNotNullParameter(accountCountry, "accountCountry");
        Intrinsics.checkNotNullParameter(disabledCountries, "disabledCountries");
        Intrinsics.checkNotNullParameter(codesEqual, "codesEqual");
        String strE = e(accountCountry);
        if (strE.length() == 0) {
            return false;
        }
        List<String> list = disabledCountries;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String strE2 = a.e((String) it.next());
            if (strE2.length() > 0 && codesEqual.invoke(strE, strE2).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(boolean isActive, boolean isConnected, boolean supportsAiCoach) {
        return isActive && isConnected && supportsAiCoach;
    }

    public final boolean d(@Nullable DisabledCountriesCache cache, long nowMillis) {
        if (cache == null) {
            return false;
        }
        long lastSuccessAtMillis = cache.getLastSuccessAtMillis();
        return lastSuccessAtMillis > 0 && nowMillis >= lastSuccessAtMillis && nowMillis - lastSuccessAtMillis < 86400000;
    }

    @NotNull
    public final String e(@Nullable String countryCode) {
        String upperCase;
        String string;
        if (countryCode == null || (string = StringsKt.trim((CharSequence) countryCode).toString()) == null) {
            upperCase = null;
        } else {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            upperCase = string.toUpperCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        return upperCase == null ? "" : upperCase;
    }

    @NotNull
    public final List<String> f(@NotNull List<String> countries) {
        Intrinsics.checkNotNullParameter(countries, "countries");
        return SequencesKt.toList(SequencesKt.distinct(SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(countries), new FeatureAvailabilityPolicy$normalizeDisabledCountries$1(this)), new Function1() { // from class: com.oplus.aiunit.vision.cj7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FeatureAvailabilityPolicy.g((String) obj));
            }
        })));
    }

    @NotNull
    public final RecommendProto.feature_availability_info h(boolean disabledByRegion) {
        RecommendProto.feature_availability_info feature_availability_infoVarBuild = RecommendProto.feature_availability_info.newBuilder().setProtocolVersion(1).addFeatures(RecommendProto.feature_availability_item.newBuilder().setFeatureCode(1001).setFeatureId("ai_coach").setAvailabilityCode(disabledByRegion ? 2 : 0).build()).build();
        Intrinsics.checkNotNullExpressionValue(feature_availability_infoVarBuild, "build(...)");
        return feature_availability_infoVarBuild;
    }
}
