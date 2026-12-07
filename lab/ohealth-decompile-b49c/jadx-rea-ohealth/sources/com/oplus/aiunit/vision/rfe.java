package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.homev4.cards.health_setting.bean.HealthSettingType;
import com.heytap.health.watchpair.keepalivesettings.KeepAliveSettingUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/rfe;", "Lcom/oplus/aiunit/vision/vz8;", "<init>", "()V", "Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "d", "()Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/String;", "e", "c", "", "f", "()I", "g", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhonePerSettingBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhonePerSettingBean.kt\ncom/heytap/health/homev4/cards/health_setting/bean/PhonePerSettingBean\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,55:1\n216#2,2:56\n*S KotlinDebug\n*F\n+ 1 PhonePerSettingBean.kt\ncom/heytap/health/homev4/cards/health_setting/bean/PhonePerSettingBean\n*L\n47#1:56,2\n*E\n"})
/* loaded from: classes10.dex */
public final class rfe extends vz8 {
    public static final boolean o(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.S5();
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public String c() {
        String string = jf8.a().getString(com.heytap.health.base.R$string.lib_base_dialog_notify_go_open);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public HealthSettingType d() {
        return HealthSettingType.TYPE_PHONE_CALL;
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public String e() {
        Integer num = gjd.a(lo4.managerApi.h()).K5()[1];
        Intrinsics.checkNotNull(num);
        return w0h.j(num.intValue());
    }

    @Override // com.oplus.aiunit.vision.vz8
    public int f() {
        if (((Boolean) ur5.b(lo4.managerApi.h()).a(new Function1() { // from class: com.oplus.aiunit.vision.qfe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(rfe.o((uv5) obj));
            }
        })).booleanValue()) {
            return -1;
        }
        return com.heytap.health.home.impl.R$drawable.home_icon_setting_call;
    }

    @Override // com.oplus.aiunit.vision.vz8
    public int g() {
        return 6;
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public String i() {
        Integer num = gjd.a(lo4.managerApi.h()).K5()[0];
        Intrinsics.checkNotNull(num);
        return w0h.j(num.intValue());
    }

    @Override // com.oplus.aiunit.vision.vz8
    public boolean m() {
        boolean zBooleanValue = false;
        for (Map.Entry<Integer, Function0<Boolean>> entry : KeepAliveSettingUtil.a.A().entrySet()) {
            if (entry.getKey().intValue() == 8) {
                zBooleanValue = entry.getValue().invoke().booleanValue();
            }
        }
        return zBooleanValue;
    }
}
