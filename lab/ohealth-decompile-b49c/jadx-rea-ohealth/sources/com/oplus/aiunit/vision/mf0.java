package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.DeviceProfile;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/mf0;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/nvo;", "manifest", "Lcom/oplus/aiunit/vision/lf0;", "c", "(Lcom/oplus/aiunit/vision/nvo;)Lcom/oplus/aiunit/vision/lf0;", "geometry", "Lcom/oplus/aiunit/vision/a1a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/lf0;)Lcom/oplus/aiunit/vision/a1a;", "element", "", "d", "(Lcom/oplus/aiunit/vision/a1a;)Z", "", "packageResourceRoot", "", "b", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/lf0;)V", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class mf0 {

    @NotNull
    public static final mf0 a = new mf0();

    @NotNull
    public final a1a a(@NotNull AodMaskGeometry geometry) {
        Intrinsics.checkNotNullParameter(geometry, "geometry");
        a1a a1aVar = new a1a();
        a1aVar.p(ManifestWidgetType.IMAGE.getJsonKey());
        a1aVar.w("aod_mask.png");
        a1aVar.q(0);
        a1aVar.r(0);
        a1aVar.o(geometry.getWidth());
        a1aVar.m(geometry.getHeight());
        return a1aVar;
    }

    public final void b(@NotNull String packageResourceRoot, @NotNull AodMaskGeometry geometry) {
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        Intrinsics.checkNotNullParameter(geometry, "geometry");
        if (StringsKt.isBlank(packageResourceRoot)) {
            throw new IllegalArgumentException("packageResourceRoot 不能为空，无法写入 aod_mask.png");
        }
        if (geometry.getWidth() > 0 && geometry.getHeight() > 0) {
            String strE = r0h.a.e(packageResourceRoot, "aod_mask.png");
            if (PlatformFileIO_androidKt.f(strE)) {
                return;
            }
            PlatformFileIO_androidKt.e(strE);
            nf0.b(strE, geometry.getWidth(), geometry.getHeight(), 128);
            return;
        }
        throw new IllegalArgumentException("AOD mask 尺寸非法: " + geometry.getWidth() + "x" + geometry.getHeight());
    }

    @NotNull
    public final AodMaskGeometry c(@NotNull WatchFaceManifest manifest) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        DeviceProfile deviceProfileA = DeviceProfile.INSTANCE.a(manifest.getWatchName());
        return new AodMaskGeometry(manifest.getLcdSize().getWidth() > 0 ? manifest.getLcdSize().getWidth() : deviceProfileA.getScreenWidth(), manifest.getLcdSize().getHeight() > 0 ? manifest.getLcdSize().getHeight() : deviceProfileA.getScreenHeight());
    }

    public final boolean d(@NotNull a1a element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return Intrinsics.areEqual(r0h.a.b(element.getSrc()), "aod_mask.png");
    }
}
