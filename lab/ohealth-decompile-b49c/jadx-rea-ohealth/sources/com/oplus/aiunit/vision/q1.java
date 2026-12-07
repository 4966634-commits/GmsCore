package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.aiunit.vision.b3f;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/q1;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "detectName", "Landroid/os/Bundle;", "extras", "", "f", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Z", "Lcom/oplus/aiunit/core/data/a;", "c", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Lcom/oplus/aiunit/core/data/a;", "", "e", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)I", "g", "(Landroid/content/Context;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/os/Bundle;)Landroid/os/Bundle;", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAISettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AISettings.kt\ncom/oplus/aiunit/toolkits/AISettings\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1100:1\n1#2:1101\n1855#3,2:1102\n1855#3,2:1104\n1855#3,2:1106\n*S KotlinDebug\n*F\n+ 1 AISettings.kt\ncom/oplus/aiunit/toolkits/AISettings\n*L\n420#1:1102,2\n425#1:1104,2\n433#1:1106,2\n*E\n"})
/* loaded from: classes4.dex */
public final class q1 {

    @NotNull
    public static final q1 a = new q1();

    public static /* synthetic */ Bundle b(q1 q1Var, Context context, Bundle bundle, int i, Object obj) {
        if ((i & 2) != 0) {
            bundle = null;
        }
        return q1Var.a(context, bundle);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final com.oplus.aiunit.core.data.a c(@NotNull Context context, @NotNull String detectName, @Nullable Bundle extras) {
        com.oplus.aiunit.core.data.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        ServiceType serviceTypeA = p1.a(context);
        if (serviceTypeA == ServiceType.NONE) {
            aVar = new com.oplus.aiunit.core.data.a(detectName, false);
        } else if (p1.f(p1.d(context, serviceTypeA.getPkgName()))) {
            Bundle bundleA = a.a(context, extras);
            bundleA.putString("package::unit_name", detectName);
            bundleA.putString("ai::key::method_call", "ai::value::get_detect_data");
            Bundle bundleB = b3f.Companion.b(b3f.INSTANCE, context, serviceTypeA, null, bundleA, null, 16, null);
            if (bundleB == null) {
                bundleB = new Bundle();
            }
            aVar = new com.oplus.aiunit.core.data.a(detectName, bundleB);
        } else {
            aVar = p1.p(context, detectName) ? new com.oplus.aiunit.core.data.a(detectName, true) : new com.oplus.aiunit.core.data.a(detectName, false);
        }
        o1.f("AISettings", "getDetectData: " + aVar);
        return aVar;
    }

    public static /* synthetic */ com.oplus.aiunit.core.data.a d(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return c(context, str, bundle);
    }

    @JvmStatic
    public static final int e(@NotNull Context context, @NotNull String detectName, @Nullable Bundle extras) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        return c(context, detectName, extras).getState();
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean f(@NotNull Context context, @NotNull String detectName, @Nullable Bundle extras) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        return c(context, detectName, extras).getIsSupport();
    }

    @JvmStatic
    public static final boolean g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType serviceTypeA = p1.a(context);
        if (serviceTypeA == ServiceType.AIUNIT) {
            Bundle bundleB = b(a, context, null, 2, null);
            bundleB.putString("ai::key::method_call", "ai::value::check_privacy");
            Bundle bundleB2 = b3f.Companion.b(b3f.INSTANCE, context, serviceTypeA, null, bundleB, null, 16, null);
            if (bundleB2 != null) {
                return bundleB2.getBoolean("ai::key::privacy_status", true);
            }
        } else if (serviceTypeA != ServiceType.OCRSERVICE) {
            return false;
        }
        return true;
    }

    public final Bundle a(Context context, Bundle extras) {
        Bundle bundleC = p1.c(context);
        if (extras != null) {
            bundleC.putAll(extras);
        }
        return bundleC;
    }
}
