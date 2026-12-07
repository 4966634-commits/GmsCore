package com.google.android.libraries.wear.companion.esim;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/ProfileActivation;", "", "status", "Lcom/google/android/libraries/wear/companion/esim/ProfileActivation$Status;", "voiceTwinningEnabled", "", "messageTwinningEnabled", "<init>", "(Lcom/google/android/libraries/wear/companion/esim/ProfileActivation$Status;ZZ)V", "getStatus", "()Lcom/google/android/libraries/wear/companion/esim/ProfileActivation$Status;", "getVoiceTwinningEnabled", "()Z", "getMessageTwinningEnabled", "component1", "component2", "component3", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "Status", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileActivation {

    /* renamed from: zza, reason: from toString */
    private final Status status;

    /* renamed from: zzb, reason: from toString */
    private final boolean voiceTwinningEnabled;

    /* renamed from: zzc, reason: from toString */
    private final boolean messageTwinningEnabled;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/ProfileActivation$Status;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "ACTIVATING", "ACTIVATED", "DEACTIVATED", "DEACTIVATED_NO_REUSE", "java.com.google.android.libraries.wear.companion.esim_esim"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Status {
        public static final Status ACTIVATED;
        public static final Status ACTIVATING;
        public static final Status DEACTIVATED;
        public static final Status DEACTIVATED_NO_REUSE;
        public static final Status NONE;
        private static final /* synthetic */ Status[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Status status = new Status("NONE", 0);
            NONE = status;
            Status status2 = new Status("ACTIVATING", 1);
            ACTIVATING = status2;
            Status status3 = new Status("ACTIVATED", 2);
            ACTIVATED = status3;
            Status status4 = new Status("DEACTIVATED", 3);
            DEACTIVATED = status4;
            Status status5 = new Status("DEACTIVATED_NO_REUSE", 4);
            DEACTIVATED_NO_REUSE = status5;
            Status[] statusArr = {status, status2, status3, status4, status5};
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

    public ProfileActivation() {
        this(null, false, false, 7, null);
    }

    public static /* synthetic */ ProfileActivation copy$default(ProfileActivation profileActivation, Status status, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            status = profileActivation.status;
        }
        if ((i & 2) != 0) {
            z = profileActivation.voiceTwinningEnabled;
        }
        if ((i & 4) != 0) {
            z2 = profileActivation.messageTwinningEnabled;
        }
        return profileActivation.copy(status, z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getVoiceTwinningEnabled() {
        return this.voiceTwinningEnabled;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getMessageTwinningEnabled() {
        return this.messageTwinningEnabled;
    }

    public final ProfileActivation copy(Status status, boolean voiceTwinningEnabled, boolean messageTwinningEnabled) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ProfileActivation(status, voiceTwinningEnabled, messageTwinningEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileActivation)) {
            return false;
        }
        ProfileActivation profileActivation = (ProfileActivation) other;
        return this.status == profileActivation.status && this.voiceTwinningEnabled == profileActivation.voiceTwinningEnabled && this.messageTwinningEnabled == profileActivation.messageTwinningEnabled;
    }

    public final boolean getMessageTwinningEnabled() {
        return this.messageTwinningEnabled;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final boolean getVoiceTwinningEnabled() {
        return this.voiceTwinningEnabled;
    }

    public int hashCode() {
        return (((this.status.hashCode() * 31) + Boolean.hashCode(this.voiceTwinningEnabled)) * 31) + Boolean.hashCode(this.messageTwinningEnabled);
    }

    public String toString() {
        Status status = this.status;
        int length = String.valueOf(status).length();
        boolean z = this.voiceTwinningEnabled;
        int length2 = String.valueOf(z).length();
        boolean z2 = this.messageTwinningEnabled;
        StringBuilder sb = new StringBuilder(length + 48 + length2 + 25 + String.valueOf(z2).length() + 1);
        sb.append("ProfileActivation(status=");
        sb.append(status);
        sb.append(", voiceTwinningEnabled=");
        sb.append(z);
        sb.append(", messageTwinningEnabled=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public ProfileActivation(Status status, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.voiceTwinningEnabled = z;
        this.messageTwinningEnabled = z2;
    }

    public /* synthetic */ ProfileActivation(Status status, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Status.NONE : status, z & ((i & 2) == 0), z2 & ((i & 4) == 0));
    }
}
