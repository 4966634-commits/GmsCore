package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/yro;", "Lcom/oplus/aiunit/vision/em0;", "", "P5", "()Ljava/lang/String;", "commonlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletLibAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletLibAbility.kt\ncom/heytap/health/wallet/ability/WalletLibAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,48:1\n38#2,5:49\n*S KotlinDebug\n*F\n+ 1 WalletLibAbility.kt\ncom/heytap/health/wallet/ability/WalletLibAbility\n*L\n28#1:49,5\n*E\n"})
/* loaded from: classes10.dex */
public interface yro extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String P5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.G7() ? "band" : uv5Var.J7() ? "rswatch" : uv5Var.getWatchStar() ? "watchStar" : uv5Var.getWatch4() ? "watch4" : (uv5Var.R7() || uv5Var.T7() || uv5Var.getWatch3()) ? "watch" : (uv5Var.C8(es5.BaseDevice.a.c.c) || (uv5Var.e8() && uv5Var.f9(230))) ? uv5Var.M7() ? "watchBlackRound" : "watchBlackSquare" : "watchStarRiver";
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
