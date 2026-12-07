package com.google.android.libraries.wear.companion.setup.steps.phoneswitching;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfgp;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "finish", "", "Status", "Error", "Task", "java.com.google.android.libraries.wear.companion.setup.steps.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class PhoneSwitchingSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Error;", "", "<init>", "(Ljava/lang/String;I)V", "API_ERROR", "ACCOUNTS_MISMATCH", "CONNECTION_ERROR", "CANCELLED", "java.com.google.android.libraries.wear.companion.setup.steps.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Error {
        public static final Error ACCOUNTS_MISMATCH;
        public static final Error API_ERROR;
        public static final Error CANCELLED;
        public static final Error CONNECTION_ERROR;
        private static final /* synthetic */ Error[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Error error = new Error("API_ERROR", 0);
            API_ERROR = error;
            Error error2 = new Error("ACCOUNTS_MISMATCH", 1);
            ACCOUNTS_MISMATCH = error2;
            Error error3 = new Error("CONNECTION_ERROR", 2);
            CONNECTION_ERROR = error3;
            Error error4 = new Error("CANCELLED", 3);
            CANCELLED = error4;
            Error[] errorArr = {error, error2, error3, error4};
            zza = errorArr;
            zzb = EnumEntriesKt.enumEntries(errorArr);
        }

        private Error(String str, int i) {
        }

        public static EnumEntries<Error> getEntries() {
            return zzb;
        }

        public static Error valueOf(String str) {
            return (Error) Enum.valueOf(Error.class, str);
        }

        public static Error[] values() {
            return (Error[]) zza.clone();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status;", "", "<init>", "()V", "toString", "", "NotStarted", zzfgp.zzc, "Success", "Failed", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status$Success;", "java.com.google.android.libraries.wear.companion.setup.steps.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status;", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Error;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Error;)V", "getError", "()Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Error;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed extends Status {

            /* renamed from: zza, reason: from toString */
            private final Error error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(Error error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public static /* synthetic */ Failed copy$default(Failed failed, Error error, int i, Object obj) {
                if ((i & 1) != 0) {
                    error = failed.error;
                }
                return failed.copy(error);
            }

            /* renamed from: component1, reason: from getter */
            public final Error getError() {
                return this.error;
            }

            public final Failed copy(Error error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Failed(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && this.error == ((Failed) other).error;
            }

            public final Error getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            @Override // com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep.Status
            public String toString() {
                Error error = this.error;
                StringBuilder sb = new StringBuilder(String.valueOf(error).length() + 14);
                sb.append("Failed(error=");
                sb.append(error);
                sb.append(")");
                return sb.toString();
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status;", "progress", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Task;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Task;)V", "getProgress", "()Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Task;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class InProgress extends Status {

            /* renamed from: zza, reason: from toString */
            private final Task progress;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InProgress(Task progress) {
                super(null);
                Intrinsics.checkNotNullParameter(progress, "progress");
                this.progress = progress;
            }

            public static /* synthetic */ InProgress copy$default(InProgress inProgress, Task task, int i, Object obj) {
                if ((i & 1) != 0) {
                    task = inProgress.progress;
                }
                return inProgress.copy(task);
            }

            /* renamed from: component1, reason: from getter */
            public final Task getProgress() {
                return this.progress;
            }

            public final InProgress copy(Task progress) {
                Intrinsics.checkNotNullParameter(progress, "progress");
                return new InProgress(progress);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof InProgress) && this.progress == ((InProgress) other).progress;
            }

            public final Task getProgress() {
                return this.progress;
            }

            public int hashCode() {
                return this.progress.hashCode();
            }

            @Override // com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep.Status
            public String toString() {
                Task task = this.progress;
                StringBuilder sb = new StringBuilder(String.valueOf(task).length() + 21);
                sb.append("InProgress(progress=");
                sb.append(task);
                sb.append(")");
                return sb.toString();
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NotStarted extends Status {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status;", "peerId", "", "<init>", "(Ljava/lang/String;)V", "getPeerId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.setup.steps.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends Status {

            /* renamed from: zza, reason: from toString */
            private final String peerId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(String peerId) {
                super(null);
                Intrinsics.checkNotNullParameter(peerId, "peerId");
                this.peerId = peerId;
            }

            public static /* synthetic */ Success copy$default(Success success, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = success.peerId;
                }
                return success.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPeerId() {
                return this.peerId;
            }

            public final Success copy(String peerId) {
                Intrinsics.checkNotNullParameter(peerId, "peerId");
                return new Success(peerId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.peerId, ((Success) other).peerId);
            }

            public final String getPeerId() {
                return this.peerId;
            }

            public int hashCode() {
                return this.peerId.hashCode();
            }

            @Override // com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep.Status
            public String toString() {
                String str = this.peerId;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 16);
                sb.append("Success(peerId=");
                sb.append(str);
                sb.append(")");
                return sb.toString();
            }
        }

        private Status() {
            throw null;
        }

        public String toString() {
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }

        public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Task;", "", "<init>", "(Ljava/lang/String;I)V", "STARTED", "CONNECTION_ESTABLISHED", "ACCOUNTS_MATCHED", "CREATE_CONNECTION_CONFIG", "FIND_CONNECTION_CONFIG", "SYNC_TIME_ON_WATCH", "REFRESH_WATCH_API", "progress", "", "getProgress", "()I", "java.com.google.android.libraries.wear.companion.setup.steps.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Task {
        public static final Task ACCOUNTS_MATCHED;
        public static final Task CONNECTION_ESTABLISHED;
        public static final Task CREATE_CONNECTION_CONFIG;
        public static final Task FIND_CONNECTION_CONFIG;
        public static final Task REFRESH_WATCH_API;
        public static final Task STARTED;
        public static final Task SYNC_TIME_ON_WATCH;
        private static final /* synthetic */ Task[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Task task = new Task("STARTED", 0);
            STARTED = task;
            Task task2 = new Task("CONNECTION_ESTABLISHED", 1);
            CONNECTION_ESTABLISHED = task2;
            Task task3 = new Task("ACCOUNTS_MATCHED", 2);
            ACCOUNTS_MATCHED = task3;
            Task task4 = new Task("CREATE_CONNECTION_CONFIG", 3);
            CREATE_CONNECTION_CONFIG = task4;
            Task task5 = new Task("FIND_CONNECTION_CONFIG", 4);
            FIND_CONNECTION_CONFIG = task5;
            Task task6 = new Task("SYNC_TIME_ON_WATCH", 5);
            SYNC_TIME_ON_WATCH = task6;
            Task task7 = new Task("REFRESH_WATCH_API", 6);
            REFRESH_WATCH_API = task7;
            Task[] taskArr = {task, task2, task3, task4, task5, task6, task7};
            zza = taskArr;
            zzb = EnumEntriesKt.enumEntries(taskArr);
        }

        private Task(String str, int i) {
        }

        public static EnumEntries<Task> getEntries() {
            return zzb;
        }

        public static Task valueOf(String str) {
            return (Task) Enum.valueOf(Task.class, str);
        }

        public static Task[] values() {
            return (Task[]) zza.clone();
        }

        public final int getProgress() {
            return ((ordinal() + 1) * 100) / values().length;
        }
    }

    public abstract void finish();

    public abstract ValueStream<Status> getStatus();
}
