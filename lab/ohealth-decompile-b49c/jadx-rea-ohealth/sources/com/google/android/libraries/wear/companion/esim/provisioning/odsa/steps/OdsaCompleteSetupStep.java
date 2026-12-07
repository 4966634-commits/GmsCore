package com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps;

import android.net.Uri;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/OdsaCompleteSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "completionInfo", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/OdsaCompleteSetupStep$CompletionInfo;", "getCompletionInfo", "()Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/OdsaCompleteSetupStep$CompletionInfo;", "finishSetup", "", "Status", "CompletionInfo", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class OdsaCompleteSetupStep implements SetupStep {

    @PublicApi
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JM\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006$"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/OdsaCompleteSetupStep$CompletionInfo;", "", "status", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/OdsaCompleteSetupStep$Status;", "message", "", "rebootNeeded", "", "carrierName", "carrierSupportContactNumber", "Landroid/net/Uri;", "carrierSupportUrl", "<init>", "(Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/OdsaCompleteSetupStep$Status;Ljava/lang/String;ZLjava/lang/String;Landroid/net/Uri;Ljava/lang/String;)V", "getStatus", "()Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/OdsaCompleteSetupStep$Status;", "getMessage", "()Ljava/lang/String;", "getRebootNeeded", "()Z", "getCarrierName", "getCarrierSupportContactNumber", "()Landroid/net/Uri;", "getCarrierSupportUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CompletionInfo {

        /* renamed from: zza, reason: from toString */
        private final Status status;

        /* renamed from: zzb, reason: from toString */
        private final String message;

        /* renamed from: zzc, reason: from toString */
        private final boolean rebootNeeded;

        /* renamed from: zzd, reason: from toString */
        private final String carrierName;

        /* renamed from: zze, reason: from toString */
        private final Uri carrierSupportContactNumber;

        /* renamed from: zzf, reason: from toString */
        private final String carrierSupportUrl;

        public CompletionInfo(Status status, String str, boolean z, String str2, Uri uri, String str3) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.message = str;
            this.rebootNeeded = z;
            this.carrierName = str2;
            this.carrierSupportContactNumber = uri;
            this.carrierSupportUrl = str3;
        }

        public static /* synthetic */ CompletionInfo copy$default(CompletionInfo completionInfo, Status status, String str, boolean z, String str2, Uri uri, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                status = completionInfo.status;
            }
            if ((i & 2) != 0) {
                str = completionInfo.message;
            }
            if ((i & 4) != 0) {
                z = completionInfo.rebootNeeded;
            }
            if ((i & 8) != 0) {
                str2 = completionInfo.carrierName;
            }
            if ((i & 16) != 0) {
                uri = completionInfo.carrierSupportContactNumber;
            }
            if ((i & 32) != 0) {
                str3 = completionInfo.carrierSupportUrl;
            }
            Uri uri2 = uri;
            String str4 = str3;
            return completionInfo.copy(status, str, z, str2, uri2, str4);
        }

        /* renamed from: component1, reason: from getter */
        public final Status getStatus() {
            return this.status;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getRebootNeeded() {
            return this.rebootNeeded;
        }

        /* renamed from: component4, reason: from getter */
        public final String getCarrierName() {
            return this.carrierName;
        }

        /* renamed from: component5, reason: from getter */
        public final Uri getCarrierSupportContactNumber() {
            return this.carrierSupportContactNumber;
        }

        /* renamed from: component6, reason: from getter */
        public final String getCarrierSupportUrl() {
            return this.carrierSupportUrl;
        }

        public final CompletionInfo copy(Status status, String message, boolean rebootNeeded, String carrierName, Uri carrierSupportContactNumber, String carrierSupportUrl) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new CompletionInfo(status, message, rebootNeeded, carrierName, carrierSupportContactNumber, carrierSupportUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompletionInfo)) {
                return false;
            }
            CompletionInfo completionInfo = (CompletionInfo) other;
            return this.status == completionInfo.status && Intrinsics.areEqual(this.message, completionInfo.message) && this.rebootNeeded == completionInfo.rebootNeeded && Intrinsics.areEqual(this.carrierName, completionInfo.carrierName) && Intrinsics.areEqual(this.carrierSupportContactNumber, completionInfo.carrierSupportContactNumber) && Intrinsics.areEqual(this.carrierSupportUrl, completionInfo.carrierSupportUrl);
        }

        public final String getCarrierName() {
            return this.carrierName;
        }

        public final Uri getCarrierSupportContactNumber() {
            return this.carrierSupportContactNumber;
        }

        public final String getCarrierSupportUrl() {
            return this.carrierSupportUrl;
        }

        public final String getMessage() {
            return this.message;
        }

        public final boolean getRebootNeeded() {
            return this.rebootNeeded;
        }

        public final Status getStatus() {
            return this.status;
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            String str = this.message;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.rebootNeeded)) * 31;
            String str2 = this.carrierName;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Uri uri = this.carrierSupportContactNumber;
            int iHashCode4 = (iHashCode3 + (uri == null ? 0 : uri.hashCode())) * 31;
            String str3 = this.carrierSupportUrl;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            Status status = this.status;
            int length = String.valueOf(status).length();
            String str = this.message;
            int length2 = String.valueOf(str).length();
            boolean z = this.rebootNeeded;
            int length3 = String.valueOf(z).length();
            String str2 = this.carrierName;
            int length4 = String.valueOf(str2).length();
            Uri uri = this.carrierSupportContactNumber;
            int length5 = String.valueOf(uri).length();
            String str3 = this.carrierSupportUrl;
            StringBuilder sb = new StringBuilder(length + 32 + length2 + 15 + length3 + 14 + length4 + 30 + length5 + 20 + String.valueOf(str3).length() + 1);
            sb.append("CompletionInfo(status=");
            sb.append(status);
            sb.append(", message=");
            sb.append(str);
            sb.append(", rebootNeeded=");
            sb.append(z);
            sb.append(", carrierName=");
            sb.append(str2);
            sb.append(", carrierSupportContactNumber=");
            sb.append(uri);
            sb.append(", carrierSupportUrl=");
            sb.append(str3);
            sb.append(")");
            return sb.toString();
        }

        public /* synthetic */ CompletionInfo(Status status, String str, boolean z, String str2, Uri uri, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(status, (i & 2) != 0 ? null : str, z & ((i & 4) == 0), (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : uri, (i & 32) != 0 ? null : str3);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/OdsaCompleteSetupStep$Status;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "DOWNLOADING", "NOT_ELIGIBLE", "AUTHENTICATION_ERROR", "CARRIER_ERROR", "WEBVIEW_ERROR", "SUBSCRIPTION_ERROR", "CELLULAR_DATA_REQUIRED", "SERVER_FAILURE", "FORBIDDEN", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Status {
        public static final Status AUTHENTICATION_ERROR;
        public static final Status CARRIER_ERROR;
        public static final Status CELLULAR_DATA_REQUIRED;
        public static final Status DOWNLOADING;
        public static final Status FORBIDDEN;
        public static final Status NOT_ELIGIBLE;
        public static final Status SERVER_FAILURE;
        public static final Status SUBSCRIPTION_ERROR;
        public static final Status SUCCESS;
        public static final Status WEBVIEW_ERROR;
        private static final /* synthetic */ Status[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Status status = new Status("SUCCESS", 0);
            SUCCESS = status;
            Status status2 = new Status("DOWNLOADING", 1);
            DOWNLOADING = status2;
            Status status3 = new Status("NOT_ELIGIBLE", 2);
            NOT_ELIGIBLE = status3;
            Status status4 = new Status("AUTHENTICATION_ERROR", 3);
            AUTHENTICATION_ERROR = status4;
            Status status5 = new Status("CARRIER_ERROR", 4);
            CARRIER_ERROR = status5;
            Status status6 = new Status("WEBVIEW_ERROR", 5);
            WEBVIEW_ERROR = status6;
            Status status7 = new Status("SUBSCRIPTION_ERROR", 6);
            SUBSCRIPTION_ERROR = status7;
            Status status8 = new Status("CELLULAR_DATA_REQUIRED", 7);
            CELLULAR_DATA_REQUIRED = status8;
            Status status9 = new Status("SERVER_FAILURE", 8);
            SERVER_FAILURE = status9;
            Status status10 = new Status("FORBIDDEN", 9);
            FORBIDDEN = status10;
            Status[] statusArr = {status, status2, status3, status4, status5, status6, status7, status8, status9, status10};
            zza = statusArr;
            zzb = EnumEntriesKt.enumEntries(statusArr);
        }

        private Status(String str, int i) {
        }

        public static EnumEntries<Status> getEntries() {
            return zzb;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) zza.clone();
        }
    }

    public abstract void finishSetup();

    public abstract CompletionInfo getCompletionInfo();
}
