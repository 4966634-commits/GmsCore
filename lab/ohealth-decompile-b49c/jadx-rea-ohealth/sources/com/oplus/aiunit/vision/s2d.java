package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.homev4.cards.health_setting.bean.HealthSettingType;
import com.heytap.health.watchpair.keepalivesettings.KeepAliveSettingUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/s2d;", "Lcom/oplus/aiunit/vision/vz8;", "<init>", "()V", "Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "d", "()Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/String;", "e", "c", "", "f", "()I", "g", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "b", "Ljava/lang/String;", "getTAG", "TAG", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotifyUseSettingBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotifyUseSettingBean.kt\ncom/heytap/health/homev4/cards/health_setting/bean/NotifyUseSettingBean\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,56:1\n216#2,2:57\n*S KotlinDebug\n*F\n+ 1 NotifyUseSettingBean.kt\ncom/heytap/health/homev4/cards/health_setting/bean/NotifyUseSettingBean\n*L\n46#1:57,2\n*E\n"})
/* loaded from: classes10.dex */
public final class s2d extends vz8 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "NotifyUseSettingBean";

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public String c() {
        String string = jf8.a().getString(com.heytap.health.home.impl.R$string.home_setting_common_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public HealthSettingType d() {
        return HealthSettingType.TYPE_NOTIFY_USE;
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public String e() {
        String string = jf8.a().getString(com.heytap.health.home.impl.R$string.home_notify_use_desc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.vz8
    public int f() {
        return com.heytap.health.home.impl.R$drawable.home_icon_setting_receive;
    }

    @Override // com.oplus.aiunit.vision.vz8
    public int g() {
        return 5;
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public String i() {
        return j() ? w0h.j(com.heytap.health.home.impl.R$string.home_notify_use_title_band) : w0h.j(com.heytap.health.home.impl.R$string.home_notify_use_title_device);
    }

    @Override // com.oplus.aiunit.vision.vz8
    public boolean m() {
        for (Map.Entry<Integer, Function0<Boolean>> entry : KeepAliveSettingUtil.a.A().entrySet()) {
            if (entry.getKey().intValue() == 2) {
                boolean zBooleanValue = entry.getValue().invoke().booleanValue();
                f2b.o(this.TAG, "isShowCard = " + zBooleanValue);
                return zBooleanValue;
            }
        }
        f2b.o(this.TAG, "isShowCard end = false");
        return false;
    }
}
