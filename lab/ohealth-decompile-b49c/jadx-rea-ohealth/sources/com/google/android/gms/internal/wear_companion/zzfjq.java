package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapPayldRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapPayldResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.InitialRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.InitialResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.IpAuthRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.IpAuthResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManagePushTokenResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManageServiceResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.OAuthTokenRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.OAuthTokenResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RegisteredDevicesResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RequestBase;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ServiceEntitlementStatusResponse;
import java.util.List;

/* loaded from: classes3.dex */
public class zzfjq extends zzfjh {
    private zzfjo zzd;

    public zzfjq(zzfgz zzfgzVar) {
        super(zzfgzVar);
        zzn(zzfgzVar, null);
    }

    private void zzn(zzfgz zzfgzVar, zzfjn zzfjnVar) {
        zzfjp zzfjpVar = new zzfjp(zzfgzVar.getFlowManagerHandler(), zzfgzVar.getFlowHandler(), zzfgzVar.getAuthManager());
        this.zzc = zzfjpVar;
        zzfjf zzfjfVar = new zzfjf(zzfjn.class, zzfjpVar, zzfhd.zza().zzV());
        this.zza = zzfjfVar;
        zzfjfVar.zza(zzfhd.zza().zzK());
        zzfhd.zza().zzaW(this.zza.zzk());
        if (zzfjnVar == null) {
            zzfjnVar = (zzfjn) this.zza.zzf();
        }
        this.zzd = new zzfjo(this.zza.zzi(), zzfjnVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjh
    public void zzb(String str) {
        this.zza.zza(str);
        zzfhd.zza().zzaW(this.zza.zzk());
        this.zzd.zza((zzfjn) this.zza.zzf());
    }

    public void zze(List<InitialRequest> list, zzjxu<List<InitialResponse>> zzjxuVar) {
        zza(this.zzd.zzb(list, zzjxuVar));
    }

    public void zzf(List<IpAuthRequest> list, zzjxu<List<IpAuthResponse>> zzjxuVar) {
        zza(this.zzd.zzc(list, zzjxuVar));
    }

    public void zzg(List<EapPayldRequest> list, zzjxu<List<EapPayldResponse>> zzjxuVar) {
        zza(this.zzd.zzd(list, zzjxuVar));
    }

    public void zzh(OAuthTokenRequest oAuthTokenRequest, zzjxu<OAuthTokenResponse> zzjxuVar, String str, String str2) {
        this.zzd.zza((zzfjn) this.zza.zzf());
        zza(this.zzd.zze(oAuthTokenRequest, zzjxuVar, str, str2));
    }

    public void zzi(List<RequestBase> list, zzjxu<List<RegisteredDevicesResponse>> zzjxuVar) {
        zza(this.zzd.zzf(list, zzjxuVar));
    }

    public void zzj(List<RequestBase> list, zzjxu<List<ServiceEntitlementStatusResponse>> zzjxuVar) {
        zza(this.zzd.zzg(list, zzjxuVar));
    }

    public void zzk(List<RequestBase> list, zzjxu<List<ManagePushTokenResponse>> zzjxuVar) {
        zza(this.zzd.zzh(list, zzjxuVar));
    }

    public void zzl(List<RequestBase> list, zzjxu<List<ManageServiceResponse>> zzjxuVar) {
        zza(this.zzd.zzi(list, zzjxuVar));
    }

    public void zzm() {
        this.zzc.zzi();
    }

    public zzfjq(zzfgz zzfgzVar, zzfjn zzfjnVar) {
        super(zzfgzVar);
        zzn(zzfgzVar, zzfjnVar);
    }
}
