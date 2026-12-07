package com.heytap.health.watch0.watchface.business.find.business.home;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.watch0.watchface.R$drawable;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.business.main.adapter.BaseAdapter;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceGroupBean;
import com.oplus.aiunit.vision.eq7;
import com.oplus.aiunit.vision.hf8;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.yqa;
import java.util.List;

/* loaded from: classes2.dex */
public class FindAdapter extends BaseAdapter<WatchFaceGroupBean> {
    public static final String D = "FindAdapter";
    public final Context A;
    public c B;
    public eq7 C;
    public final String y;
    public final String z;

    public class a extends RecyclerView.ViewHolder implements View.OnClickListener {
        public TextView i;
        public TextView j;
        public COUIButton k;
        public ImageView l;
        public FrameLayout m;
        public View n;

        public a(@NonNull View view) {
            super(view);
            this.l = (ImageView) view.findViewById(R$id.iv_watch_face);
            this.i = (TextView) view.findViewById(R$id.tv_watch_face_name);
            this.j = (TextView) view.findViewById(R$id.tv_watch_face_desc);
            this.k = (COUIButton) view.findViewById(R$id.cb_add_bt);
            this.m = (FrameLayout) view.findViewById(R$id.fl_gap_with_line);
            this.n = view.findViewById(R$id.view_line);
            this.k.setOnClickListener(this);
            view.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            int adapterPosition = getAdapterPosition();
            List<WatchFaceGroupBean> listJ = FindAdapter.this.J();
            if (listJ == null || adapterPosition == -1 || adapterPosition > listJ.size() - 1) {
                hnp.g(FindAdapter.D, "[onClick] (allData = null) or (position=-1) or (position overload the list size) and return");
                return;
            }
            WatchFaceGroupBean watchFaceGroupBean = listJ.get(adapterPosition);
            if (id == R$id.cb_add_bt) {
                if (watchFaceGroupBean.isAdded(FindAdapter.this.C)) {
                    return;
                }
                FindAdapter.this.B.i7(watchFaceGroupBean, adapterPosition);
            } else if (id == R$id.constraint_item) {
                FindAdapter.this.B.Y3(view, watchFaceGroupBean);
            }
        }
    }

    public class b extends RecyclerView.ViewHolder {
        public View i;
        public TextView j;

        public b(@NonNull View view) {
            super(view);
            this.i = view.findViewById(R$id.v_gap);
            this.j = (TextView) view.findViewById(R$id.tv_group_title);
        }
    }

    public interface c {
        void Y3(View view, WatchFaceGroupBean watchFaceGroupBean);

        void i7(WatchFaceGroupBean watchFaceGroupBean, int i);
    }

    public FindAdapter(Context context, c cVar, eq7 eq7Var) {
        super(context, null, true);
        this.A = context;
        this.B = cVar;
        this.C = eq7Var;
        this.y = context.getString(R$string.watch_face_add_watch_faces);
        this.z = context.getString(R$string.watch_face_add_watch_faces_already);
    }

    @Override // com.heytap.health.watch0.watchface.business.main.adapter.BaseAdapter
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public int M(int i, WatchFaceGroupBean watchFaceGroupBean) {
        return watchFaceGroupBean.isGroupTitle() ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof b) {
            b bVar = (b) viewHolder;
            WatchFaceGroupBean watchFaceGroupBean = J().get(i);
            hnp.a(D, "[onBindViewHolder] FindGroupTitleHolder " + i);
            bVar.i.setVisibility(i == 0 ? 8 : 0);
            bVar.j.setText(yqa.a(this.A) ? watchFaceGroupBean.getDialTypeName() : watchFaceGroupBean.getDialTypeEnglishName());
            return;
        }
        if (viewHolder instanceof a) {
            a aVar = (a) viewHolder;
            WatchFaceGroupBean watchFaceGroupBean2 = J().get(i);
            hnp.a(D, "[onBindViewHolder] FindContentHolder " + i);
            if (watchFaceGroupBean2.isLoadingPage()) {
                aVar.l.setImageDrawable(this.A.getDrawable(R$drawable.watch_face_shape_no_loading_image));
                aVar.k.setEnabled(false);
                aVar.k.setText(this.z);
                return;
            }
            hf8.c(this.A, null, watchFaceGroupBean2.getPreviewImg(), aVar.l, R$drawable.watch_face_shape_no_loading_image);
            if (yqa.a(this.A)) {
                aVar.i.setText(watchFaceGroupBean2.getChineseName());
                aVar.j.setText(watchFaceGroupBean2.getChineseDesc());
            } else {
                aVar.i.setText(watchFaceGroupBean2.getEnglishName());
                aVar.j.setText(watchFaceGroupBean2.getEnglishDesc());
            }
            if (watchFaceGroupBean2.isAdded(this.C)) {
                aVar.k.setEnabled(false);
                aVar.k.setText(this.z);
            } else {
                aVar.k.setEnabled(true);
                aVar.k.setText(this.y);
            }
            aVar.n.setVisibility(watchFaceGroupBean2.isLastOneInGroup() ? 8 : 0);
        }
    }

    @Override // com.heytap.health.watch0.watchface.business.main.adapter.BaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i == 0 ? new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_op_item_find_more_title, viewGroup, false)) : i == 1 ? new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_op_item_find_more_content, viewGroup, false)) : super.onCreateViewHolder(viewGroup, i);
    }
}
