package com.google.android.libraries.wear.companion.enterprise;

import android.accounts.Account;
import android.content.ComponentName;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class zzb {
    public static final zza zza = new zza(null);
    private static final String zzc;
    private final JSONObject zzb;

    static {
        String strZzb = zzbne.zzb("EnrollmentIntent");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzb() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void zzb(String str, String str2) {
        try {
            Intrinsics.checkNotNull(this.zzb.put("android.app.extra.PROVISIONING_DEVICE_ADMIN_COMPONENT_NAME", str2));
        } catch (JSONException e) {
            String str3 = zzc;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to add extra", 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str3, it.next(), e);
                }
            }
        }
    }

    private final JSONObject zzc() throws JSONException {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = this.zzb;
            if (jSONObject2.has("android.app.extra.PROVISIONING_ADMIN_EXTRAS_BUNDLE")) {
                jSONObject = jSONObject2.getJSONObject("android.app.extra.PROVISIONING_ADMIN_EXTRAS_BUNDLE");
            }
        } catch (JSONException e) {
            String str = zzc;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to get admin extras", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
            try {
                Intrinsics.checkNotNull(this.zzb.put("android.app.extra.PROVISIONING_ADMIN_EXTRAS_BUNDLE", jSONObject));
            } catch (JSONException e2) {
                String str2 = zzc;
                if (Log.isLoggable(str2, 5)) {
                    Iterator<String> it2 = StringsKt.chunked("Failed to put admin extras", 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.w(str2, it2.next(), e2);
                    }
                }
            }
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzb) && Intrinsics.areEqual(this.zzb, ((zzb) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() throws JSONException {
        zzb("android.app.extra.PROVISIONING_DEVICE_ADMIN_COMPONENT_NAME", new ComponentName("com.google.android.apps.work.clouddpc", "com.google.android.apps.work.clouddpc.receivers.CloudDeviceAdminReceiver").flattenToString());
        zza("com.google.android.apps.work.clouddpc.EXTRA_PROVISION_MODE", "device_owner");
        try {
            String string = this.zzb.toString(2);
            Intrinsics.checkNotNull(string);
            return string;
        } catch (JSONException e) {
            String str = zzc;
            if (!Log.isLoggable(str, 6)) {
                return "";
            }
            Iterator<String> it = StringsKt.chunked("Failed to format", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next(), e);
            }
            return "";
        }
    }

    public final zzb zza(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            Intrinsics.checkNotNull(zzc().put(key, value));
            return this;
        } catch (JSONException e) {
            String str = zzc;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to add admin extra", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
            return this;
        }
    }

    public zzb(JSONObject intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.zzb = intent;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public zzb(Account account) {
        this(null, 1, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(account, "account");
        String name = account.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        zza("com.google.android.apps.work.clouddpc.EXTRA_ACCOUNT_NAME", name);
        String type = account.type;
        Intrinsics.checkNotNullExpressionValue(type, "type");
        zza("com.google.android.apps.work.clouddpc.EXTRA_ACCOUNT_TYPE", type);
    }

    public /* synthetic */ zzb(JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(new JSONObject());
    }
}
