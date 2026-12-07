package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/tb3;", "", "Lcom/oplus/aiunit/vision/vb3;", "session", "Lcom/oplus/aiunit/vision/ub3;", "loop", "<init>", "(Lcom/oplus/aiunit/vision/vb3;Lcom/oplus/aiunit/vision/ub3;)V", "", "f", "()V", "c", "e", "", "b", "()Z", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/vb3;", "Lcom/oplus/aiunit/vision/ub3;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodecPreviewDecoderController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodecPreviewDecoderController.kt\ncom/heytap/health/video/playback/CodecPreviewDecoderController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
/* loaded from: classes10.dex */
public final class tb3 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final vb3 session;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ub3 loop;

    public tb3(@NotNull vb3 session, @NotNull ub3 loop) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(loop, "loop");
        this.session = session;
        this.loop = loop;
    }

    public static final void g(tb3 tb3Var) {
        try {
            tb3Var.loop.a(tb3Var.session);
        } finally {
            tb3Var.session.i();
        }
    }

    public final boolean b() {
        return this.session.getPlaying() && !this.session.getReleased();
    }

    public final void c() {
        this.session.m(false);
        this.session.h();
    }

    public final void d() {
        Unit unit;
        this.session.n(true);
        this.session.m(false);
        this.session.h();
        Thread workerThread = this.session.getWorkerThread();
        if (workerThread != null) {
            workerThread.interrupt();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            if (workerThread != null) {
                workerThread.join(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m4889constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        this.session.o(null);
        this.session.i();
    }

    public final void e() {
        this.session.m(true);
        this.session.h();
    }

    public final void f() {
        vb3 vb3Var = this.session;
        Thread thread = new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.sb3
            @Override // java.lang.Runnable
            public final void run() {
                tb3.g(this.i);
            }
        }, this.session.getWorkerThreadName());
        thread.start();
        vb3Var.o(thread);
    }
}
