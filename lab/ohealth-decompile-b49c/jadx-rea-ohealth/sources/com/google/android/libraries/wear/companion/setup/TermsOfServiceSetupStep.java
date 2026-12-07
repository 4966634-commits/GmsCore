package com.google.android.libraries.wear.companion.setup;

import android.text.Spanned;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfgp;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0003\u0015\u0016\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH'J\b\u0010\u000f\u001a\u00020\nH'J\b\u0010\u0010\u001a\u00020\nH&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\rH'J\b\u0010\u0013\u001a\u00020\u0014H&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "showTerms", "", "accept", "acceptedTerms", "", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$ExplicitTerm;", "decline", "finish", "getTermsOfService", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$TermInfo;", "navigateBack", "", "ExplicitTerm", "TermInfo", "Status", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class TermsOfServiceSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$ExplicitTerm;", "", "<init>", "(Ljava/lang/String;I)V", "CLOUD_SYNC", "DIAGNOSTIC_REPORTING", "LOCATION", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated(message = "Legacy API")
    @PublicApi
    public static final class ExplicitTerm {
        public static final ExplicitTerm CLOUD_SYNC;
        public static final ExplicitTerm DIAGNOSTIC_REPORTING;
        public static final ExplicitTerm LOCATION;
        private static final /* synthetic */ ExplicitTerm[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            ExplicitTerm explicitTerm = new ExplicitTerm("CLOUD_SYNC", 0);
            CLOUD_SYNC = explicitTerm;
            ExplicitTerm explicitTerm2 = new ExplicitTerm("DIAGNOSTIC_REPORTING", 1);
            DIAGNOSTIC_REPORTING = explicitTerm2;
            ExplicitTerm explicitTerm3 = new ExplicitTerm("LOCATION", 2);
            LOCATION = explicitTerm3;
            ExplicitTerm[] explicitTermArr = {explicitTerm, explicitTerm2, explicitTerm3};
            zza = explicitTermArr;
            zzb = EnumEntriesKt.enumEntries(explicitTermArr);
        }

        private ExplicitTerm(String str, int i) {
        }

        public static EnumEntries<ExplicitTerm> getEntries() {
            return zzb;
        }

        public static ExplicitTerm valueOf(String str) {
            return (ExplicitTerm) Enum.valueOf(ExplicitTerm.class, str);
        }

        public static ExplicitTerm[] values() {
            return (ExplicitTerm[]) zza.clone();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;", "", "<init>", "()V", "NotStarted", "Initializing", "Initialized", zzfgp.zzc, "Accepted", "TermsAccepted", "Declined", "Failed", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$Accepted;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$Declined;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$Initialized;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$Initializing;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$TermsAccepted;", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$Accepted;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated(message = "Legacy API")
        @PublicApi
        public static final /* data */ class Accepted extends Status {
            public static final Accepted INSTANCE = new Accepted();

            private Accepted() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Accepted);
            }

            public int hashCode() {
                return -918593119;
            }

            public String toString() {
                return "Accepted";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$Declined;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Declined extends Status {
            public static final Declined INSTANCE = new Declined();

            private Declined() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Declined);
            }

            public int hashCode() {
                return 1796128296;
            }

            public String toString() {
                return "Declined";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed extends Status {
            public static final Failed INSTANCE = new Failed();

            private Failed() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Failed);
            }

            public int hashCode() {
                return -333214537;
            }

            public String toString() {
                return "Failed";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class InProgress extends Status {
            public static final InProgress INSTANCE = new InProgress();

            private InProgress() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof InProgress);
            }

            public int hashCode() {
                return 1874749932;
            }

            public String toString() {
                return zzfgp.zzc;
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$Initialized;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Initialized extends Status {
            public static final Initialized INSTANCE = new Initialized();

            private Initialized() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Initialized);
            }

            public int hashCode() {
                return -1970607462;
            }

            public String toString() {
                return "Initialized";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$Initializing;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Initializing extends Status {
            public static final Initializing INSTANCE = new Initializing();

            private Initializing() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Initializing);
            }

            public int hashCode() {
                return -959284921;
            }

            public String toString() {
                return "Initializing";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NotStarted extends Status {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotStarted);
            }

            public int hashCode() {
                return 91166120;
            }

            public String toString() {
                return "NotStarted";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status$TermsAccepted;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;", "cloudSyncAccepted", "", "loggingAccepted", "locationAccepted", "<init>", "(ZZZ)V", "getCloudSyncAccepted", "()Z", "getLoggingAccepted", "getLocationAccepted", "component1", "component2", "component3", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class TermsAccepted extends Status {

            /* renamed from: zza, reason: from toString */
            private final boolean cloudSyncAccepted;

            /* renamed from: zzb, reason: from toString */
            private final boolean loggingAccepted;

            /* renamed from: zzc, reason: from toString */
            private final boolean locationAccepted;

            public TermsAccepted(boolean z, boolean z2, boolean z3) {
                super(null);
                this.cloudSyncAccepted = z;
                this.loggingAccepted = z2;
                this.locationAccepted = z3;
            }

            public static /* synthetic */ TermsAccepted copy$default(TermsAccepted termsAccepted, boolean z, boolean z2, boolean z3, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = termsAccepted.cloudSyncAccepted;
                }
                if ((i & 2) != 0) {
                    z2 = termsAccepted.loggingAccepted;
                }
                if ((i & 4) != 0) {
                    z3 = termsAccepted.locationAccepted;
                }
                return termsAccepted.copy(z, z2, z3);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getCloudSyncAccepted() {
                return this.cloudSyncAccepted;
            }

            /* renamed from: component2, reason: from getter */
            public final boolean getLoggingAccepted() {
                return this.loggingAccepted;
            }

            /* renamed from: component3, reason: from getter */
            public final boolean getLocationAccepted() {
                return this.locationAccepted;
            }

            public final TermsAccepted copy(boolean cloudSyncAccepted, boolean loggingAccepted, boolean locationAccepted) {
                return new TermsAccepted(cloudSyncAccepted, loggingAccepted, locationAccepted);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TermsAccepted)) {
                    return false;
                }
                TermsAccepted termsAccepted = (TermsAccepted) other;
                return this.cloudSyncAccepted == termsAccepted.cloudSyncAccepted && this.loggingAccepted == termsAccepted.loggingAccepted && this.locationAccepted == termsAccepted.locationAccepted;
            }

            public final boolean getCloudSyncAccepted() {
                return this.cloudSyncAccepted;
            }

            public final boolean getLocationAccepted() {
                return this.locationAccepted;
            }

            public final boolean getLoggingAccepted() {
                return this.loggingAccepted;
            }

            public int hashCode() {
                return (((Boolean.hashCode(this.cloudSyncAccepted) * 31) + Boolean.hashCode(this.loggingAccepted)) * 31) + Boolean.hashCode(this.locationAccepted);
            }

            public String toString() {
                boolean z = this.cloudSyncAccepted;
                int length = String.valueOf(z).length();
                boolean z2 = this.loggingAccepted;
                int length2 = String.valueOf(z2).length();
                boolean z3 = this.locationAccepted;
                StringBuilder sb = new StringBuilder(length + 50 + length2 + 19 + String.valueOf(z3).length() + 1);
                sb.append("TermsAccepted(cloudSyncAccepted=");
                sb.append(z);
                sb.append(", loggingAccepted=");
                sb.append(z2);
                sb.append(", locationAccepted=");
                sb.append(z3);
                sb.append(")");
                return sb.toString();
            }
        }

        private Status() {
            throw null;
        }

        public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$TermInfo;", "", DBHealthReviewPlan.TITLE, "", "explicitTerm", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$ExplicitTerm;", "description", "Landroid/text/Spanned;", "details", "<init>", "(Ljava/lang/String;Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$ExplicitTerm;Landroid/text/Spanned;Landroid/text/Spanned;)V", "getTitle", "()Ljava/lang/String;", "getExplicitTerm", "()Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$ExplicitTerm;", "getDescription", "()Landroid/text/Spanned;", "getDetails", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated(message = "Legacy API")
    @PublicApi
    public static final /* data */ class TermInfo {

        /* renamed from: zza, reason: from toString */
        private final String title;

        /* renamed from: zzb, reason: from toString */
        private final ExplicitTerm explicitTerm;

        /* renamed from: zzc, reason: from toString */
        private final Spanned description;

        /* renamed from: zzd, reason: from toString */
        private final Spanned details;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public TermInfo(String title, Spanned description) {
            this(title, null, description, null, 10, null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
        }

        public static /* synthetic */ TermInfo copy$default(TermInfo termInfo, String str, ExplicitTerm explicitTerm, Spanned spanned, Spanned spanned2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = termInfo.title;
            }
            if ((i & 2) != 0) {
                explicitTerm = termInfo.explicitTerm;
            }
            if ((i & 4) != 0) {
                spanned = termInfo.description;
            }
            if ((i & 8) != 0) {
                spanned2 = termInfo.details;
            }
            return termInfo.copy(str, explicitTerm, spanned, spanned2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final ExplicitTerm getExplicitTerm() {
            return this.explicitTerm;
        }

        /* renamed from: component3, reason: from getter */
        public final Spanned getDescription() {
            return this.description;
        }

        /* renamed from: component4, reason: from getter */
        public final Spanned getDetails() {
            return this.details;
        }

        public final TermInfo copy(String title, ExplicitTerm explicitTerm, Spanned description, Spanned details) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            return new TermInfo(title, explicitTerm, description, details);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TermInfo)) {
                return false;
            }
            TermInfo termInfo = (TermInfo) other;
            return Intrinsics.areEqual(this.title, termInfo.title) && this.explicitTerm == termInfo.explicitTerm && Intrinsics.areEqual(this.description, termInfo.description) && Intrinsics.areEqual(this.details, termInfo.details);
        }

        public final Spanned getDescription() {
            return this.description;
        }

        public final Spanned getDetails() {
            return this.details;
        }

        public final ExplicitTerm getExplicitTerm() {
            return this.explicitTerm;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            ExplicitTerm explicitTerm = this.explicitTerm;
            int iHashCode2 = (((iHashCode + (explicitTerm == null ? 0 : explicitTerm.hashCode())) * 31) + this.description.hashCode()) * 31;
            Spanned spanned = this.details;
            return iHashCode2 + (spanned != null ? spanned.hashCode() : 0);
        }

        public String toString() {
            String str = this.title;
            int length = String.valueOf(str).length();
            ExplicitTerm explicitTerm = this.explicitTerm;
            int length2 = String.valueOf(explicitTerm).length();
            Spanned spanned = this.description;
            int length3 = String.valueOf(spanned).length();
            Spanned spanned2 = this.details;
            StringBuilder sb = new StringBuilder(length + 30 + length2 + 14 + length3 + 10 + String.valueOf(spanned2).length() + 1);
            sb.append("TermInfo(title=");
            sb.append(str);
            sb.append(", explicitTerm=");
            sb.append(explicitTerm);
            sb.append(", description=");
            sb.append((Object) spanned);
            sb.append(", details=");
            sb.append((Object) spanned2);
            sb.append(")");
            return sb.toString();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public TermInfo(String title, ExplicitTerm explicitTerm, Spanned description) {
            this(title, explicitTerm, description, null, 8, null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
        }

        @JvmOverloads
        public TermInfo(String title, ExplicitTerm explicitTerm, Spanned description, Spanned spanned) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            this.title = title;
            this.explicitTerm = explicitTerm;
            this.description = description;
            this.details = spanned;
        }

        public /* synthetic */ TermInfo(String str, ExplicitTerm explicitTerm, Spanned spanned, Spanned spanned2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : explicitTerm, spanned, (i & 8) != 0 ? null : spanned2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void accept$default(TermsOfServiceSetupStep termsOfServiceSetupStep, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: accept");
        }
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        termsOfServiceSetupStep.accept(list);
    }

    @Deprecated(message = "Legacy API")
    public abstract void accept(List<? extends ExplicitTerm> acceptedTerms);

    @Deprecated(message = "Legacy API")
    public abstract void decline();

    public abstract void finish();

    public abstract ValueStream<Status> getStatus();

    @Deprecated(message = "Legacy API")
    public abstract List<TermInfo> getTermsOfService();

    public abstract boolean navigateBack();

    public abstract void showTerms();
}
