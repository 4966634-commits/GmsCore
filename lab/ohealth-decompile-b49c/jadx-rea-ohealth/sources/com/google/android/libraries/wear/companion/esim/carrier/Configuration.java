package com.google.android.libraries.wear.companion.esim.carrier;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.common.collect.ImmutableList;

@PublicApi
/* loaded from: classes4.dex */
public abstract class Configuration {

    @PublicApi
    public enum AuthenticationMechanism {
        EAP_AKA,
        OIDC
    }

    @PublicApi
    public static abstract class Builder {
        public abstract Configuration build();

        public abstract Builder setAppParameterValueOverride(String str);

        public abstract Builder setAppUrl(String str);

        public Builder setAuthMechanisms(Iterable<AuthenticationMechanism> iterable) {
            zzd(ImmutableList.copyOf(iterable));
            return this;
        }

        public abstract Builder setCarrierAdditionalAppName(String str);

        public abstract Builder setCarrierAdditionalAppPackage(String str);

        public abstract Builder setCarrierAdditionalAppPreinstalled(boolean z);

        public abstract Builder setCarrierAdditionalServicePackage(String str);

        public abstract Builder setCarrierId(int i);

        public abstract Builder setCellularOnlyAccess(boolean z);

        public abstract Builder setCheckEligibilityWithoutAuth(boolean z);

        public abstract Builder setCompanionIdInAuth(boolean z);

        public abstract Builder setCompanionServices(ImmutableList<CompanionService> immutableList);

        public abstract Builder setDefaultSmdpAddress(String str);

        public abstract Builder setDisplayName(String str);

        public abstract Builder setEssEndpointUrl(String str);

        public abstract Builder setFcmSenderId(String str);

        public abstract Builder setHttpFixedLength(boolean z);

        public Builder setIssuerIdentifiers(Iterable<String> iterable) {
            zzf(ImmutableList.copyOf(iterable));
            return this;
        }

        public abstract Builder setManageSubscriptionSupported(boolean z);

        public Builder setMccmncTuples(Iterable<String> iterable) {
            zzb(ImmutableList.copyOf(iterable));
            return this;
        }

        public abstract Builder setMessageTwinningEnabled(boolean z);

        public abstract Builder setOperatorId(String str);

        public abstract Builder setOperatorName(String str);

        public abstract Builder setPollingOverride(int i);

        public abstract Builder setRebootNeeded(boolean z);

        public abstract Builder setServiceProviderName(String str);

        public Builder setServiceProviderNames(Iterable<String> iterable) {
            zza(ImmutableList.copyOf(iterable));
            return this;
        }

        public Builder setSetupMechanisms(Iterable<SetupMechanism> iterable) {
            zzc(ImmutableList.copyOf(iterable));
            return this;
        }

        public abstract Builder setSpecification(String str);

        public abstract Builder setSupportNumber(String str);

        public abstract Builder setSupportUrl(String str);

        public abstract Builder setTs43Version(String str);

        public abstract Builder setVoiceTwinningEnabled(boolean z);

        public Builder setWhitelistedUrls(Iterable<String> iterable) {
            zze(ImmutableList.copyOf(iterable));
            return this;
        }

        public abstract Builder zza(ImmutableList immutableList);

        public abstract Builder zzb(ImmutableList immutableList);

        public abstract Builder zzc(ImmutableList immutableList);

        public abstract Builder zzd(ImmutableList immutableList);

        public abstract Builder zze(ImmutableList immutableList);

        public abstract Builder zzf(ImmutableList immutableList);
    }

    @PublicApi
    public enum CompanionService {
        SHARED_NUMBER,
        FAMILY_NUMBER,
        DIFF_NUMBER
    }

    @PublicApi
    public enum SetupMechanism {
        QR_CODE,
        ODSA,
        DEFAULT_SMDP,
        DEFAULT_SMDS
    }

    public static Builder builder() {
        zzc zzcVar = new zzc();
        zzcVar.setSpecification("");
        zzcVar.setCarrierId(0);
        zzcVar.zza(ImmutableList.of());
        zzcVar.zzb(ImmutableList.of());
        zzcVar.setDisplayName("");
        zzcVar.zzc(ImmutableList.of());
        zzcVar.zzd(ImmutableList.of());
        zzcVar.setEssEndpointUrl("");
        zzcVar.zze(ImmutableList.of());
        zzcVar.setFcmSenderId("");
        zzcVar.setSupportNumber("");
        zzcVar.setSupportUrl("");
        zzcVar.setAppParameterValueOverride("");
        zzcVar.setAppUrl("");
        zzcVar.setDefaultSmdpAddress("");
        zzcVar.setVoiceTwinningEnabled(false);
        zzcVar.setMessageTwinningEnabled(false);
        zzcVar.setCarrierAdditionalAppName("");
        zzcVar.setCarrierAdditionalAppPackage("");
        zzcVar.setRebootNeeded(false);
        zzcVar.setCompanionIdInAuth(false);
        zzcVar.zzf(ImmutableList.of());
        zzcVar.setCheckEligibilityWithoutAuth(false);
        zzcVar.setCarrierAdditionalServicePackage("");
        zzcVar.setManageSubscriptionSupported(false);
        zzcVar.setCellularOnlyAccess(false);
        zzcVar.setCarrierAdditionalAppPreinstalled(false);
        zzcVar.setHttpFixedLength(false);
        zzcVar.setOperatorId("");
        zzcVar.setOperatorName("");
        zzcVar.setServiceProviderName("");
        zzcVar.setCompanionServices(ImmutableList.of());
        zzcVar.setPollingOverride(0);
        zzcVar.setTs43Version("");
        return zzcVar;
    }

    public static Configuration getDefaultInstance() {
        return builder().build();
    }

    public abstract String getAppParameterValueOverride();

    public abstract String getAppUrl();

    public abstract ImmutableList<AuthenticationMechanism> getAuthMechanisms();

    public abstract String getCarrierAdditionalAppName();

    public abstract String getCarrierAdditionalAppPackage();

    public abstract boolean getCarrierAdditionalAppPreinstalled();

    public abstract String getCarrierAdditionalServicePackage();

    public abstract int getCarrierId();

    public abstract boolean getCellularOnlyAccess();

    public abstract boolean getCheckEligibilityWithoutAuth();

    public abstract boolean getCompanionIdInAuth();

    public abstract ImmutableList<CompanionService> getCompanionServices();

    public abstract String getDefaultSmdpAddress();

    public abstract String getDisplayName();

    public abstract String getEssEndpointUrl();

    public abstract String getFcmSenderId();

    public abstract boolean getHttpFixedLength();

    public abstract ImmutableList<String> getIssuerIdentifiers();

    public abstract boolean getManageSubscriptionSupported();

    public abstract ImmutableList<String> getMccmncTuples();

    public abstract boolean getMessageTwinningEnabled();

    public abstract String getOperatorId();

    public abstract String getOperatorName();

    public abstract int getPollingOverride();

    public abstract boolean getRebootNeeded();

    public abstract String getServiceProviderName();

    public abstract ImmutableList<String> getServiceProviderNames();

    public abstract ImmutableList<SetupMechanism> getSetupMechanisms();

    public abstract String getSpecification();

    public abstract String getSupportNumber();

    public abstract String getSupportUrl();

    public abstract String getTs43Version();

    public abstract boolean getVoiceTwinningEnabled();

    public abstract ImmutableList<String> getWhitelistedUrls();

    public abstract Builder toBuilder();
}
