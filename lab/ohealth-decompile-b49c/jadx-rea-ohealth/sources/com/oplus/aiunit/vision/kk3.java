package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/kk3;", "", "Lcom/heytap/health/devicemanager/deviceability/DeviceModel;", "deviceModel", "<init>", "(Lcom/heytap/health/devicemanager/deviceability/DeviceModel;)V", "R", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/heytap/health/devicemanager/deviceability/DeviceModel;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class kk3 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DeviceModel deviceModel;

    public kk3(@NotNull DeviceModel deviceModel) {
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        this.deviceModel = deviceModel;
    }

    public final <R> R a(@NotNull Function1<? super DeviceModel, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return block.invoke(this.deviceModel);
    }
}
