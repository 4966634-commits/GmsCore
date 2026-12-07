package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EsGenericRequest;
import java.util.List;

/* loaded from: classes4.dex */
public final class ManageServiceRequest extends EsGenericRequest {

    @zzg(zza = "1.14")
    private String companion_device_service;

    @zzh(zza = "4.00")
    private String companion_terminal_service;
    private Integer operation_type;

    public static final class Builder extends EsGenericRequest.Builder<Builder> {
        private String companionDeviceService;
        private Integer operationType;

        public Builder() {
            setOperation(zzfjs.zzL);
        }

        public Builder setCompanionDeviceService(String str) {
            this.companionDeviceService = str;
            return this;
        }

        public Builder setOperationType(Integer num) {
            this.operationType = num;
            return this;
        }

        @Override // com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EsGenericRequest.Builder
        public ManageServiceRequest build() {
            return new ManageServiceRequest(this);
        }
    }

    private ManageServiceRequest(Builder builder) {
        super(builder);
        this.operation_type = builder.operationType;
        this.companion_device_service = builder.companionDeviceService;
        this.companion_terminal_service = builder.companionDeviceService;
    }

    public static ManageServiceRequest make(int i, int i2, @Nullable String str, String str2, String str3, String str4, @Nullable String str5, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str6, String str7, String str8, @Nullable String str9) throws IllegalArgumentException {
        if (i <= 0) {
            throw new IllegalArgumentException("vers is " + i);
        }
        if (str == null) {
            throw new IllegalArgumentException("terminal_id is null");
        }
        if (str5 == null) {
            throw new IllegalArgumentException("companion_terminal_id is null");
        }
        if (str9 == null) {
            throw new IllegalArgumentException("token is null");
        }
        if (str6 == null) {
            throw new IllegalArgumentException("companion_device_service is null");
        }
        if (list != null && list.size() > 1) {
            throw new IllegalArgumentException("invalid companion_subscription_id size: " + list.size());
        }
        if (list2 != null && list2.size() > 1) {
            throw new IllegalArgumentException("invalid companion_terminal_iccids size: " + list2.size());
        }
        Builder builder = new Builder();
        builder.setOperation(zzfjs.zzL);
        builder.setOperationType(Integer.valueOf(i2));
        builder.setVers(Integer.valueOf(i));
        builder.setTerminalId(str);
        builder.setTerminalVendor(Build.MANUFACTURER);
        builder.setTerminalModel(Build.MODEL);
        builder.setTerminalSwVersion(Build.VERSION.RELEASE);
        builder.setSubscriptionId(str2);
        builder.setTerminalIccid(str3);
        builder.setTerminalImsi(str4);
        builder.setCompanionTerminalId(str5);
        builder.setCompanionSubscriptionId(list);
        builder.setCompanionTerminalIccids(list2);
        builder.setCompanionDeviceService(str6);
        builder.setCompanionTerminalVendor(zzfhd.zza().zzF());
        builder.setCompanionTerminalModel(str7);
        builder.setCompanionTerminalSwVersion(str8);
        builder.setToken(str9);
        builder.setCompanionCustomName(zzfhd.zza().zzH());
        return builder.build();
    }

    public String getCompanion_device_service() {
        return this.companion_device_service;
    }

    public String getCompanion_terminal_service() {
        return this.companion_terminal_service;
    }

    public Integer getOperation_type() {
        return this.operation_type;
    }

    @Override // com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EsGenericRequest
    public void isValid() throws IllegalArgumentException {
        super.isValid();
        if (TextUtils.isEmpty(this.companion_device_service)) {
            throw new IllegalArgumentException("companion_device_service is empty");
        }
        List<String> list = this.companion_subscription_id;
        if (list != null && list.size() > 1) {
            throw new IllegalArgumentException("invalid companion_subscription_id size: " + this.companion_subscription_id.size());
        }
        List<String> list2 = this.companion_terminal_iccids;
        if (list2 == null || list2.size() <= 1) {
            return;
        }
        throw new IllegalArgumentException("invalid companion_terminal_iccids size: " + this.companion_terminal_iccids.size());
    }
}
