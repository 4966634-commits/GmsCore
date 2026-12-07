package com.google.android.libraries.wear.companion.setup.model;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\f\r\u000e\u000fB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0004\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType;", "", "userType", "Lcom/google/android/libraries/wear/companion/setup/model/UserType;", "connectionType", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionType;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/model/UserType;Lcom/google/android/libraries/wear/companion/setup/model/ConnectionType;)V", "getUserType", "()Lcom/google/android/libraries/wear/companion/setup/model/UserType;", "getConnectionType", "()Lcom/google/android/libraries/wear/companion/setup/model/ConnectionType;", "TetheredChild", "UntetheredChild", "RestrictedSupervisedChild", "Default", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType$Default;", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType$RestrictedSupervisedChild;", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType$TetheredChild;", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType$UntetheredChild;", "java.com.google.android.libraries.wear.companion.setup.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class ConnectionUserType {
    private final UserType zza;
    private final ConnectionType zzb;

    @PublicApi
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType$Default;", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Default extends ConnectionUserType {
        public static final Default INSTANCE = new Default();

        private Default() {
            super(UserType.DEFAULT, ConnectionType.TETHERED, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Default);
        }

        public int hashCode() {
            return 1846620449;
        }

        public String toString() {
            return "Default";
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType$RestrictedSupervisedChild;", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RestrictedSupervisedChild extends ConnectionUserType {
        public static final RestrictedSupervisedChild INSTANCE = new RestrictedSupervisedChild();

        private RestrictedSupervisedChild() {
            super(UserType.SUPERVISED_CHILD, ConnectionType.RESTRICTED, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RestrictedSupervisedChild);
        }

        public int hashCode() {
            return -1311024547;
        }

        public String toString() {
            return "RestrictedSupervisedChild";
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType$TetheredChild;", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TetheredChild extends ConnectionUserType {
        public static final TetheredChild INSTANCE = new TetheredChild();

        private TetheredChild() {
            super(UserType.SUPERVISED_CHILD, ConnectionType.TETHERED, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TetheredChild);
        }

        public int hashCode() {
            return 991076939;
        }

        public String toString() {
            return "TetheredChild";
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType$UntetheredChild;", "Lcom/google/android/libraries/wear/companion/setup/model/ConnectionUserType;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UntetheredChild extends ConnectionUserType {
        public static final UntetheredChild INSTANCE = new UntetheredChild();

        private UntetheredChild() {
            super(UserType.SUPERVISED_CHILD, ConnectionType.UNTETHERED, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UntetheredChild);
        }

        public int hashCode() {
            return -821715886;
        }

        public String toString() {
            return "UntetheredChild";
        }
    }

    public /* synthetic */ ConnectionUserType(UserType userType, ConnectionType connectionType, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = userType;
        this.zzb = connectionType;
    }

    /* renamed from: getConnectionType, reason: from getter */
    public final ConnectionType getZzb() {
        return this.zzb;
    }

    /* renamed from: getUserType, reason: from getter */
    public final UserType getZza() {
        return this.zza;
    }
}
