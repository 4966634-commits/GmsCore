package com.heytap.health.rpc.host;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.rpc.b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.xim;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/heytap/health/rpc/host/c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public interface c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/rpc/host/c$a;", "", "<init>", "()V", "", "appId", "Landroid/content/Intent;", "b", "(I)Landroid/content/Intent;", "", "", "arrays", "d", "([Ljava/lang/String;)I", "Landroid/content/Context;", "context", "packageName", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;)Z", "c", "()Landroid/content/Intent;", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRpcConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RpcConstants.kt\ncom/heytap/health/rpc/host/RpcConstants$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
    /* renamed from: com.heytap.health.rpc.host.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final boolean a(@NotNull Context context, @NotNull String packageName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            f2b.o("RpcLog", "checkRpcAppSHA1 packageName " + packageName);
            switch (packageName.hashCode()) {
                case -1531668541:
                    if (packageName.equals("com.oneplus.twspods")) {
                        return com.heytap.health.rpc.b.INSTANCE.b(context, packageName, "23:52:7E:F3:0C:2E:B1:07:DC:50:D2:80:07:94:B5:D5:8E:60:67:FC");
                    }
                    break;
                case 694226114:
                    if (packageName.equals("com.coloros.oppopods")) {
                        return com.heytap.health.rpc.b.INSTANCE.b(context, packageName, "16:EC:BD:5B:FA:0C:96:01:D5:D4:69:DC:2A:E4:99:39:C5:40:6C:FC");
                    }
                    break;
                case 991426105:
                    if (packageName.equals("com.example.rcpclient")) {
                        if (ml0.p()) {
                            return false;
                        }
                        f2b.o("RpcLog", "Calling app for test.");
                        return true;
                    }
                    break;
                case 1386168760:
                    if (packageName.equals("com.heytap.accessory")) {
                        b.Companion companion = com.heytap.health.rpc.b.INSTANCE;
                        return companion.b(context, packageName, "57:15:2B:DF:BA:78:F4:35:FA:88:45:85:FD:F2:85:96:84:BA:03:16") || companion.b(context, packageName, "F2:DF:69:3B:EB:D9:05:1E:0A:EA:6F:2C:43:0D:E4:EE:09:86:76:46");
                    }
                    break;
                case 1856615545:
                    if (packageName.equals("com.oplus.linker")) {
                        return com.heytap.health.rpc.b.INSTANCE.b(context, packageName, "F2:DF:69:3B:EB:D9:05:1E:0A:EA:6F:2C:43:0D:E4:EE:09:86:76:46");
                    }
                    break;
                case 1881494850:
                    if (packageName.equals("com.oplus.melody")) {
                        return com.heytap.health.rpc.b.INSTANCE.b(context, packageName, "F2:C2:2D:4C:31:23:73:EB:29:0E:C4:42:C5:3E:99:BA:3A:F5:A8:49");
                    }
                    break;
            }
            f2b.v("RpcLog", "Calling app error for " + packageName);
            return false;
        }

        @Nullable
        public final Intent b(int appId) {
            if (appId == 1) {
                return c();
            }
            if (appId == 2) {
                Intent intent = new Intent("com.heytap.accessory.rpc.action.RPC_SERVICE");
                intent.setPackage("com.heytap.accessory");
                return intent;
            }
            if (appId == 3) {
                Intent intent2 = new Intent("com.heytap.accessory.rpc.action.RPC_SERVICE");
                intent2.setPackage("com.oplus.linker");
                return intent2;
            }
            if (ml0.p() || appId != 9527) {
                return null;
            }
            Intent intent3 = new Intent("com.example.rcpclient.action.RPC_SERVICE");
            intent3.setPackage("com.example.rcpclient");
            return intent3;
        }

        public final Intent c() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            Intent intent = new Intent("com.oplus.melody.rpc.action.RPC_SERVICE");
            if (i1f.c()) {
                if (xim.D()) {
                    if (Build.VERSION.SDK_INT <= 30) {
                        intent.setPackage("com.oneplus.twspods");
                        return intent;
                    }
                    intent.setPackage("com.oplus.melody");
                    return intent;
                }
                if (xim.o() >= 23) {
                    intent.setPackage("com.oplus.melody");
                    return intent;
                }
                intent.setPackage("com.coloros.oppopods");
                return intent;
            }
            int iO = xim.o();
            if (iO >= 23) {
                Intrinsics.checkNotNull(intent.setPackage("com.oplus.melody"));
                return intent;
            }
            if (iO > 0) {
                Intrinsics.checkNotNull(intent.setPackage("com.coloros.oppopods"));
                return intent;
            }
            if (Build.VERSION.SDK_INT < 30 || !xim.x()) {
                f2b.g("RpcLog", "Unknown headset package name");
                return intent;
            }
            Intrinsics.checkNotNull(intent.setPackage("com.oneplus.twspods"));
            return intent;
        }

        public final int d(@NotNull String[] arrays) {
            Intrinsics.checkNotNullParameter(arrays, "arrays");
            if (ArraysKt.contains(arrays, "com.oplus.melody") || ArraysKt.contains(arrays, "com.coloros.oppopods") || ArraysKt.contains(arrays, "com.oneplus.twspods")) {
                return 1;
            }
            if (ArraysKt.contains(arrays, "com.heytap.accessory")) {
                return 2;
            }
            if (ArraysKt.contains(arrays, "com.oplus.linker")) {
                return 3;
            }
            return (ml0.p() || !ArraysKt.contains(arrays, "com.example.rcpclient")) ? 0 : 9527;
        }
    }
}
