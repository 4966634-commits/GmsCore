package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\bf\u0018\u0000 \u001c2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001dJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J'\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u0014J\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u0014¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/slc;", "Lcom/oplus/aiunit/vision/d46;", "Lcom/oplus/aiunit/vision/em0;", "Lcom/oplus/aiunit/vision/pq5;", "", "d0", "()Z", "M5", "q3", "z4", "O1", "b5", "", "simpleFormat", "fewerFormat", "fullFormat", "P2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "q", "()I", "H3", "M4", "s2", "T4", "X4", "o1", "d4", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "music_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMusicAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusicAbility.kt\ncom/heytap/health/watch/music/ability/MusicAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,197:1\n38#2,5:198\n38#2,5:203\n38#2,5:208\n38#2,5:213\n38#2,5:218\n38#2,5:223\n38#2,5:228\n38#2,5:233\n38#2,5:238\n38#2,5:243\n38#2,5:248\n38#2,5:253\n38#2,5:258\n38#2,5:263\n38#2,5:268\n38#2,5:273\n38#2,5:278\n38#2,5:283\n38#2,5:288\n*S KotlinDebug\n*F\n+ 1 MusicAbility.kt\ncom/heytap/health/watch/music/ability/MusicAbility\n*L\n40#1:198,5\n55#1:203,5\n63#1:208,5\n70#1:213,5\n78#1:218,5\n86#1:223,5\n93#1:228,5\n100#1:233,5\n106#1:238,5\n116#1:243,5\n126#1:248,5\n134#1:253,5\n142#1:258,5\n146#1:263,5\n154#1:268,5\n164#1:273,5\n172#1:278,5\n181#1:283,5\n190#1:288,5\n*E\n"})
/* loaded from: classes2.dex */
public interface slc extends d46, em0, pq5 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/slc$a;", "", "<init>", "()V", "music_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.slc$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int H3() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.c.c) ? com.heytap.health.watch.music.R$string.watch_music_storage_size1 : com.heytap.health.watch.music.R$string.watch_music_storage_size;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int M4() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.c.c) ? com.heytap.health.watch.music.R$string.watch_music_storage_low_tip_title1 : com.heytap.health.watch.music.R$string.watch_music_storage_low_tip_title;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean M5() {
        if (this instanceof uv5) {
            if (G3()) {
                return r3(22);
            }
            return true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean O1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.P7() && !uv5Var.R7()) || uv5Var.D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String P2(@NotNull String simpleFormat, @NotNull String fewerFormat, @NotNull String fullFormat) {
        Intrinsics.checkNotNullParameter(simpleFormat, "simpleFormat");
        Intrinsics.checkNotNullParameter(fewerFormat, "fewerFormat");
        Intrinsics.checkNotNullParameter(fullFormat, "fullFormat");
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.J7() ? fewerFormat : uv5Var.D8(es5.BaseDevice.a.c.c) ? simpleFormat : fullFormat;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int T4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.getWatch4() || uv5Var.getWatchStar() || uv5Var.n8() || uv5Var.p8()) ? com.heytap.health.watch.music.R$string.watch_music_uninstalled_title_2 : com.heytap.health.watch.music.R$string.watch_music_uninstalled_title_1;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int X4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.D8(es5.BaseDevice.a.c.c) ? com.heytap.health.watch.music.R$string.watch_music_uninstalled_msg_3 : (uv5Var.getWatch4() || uv5Var.getWatchStar() || uv5Var.n8() || uv5Var.p8()) ? com.heytap.health.watch.music.R$string.watch_music_uninstalled_msg_2 : com.heytap.health.watch.music.R$string.watch_music_uninstalled_msg_1;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean b5() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean d0() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        String strY8 = ((uv5) this).Y8();
        if (strY8 == null || strY8.length() == 0) {
            f2b.v("MusicAbility", "checkConnecting with empty mac");
            return false;
        }
        int iC = C(true);
        if (iC == -1) {
            return true;
        }
        iin.e(jf8.a().getResources().getString(iC));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int d4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.getWatchStar() || uv5Var.n8() || uv5Var.p8()) ? com.heytap.health.watch.music.R$string.watch_music_permission_msg_1 : com.heytap.health.watch.music.R$string.watch_music_permission_msg;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int o1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.getWatchStar() || uv5Var.n8() || uv5Var.p8()) ? com.heytap.health.watch.music.R$string.watch_music_permission_title_1 : com.heytap.health.watch.music.R$string.watch_music_permission_title;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int q() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.J7() ? com.heytap.health.watch.music.R$string.watch_music_add_format_tip : uv5Var.D8(es5.BaseDevice.a.c.c) ? com.heytap.health.watch.music.R$string.watch_music_add_format_tip3 : com.heytap.health.watch.music.R$string.watch_music_add_format_tip2;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean q3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.getWatch4() || uv5Var.getWatchStar() || uv5Var.n8() || uv5Var.p8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean s2() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean z4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.getRealMe() | uv5Var.J7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
