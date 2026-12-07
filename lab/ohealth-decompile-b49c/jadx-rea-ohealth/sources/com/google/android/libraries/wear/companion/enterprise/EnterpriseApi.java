package com.google.android.libraries.wear.companion.enterprise;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.watch.Watch;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0002\u000b\fJ\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/enterprise/EnterpriseApi;", "", "sendEnrollmentInfo", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/companion/enterprise/EnterpriseApi$SendEnrollmentIntentResult;", "enrollmentIntent", "", "unpairWithoutFactoryReset", "Lcom/google/android/libraries/wear/companion/enterprise/EnterpriseApi$DetachResult;", "watch", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "SendEnrollmentIntentResult", "DetachResult", "java.com.google.android.libraries.wear.companion.enterprise_enterprise"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface EnterpriseApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/enterprise/EnterpriseApi$DetachResult;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "CONNECTION_FAILED", "java.com.google.android.libraries.wear.companion.enterprise_enterprise"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class DetachResult {
        public static final DetachResult CONNECTION_FAILED;
        public static final DetachResult SUCCESS;
        private static final /* synthetic */ DetachResult[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            DetachResult detachResult = new DetachResult("SUCCESS", 0);
            SUCCESS = detachResult;
            DetachResult detachResult2 = new DetachResult("CONNECTION_FAILED", 1);
            CONNECTION_FAILED = detachResult2;
            DetachResult[] detachResultArr = {detachResult, detachResult2};
            zza = detachResultArr;
            zzb = EnumEntriesKt.enumEntries(detachResultArr);
        }

        private DetachResult(String str, int i) {
        }

        public static EnumEntries<DetachResult> getEntries() {
            return zzb;
        }

        public static DetachResult valueOf(String str) {
            return (DetachResult) Enum.valueOf(DetachResult.class, str);
        }

        public static DetachResult[] values() {
            return (DetachResult[]) zza.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/enterprise/EnterpriseApi$SendEnrollmentIntentResult;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "JSON_PARSE_FAILED", "java.com.google.android.libraries.wear.companion.enterprise_enterprise"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class SendEnrollmentIntentResult {
        public static final SendEnrollmentIntentResult JSON_PARSE_FAILED;
        public static final SendEnrollmentIntentResult SUCCESS;
        private static final /* synthetic */ SendEnrollmentIntentResult[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            SendEnrollmentIntentResult sendEnrollmentIntentResult = new SendEnrollmentIntentResult("SUCCESS", 0);
            SUCCESS = sendEnrollmentIntentResult;
            SendEnrollmentIntentResult sendEnrollmentIntentResult2 = new SendEnrollmentIntentResult("JSON_PARSE_FAILED", 1);
            JSON_PARSE_FAILED = sendEnrollmentIntentResult2;
            SendEnrollmentIntentResult[] sendEnrollmentIntentResultArr = {sendEnrollmentIntentResult, sendEnrollmentIntentResult2};
            zza = sendEnrollmentIntentResultArr;
            zzb = EnumEntriesKt.enumEntries(sendEnrollmentIntentResultArr);
        }

        private SendEnrollmentIntentResult(String str, int i) {
        }

        public static EnumEntries<SendEnrollmentIntentResult> getEntries() {
            return zzb;
        }

        public static SendEnrollmentIntentResult valueOf(String str) {
            return (SendEnrollmentIntentResult) Enum.valueOf(SendEnrollmentIntentResult.class, str);
        }

        public static SendEnrollmentIntentResult[] values() {
            return (SendEnrollmentIntentResult[]) zza.clone();
        }
    }

    SingleValueStream<SendEnrollmentIntentResult> sendEnrollmentInfo(String enrollmentIntent);

    SingleValueStream<DetachResult> unpairWithoutFactoryReset(Watch watch);
}
