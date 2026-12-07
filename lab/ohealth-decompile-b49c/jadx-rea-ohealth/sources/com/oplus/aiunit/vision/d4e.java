package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/d4e;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class d4e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/d4e$a;", "", "<init>", "()V", "Lcom/google/android/libraries/wear/companion/watchfaces/WatchFace;", "face", "", "c", "(Lcom/google/android/libraries/wear/companion/watchfaces/WatchFace;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "versionName", "", "b", "(Ljava/lang/String;)I", "TAG", "Ljava/lang/String;", "PLACEHOLDER_CLASS_NAME", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.d4e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String a(@NotNull WatchFace face) {
            Intrinsics.checkNotNullParameter(face, "face");
            if (face.getClassName() == null || "_placeholder_".equals(face.getClassName())) {
                return face.getPackageName();
            }
            return face.getPackageName() + "/" + face.getClassName();
        }

        public final int b(@NotNull String versionName) {
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            List listSplit$default = StringsKt.split$default((CharSequence) versionName, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 3) {
                return (Integer.parseInt((String) listSplit$default.get(0)) * 10000) + (Integer.parseInt((String) listSplit$default.get(1)) * 100) + Integer.parseInt((String) listSplit$default.get(2));
            }
            throw new RuntimeException("watch face version name format error.eg:x.x.x");
        }

        @JvmStatic
        @NotNull
        public final String c(@NotNull WatchFace face) {
            Intrinsics.checkNotNullParameter(face, "face");
            if (!(face instanceof FavoriteWatchFace) || !face.getSupportsMultipleFavoriteInstances()) {
                String strB = p6b.b(a(face));
                Intrinsics.checkNotNullExpressionValue(strB, "strToMD5(...)");
                return strB;
            }
            String strB2 = p6b.b(a(face) + "/" + ((FavoriteWatchFace) face).getFavoriteId());
            Intrinsics.checkNotNullExpressionValue(strB2, "strToMD5(...)");
            return strB2;
        }

        public Companion() {
        }
    }
}
