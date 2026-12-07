package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.base.BaseRatioViewHolder;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.CircleImageView;
import com.oplus.aiunit.vision.ec4;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.l1p;
import com.oplus.aiunit.vision.nto;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.oth;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class BaseEditAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Context i;
    public boolean j;
    public b l;
    public GradientDrawable m;
    public Proto.DeviceInfo n;
    public int o;
    public String p;
    public boolean q;
    public int r;
    public int s;
    public int t;
    public float u;
    public List<ec4> k = new ArrayList();
    public float v = 18.0f;
    public float w = 18.0f;

    public class a extends BaseRatioViewHolder {
        public CircleImageView j;
        public View k;

        public a(@NonNull View view) {
            super(view, BaseEditAdapter.this.r, BaseEditAdapter.this.t, BaseEditAdapter.this.u);
            this.j = (CircleImageView) view.findViewById(R$id.iv_preview);
            this.k = view.findViewById(R$id.fl_item);
            this.j.setRoundRadius((int) BaseEditAdapter.this.w);
            this.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.m71
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.i.H(view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void H(View view) {
            int adapterPosition;
            if (BaseEditAdapter.this.l == null || (adapterPosition = getAdapterPosition()) < 0 || adapterPosition >= BaseEditAdapter.this.k.size()) {
                return;
            }
            ec4 ec4Var = (ec4) BaseEditAdapter.this.k.get(adapterPosition);
            if (BaseEditAdapter.this.l.a(adapterPosition, ec4Var)) {
                if (BaseEditAdapter.this.q) {
                    BaseEditAdapter.this.p = ec4Var.b;
                    BaseEditAdapter.this.o = adapterPosition;
                } else {
                    BaseEditAdapter.this.o = adapterPosition;
                }
                BaseEditAdapter.this.notifyDataSetChanged();
            }
        }
    }

    public interface b {
        boolean a(int i, ec4 ec4Var);
    }

    public BaseEditAdapter(Context context, boolean z, boolean z2, String str) {
        this.i = context;
        this.j = z;
        this.q = z2;
        BaseWatchFaceBean baseWatchFaceBeanB = nto.b(str);
        if (baseWatchFaceBeanB != null) {
            this.p = baseWatchFaceBeanB.getStyleUnique();
        }
        this.n = onp.l().h();
        this.m = (GradientDrawable) context.getDrawable(R$drawable.watch_face_album_item_select_bg);
        F(4);
    }

    public ec4 B() {
        return this.k.get(this.o);
    }

    public int C() {
        boolean z = this.j;
        int i = this.o;
        return z ? i - 1 : i;
    }

    public String D() {
        return this.p;
    }

    public void E(List<ec4> list) {
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                break;
            }
            if (list.get(i).f) {
                this.o = i;
                break;
            }
            i++;
        }
        if (this.j) {
            ec4 ec4Var = new ec4();
            ec4Var.m = 1;
            list.add(0, ec4Var);
            this.o++;
        }
        this.k.clear();
        this.k.addAll(list);
        notifyDataSetChanged();
    }

    public void F(int i) {
        this.r = (oth.e(this.i) - oth.a(this.i, ((i - 1) * 5) + 32)) / i;
        this.t = oth.a(this.i, 4.0f);
        Proto.DeviceInfo deviceInfo = this.n;
        if (deviceInfo == null || deviceInfo.getScreenHeight() <= 0 || this.n.getScreenWidth() <= 0) {
            this.u = this.r * BaseRatioViewHolder.i;
        } else {
            this.u = (this.n.getScreenWidth() * 1.0f) / this.n.getScreenHeight();
        }
        Proto.DeviceInfo deviceInfo2 = this.n;
        if (deviceInfo2 != null) {
            int i2 = this.r;
            int i3 = this.t;
            this.s = (int) (((i2 - (i3 * 2)) / this.u) + (i3 * 2));
            float fL = l1p.l(this.i, deviceInfo2, i2);
            this.v = fL;
            int i4 = this.r;
            int i5 = this.t;
            float f = (int) ((fL * (i4 - (i5 * 2))) / i4);
            this.w = f;
            this.v = f + i5 + oth.a(this.i, 1.0f);
        }
        this.m.setCornerRadius(this.v);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ec4> list = this.k;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.k.get(i).m;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        ec4 ec4Var = this.k.get(viewHolder.getAdapterPosition());
        if (i == 0 && ec4Var.m == 1) {
            a aVar = (a) viewHolder;
            aVar.j.setImageBitmap(in1.w(this.i, R$drawable.watch_face_edit_add_icon, this.r, this.s));
            aVar.k.setBackground(null);
            return;
        }
        a aVar2 = (a) viewHolder;
        if (this.q) {
            ec4Var.f = TextUtils.equals(this.p, ec4Var.b);
        } else {
            ec4Var.f = this.o == i;
        }
        if8.c(viewHolder.itemView.getContext(), ec4Var.d, aVar2.j);
        if (ec4Var.f) {
            aVar2.k.setBackground(this.m);
        } else {
            aVar2.k.setBackground(null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_edit, viewGroup, false));
    }

    public void setOnItemClickListener(b bVar) {
        this.l = bVar;
    }
}
