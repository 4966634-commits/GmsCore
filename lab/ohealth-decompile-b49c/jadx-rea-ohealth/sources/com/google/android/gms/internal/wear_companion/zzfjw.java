package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.internal.wear_companion.zzfjg;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapPayldRequestTs43;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapRelayPacket;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import java.util.Map;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
public interface zzfjw {
    @zzkay(zza = "{path}")
    zzjxr<Void> zza(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzb(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbn Map<String, Object> map2);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Void> zzc(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbn Map<String, Object> map2);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzd(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbm(zza = "terminal_id") String str2, @zzkbm(zza = "OTP") String str3);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zze(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbm(zza = "terminal_id") String str2, @zzkbm(zza = "terminal_vendor") String str3, @zzkbm(zza = "terminal_model") String str4, @zzkbm(zza = "terminal_sw_version") String str5, @zzkbm(zza = zzfjs.zzaA) String str6, @zzkbm(zza = "vers") int i, @zzkbm(zza = "entitlement_version") String str7, @zzkbm(zza = "companion_terminal_id") String str8);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzf(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbm(zza = "terminal_id") String str2, @zzkbm(zza = zzfjs.zzae) String str3, @zzkbm(zza = "terminal_vendor") String str4, @zzkbm(zza = "terminal_model") String str5, @zzkbm(zza = "terminal_sw_version") String str6, @zzkbm(zza = zzfjs.zzaA) String str7, @zzkbm(zza = "vers") int i);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzg(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbm(zza = "code") String str2, @zzkbm(zza = "state") String str3);

    @zzkay
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzh(@zzkbr String str, @zzkbc Map<String, String> map);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzi(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbn Map<String, Object> map2);

    @zzkay(zza = "{path}")
    @zzfjg.zza
    zzjxr<EapRelayPacket> zzj(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbn Map<String, Object> map2);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzk(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbm(zza = "terminal_id") String str2, @zzkbm(zza = "EAP_PAYLD") String str3, @zzkbm(zza = zzfjs.zzaA) String str4, @zzkbm(zza = "terminal_vendor") String str5, @zzkbm(zza = "terminal_model") String str6, @zzkbm(zza = "terminal_sw_version") String str7, @zzkbm(zza = "vers") Integer num);

    @zzkbh(zza = "{path}")
    zzjxr<ResponseBody> zzl(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzfjg.zza @zzkat EapPayldRequestTs43 eapPayldRequestTs43);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzm(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbn Map<String, Object> map2);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzn(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbn Map<String, Object> map2);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzo(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbn Map<String, Object> map2);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzp(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbn Map<String, Object> map2);

    @zzkay(zza = "{path}")
    @zzfjg.zzb
    zzjxr<Rcc14Response> zzq(@zzkbl(zza = "path", zzb = true) String str, @zzkbc Map<String, String> map, @zzkbn Map<String, Object> map2);
}
