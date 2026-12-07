package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.delete;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.base.BaseRatioViewHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.CircleImageView;
import com.oplus.aiunit.vision.ec4;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.l1p;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.u51;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class DeleteAdapter extends RecyclerView.Adapter<a> {
    public final Context i;
    public final Proto.DeviceInfo k;
    public b l;
    public int m;
    public int n;
    public int o;
    public float p;
    public boolean s;
    public final List<ec4> j = new ArrayList();
    public float q = 18.0f;
    public float r = 18.0f;

    public class a extends BaseRatioViewHolder {
        public CircleImageView j;
        public CheckBox k;

        public a(@NonNull View view) {
            super(view, DeleteAdapter.this.n, DeleteAdapter.this.o, DeleteAdapter.this.p);
            this.j = (CircleImageView) view.findViewById(R$id.iv_preview);
            this.k = (CheckBox) view.findViewById(R$id.select);
            this.j.setRoundRadius((int) DeleteAdapter.this.r);
            this.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gj5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.i.H(view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void H(View view) {
            int adapterPosition = getAdapterPosition();
            boolean z = ((ec4) DeleteAdapter.this.j.get(adapterPosition)).n;
            if (z) {
                DeleteAdapter.this.m--;
            } else if (!DeleteAdapter.this.s && DeleteAdapter.this.m == DeleteAdapter.this.j.size() - 1) {
                iin.e(DeleteAdapter.this.i.getString(R$string.watch_face_edit_delete_max_tips));
                return;
            } else {
                DeleteAdapter.this.m++;
            }
            ec4 ec4Var = (ec4) DeleteAdapter.this.j.get(adapterPosition);
            if (DeleteAdapter.this.l != null ? DeleteAdapter.this.l.Z7(DeleteAdapter.this.m, ec4Var) : true) {
                ec4Var.n = !z;
                DeleteAdapter.this.notifyItemChanged(adapterPosition);
            }
        }
    }

    public interface b {
        boolean Z7(int i, ec4 ec4Var);
    }

    public DeleteAdapter(Context context) {
        this.i = context;
        u51 u51VarG = onp.l().g();
        this.s = u51VarG.e().isNewCreationInteractive();
        this.k = u51VarG.h();
        G(4);
    }

    public List<ec4> C() {
        return this.j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i) {
        ec4 ec4Var = this.j.get(aVar.getAdapterPosition());
        if8.c(aVar.itemView.getContext(), ec4Var.d, aVar.j);
        aVar.k.setChecked(ec4Var.n);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_delete, viewGroup, false));
    }

    public void F(List<ec4> list) {
        this.m = 0;
        this.j.clear();
        this.j.addAll(list);
        notifyDataSetChanged();
    }

    public void G(int i) {
        this.n = (oth.e(this.i) - oth.a(this.i, ((i - 1) * 5) + 32)) / i;
        this.o = oth.a(this.i, 4.0f);
        Proto.DeviceInfo deviceInfo = this.k;
        if (deviceInfo == null || deviceInfo.getScreenHeight() <= 0 || this.k.getScreenWidth() <= 0) {
            this.p = this.n * BaseRatioViewHolder.i;
        } else {
            this.p = (this.k.getScreenWidth() * 1.0f) / this.k.getScreenHeight();
        }
        Proto.DeviceInfo deviceInfo2 = this.k;
        if (deviceInfo2 != null) {
            float fL = l1p.l(this.i, deviceInfo2, this.n);
            this.q = fL;
            int i2 = this.n;
            int i3 = this.o;
            float f = (int) ((fL * (i2 - (i3 * 2))) / i2);
            this.r = f;
            this.q = f + i3 + oth.a(this.i, 1.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ec4> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.j.get(i).m;
    }

    public void setListener(b bVar) {
        this.l = bVar;
    }
}
