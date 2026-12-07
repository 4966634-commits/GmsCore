package com.google.android.libraries.wear.companion.esim.provisioning.common.steps;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.EuiccError;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/common/steps/ConfirmDownloadSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/common/steps/ConfirmDownloadSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "finish", "", "State", "Status", "java.com.google.android.libraries.wear.companion.esim.provisioning.common.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class ConfirmDownloadSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/common/steps/ConfirmDownloadSetupStep$State;", "", "<init>", "(Ljava/lang/String;I)V", "IN_PROGRESS", "AVAILABLE", "UNAVAILABLE", "ALREADY_INSTALLED", "DEVICE_CONNECTION_ERROR", "BUSY", "EUICC_ERROR", "CONTINUE", "FAILURE", "java.com.google.android.libraries.wear.companion.esim.provisioning.common.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class State {
        public static final State ALREADY_INSTALLED;
        public static final State AVAILABLE;
        public static final State BUSY;
        public static final State CONTINUE;
        public static final State DEVICE_CONNECTION_ERROR;
        public static final State EUICC_ERROR;
        public static final State FAILURE;
        public static final State IN_PROGRESS;
        public static final State UNAVAILABLE;
        private static final /* synthetic */ State[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            State state = new State("IN_PROGRESS", 0);
            IN_PROGRESS = state;
            State state2 = new State("AVAILABLE", 1);
            AVAILABLE = state2;
            State state3 = new State("UNAVAILABLE", 2);
            UNAVAILABLE = state3;
            State state4 = new State("ALREADY_INSTALLED", 3);
            ALREADY_INSTALLED = state4;
            State state5 = new State("DEVICE_CONNECTION_ERROR", 4);
            DEVICE_CONNECTION_ERROR = state5;
            State state6 = new State("BUSY", 5);
            BUSY = state6;
            State state7 = new State("EUICC_ERROR", 6);
            EUICC_ERROR = state7;
            State state8 = new State("CONTINUE", 7);
            CONTINUE = state8;
            State state9 = new State("FAILURE", 8);
            FAILURE = state9;
            State[] stateArr = {state, state2, state3, state4, state5, state6, state7, state8, state9};
            zza = stateArr;
            zzb = EnumEntriesKt.enumEntries(stateArr);
        }

        private State(String str, int i) {
        }

        public static EnumEntries<State> getEntries() {
            return zzb;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) zza.clone();
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/common/steps/ConfirmDownloadSetupStep$Status;", "", "state", "Lcom/google/android/libraries/wear/companion/esim/provisioning/common/steps/ConfirmDownloadSetupStep$State;", "carrierName", "", "euiccError", "Lcom/google/android/libraries/wear/companion/esim/EuiccError;", "<init>", "(Lcom/google/android/libraries/wear/companion/esim/provisioning/common/steps/ConfirmDownloadSetupStep$State;Ljava/lang/String;Lcom/google/android/libraries/wear/companion/esim/EuiccError;)V", "getState", "()Lcom/google/android/libraries/wear/companion/esim/provisioning/common/steps/ConfirmDownloadSetupStep$State;", "getCarrierName", "()Ljava/lang/String;", "getEuiccError", "()Lcom/google/android/libraries/wear/companion/esim/EuiccError;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.esim.provisioning.common.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Status {

        /* renamed from: zza, reason: from toString */
        private final State state;

        /* renamed from: zzb, reason: from toString */
        private final String carrierName;

        /* renamed from: zzc, reason: from toString */
        private final EuiccError euiccError;

        public Status(State state, String str, EuiccError euiccError) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.carrierName = str;
            this.euiccError = euiccError;
        }

        public static /* synthetic */ Status copy$default(Status status, State state, String str, EuiccError euiccError, int i, Object obj) {
            if ((i & 1) != 0) {
                state = status.state;
            }
            if ((i & 2) != 0) {
                str = status.carrierName;
            }
            if ((i & 4) != 0) {
                euiccError = status.euiccError;
            }
            return status.copy(state, str, euiccError);
        }

        /* renamed from: component1, reason: from getter */
        public final State getState() {
            return this.state;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCarrierName() {
            return this.carrierName;
        }

        /* renamed from: component3, reason: from getter */
        public final EuiccError getEuiccError() {
            return this.euiccError;
        }

        public final Status copy(State state, String carrierName, EuiccError euiccError) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new Status(state, carrierName, euiccError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Status)) {
                return false;
            }
            Status status = (Status) other;
            return this.state == status.state && Intrinsics.areEqual(this.carrierName, status.carrierName) && Intrinsics.areEqual(this.euiccError, status.euiccError);
        }

        public final String getCarrierName() {
            return this.carrierName;
        }

        public final EuiccError getEuiccError() {
            return this.euiccError;
        }

        public final State getState() {
            return this.state;
        }

        public int hashCode() {
            int iHashCode = this.state.hashCode() * 31;
            String str = this.carrierName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            EuiccError euiccError = this.euiccError;
            return iHashCode2 + (euiccError != null ? euiccError.hashCode() : 0);
        }

        public String toString() {
            State state = this.state;
            int length = String.valueOf(state).length();
            String str = this.carrierName;
            int length2 = String.valueOf(str).length();
            EuiccError euiccError = this.euiccError;
            StringBuilder sb = new StringBuilder(length + 27 + length2 + 13 + String.valueOf(euiccError).length() + 1);
            sb.append("Status(state=");
            sb.append(state);
            sb.append(", carrierName=");
            sb.append(str);
            sb.append(", euiccError=");
            sb.append(euiccError);
            sb.append(")");
            return sb.toString();
        }

        public /* synthetic */ Status(State state, String str, EuiccError euiccError, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(state, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : euiccError);
        }
    }

    public abstract void finish();

    public abstract ValueStream<Status> getStatus();
}
