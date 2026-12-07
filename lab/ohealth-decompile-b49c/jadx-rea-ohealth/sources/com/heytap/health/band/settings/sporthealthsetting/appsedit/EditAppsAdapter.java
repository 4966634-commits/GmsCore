package com.heytap.health.band.settings.sporthealthsetting.appsedit;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class EditAppsAdapter extends RecyclerView.Adapter<EditViewHolder> {
    public final d i;
    public e j;
    public List<AppEditBean> k = new ArrayList();

    public class EditViewHolder extends RecyclerView.ViewHolder {
        public COUICheckBox i;
        public TextView j;
        public ImageView k;
        public String l;
        public String m;
        public String n;
        public AnimatorSet o;
        public AnimatorSet p;

        public EditViewHolder(@NonNull View view) {
            super(view);
            this.l = "elevation";
            this.m = "scaleX";
            this.n = "scaleY";
            this.i = (COUICheckBox) view.findViewById(R$id.cb_theme);
            this.j = (TextView) view.findViewById(R$id.tv_name);
            this.k = (ImageView) view.findViewById(R$id.iv_icon_pull);
            G();
        }

        public final void G() {
            I();
            H();
        }

        public final void H() {
            this.p = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.itemView, this.m, 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.itemView, this.n, 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.itemView, this.l, 16.0f, 0.0f);
            this.p.setDuration(400L);
            this.p.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            this.p.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        }

        public final void I() {
            this.o = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.itemView, this.l, 0.0f, 16.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.itemView, this.m, 1.0f, 1.1f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.itemView, this.n, 1.0f, 1.1f);
            objectAnimatorOfFloat3.setDuration(300L);
            objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            this.o.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat);
        }

        public void J() {
            AnimatorSet animatorSet = this.o;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.o.end();
            }
            this.p.start();
            if (EditAppsAdapter.this.j != null) {
                dxg.f("1000704");
                EditAppsAdapter.this.j.u(EditAppsAdapter.this.k);
            }
        }

        public void K() {
            AnimatorSet animatorSet = this.p;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.p.end();
            }
            this.o.start();
        }
    }

    public class a implements COUICheckBox.c {
        public final /* synthetic */ AppEditBean a;
        public final /* synthetic */ EditViewHolder b;
        public final /* synthetic */ int c;

        public a(AppEditBean appEditBean, EditViewHolder editViewHolder, int i) {
            this.a = appEditBean;
            this.b = editViewHolder;
            this.c = i;
        }

        @Override // com.coui.appcompat.checkbox.COUICheckBox.c
        public void a(COUICheckBox cOUICheckBox, int i) {
            if (cOUICheckBox.isPressed()) {
                boolean z = i == 2;
                this.a.setSeleted(z);
                this.b.k.setVisibility(z ? 0 : 8);
                ((AppEditBean) EditAppsAdapter.this.k.get(this.c)).setSeleted(z);
                if (EditAppsAdapter.this.j != null) {
                    if (z) {
                        dxg.f("1000702");
                    } else {
                        dxg.f("1000703");
                    }
                    EditAppsAdapter.this.j.u(EditAppsAdapter.this.k);
                }
            }
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ AppEditBean i;
        public final /* synthetic */ EditViewHolder j;
        public final /* synthetic */ int k;

        public b(AppEditBean appEditBean, EditViewHolder editViewHolder, int i) {
            this.i = appEditBean;
            this.j = editViewHolder;
            this.k = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zIsSeleted = this.i.isSeleted();
            boolean z = !zIsSeleted;
            this.i.setSeleted(z);
            this.j.i.setState(this.i.isSeleted() ? 2 : 0);
            this.j.k.setVisibility(zIsSeleted ? 8 : 0);
            ((AppEditBean) EditAppsAdapter.this.k.get(this.k)).setSeleted(z);
            if (EditAppsAdapter.this.j != null) {
                if (zIsSeleted) {
                    dxg.f("1000703");
                } else {
                    dxg.f("1000702");
                }
                EditAppsAdapter.this.j.u(EditAppsAdapter.this.k);
            }
        }
    }

    public class c implements View.OnTouchListener {
        public final /* synthetic */ EditViewHolder i;

        public c(EditViewHolder editViewHolder) {
            this.i = editViewHolder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (EditAppsAdapter.this.i == null) {
                return false;
            }
            if (motionEvent.getAction() != 0) {
                return true;
            }
            EditAppsAdapter.this.i.b(this.i);
            return true;
        }
    }

    public interface d {
        void b(RecyclerView.ViewHolder viewHolder);
    }

    public interface e {
        void u(List<AppEditBean> list);
    }

    public EditAppsAdapter(Context context, e eVar, d dVar) {
        this.j = eVar;
        this.i = dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<AppEditBean> list = this.k;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull EditViewHolder editViewHolder, int i) {
        AppEditBean appEditBean = this.k.get(i);
        editViewHolder.j.setText(ed7.c(appEditBean.getScreenContentType().getNameResId()));
        y(editViewHolder, getItemCount() != 1);
        if (appEditBean.getScreenContentType().isCancelable()) {
            editViewHolder.i.setEnabled(true);
            editViewHolder.i.setState(appEditBean.isSeleted() ? 2 : 0);
            editViewHolder.k.setVisibility(appEditBean.isSeleted() ? 0 : 8);
            editViewHolder.i.setOnStateChangeListener(new a(appEditBean, editViewHolder, i));
            editViewHolder.itemView.setOnClickListener(new b(appEditBean, editViewHolder, i));
        } else {
            editViewHolder.i.setState(2);
            editViewHolder.i.setEnabled(false);
            editViewHolder.itemView.setOnClickListener(null);
        }
        editViewHolder.k.setOnTouchListener(new c(editViewHolder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public EditViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new EditViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_item_edit_app, viewGroup, false));
    }

    public void x(int i, int i2) {
        Collections.swap(this.k, i, i2);
        notifyItemMoved(i, i2);
    }

    public final void y(EditViewHolder editViewHolder, boolean z) {
        editViewHolder.i.setVisibility(z ? 0 : 4);
        editViewHolder.k.setVisibility(z ? 0 : 4);
    }

    public void z(ArrayList<AppEditBean> arrayList) {
        List<AppEditBean> list = this.k;
        if (list == null) {
            this.k = new ArrayList();
        } else {
            list.clear();
        }
        if (arrayList != null) {
            Iterator<AppEditBean> it = arrayList.iterator();
            while (it.hasNext()) {
                AppEditBean next = it.next();
                this.k.add(new AppEditBean(next.getId(), next.isSeleted()));
            }
        }
        notifyDataSetChanged();
    }
}
