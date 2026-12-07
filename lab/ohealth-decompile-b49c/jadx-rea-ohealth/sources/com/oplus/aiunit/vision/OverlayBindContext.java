package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b%\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\u001f\u0010'R%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/gyd;", "", "Lcom/oplus/aiunit/vision/lyd;", "build", "Landroid/content/Context;", "context", "", "hostWidth", "hostHeight", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;", "callbacks", "Lkotlin/Function1;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "Landroid/graphics/Typeface;", "resolveTypeface", "", "", "topOverlayKeys", "<init>", "(Lcom/oplus/aiunit/vision/lyd;Landroid/content/Context;IILcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;Lkotlin/jvm/functions/Function1;Ljava/util/Set;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/lyd;", "()Lcom/oplus/aiunit/vision/lyd;", "b", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "I", "e", "d", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;", "f", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "g", "Ljava/util/Set;", "()Ljava/util/Set;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.gyd, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class OverlayBindContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final OverlayBuildContext build;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Context context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int hostWidth;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int hostHeight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplatePackExportOverlayBinder.a callbacks;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<TemplateTopOverlayData, Typeface> resolveTypeface;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Set<String> topOverlayKeys;

    /* JADX WARN: Multi-variable type inference failed */
    public OverlayBindContext(@NotNull OverlayBuildContext build, @NotNull Context context, int i, int i2, @NotNull TemplatePackExportOverlayBinder.a callbacks, @NotNull Function1<? super TemplateTopOverlayData, ? extends Typeface> resolveTypeface, @Nullable Set<String> set) {
        Intrinsics.checkNotNullParameter(build, "build");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(resolveTypeface, "resolveTypeface");
        this.build = build;
        this.context = context;
        this.hostWidth = i;
        this.hostHeight = i2;
        this.callbacks = callbacks;
        this.resolveTypeface = resolveTypeface;
        this.topOverlayKeys = set;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final OverlayBuildContext getBuild() {
        return this.build;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TemplatePackExportOverlayBinder.a getCallbacks() {
        return this.callbacks;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* renamed from: d, reason: from getter */
    public final int getHostHeight() {
        return this.hostHeight;
    }

    /* renamed from: e, reason: from getter */
    public final int getHostWidth() {
        return this.hostWidth;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverlayBindContext)) {
            return false;
        }
        OverlayBindContext overlayBindContext = (OverlayBindContext) other;
        return Intrinsics.areEqual(this.build, overlayBindContext.build) && Intrinsics.areEqual(this.context, overlayBindContext.context) && this.hostWidth == overlayBindContext.hostWidth && this.hostHeight == overlayBindContext.hostHeight && Intrinsics.areEqual(this.callbacks, overlayBindContext.callbacks) && Intrinsics.areEqual(this.resolveTypeface, overlayBindContext.resolveTypeface) && Intrinsics.areEqual(this.topOverlayKeys, overlayBindContext.topOverlayKeys);
    }

    @NotNull
    public final Function1<TemplateTopOverlayData, Typeface> f() {
        return this.resolveTypeface;
    }

    @Nullable
    public final Set<String> g() {
        return this.topOverlayKeys;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.build.hashCode() * 31) + this.context.hashCode()) * 31) + Integer.hashCode(this.hostWidth)) * 31) + Integer.hashCode(this.hostHeight)) * 31) + this.callbacks.hashCode()) * 31) + this.resolveTypeface.hashCode()) * 31;
        Set<String> set = this.topOverlayKeys;
        return iHashCode + (set == null ? 0 : set.hashCode());
    }

    @NotNull
    public String toString() {
        return "OverlayBindContext(build=" + this.build + ", context=" + this.context + ", hostWidth=" + this.hostWidth + ", hostHeight=" + this.hostHeight + ", callbacks=" + this.callbacks + ", resolveTypeface=" + this.resolveTypeface + ", topOverlayKeys=" + this.topOverlayKeys + ")";
    }

    public /* synthetic */ OverlayBindContext(OverlayBuildContext overlayBuildContext, Context context, int i, int i2, TemplatePackExportOverlayBinder.a aVar, Function1 function1, Set set, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(overlayBuildContext, context, i, i2, aVar, function1, (i3 & 64) != 0 ? null : set);
    }
}
