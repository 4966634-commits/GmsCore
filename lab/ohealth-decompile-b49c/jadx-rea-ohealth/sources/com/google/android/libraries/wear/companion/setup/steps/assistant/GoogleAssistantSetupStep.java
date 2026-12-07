package com.google.android.libraries.wear.companion.setup.steps.assistant;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfgp;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.assistant.ErrorCode;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH&J\b\u0010\f\u001a\u00020\nH&J\b\u0010\r\u001a\u00020\u000eH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "setupAssistant", "", "finish", "skip", "navigateBack", "", "Status", "java.com.google.android.libraries.wear.companion.setup.steps.assistant_assistant"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class GoogleAssistantSetupStep implements SetupStep {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status;", "", "NotStarted", zzfgp.zzc, "Success", "Canceled", "UserSkipped", "Failed", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$Canceled;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$UserSkipped;", "java.com.google.android.libraries.wear.companion.setup.steps.assistant_assistant"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public interface Status {

        @PublicApi
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$Canceled;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status;", "<init>", "()V", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.assistant_assistant"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Canceled implements Status {
            public static final Canceled INSTANCE = new Canceled();

            private Canceled() {
            }

            public String toString() {
                return "Canceled";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status;", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/assistant/ErrorCode;", "<init>", "(Lcom/google/android/libraries/wear/companion/assistant/ErrorCode;)V", "getError", "()Lcom/google/android/libraries/wear/companion/assistant/ErrorCode;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.assistant_assistant"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements Status {

            /* renamed from: zza, reason: from toString */
            private final ErrorCode error;

            public Failed(ErrorCode error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public static /* synthetic */ Failed copy$default(Failed failed, ErrorCode errorCode, int i, Object obj) {
                if ((i & 1) != 0) {
                    errorCode = failed.error;
                }
                return failed.copy(errorCode);
            }

            /* renamed from: component1, reason: from getter */
            public final ErrorCode getError() {
                return this.error;
            }

            public final Failed copy(ErrorCode error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Failed(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && this.error == ((Failed) other).error;
            }

            public final ErrorCode getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                ErrorCode errorCode = this.error;
                StringBuilder sb = new StringBuilder(String.valueOf(errorCode).length() + 14);
                sb.append("Failed(error=");
                sb.append(errorCode);
                sb.append(")");
                return sb.toString();
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status;", "<init>", "()V", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.assistant_assistant"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class InProgress implements Status {
            public static final InProgress INSTANCE = new InProgress();

            private InProgress() {
            }

            public String toString() {
                return zzfgp.zzc;
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status;", "<init>", "()V", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.assistant_assistant"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NotStarted implements Status {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
            }

            public String toString() {
                return "NotStarted";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status;", "<init>", "()V", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.assistant_assistant"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Success implements Status {
            public static final Success INSTANCE = new Success();

            private Success() {
            }

            public String toString() {
                return "Success";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status$UserSkipped;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status;", "<init>", "()V", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.assistant_assistant"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class UserSkipped implements Status {
            public static final UserSkipped INSTANCE = new UserSkipped();

            private UserSkipped() {
            }

            public String toString() {
                return "UserSkipped";
            }
        }
    }

    public abstract void finish();

    public abstract ValueStream<Status> getStatus();

    public abstract boolean navigateBack();

    public abstract void setupAssistant();

    public abstract void skip();
}
