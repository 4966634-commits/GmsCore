package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.select;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.PluralsRes;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ufl;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumSelectPhotoGridAdapter extends RecyclerView.Adapter<ViewHolder> {
    public Context i;
    public List<ImageItem> j;
    public b k;
    public List<ImageItem> l = new ArrayList();
    public int m;
    public int n;
    public ufl o;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView i;
        public CheckBox j;
        public View k;
        public View l;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.iv_photo);
            this.j = (CheckBox) view.findViewById(R$id.iv_select);
            this.k = view.findViewById(R$id.v_mask);
            this.l = view.findViewById(R$id.v_select);
        }
    }

    public class a implements View.OnClickListener {
        public final /* synthetic */ ViewHolder i;
        public final /* synthetic */ ImageItem j;
        public final /* synthetic */ int k;

        public a(ViewHolder viewHolder, ImageItem imageItem, int i) {
            this.i = viewHolder;
            this.j = imageItem;
            this.k = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AlbumSelectPhotoGridAdapter.this.m != 0) {
                AlbumSelectPhotoGridAdapter.this.B(this.i.j, this.j, this.k);
                return;
            }
            AlbumSelectPhotoGridAdapter albumSelectPhotoGridAdapter = AlbumSelectPhotoGridAdapter.this;
            ViewHolder viewHolder = this.i;
            albumSelectPhotoGridAdapter.A(viewHolder.j, viewHolder.k, this.j, this.k);
        }
    }

    public interface b {
        void a(int i);

        void h0(int i, ImageItem imageItem, boolean z);
    }

    public AlbumSelectPhotoGridAdapter(Context context, List<ImageItem> list, int i, @PluralsRes int i2, ufl uflVar) {
        this.i = context;
        this.j = list;
        this.m = i;
        this.n = i2;
        this.o = uflVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(CheckBox checkBox, View view, ImageItem imageItem, int i) {
        a3a a3aVarG = a3a.g();
        int iH = a3aVarG.h();
        if (!checkBox.isChecked() && a3aVarG.i() >= iH) {
            hnp.a("AlbumWatchFaceSelectPhotoGrid2Adapter", "[onClick] have max selectLimit =  " + iH);
            int iK = a3aVarG.k();
            iin.e(jf8.a().getResources().getQuantityString(this.n, iK, Integer.valueOf(iK)));
            view.setBackgroundColor(this.i.getColor(R$color.watch_face_album_mask_unselected_background));
            return;
        }
        boolean zIsChecked = checkBox.isChecked();
        boolean z = !zIsChecked;
        checkBox.setChecked(z);
        view.setBackgroundColor(this.i.getColor(!zIsChecked ? R$color.watch_face_album_mask_background : R$color.watch_face_album_mask_unselected_background));
        b bVar = this.k;
        if (bVar != null) {
            bVar.h0(i, imageItem, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(CheckBox checkBox, ImageItem imageItem, int i) {
        boolean zIsChecked = checkBox.isChecked();
        boolean z = !zIsChecked;
        checkBox.setChecked(z);
        if (zIsChecked) {
            this.l.remove(imageItem);
        } else {
            this.l.add(imageItem);
        }
        b bVar = this.k;
        if (bVar != null) {
            bVar.h0(i, imageItem, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(int i, View view) {
        b bVar = this.k;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ImageItem> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    public void setOnItemClickListener(b bVar) {
        this.k = bVar;
    }

    public void w(List<ImageItem> list) {
        if (list == null || list.size() == 0) {
            this.j = new ArrayList();
        } else {
            this.j = list;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, final int i) {
        ImageItem imageItem = this.j.get(i);
        if8.c(this.i, imageItem.mUriPath, viewHolder.i);
        if (this.m == 0) {
            if (a3a.g().j().contains(imageItem)) {
                viewHolder.k.setBackgroundColor(this.i.getColor(R$color.watch_face_album_mask_background));
                viewHolder.j.setChecked(true);
            } else {
                viewHolder.k.setBackgroundColor(this.i.getColor(R$color.watch_face_album_mask_unselected_background));
                viewHolder.j.setChecked(false);
            }
        }
        viewHolder.l.setOnClickListener(new a(viewHolder, imageItem, i));
        viewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.n40
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.x(i, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_item_select_photo, viewGroup, false));
    }
}
