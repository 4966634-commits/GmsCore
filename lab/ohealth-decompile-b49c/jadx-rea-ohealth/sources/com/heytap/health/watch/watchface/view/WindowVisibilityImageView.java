package com.heytap.health.watch.watchface.view;

import android.content.Context;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rR?\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watch/watchface/view/WindowVisibilityImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "visibility", "onWindowVisibilityChanged", "(I)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "visible", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "getOnWindowVisibilityChange", "()Lkotlin/jvm/functions/Function1;", "setOnWindowVisibilityChange", "(Lkotlin/jvm/functions/Function1;)V", "onWindowVisibilityChange", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WindowVisibilityImageView extends AppCompatImageView {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Boolean, Unit> onWindowVisibilityChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowVisibilityImageView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnWindowVisibilityChange() {
        return this.onWindowVisibilityChange;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Function1<? super Boolean, Unit> function1 = this.onWindowVisibilityChange;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(getWindowVisibility() == 0));
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        Function1<? super Boolean, Unit> function1 = this.onWindowVisibilityChange;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        Function1<? super Boolean, Unit> function1 = this.onWindowVisibilityChange;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(visibility == 0));
        }
    }

    public final void setOnWindowVisibilityChange(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onWindowVisibilityChange = function1;
    }
}
