package com.google.android.libraries.wear.companion.consent;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0001\u0015J$\u0010\f\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00070\rH'J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH'J,\u0010\u000f\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u0004j\b\u0012\u0004\u0012\u00020\u0010`\u00110\r2\u0006\u0010\u0012\u001a\u00020\u0013H&J,\u0010\n\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00070\u00032\u0006\u0010\u0014\u001a\u00020\u0013H&R6\u0010\u0002\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00070\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/consent/PrivacyConsentApi;", "", "consentInfo", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/common/result/Result;", "Lcom/google/android/libraries/wear/companion/consent/ConsentInfo;", "", "Lcom/google/android/libraries/wear/common/result/FailureOr;", "getConsentInfo$annotations", "()V", "getConsentInfo", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "requestConsents", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "requestPrivacyConsents", "requestPrivacyConsentsPerWatch", "Lcom/google/android/libraries/wear/companion/consent/PrivacyConsentApi$PrivacyConsentsError;", "Lcom/google/android/libraries/wear/common/result/SuccessOr;", "peerId", "", "nodeId", "PrivacyConsentsError", "java.com.google.android.libraries.wear.companion.consent_consent"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface PrivacyConsentApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/consent/PrivacyConsentApi$PrivacyConsentsError;", "", "<init>", "(Ljava/lang/String;I)V", "SUPERVISION_DISALLOWED", zza.zzb.zzg, "java.com.google.android.libraries.wear.companion.consent_consent"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class PrivacyConsentsError {
        public static final PrivacyConsentsError INVALID_PARAMETERS;
        public static final PrivacyConsentsError SUPERVISION_DISALLOWED;
        private static final /* synthetic */ PrivacyConsentsError[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            PrivacyConsentsError privacyConsentsError = new PrivacyConsentsError("SUPERVISION_DISALLOWED", 0);
            SUPERVISION_DISALLOWED = privacyConsentsError;
            PrivacyConsentsError privacyConsentsError2 = new PrivacyConsentsError(zza.zzb.zzg, 1);
            INVALID_PARAMETERS = privacyConsentsError2;
            PrivacyConsentsError[] privacyConsentsErrorArr = {privacyConsentsError, privacyConsentsError2};
            zza = privacyConsentsErrorArr;
            zzb = EnumEntriesKt.enumEntries(privacyConsentsErrorArr);
        }

        private PrivacyConsentsError(String str, int i) {
        }

        public static EnumEntries<PrivacyConsentsError> getEntries() {
            return zzb;
        }

        public static PrivacyConsentsError valueOf(String str) {
            return (PrivacyConsentsError) Enum.valueOf(PrivacyConsentsError.class, str);
        }

        public static PrivacyConsentsError[] values() {
            return (PrivacyConsentsError[]) zza.clone();
        }
    }

    @Deprecated(message = "This API is deprecated due to a privacy issue. Please use getConsentInfo instead.")
    static /* synthetic */ void getConsentInfo$annotations() {
    }

    ValueStream<Result<ConsentInfo, Unit>> getConsentInfo();

    ValueStream<Result<ConsentInfo, Unit>> getConsentInfo(String nodeId);

    @Deprecated(message = "This API is deprecated as it is known to be error prone. Please use requestPrivacyConsents instead.")
    SingleValueStream<Result<ConsentInfo, Unit>> requestConsents();

    @Deprecated(message = "This API is deprecated due to a privacy issue. Please use requestPrivacyConsentsPerWatch instead.")
    SingleValueStream<Unit> requestPrivacyConsents();

    SingleValueStream<Result<Unit, PrivacyConsentsError>> requestPrivacyConsentsPerWatch(String peerId);
}
