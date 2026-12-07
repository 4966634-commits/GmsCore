package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EsGenericRequest;

/* loaded from: classes4.dex */
public final class CheckEligibilityRequest extends EsGenericRequest {

    public static final class Builder extends EsGenericRequest.Builder<Builder> {
        public Builder() {
            setOperation("CheckEligibility");
        }

        @Override // com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EsGenericRequest.Builder
        public CheckEligibilityRequest build() {
            return new CheckEligibilityRequest(this);
        }
    }

    private CheckEligibilityRequest(Builder builder) {
        super(builder);
    }

    public static CheckEligibilityRequest make(int i, @Nullable String str, String str2, String str3, String str4, @Nullable String str5, String str6, String str7, @Nullable String str8, String str9) throws IllegalArgumentException {
        if (i <= 0) {
            throw new IllegalArgumentException("vers is " + i);
        }
        if (str == null) {
            throw new IllegalArgumentException("terminal_id is null");
        }
        if (str5 == null) {
            throw new IllegalArgumentException("companion_terminal_id is null");
        }
        if (str8 == null) {
            throw new IllegalArgumentException("token is null");
        }
        Builder builder = new Builder();
        builder.setOperation("CheckEligibility");
        builder.setVers(Integer.valueOf(i));
        builder.setTerminalId(str);
        builder.setTerminalVendor(Build.MANUFACTURER);
        builder.setTerminalModel(Build.MODEL);
        builder.setTerminalSwVersion(Build.VERSION.RELEASE);
        builder.setSubscriptionId(str2);
        builder.setTerminalIccid(str3);
        builder.setTerminalImsi(str4);
        builder.setCompanionTerminalId(str5);
        builder.setCompanionTerminalVendor(zzfhd.zza().zzF());
        builder.setCompanionTerminalModel(str6);
        builder.setCompanionTerminalSwVersion(str7);
        builder.setToken(str8);
        builder.setCompanionCustomName(zzfhd.zza().zzH());
        if (!TextUtils.isEmpty(str9)) {
            builder.setNotifClient(zzfjs.zzR);
            builder.setNotifAction(2);
            builder.setNotifToken(str9);
        }
        return builder.build();
    }
}
