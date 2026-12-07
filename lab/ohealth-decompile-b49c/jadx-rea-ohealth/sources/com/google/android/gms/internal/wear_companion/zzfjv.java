package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.AcquireConfigurationRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.CheckEligibilityRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.CnbSecondRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapPayldRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapPayldRequestTs43;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapRelayPacket;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.InitialRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.InitialRequestTs43;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.ManageServiceRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.ManageSubscriptionRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.ManageSupplementaryServicesRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdAccessTokenRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdTokenRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdTokenRequestWithCode;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.SmsOtpInitialRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.SmsOtpSecondRequest;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
public class zzfjv extends zzfjh {
    private zzfjt zzd;

    public zzfjv(zzfgz zzfgzVar) {
        super(zzfgzVar);
        zzy(zzfgzVar, null);
    }

    private void zzy(zzfgz zzfgzVar, zzfjw zzfjwVar) {
        zzfju zzfjuVar = new zzfju(zzfgzVar.getFlowManagerHandler(), zzfgzVar.getAuthManager());
        this.zzc = zzfjuVar;
        zzfjf zzfjfVar = new zzfjf(zzfjw.class, zzfjuVar, zzfhd.zza().zzV());
        this.zza = zzfjfVar;
        zzfjfVar.zza(zzfhd.zza().zzK());
        zzfhd.zza().zzaW(this.zza.zzk());
        if (zzfjwVar == null) {
            zzfjwVar = (zzfjw) this.zza.zzf();
        }
        this.zzd = new zzfjt(this.zza.zzi(), zzfjwVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjh
    public void zzb(String str) {
        this.zza.zza(str);
        zzfhd.zza().zzaW(this.zza.zzk());
        this.zzd.zza((zzfjw) this.zza.zzf());
    }

    public void zze(String str) {
        this.zza.zzb(str);
        this.zzd = new zzfjt(this.zza.zzi(), (zzfjw) this.zza.zzf());
    }

    public void zzf(String str) {
        this.zza.zzc(str);
        this.zzd = new zzfjt(this.zza.zzi(), (zzfjw) this.zza.zzf());
    }

    public void zzg(InitialRequest initialRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzk(initialRequest.getQueryMap(((FlowSamsung) this.zzb).getVersion()), zzjxuVar));
    }

    public void zzh(InitialRequestTs43 initialRequestTs43, zzjxu<EapRelayPacket> zzjxuVar) {
        zza(this.zzd.zzl(initialRequestTs43.getQueryMap(((FlowSamsung) this.zzb).getVersion()), zzjxuVar));
    }

    public void zzi(EapPayldRequest eapPayldRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzm(eapPayldRequest, zzjxuVar));
    }

    public void zzj(EapPayldRequestTs43 eapPayldRequestTs43, zzjxu<ResponseBody> zzjxuVar) {
        zza(this.zzd.zzn(eapPayldRequestTs43, zzjxuVar));
    }

    public void zzk(zzjxu<Void> zzjxuVar) {
        zza(this.zzd.zzb(zzjxuVar));
    }

    public void zzl(String str, zzjxu<Void> zzjxuVar) {
        zza(this.zzd.zzc(str, zzjxuVar));
    }

    public void zzm(CnbSecondRequest cnbSecondRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzd(cnbSecondRequest.getQueryMap(((FlowSamsung) this.zzb).getVersion()), zzjxuVar));
    }

    public void zzn(SmsOtpInitialRequest smsOtpInitialRequest, zzjxu<Void> zzjxuVar) {
        zza(this.zzd.zze(smsOtpInitialRequest.getQueryMap(((FlowSamsung) this.zzb).getVersion()), zzjxuVar));
    }

    public void zzo(SmsOtpSecondRequest smsOtpSecondRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzf(smsOtpSecondRequest, zzjxuVar));
    }

    public void zzp(OpenIdRequest openIdRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzg(openIdRequest, zzjxuVar));
    }

    public void zzq(OpenIdAccessTokenRequest openIdAccessTokenRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzh(openIdAccessTokenRequest, zzjxuVar));
    }

    public void zzr(OpenIdTokenRequest openIdTokenRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzi(openIdTokenRequest, zzjxuVar));
    }

    public void zzs(OpenIdTokenRequestWithCode openIdTokenRequestWithCode, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzj(openIdTokenRequestWithCode, zzjxuVar));
    }

    public void zzt(CheckEligibilityRequest checkEligibilityRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzo(checkEligibilityRequest.getQueryMap(((FlowSamsung) this.zzb).getVersion()), zzjxuVar));
    }

    public void zzu(ManageSubscriptionRequest manageSubscriptionRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzp(manageSubscriptionRequest.getQueryMap(((FlowSamsung) this.zzb).getVersion()), zzjxuVar));
    }

    public void zzv(ManageServiceRequest manageServiceRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzq(manageServiceRequest.getQueryMap(((FlowSamsung) this.zzb).getVersion()), zzjxuVar));
    }

    public void zzw(AcquireConfigurationRequest acquireConfigurationRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzr(acquireConfigurationRequest.getQueryMap(((FlowSamsung) this.zzb).getVersion()), zzjxuVar));
    }

    public void zzx(ManageSupplementaryServicesRequest manageSupplementaryServicesRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zza(this.zzd.zzs(manageSupplementaryServicesRequest.getQueryMap(((FlowSamsung) this.zzb).getVersion()), zzjxuVar));
    }

    public zzfjv(zzfgz zzfgzVar, zzfjw zzfjwVar) {
        super(zzfgzVar);
        zzy(zzfgzVar, zzfjwVar);
    }
}
