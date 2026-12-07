package com.heytap.common.manager;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.wo9;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u001b\u0010\u0013\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\nR\u001b\u0010\u0018\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b\u0019\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/common/manager/ApkInfo;", "Lcom/oplus/aiunit/vision/wo9;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/n2b;", "logger", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/n2b;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "b", "f", "Ljava/lang/String;", "TAG", "OBRAND_ROM_VERSION", "c", "Lkotlin/Lazy;", "g", "versionName", "", "d", "getVersionCode", "()I", "versionCode", "e", "I", "sDebugable", "Landroid/content/Context;", "()Landroid/content/Context;", "Lcom/oplus/aiunit/vision/n2b;", "()Lcom/oplus/aiunit/vision/n2b;", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class ApkInfo implements wo9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final String TAG;

    /* renamed from: b, reason: from kotlin metadata */
    public final String OBRAND_ROM_VERSION;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy versionName;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy versionCode;

    /* renamed from: e, reason: from kotlin metadata */
    public int sDebugable;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final n2b logger;

    public ApkInfo(@NotNull Context context, @Nullable n2b n2bVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.logger = n2bVar;
        this.TAG = "Util";
        this.OBRAND_ROM_VERSION = "ro.build_bak.display.id";
        this.versionName = LazyKt.lazy(new Function0<String>() { // from class: com.heytap.common.manager.ApkInfo$versionName$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                try {
                    String str = this.this$0.getContext().getPackageManager().getPackageInfo(this.this$0.getContext().getPackageName(), 0).versionName;
                    Intrinsics.checkNotNullExpressionValue(str, "info.versionName");
                    return str;
                } catch (Throwable unused) {
                    return "0";
                }
            }
        });
        this.versionCode = LazyKt.lazy(new Function0<Integer>() { // from class: com.heytap.common.manager.ApkInfo$versionCode$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2() {
                try {
                    return this.this$0.getContext().getPackageManager().getPackageInfo(this.this$0.getContext().getPackageName(), 0).versionCode;
                } catch (Throwable unused) {
                    n2b logger = this.this$0.getLogger();
                    if (logger != null) {
                        n2b.d(logger, this.this$0.TAG, "getVersionCode--Exception", null, null, 12, null);
                    }
                    return 0;
                }
            }
        });
        this.sDebugable = -1;
    }

    @Override // com.oplus.aiunit.vision.wo9
    @NotNull
    public String a() {
        return f();
    }

    @Override // com.oplus.aiunit.vision.wo9
    @NotNull
    public String b() {
        return g();
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final n2b getLogger() {
        return this.logger;
    }

    @NotNull
    public final String f() {
        try {
            String str = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).packageName;
            Intrinsics.checkNotNullExpressionValue(str, "info.packageName");
            return str;
        } catch (Throwable th) {
            n2b n2bVar = this.logger;
            if (n2bVar == null) {
                return "0";
            }
            n2b.d(n2bVar, this.TAG, "getPackageName:" + th, null, null, 12, null);
            return "0";
        }
    }

    @NotNull
    public final String g() {
        return (String) this.versionName.getValue();
    }
}
