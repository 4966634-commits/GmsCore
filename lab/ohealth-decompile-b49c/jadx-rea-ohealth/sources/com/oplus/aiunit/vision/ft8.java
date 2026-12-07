package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.homev4.cards.health_setting.bean.HealthSettingType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/ft8;", "Lcom/oplus/aiunit/vision/vz8;", "<init>", "()V", "Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "d", "()Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/String;", "e", "c", "", "f", "()I", "g", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ft8 extends vz8 {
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
        return HealthSettingType.TYPE_CLOUD;
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public String e() {
        String string = jf8.a().getString(com.heytap.health.home.impl.R$string.home_health_cloud_desc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.vz8
    public int f() {
        return com.heytap.health.home.impl.R$drawable.home_icon_setting_cloud;
    }

    @Override // com.oplus.aiunit.vision.vz8
    public int g() {
        return b() ? 2 : 3;
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public String i() {
        String string = jf8.a().getString(com.heytap.health.home.impl.R$string.home_health_cloud_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.vz8
    public boolean m() {
        if (bm.a().isLogin() && !nl0.f()) {
            return !Intrinsics.areEqual(e09.INSTANCE.a().m(), "1");
        }
        return false;
    }
}
