package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.annotation.WorkerThread;
import androidx.autofill.HintConstants;
import com.google.android.libraries.wear.companion.R;
import com.google.android.libraries.wear.companion.optin.permissions.PermissionApi;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class zzdcc implements zzdbv {
    public static final zzdcb zza = new zzdcb(null);
    private static final String zzf;
    private final PackageManager zzb;
    private final TelephonyManager zzc;
    private final PermissionApi zzd;
    private final Context zze;

    static {
        String strZzb = zzbne.zzb("FallbackEmerNumDataSrc");
        zzbni.zzb(strZzb);
        zzf = strZzb;
    }

    public zzdcc(PackageManager packageManager, TelephonyManager telephonyManager, PermissionApi permissionApi, Context context) {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        Intrinsics.checkNotNullParameter(permissionApi, "permissionApi");
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = packageManager;
        this.zzc = telephonyManager;
        this.zzd = permissionApi;
        this.zze = context;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.gms.internal.wear_companion.zzdbv
    @WorkerThread
    public final List zza() throws JSONException, Resources.NotFoundException {
        boolean z;
        String str;
        String str2;
        int iPow;
        boolean z2 = true;
        String str3 = "getJSONArray(...)";
        if (!zzb()) {
            return CollectionsKt.emptyList();
        }
        try {
            String networkCountryIso = this.zzc.getNetworkCountryIso();
            if (networkCountryIso != null && networkCountryIso.length() != 0) {
                InputStream inputStreamOpenRawResource = this.zze.getResources().openRawResource(R.raw.country_ecc);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[1024];
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, "UTF-8"));
                    while (true) {
                        int i = bufferedReader.read(cArr);
                        if (i == -1) {
                            break;
                        }
                        stringWriter.write(cArr, 0, i);
                    }
                    Unit unit = Unit.INSTANCE;
                    JSONObject jSONObject = null;
                    CloseableKt.closeFinally(inputStreamOpenRawResource, null);
                    JSONArray jSONArray = new JSONArray(stringWriter.toString());
                    int length = jSONArray.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        if (StringsKt.equals(jSONArray.getJSONObject(i2).getString("iso"), networkCountryIso, true)) {
                            jSONObject = jSONArray.getJSONObject(i2);
                            break;
                        }
                        i2++;
                    }
                    if (jSONObject == null) {
                        return CollectionsKt.emptyList();
                    }
                    JSONArray jSONArray2 = jSONObject.getJSONArray("eccList");
                    Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
                    ArrayList arrayList = new ArrayList();
                    int length2 = jSONArray2.length();
                    int i3 = 0;
                    while (i3 < length2) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                        String string = jSONObject2.getString(HintConstants.AUTOFILL_HINT_PHONE_NUMBER);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        JSONArray jSONArray3 = jSONObject2.getJSONArray("type");
                        Intrinsics.checkNotNullExpressionValue(jSONArray3, str3);
                        ArrayList arrayList2 = new ArrayList();
                        int length3 = jSONArray3.length();
                        int i4 = 0;
                        while (i4 < length3) {
                            if (jSONArray3.getInt(i4) == 0) {
                                z = z2;
                                str = str3;
                                str2 = networkCountryIso;
                                iPow = 0;
                            } else {
                                z = z2;
                                str = str3;
                                str2 = networkCountryIso;
                                iPow = (int) Math.pow(2.0d, r15 - 1);
                            }
                            arrayList2.add(Integer.valueOf(iPow));
                            i4++;
                            z2 = z;
                            str3 = str;
                            networkCountryIso = str2;
                        }
                        boolean z3 = z2;
                        String str4 = networkCountryIso;
                        zzanr zzanrVarZza = zzans.zza();
                        zzanrVarZza.zza(string);
                        zzanrVarZza.zzh(str4);
                        zzanrVarZza.zzb(arrayList2);
                        zzanrVarZza.zzg(-1);
                        arrayList.add(zzanrVarZza.zzR());
                        i3++;
                        networkCountryIso = str4;
                        z2 = z3;
                        str3 = str3;
                    }
                    return arrayList;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStreamOpenRawResource, th);
                        throw th2;
                    }
                }
            }
            String str5 = zzf;
            if (Log.isLoggable(str5, 6)) {
                Iterator<String> it = StringsKt.chunked("country code not available on device.", 4064 - str5.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str5, it.next());
                }
            }
            return CollectionsKt.emptyList();
        } catch (Exception e) {
            String str6 = zzf;
            if (Log.isLoggable(str6, 6)) {
                Iterator<String> it2 = StringsKt.chunked("failed to parse fallback ecc list", 4064 - str6.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str6, it2.next(), e);
                }
            }
            return CollectionsKt.emptyList();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbv
    public final boolean zzb() {
        this.zzb.hasSystemFeature("android.hardware.telephony");
        return false;
    }
}
