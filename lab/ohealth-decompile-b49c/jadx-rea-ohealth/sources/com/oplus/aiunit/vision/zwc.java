package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0011\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/zwc;", "", "<init>", "()V", "Landroid/content/Context;", "b", "Lkotlin/Lazy;", "g", "()Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/g43;", "c", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/g43;", "sleepBusiness", "d", "f", "chargeEvent", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class zwc {

    @NotNull
    public static final zwc a = new zwc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy context = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wwc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return zwc.e();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy sleepBusiness = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xwc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return zwc.i();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy chargeEvent = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ywc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return zwc.d();
        }
    });

    public static final ChannelConfig d() {
        String string = a.g().getString(com.heytap.health.base.R$string.lib_base_channel_charge_event);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new ChannelConfig("charge_event", string, new Integer[]{200001, 200002, 200003});
    }

    public static final Context e() {
        return jf8.a();
    }

    public static final ChannelConfig i() {
        String string = a.g().getString(com.heytap.health.base.R$string.lib_base_sleep_business_notification);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new ChannelConfig("sleep_business_notification", string, new Integer[]{400001});
    }

    @NotNull
    public final ChannelConfig f() {
        return (ChannelConfig) chargeEvent.getValue();
    }

    @NotNull
    public final Context g() {
        Object value = context.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    @NotNull
    public final ChannelConfig h() {
        return (ChannelConfig) sleepBusiness.getValue();
    }
}
