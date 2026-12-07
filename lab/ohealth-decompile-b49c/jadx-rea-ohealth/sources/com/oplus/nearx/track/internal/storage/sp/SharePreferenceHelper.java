package com.oplus.nearx.track.internal.storage.sp;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.b0f;
import com.oplus.aiunit.vision.lw9;
import com.oplus.aiunit.vision.pei;
import com.oplus.aiunit.vision.pf8;
import com.oplus.nearx.track.internal.utils.ProcessUtil;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\nR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001a\u0010\u0006R\u001b\u0010 \u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001e\u0010\u0006¨\u0006!"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/sp/SharePreferenceHelper;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/lw9;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/lw9;", "", "appId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(J)Lcom/oplus/aiunit/vision/lw9;", "", "g", "(J)Ljava/lang/String;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "sharePreferenceMap", "", "Z", "enableUploadProcess", "d", "Ljava/lang/String;", "spName", "Landroid/content/Context;", "e", "Lkotlin/Lazy;", "()Landroid/content/Context;", "context", "f", "preferenceImpl", "sharePreferenceProcessImpl", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class SharePreferenceHelper {

    /* renamed from: c, reason: from kotlin metadata */
    public static final boolean enableUploadProcess;

    /* renamed from: d, reason: from kotlin metadata */
    public static final String spName;

    /* renamed from: e, reason: from kotlin metadata */
    public static final Lazy context;

    /* renamed from: f, reason: from kotlin metadata */
    public static final Lazy preferenceImpl;

    /* renamed from: g, reason: from kotlin metadata */
    public static final Lazy sharePreferenceProcessImpl;
    public static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SharePreferenceHelper.class), "context", "getContext()Landroid/content/Context;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SharePreferenceHelper.class), "preferenceImpl", "getPreferenceImpl()Lcom/oplus/nearx/track/internal/storage/sp/ISharePrefercence;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SharePreferenceHelper.class), "sharePreferenceProcessImpl", "getSharePreferenceProcessImpl()Lcom/oplus/nearx/track/internal/storage/sp/ISharePrefercence;"))};
    public static final SharePreferenceHelper h = new SharePreferenceHelper();

    /* renamed from: b, reason: from kotlin metadata */
    public static final ConcurrentHashMap<Long, lw9> sharePreferenceMap = new ConcurrentHashMap<>();

    static {
        String str;
        boolean zE = pf8.m.e();
        enableUploadProcess = zE;
        ProcessUtil processUtil = ProcessUtil.d;
        if (processUtil.g() || !zE) {
            str = "track_preference";
        } else {
            str = "track_preference_" + processUtil.b();
        }
        spName = str;
        context = LazyKt.lazy(new Function0<Context>() { // from class: com.oplus.nearx.track.internal.storage.sp.SharePreferenceHelper$context$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Context invoke() {
                return pf8.m.c();
            }
        });
        preferenceImpl = LazyKt.lazy(new Function0<pei>() { // from class: com.oplus.nearx.track.internal.storage.sp.SharePreferenceHelper$preferenceImpl$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final pei invoke() {
                return new pei(SharePreferenceHelper.h.d(), SharePreferenceHelper.spName);
            }
        });
        sharePreferenceProcessImpl = LazyKt.lazy(new Function0<b0f>() { // from class: com.oplus.nearx.track.internal.storage.sp.SharePreferenceHelper$sharePreferenceProcessImpl$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final b0f invoke() {
                return new b0f(SharePreferenceHelper.h.d(), SharePreferenceHelper.spName);
            }
        });
    }

    @JvmStatic
    @NotNull
    public static final lw9 h() {
        return enableUploadProcess ? h.e() : h.f();
    }

    @JvmStatic
    @NotNull
    public static final lw9 i(long appId) {
        lw9 lw9Var = sharePreferenceMap.get(Long.valueOf(appId));
        return lw9Var != null ? lw9Var : h.c(appId);
    }

    public final lw9 c(long appId) {
        ConcurrentHashMap<Long, lw9> concurrentHashMap = sharePreferenceMap;
        if (concurrentHashMap.get(Long.valueOf(appId)) == null) {
            concurrentHashMap.putIfAbsent(Long.valueOf(appId), enableUploadProcess ? new pei(pf8.m.c(), g(appId)) : new b0f(pf8.m.c(), g(appId)));
        }
        lw9 lw9Var = concurrentHashMap.get(Long.valueOf(appId));
        if (lw9Var == null) {
            Intrinsics.throwNpe();
        }
        return lw9Var;
    }

    public final Context d() {
        Lazy lazy = context;
        KProperty kProperty = a[0];
        return (Context) lazy.getValue();
    }

    public final lw9 e() {
        Lazy lazy = preferenceImpl;
        KProperty kProperty = a[1];
        return (lw9) lazy.getValue();
    }

    public final lw9 f() {
        Lazy lazy = sharePreferenceProcessImpl;
        KProperty kProperty = a[2];
        return (lw9) lazy.getValue();
    }

    public final String g(long appId) {
        ProcessUtil processUtil = ProcessUtil.d;
        if (processUtil.g() || !enableUploadProcess) {
            return "track_preference_" + appId;
        }
        return "track_preference_" + processUtil.b() + '_' + appId;
    }
}
