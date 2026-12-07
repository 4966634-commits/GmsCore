package com.heytap.sports.recommend.service;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.sports.recommend.bean.DisabledCountriesResp;
import com.oplus.aiunit.vision.aj7;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ia6;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FeatureAvailabilityRuntime$coordinator$2$1 implements ia6 {
    public final /* synthetic */ FeatureAvailabilityRuntime a;

    public FeatureAvailabilityRuntime$coordinator$2$1(FeatureAvailabilityRuntime featureAvailabilityRuntime) {
        this.a = featureAvailabilityRuntime;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.ia6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation<? super List<String>> continuation) {
        FeatureAvailabilityRuntime$coordinator$2$1$fetch$1 featureAvailabilityRuntime$coordinator$2$1$fetch$1;
        if (continuation instanceof FeatureAvailabilityRuntime$coordinator$2$1$fetch$1) {
            featureAvailabilityRuntime$coordinator$2$1$fetch$1 = (FeatureAvailabilityRuntime$coordinator$2$1$fetch$1) continuation;
            int i = featureAvailabilityRuntime$coordinator$2$1$fetch$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                featureAvailabilityRuntime$coordinator$2$1$fetch$1.label = i - Integer.MIN_VALUE;
            } else {
                featureAvailabilityRuntime$coordinator$2$1$fetch$1 = new FeatureAvailabilityRuntime$coordinator$2$1$fetch$1(this, continuation);
            }
        }
        Object objA = featureAvailabilityRuntime$coordinator$2$1$fetch$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = featureAvailabilityRuntime$coordinator$2$1$fetch$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                f2b.o("FeatureAvailability", "queryDisabledCountries started, process=" + c0f.a() + ", endpoint=api/recommend/disabledCountries");
                aj7 aj7VarS = this.a.s();
                Map<String, Object> mapEmptyMap = MapsKt.emptyMap();
                featureAvailabilityRuntime$coordinator$2$1$fetch$1.label = 1;
                objA = aj7VarS.a(mapEmptyMap, featureAvailabilityRuntime$coordinator$2$1$fetch$1);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            BaseResponse baseResponse = (BaseResponse) objA;
            DisabledCountriesResp disabledCountriesResp = (DisabledCountriesResp) baseResponse.getBody();
            List<String> countries = disabledCountriesResp != null ? disabledCountriesResp.getCountries() : null;
            if (!baseResponse.isSuccess() || countries == null) {
                f2b.v("FeatureAvailability", "queryDisabledCountries failed, errorCode=" + baseResponse.getErrorCode());
                return null;
            }
            f2b.o("FeatureAvailability", "queryDisabledCountries succeeded, countryCount=" + countries.size());
            return countries;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            f2b.g("FeatureAvailability", "queryDisabledCountries error: " + e2.getMessage());
            return null;
        }
    }
}
