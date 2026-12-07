package com.heytap.health.healthbase.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.health_base.R$dimen;
import com.heytap.health.health_base.R$id;
import com.heytap.health.health_base.R$layout;
import com.heytap.health.health_base.R$styleable;
import com.heytap.health.healthbase.view.HealthBubbleView;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mp9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u001d\u0010\bJ/\u0010%\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020\u0011*\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0013\u0010*\u001a\u00020\u000e*\u00020'H\u0002¢\u0006\u0004\b*\u0010+R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010,R\u0016\u0010/\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010.R\u0016\u00105\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00101R\u0016\u00107\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u0010.R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/heytap/health/healthbase/view/HealthBubbleView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "", "changed", CmcdData.STREAM_TYPE_LIVE, "t", "r", "b", "onLayout", "(ZIIII)V", "Lcom/oplus/aiunit/vision/mp9;", "listener", "setOnBubbleClickListener", "(Lcom/oplus/aiunit/vision/mp9;)V", "e", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rootView", "Landroid/widget/TextView;", "textView", "Landroid/widget/LinearLayout;", "actionView", "actionView2", "d", "(Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;)V", "Landroid/view/View;", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/view/View;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/view/View;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "j", "Landroid/widget/TextView;", "tvTopTips", "k", "Landroid/widget/LinearLayout;", "layoutTopTips", "tvAction1", CmcdData.OBJECT_TYPE_MANIFEST, "layoutTopTips2", "n", "tvAction3", "o", "Lcom/oplus/aiunit/vision/mp9;", TtmlNode.TAG_P, "Z", "adjust", "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HealthBubbleView extends RelativeLayout {

    /* renamed from: i, reason: from kotlin metadata */
    public ConstraintLayout rootView;

    /* renamed from: j, reason: from kotlin metadata */
    public TextView tvTopTips;

    /* renamed from: k, reason: from kotlin metadata */
    public LinearLayout layoutTopTips;

    /* renamed from: l, reason: from kotlin metadata */
    public TextView tvAction1;

    /* renamed from: m, reason: from kotlin metadata */
    public LinearLayout layoutTopTips2;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView tvAction3;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public mp9 listener;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean adjust;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthBubbleView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.adjust = true;
        e(context, null);
    }

    public static final void f(HealthBubbleView healthBubbleView, View view) {
        mp9 mp9Var = healthBubbleView.listener;
        if (mp9Var != null) {
            mp9Var.a();
        }
    }

    public static final void g(HealthBubbleView healthBubbleView, View view) {
        mp9 mp9Var = healthBubbleView.listener;
        if (mp9Var != null) {
            mp9Var.a();
        }
    }

    public static final void j(View view) {
        view.requestLayout();
    }

    public final void d(ConstraintLayout rootView, TextView textView, LinearLayout actionView, LinearLayout actionView2) throws Resources.NotFoundException {
        int measuredWidth = rootView.getMeasuredWidth();
        if (textView.getMeasuredWidth() + actionView.getMeasuredWidth() > (measuredWidth - getResources().getDimensionPixelOffset(R$dimen.health_top_tip_text_margin_start)) - getResources().getDimensionPixelOffset(R$dimen.health_top_tip_text_margin_end)) {
            f2b.c("HealthBubbleView", "newline");
            actionView.setVisibility(8);
            actionView2.setVisibility(0);
        } else {
            actionView.setVisibility(0);
            actionView2.setVisibility(8);
        }
        i(this);
    }

    @SuppressLint({"CustomViewStyleable"})
    public final void e(Context context, AttributeSet attrs) {
        View.inflate(context, R$layout.health_common_bubble_tip_view, this);
        View viewFindViewById = findViewById(R$id.rootView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rootView = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.tv_top_tips);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvTopTips = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.layout_top_tips);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.layoutTopTips = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tv_action1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvAction1 = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.layout_top_tips2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.layoutTopTips2 = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.tv_action3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvAction3 = (TextView) viewFindViewById6;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.health_base_bubble_view);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.health_base_bubble_view_health_base_tipsText);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.health_base_bubble_view_health_base_actionTextOne);
        TextView textView = this.tvTopTips;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTopTips");
            textView = null;
        }
        textView.setText(string);
        TextView textView3 = this.tvAction1;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAction1");
            textView3 = null;
        }
        textView3.setText(string2);
        TextView textView4 = this.tvAction3;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAction3");
            textView4 = null;
        }
        textView4.setText(string2);
        TextView textView5 = this.tvAction1;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAction1");
            textView5 = null;
        }
        textView5.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ws8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthBubbleView.f(this.i, view);
            }
        });
        TextView textView6 = this.tvAction3;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAction3");
        } else {
            textView2 = textView6;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.xs8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthBubbleView.g(this.i, view);
            }
        });
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean h(View view) {
        if (view.isInLayout()) {
            return !view.isLayoutRequested();
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent.isLayoutRequested()) {
                return false;
            }
        }
        return true;
    }

    public final void i(final View view) {
        if (h(view)) {
            view.requestLayout();
        } else {
            view.post(new Runnable() { // from class: com.oplus.aiunit.vision.vs8
                @Override // java.lang.Runnable
                public final void run() {
                    HealthBubbleView.j(view);
                }
            });
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) throws Resources.NotFoundException {
        super.onLayout(changed, l, t, r, b);
        if (this.adjust) {
            ConstraintLayout constraintLayout = this.rootView;
            LinearLayout linearLayout = null;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                constraintLayout = null;
            }
            TextView textView = this.tvTopTips;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTopTips");
                textView = null;
            }
            LinearLayout linearLayout2 = this.layoutTopTips;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutTopTips");
                linearLayout2 = null;
            }
            LinearLayout linearLayout3 = this.layoutTopTips2;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutTopTips2");
            } else {
                linearLayout = linearLayout3;
            }
            d(constraintLayout, textView, linearLayout2, linearLayout);
            this.adjust = false;
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public final void setOnBubbleClickListener(@NotNull mp9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthBubbleView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.adjust = true;
        e(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthBubbleView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.adjust = true;
        e(context, attributeSet);
    }
}
