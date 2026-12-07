package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/t5l;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public class t5l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static v4l b = new v4l();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/t5l$a;", "", "<init>", "()V", "", "key", "Lcom/oplus/aiunit/vision/un7;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/un7;", "Lcom/oplus/aiunit/vision/v4l;", "stats", "Lcom/oplus/aiunit/vision/v4l;", "b", "()Lcom/oplus/aiunit/vision/v4l;", "setStats", "(Lcom/oplus/aiunit/vision/v4l;)V", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.t5l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final un7 a(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (b().a().get(key) != null) {
                un7 un7Var = b().a().get(key);
                Intrinsics.checkNotNull(un7Var);
                return un7Var;
            }
            un7 un7Var2 = new un7();
            b().a().put(key, un7Var2);
            return un7Var2;
        }

        @NotNull
        public final v4l b() {
            return t5l.b;
        }

        public Companion() {
        }
    }
}
