package com.oplus.nearx.cloudconfig;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.jt9;
import com.oplus.aiunit.vision.p96;
import com.oplus.aiunit.vision.q2b;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u00012\u00020\u0001:\u0001\u0018J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\f*\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0018\u0010\u0005J\r\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/oplus/nearx/cloudconfig/CloudConfigCtrl;", "", "", "retryState", "g", "(Z)Z", "", "", "keyList", "e", "(Ljava/util/List;)Z", "tag", "", "b", "(Ljava/lang/Object;Ljava/lang/String;)V", "Lkotlin/Pair;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lkotlin/Pair;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "clazz", "c", "(Ljava/lang/Class;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.STREAMING_FORMAT_HLS, "()Z", "Lcom/oplus/aiunit/vision/p96;", "Lcom/oplus/aiunit/vision/p96;", "dirConfig", "", "J", "lastCheckUpdateTime", "Ljava/lang/String;", "productId", "Lcom/oplus/aiunit/vision/q2b;", "logger", "Lcom/oplus/aiunit/vision/q2b;", "d", "()Lcom/oplus/aiunit/vision/q2b;", "com.oplus.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class CloudConfigCtrl {

    /* renamed from: a, reason: from kotlin metadata */
    public final p96 dirConfig;

    /* renamed from: b, reason: from kotlin metadata */
    public long lastCheckUpdateTime;

    /* renamed from: c, reason: from kotlin metadata */
    public final String productId;

    @NotNull
    public static final Lazy d = LazyKt.lazy(new Function0<ConcurrentHashMap<Object, WeakReference<CloudConfigCtrl>>>() { // from class: com.oplus.nearx.cloudconfig.CloudConfigCtrl$Companion$ccMap$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ConcurrentHashMap<Object, WeakReference<CloudConfigCtrl>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean f(CloudConfigCtrl cloudConfigCtrl, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = new CopyOnWriteArrayList();
        }
        return cloudConfigCtrl.e(list);
    }

    public final boolean a(boolean retryState) {
        return h() && g(retryState) && f(this, null, 1, null);
    }

    public final void b(@NotNull Object obj, String str) {
        q2b.b(null, String.valueOf(str), String.valueOf(obj), null, null, 12, null);
    }

    @Nullable
    public <T> T c(@NotNull Class<T> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        throw null;
    }

    @NotNull
    public final q2b d() {
        return null;
    }

    @JvmName(name = "innerForceUpdate")
    public final boolean e(List<String> keyList) {
        throw null;
    }

    public final boolean g(boolean retryState) {
        if (System.currentTimeMillis() - this.lastCheckUpdateTime > 120000 || retryState) {
            return true;
        }
        b("you has already requested in last 120 seconds [Gateway version checker] from CheckUpdate", "Update(" + this.productId + ')');
        return false;
    }

    public final boolean h() {
        jt9 jt9Var = (jt9) c(jt9.class);
        return jt9Var != null && jt9Var.a();
    }

    @NotNull
    public Pair<String, Integer> i() {
        return TuplesKt.to(this.productId, Integer.valueOf(this.dirConfig.m()));
    }
}
