package com.heytap.health.settings.watch.sporthealthsettings2;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SkipToday;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SkipTodayConfirm;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.r5k;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t0\b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/HrvSettingRepository;", "", "<init>", "()V", "", "skipValue", "reasonValue", "curMonthSkippedCount", "Lcom/oplus/aiunit/vision/ci3;", "Lkotlin/Pair;", "", "resultCallback", "", "b", "(IIILcom/oplus/aiunit/vision/ci3;)V", "code", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class HrvSettingRepository {
    public final void a(int code, int curMonthSkippedCount) {
        ip4 ip4Var = lo4.managerApi;
        if (!ip4Var.isCurrentConnected()) {
            f2b.o("HrvSettingRepository", "no Connected");
            return;
        }
        String currentConnectId = ip4Var.getCurrentConnectId();
        if (currentConnectId == null) {
            f2b.o("HrvSettingRepository", "deviceMac is null");
            return;
        }
        FitnessProtoV2$SkipTodayConfirm fitnessProtoV2$SkipTodayConfirmBuild = FitnessProtoV2$SkipTodayConfirm.newBuilder().setCode(code).setCurrentMonthSkippedCount(curMonthSkippedCount).build();
        BuildersKt__Builders_commonKt.launch$default(r5k.j, null, null, new HrvSettingRepository$sendDevSkipTodayResult$1(fitnessProtoV2$SkipTodayConfirmBuild, currentConnectId, new MessageEvent(5, 247, fitnessProtoV2$SkipTodayConfirmBuild.toByteArray()), null), 3, null);
    }

    public final void b(int skipValue, int reasonValue, int curMonthSkippedCount, @NotNull ci3<Pair<Integer, String>> resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        ip4 ip4Var = lo4.managerApi;
        if (!ip4Var.isCurrentConnected()) {
            f2b.o("HrvSettingRepository", "no Connected");
            resultCallback.onResult(new Pair<>(-1, ""));
            return;
        }
        String currentConnectId = ip4Var.getCurrentConnectId();
        if (currentConnectId == null) {
            f2b.o("HrvSettingRepository", "deviceMac is null");
            resultCallback.onResult(new Pair<>(-1, ""));
        } else {
            BuildersKt__Builders_commonKt.launch$default(r5k.j, null, null, new HrvSettingRepository$skipToday$1(currentConnectId, new MessageEvent(5, FitnessProto$FitnessCmdId.HRV_SKIP_TODAY_VALUE, FitnessProtoV2$SkipToday.newBuilder().setSkip(skipValue).setSkipTodayReason(reasonValue).setCurrentMonthSkippedCount(curMonthSkippedCount).build().toByteArray()), resultCallback, null), 3, null);
        }
    }
}
