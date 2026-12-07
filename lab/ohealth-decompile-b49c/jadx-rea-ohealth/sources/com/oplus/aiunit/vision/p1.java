package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.core.data.ServiceType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u000eJ\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0014H\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u000fH\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u000fH\u0007¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u000fH\u0007¢\u0006\u0004\b'\u0010%J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u000fH\u0007¢\u0006\u0004\b(\u0010%J\u0017\u0010)\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b)\u0010*R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010.¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/p1;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Pair;", "", "Lcom/oplus/aiunit/core/data/ServiceType;", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;)Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Lcom/oplus/aiunit/core/data/ServiceType;", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/content/Context;)Z", "", "minVersionCode", "j", "(Landroid/content/Context;I)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "detectName", TtmlNode.TAG_P, "(Landroid/content/Context;Ljava/lang/String;)Z", "Landroid/os/Bundle;", "extras", CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Z", "e", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)I", "b", "()I", "compatPkg", "d", "(Landroid/content/Context;Ljava/lang/String;)I", "protocol", "f", "(I)Z", "g", "n", "o", "c", "(Landroid/content/Context;)Landroid/os/Bundle;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "observerMap", "Lcom/oplus/aiunit/core/data/ServiceType;", "serviceType", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIProtocol.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIProtocol.kt\ncom/oplus/aiunit/core/protocol/AIProtocol\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1#2:417\n*E\n"})
/* loaded from: classes7.dex */
public final class p1 {

    @NotNull
    public static final p1 a = new p1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Object> observerMap = new ConcurrentHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static volatile ServiceType serviceType;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    @JvmStatic
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ServiceType a(@NotNull Context context) {
        ServiceType serviceType2;
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType serviceType3 = serviceType;
        if (serviceType3 != null) {
            return serviceType3;
        }
        Pair<Boolean, ServiceType> pairH = h(context);
        if (pairH.getFirst().booleanValue()) {
            return pairH.getSecond();
        }
        boolean zK = k(context, 0, 2, null);
        boolean zI = i(context);
        o1.a("AIProtocol", "acquireServiceType: isAIUnitSupport = " + zK + ", isOcrSupport = " + zI);
        if (zK) {
            if (!cg0.c() && zI) {
                int iG = s1.g(context, "com.oplus.aiunit");
                int iG2 = s1.g(context, "com.coloros.ocrservice");
                o1.a("AIProtocol", "acquireServiceType [ai = " + iG + ", ocr = " + iG2 + AbstractJsonLexerKt.END_LIST);
                if (iG < iG2) {
                    serviceType2 = ServiceType.OCRSERVICE;
                }
            }
            serviceType2 = ServiceType.AIUNIT;
        } else if (!zI) {
            serviceType2 = ServiceType.NONE;
        }
        serviceType = serviceType2;
        ServiceType serviceType4 = serviceType;
        return serviceType4 == null ? ServiceType.NONE : serviceType4;
    }

    @JvmStatic
    public static final int b() {
        return 207;
    }

    @JvmStatic
    @NotNull
    public static final Bundle c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = new Bundle();
        bundle.putInt("package::sdk_version", b());
        bundle.putInt("ai::key::client_protocol", b());
        bundle.putInt("package::unit_api_level", 207);
        bundle.putString("package::sdk_version_name", "2.0.7-betad58795f");
        bundle.putString("package::auth_style", pu0.b(context));
        bundle.putString("package::package_name", context.getPackageName());
        bundle.putInt("package::client_pid", Process.myPid());
        bundle.putInt("package::client_uid", Process.myUid());
        bundle.putBoolean("ai::key::download_enable", s1.b(context));
        bundle.putString("ai::key::download_group", s1.c(context));
        bundle.putLong("package::package_version", s1.f(context));
        bundle.putInt("package::core_sdk_version", s1.a(context));
        return bundle;
    }

    @JvmStatic
    public static final int d(@NotNull Context context, @NotNull String compatPkg) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(compatPkg, "compatPkg");
        try {
            intOrNull = StringsKt.toIntOrNull(s1.e(context, compatPkg, "protocol_version_codes"));
        } catch (Exception unused) {
        }
        int iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
        o1.f("AIProtocol", "getServiceVersion = " + iIntValue + " for " + compatPkg);
        return iIntValue;
    }

    @JvmStatic
    public static final int e(@NotNull Context context, @NotNull String detectName, @Nullable Bundle extras) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        return q1.e(context, detectName, extras);
    }

    @JvmStatic
    public static final boolean f(int protocol) {
        return protocol >= 130;
    }

    @JvmStatic
    public static final boolean g(int protocol) {
        return protocol >= 131;
    }

    @JvmStatic
    @NotNull
    public static final Pair<Boolean, ServiceType> h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String packageName = context.getPackageName();
        return Intrinsics.areEqual(packageName, "com.oplus.aiunit") ? new Pair<>(Boolean.TRUE, ServiceType.AIUNIT) : Intrinsics.areEqual(packageName, "com.coloros.ocrservice") ? new Pair<>(Boolean.TRUE, ServiceType.OCRSERVICE) : new Pair<>(Boolean.FALSE, ServiceType.NONE);
    }

    @JvmStatic
    public static final boolean i(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (cg0.a()) {
            return s1.i(context, "com.coloros.ocrservice");
        }
        o1.c("AIProtocol", "sdk version is below P!");
        return false;
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean j(@NotNull Context context, int minVersionCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (cg0.a()) {
            return s1.g(context, "com.oplus.aiunit") >= minVersionCode;
        }
        o1.c("AIProtocol", "sdk version is below P!");
        return false;
    }

    public static /* synthetic */ boolean k(Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 400001;
        }
        return j(context, i);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean l(@NotNull Context context, @NotNull String detectName, @Nullable Bundle extras) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        return q1.f(context, detectName, extras);
    }

    @JvmStatic
    public static final boolean m(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return j(context, 400001) || i(context);
    }

    @JvmStatic
    public static final boolean n(int protocol) {
        return protocol >= 140;
    }

    @JvmStatic
    public static final boolean o(int protocol) {
        return protocol >= 143;
    }

    @Deprecated(message = "no use", replaceWith = @ReplaceWith(expression = "isDetectSupported", imports = {}))
    @JvmStatic
    public static final boolean p(@NotNull Context context, @NotNull String detectName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        ServiceType serviceTypeA = a(context);
        if (serviceTypeA != ServiceType.NONE) {
            return b3f.INSTANCE.c(context, detectName, serviceTypeA);
        }
        return false;
    }
}
