package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.page.WatchFaceStoreDetailActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/qkp;", "Lcom/oplus/aiunit/vision/fm0;", "Lcom/heytap/health/watch/watchface/proto/Proto$ScreenType;", "screenType", "", "b4", "(Lcom/heytap/health/watch/watchface/proto/Proto$ScreenType;)I", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "jumpUrl", "", "masterId", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;", "item", "", "K2", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;JLcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;)V", "", "q5", "()Z", "V1", "", "T5", "()F", "r0", IDeviceEvent.FLAG_MAC, "k0", "(Ljava/lang/String;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWfAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WfAbility.kt\ncom/heytap/health/watch/ability/WfAbility$Model\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,473:1\n31#2,5:474\n31#2,5:479\n31#2,5:484\n31#2,5:489\n31#2,5:494\n31#2,5:499\n31#2,5:504\n31#2,5:509\n*S KotlinDebug\n*F\n+ 1 WfAbility.kt\ncom/heytap/health/watch/ability/WfAbility$Model\n*L\n394#1:474,5\n413#1:479,5\n438#1:484,5\n442#1:489,5\n449#1:494,5\n453#1:499,5\n462#1:504,5\n466#1:509,5\n*E\n"})
/* loaded from: classes2.dex */
public interface qkp extends fm0 {
    /* JADX WARN: Multi-variable type inference failed */
    default void K2(@NotNull Context context, @NotNull Proto.DeviceInfo deviceInfo, @NotNull String jumpUrl, long masterId, @Nullable WatchFaceHomeCard.Item item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        if (this instanceof DeviceModel) {
            Intent intent = new Intent(context, (Class<?>) WatchFaceStoreDetailActivity.class);
            intent.putExtra("store_url", jumpUrl);
            intent.putExtra("bundle_device_info", deviceInfo.toByteArray());
            context.startActivity(intent);
            return;
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default float T5() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return (deviceModel.getWatchStar() || deviceModel.n8() || deviceModel.e8() || deviceModel.p8() || deviceModel.s8()) ? 0.85f : 1.0f;
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean V1() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.S5() || deviceModel.e8() || deviceModel.D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int b4(@NotNull Proto.ScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.R7() ? com.heytap.health.watch.watchface.R$drawable.watch_face_default_id_ow1 : deviceModel.j8() ? com.heytap.health.watch.watchface.R$drawable.watch_face_default_id_watch_free : deviceModel.I7() ? com.heytap.health.watch.watchface.R$drawable.watch_face_default_id_band_v2 : (deviceModel.u8() || deviceModel.o8() || deviceModel.p8()) ? com.heytap.health.watch.watchface.R$drawable.watch_face_default_id_wo2 : (deviceModel.e8() || deviceModel.s8()) ? com.heytap.health.watch.watchface.R$drawable.watch_face_default_id_s : deviceModel.i8() ? com.heytap.health.watch.watchface.R$drawable.watch_face_fit_default_id : screenType == Proto.ScreenType.SCREEN_TYPE_OVAL ? com.heytap.health.watch.watchface.R$drawable.watch_face_default_id_rs : com.heytap.health.watch.watchface.R$drawable.watch_face_default_id_ow1;
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean k0(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        if (this instanceof DeviceModel) {
            return ((DeviceModel) this).i8() && u3p.a(mac, 120);
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean q5() {
        if (this instanceof DeviceModel) {
            return !((DeviceModel) this).S5();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean r0() {
        if (this instanceof DeviceModel) {
            return ((DeviceModel) this).s8();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }
}
