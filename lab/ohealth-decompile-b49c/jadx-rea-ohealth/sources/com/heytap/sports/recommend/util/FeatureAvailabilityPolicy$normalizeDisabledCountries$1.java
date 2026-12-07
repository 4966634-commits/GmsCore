package com.heytap.sports.recommend.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class FeatureAvailabilityPolicy$normalizeDisabledCountries$1 extends FunctionReferenceImpl implements Function1<String, String> {
    public FeatureAvailabilityPolicy$normalizeDisabledCountries$1(Object obj) {
        super(1, obj, FeatureAvailabilityPolicy.class, "normalizeCountryCode", "normalizeCountryCode(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String str) {
        return ((FeatureAvailabilityPolicy) this.receiver).e(str);
    }
}
