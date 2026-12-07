package com.oplus.aiunit.vision;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/nyn;", "Lcom/oplus/aiunit/vision/em0;", "", "J0", "()Z", "showNfcTip", "", "H2", "(Z)Ljava/lang/String;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUnBindAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnBindAbility.kt\ncom/heytap/health/settings/watch/unbind/UnBindAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,44:1\n38#2,5:45\n38#2,5:50\n38#2,5:55\n*S KotlinDebug\n*F\n+ 1 UnBindAbility.kt\ncom/heytap/health/settings/watch/unbind/UnBindAbility\n*L\n28#1:45,5\n36#1:50,5\n40#1:55,5\n*E\n"})
/* loaded from: classes11.dex */
public interface nyn extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String H2(boolean showNfcTip) {
        if (this instanceof uv5) {
            String string = jf8.b().getString(com.heytap.health.device_settings.impl.R$string.settings_unbind_hint_tip_i);
            Intrinsics.checkNotNullExpressionValue(string, "applyInfo(...)");
            return string;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean J0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.F7() || uv5Var.n6() || !uv5Var.c9()) ? false : true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
