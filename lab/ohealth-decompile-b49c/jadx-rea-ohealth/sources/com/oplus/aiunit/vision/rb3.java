package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u0000 62\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H$¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u001f\u0010\bJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001aH\u0004¢\u0006\u0004\b!\u0010\u001dR\u001a\u0010\u0011\u001a\u00020\u00108\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R$\u0010,\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b8D@DX\u0084\u000e¢\u0006\f\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010+R$\u0010/\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b8D@DX\u0084\u000e¢\u0006\f\u001a\u0004\b-\u0010\r\"\u0004\b.\u0010+R(\u00104\u001a\u0004\u0018\u00010\u00152\b\u0010(\u001a\u0004\u0018\u00010\u00158D@DX\u0084\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u0010:\u001a\u0004\u0018\u0001052\b\u0010(\u001a\u0004\u0018\u0001058D@DX\u0084\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/vision/rb3;", "Lcom/oplus/aiunit/vision/ub3;", "", "workerThreadName", "<init>", "(Ljava/lang/String;)V", "", "r", "()V", "j", CmcdData.OBJECT_TYPE_MANIFEST, "", CmcdData.STREAMING_FORMAT_HLS, "()Z", "k", "b", "Lcom/oplus/aiunit/vision/vb3;", "session", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/vb3;)V", CmcdData.STREAM_TYPE_LIVE, "Landroid/media/MediaExtractor;", "extractorArg", "", "n", "(Landroid/media/MediaExtractor;)I", "", "delayUs", "q", "(J)V", "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "timeoutMs", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/vb3;", "getSession", "()Lcom/oplus/aiunit/vision/vb3;", "Lcom/oplus/aiunit/vision/tb3;", "Lcom/oplus/aiunit/vision/tb3;", "controller", "value", "f", "setReleased", "(Z)V", "released", "e", "setPlaying", "playing", "d", "()Landroid/media/MediaExtractor;", TtmlNode.TAG_P, "(Landroid/media/MediaExtractor;)V", "extractor", "Landroid/media/MediaCodec;", "c", "()Landroid/media/MediaCodec;", "o", "(Landroid/media/MediaCodec;)V", "codec", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class rb3 implements ub3 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final vb3 session;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final tb3 controller;

    public rb3(@NotNull String workerThreadName) {
        Intrinsics.checkNotNullParameter(workerThreadName, "workerThreadName");
        vb3 vb3Var = new vb3(workerThreadName);
        this.session = vb3Var;
        this.controller = new tb3(vb3Var, this);
    }

    @Override // com.oplus.aiunit.vision.ub3
    public void a(@NotNull vb3 session) {
        Intrinsics.checkNotNullParameter(session, "session");
        b();
    }

    public abstract void b();

    @Nullable
    public final MediaCodec c() {
        return this.session.getCodec();
    }

    @Nullable
    public final MediaExtractor d() {
        return this.session.getExtractor();
    }

    public final boolean e() {
        return this.session.getPlaying();
    }

    public final boolean f() {
        return this.session.getReleased();
    }

    public final void g() {
        this.session.h();
    }

    public final boolean h() {
        return this.controller.b();
    }

    public final void i() {
        synchronized (this.session.getPauseLock()) {
            Object pauseLock = this.session.getPauseLock();
            Intrinsics.checkNotNull(pauseLock, "null cannot be cast to non-null type java.lang.Object");
            pauseLock.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void j() {
        this.controller.c();
    }

    public final void k() {
        this.controller.d();
    }

    public void l() {
        this.session.i();
    }

    public final void m() {
        this.controller.e();
    }

    public final int n(@NotNull MediaExtractor extractorArg) {
        Intrinsics.checkNotNullParameter(extractorArg, "extractorArg");
        return this.session.j(extractorArg);
    }

    public final void o(@Nullable MediaCodec mediaCodec) {
        this.session.k(mediaCodec);
    }

    public final void p(@Nullable MediaExtractor mediaExtractor) {
        this.session.l(mediaExtractor);
    }

    public final void q(long delayUs) {
        this.session.p(delayUs);
    }

    public final void r() {
        this.controller.f();
    }

    public final void s(long timeoutMs) {
        synchronized (this.session.getPauseLock()) {
            Object pauseLock = this.session.getPauseLock();
            Intrinsics.checkNotNull(pauseLock, "null cannot be cast to non-null type java.lang.Object");
            pauseLock.wait(timeoutMs);
            Unit unit = Unit.INSTANCE;
        }
    }
}
