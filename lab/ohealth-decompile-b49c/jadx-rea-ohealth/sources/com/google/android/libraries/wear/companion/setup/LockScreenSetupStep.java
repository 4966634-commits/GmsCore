package com.google.android.libraries.wear.companion.setup;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfgp;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenType;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\nH&J\b\u0010\u000e\u001a\u00020\nH&J\b\u0010\u000f\u001a\u00020\u0010H&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "setUpLockScreen", "", "type", "Lcom/google/android/libraries/wear/companion/lockscreen/LockScreenType;", "finish", "skip", "navigateBack", "", "Error", "Status", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class LockScreenSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Error;", "", "<init>", "(Ljava/lang/String;I)V", "SKIPPED", "UNKNOWN", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Error {
        public static final Error SKIPPED;
        public static final Error UNKNOWN;
        private static final /* synthetic */ Error[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Error error = new Error("SKIPPED", 0);
            SKIPPED = error;
            Error error2 = new Error("UNKNOWN", 1);
            UNKNOWN = error2;
            Error[] errorArr = {error, error2};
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

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status;", "", "<init>", "()V", "NotStarted", "Started", zzfgp.zzc, "Success", "Failed", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status$Started;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status$Success;", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status;", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Error;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Error;)V", "getError", "()Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Error;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed extends Status {
            private final Error zza;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(Error error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.zza = error;
            }

            public static /* synthetic */ Failed copy$default(Failed failed, Error error, int i, Object obj) {
                if ((i & 1) != 0) {
                    error = failed.zza;
                }
                return failed.copy(error);
            }

            /* renamed from: component1, reason: from getter */
            public final Error getZza() {
                return this.zza;
            }

            public final Failed copy(Error error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Failed(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && this.zza == ((Failed) other).zza;
            }

            public final Error getError() {
                return this.zza;
            }

            public int hashCode() {
                return this.zza.hashCode();
            }

            public String toString() {
                return zzb.zza(this.zza, "Failed(error=", (byte) 14);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class InProgress extends Status {
            public static final InProgress INSTANCE = new InProgress();

            private InProgress() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof InProgress);
            }

            public int hashCode() {
                return -1813543796;
            }

            public String toString() {
                return zzfgp.zzc;
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NotStarted extends Status {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotStarted);
            }

            public int hashCode() {
                return 697839688;
            }

            public String toString() {
                return "NotStarted";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status$Started;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Started extends Status {
            public static final Started INSTANCE = new Started();

            private Started() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Started);
            }

            public int hashCode() {
                return 516636839;
            }

            public String toString() {
                return "Started";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends Status {
            public static final Success INSTANCE = new Success();

            private Success() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Success);
            }

            public int hashCode() {
                return 546652201;
            }

            public String toString() {
                return "Success";
            }
        }

        private Status() {
            throw null;
        }

        public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public abstract void finish();

    public abstract ValueStream<Status> getStatus();

    public abstract boolean navigateBack();

    public abstract void setUpLockScreen(LockScreenType type);

    public abstract void skip();
}
