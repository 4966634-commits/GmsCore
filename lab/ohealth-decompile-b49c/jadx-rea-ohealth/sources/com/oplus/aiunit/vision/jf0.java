package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.api.common.AodMirrorPolicy;
import com.heytap.facekit.api.common.StaticFrameResolver;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/jf0;", "", "<init>", "()V", "", "rootPath", "Lcom/heytap/facekit/api/common/StaticFrameResolver;", "d", "(Ljava/lang/String;)Lcom/heytap/facekit/api/common/StaticFrameResolver;", "Lcom/oplus/aiunit/vision/ct6;", "session", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ct6;)V", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function0;", "mutate", "produce", "c", "(Lcom/oplus/aiunit/vision/ct6;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "Lcom/oplus/aiunit/vision/ssl;", TypedValues.AttributesType.S_TARGET, "snapshot", "b", "(Ljava/util/List;Lcom/oplus/aiunit/vision/ssl;)V", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class jf0 {

    @NotNull
    public static final jf0 a = new jf0();

    public final void a(@NotNull EditorSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        WatchFaceManifest manifest = session.getManifest();
        if (manifest.i().isEmpty()) {
            throw new IllegalStateException("manifest parsedStyle 为空，无法重派生 AOD style0");
        }
        StaticFrameResolver staticFrameResolverD = d(session.getRootPath());
        AodMaskGeometry aodMaskGeometryC = mf0.a.c(manifest);
        ssl sslVarE = AodMirrorPolicy.a.e(manifest.i().get(0), staticFrameResolverD, session.getRootPath(), aodMaskGeometryC.getWidth(), aodMaskGeometryC.getHeight());
        ResultKt.throwOnFailure(usl.a.a(sslVarE, 0));
        if (manifest.h().isEmpty()) {
            manifest.h().add(sslVarE);
        } else {
            manifest.h().set(0, sslVarE);
        }
    }

    public final void b(List<ssl> target, ssl snapshot) {
        if (target.isEmpty()) {
            target.add(snapshot);
        } else {
            target.set(0, snapshot);
        }
    }

    public final <T> T c(@NotNull EditorSession session, @NotNull Function0<Unit> mutate, @NotNull Function0<? extends T> produce) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(mutate, "mutate");
        Intrinsics.checkNotNullParameter(produce, "produce");
        WatchFaceManifest manifest = session.getManifest();
        if (manifest.i().isEmpty()) {
            throw new IllegalStateException("manifest parsedStyle 为空，无法执行 style0 写操作");
        }
        ssl sslVarA = tsl.a(manifest.i().get(0));
        boolean zIsEmpty = manifest.h().isEmpty();
        ssl sslVarA2 = !zIsEmpty ? tsl.a(manifest.h().get(0)) : null;
        try {
            mutate.invoke();
            a(session);
            return produce.invoke();
        } catch (Throwable th) {
            this.b(manifest.i(), sslVarA);
            if (zIsEmpty) {
                if (!manifest.h().isEmpty()) {
                    manifest.h().remove(0);
                }
            } else if (sslVarA2 != null) {
                this.b(manifest.h(), sslVarA2);
            }
            throw th;
        }
    }

    @NotNull
    public final StaticFrameResolver d(@NotNull String rootPath) {
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        return StaticFrameResolver.INSTANCE.a(rootPath);
    }
}
