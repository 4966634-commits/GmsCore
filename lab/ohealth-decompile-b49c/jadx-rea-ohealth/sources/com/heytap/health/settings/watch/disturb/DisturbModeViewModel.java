package com.heytap.health.settings.watch.disturb;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.SavedStateHandle;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.protocol.fitness.FitnessProto$DisturbMode;
import com.heytap.health.settings.watch.PrefDeviceViewModel;
import com.oplus.aiunit.vision.DeviceSettingUIState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u000b*\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0018\u001a\u00020\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/settings/watch/disturb/DisturbModeViewModel;", "Lcom/heytap/health/settings/watch/PrefDeviceViewModel;", "Lcom/heytap/health/protocol/fitness/FitnessProto$DisturbMode;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "I", "()I", "x", "", "byteArray", UserInfo.SEX_OTHER, "([B)Lcom/heytap/health/protocol/fitness/FitnessProto$DisturbMode;", "P", "(Lcom/heytap/health/protocol/fitness/FitnessProto$DisturbMode;)[B", "", UserInfo.SEX_FEMALE, "()V", "Lkotlin/Function1;", "Lcom/heytap/health/protocol/fitness/FitnessProto$DisturbMode$Builder;", "Lkotlin/ExtensionFunctionType;", "change", "N", "(Lkotlin/jvm/functions/Function1;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisturbModeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisturbModeActivity.kt\ncom/heytap/health/settings/watch/disturb/DisturbModeViewModel\n+ 2 BaseSettingActivity.kt\ncom/heytap/health/settings/watch/BaseSettingActivityKt\n*L\n1#1,166:1\n161#2:167\n*S KotlinDebug\n*F\n+ 1 DisturbModeActivity.kt\ncom/heytap/health/settings/watch/disturb/DisturbModeViewModel\n*L\n35#1:167\n*E\n"})
/* loaded from: classes11.dex */
public final class DisturbModeViewModel extends PrefDeviceViewModel<FitnessProto$DisturbMode> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisturbModeViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    @Override // com.heytap.health.settings.watch.PrefDeviceViewModel
    public void F() {
        G(FitnessProto$DisturbMode.newBuilder().setType(1).build());
    }

    @Override // com.heytap.health.settings.watch.PrefDeviceViewModel
    public int I() {
        return 5;
    }

    public final void N(@NotNull Function1<? super FitnessProto$DisturbMode.Builder, Unit> change) {
        Intrinsics.checkNotNullParameter(change, "change");
        DeviceSettingUIState<FitnessProto$DisturbMode> value = y().getValue();
        Intrinsics.checkNotNull(value);
        FitnessProto$DisturbMode fitnessProto$DisturbModeD = value.d();
        Intrinsics.checkNotNull(fitnessProto$DisturbModeD);
        FitnessProto$DisturbMode.Builder builder = fitnessProto$DisturbModeD.toBuilder();
        FitnessProto$DisturbMode.Builder builder2 = builder;
        builder2.setType(2);
        Intrinsics.checkNotNull(builder2);
        change.invoke(builder2);
        FitnessProto$DisturbMode fitnessProto$DisturbModeBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(fitnessProto$DisturbModeBuild, "build(...)");
        G(fitnessProto$DisturbModeBuild);
    }

    @Override // com.heytap.health.settings.watch.PrefDeviceViewModel
    @NotNull
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public FitnessProto$DisturbMode E(@NotNull byte[] byteArray) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        FitnessProto$DisturbMode from = FitnessProto$DisturbMode.parseFrom(byteArray);
        Intrinsics.checkNotNull(from);
        return from;
    }

    @Override // com.heytap.health.settings.watch.PrefDeviceViewModel
    @NotNull
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public byte[] K(@NotNull FitnessProto$DisturbMode fitnessProto$DisturbMode) {
        Intrinsics.checkNotNullParameter(fitnessProto$DisturbMode, "<this>");
        byte[] byteArray = fitnessProto$DisturbMode.toByteArray();
        Intrinsics.checkNotNull(byteArray);
        return byteArray;
    }

    @Override // com.heytap.health.settings.watch.PrefDeviceViewModel
    public int x() {
        return 211;
    }
}
