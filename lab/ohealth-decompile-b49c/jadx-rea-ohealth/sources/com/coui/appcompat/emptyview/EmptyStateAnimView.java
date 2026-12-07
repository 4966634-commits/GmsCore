package com.coui.appcompat.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import com.oplus.aiunit.vision.cc2;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\rR*\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/coui/appcompat/emptyview/EmptyStateAnimView;", "Lcom/oplus/anim/EffectiveAnimationView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/util/Size;", "value", "z", "Landroid/util/Size;", "getAnimSize", "()Landroid/util/Size;", "setAnimSize", "(Landroid/util/Size;)V", "animSize", "coui-support-emptyview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmptyStateAnimView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmptyStateAnimView.kt\ncom/coui/appcompat/emptyview/EmptyStateAnimView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,47:1\n275#2,2:48\n*S KotlinDebug\n*F\n+ 1 EmptyStateAnimView.kt\ncom/coui/appcompat/emptyview/EmptyStateAnimView\n*L\n37#1:48,2\n*E\n"})
/* loaded from: classes9.dex */
public final class EmptyStateAnimView extends EffectiveAnimationView {

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public Size animSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyStateAnimView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        cc2.c(this, false);
        this.animSize = new Size(0, 0);
    }

    @NotNull
    public final Size getAnimSize() {
        return this.animSize;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(this.animSize.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.animSize.getHeight(), 1073741824));
    }

    public final void setAnimSize(@NotNull Size value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.animSize = value;
        setVisibility(value.getWidth() == 0 || value.getHeight() == 0 ? 4 : 0);
    }
}
