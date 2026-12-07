package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import android.widget.ImageView;
import android.widget.TextView;
import com.heytap.health.watch0.watchface.business.album.bean.ImageFolder;
import java.util.List;

/* loaded from: classes2.dex */
public class d1a extends BaseAdapter {
    public Activity i;
    public LayoutInflater j;
    public List<ImageFolder> k;
    public int l = 0;

    public static class a {
        public ImageView a;
        public TextView b;
        public TextView c;
        public CheckedTextView d;

        public a(View view) {
            this.a = (ImageView) view.findViewById(com.heytap.health.watch0.watchface.R$id.iv_cover);
            this.b = (TextView) view.findViewById(com.heytap.health.watch0.watchface.R$id.tv_folder_name);
            this.c = (TextView) view.findViewById(com.heytap.health.watch0.watchface.R$id.tv_image_count);
            this.d = (CheckedTextView) view.findViewById(com.heytap.health.watch0.watchface.R$id.iv_folder_check);
            view.setTag(this);
        }
    }

    public d1a(Activity activity, List<ImageFolder> list) {
        this.i = activity;
        this.k = list;
        this.j = (LayoutInflater) activity.getSystemService("layout_inflater");
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ImageFolder getItem(int i) {
        return this.k.get(i);
    }

    public int c() {
        return this.l;
    }

    public void d(List<ImageFolder> list) {
        if (list == null || list.size() <= 0) {
            List<ImageFolder> list2 = this.k;
            if (list2 != null) {
                list2.clear();
            }
        } else {
            this.k = list;
        }
        notifyDataSetChanged();
    }

    public void e(int i) {
        if (this.l == i) {
            return;
        }
        this.l = i;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ImageFolder> list = this.k;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = this.j.inflate(com.heytap.health.watch0.watchface.R$layout.watch_face_op_adapter_folder_image_item, viewGroup, false);
            aVar = new a(view);
        } else {
            aVar = (a) view.getTag();
        }
        ImageFolder item = getItem(i);
        aVar.b.setText(item.mName);
        aVar.c.setText(String.valueOf(item.mImages.size()));
        hf8.b(this.i, item.mCover.mUriPath, aVar.a);
        aVar.d.setChecked(this.l == i);
        return view;
    }
}
