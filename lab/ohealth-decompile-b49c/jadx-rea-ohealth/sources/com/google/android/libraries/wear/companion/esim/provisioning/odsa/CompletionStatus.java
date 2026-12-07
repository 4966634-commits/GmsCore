package com.google.android.libraries.wear.companion.esim.provisioning.odsa;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus;", "", "<init>", "()V", "NotComplete", "Success", "SuccessWithoutDownload", "ProfileDownload", "NotEligible", "AuthenticationError", "SubscriptionError", "WebViewError", "CarrierError", "CellularDataRequired", "ServerFailure", "Forbidden", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$AuthenticationError;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$CarrierError;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$CellularDataRequired;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$Forbidden;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$NotComplete;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$NotEligible;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$ProfileDownload;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$ServerFailure;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$SubscriptionError;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$Success;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$SuccessWithoutDownload;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$WebViewError;", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa_odsa"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class CompletionStatus {

    @PublicApi
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$CarrierError;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa_odsa"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CarrierError extends CompletionStatus {

        /* renamed from: zza, reason: from toString */
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CarrierError(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ CarrierError copy$default(CarrierError carrierError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = carrierError.message;
            }
            return carrierError.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final CarrierError copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new CarrierError(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CarrierError) && Intrinsics.areEqual(this.message, ((CarrierError) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            String str = this.message;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
            sb.append("CarrierError(message=");
            sb.append(str);
            sb.append(")");
            return sb.toString();
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus$WebViewError;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/CompletionStatus;", Constants.KEY_WEB_URL, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa_odsa"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WebViewError extends CompletionStatus {

        /* renamed from: zza, reason: from toString */
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WebViewError(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ WebViewError copy$default(WebViewError webViewError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = webViewError.url;
            }
            return webViewError.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final WebViewError copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new WebViewError(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WebViewError) && Intrinsics.areEqual(this.url, ((WebViewError) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            String str = this.url;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 18);
            sb.append("WebViewError(url=");
            sb.append(str);
            sb.append(")");
            return sb.toString();
        }
    }

    private CompletionStatus() {
        throw null;
    }

    public /* synthetic */ CompletionStatus(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
