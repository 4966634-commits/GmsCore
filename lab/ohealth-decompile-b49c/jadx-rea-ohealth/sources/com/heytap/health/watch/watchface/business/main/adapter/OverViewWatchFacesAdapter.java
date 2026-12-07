package com.heytap.health.watch.watchface.business.main.adapter;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.main.adapter.OverViewWatchFacesAdapter;
import com.heytap.health.watch.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.yxo;
import java.util.List;

/* loaded from: classes2.dex */
public class OverViewWatchFacesAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<WatchFaceBean> i;
    public b j;
    public Context k;

    public class WatchFaceHolder extends RecyclerView.ViewHolder implements View.OnLongClickListener, View.OnClickListener {
        public ImageView i;
        public TextView j;
        public TextView k;

        public WatchFaceHolder(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.iv_watch_face);
            this.j = (TextView) view.findViewById(R$id.tv_watch_face_name);
            this.k = (TextView) view.findViewById(R$id.tv_small_tag);
            this.i.setOnLongClickListener(this);
            this.i.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (OverViewWatchFacesAdapter.this.j != null) {
                int adapterPosition = getAdapterPosition();
                int i = adapterPosition - 1;
                if (adapterPosition == -1 || i < 0 || i > OverViewWatchFacesAdapter.this.i.size() - 1) {
                    return;
                }
                OverViewWatchFacesAdapter.this.j.e7(adapterPosition, (WatchFaceBean) OverViewWatchFacesAdapter.this.i.get(i));
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (OverViewWatchFacesAdapter.this.j != null) {
                int adapterPosition = getAdapterPosition();
                int i = adapterPosition - 1;
                if (adapterPosition != -1 && i >= 0 && i <= OverViewWatchFacesAdapter.this.i.size() - 1) {
                    view.setTag(Integer.valueOf(i));
                    WatchFaceBean watchFaceBean = (WatchFaceBean) OverViewWatchFacesAdapter.this.i.get(i);
                    boolean z = OverViewWatchFacesAdapter.this.z() == getAdapterPosition() - 1;
                    int i2 = z ? R$string.watch_face_already_current_watch_face : R$string.watch_face_set_it_as_cur_watch_face;
                    int i3 = z ? R$color.watch_face_common_gray : R$color.watch_face_common_green;
                    SpannableString spannableString = new SpannableString(OverViewWatchFacesAdapter.this.k.getResources().getString(i2));
                    spannableString.setSpan(new ForegroundColorSpan(OverViewWatchFacesAdapter.this.k.getResources().getColor(i3)), 0, spannableString.length(), 17);
                    OverViewWatchFacesAdapter.this.j.Z0(z, spannableString, watchFaceBean);
                }
            }
            return true;
        }
    }

    public class a extends RecyclerView.ViewHolder implements View.OnClickListener {
        public TextView i;
        public WatchFaceView j;

        public a(View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_watch_watch_face_name);
            this.j = (WatchFaceView) view.findViewById(R$id.wfv_watch);
            view.findViewById(R$id.iv_outfit).setOnClickListener(this);
            view.findViewById(R$id.iv_photos).setOnClickListener(this);
            this.j.o();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (OverViewWatchFacesAdapter.this.j != null) {
                OverViewWatchFacesAdapter.this.j.onSelectClickListener(view);
            }
        }
    }

    public interface b {
        void Z0(boolean z, CharSequence charSequence, WatchFaceBean watchFaceBean);

        void e7(int i, WatchFaceBean watchFaceBean);

        void onSelectClickListener(View view);
    }

    public OverViewWatchFacesAdapter(Context context) {
        this.k = context;
    }

    public static /* synthetic */ void s(ImageView imageView, ComponentName componentName, Bitmap bitmap) {
        if (imageView == null || componentName == null || !componentName.equals(imageView.getTag())) {
            return;
        }
        f2b.c("OverViewWatchFacesAdapter", " [setImageBitmap] imageView.getTag() = " + imageView.getTag() + " bitmap= " + bitmap);
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int z() {
        for (int i = 0; i < this.i.size(); i++) {
            if (this.i.get(i).isCurrent()) {
                return i;
            }
        }
        return -1;
    }

    public boolean A(int i) {
        return i < 1;
    }

    public final /* synthetic */ void B(final ImageView imageView, final ComponentName componentName, String str, final Bitmap bitmap) {
        Context context = this.k;
        if (context != null) {
            ((Activity) context).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.eyd
                @Override // java.lang.Runnable
                public final void run() {
                    OverViewWatchFacesAdapter.s(imageView, componentName, bitmap);
                }
            });
        }
    }

    public void C(String str) {
        f2b.c("OverViewWatchFacesAdapter", " [notifyCurrentWatchFaceChanged] watchFaceKey " + str);
        if (TextUtils.isEmpty(str) || this.i == null) {
            return;
        }
        int iZ = z();
        if (iZ == -1) {
            f2b.c("OverViewWatchFacesAdapter", "[notifyCurrentWatchFaceChanged] no have watchFaceKey: " + str);
            return;
        }
        if (this.i.size() - 1 < iZ) {
            return;
        }
        this.i.get(iZ).setCurrent(false);
        for (int i = 0; i < this.i.size(); i++) {
            WatchFaceBean watchFaceBean = this.i.get(i);
            if (watchFaceBean != null && TextUtils.equals(watchFaceBean.getWfUnique(), str)) {
                watchFaceBean.setCurrent(true);
            }
        }
        notifyDataSetChanged();
    }

    public final void D(final ImageView imageView, WatchFaceBean watchFaceBean) {
        final ComponentName componentName = new ComponentName(watchFaceBean.getPackageName(), watchFaceBean.getServiceName());
        imageView.setImageResource(R$drawable.watch_face_preview_loading);
        imageView.setTag(componentName);
        yxo.e().g(componentName, new yxo.b() { // from class: com.oplus.aiunit.vision.dyd
            @Override // com.oplus.aiunit.vision.yxo.b
            public final void a(String str, Bitmap bitmap) {
                this.a.B(imageView, componentName, str, bitmap);
            }
        });
    }

    public void E(List<WatchFaceBean> list) {
        this.i = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<WatchFaceBean> list = this.i;
        return (list == null ? 0 : list.size()) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i < 1 ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        List<WatchFaceBean> list = this.i;
        if (list == null || list.size() == 0) {
            return;
        }
        if (viewHolder instanceof a) {
            WatchFaceBean watchFaceBeanY = y(this.i);
            if (watchFaceBeanY != null) {
                a aVar = (a) viewHolder;
                aVar.i.setText(watchFaceBeanY.getWfName());
                D(aVar.j.getIvWatchFaceImage(), watchFaceBeanY);
                return;
            }
            return;
        }
        if (viewHolder instanceof WatchFaceHolder) {
            WatchFaceBean watchFaceBean = this.i.get(i - 1);
            WatchFaceHolder watchFaceHolder = (WatchFaceHolder) viewHolder;
            watchFaceHolder.j.setText(watchFaceBean.getWfName());
            watchFaceHolder.k.setVisibility(watchFaceBean.isCurrent() ? 0 : 8);
            D(watchFaceHolder.i, watchFaceBean);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_main_head, viewGroup, false));
        }
        if (i == 1) {
            return new WatchFaceHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_main_selected, viewGroup, false));
        }
        return null;
    }

    public void setOnItemClickListener(b bVar) {
        this.j = bVar;
    }

    public final WatchFaceBean y(List<WatchFaceBean> list) {
        for (WatchFaceBean watchFaceBean : list) {
            if (watchFaceBean.isCurrent()) {
                return watchFaceBean;
            }
        }
        return null;
    }
}
