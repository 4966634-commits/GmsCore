package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.devicelog.DeviceFeedBackActivity;
import com.heytap.health.devicelog.feedback.RTOSFeedback;
import com.heytap.health.devicelog.feedback.RTOSNoCloudFeedback;
import com.heytap.health.devicelog.nocloud.DeviceLogsGetActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0010\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/jk7;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/tr9;", "b", "()Lcom/oplus/aiunit/vision/tr9;", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)V", "", "Lkotlin/Lazy;", "c", "()Z", "isNoCloudRegion", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeedbackStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedbackStrategy.kt\ncom/heytap/health/devicelog/feedback/FeedbackStrategy\n+ 2 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt\n+ 3 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt$goTo$1\n*L\n1#1,183:1\n775#2,2:184\n777#2:187\n775#3:186\n*S KotlinDebug\n*F\n+ 1 FeedbackStrategy.kt\ncom/heytap/health/devicelog/feedback/FeedbackStrategy\n*L\n44#1:184,2\n44#1:187\n44#1:186\n*E\n"})
/* loaded from: classes10.dex */
public final class jk7 {

    @NotNull
    public static final jk7 a = new jk7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy isNoCloudRegion = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ik7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(jk7.d());
        }
    });
    public static final int c = 8;

    public static final boolean d() {
        return oi.b.j();
    }

    @NotNull
    public final tr9 b() {
        return c() ? new RTOSNoCloudFeedback() : new RTOSFeedback();
    }

    public final boolean c() {
        return ((Boolean) isNoCloudRegion.getValue()).booleanValue();
    }

    public final void e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!c()) {
            DeviceFeedBackActivity.Companion.b(DeviceFeedBackActivity.INSTANCE, context, false, null, 6, null);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) DeviceLogsGetActivity.class);
        Unit unit = Unit.INSTANCE;
        context.startActivity(intent);
    }
}
