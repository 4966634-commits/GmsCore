package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.oplus.RegionUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l80.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0003J#\u0010\r\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ#\u0010\u0010\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ#\u0010\u0011\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0011\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/v2b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "f", "(Landroid/content/Context;)V", CmcdData.STREAMING_FORMAT_HLS, "", "tag", "message", "b", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "e", "j", "c", "Ljava/io/File;", "d", "()Ljava/io/File;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoggerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoggerHelper.kt\ncom/heytap/health/base/log/logger/LoggerHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,207:1\n739#2,9:208\n37#3:217\n36#3,3:218\n*S KotlinDebug\n*F\n+ 1 LoggerHelper.kt\ncom/heytap/health/base/log/logger/LoggerHelper\n*L\n127#1:208,9\n128#1:217\n128#1:218,3\n*E\n"})
/* loaded from: classes8.dex */
public final class v2b {

    @NotNull
    public static final v2b a = new v2b();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/v2b$a", "Ll80/i$e;", "", "getGuid", "()Ljava/lang/String;", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements i.e {
        @Override // l80.i.e
        public String a() {
            String strI = xim.i();
            f2b.c("LoggerHelper", "Duid: " + strI);
            Intrinsics.checkNotNull(strI);
            return strI;
        }

        @Override // l80.i.e
        public String b() {
            String strI = xim.i();
            f2b.c("LoggerHelper", "Ouid: " + strI);
            Intrinsics.checkNotNull(strI);
            return strI;
        }

        @Override // l80.i.e
        public String getGuid() {
            return "";
        }
    }

    @JvmStatic
    public static final void b(@Nullable String tag, @Nullable String message) {
        jm8.a(tag, message);
    }

    @JvmStatic
    public static final void c(@Nullable String tag, @Nullable String message) {
        jm8.b(tag, message);
    }

    @JvmStatic
    public static final void e(@Nullable String tag, @Nullable String message) {
        jm8.e(tag, message);
    }

    @JvmStatic
    public static final void f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (jm8.d() != null) {
            return;
        }
        a aVar = new a();
        String strA = nl0.a(context);
        RegionUtils.AccountRegion accountRegionB = nl0.b(context);
        String str = (accountRegionB == RegionUtils.AccountRegion.SG || accountRegionB == RegionUtils.AccountRegion.VN) ? "SG" : accountRegionB == RegionUtils.AccountRegion.IN ? "IN" : "";
        if (TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(strA);
        } else {
            strA = str;
        }
        jm8.f(context, new i.a(context, "health", "314", "VjVWunjiTWgshhJ8MKVRsyHQrp87uI3i", new i.b() { // from class: com.oplus.aiunit.vision.u2b
            @Override // l80.i.b
            public final String a() {
                return v2b.g();
            }
        }, aVar).c(6).e(2).d(14).g(strA).a());
    }

    public static final String g() {
        return "";
    }

    @JvmStatic
    public static final void h() {
    }

    @JvmStatic
    public static final void i(@Nullable String tag, @Nullable String message) {
        jm8.g(tag, message);
    }

    @JvmStatic
    public static final void j(@Nullable String tag, @Nullable String message) {
        jm8.h(tag, message);
    }

    @Nullable
    public final File d() {
        File externalCacheDir = jf8.a().getExternalCacheDir();
        if (externalCacheDir == null) {
            return null;
        }
        return new File(externalCacheDir, "HeyTap/HLog_file");
    }
}
