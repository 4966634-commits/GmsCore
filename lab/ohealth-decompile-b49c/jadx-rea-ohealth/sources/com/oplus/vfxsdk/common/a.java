package com.oplus.vfxsdk.common;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/vfxsdk/common/a;", "", "", "stateKey", "", "isSeekMode", "Lkotlin/Function0;", "", "endCb", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "Lcom/oplus/vfxsdk/common/AbsAnimator;", "getAnimator", "()Lcom/oplus/vfxsdk/common/AbsAnimator;", "animator", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public interface a {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.oplus.vfxsdk.common.a$a, reason: collision with other inner class name */
    public static final class C0600a {
        @Nullable
        public static HashMap<String, PassParams[]> a(@NotNull a aVar) {
            AbsAnimator animator = aVar.getAnimator();
            if (animator != null) {
                return animator.b();
            }
            return null;
        }

        @Nullable
        public static HashMap<String, Animator> b(@NotNull a aVar) {
            AbsAnimator animator = aVar.getAnimator();
            if (animator != null) {
                return animator.d();
            }
            return null;
        }

        public static void c(@NotNull a aVar, @NotNull String stateKey, boolean z, @Nullable Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(stateKey, "stateKey");
            AbsAnimator animator = aVar.getAnimator();
            if (animator != null) {
                animator.a(stateKey, z, function0);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void d(a aVar, String str, boolean z, Function0 function0, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onTriger");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                function0 = null;
            }
            aVar.a(str, z, function0);
        }

        public static void e(@NotNull a aVar, @NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            AbsAnimator animator = aVar.getAnimator();
            if (animator != null) {
                animator.l(key);
            }
        }
    }

    void a(@NotNull String stateKey, boolean isSeekMode, @Nullable Function0<Unit> endCb);

    @Nullable
    AbsAnimator getAnimator();
}
