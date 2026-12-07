package com.heytap.health.watch0.watchface.business.main.adapter;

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
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.k1p;
import com.oplus.aiunit.vision.m4a;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.vp9;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class EditWatchFacesAdapter extends RecyclerView.Adapter<EditViewHolder> {
    public final c i;
    public vp9 j;
    public List<? extends BaseWatchFaceBean> k = rnp.j().f();

    public class EditViewHolder extends RecyclerView.ViewHolder {
        public COUICheckBox i;
        public RoundedImageView j;
        public TextView k;
        public ImageView l;
        public TextView m;
        public String n;
        public String o;
        public String p;
        public AnimatorSet q;
        public AnimatorSet r;

        public EditViewHolder(@NonNull View view) {
            super(view);
            this.n = "elevation";
            this.o = "scaleX";
            this.p = "scaleY";
            this.i = (COUICheckBox) view.findViewById(R$id.cb_theme);
            this.j = (RoundedImageView) view.findViewById(R$id.iv_watch_face);
            this.k = (TextView) view.findViewById(R$id.tv_name);
            this.l = (ImageView) view.findViewById(R$id.iv_icon_pull);
            this.m = (TextView) view.findViewById(R$id.tv_small_tag);
            k1p.b(view.getContext(), this.j, rnp.j().e(), false);
            G();
        }

        private void G() {
            I();
            H();
        }

        private void H() {
            this.r = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.itemView, this.o, 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.itemView, this.p, 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.itemView, this.n, 16.0f, 0.0f);
            this.r.setDuration(400L);
            this.r.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            this.r.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        }

        private void I() {
            this.q = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.itemView, this.n, 0.0f, 16.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.itemView, this.o, 1.0f, 1.1f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.itemView, this.p, 1.0f, 1.1f);
            objectAnimatorOfFloat3.setDuration(300L);
            objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            this.q.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat);
        }

        public void J() {
            AnimatorSet animatorSet = this.q;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.q.end();
            }
            this.r.start();
            if (EditWatchFacesAdapter.this.i != null) {
                EditWatchFacesAdapter.this.i.R4();
            }
        }

        public void K() {
            AnimatorSet animatorSet = this.r;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.r.end();
            }
            this.q.start();
        }
    }

    public class a implements COUICheckBox.c {
        public final /* synthetic */ EditViewHolder a;

        public a(EditViewHolder editViewHolder) {
            this.a = editViewHolder;
        }

        @Override // com.coui.appcompat.checkbox.COUICheckBox.c
        public void a(COUICheckBox cOUICheckBox, int i) {
            if (cOUICheckBox.isPressed()) {
                int adapterPosition = this.a.getAdapterPosition();
                if (adapterPosition == -1) {
                    hnp.g("EditWatchFacesAdapter", "[onStateChanged] operatedPos=-1 and click return");
                    return;
                }
                boolean z = i == 2;
                if (EditWatchFacesAdapter.this.j != null) {
                    EditWatchFacesAdapter.this.j.d0(adapterPosition, z);
                }
            }
        }
    }

    public class b implements View.OnTouchListener {
        public final /* synthetic */ EditViewHolder i;

        public b(EditViewHolder editViewHolder) {
            this.i = editViewHolder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (EditWatchFacesAdapter.this.i == null) {
                return false;
            }
            if (motionEvent.getAction() != 0) {
                return true;
            }
            EditWatchFacesAdapter.this.i.b(this.i);
            return true;
        }
    }

    public interface c {
        void R4();

        void b(RecyclerView.ViewHolder viewHolder);
    }

    public EditWatchFacesAdapter(Context context, vp9 vp9Var, c cVar) {
        this.j = vp9Var;
        this.i = cVar;
    }

    public void A() {
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<? extends BaseWatchFaceBean> list = this.k;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final /* synthetic */ void v(EditViewHolder editViewHolder, View view) {
        int adapterPosition = editViewHolder.getAdapterPosition();
        if (adapterPosition == -1) {
            hnp.g("EditWatchFacesAdapter", "[onStateChanged] operatedPos=-1 and click return");
            return;
        }
        boolean zIsChecked = editViewHolder.i.isChecked();
        if (this.j != null) {
            editViewHolder.i.setChecked(!zIsChecked);
            this.j.d0(adapterPosition, !zIsChecked);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull final EditViewHolder editViewHolder, int i) {
        BaseWatchFaceBean baseWatchFaceBean = this.k.get(i);
        editViewHolder.k.setText(baseWatchFaceBean.getWfName());
        m4a.h(editViewHolder.j, baseWatchFaceBean);
        z(editViewHolder, getItemCount() != 1);
        editViewHolder.m.setVisibility(baseWatchFaceBean.isCurrent() ? 0 : 8);
        editViewHolder.i.setState(baseWatchFaceBean.isSelected() ? 2 : 0);
        editViewHolder.i.setOnStateChangeListener(new a(editViewHolder));
        editViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.os6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.v(editViewHolder, view);
            }
        });
        editViewHolder.l.setOnTouchListener(new b(editViewHolder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public EditViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new EditViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_op_item_edit_watch_face, viewGroup, false));
    }

    public void y(int i, int i2) {
        Collections.swap(this.k, i, i2);
        notifyItemMoved(i, i2);
    }

    public final void z(EditViewHolder editViewHolder, boolean z) {
        editViewHolder.i.setVisibility(z ? 0 : 4);
        editViewHolder.l.setVisibility(z ? 0 : 4);
    }
}
