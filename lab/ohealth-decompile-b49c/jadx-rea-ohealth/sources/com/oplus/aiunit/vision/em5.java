package com.oplus.aiunit.vision;

import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/em5;", "", "Lcom/oplus/aiunit/vision/nm5;", "registry", "Lkotlin/Function1;", "Landroid/view/View;", "", "onBoundSurfaceRemove", "Lkotlin/Function0;", "onNotifyChanged", "<init>", "(Lcom/oplus/aiunit/vision/nm5;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Lcom/oplus/aiunit/vision/fm5;", TtmlNode.ANNOTATION_POSITION_BEFORE, "b", "(Lcom/oplus/aiunit/vision/fm5;)V", "d", "", "c", "(Lcom/oplus/aiunit/vision/fm5;Lcom/oplus/aiunit/vision/fm5;)Z", "Lcom/oplus/aiunit/vision/nm5;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/collections/ArrayDeque;", "Lkotlin/collections/ArrayDeque;", "undoStack", "e", "redoStack", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class em5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final nm5 registry;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<View, Unit> onBoundSurfaceRemove;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onNotifyChanged;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<DepthOverlayEditSnapshot> undoStack;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<DepthOverlayEditSnapshot> redoStack;

    /* JADX WARN: Multi-variable type inference failed */
    public em5(@NotNull nm5 registry, @NotNull Function1<? super View, Unit> onBoundSurfaceRemove, @NotNull Function0<Unit> onNotifyChanged) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(onBoundSurfaceRemove, "onBoundSurfaceRemove");
        Intrinsics.checkNotNullParameter(onNotifyChanged, "onNotifyChanged");
        this.registry = registry;
        this.onBoundSurfaceRemove = onBoundSurfaceRemove;
        this.onNotifyChanged = onNotifyChanged;
        this.undoStack = new ArrayDeque<>();
        this.redoStack = new ArrayDeque<>();
    }

    public final void a() {
        this.undoStack.clear();
        this.redoStack.clear();
        this.onNotifyChanged.invoke();
    }

    public final void b(@NotNull DepthOverlayEditSnapshot before) {
        Intrinsics.checkNotNullParameter(before, "before");
        if (c(before, this.registry.c())) {
            return;
        }
        this.undoStack.addLast(before);
        this.redoStack.clear();
        d();
        this.onNotifyChanged.invoke();
    }

    public final boolean c(DepthOverlayEditSnapshot a, DepthOverlayEditSnapshot b) {
        if (!Intrinsics.areEqual(a.a(), b.a()) || !Intrinsics.areEqual(a.b(), b.b()) || a.c().size() != b.c().size()) {
            return false;
        }
        for (Map.Entry<Long, DepthOverlaySlotStateRecord> entry : a.c().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            DepthOverlaySlotStateRecord value = entry.getValue();
            DepthOverlaySlotStateRecord depthOverlaySlotStateRecord = b.c().get(Long.valueOf(jLongValue));
            if (depthOverlaySlotStateRecord == null || !Intrinsics.areEqual(value, depthOverlaySlotStateRecord)) {
                return false;
            }
        }
        return true;
    }

    public final void d() {
        while (this.undoStack.size() > 80) {
            this.undoStack.removeFirst();
        }
    }
}
