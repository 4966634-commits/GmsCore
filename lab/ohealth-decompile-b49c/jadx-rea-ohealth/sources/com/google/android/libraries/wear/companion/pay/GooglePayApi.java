package com.google.android.libraries.wear.companion.pay;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0001\u0011J,\u0010\u0002\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\b\u0012\u0004\u0012\u00020\u0006`\u00070\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\r\u001a\u00020\tH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/pay/GooglePayApi;", "", "startPaySetup", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/companion/pay/GooglePayApi$ErrorCode;", "Lcom/google/android/libraries/wear/common/result/SuccessOr;", "peerId", "", "preparePaySetup", "isGooglePayAvailable", "", "getLabel", "getIcon", "Landroid/graphics/drawable/Drawable;", "isGoogleWallet", "ErrorCode", "java.com.google.android.libraries.wear.companion.pay_pay"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface GooglePayApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/pay/GooglePayApi$ErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", "java.com.google.android.libraries.wear.companion.pay_pay"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ErrorCode {
        public static final ErrorCode zza;
        public static final ErrorCode zzb;
        public static final ErrorCode zzc;
        public static final ErrorCode zzd;
        public static final ErrorCode zze;
        private static final /* synthetic */ ErrorCode[] zzf;
        private static final /* synthetic */ EnumEntries zzg;

        static {
            ErrorCode errorCode = new ErrorCode("GENERIC_ERROR", 0);
            zza = errorCode;
            ErrorCode errorCode2 = new ErrorCode("UNSUPPORTED_API_ERROR", 1);
            zzb = errorCode2;
            ErrorCode errorCode3 = new ErrorCode("NO_VALID_ACCOUNT_ERROR", 2);
            zzc = errorCode3;
            ErrorCode errorCode4 = new ErrorCode("LOCK_SCREEN_NOT_SET_UP_ERROR", 3);
            zzd = errorCode4;
            ErrorCode errorCode5 = new ErrorCode("SET_UP_CANCELLED_ERROR", 4);
            zze = errorCode5;
            ErrorCode[] errorCodeArr = {errorCode, errorCode2, errorCode3, errorCode4, errorCode5};
            zzf = errorCodeArr;
            zzg = EnumEntriesKt.enumEntries(errorCodeArr);
        }

        private ErrorCode(String str, int i) {
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) zzf.clone();
        }
    }

    Drawable getIcon();

    String getLabel();

    SingleValueStream<Boolean> isGooglePayAvailable(String peerId);

    boolean isGoogleWallet();

    void preparePaySetup(String peerId);

    SingleValueStream<Result<Unit, ErrorCode>> startPaySetup(String peerId);
}
