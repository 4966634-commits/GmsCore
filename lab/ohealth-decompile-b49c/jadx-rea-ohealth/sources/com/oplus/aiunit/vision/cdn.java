package com.oplus.aiunit.vision;

import com.heytap.wearable.devicemanager.bean.SyncCommonProto;
import java.util.Calendar;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/cdn;", "Lcom/oplus/aiunit/vision/ddn;", "Lcom/oplus/aiunit/vision/em0;", "", "y3", "()Z", "Lcom/heytap/wearable/devicemanager/bean/SyncCommonProto$TimeInfo$Builder;", "builder", "O3", "(Lcom/heytap/wearable/devicemanager/bean/SyncCommonProto$TimeInfo$Builder;)Lcom/heytap/wearable/devicemanager/bean/SyncCommonProto$TimeInfo$Builder;", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeAbility.kt\ncom/heytap/health/watch/commonsync/ability/TimeAbility$DeviceInfo\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,65:1\n38#2,5:66\n38#2,5:71\n*S KotlinDebug\n*F\n+ 1 TimeAbility.kt\ncom/heytap/health/watch/commonsync/ability/TimeAbility$DeviceInfo\n*L\n43#1:66,5\n48#1:71,5\n*E\n"})
/* loaded from: classes2.dex */
public interface cdn extends ddn, em0 {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default SyncCommonProto.TimeInfo.Builder O3(@NotNull SyncCommonProto.TimeInfo.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        if (!((uv5) this).F7()) {
            builder.setTimeZone(TimeZone.getDefault().getID() == null ? "" : TimeZone.getDefault().getID());
            return builder;
        }
        int offset = (Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000) / 60;
        int i = offset / 60;
        String strValueOf = String.valueOf(Math.max(0, offset - (i * 60)));
        String strValueOf2 = String.valueOf(i);
        builder.setTimeZoneMin(strValueOf).setTimeZone(strValueOf2);
        f2b.c("TimeAbility", "requestTimeToWear: TimeZoneMin == " + strValueOf + ";TimeZone == " + strValueOf2);
        return builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean y3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.R7() && uv5Var.b9()) || uv5Var.F7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
