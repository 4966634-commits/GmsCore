package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000 \b2\u00020\u00012\u00020\u0002:\u0001\tJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ba3;", "Lcom/oplus/aiunit/vision/em0;", "Lcom/oplus/aiunit/vision/pq5;", "", "v", "()Z", "W3", "D", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClockAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClockAbility.kt\ncom/heytap/wearable/watch/clock/ability/ClockAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,69:1\n31#2,5:70\n31#2,5:75\n38#2,5:80\n38#2,5:85\n38#2,5:90\n*S KotlinDebug\n*F\n+ 1 ClockAbility.kt\ncom/heytap/wearable/watch/clock/ability/ClockAbility\n*L\n33#1:70,5\n44#1:75,5\n55#1:80,5\n62#1:85,5\n66#1:90,5\n*E\n"})
/* loaded from: classes7.dex */
public interface ba3 extends em0, pq5 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/ba3$a;", "", "<init>", "()V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ba3$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean D() {
        if (this instanceof uv5) {
            return r3(4);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean W3() {
        if (this instanceof uv5) {
            return !xim.y() && ((uv5) this).D8(es5.BaseDevice.a.g.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean v() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.T7() || uv5Var.getWatch3() || uv5Var.u8() || uv5Var.o8() || uv5Var.e8() || uv5Var.D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
