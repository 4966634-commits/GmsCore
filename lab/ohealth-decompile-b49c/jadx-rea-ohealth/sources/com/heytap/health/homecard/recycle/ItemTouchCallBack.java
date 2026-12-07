package com.heytap.health.homecard.recycle;

import android.graphics.Canvas;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.homecard.viewholder.HomeCardViewHolder;
import com.oplus.aiunit.vision.bha;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pqc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class ItemTouchCallBack extends ItemTouchHelper.Callback {
    public List<bha> a = new ArrayList();

    public void a(bha bhaVar) {
        this.a.clear();
        this.a.add(bhaVar);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public RecyclerView.ViewHolder chooseDropTarget(@NonNull RecyclerView.ViewHolder viewHolder, @NonNull List<RecyclerView.ViewHolder> list, int i, int i2) {
        return super.chooseDropTarget(viewHolder, list, i, i2);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void clearView(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        f2b.c("ItemTouchCallBack", "=== clearView:" + viewHolder.getAdapterPosition());
        List<bha> list = this.a;
        if (list != null && list.size() > 0) {
            Iterator<bha> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().d(recyclerView, viewHolder);
            }
        }
        super.clearView(recyclerView, viewHolder);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public long getAnimationDuration(@NonNull RecyclerView recyclerView, int i, float f, float f2) {
        return super.getAnimationDuration(recyclerView, i, f, f2);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getBoundingBoxMargin() {
        return super.getBoundingBoxMargin();
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getMoveThreshold(@NonNull RecyclerView.ViewHolder viewHolder) {
        return super.getMoveThreshold(viewHolder);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        return recyclerView.getLayoutManager() instanceof GridLayoutManager ? ItemTouchHelper.Callback.makeMovementFlags(15, 0) : ItemTouchHelper.Callback.makeFlag(1, 3);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getSwipeEscapeVelocity(float f) {
        return super.getSwipeEscapeVelocity(f);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getSwipeThreshold(@NonNull RecyclerView.ViewHolder viewHolder) {
        return super.getSwipeThreshold(viewHolder);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getSwipeVelocityThreshold(float f) {
        return super.getSwipeVelocityThreshold(f);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int interpolateOutOfBoundsScroll(@NonNull RecyclerView recyclerView, int i, int i2, int i3, long j) {
        return super.interpolateOutOfBoundsScroll(recyclerView, i, i2, i3, j);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return super.isItemViewSwipeEnabled();
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isLongPressDragEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onChildDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("##### onChildDrawOver:");
        boolean z2 = z;
        sb.append(z2);
        sb.append(" ####,dx:");
        sb.append(f);
        sb.append(",dy:");
        sb.append(f2);
        f2b.c("ItemTouchCallBack", sb.toString());
        List<bha> list = this.a;
        if (list != null && list.size() > 0) {
            Iterator<bha> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().c(canvas, recyclerView, viewHolder, f, f2, i, z2);
                z2 = z;
            }
        }
        super.onChildDrawOver(canvas, recyclerView, viewHolder, f, f2, i, z);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
        f2b.c("ItemTouchCallBackyyy", "onMove");
        List<bha> list = this.a;
        if (list == null || list.size() <= 0) {
            f2b.g("ItemTouchCallBack", "ItemTouchEventCallBack == null,can not recieve move event");
            return false;
        }
        Iterator<bha> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(recyclerView, viewHolder, viewHolder2);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSelectedChanged(@Nullable RecyclerView.ViewHolder viewHolder, int i) {
        f2b.c("ItemTouchCallBack", "onSelectedChanged actionState is " + i);
        List<bha> list = this.a;
        if (list != null && list.size() > 0) {
            Iterator<bha> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b(viewHolder, i);
            }
        }
        super.onSelectedChanged(viewHolder, i);
        if (viewHolder == null || !(viewHolder instanceof HomeCardViewHolder)) {
            return;
        }
        if (((HomeCardViewHolder) viewHolder).G().followed) {
            pqc.a().a("moduleid", 1).a("position1", Integer.valueOf(viewHolder.getAdapterPosition())).b();
        } else {
            pqc.a().a("moduleid", 2).a("position1", Integer.valueOf(viewHolder.getAdapterPosition() - 2)).b();
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        f2b.c("ItemTouchCallBack", "onSwiped");
    }
}
