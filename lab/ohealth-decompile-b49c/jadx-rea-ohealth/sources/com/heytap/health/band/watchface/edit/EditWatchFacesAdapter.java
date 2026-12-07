package com.heytap.health.band.watchface.edit;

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
import com.heytap.health.band.bean.DialOnlineBean;
import com.heytap.health.band.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.agi;
import com.oplus.aiunit.vision.cto;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.e86;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.nwo;
import com.oplus.aiunit.vision.v11;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class EditWatchFacesAdapter extends RecyclerView.Adapter<EditViewHolder> {
    public final e i;
    public final String j;
    public f l;
    public Context o;
    public boolean p;
    public int q;
    public List<cto> k = new ArrayList();
    public int m = -1;
    public List<cto> n = new ArrayList();
    public int r = -1;

    public class EditViewHolder extends RecyclerView.ViewHolder {
        public COUICheckBox i;
        public WatchFaceView j;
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
            this.j = (WatchFaceView) view.findViewById(R$id.iv_watch_face);
            this.k = (TextView) view.findViewById(R$id.tv_name);
            this.l = (ImageView) view.findViewById(R$id.iv_icon_pull);
            this.m = (TextView) view.findViewById(R$id.tv_small_tag);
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
            if (EditWatchFacesAdapter.this.l != null) {
                dxg.f("1000704");
                EditWatchFacesAdapter.this.l.u(EditWatchFacesAdapter.this.k);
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
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // com.coui.appcompat.checkbox.COUICheckBox.c
        public void a(COUICheckBox cOUICheckBox, int i) {
            if (cOUICheckBox.isPressed()) {
                EditWatchFacesAdapter.this.G(this.a, i != 0);
            }
        }
    }

    public class b extends agi {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.agi
        public void a(View view) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (EditWatchFacesAdapter.this.q == iIntValue) {
                return;
            }
            EditWatchFacesAdapter.this.G(iIntValue, !((cto) EditWatchFacesAdapter.this.k.get(iIntValue)).u());
        }
    }

    public class c implements View.OnTouchListener {
        public final /* synthetic */ EditViewHolder i;

        public c(EditViewHolder editViewHolder) {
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

    public class d implements v11.g {
        public final /* synthetic */ EditViewHolder a;
        public final /* synthetic */ cto b;

        public d(EditViewHolder editViewHolder, cto ctoVar) {
            this.a = editViewHolder;
            this.b = ctoVar;
        }

        @Override // com.oplus.aiunit.vision.v11.g
        public void a(int i, DialOnlineBean dialOnlineBean, String str) {
            if (i == 0) {
                if (this.a.k.getTag().equals(dialOnlineBean.dialKey)) {
                    this.a.k.setText(dialOnlineBean.getName());
                    this.a.j.setOnlineView(dialOnlineBean.getPreviewImg());
                    return;
                }
                return;
            }
            if (this.a.k.getTag().equals(dialOnlineBean.dialKey)) {
                this.a.j.d(EditWatchFacesAdapter.this.j, this.b);
                this.a.k.setText("");
            }
        }
    }

    public interface e {
        void b(RecyclerView.ViewHolder viewHolder);
    }

    public interface f {
        void a(List<cto> list);

        void u(List<cto> list);
    }

    public EditWatchFacesAdapter(Context context, e eVar, String str) {
        this.i = eVar;
        this.o = context;
        this.j = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public EditViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new EditViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_face_item_edit, viewGroup, false));
    }

    public void B(int i, int i2) {
        Collections.swap(this.k, i, i2);
        notifyItemMoved(i, i2);
    }

    public final void C(String str) {
        if (this.n.size() == 0) {
            return;
        }
        for (int size = this.n.size() - 1; size >= 0; size--) {
            if (this.n.get(size).j().getWatchDialId().equals(str)) {
                this.n.remove(size);
            }
        }
    }

    public final void D(boolean z) {
        this.p = z;
    }

    public final void E(cto ctoVar, EditViewHolder editViewHolder) {
        String watchDialId = ctoVar.j().getWatchDialId();
        editViewHolder.m.setVisibility(ctoVar.r() ? 0 : 8);
        editViewHolder.k.setTag(watchDialId);
        int type = ctoVar.j().getType();
        if (type == 0) {
            e86.a().d(this.j, watchDialId, this.o, new d(editViewHolder, ctoVar));
            return;
        }
        if (type == 1) {
            editViewHolder.j.setAblumView(ctoVar);
            editViewHolder.k.setText(nwo.a());
        } else {
            if (type != 2) {
                return;
            }
            editViewHolder.j.setWorldView(ctoVar);
            editViewHolder.k.setText(nwo.b());
        }
    }

    public void F(f fVar) {
        this.l = fVar;
    }

    public final void G(int i, boolean z) {
        if (this.l != null) {
            cto ctoVar = this.k.get(i);
            if (ctoVar.r()) {
                D(z);
            }
            if (!z || ctoVar.u()) {
                ctoVar.H(false);
                C(ctoVar.j().getWatchDialId());
            } else {
                ctoVar.H(true);
                this.n.add(ctoVar);
            }
            this.l.a(this.n);
            H();
        }
    }

    public final void H() {
        int i = 0;
        if (this.k.size() == 1) {
            this.q = 0;
        } else if (this.n.size() >= this.k.size() - 1) {
            HashSet hashSet = new HashSet();
            Iterator<cto> it = this.n.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().j().getWatchDialId());
            }
            while (true) {
                if (i >= this.k.size()) {
                    break;
                }
                if (!hashSet.contains(this.k.get(i).j().getWatchDialId())) {
                    this.q = i;
                    break;
                }
                i++;
            }
        } else {
            this.q = this.r;
        }
        inp.a("EditWatchFacesAdapter", "lastPostion = " + this.q);
        notifyDataSetChanged();
    }

    public void I(List<cto> list) {
        this.k.clear();
        this.n.clear();
        this.k.addAll(list);
        H();
    }

    public void J(List<cto> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.k.clear();
        this.k.addAll(list);
        if (this.n.size() > 0) {
            HashSet hashSet = new HashSet();
            Iterator<cto> it = this.n.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().j().getWatchDialId());
            }
            for (int i = 0; i < this.k.size(); i++) {
                if (hashSet.contains(this.k.get(i).j().getWatchDialId())) {
                    this.k.get(i).H(true);
                }
            }
        }
        H();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<cto> list = this.k;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public cto y(int i) {
        if (i >= this.k.size() || i < 0) {
            return null;
        }
        return this.k.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull EditViewHolder editViewHolder, int i) {
        cto ctoVar = this.k.get(i);
        E(ctoVar, editViewHolder);
        if (this.q == i) {
            editViewHolder.i.setState(0);
            editViewHolder.i.setEnabled(false);
            editViewHolder.i.setVisibility(4);
        } else {
            editViewHolder.i.setVisibility(0);
            editViewHolder.i.setEnabled(true);
            editViewHolder.i.setState(ctoVar.u() ? 2 : 0);
        }
        editViewHolder.itemView.setTag(Integer.valueOf(i));
        editViewHolder.m.setVisibility(ctoVar.r() ? 0 : 4);
        editViewHolder.i.setOnStateChangeListener(new a(i));
        editViewHolder.itemView.setOnClickListener(new b());
        editViewHolder.l.setOnTouchListener(new c(editViewHolder));
    }
}
