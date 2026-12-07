package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/ygj;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Boolean;", "cachedSupported", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSmartCompositionCapability.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartCompositionCapability.kt\ncom/heytap/health/watchface/business/creation/category/template/SmartCompositionCapability\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
/* loaded from: classes2.dex */
public final class ygj {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static volatile Boolean cachedSupported;

    @NotNull
    public static final ygj a = new ygj();
    public static final int c = 8;

    @JvmStatic
    public static final boolean b(@NotNull Context context) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = cachedSupported;
        if (bool != null) {
            return bool.booleanValue();
        }
        ygj ygjVar = a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        boolean zA = ygjVar.a(applicationContext);
        cachedSupported = Boolean.valueOf(zA);
        return zA;
    }

    public final boolean a(Context context) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (!xim.F()) {
            hnp.a("SmartCompositionCapability", "not oplus brand");
            return false;
        }
        if (xim.o() >= 37) {
            return true;
        }
        hnp.b("SmartCompositionCapability", "colorOS below 16, rom=" + xim.o());
        return false;
    }
}
