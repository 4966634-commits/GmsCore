package com.heytap.health.watchpair.setup;

import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.watchpair.setup.OobeStepTracker;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.ur5;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\r"}, d2 = {"Lcom/heytap/health/watchpair/setup/OobeStepTracker;", "", "<init>", "()V", "", "deviceModel", "", "b", "(Ljava/lang/String;)V", "Lcom/heytap/health/watchpair/setup/OobeStepTracker$FlowType;", "Lcom/heytap/health/watchpair/setup/OobeStepTracker$FlowType;", "flowType", "FlowType", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class OobeStepTracker {

    @NotNull
    public static final OobeStepTracker a = new OobeStepTracker();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static FlowType flowType = FlowType.NORMAL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watchpair/setup/OobeStepTracker$FlowType;", "", "totalSteps", "", "<init>", "(Ljava/lang/String;II)V", "getTotalSteps", "()I", "NORMAL", "WEAROS4", "IWATCH", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FlowType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FlowType[] $VALUES;
        private final int totalSteps;
        public static final FlowType NORMAL = new FlowType("NORMAL", 0, 7);
        public static final FlowType WEAROS4 = new FlowType("WEAROS4", 1, 18);
        public static final FlowType IWATCH = new FlowType("IWATCH", 2, 2);

        private static final /* synthetic */ FlowType[] $values() {
            return new FlowType[]{NORMAL, WEAROS4, IWATCH};
        }

        static {
            FlowType[] flowTypeArr$values = $values();
            $VALUES = flowTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(flowTypeArr$values);
        }

        private FlowType(String str, int i, int i2) {
            this.totalSteps = i2;
        }

        @NotNull
        public static EnumEntries<FlowType> getEntries() {
            return $ENTRIES;
        }

        public static FlowType valueOf(String str) {
            return (FlowType) Enum.valueOf(FlowType.class, str);
        }

        public static FlowType[] values() {
            return (FlowType[]) $VALUES.clone();
        }

        public final int getTotalSteps() {
            return this.totalSteps;
        }
    }

    @JvmStatic
    public static final void b(@Nullable String deviceModel) {
        flowType = (deviceModel == null || deviceModel.length() == 0) ? FlowType.NORMAL : ((Boolean) ur5.e(deviceModel).a(new Function1() { // from class: com.oplus.aiunit.vision.ald
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OobeStepTracker.c((DeviceModel) obj));
            }
        })).booleanValue() ? FlowType.IWATCH : DeviceUtilsKt.i(gjd.c(deviceModel)).S5() ? FlowType.WEAROS4 : FlowType.NORMAL;
    }

    public static final boolean c(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.M();
    }
}
