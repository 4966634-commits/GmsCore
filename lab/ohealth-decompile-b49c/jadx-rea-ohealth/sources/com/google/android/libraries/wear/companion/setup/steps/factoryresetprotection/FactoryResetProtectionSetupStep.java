package com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH&J\b\u0010\f\u001a\u00020\nH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "transferGoogleAccount", "", "transferSupervisedGoogleAccount", "finish", "Status", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class FactoryResetProtectionSetupStep implements SetupStep {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status;", "", "<init>", "()V", "Initializing", "PinOrPatternInProgress", "AccountTransferNeeded", "AccountTransferInProgress", "Failed", "Success", "Error", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$AccountTransferInProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$AccountTransferNeeded;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Initializing;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$PinOrPatternInProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Success;", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$AccountTransferInProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class AccountTransferInProgress extends Status {
            public static final AccountTransferInProgress INSTANCE = new AccountTransferInProgress();

            private AccountTransferInProgress() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AccountTransferInProgress);
            }

            public int hashCode() {
                return 2079293076;
            }

            public String toString() {
                return "AccountTransferInProgress";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$AccountTransferNeeded;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class AccountTransferNeeded extends Status {
            public static final AccountTransferNeeded INSTANCE = new AccountTransferNeeded();

            private AccountTransferNeeded() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AccountTransferNeeded);
            }

            public int hashCode() {
                return 1208379607;
            }

            public String toString() {
                return "AccountTransferNeeded";
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error;", "", "<init>", "()V", "UNKNOWN", "ACCOUNT_DOES_NOT_MATCH", "ACCOUNT_TRANSFER_FAILED", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error$ACCOUNT_DOES_NOT_MATCH;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error$ACCOUNT_TRANSFER_FAILED;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error$UNKNOWN;", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @PublicApi
        public static abstract class Error {

            @PublicApi
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error$ACCOUNT_DOES_NOT_MATCH;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class ACCOUNT_DOES_NOT_MATCH extends Error {
                public static final ACCOUNT_DOES_NOT_MATCH INSTANCE = new ACCOUNT_DOES_NOT_MATCH();

                private ACCOUNT_DOES_NOT_MATCH() {
                    super(null);
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof ACCOUNT_DOES_NOT_MATCH);
                }

                public int hashCode() {
                    return 361476321;
                }

                public String toString() {
                    return "ACCOUNT_DOES_NOT_MATCH";
                }
            }

            @PublicApi
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error$ACCOUNT_TRANSFER_FAILED;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error;", "result", "Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult;", "<init>", "(Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult;)V", "getResult", "()Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class ACCOUNT_TRANSFER_FAILED extends Error {

                /* renamed from: zza, reason: from toString */
                private final AccountsTransferResult result;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ACCOUNT_TRANSFER_FAILED(AccountsTransferResult result) {
                    super(null);
                    Intrinsics.checkNotNullParameter(result, "result");
                    this.result = result;
                }

                public static /* synthetic */ ACCOUNT_TRANSFER_FAILED copy$default(ACCOUNT_TRANSFER_FAILED account_transfer_failed, AccountsTransferResult accountsTransferResult, int i, Object obj) {
                    if ((i & 1) != 0) {
                        accountsTransferResult = account_transfer_failed.result;
                    }
                    return account_transfer_failed.copy(accountsTransferResult);
                }

                /* renamed from: component1, reason: from getter */
                public final AccountsTransferResult getResult() {
                    return this.result;
                }

                public final ACCOUNT_TRANSFER_FAILED copy(AccountsTransferResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    return new ACCOUNT_TRANSFER_FAILED(result);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof ACCOUNT_TRANSFER_FAILED) && Intrinsics.areEqual(this.result, ((ACCOUNT_TRANSFER_FAILED) other).result);
                }

                public final AccountsTransferResult getResult() {
                    return this.result;
                }

                public int hashCode() {
                    return this.result.hashCode();
                }

                public String toString() {
                    AccountsTransferResult accountsTransferResult = this.result;
                    StringBuilder sb = new StringBuilder(String.valueOf(accountsTransferResult).length() + 32);
                    sb.append("ACCOUNT_TRANSFER_FAILED(result=");
                    sb.append(accountsTransferResult);
                    sb.append(")");
                    return sb.toString();
                }
            }

            @PublicApi
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error$UNKNOWN;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class UNKNOWN extends Error {
                public static final UNKNOWN INSTANCE = new UNKNOWN();

                private UNKNOWN() {
                    super(null);
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof UNKNOWN);
                }

                public int hashCode() {
                    return -2015604210;
                }

                public String toString() {
                    return "UNKNOWN";
                }
            }

            private Error() {
                throw null;
            }

            public /* synthetic */ Error(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status;", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error;)V", "getError", "()Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Error;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
                return (other instanceof Failed) && Intrinsics.areEqual(this.error, ((Failed) other).error);
            }

            public final Error getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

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
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Initializing;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Initializing extends Status {
            public static final Initializing INSTANCE = new Initializing();

            private Initializing() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Initializing);
            }

            public int hashCode() {
                return 1814848323;
            }

            public String toString() {
                return "Initializing";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$PinOrPatternInProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class PinOrPatternInProgress extends Status {
            public static final PinOrPatternInProgress INSTANCE = new PinOrPatternInProgress();

            private PinOrPatternInProgress() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PinOrPatternInProgress);
            }

            public int hashCode() {
                return -726743520;
            }

            public String toString() {
                return "PinOrPatternInProgress";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection_factoryresetprotection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends Status {
            public static final Success INSTANCE = new Success();

            private Success() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Success);
            }

            public int hashCode() {
                return 472522573;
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

    public abstract void transferGoogleAccount();

    public abstract void transferSupervisedGoogleAccount();
}
