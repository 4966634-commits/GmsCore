package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EsGenericRequest;
import java.util.List;

/* loaded from: classes4.dex */
public final class ManageSubscriptionRequest extends EsGenericRequest {

    @zzh(zza = "4.00")
    private String companion_terminal_eid;

    @zzh(zza = "4.00")
    private String companion_terminal_service;

    @zzg(zza = "1.14")
    private String eid;
    private Integer operation_type;

    public static final class Builder extends EsGenericRequest.Builder<Builder> {
        private String companionDeviceService;
        private String eid;
        private Integer operationType;

        public Builder() {
            setOperation("ManageSubscription");
        }

        public Builder setCompanionDeviceService(String str) {
            this.companionDeviceService = str;
            return this;
        }

        public Builder setEid(String str) {
            this.eid = str;
            return this;
        }

        public Builder setOperationType(Integer num) {
            this.operationType = num;
            return this;
        }

        @Override // com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EsGenericRequest.Builder
        public ManageSubscriptionRequest build() {
            return new ManageSubscriptionRequest(this);
        }
    }

    private ManageSubscriptionRequest(Builder builder) {
        super(builder);
        this.operation_type = builder.operationType;
        this.eid = builder.eid;
        this.companion_terminal_eid = builder.eid;
        this.companion_terminal_service = builder.companionDeviceService;
    }

    public static ManageSubscriptionRequest make(int i, int i2, @Nullable String str, String str2, String str3, String str4, @Nullable String str5, @Nullable String str6, @Nullable List<String> list, String str7, String str8, @Nullable String str9) throws IllegalArgumentException {
        if (i2 <= 0) {
            throw new IllegalArgumentException("vers is " + i2);
        }
        if (str == null) {
            throw new IllegalArgumentException("terminal_id is null");
        }
        if (str5 == null) {
            throw new IllegalArgumentException("companion_terminal_id is null");
        }
        if (str6 == null) {
            throw new IllegalArgumentException("eid is null");
        }
        if (str9 == null) {
            throw new IllegalArgumentException("token is null");
        }
        Builder builder = new Builder();
        builder.setOperation("ManageSubscription");
        builder.setOperationType(Integer.valueOf(i));
        builder.setVers(Integer.valueOf(zzfhd.zza().zzaj()));
        builder.setTerminalId(str);
        builder.setTerminalVendor(Build.MANUFACTURER);
        builder.setTerminalModel(Build.MODEL);
        builder.setTerminalSwVersion(Build.VERSION.RELEASE);
        builder.setSubscriptionId(str2);
        builder.setTerminalIccid(str3);
        builder.setTerminalImsi(str4);
        builder.setCompanionTerminalId(str5);
        builder.setEid(str6);
        builder.setCompanionTerminalVendor(zzfhd.zza().zzF());
        builder.setCompanionTerminalModel(str7);
        builder.setCompanionSubscriptionId(list);
        builder.setCompanionTerminalIccids(list);
        builder.setCompanionTerminalSwVersion(str8);
        builder.setToken(str9);
        builder.setCompanionCustomName(zzfhd.zza().zzH());
        return builder.build();
    }

    public String getCompanion_terminal_eid() {
        return this.companion_terminal_eid;
    }

    public String getCompanion_terminal_service() {
        return this.companion_terminal_service;
    }

    public String getEid() {
        return this.eid;
    }

    public Integer getOperation_type() {
        return this.operation_type;
    }

    @Override // com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EsGenericRequest
    public void isValid() throws IllegalArgumentException {
        super.isValid();
        if (TextUtils.isEmpty(this.eid)) {
            throw new IllegalArgumentException("eid is empty");
        }
    }
}
