package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.ExportOverlayBandSlot;
import com.oplus.aiunit.vision.m97;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f¢\u0006\u0004\b\u0010\u0010\u0011JC\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/l97;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qa7;", "state", "Lcom/oplus/aiunit/vision/k97;", "plan", "", "overlayTexId", "Lcom/oplus/aiunit/vision/l97$a;", "drawers", "Lkotlin/Function1;", "Lcom/heytap/health/video/model/ExportOverlayBandSlot;", "Landroid/graphics/Bitmap;", "overlayBitmapFor", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qa7;Lcom/oplus/aiunit/vision/k97;ILcom/oplus/aiunit/vision/l97$a;Lkotlin/jvm/functions/Function1;)I", "b", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportDepthTrackComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportDepthTrackComposer.kt\ncom/heytap/health/video/internal/export/gl/ExportComposePlanExecutor\n+ 2 ExportDepthTrackComposer.kt\ncom/heytap/health/video/internal/export/gl/ExportDepthTrackComposer\n*L\n1#1,244:1\n92#2,8:245\n*S KotlinDebug\n*F\n+ 1 ExportDepthTrackComposer.kt\ncom/heytap/health/video/internal/export/gl/ExportComposePlanExecutor\n*L\n39#1:245,8\n*E\n"})
/* loaded from: classes10.dex */
public final class l97 {

    @NotNull
    public static final l97 a = new l97();

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/l97$a;", "", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/qa7;", "", "drawBackground", "drawForeground", "beforeAll", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.l97$a, reason: from toString */
    public static final /* data */ class StageDrawers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<qa7, Unit> drawBackground;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<qa7, Unit> drawForeground;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Function1<qa7, Unit> beforeAll;

        /* JADX WARN: Multi-variable type inference failed */
        public StageDrawers(@NotNull Function1<? super qa7, Unit> drawBackground, @NotNull Function1<? super qa7, Unit> drawForeground, @Nullable Function1<? super qa7, Unit> function1) {
            Intrinsics.checkNotNullParameter(drawBackground, "drawBackground");
            Intrinsics.checkNotNullParameter(drawForeground, "drawForeground");
            this.drawBackground = drawBackground;
            this.drawForeground = drawForeground;
            this.beforeAll = function1;
        }

        @Nullable
        public final Function1<qa7, Unit> a() {
            return this.beforeAll;
        }

        @NotNull
        public final Function1<qa7, Unit> b() {
            return this.drawBackground;
        }

        @NotNull
        public final Function1<qa7, Unit> c() {
            return this.drawForeground;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StageDrawers)) {
                return false;
            }
            StageDrawers stageDrawers = (StageDrawers) other;
            return Intrinsics.areEqual(this.drawBackground, stageDrawers.drawBackground) && Intrinsics.areEqual(this.drawForeground, stageDrawers.drawForeground) && Intrinsics.areEqual(this.beforeAll, stageDrawers.beforeAll);
        }

        public int hashCode() {
            int iHashCode = ((this.drawBackground.hashCode() * 31) + this.drawForeground.hashCode()) * 31;
            Function1<qa7, Unit> function1 = this.beforeAll;
            return iHashCode + (function1 == null ? 0 : function1.hashCode());
        }

        @NotNull
        public String toString() {
            return "StageDrawers(drawBackground=" + this.drawBackground + ", drawForeground=" + this.drawForeground + ", beforeAll=" + this.beforeAll + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportOverlayBandSlot.values().length];
            try {
                iArr[ExportOverlayBandSlot.BELOW_PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportOverlayBandSlot.ABOVE_PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportOverlayBandSlot.BACKGROUND_TRACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int a(@NotNull qa7 state, @NotNull ExportComposePlan plan, int overlayTexId, @NotNull StageDrawers drawers, @NotNull Function1<? super ExportOverlayBandSlot, Bitmap> overlayBitmapFor) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(drawers, "drawers");
        Intrinsics.checkNotNullParameter(overlayBitmapFor, "overlayBitmapFor");
        xa7.a.b(state);
        Function1<qa7, Unit> function1A = drawers.a();
        if (function1A != null) {
            function1A.invoke(state);
        }
        int[] iArr = {overlayTexId};
        for (m97 m97Var : plan.a()) {
            if (Intrinsics.areEqual(m97Var, m97.a.a)) {
                drawers.b().invoke(state);
            } else if (Intrinsics.areEqual(m97Var, m97.b.a)) {
                v97 v97Var = v97.a;
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(1, 771);
                try {
                    drawers.c().invoke(state);
                } finally {
                    GLES20.glDisable(3042);
                }
            } else {
                if (!(m97Var instanceof m97.OverlayBand)) {
                    throw new NoWhenBranchMatchedException();
                }
                m97.OverlayBand overlayBand = (m97.OverlayBand) m97Var;
                Bitmap bitmapInvoke = overlayBitmapFor.invoke(overlayBand.getSlot());
                int i = b.$EnumSwitchMapping$0[overlayBand.getSlot().ordinal()];
                if (i == 1) {
                    v97.a.r(state, bitmapInvoke, iArr);
                } else {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    v97.a.q(state, bitmapInvoke, iArr);
                }
            }
        }
        xa7.a.H();
        return iArr[0];
    }

    public final int b(@NotNull qa7 state, @NotNull ExportComposePlan plan, int overlayTexId, @NotNull StageDrawers drawers, @NotNull Function1<? super ExportOverlayBandSlot, Bitmap> overlayBitmapFor) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(drawers, "drawers");
        Intrinsics.checkNotNullParameter(overlayBitmapFor, "overlayBitmapFor");
        return a(state, plan, overlayTexId, drawers, overlayBitmapFor);
    }
}
