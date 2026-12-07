package com.heytap.sports.recommend.service;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.recommend.util.FeatureAvailabilityPolicy;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.hn8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.wrc;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/sports/recommend/service/AiCoachRegionGuard;", "", "<init>", "()V", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "", "c", "()Ljava/lang/String;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AiCoachRegionGuard {

    @NotNull
    public static final AiCoachRegionGuard a = new AiCoachRegionGuard();

    public final boolean a() {
        return wrc.c() && euf.a.s();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull Continuation<? super AiCoachRegionState> continuation) {
        AiCoachRegionGuard$check$1 aiCoachRegionGuard$check$1;
        String str;
        String str2;
        if (continuation instanceof AiCoachRegionGuard$check$1) {
            aiCoachRegionGuard$check$1 = (AiCoachRegionGuard$check$1) continuation;
            int i = aiCoachRegionGuard$check$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aiCoachRegionGuard$check$1.label = i - Integer.MIN_VALUE;
            } else {
                aiCoachRegionGuard$check$1 = new AiCoachRegionGuard$check$1(this, continuation);
            }
        }
        Object obj = aiCoachRegionGuard$check$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aiCoachRegionGuard$check$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            euf eufVar = euf.a;
            if (!eufVar.u()) {
                return AiCoachRegionState.UNKNOWN;
            }
            String strC = c();
            String strF = eufVar.f();
            if (strC.length() == 0) {
                return AiCoachRegionState.UNKNOWN;
            }
            hn8 hn8Var = hn8.a;
            aiCoachRegionGuard$check$1.L$0 = strC;
            aiCoachRegionGuard$check$1.L$1 = strF;
            aiCoachRegionGuard$check$1.label = 1;
            Object objC = hn8Var.c(strC, strF, aiCoachRegionGuard$check$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strF;
            obj = objC;
            str2 = strC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) aiCoachRegionGuard$check$1.L$1;
            str2 = (String) aiCoachRegionGuard$check$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        AiCoachRegionState aiCoachRegionState = (AiCoachRegionState) obj;
        return (Intrinsics.areEqual(str, euf.a.f()) && Intrinsics.areEqual(str2, c()) && (aiCoachRegionState == AiCoachRegionState.DISABLED || a())) ? aiCoachRegionState : AiCoachRegionState.UNKNOWN;
    }

    public final String c() {
        try {
            return FeatureAvailabilityPolicy.a.e(nl0.a(jf8.a()));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return "";
        }
    }
}
