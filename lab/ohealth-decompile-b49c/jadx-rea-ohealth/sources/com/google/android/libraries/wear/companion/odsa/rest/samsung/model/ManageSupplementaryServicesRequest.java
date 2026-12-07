package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import android.os.Build;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EsGenericRequest;

/* loaded from: classes4.dex */
public final class ManageSupplementaryServicesRequest extends EsGenericRequest {
    private Integer call_fwd_action;
    private Integer operation_type;

    public static final class Builder extends EsGenericRequest.Builder<Builder> {
        private Integer callFwdAction;
        private Integer operationType;

        public Builder() {
            setOperation(zzfjs.zzN);
        }

        public Builder setCallFwdAction(Integer num) {
            this.callFwdAction = num;
            return this;
        }

        public Builder setOperationType(Integer num) {
            this.operationType = num;
            return this;
        }

        @Override // com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EsGenericRequest.Builder
        public ManageSupplementaryServicesRequest build() {
            return new ManageSupplementaryServicesRequest(this);
        }
    }

    private ManageSupplementaryServicesRequest(Builder builder) {
        super(builder);
        this.operation_type = builder.operationType;
        this.call_fwd_action = builder.callFwdAction;
    }

    public static ManageSupplementaryServicesRequest make(int i, int i2, @Nullable String str, String str2, String str3, String str4, @Nullable String str5, @Nullable String str6, int i3) throws IllegalArgumentException {
        if (i <= 0) {
            throw new IllegalArgumentException("vers is " + i);
        }
        if (str == null) {
            throw new IllegalArgumentException("terminal_id is null");
        }
        if (str5 == null) {
            throw new IllegalArgumentException("companion_terminal_id is null");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("call_fwd_action is " + i3);
        }
        if (str6 == null) {
            throw new IllegalArgumentException("token is null ");
        }
        Builder builder = new Builder();
        builder.setOperation(zzfjs.zzN);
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
        builder.setToken(str6);
        builder.setCallFwdAction(Integer.valueOf(i3));
        builder.setCompanionCustomName(zzfhd.zza().zzH());
        return builder.build();
    }

    public Integer getCall_fwd_action() {
        return this.call_fwd_action;
    }

    public Integer getOperation_type() {
        return this.operation_type;
    }

    @Override // com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EsGenericRequest
    public void isValid() throws IllegalArgumentException {
        super.isValid();
        if (this.call_fwd_action.intValue() < 0) {
            throw new IllegalArgumentException("call_fwd_action is ".concat(String.valueOf(this.call_fwd_action)));
        }
    }
}
