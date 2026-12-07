package com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH&J\b\u0010\f\u001a\u00020\nH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/cdmpermissionsync/CdmPermissionSyncConsentStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/steps/cdmpermissionsync/CdmPermissionSyncConsentStep$ConsentStatus;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "requestUserConsent", "", "skip", "finish", "ConsentStatus", "java.com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync_cdmpermissionsync"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class CdmPermissionSyncConsentStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/cdmpermissionsync/CdmPermissionSyncConsentStep$ConsentStatus;", "", "<init>", "(Ljava/lang/String;I)V", "INITIALIZING", "INITIALIZED", "IN_PROGRESS", "SKIP", "DECLINED", "APPROVED", "java.com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync_cdmpermissionsync"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class ConsentStatus {
        public static final ConsentStatus APPROVED;
        public static final ConsentStatus DECLINED;
        public static final ConsentStatus INITIALIZED;
        public static final ConsentStatus INITIALIZING;
        public static final ConsentStatus IN_PROGRESS;
        public static final ConsentStatus SKIP;
        private static final /* synthetic */ ConsentStatus[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            ConsentStatus consentStatus = new ConsentStatus("INITIALIZING", 0);
            INITIALIZING = consentStatus;
            ConsentStatus consentStatus2 = new ConsentStatus("INITIALIZED", 1);
            INITIALIZED = consentStatus2;
            ConsentStatus consentStatus3 = new ConsentStatus("IN_PROGRESS", 2);
            IN_PROGRESS = consentStatus3;
            ConsentStatus consentStatus4 = new ConsentStatus("SKIP", 3);
            SKIP = consentStatus4;
            ConsentStatus consentStatus5 = new ConsentStatus("DECLINED", 4);
            DECLINED = consentStatus5;
            ConsentStatus consentStatus6 = new ConsentStatus("APPROVED", 5);
            APPROVED = consentStatus6;
            ConsentStatus[] consentStatusArr = {consentStatus, consentStatus2, consentStatus3, consentStatus4, consentStatus5, consentStatus6};
            zza = consentStatusArr;
            zzb = EnumEntriesKt.enumEntries(consentStatusArr);
        }

        private ConsentStatus(String str, int i) {
        }

        public static EnumEntries<ConsentStatus> getEntries() {
            return zzb;
        }

        public static ConsentStatus valueOf(String str) {
            return (ConsentStatus) Enum.valueOf(ConsentStatus.class, str);
        }

        public static ConsentStatus[] values() {
            return (ConsentStatus[]) zza.clone();
        }
    }

    public abstract void finish();

    public abstract ValueStream<ConsentStatus> getStatus();

    public abstract void requestUserConsent();

    public abstract void skip();
}
