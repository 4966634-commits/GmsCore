package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B\u009a\u0001\u00126\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0002\u0012K\u0010\u000e\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cRG\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\\\u0010\u000e\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001d\u0010\"R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/mqo;", "", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "position", "Lcom/oplus/aiunit/vision/oqo;", "plan", "", "markDeferredPreviewRefresh", "Lkotlin/Function3;", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "deferOffscreenPreviewRefresh", "Lkotlin/Function0;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "resolveStaticRecreateTrackMode", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function2;", "b", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "c", "Lkotlin/jvm/functions/Function0;", "getResolveStaticRecreateTrackMode", "()Lkotlin/jvm/functions/Function0;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mqo, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class VpPreviewRefreshCallbacks {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<Integer, VpRefreshPlan, Unit> markDeferredPreviewRefresh;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function3<Integer, TemplatePreviewFrame, VpRefreshPlan, Unit> deferOffscreenPreviewRefresh;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<VpBindMode> resolveStaticRecreateTrackMode;

    /* JADX WARN: Multi-variable type inference failed */
    public VpPreviewRefreshCallbacks(@NotNull Function2<? super Integer, ? super VpRefreshPlan, Unit> markDeferredPreviewRefresh, @NotNull Function3<? super Integer, ? super TemplatePreviewFrame, ? super VpRefreshPlan, Unit> deferOffscreenPreviewRefresh, @NotNull Function0<? extends VpBindMode> resolveStaticRecreateTrackMode) {
        Intrinsics.checkNotNullParameter(markDeferredPreviewRefresh, "markDeferredPreviewRefresh");
        Intrinsics.checkNotNullParameter(deferOffscreenPreviewRefresh, "deferOffscreenPreviewRefresh");
        Intrinsics.checkNotNullParameter(resolveStaticRecreateTrackMode, "resolveStaticRecreateTrackMode");
        this.markDeferredPreviewRefresh = markDeferredPreviewRefresh;
        this.deferOffscreenPreviewRefresh = deferOffscreenPreviewRefresh;
        this.resolveStaticRecreateTrackMode = resolveStaticRecreateTrackMode;
    }

    @NotNull
    public final Function3<Integer, TemplatePreviewFrame, VpRefreshPlan, Unit> a() {
        return this.deferOffscreenPreviewRefresh;
    }

    @NotNull
    public final Function2<Integer, VpRefreshPlan, Unit> b() {
        return this.markDeferredPreviewRefresh;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VpPreviewRefreshCallbacks)) {
            return false;
        }
        VpPreviewRefreshCallbacks vpPreviewRefreshCallbacks = (VpPreviewRefreshCallbacks) other;
        return Intrinsics.areEqual(this.markDeferredPreviewRefresh, vpPreviewRefreshCallbacks.markDeferredPreviewRefresh) && Intrinsics.areEqual(this.deferOffscreenPreviewRefresh, vpPreviewRefreshCallbacks.deferOffscreenPreviewRefresh) && Intrinsics.areEqual(this.resolveStaticRecreateTrackMode, vpPreviewRefreshCallbacks.resolveStaticRecreateTrackMode);
    }

    public int hashCode() {
        return (((this.markDeferredPreviewRefresh.hashCode() * 31) + this.deferOffscreenPreviewRefresh.hashCode()) * 31) + this.resolveStaticRecreateTrackMode.hashCode();
    }

    @NotNull
    public String toString() {
        return "VpPreviewRefreshCallbacks(markDeferredPreviewRefresh=" + this.markDeferredPreviewRefresh + ", deferOffscreenPreviewRefresh=" + this.deferOffscreenPreviewRefresh + ", resolveStaticRecreateTrackMode=" + this.resolveStaticRecreateTrackMode + ")";
    }
}
