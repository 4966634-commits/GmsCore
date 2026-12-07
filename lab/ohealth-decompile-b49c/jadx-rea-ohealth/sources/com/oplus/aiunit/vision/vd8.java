package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.watch.watchface.business.main.util.GirdItemDecoration;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.vd8;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/vd8;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class vd8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u0013\u001a\u00020\u000e\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014JG\u0010\u0017\u001a\u00020\u0016\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010&\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010#R\u0014\u0010'\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010#R\u0014\u0010(\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010#¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/vd8$a;", "", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroidx/recyclerview/widget/GridLayoutManager;", "manager", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "adapter", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/watch/watchface/business/main/util/GirdItemDecoration;", "e", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/recyclerview/widget/GridLayoutManager;Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroidx/recyclerview/widget/RecyclerView;)Lcom/heytap/health/watch/watchface/business/main/util/GirdItemDecoration;", "", TypedValues.CycleType.S_WAVE_OFFSET, "f", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/recyclerview/widget/GridLayoutManager;Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroidx/recyclerview/widget/RecyclerView;I)Lcom/heytap/health/watch/watchface/business/main/util/GirdItemDecoration;", "itemDecoration", "", "b", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/recyclerview/widget/GridLayoutManager;Lcom/heytap/health/watch/watchface/business/main/util/GirdItemDecoration;Landroidx/recyclerview/widget/RecyclerView$Adapter;I)V", "Landroid/content/Context;", "context", "leftRightPadding", "padCount", "", "d", "(Landroid/content/Context;III)F", "HORIZONTAL_PADDING", UserInfo.SEX_FEMALE, "VERTICAL_PADDING", "I", "PAD_COUNT_3", "PAD_COUNT_4", "PAD_COUNT_6", "PAD_COUNT_8", "CELL_WIDTH", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.vd8$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit c(GridLayoutManager gridLayoutManager, AppCompatActivity appCompatActivity, int i, GirdItemDecoration girdItemDecoration, RecyclerView.Adapter adapter, NearUIConfig.Status status) {
            Intrinsics.checkNotNullParameter(status, "status");
            if (status == NearUIConfig.Status.FOLD) {
                gridLayoutManager.setSpanCount(3);
                float fD = vd8.INSTANCE.d(appCompatActivity, 16, 3, i);
                girdItemDecoration.d(appCompatActivity, fD, 14.0f, -fD);
            } else {
                gridLayoutManager.setSpanCount(6);
                float fD2 = vd8.INSTANCE.d(appCompatActivity, 16, 6, i);
                girdItemDecoration.d(appCompatActivity, fD2, 14.0f, -fD2);
            }
            adapter.notifyDataSetChanged();
            return Unit.INSTANCE;
        }

        @JvmStatic
        public final <VH extends RecyclerView.ViewHolder> void b(@NotNull final AppCompatActivity activity, @NotNull final GridLayoutManager manager, @NotNull final GirdItemDecoration itemDecoration, @NotNull final RecyclerView.Adapter<VH> adapter, final int offset) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(itemDecoration, "itemDecoration");
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            com.heytap.health.base.resposiveui.config.a.m(activity).p().observe(activity, new b(new Function1() { // from class: com.oplus.aiunit.vision.ud8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return vd8.Companion.c(manager, activity, offset, itemDecoration, adapter, (NearUIConfig.Status) obj);
                }
            }));
        }

        @JvmStatic
        public final float d(@NotNull Context context, int leftRightPadding, int padCount, int offset) {
            Intrinsics.checkNotNullParameter(context, "context");
            return ((DensityUtil.px2dp(context, DensityUtil.getScreenWidth(context)) - (leftRightPadding * 2)) - ((offset + 100) * padCount)) / (padCount - 1);
        }

        @JvmStatic
        @NotNull
        public final <VH extends RecyclerView.ViewHolder> GirdItemDecoration e(@NotNull AppCompatActivity activity, @NotNull GridLayoutManager manager, @NotNull RecyclerView.Adapter<VH> adapter, @NotNull RecyclerView recyclerView) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            return f(activity, manager, adapter, recyclerView, 0);
        }

        @JvmStatic
        @NotNull
        public final <VH extends RecyclerView.ViewHolder> GirdItemDecoration f(@NotNull AppCompatActivity activity, @NotNull GridLayoutManager manager, @NotNull RecyclerView.Adapter<VH> adapter, @NotNull RecyclerView recyclerView, int offset) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            float fD = d(activity, 16, 3, offset);
            GirdItemDecoration girdItemDecoration = new GirdItemDecoration(activity, fD, 14.0f, -fD);
            girdItemDecoration.c(false);
            recyclerView.addItemDecoration(girdItemDecoration);
            b(activity, manager, girdItemDecoration, adapter, offset);
            return girdItemDecoration;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    @JvmStatic
    public static final <VH extends RecyclerView.ViewHolder> void a(@NotNull AppCompatActivity appCompatActivity, @NotNull GridLayoutManager gridLayoutManager, @NotNull GirdItemDecoration girdItemDecoration, @NotNull RecyclerView.Adapter<VH> adapter, int i) {
        INSTANCE.b(appCompatActivity, gridLayoutManager, girdItemDecoration, adapter, i);
    }

    @JvmStatic
    public static final float b(@NotNull Context context, int i, int i2, int i3) {
        return INSTANCE.d(context, i, i2, i3);
    }

    @JvmStatic
    @NotNull
    public static final <VH extends RecyclerView.ViewHolder> GirdItemDecoration c(@NotNull AppCompatActivity appCompatActivity, @NotNull GridLayoutManager gridLayoutManager, @NotNull RecyclerView.Adapter<VH> adapter, @NotNull RecyclerView recyclerView) {
        return INSTANCE.e(appCompatActivity, gridLayoutManager, adapter, recyclerView);
    }
}
