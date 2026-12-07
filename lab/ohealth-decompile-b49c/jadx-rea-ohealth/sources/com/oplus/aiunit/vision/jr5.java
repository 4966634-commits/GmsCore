package com.oplus.aiunit.vision;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/jr5;", "Lcom/oplus/aiunit/vision/em0;", "", "kotlin.jvm.PlatformType", "o3", "()Ljava/lang/String;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceCategoryAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceCategoryAbility.kt\ncom/heytap/device/ability/DeviceCategoryAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,103:1\n38#2,5:104\n*S KotlinDebug\n*F\n+ 1 DeviceCategoryAbility.kt\ncom/heytap/device/ability/DeviceCategoryAbility\n*L\n27#1:104,5\n*E\n"})
/* loaded from: classes8.dex */
public interface jr5 extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default String o3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.i8() ? o56.g : uv5Var.s8() ? o56.h : uv5Var.M() ? o56.i : uv5Var.r8() ? o56.e : uv5Var.q8() ? o56.f : uv5Var.f8() ? o56.d : uv5Var.g8() ? o56.c : uv5Var.k8() ? o56.b : uv5Var.a8() ? o56.a : uv5Var.o8() ? "WATCH_STAR_RIVER" : uv5Var.c8() ? "WATCH_BAGEL" : uv5Var.u8() ? "WATCHWUYI" : uv5Var.getWatchSE() ? "WATCH3SE" : uv5Var.getWatch3() ? "WATCH3" : uv5Var.I7() ? "BANDHSB" : uv5Var.F7() ? "Band" : uv5Var.j8() ? "BAND2" : uv5Var.T7() ? "WATCH2" : uv5Var.J7() ? "WATCH_GT" : "Watch";
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
