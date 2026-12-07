package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.edit;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WfPreviewImageView;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.l4a;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.wp9;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class EditWatchFace2Adapter extends RecyclerView.Adapter<EditViewHolder> {
    public final a i;
    public final Proto.DeviceInfo j;
    public wp9 k;
    public List<BaseWatchFaceBean> l;
    public EditViewHolder m;
    public Context n;
    public boolean o;

    public class EditViewHolder extends RecyclerView.ViewHolder {
        public CheckBox i;
        public WfPreviewImageView j;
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
            this.i = (CheckBox) view.findViewById(R$id.cb_theme);
            this.j = (WfPreviewImageView) view.findViewById(R$id.iv_watch_face);
            this.k = (TextView) view.findViewById(R$id.tv_name);
            this.l = (ImageView) view.findViewById(R$id.iv_icon_pull);
            this.m = (TextView) view.findViewById(R$id.tv_small_tag);
            if (EditWatchFace2Adapter.this.j != null) {
                this.j.setDeviceInfo(EditWatchFace2Adapter.this.j);
            }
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
            if (EditWatchFace2Adapter.this.i != null) {
                EditWatchFace2Adapter.this.i.x2(EditWatchFace2Adapter.this.l);
            }
        }

        public void K() {
            if (EditWatchFace2Adapter.this.m != null) {
                EditWatchFace2Adapter.this.m.m.setVisibility(8);
            }
            AnimatorSet animatorSet = this.r;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.r.end();
            }
            this.q.start();
        }
    }

    public interface a {
        void b(RecyclerView.ViewHolder viewHolder);

        void x2(List<BaseWatchFaceBean> list);
    }

    public EditWatchFace2Adapter(Context context, wp9 wp9Var, a aVar) {
        this.n = context;
        this.k = wp9Var;
        this.i = aVar;
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        this.j = deviceInfoH;
        this.o = tkp.b(deviceInfoH.getModel()).q5();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull final EditViewHolder editViewHolder, int i) {
        BaseWatchFaceBean baseWatchFaceBean = this.l.get(i);
        editViewHolder.k.setText(baseWatchFaceBean.getWfName());
        l4a.t(this.n, this.j, editViewHolder.j, baseWatchFaceBean);
        if (i == 0) {
            this.m = editViewHolder;
        }
        D(editViewHolder, getItemCount() != 1);
        editViewHolder.m.setVisibility(baseWatchFaceBean.isCurrent() ? 0 : 8);
        if (baseWatchFaceBean.isCurrent() && !this.o) {
            editViewHolder.i.setVisibility(4);
        }
        editViewHolder.i.setChecked(baseWatchFaceBean.isSelected());
        editViewHolder.i.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.ds6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.i.y(editViewHolder, compoundButton, z);
            }
        });
        editViewHolder.l.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.es6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.i.z(editViewHolder, view, motionEvent);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public EditViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new EditViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_edit_watch_face2, viewGroup, false));
    }

    public void C(int i, int i2) {
        Collections.swap(this.l, i, i2);
        notifyItemMoved(i, i2);
    }

    public final void D(EditViewHolder editViewHolder, boolean z) {
        editViewHolder.i.setVisibility(z ? 0 : 4);
        editViewHolder.l.setVisibility(z ? 0 : 4);
    }

    public void E(List<BaseWatchFaceBean> list) {
        this.l = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseWatchFaceBean> list = this.l;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final /* synthetic */ void y(EditViewHolder editViewHolder, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            int adapterPosition = editViewHolder.getAdapterPosition();
            if (adapterPosition == -1) {
                hnp.g("WatchFaceEditFacesAdapter", "[onStateChanged] operatedPos=-1 and click return");
                return;
            }
            wp9 wp9Var = this.k;
            if (wp9Var != null) {
                wp9Var.d0(adapterPosition, z);
            }
        }
    }

    public final /* synthetic */ boolean z(EditViewHolder editViewHolder, View view, MotionEvent motionEvent) {
        if (this.i == null) {
            return false;
        }
        if (motionEvent.getAction() != 0) {
            return true;
        }
        this.i.b(editViewHolder);
        return true;
    }
}
