package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "device", "", "c", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Ljava/lang/String;", "recommend_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommendSourceDeviceName.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendSourceDeviceName.kt\ncom/heytap/sports/recommend/util/RecommendSourceDeviceNameKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,19:1\n1#2:20\n*E\n"})
/* loaded from: classes7.dex */
public final class ytf {
    @Nullable
    public static final String c(@NotNull UserDeviceInfo device) {
        Intrinsics.checkNotNullParameter(device, "device");
        String name = device.getName();
        String deviceMarketName = device.getDeviceMarketName();
        if ((deviceMarketName == null || deviceMarketName.length() == 0) && Intrinsics.areEqual(name, "飞鸟")) {
            kk3 kk3VarE = ur5.e(device.getModel());
            if (((Boolean) kk3VarE.a(new Function1() { // from class: com.oplus.aiunit.vision.wtf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ytf.d((DeviceModel) obj));
                }
            })).booleanValue()) {
                String string = StringsKt.trim((CharSequence) kk3VarE.a(new Function1() { // from class: com.oplus.aiunit.vision.xtf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ytf.e((DeviceModel) obj);
                    }
                })).toString();
                return string.length() == 0 ? name : string;
            }
        }
        return name;
    }

    public static final boolean d(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.i8();
    }

    public static final String e(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.i7("");
    }
}
