package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0007J\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0007¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/pq7;", "Lcom/oplus/aiunit/vision/em0;", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "", "Y1", "()I", "D4", "", "s6", "()Z", "Z", "U", "g6", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFindWatchAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindWatchAbility.kt\ncom/heytap/health/settings/watch/findwatch/FindWatchAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,61:1\n38#2,5:62\n38#2,5:67\n38#2,5:72\n38#2,5:77\n38#2,5:82\n38#2,5:87\n38#2,5:92\n*S KotlinDebug\n*F\n+ 1 FindWatchAbility.kt\ncom/heytap/health/settings/watch/findwatch/FindWatchAbility\n*L\n24#1:62,5\n29#1:67,5\n37#1:72,5\n46#1:77,5\n50#1:82,5\n54#1:87,5\n58#1:92,5\n*E\n"})
/* loaded from: classes11.dex */
public interface pq7 extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default int D4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.G7() ? com.heytap.health.settings.R$drawable.settings_device_bell_band2 : (uv5Var.getWatchStar() || uv5Var.o8() || uv5Var.e8() || uv5Var.s8()) ? com.heytap.health.settings.R$drawable.settings_device_bell_round : com.heytap.health.settings.R$drawable.settings_device_bell;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int U() {
        if (this instanceof uv5) {
            return s6() ? com.heytap.health.settings.R$string.settings_find_watch_not_bell_tip_3 : com.heytap.health.settings.R$string.settings_find_watch_not_vibrate_tip_3;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int Y1() {
        if (this instanceof uv5) {
            return ((uv5) this).G7() ? com.heytap.health.settings.R$drawable.settings_device_disconneted_band2 : com.heytap.health.settings.R$drawable.settings_device_disconneted;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int Z() {
        if (this instanceof uv5) {
            return s6() ? com.heytap.health.settings.R$string.settings_find_watch_bell_tip_3 : com.heytap.health.settings.R$string.settings_find_watch_vibrate_tip_3;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default DevicePageType a() {
        if (this instanceof uv5) {
            return ((uv5) this).s7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int g6() {
        if (this instanceof uv5) {
            return s6() ? com.heytap.health.settings.R$string.settings_watch_disconnect_tip_2 : com.heytap.health.settings.R$string.settings_watch_disconnect_tip_2_band_2;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean s6() {
        if (this instanceof uv5) {
            return ((uv5) this).P7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
