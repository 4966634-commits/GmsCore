package com.heytap.health.settings.watch.tile;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.wear.companion.tiles.Tile;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.settings.watch.tile.TileAdapter;
import com.oplus.aiunit.vision.aha;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.laq;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016JI\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u001fJ!\u0010 \u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001cH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\"H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00142\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00142\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u00103\u001a\u0004\b4\u00105R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u00106\u001a\u0004\b7\u00108R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020>8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010?¨\u0006A"}, d2 = {"Lcom/heytap/health/settings/watch/tile/a;", "Lcom/oplus/aiunit/vision/aha;", "Lcom/heytap/health/settings/watch/tile/TileAdapter;", "adapter", "", "Lcom/google/android/libraries/wear/companion/tiles/Tile;", "data", "Lcom/oplus/aiunit/vision/laq;", "onViewChangedCompleteCallBack", "<init>", "(Lcom/heytap/health/settings/watch/tile/TileAdapter;Ljava/util/List;Lcom/oplus/aiunit/vision/laq;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", TypedValues.AttributesType.S_TARGET, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "holder", "", "d", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "Landroid/graphics/Canvas;", "c", "", "dX", "dY", "", "actionState", "isCurrentlyActive", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FFIZ)V", "b", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Lcom/heytap/health/settings/watch/tile/TileAdapter$ActiveHolder;", "j", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/heytap/health/settings/watch/tile/TileAdapter$ActiveHolder;Lcom/heytap/health/settings/watch/tile/TileAdapter$ActiveHolder;)V", "fromPosition", "toPosition", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(II)V", CityBean.POS, "f", "(I)I", "e", "(Lcom/heytap/health/settings/watch/tile/TileAdapter$ActiveHolder;)I", "Landroid/view/View;", "view", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/view/View;)V", "g", "Lcom/heytap/health/settings/watch/tile/TileAdapter;", "getAdapter", "()Lcom/heytap/health/settings/watch/tile/TileAdapter;", "Ljava/util/List;", "getData", "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/laq;", "getOnViewChangedCompleteCallBack", "()Lcom/oplus/aiunit/vision/laq;", "setOnViewChangedCompleteCallBack", "(Lcom/oplus/aiunit/vision/laq;)V", "", "Ljava/lang/String;", "TAG", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class a implements aha {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TileAdapter adapter;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Tile> data;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public laq onViewChangedCompleteCallBack;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull TileAdapter adapter, @NotNull List<? extends Tile> data, @NotNull laq onViewChangedCompleteCallBack) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onViewChangedCompleteCallBack, "onViewChangedCompleteCallBack");
        this.adapter = adapter;
        this.data = data;
        this.onViewChangedCompleteCallBack = onViewChangedCompleteCallBack;
        this.TAG = "CardSwapManager";
    }

    @Override // com.oplus.aiunit.vision.aha
    public boolean a(@Nullable RecyclerView recyclerView, @NotNull RecyclerView.ViewHolder viewHolder, @NotNull RecyclerView.ViewHolder target) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(target, "target");
        if (recyclerView == null) {
            return false;
        }
        j(recyclerView, (TileAdapter.ActiveHolder) viewHolder, (TileAdapter.ActiveHolder) target);
        return true;
    }

    @Override // com.oplus.aiunit.vision.aha
    public void b(@Nullable RecyclerView.ViewHolder viewHolder, int actionState) {
        if (actionState != 2 || viewHolder == null) {
            return;
        }
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        g(itemView);
    }

    @Override // com.oplus.aiunit.vision.aha
    public void c(@NotNull Canvas c, @NotNull RecyclerView recyclerView, @Nullable RecyclerView.ViewHolder viewHolder, float dX, float dY, int actionState, boolean isCurrentlyActive) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // com.oplus.aiunit.vision.aha
    public void d(@Nullable RecyclerView recyclerView, @Nullable RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNull(holder);
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        h(itemView);
        int layoutPosition = holder.getLayoutPosition();
        this.onViewChangedCompleteCallBack.L9(this.data.get(layoutPosition), layoutPosition);
        f2b.c(this.TAG, " onViewHolderAniEnd layoutPosition：" + layoutPosition + " data : " + this.data.get(layoutPosition));
    }

    public final int e(TileAdapter.ActiveHolder target) {
        return Math.min(target.getAdapterPosition(), this.adapter.u().size() - 1);
    }

    public final int f(int pos) {
        return Math.min(this.data.size() - 1, Math.max(pos, 0));
    }

    public final void g(View view) {
        ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("elevation", 0.0f, 15.0f), PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.1f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.1f)).setDuration(233L).start();
    }

    public final void h(View view) {
        ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("elevation", 15.0f, 0.0f), PropertyValuesHolder.ofFloat("scaleX", 1.1f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.1f, 1.0f)).setDuration(233L).start();
    }

    public final void i(int fromPosition, int toPosition) {
        f2b.c(this.TAG, "=== swapCard === ");
        int iF = f(fromPosition);
        int iF2 = f(toPosition);
        if (iF == iF2) {
            return;
        }
        try {
            f2b.c(this.TAG, "fromPos:" + iF + ",toPos:" + iF2);
            if (iF > iF2) {
                int i = iF2 + 1;
                if (i <= iF) {
                    int i2 = iF;
                    while (true) {
                        int i3 = i2 - 1;
                        f2b.c(this.TAG, "swap:" + i2 + ",toPos:" + i3);
                        Collections.swap(this.data, i2, i3);
                        if (i2 == i) {
                            break;
                        } else {
                            i2--;
                        }
                    }
                }
            } else {
                int i4 = iF;
                while (i4 < iF2) {
                    int i5 = i4 + 1;
                    Collections.swap(this.data, i4, i5);
                    i4 = i5;
                }
            }
            this.adapter.notifyItemMoved(iF, iF2);
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public final void j(RecyclerView recyclerView, TileAdapter.ActiveHolder viewHolder, TileAdapter.ActiveHolder target) {
        int adapterPosition = viewHolder.getAdapterPosition();
        int iE = e(target);
        f2b.c(this.TAG, "final swap position:" + adapterPosition + ",toPos:" + iE);
        i(adapterPosition, iE);
    }
}
