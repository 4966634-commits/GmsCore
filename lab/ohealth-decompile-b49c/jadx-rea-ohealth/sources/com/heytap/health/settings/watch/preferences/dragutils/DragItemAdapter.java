package com.heytap.health.settings.watch.preferences.dragutils;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.heytap.health.band.R$string;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.ok6;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public class DragItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public d i;
    public List<ok6> j;
    public boolean k;
    public boolean l;

    public static class DescViewHolder extends RecyclerView.ViewHolder {
        public TextView i;

        public DescViewHolder(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_operation_guide);
        }
    }

    public static class GuideViewHolder extends RecyclerView.ViewHolder {
        public LottieAnimationView i;

        public GuideViewHolder(@NonNull View view) {
            super(view);
            this.i = (LottieAnimationView) view.findViewById(R$id.lottie_guide);
        }
    }

    public static class SettingViewHolder extends RecyclerView.ViewHolder {
        public COUICheckBox i;
        public TextView j;
        public ImageView k;
        public String l;
        public String m;
        public String n;
        public SoftReference<DragItemAdapter> o;
        public AnimatorSet p;
        public AnimatorSet q;

        public SettingViewHolder(@NonNull View view, DragItemAdapter dragItemAdapter) {
            super(view);
            this.l = "elevation";
            this.m = "scaleX";
            this.n = "scaleY";
            this.o = new SoftReference<>(dragItemAdapter);
            this.i = (COUICheckBox) view.findViewById(com.heytap.health.band.R$id.cb_theme);
            this.j = (TextView) view.findViewById(com.heytap.health.band.R$id.tv_name);
            this.k = (ImageView) view.findViewById(com.heytap.health.band.R$id.iv_icon_pull);
            H();
        }

        private void H() {
            J();
            I();
        }

        private void I() {
            this.q = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.itemView, this.m, 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.itemView, this.n, 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.itemView, this.l, 16.0f, 0.0f);
            this.q.setDuration(400L);
            this.q.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            this.q.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        }

        private void J() {
            this.p = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.itemView, this.l, 0.0f, 16.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.itemView, this.m, 1.0f, 1.1f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.itemView, this.n, 1.0f, 1.1f);
            objectAnimatorOfFloat3.setDuration(300L);
            objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            this.p.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat);
        }
    }

    public class a implements COUICheckBox.c {
        public final /* synthetic */ SettingViewHolder a;
        public final /* synthetic */ DragItemBean b;

        public a(SettingViewHolder settingViewHolder, DragItemBean dragItemBean) {
            this.a = settingViewHolder;
            this.b = dragItemBean;
        }

        @Override // com.coui.appcompat.checkbox.COUICheckBox.c
        public void a(COUICheckBox cOUICheckBox, int i) {
            if (cOUICheckBox.isPressed()) {
                if (DragItemAdapter.this.i != null && !DragItemAdapter.this.i.A1()) {
                    this.a.i.setState(this.b.getBooleanState() ? 2 : 0);
                    return;
                }
                boolean z = i == 2;
                this.b.setBooleanState(z);
                this.a.k.setVisibility(z ? 0 : 8);
                this.b.setBooleanState(z);
                if (DragItemAdapter.this.i != null) {
                    DragItemAdapter.this.i.u(DragItemAdapter.this.j);
                }
            }
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ DragItemBean i;
        public final /* synthetic */ SettingViewHolder j;

        public b(DragItemBean dragItemBean, SettingViewHolder settingViewHolder) {
            this.i = dragItemBean;
            this.j = settingViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DragItemAdapter.this.i == null || DragItemAdapter.this.i.A1()) {
                boolean booleanState = this.i.getBooleanState();
                boolean z = !booleanState;
                this.i.setBooleanState(z);
                this.j.i.setState(this.i.getBooleanState() ? 2 : 0);
                this.j.k.setVisibility(booleanState ? 8 : 0);
                this.i.setBooleanState(z);
                if (DragItemAdapter.this.i != null) {
                    DragItemAdapter.this.i.u(DragItemAdapter.this.j);
                }
            }
        }
    }

    public class c implements View.OnTouchListener {
        public final /* synthetic */ SettingViewHolder i;

        public c(SettingViewHolder settingViewHolder) {
            this.i = settingViewHolder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (DragItemAdapter.this.i == null || !DragItemAdapter.this.i.A1()) {
                return false;
            }
            if (motionEvent.getAction() != 0) {
                return true;
            }
            DragItemAdapter.this.i.b(this.i);
            return true;
        }
    }

    public interface d {
        boolean A1();

        void b(RecyclerView.ViewHolder viewHolder);

        void u(List<ok6> list);
    }

    public DragItemAdapter(d dVar, boolean z) {
        this.i = dVar;
        this.l = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (bwa.a(this.j)) {
            return 0;
        }
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.j.get(i).b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 0 || itemViewType == 3) {
            GuideViewHolder guideViewHolder = (GuideViewHolder) viewHolder;
            if (guideViewHolder.i.s()) {
                return;
            }
            boolean zO = ml0.o(jf8.a());
            if (itemViewType == 0) {
                guideViewHolder.i.setAnimation(zO ? "control_center_guide1_night.json" : "control_center_guide1.json");
                guideViewHolder.i.setImageAssetsFolder(zO ? "control_center_images1_night" : "control_center_images1");
            } else {
                guideViewHolder.i.setAnimation(zO ? "app_list_guide_night.json" : "app_list_guide.json");
                guideViewHolder.i.setImageAssetsFolder(zO ? "app_list_images_night" : "app_list_images");
            }
            guideViewHolder.i.setRepeatCount(-1);
            guideViewHolder.i.v();
            return;
        }
        if (itemViewType != 2) {
            if (itemViewType == 1) {
                DescViewHolder descViewHolder = (DescViewHolder) viewHolder;
                if (this.l) {
                    descViewHolder.i.setText(R$string.band_apps_edit_tip1);
                    return;
                }
                return;
            }
            return;
        }
        SettingViewHolder settingViewHolder = (SettingViewHolder) viewHolder;
        DragItemBean dragItemBeanA = this.j.get(i).a();
        u(settingViewHolder.itemView, dragItemBeanA);
        settingViewHolder.j.setText(dragItemBeanA.getName());
        if (this.l) {
            settingViewHolder.i.setVisibility(8);
            settingViewHolder.i.setEnabled(false);
            settingViewHolder.i.setState(dragItemBeanA.getBooleanState() ? 2 : 0);
        } else if (dragItemBeanA.isCancelable()) {
            settingViewHolder.i.setEnabled(true);
            settingViewHolder.i.setState(dragItemBeanA.getBooleanState() ? 2 : 0);
            settingViewHolder.k.setVisibility(dragItemBeanA.getBooleanState() ? 0 : 8);
            settingViewHolder.i.setOnStateChangeListener(new a(settingViewHolder, dragItemBeanA));
            settingViewHolder.itemView.setOnClickListener(new b(dragItemBeanA, settingViewHolder));
        } else {
            settingViewHolder.k.setVisibility(dragItemBeanA.isMoved() ? 0 : 8);
            settingViewHolder.i.setState(2);
            settingViewHolder.i.setEnabled(false);
            settingViewHolder.itemView.setOnClickListener(null);
        }
        settingViewHolder.k.setOnTouchListener(new c(settingViewHolder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i != 0) {
            if (i == 1) {
                return new DescViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_item_control_center_desc, viewGroup, false));
            }
            if (i != 3) {
                return new SettingViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_item_can_select_move, viewGroup, false), this);
            }
        }
        return new GuideViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_item_control_center_image, viewGroup, false));
    }

    public final void u(View view, DragItemBean dragItemBean) {
        if (dragItemBean.isHided()) {
            view.setVisibility(8);
            view.getLayoutParams().height = 0;
        } else {
            view.setVisibility(0);
            view.getLayoutParams().height = -2;
        }
    }

    public void v(SettingViewHolder settingViewHolder) {
        d dVar;
        if (settingViewHolder == null) {
            f2b.c("DragItemAdapter", "onItemDrop: viewHolder is null");
            return;
        }
        AnimatorSet animatorSet = settingViewHolder.p;
        if (animatorSet != null && animatorSet.isRunning()) {
            settingViewHolder.p.end();
        }
        settingViewHolder.q.start();
        DragItemAdapter dragItemAdapter = (DragItemAdapter) settingViewHolder.o.get();
        if (dragItemAdapter == null || (dVar = dragItemAdapter.i) == null || !dragItemAdapter.k) {
            return;
        }
        dVar.u(dragItemAdapter.j);
    }

    public void w(int i, int i2) {
        this.k = true;
        Collections.swap(this.j, i, i2);
        notifyItemMoved(i, i2);
    }

    public void x(SettingViewHolder settingViewHolder) {
        if (settingViewHolder == null) {
            f2b.c("DragItemAdapter", "onItemSelected: viewHolder is null");
            return;
        }
        AnimatorSet animatorSet = settingViewHolder.q;
        if (animatorSet != null && animatorSet.isRunning()) {
            settingViewHolder.q.end();
        }
        settingViewHolder.p.start();
        if (settingViewHolder.o.get() != null) {
            ((DragItemAdapter) settingViewHolder.o.get()).k = false;
        }
    }

    public void y(List<ok6> list) {
        this.j = list;
        notifyDataSetChanged();
    }
}
