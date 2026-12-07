package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \b2\u00020\u0001:\u0001\tJ%\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/duc;", "Lcom/oplus/aiunit/vision/fm0;", "", "mainMac", "subMac", "Lcom/oplus/wearable/linkservice/sdk/Node;", "J2", "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/Node;", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeAbility.kt\ncom/heytap/health/devicemanager/deviceability/ability/NodeAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,60:1\n31#2,5:61\n*S KotlinDebug\n*F\n+ 1 NodeAbility.kt\ncom/heytap/health/devicemanager/deviceability/ability/NodeAbility\n*L\n37#1:61,5\n*E\n"})
/* loaded from: classes10.dex */
public interface duc extends fm0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/duc$a;", "", "<init>", "()V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.duc$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    default Node J2(@Nullable String mainMac, @Nullable String subMac) {
        String model;
        if (!(this instanceof DeviceModel)) {
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }
        DeviceModel deviceModel = (DeviceModel) this;
        if (deviceModel.M()) {
            return dvc.a(9, mainMac);
        }
        if (deviceModel.R7()) {
            return dvc.b(5, mainMac, 2, subMac);
        }
        if (deviceModel.Q7()) {
            return dvc.a(4, mainMac);
        }
        if (deviceModel.F7()) {
            return dvc.a(3, mainMac);
        }
        if (deviceModel.O7()) {
            return dvc.a(8, mainMac);
        }
        if (deviceModel.H7()) {
            return dvc.a(6, mainMac);
        }
        if (deviceModel.G7()) {
            return dvc.a(7, mainMac);
        }
        if (!ml0.s() && (model = deviceModel.getModel()) != null && model.length() != 0) {
            iin.d("curr model:" + deviceModel.getModel() + " not support!!!");
        }
        gp4.b("NodeAbility", "getNode is null");
        return null;
    }
}
