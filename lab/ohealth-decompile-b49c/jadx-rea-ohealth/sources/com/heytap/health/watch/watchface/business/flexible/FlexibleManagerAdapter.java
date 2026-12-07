package com.heytap.health.watch.watchface.business.flexible;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.CircleImageView;
import com.oplus.aiunit.vision.ec4;
import com.oplus.aiunit.vision.if8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class FlexibleManagerAdapter extends RecyclerView.Adapter<a> {
    public final Context i;
    public final List<ec4> j = new ArrayList();
    public final Proto.DeviceInfo k;
    public b l;
    public boolean m;
    public int n;
    public boolean o;

    public class a extends RecyclerView.ViewHolder {
        public CircleImageView i;
        public CheckBox j;

        public a(@NonNull View view) {
            super(view);
            this.i = (CircleImageView) view.findViewById(R$id.iv_preview);
            this.j = (CheckBox) view.findViewById(R$id.select);
            this.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.wx7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.i.H(view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void H(View view) {
            int adapterPosition = getAdapterPosition();
            ec4 ec4Var = (ec4) FlexibleManagerAdapter.this.j.get(adapterPosition);
            if (!FlexibleManagerAdapter.this.o) {
                if (FlexibleManagerAdapter.this.l != null) {
                    FlexibleManagerAdapter.this.l.s5(adapterPosition, ec4Var);
                    return;
                }
                return;
            }
            boolean z = ((ec4) FlexibleManagerAdapter.this.j.get(adapterPosition)).n;
            if (z) {
                FlexibleManagerAdapter.this.n--;
            } else {
                FlexibleManagerAdapter.this.n++;
            }
            if (FlexibleManagerAdapter.this.l != null ? FlexibleManagerAdapter.this.l.q1(FlexibleManagerAdapter.this.n, ec4Var) : true) {
                ec4Var.n = !z;
                FlexibleManagerAdapter.this.notifyItemChanged(adapterPosition);
            }
            if (FlexibleManagerAdapter.this.l != null) {
                FlexibleManagerAdapter.this.l.a8(FlexibleManagerAdapter.this.n);
            }
        }
    }

    public interface b {
        boolean a8(int i);

        boolean q1(int i, ec4 ec4Var);

        boolean s5(int i, ec4 ec4Var);
    }

    public FlexibleManagerAdapter(Context context, Proto.DeviceInfo deviceInfo) {
        this.i = context;
        this.k = deviceInfo;
        this.m = deviceInfo.getScreenType() == Proto.ScreenType.SCREEN_TYPE_OVAL;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_flexible_item_manage, viewGroup, false));
    }

    public void B(boolean z) {
        this.o = z;
        notifyDataSetChanged();
    }

    public void C(List<ec4> list) {
        this.j.clear();
        this.j.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ec4> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setListener(b bVar) {
        this.l = bVar;
    }

    public void x() {
        this.n = 0;
    }

    public List<ec4> y() {
        return this.j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i) {
        ec4 ec4Var = this.j.get(aVar.getAdapterPosition());
        aVar.i.setType(!this.m ? 1 : 0);
        if8.c(aVar.itemView.getContext(), ec4Var.d, aVar.i);
        aVar.j.setVisibility(this.o ? 0 : 8);
        aVar.j.setChecked(ec4Var.n);
    }
}
