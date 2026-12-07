package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.account.IAccount;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/tkm;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "Lcom/oplus/aiunit/vision/f53;", "checkAccountDeviceMatchCallback", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;Lcom/oplus/aiunit/vision/f53;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/f53;", "", "n", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "o", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class tkm extends com.heytap.health.devicepair.manager.a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final f53 checkAccountDeviceMatchCallback;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IAccount.HealthBrand.values().length];
            try {
                iArr[IAccount.HealthBrand.ONEPLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IAccount.HealthBrand.OPPO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IAccount.HealthBrand.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkm(@NotNull PairContext pairContext, @NotNull f53 checkAccountDeviceMatchCallback) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        Intrinsics.checkNotNullParameter(checkAccountDeviceMatchCallback, "checkAccountDeviceMatchCallback");
        this.checkAccountDeviceMatchCallback = checkAccountDeviceMatchCallback;
        this.TAG = "TaskCheckAccountDeviceMatch";
    }

    public static final boolean r(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.j4();
    }

    public static final Unit s(tkm tkmVar, ResultData resultData) {
        tkmVar.checkAccountDeviceMatchCallback.b(resultData);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    public Object a(@NotNull Continuation<? super ResultData> continuation) {
        final ResultData resultDataB;
        IAccount.HealthBrand healthBrandX = bm.a().x();
        Intrinsics.checkNotNullExpressionValue(healthBrandX, "currentBrand(...)");
        boolean zBooleanValue = ((Boolean) ur5.e(getPairContext().getPairParams().getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.rkm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(tkm.r((DeviceModel) obj));
            }
        })).booleanValue();
        int i = b.$EnumSwitchMapping$0[healthBrandX.ordinal()];
        if (i == 1) {
            resultDataB = !zBooleanValue ? b(1, ResultData.PairFailType.NORMAL, "oneplus account,not match device") : ResultData.Companion.d(ResultData.INSTANCE, 0, "oneplus account and device", 1, null);
        } else if (i == 2) {
            resultDataB = zBooleanValue ? b(2, ResultData.PairFailType.NORMAL, "oppo account,not match device") : ResultData.Companion.d(ResultData.INSTANCE, 0, "oppo account and device", 1, null);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            resultDataB = ResultData.Companion.d(ResultData.INSTANCE, 0, "not login", 1, null);
        }
        if (!resultDataB.b()) {
            getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.skm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return tkm.s(this.i, resultDataB);
                }
            });
        }
        return resultDataB;
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }
}
