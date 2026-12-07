package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/w0o;", "", "<init>", "()V", "", "state", "Lcom/oplus/aiunit/core/protocol/common/ErrorCode;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/aiunit/core/protocol/common/ErrorCode;", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class w0o {

    @NotNull
    public static final w0o a = new w0o();

    @JvmStatic
    @NotNull
    public static final ErrorCode a(int state) {
        if (state == 911) {
            return ErrorCode.kErrorScreenState;
        }
        if (state == 912) {
            return ErrorCode.kErrorChargeState;
        }
        switch (state) {
            case 0:
                return ErrorCode.kErrorRouterFail;
            case 1:
            case 2:
            case 3:
            case 4:
                return ErrorCode.kErrorNone;
            case 5:
                return ErrorCode.kErrorNoInternet;
            case 6:
                return ErrorCode.kErrorNoDownload;
            case 7:
            case 14:
                return ErrorCode.kErrorSwitchClose;
            case 8:
                return ErrorCode.kErrorNoApply;
            case 9:
                return ErrorCode.kErrorApplying;
            case 10:
                return ErrorCode.kErrorApplyFail;
            case 11:
                return ErrorCode.kErrorNoAccount;
            case 12:
                return ErrorCode.kErrorOffline;
            case 13:
                return ErrorCode.kErrorRouteDisabled;
            default:
                switch (state) {
                    case 900:
                        return ErrorCode.kErrorLowMemory;
                    case 901:
                        return ErrorCode.kErrorLowBattery;
                    case 902:
                        return ErrorCode.kErrorLowPowerSaveModel;
                    case 903:
                        return ErrorCode.kErrorOverload;
                    case 904:
                        return ErrorCode.kErrorHighTemperature;
                    case 905:
                        return ErrorCode.kErrorUserForceLocal;
                    case 906:
                        return ErrorCode.kErrorPrivacyReject;
                    case SHUTTLECOCK_KICKING_VALUE:
                        return ErrorCode.kErrorUrlEmpty;
                    default:
                        return ErrorCode.UNKNOWN;
                }
        }
    }
}
