package com.example.firstproject.compose;

import android.content.Context;
import android.graphics.Canvas;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual_period.view.compose.multichoice.MultiChoiceDrawable;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/example/firstproject/compose/CtImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/heytap/health/menstrual_period/view/compose/multichoice/MultiChoiceDrawable$STATE;", "state", "setState", "(Lcom/heytap/health/menstrual_period/view/compose/multichoice/MultiChoiceDrawable$STATE;)V", "Lcom/heytap/health/menstrual_period/view/compose/multichoice/MultiChoiceDrawable;", ResourcesUtil.ResourceType.DRAWABLE, "setMultiDrawable", "(Lcom/heytap/health/menstrual_period/view/compose/multichoice/MultiChoiceDrawable;)V", "", "checked", "setChecked", "(Z)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/menstrual_period/view/compose/multichoice/MultiChoiceDrawable$STATE;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CtImageView extends AppCompatImageView {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public MultiChoiceDrawable.STATE state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CtImageView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.state = MultiChoiceDrawable.STATE.NORMAL;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    public final void setChecked(boolean checked) {
        if (checked) {
            setState(MultiChoiceDrawable.STATE.CHECKED);
        } else {
            setState(MultiChoiceDrawable.STATE.UNCHECKED);
        }
    }

    public final void setMultiDrawable(@NotNull MultiChoiceDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        setImageDrawable(drawable);
    }

    public final void setState(@NotNull MultiChoiceDrawable.STATE state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        invalidate();
    }
}
