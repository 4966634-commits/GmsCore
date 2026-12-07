package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.badlogic.gdx.graphics.Texture;
import com.oplus.aiunit.vision.c9n;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00072\u00020\u0001:\u0002\u0007\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\u001d\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0003R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/vo0;", "", "<init>", "()V", "", "path", "", "b", "(Ljava/lang/String;)V", "c", CmcdData.STREAMING_FORMAT_HLS, ExifInterface.GPS_DIRECTION_TRUE, "e", "(Ljava/lang/String;)Ljava/lang/Object;", "name", "Lcom/oplus/aiunit/vision/vo0$b;", "f", "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/vo0$b;", "d", "Lcom/oplus/aiunit/vision/to0;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/to0;", "getManager", "()Lcom/oplus/aiunit/vision/to0;", "manager", "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class vo0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final to0 manager = new to0();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/vo0$b;", "", "Lkotlin/Function0;", "Lcom/oplus/aiunit/vision/e9n;", "getter", "<init>", "(Lkotlin/jvm/functions/Function0;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/e9n;", "Lkotlin/jvm/functions/Function0;", "getGetter", "()Lkotlin/jvm/functions/Function0;", "b", "Lcom/oplus/aiunit/vision/e9n;", "cache", "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Function0<e9n> getter;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public e9n cache;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull Function0<? extends e9n> getter) {
            Intrinsics.checkNotNullParameter(getter, "getter");
            this.getter = getter;
        }

        @Nullable
        public final e9n a() {
            if (this.cache == null) {
                this.cache = this.getter.invoke();
            }
            return this.cache;
        }
    }

    public static final e9n g(vo0 vo0Var, String str, String str2) {
        v8n v8nVar = (v8n) vo0Var.e(str);
        if (v8nVar != null) {
            return v8nVar.h(str2);
        }
        return null;
    }

    public final void b(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        c9n.b bVar = new c9n.b();
        Texture.TextureFilter textureFilter = Texture.TextureFilter.Linear;
        bVar.f = textureFilter;
        bVar.g = textureFilter;
        this.manager.D(path, Texture.class, bVar);
    }

    public final void c(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.manager.C(path, v8n.class);
    }

    public final void d() throws InterruptedException {
        this.manager.dispose();
    }

    @Nullable
    public final <T> T e(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return (T) this.manager.r(path, false);
    }

    @NotNull
    public final b f(@NotNull final String path, @NotNull final String name) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        return new b(new Function0() { // from class: com.oplus.aiunit.vision.uo0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return vo0.g(this.i, path, name);
            }
        });
    }

    public final void h() {
        this.manager.L(10);
    }
}
