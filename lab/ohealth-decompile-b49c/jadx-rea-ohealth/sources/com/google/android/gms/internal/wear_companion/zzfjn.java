package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.internal.wear_companion.zzfjg;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapPayldRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapPayldResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.InitialRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.InitialResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.IpAuthRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.IpAuthResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManagePushTokenResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManageServiceResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.OAuthTokenResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RegisteredDevicesResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RequestBase;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ServiceEntitlementStatusResponse;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface zzfjn {
    @zzfjg.zza
    @zzkbh(zza = "{path}")
    zzjxr<List<InitialResponse>> zza(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzfjg.zza @zzkat List<InitialRequest> list);

    @zzfjg.zza
    @zzkbh(zza = "{path}")
    zzjxr<List<EapPayldResponse>> zzb(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzfjg.zza @zzkat List<EapPayldRequest> list);

    @zzfjg.zza
    @zzkbh(zza = "{path}")
    zzjxr<List<IpAuthResponse>> zzc(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzfjg.zza @zzkat List<IpAuthRequest> list);

    @zzfjg.zza
    @zzkbh(zza = "{path}")
    @zzkax
    zzjxr<OAuthTokenResponse> zzd(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkav(zza = "grant_type") String str2, @zzkav(zza = "code") String str3, @zzkav(zza = "redirect_uri") String str4, @zzkav(zza = "client_id") String str5);

    @zzfjg.zza
    @zzkbh(zza = "{path}")
    zzjxr<List<RegisteredDevicesResponse>> zze(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzfjg.zza @zzkat List<RequestBase> list);

    @zzfjg.zza
    @zzkbh(zza = "{path}")
    zzjxr<List<ServiceEntitlementStatusResponse>> zzf(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzfjg.zza @zzkat List<RequestBase> list);

    @zzfjg.zza
    @zzkbh(zza = "{path}")
    zzjxr<List<ManagePushTokenResponse>> zzg(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzfjg.zza @zzkat List<RequestBase> list);

    @zzfjg.zza
    @zzkbh(zza = "{path}")
    zzjxr<List<ManageServiceResponse>> zzh(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzfjg.zza @zzkat List<RequestBase> list);
}
