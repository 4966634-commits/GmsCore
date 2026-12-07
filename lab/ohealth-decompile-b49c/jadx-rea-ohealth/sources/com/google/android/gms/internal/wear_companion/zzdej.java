package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class zzdej {
    public static final zzdej zza = new zzdej();
    private static final String[] zzb = zzbni.zza(zzdgx.zzf(), "[JsonTestConfigParser]");

    private zzdej() {
    }

    public final Configuration zza(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String[] strArr = zzb;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(file.toString().length() + 19);
            file.toString();
            for (String str : StringsKt.chunked("Parsing from file: ".concat(file.toString()), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        if (!file.exists()) {
            if (Log.isLoggable(strArr[0], 6)) {
                int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb2 = new StringBuilder(file.toString().length() + 27);
                sb2.append("Target file ");
                sb2.append(file);
                sb2.append(" does not exist");
                for (String str3 : StringsKt.chunked(sb2.toString(), length2)) {
                    String str4 = strArr[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.e(strArr[0], sb3.toString());
                }
            }
            return null;
        }
        try {
            return zzb(FilesKt.readText$default(file, null, 1, null));
        } catch (IOException e) {
            String[] strArr2 = zzb;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str5 : StringsKt.chunked("Unable to read from file.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str6 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb4.append(str6);
                    sb4.append(" ");
                    sb4.append(str5);
                    Log.e(strArr2[0], sb4.toString(), e);
                }
            }
            return null;
        } catch (JSONException e2) {
            String[] strArr3 = zzb;
            if (Log.isLoggable(strArr3[0], 6)) {
                for (String str7 : StringsKt.chunked("Error parsing test config JSON", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str8 = strArr3[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb5.append(str8);
                    sb5.append(" ");
                    sb5.append(str7);
                    Log.e(strArr3[0], sb5.toString(), e2);
                }
            }
            return null;
        }
    }

    @VisibleForTesting
    public final Configuration zzb(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        JSONObject jSONObject = new JSONObject(jsonString);
        Configuration.Builder builder = Configuration.builder();
        builder.setSpecification(jSONObject.optString("specification", ""));
        builder.setCarrierId(jSONObject.optInt("carrier_id", -1));
        builder.setDisplayName(jSONObject.optString("display_name", ""));
        builder.setEssEndpointUrl(jSONObject.optString("ess_endpoint_url", ""));
        builder.setFcmSenderId(jSONObject.optString("fcm_sender_id", ""));
        builder.setSupportNumber(jSONObject.optString("support_number", ""));
        builder.setSupportUrl(jSONObject.optString("support_url", ""));
        builder.setAppUrl(jSONObject.optString("app_url", ""));
        builder.setAppParameterValueOverride(jSONObject.optString("app_parameter_value_override", ""));
        builder.setDefaultSmdpAddress(jSONObject.optString("default_smdp_address", ""));
        builder.setVoiceTwinningEnabled(jSONObject.optBoolean("voice_twinning_enabled", false));
        builder.setMessageTwinningEnabled(jSONObject.optBoolean("message_twinning_enabled", false));
        builder.setCheckEligibilityWithoutAuth(jSONObject.optBoolean("check_eligibility_without_auth", false));
        builder.setCarrierAdditionalServicePackage(jSONObject.optString("carrier_additional_service", ""));
        builder.setRebootNeeded(jSONObject.optBoolean("reboot_needed", false));
        builder.setManageSubscriptionSupported(jSONObject.optBoolean("manage_subscription_supported", false));
        builder.setCellularOnlyAccess(jSONObject.optBoolean("cellular_only_access", false));
        builder.setCarrierAdditionalAppPreinstalled(jSONObject.optBoolean("carrier_additional_app_preinstalled", false));
        builder.setHttpFixedLength(jSONObject.optBoolean("http_fixed_length", false));
        builder.setTs43Version(jSONObject.optString("ts43_version", ""));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("service_provider_names");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                arrayList.add(strOptString);
            }
            builder.setServiceProviderNames(arrayList);
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("mccmnc_tuples");
        if (jSONArrayOptJSONArray2 != null) {
            ArrayList arrayList2 = new ArrayList();
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                arrayList2.add(strOptString2);
            }
            builder.setMccmncTuples(arrayList2);
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("setup_mechanisms");
        if (jSONArrayOptJSONArray3 != null) {
            ArrayList arrayList3 = new ArrayList();
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                arrayList3.add(Configuration.SetupMechanism.values()[jSONArrayOptJSONArray3.optInt(i3)]);
            }
            builder.setSetupMechanisms(arrayList3);
        } else {
            builder.setSetupMechanisms(CollectionsKt.listOf((Object[]) new Configuration.SetupMechanism[]{Configuration.SetupMechanism.QR_CODE, Configuration.SetupMechanism.ODSA}));
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("auth_mechanisms");
        if (jSONArrayOptJSONArray4 != null) {
            ArrayList arrayList4 = new ArrayList();
            int length4 = jSONArrayOptJSONArray4.length();
            for (int i4 = 0; i4 < length4; i4++) {
                arrayList4.add(Configuration.AuthenticationMechanism.values()[jSONArrayOptJSONArray4.optInt(i4)]);
            }
            builder.setAuthMechanisms(arrayList4);
        } else {
            builder.setAuthMechanisms(CollectionsKt.listOf(Configuration.AuthenticationMechanism.OIDC));
        }
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("whitelisted_urls");
        if (jSONArrayOptJSONArray5 != null) {
            ArrayList arrayList5 = new ArrayList();
            int length5 = jSONArrayOptJSONArray5.length();
            for (int i5 = 0; i5 < length5; i5++) {
                String strOptString3 = jSONArrayOptJSONArray5.optString(i5);
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                arrayList5.add(strOptString3);
            }
            builder.setWhitelistedUrls(arrayList5);
        }
        JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("companion_services");
        if (jSONArrayOptJSONArray6 != null) {
            ArrayList arrayList6 = new ArrayList();
            int length6 = jSONArrayOptJSONArray6.length();
            for (int i6 = 0; i6 < length6; i6++) {
                arrayList6.add(Configuration.CompanionService.values()[jSONArrayOptJSONArray6.optInt(i6)]);
            }
            builder.setCompanionServices(zzipa.zza(arrayList6));
        } else {
            builder.setCompanionServices(ImmutableList.of());
        }
        Configuration configurationBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(configurationBuild, "build(...)");
        return configurationBuild;
    }
}
