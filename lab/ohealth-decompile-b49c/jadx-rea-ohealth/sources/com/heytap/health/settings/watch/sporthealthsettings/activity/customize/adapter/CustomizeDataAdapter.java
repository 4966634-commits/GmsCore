package com.heytap.health.settings.watch.sporthealthsettings.activity.customize.adapter;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.device_settings.impl.R$id;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.device_settings.impl.R$plurals;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeDataBean;
import com.oplus.aiunit.vision.ch4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class CustomizeDataAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public a j;
    public boolean k;
    public int l;
    public int m;
    public List<CustomizeDataBean> i = Collections.synchronizedList(new ArrayList());
    public int n = 1;

    public class CommonHolder extends RecyclerView.ViewHolder {
        public final ImageView i;
        public final TextView j;
        public String k;
        public String l;
        public String m;
        public AnimatorSet n;
        public AnimatorSet o;

        public CommonHolder(@NonNull View view) {
            super(view);
            this.k = "elevation";
            this.l = "scaleX";
            this.m = "scaleY";
            this.j = (TextView) view.findViewById(R$id.tv_customizedata_item_name);
            ImageView imageView = (ImageView) view.findViewById(R$id.iv_customizedata_item_add_delete);
            this.i = imageView;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.wg4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.i.N(view2);
                }
            });
            ((ImageView) view.findViewById(R$id.iv_customizedata_item_move)).setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.xg4
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.i.O(view2, motionEvent);
                }
            });
            K();
        }

        private void K() {
            M();
            L();
        }

        private void L() {
            this.o = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.itemView, this.l, 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.itemView, this.m, 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.itemView, this.k, 16.0f, 0.0f);
            this.o.setDuration(400L);
            this.o.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            this.o.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        }

        private void M() {
            this.n = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.itemView, this.k, 0.0f, 16.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.itemView, this.l, 1.0f, 1.1f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.itemView, this.m, 1.0f, 1.1f);
            objectAnimatorOfFloat3.setDuration(300L);
            objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            this.n.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void N(View view) {
            int size;
            CustomizeDataAdapter customizeDataAdapter = CustomizeDataAdapter.this;
            if (customizeDataAdapter.k) {
                return;
            }
            customizeDataAdapter.k = true;
            int adapterPosition = getAdapterPosition();
            CustomizeDataBean customizeDataBean = CustomizeDataAdapter.this.i.get(adapterPosition);
            if (customizeDataBean.isAdd()) {
                size = CustomizeDataAdapter.this.i.size() - 1;
            } else {
                Iterator<CustomizeDataBean> it = CustomizeDataAdapter.this.i.iterator();
                size = 0;
                while (it.hasNext() && !it.next().isTipType()) {
                    size++;
                }
            }
            if (CustomizeDataAdapter.this.x(adapterPosition, size, false)) {
                CustomizeDataAdapter.this.i.add(size, CustomizeDataAdapter.this.i.remove(adapterPosition));
                CustomizeDataAdapter.this.notifyItemMoved(adapterPosition, size);
                CustomizeDataAdapter.this.w(this, customizeDataBean);
                CustomizeDataAdapter.this.j.Z8();
            }
            CustomizeDataAdapter.this.k = false;
        }

        public final /* synthetic */ boolean O(View view, MotionEvent motionEvent) {
            if (CustomizeDataAdapter.this.j == null) {
                return false;
            }
            if (motionEvent.getAction() != 0) {
                return true;
            }
            CustomizeDataAdapter.this.j.b(this);
            return true;
        }

        public void P() {
            f2b.c("CustomizeDataAdapter", "onItemDrop");
            AnimatorSet animatorSet = this.n;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.n.end();
            }
            this.o.start();
            a aVar = CustomizeDataAdapter.this.j;
            if (aVar != null) {
                aVar.Z8();
            }
        }

        public void Q() {
            f2b.c("CustomizeDataAdapter", "onItemSelected");
            AnimatorSet animatorSet = this.o;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.o.end();
            }
            this.n.start();
        }
    }

    public static class TipHolder extends RecyclerView.ViewHolder {
        public final TextView i;

        public TipHolder(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_customizedata_item_tip);
        }
    }

    public interface a {
        void Z8();

        void b(RecyclerView.ViewHolder viewHolder);
    }

    public CustomizeDataAdapter(a aVar, int i) {
        this.j = aVar;
        this.m = i;
        f2b.c("CustomizeDataAdapter", "CustomizeDataAdapter-->mMaxAdd:" + this.m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.i.get(i).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == -1) {
            ((TipHolder) viewHolder).i.setText(this.i.get(i).getName());
            return;
        }
        CommonHolder commonHolder = (CommonHolder) viewHolder;
        CustomizeDataBean customizeDataBean = this.i.get(i);
        String name = customizeDataBean.getName();
        if (ch4.m(name)) {
            name = ch4.e(-1).get(Integer.valueOf(customizeDataBean.getType()));
        }
        commonHolder.j.setText(name);
        w(commonHolder, customizeDataBean);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i == -1 ? new TipHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_customizedata_item_tip, viewGroup, false)) : new CommonHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_customizedata_item, viewGroup, false));
    }

    public List<CustomizeDataBean> t() {
        return this.i;
    }

    public void u(List<CustomizeDataBean> list) {
        this.l = 0;
        Iterator<CustomizeDataBean> it = list.iterator();
        while (it.hasNext() && it.next().isAdd()) {
            this.l++;
        }
        this.i = list;
        notifyDataSetChanged();
    }

    public boolean v(int i, int i2, RecyclerView.ViewHolder viewHolder) {
        boolean zX = x(i, i2, true);
        if (zX) {
            Collections.swap(this.i, i, i2);
            notifyItemMoved(i, i2);
            if (viewHolder instanceof CommonHolder) {
                w((CommonHolder) viewHolder, this.i.get(i2));
            }
        }
        return zX;
    }

    public final void w(CommonHolder commonHolder, CustomizeDataBean customizeDataBean) {
        if (customizeDataBean.isAdd()) {
            commonHolder.i.setImageResource(R$drawable.settings_customize_vector_delete);
        } else {
            commonHolder.i.setImageResource(R$drawable.settings_customize_vector_add);
        }
    }

    public boolean x(int i, int i2, boolean z) {
        if (z && Math.abs(i - i2) > 1) {
            return false;
        }
        Iterator<CustomizeDataBean> it = this.i.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = 0;
                break;
            }
            if (it.next().isTipType()) {
                break;
            }
            i3++;
        }
        f2b.c("CustomizeDataAdapter", "verifyAndFixData()-->mAddCount:" + this.l + "    tipIndex:" + i3 + "    toPosition:" + i2 + "    fromPosition:" + i);
        if (i > i3 && i2 > i3) {
            return true;
        }
        if (i < i3 && i2 < i3) {
            return true;
        }
        if (i2 == i3) {
            if (i < i3) {
                int i4 = this.l;
                if (i4 - 1 < this.n) {
                    Resources resources = BaseApplication.a().getResources();
                    int i5 = R$plurals.settings_customize_sport_min_data_new;
                    int i6 = this.n;
                    iin.e(String.format(resources.getQuantityString(i5, i6, Integer.valueOf(i6)), new Object[0]));
                    return false;
                }
                this.l = i4 - 1;
                t().get(i).setAdd(false);
            } else {
                int i7 = this.l;
                if (i7 + 1 > this.m) {
                    Resources resources2 = BaseApplication.a().getResources();
                    int i8 = R$plurals.settings_customize_sport_max_data_new;
                    int i9 = this.m;
                    iin.e(String.format(resources2.getQuantityString(i8, i9, Integer.valueOf(i9)), new Object[0]));
                    return false;
                }
                this.l = i7 + 1;
                t().get(i).setAdd(true);
            }
        } else if (i2 < i3) {
            int i10 = this.l;
            if (i10 + 1 > this.m) {
                Resources resources3 = BaseApplication.a().getResources();
                int i11 = R$plurals.settings_customize_sport_max_data_new;
                int i12 = this.m;
                iin.e(String.format(resources3.getQuantityString(i11, i12, Integer.valueOf(i12)), new Object[0]));
                return false;
            }
            this.l = i10 + 1;
            t().get(i).setAdd(true);
        } else {
            int i13 = this.l;
            if (i13 - 1 < this.n) {
                Resources resources4 = BaseApplication.a().getResources();
                int i14 = R$plurals.settings_customize_sport_min_data_new;
                int i15 = this.n;
                iin.e(String.format(resources4.getQuantityString(i14, i15, Integer.valueOf(i15)), new Object[0]));
                return false;
            }
            this.l = i13 - 1;
            t().get(i).setAdd(false);
        }
        return true;
    }
}
