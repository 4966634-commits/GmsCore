package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.depth.DepthPreviewStage;
import com.oplus.aiunit.vision.mn5;
import com.oplus.aiunit.vision.ol5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0019\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\rR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R$\u0010 \u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001f\u0010\bR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010!R&\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b0$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010!¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/ml5;", "", "Lcom/oplus/aiunit/vision/nl5;", "host", "<init>", "(Lcom/oplus/aiunit/vision/nl5;)V", "", "k", "()Z", CmcdData.STREAM_TYPE_LIVE, "holdFailed", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Z)V", "e", "()V", "enabled", "d", "g", "revertEnabled", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/nl5;", "value", "b", "Z", "j", TtmlNode.TAG_P, "depthEffectEnabledSync", "c", "depthEffectToggleInProgress", "getAwaitingDepthEffectToggleHold", "awaitingDepthEffectToggleHold", "Ljava/lang/Boolean;", "depthEffectToggleRevertEnabled", "", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/ol5;", "f", "Ljava/util/List;", "pendingDepthEffectToggleCallbacks", "coalescedDepthEffectTarget", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthEffectToggleController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthEffectToggleController.kt\ncom/heytap/health/video/depth/effect/DepthEffectToggleController\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n351#2,11:160\n1869#3,2:171\n*S KotlinDebug\n*F\n+ 1 DepthEffectToggleController.kt\ncom/heytap/health/video/depth/effect/DepthEffectToggleController\n*L\n34#1:160,11\n114#1:171,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ml5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final nl5 host;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean depthEffectEnabledSync;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean depthEffectToggleInProgress;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean awaitingDepthEffectToggleHold;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Boolean depthEffectToggleRevertEnabled;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<Function1<ol5, Unit>> pendingDepthEffectToggleCallbacks;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Boolean coalescedDepthEffectTarget;

    public ml5(@NotNull nl5 host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.pendingDepthEffectToggleCallbacks = new ArrayList();
    }

    public static final Unit f(ol5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void h(ml5 ml5Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        ml5Var.g(z);
    }

    public static final Unit i(ml5 ml5Var) {
        ml5Var.e();
        return Unit.INSTANCE;
    }

    public static final Unit n(ml5 ml5Var, boolean z) {
        ml5Var.g(z);
        return Unit.INSTANCE;
    }

    public final void d(boolean enabled) {
        this.depthEffectEnabledSync = enabled;
        DepthPreviewStage.Companion companion = DepthPreviewStage.INSTANCE;
        DepthPreviewStage depthPreviewStageA = companion.a(this.host.f());
        DepthPreviewStage depthPreviewStage = DepthPreviewStage.VIDEO_SPLIT;
        if (depthPreviewStageA == depthPreviewStage && this.host.g().o()) {
            this.awaitingDepthEffectToggleHold = true;
            this.host.a();
            return;
        }
        this.host.b().setDepthEffectEnabled(enabled);
        if (companion.a(this.host.f()) != depthPreviewStage) {
            this.host.b().a();
        }
        this.host.z();
        this.host.a();
    }

    public final void e() {
        Boolean bool = this.coalescedDepthEffectTarget;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            this.coalescedDepthEffectTarget = null;
            boolean z = this.depthEffectEnabledSync;
            if (zBooleanValue == z) {
                return;
            }
            if (this.depthEffectToggleInProgress) {
                this.coalescedDepthEffectTarget = bool;
                return;
            }
            this.depthEffectToggleInProgress = true;
            this.awaitingDepthEffectToggleHold = false;
            this.depthEffectToggleRevertEnabled = Boolean.valueOf(z);
            this.pendingDepthEffectToggleCallbacks.add(new Function1() { // from class: com.oplus.aiunit.vision.ll5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ml5.f((ol5) obj);
                }
            });
            d(zBooleanValue);
            if (this.awaitingDepthEffectToggleHold) {
                return;
            }
            h(this, false, 1, null);
        }
    }

    public final void g(boolean holdFailed) {
        ol5 success;
        if (this.depthEffectToggleInProgress) {
            this.depthEffectToggleInProgress = false;
            this.awaitingDepthEffectToggleHold = false;
            Boolean bool = this.depthEffectToggleRevertEnabled;
            this.depthEffectToggleRevertEnabled = null;
            if (!holdFailed || bool == null) {
                success = new ol5.Success(this.depthEffectEnabledSync);
            } else {
                o(bool.booleanValue());
                success = ol5.a.C0548a.a;
            }
            this.host.z();
            List list = CollectionsKt.toList(this.pendingDepthEffectToggleCallbacks);
            this.pendingDepthEffectToggleCallbacks.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(success);
            }
            this.host.i(new Function0() { // from class: com.oplus.aiunit.vision.kl5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ml5.i(this.i);
                }
            });
        }
    }

    /* renamed from: j, reason: from getter */
    public final boolean getDepthEffectEnabledSync() {
        return this.depthEffectEnabledSync;
    }

    public final boolean k() {
        return this.depthEffectEnabledSync;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getDepthEffectToggleInProgress() {
        return this.depthEffectToggleInProgress;
    }

    public final void m(final boolean holdFailed) {
        if (this.awaitingDepthEffectToggleHold) {
            this.awaitingDepthEffectToggleHold = false;
            this.host.i(new Function0() { // from class: com.oplus.aiunit.vision.jl5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ml5.n(this.i, holdFailed);
                }
            });
        }
    }

    public final void o(boolean revertEnabled) {
        this.depthEffectEnabledSync = revertEnabled;
        this.host.b().setDepthEffectEnabled(revertEnabled);
        mn5 mn5VarG = this.host.g();
        mn5VarG.u();
        this.host.b().C1();
        if (DepthPreviewStage.INSTANCE.a(this.host.f()) != DepthPreviewStage.VIDEO_SPLIT) {
            this.host.b().a();
            this.host.a();
            return;
        }
        boolean zA = this.host.A();
        Uri uriR = this.host.r();
        if (uriR == null) {
            this.host.b().a();
            this.host.a();
            return;
        }
        mn5.VideoFrameLayout cVarS = mn5VarG.s(zA);
        mn5VarG.T();
        if (cVarS != null) {
            mn5VarG.m(this.depthEffectEnabledSync, zA, cVarS.getWidth(), cVarS.getHeight(), cVarS.getRotationDegrees(), false, true);
        } else {
            this.host.b().a();
        }
        mn5VarG.Y(uriR, zA, mn5VarG.getMainTrackDecoderGeneration());
        this.host.a();
    }

    public final void p(boolean z) {
        this.depthEffectEnabledSync = z;
    }
}
