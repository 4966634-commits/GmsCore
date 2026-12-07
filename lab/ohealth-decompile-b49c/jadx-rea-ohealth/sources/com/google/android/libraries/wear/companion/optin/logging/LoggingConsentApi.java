package com.google.android.libraries.wear.companion.optin.logging;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import kotlin.Deprecated;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H'J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/optin/logging/LoggingConsentApi;", "", "hasReportingConsent", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "", "requestReportingConsentOptIn", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "requestReportingConsentOptOut", "java.com.google.android.libraries.wear.companion.optin.logging_logging"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface LoggingConsentApi {
    @Deprecated(message = "Legacy API - Migrate to the new PrivacyConsentApi")
    ValueStream<Boolean> hasReportingConsent();

    @Deprecated(message = "Legacy API - Migrate to the new PrivacyConsentApi")
    SingleValueStream<SuccessOrFailure> requestReportingConsentOptIn();

    @Deprecated(message = "Legacy API - Migrate to the new PrivacyConsentApi")
    SingleValueStream<SuccessOrFailure> requestReportingConsentOptOut();
}
