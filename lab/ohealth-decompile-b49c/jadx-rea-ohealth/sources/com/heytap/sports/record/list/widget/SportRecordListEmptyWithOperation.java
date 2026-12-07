package com.heytap.sports.record.list.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0011R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/sports/record/list/widget/SportRecordListEmptyWithOperation;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mTrainType", "", "c", "(Landroid/content/Context;I)V", "onDetachedFromWindow", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "Landroidx/core/widget/NestedScrollView;", "j", "Landroidx/core/widget/NestedScrollView;", "scrollListenerView", "", "k", "Ljava/lang/String;", "cardCode", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportRecordListEmptyWithOperation extends LinearLayout {

    /* renamed from: i, reason: from kotlin metadata */
    public int mTrainType;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public NestedScrollView scrollListenerView;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String cardCode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SportRecordListEmptyWithOperation(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(Context context) {
        b();
        View viewFindViewById = findViewById(R$id.view_fit_multitylayout_empt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
        constraintLayout.setVisibility(0);
        NestedScrollView nestedScrollView = this.scrollListenerView;
        ViewGroup.LayoutParams layoutParams = nestedScrollView != null ? nestedScrollView.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = -1;
        }
        constraintLayout.setPadding(0, 0, 0, 0);
        NestedScrollView nestedScrollView2 = this.scrollListenerView;
        if (nestedScrollView2 != null) {
            nestedScrollView2.setLayoutParams(layoutParams);
        }
    }

    public final void b() {
        int i = this.mTrainType;
        if (i == -2) {
            this.cardCode = "00";
            return;
        }
        if (i == 107) {
            this.cardCode = "04";
            return;
        }
        switch (i) {
            case 100:
                this.cardCode = "01";
                break;
            case 101:
                this.cardCode = "02";
                break;
            case 102:
                this.cardCode = "05";
                break;
            case 103:
                this.cardCode = "03";
                break;
            case 104:
                this.cardCode = "06";
                break;
        }
    }

    public final void c(@NotNull Context context, int mTrainType) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTrainType = mTrainType;
        f2b.c("FitHistoryEmptyWithOperation", "mTrainType = " + mTrainType);
        a(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SportRecordListEmptyWithOperation(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListEmptyWithOperation(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTrainType = -2;
        this.cardCode = "00";
        View.inflate(getContext(), R$layout.sports_his_empty_with_operation, this);
        this.scrollListenerView = (NestedScrollView) findViewById(R$id.scroll_empty_operation);
        f2b.c("FitHistoryEmptyWithOperation", " begin ");
    }
}
