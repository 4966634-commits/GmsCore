package com.heytap.sports.cast.watch.lifecycle;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.hnh;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0003\u0010\u0013\u0012B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/watch/lifecycle/a;", "", "Lcom/heytap/sports/cast/watch/lifecycle/a$a;", "backend", "<init>", "(Lcom/heytap/sports/cast/watch/lifecycle/a$a;)V", "", DownloadService.KEY_FOREGROUND, "", "f", "(Z)V", "default", "e", "(Z)Z", "d", "()Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/lifecycle/a$a;", "b", "c", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    @NotNull
    public static final Lazy<a> d = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q1k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return com.heytap.sports.cast.watch.lifecycle.a.c();
        }
    });

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0484a backend;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sports/cast/watch/lifecycle/a$a;", "", "", "key", "", "contains", "(Ljava/lang/String;)Z", "default", "getBoolean", "(Ljava/lang/String;Z)Z", "value", "", "putBoolean", "(Ljava/lang/String;Z)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.lifecycle.a$a, reason: collision with other inner class name */
    public interface InterfaceC0484a {
        boolean contains(@NotNull String key);

        boolean getBoolean(@NotNull String key, boolean z);

        void putBoolean(@NotNull String key, boolean value);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/sports/cast/watch/lifecycle/a$b;", "", "<init>", "()V", "", DownloadService.KEY_FOREGROUND, "", "e", "(Z)V", "default", "c", "(Z)Z", "b", "()Z", "", "d", "(Z)Ljava/lang/String;", "Lcom/heytap/sports/cast/watch/lifecycle/a;", "defaultStore$delegate", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/sports/cast/watch/lifecycle/a;", "defaultStore", "SP_NAME", "Ljava/lang/String;", "KEY_FOREGROUND", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.lifecycle.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a() {
            return (a) a.d.getValue();
        }

        public final boolean b() {
            return a().d();
        }

        public final boolean c(boolean z) {
            return a().e(z);
        }

        @NotNull
        public final String d(boolean foreground) {
            return foreground ? "com.heytap.sports.ACTION_MAIN_APP_FOREGROUND" : "com.heytap.sports.ACTION_MAIN_APP_BACKGROUND";
        }

        public final void e(boolean foreground) {
            a().f(foreground);
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0014\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/cast/watch/lifecycle/a$c;", "Lcom/heytap/sports/cast/watch/lifecycle/a$a;", "<init>", "()V", "", "key", "", "contains", "(Ljava/lang/String;)Z", "default", "getBoolean", "(Ljava/lang/String;Z)Z", "value", "", "putBoolean", "(Ljava/lang/String;Z)V", "Lcom/oplus/aiunit/vision/hnh;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/hnh;", "sp", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements InterfaceC0484a {

        @NotNull
        public static final c a = new c();

        public final hnh a() {
            return hnh.m("sport_cast_main_app_foreground");
        }

        @Override // com.heytap.sports.cast.watch.lifecycle.a.InterfaceC0484a
        public boolean contains(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return a().e(key);
        }

        @Override // com.heytap.sports.cast.watch.lifecycle.a.InterfaceC0484a
        public boolean getBoolean(@NotNull String key, boolean z) {
            Intrinsics.checkNotNullParameter(key, "key");
            return a().h(key, z);
        }

        @Override // com.heytap.sports.cast.watch.lifecycle.a.InterfaceC0484a
        public void putBoolean(@NotNull String key, boolean value) {
            Intrinsics.checkNotNullParameter(key, "key");
            a().D(key, value);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final a c() {
        return new a(null, 1, 0 == true ? 1 : 0);
    }

    public final boolean d() {
        return this.backend.contains("main_app_in_foreground");
    }

    public final boolean e(boolean z) {
        return !d() ? z : this.backend.getBoolean("main_app_in_foreground", z);
    }

    public final void f(boolean foreground) {
        this.backend.putBoolean("main_app_in_foreground", foreground);
    }

    public a(@NotNull InterfaceC0484a backend) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.backend = backend;
    }

    public /* synthetic */ a(InterfaceC0484a interfaceC0484a, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? c.a : interfaceC0484a);
    }
}
