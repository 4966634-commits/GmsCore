package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.account.IAccount;
import com.heytap.health.account.VerifyBusinessType;
import com.oplus.accountsdk.base.sdk.verifysystembasic.AcVerifyAgent;
import com.oplus.accountsdk.base.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.oplus.accountsdk.base.sdk.verifysystembasic.data.AcVerifyResultData;
import com.oplus.accountsdk.base.sdk.verifysystembasic.data.VerifyParam;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/nbo;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "appId", "appKey", zzfjs.zzad, "Lcom/heytap/health/account/VerifyBusinessType;", "type", "Lcom/heytap/health/account/IAccount$a;", "Lcom/oplus/aiunit/vision/qbo;", "verifyCallback", "", "c", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/account/VerifyBusinessType;Lcom/heytap/health/account/IAccount$a;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "account_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class nbo {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VerifyBusinessType.values().length];
            try {
                iArr[VerifyBusinessType.GENERATE_ACCOUNT_TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void d(IAccount.a aVar, String str, String str2, String str3, String str4, String str5, Activity activity, AcVerifyResultData acVerifyResultData) {
        f2b.c("VerificationDelegate", "verify result = " + acVerifyResultData);
        Intrinsics.checkNotNull(acVerifyResultData);
        f2b.o("VerificationDelegate", "verify result code = " + acVerifyResultData.getCode());
        int code = acVerifyResultData.getCode();
        if (code == -5004 || code == -5003) {
            AcVerifyAgent.startVerifyForResult(activity, new VerifyParam.Builder().userToken(str).bizk(str2).bizs(str3).businessId(str4).userToken(str).appI(str5).operateType("COMPLETE_TYPE").create(), new VerifySysCallBack() { // from class: com.oplus.aiunit.vision.mbo
                @Override // com.oplus.accountsdk.base.sdk.verifysystembasic.callback.VerifySysCallBack
                public final void callBack(AcVerifyResultData acVerifyResultData2) {
                    nbo.e(acVerifyResultData2);
                }
            }, true);
            aVar.a(new VerifyResult(false, "", false));
        } else if (code != -200) {
            aVar.a(new VerifyResult(false, "", acVerifyResultData.getCode() == -5002));
        } else {
            String ticket = acVerifyResultData.getTicket();
            aVar.a(new VerifyResult(true, ticket != null ? ticket : "", false));
        }
    }

    public static final void e(AcVerifyResultData acVerifyResultData) {
        f2b.c("VerificationDelegate", "complete verify result = " + acVerifyResultData);
        Intrinsics.checkNotNull(acVerifyResultData);
        f2b.o("VerificationDelegate", "complete verify result code = " + acVerifyResultData.getCode());
    }

    public final void c(@NotNull final Activity activity, @NotNull final String appId, @NotNull final String appKey, @NotNull final String token, @NotNull VerifyBusinessType type, @NotNull final IAccount.a<VerifyResult> verifyCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(verifyCallback, "verifyCallback");
        f2b.o("VerificationDelegate", "verifySystem");
        sl slVar = sl.a;
        final String strB = slVar.b();
        if (b.$EnumSwitchMapping$0[type.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        final String strA = slVar.a();
        AcVerifyAgent.startVerifyForResult(activity, new VerifyParam.Builder().bizk(appKey).bizs(strB).businessId(strA).userToken(token).appI(appId).operateType("VERIFY_TYPE").create(), new VerifySysCallBack() { // from class: com.oplus.aiunit.vision.lbo
            @Override // com.oplus.accountsdk.base.sdk.verifysystembasic.callback.VerifySysCallBack
            public final void callBack(AcVerifyResultData acVerifyResultData) {
                nbo.d(verifyCallback, token, appKey, strB, strA, appId, activity, acVerifyResultData);
            }
        }, true);
    }
}
