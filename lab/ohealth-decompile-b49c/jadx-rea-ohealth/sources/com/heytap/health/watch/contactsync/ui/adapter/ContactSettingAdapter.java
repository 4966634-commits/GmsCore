package com.heytap.health.watch.contactsync.ui.adapter;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.heytap.health.watch.contactsync.R$drawable;
import com.heytap.health.watch.contactsync.R$id;
import com.heytap.health.watch.contactsync.R$layout;
import com.heytap.health.watch.contactsync.R$string;
import com.heytap.health.watch.contactsync.ui.bean.ContactItemBean;
import com.heytap.health.watch.contactsync.ui.model.ContactViewModel;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class ContactSettingAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public int i = 1;
    public List<ContactItemBean> j = new ArrayList();
    public ContactViewModel k;
    public a l;

    public class CommonHolder extends RecyclerView.ViewHolder {
        public final TextView i;
        public final COUICheckBox j;
        public final ImageView k;
        public String l;
        public String m;
        public String n;
        public AnimatorSet o;
        public AnimatorSet p;

        public class a implements View.OnLongClickListener {
            public final /* synthetic */ ContactSettingAdapter i;

            public a(ContactSettingAdapter contactSettingAdapter) {
                this.i = contactSettingAdapter;
            }

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                CommonHolder commonHolder = CommonHolder.this;
                a aVar = ContactSettingAdapter.this.l;
                if (aVar == null) {
                    return false;
                }
                aVar.k1(commonHolder.getLayoutPosition());
                return true;
            }
        }

        public CommonHolder(@NonNull View view) {
            super(view);
            this.l = "elevation";
            this.m = "scaleX";
            this.n = "scaleY";
            this.i = (TextView) view.findViewById(R$id.tv_contactsync_name);
            ImageView imageView = (ImageView) view.findViewById(R$id.iv_contactsync_move);
            this.k = imageView;
            this.j = (COUICheckBox) view.findViewById(R$id.cb_contactsync);
            view.setOnLongClickListener(new a(ContactSettingAdapter.this));
            imageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.g34
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.i.N(view2, motionEvent);
                }
            });
            K();
        }

        private void K() {
            M();
            L();
        }

        private void L() {
            this.p = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.itemView, this.m, 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.itemView, this.n, 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.itemView, this.l, 16.0f, 0.0f);
            this.p.setDuration(400L);
            this.p.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            this.p.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        }

        private void M() {
            this.o = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.itemView, this.l, 0.0f, 16.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.itemView, this.m, 1.0f, 1.1f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.itemView, this.n, 1.0f, 1.1f);
            objectAnimatorOfFloat3.setDuration(300L);
            objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
            this.o.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat);
        }

        public final /* synthetic */ boolean N(View view, MotionEvent motionEvent) {
            if (ContactSettingAdapter.this.l == null) {
                return false;
            }
            if (motionEvent.getAction() != 0) {
                return true;
            }
            ContactSettingAdapter.this.l.F8(this);
            return true;
        }

        public void O() {
            AnimatorSet animatorSet = this.o;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.o.end();
            }
            this.p.start();
        }

        public void P() {
            AnimatorSet animatorSet = this.p;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.p.end();
            }
            this.o.start();
        }
    }

    public static class NoResultHolder extends RecyclerView.ViewHolder {
        public final TextView i;

        public NoResultHolder(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_noresult_tip);
        }
    }

    public static class PersimissHolder extends RecyclerView.ViewHolder {
        public final Button i;
        public TextView j;

        public PersimissHolder(@NonNull View view) {
            super(view);
            this.i = (Button) view.findViewById(R$id.btn_permissions_open);
            this.j = (TextView) view.findViewById(R$id.tv_permissions_tip);
        }
    }

    public interface a {
        void F8(RecyclerView.ViewHolder viewHolder);

        void k1(int i);

        void l8();
    }

    public ContactSettingAdapter(ContactViewModel contactViewModel) {
        this.k = contactViewModel;
    }

    private void G(int i, boolean z) {
        this.j.get(i).setSelect(z);
        Iterator<ContactItemBean> it = this.j.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().isSelect()) {
                i2++;
            }
        }
        this.k.L().setValue(Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(RecyclerView.ViewHolder viewHolder, View view) {
        G(viewHolder.getLayoutPosition(), ((CommonHolder) viewHolder).j.isChecked());
    }

    public final /* synthetic */ void A(View view) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.l8();
        }
    }

    public void B(List<ContactItemBean> list) {
        List<ContactItemBean> list2 = this.j;
        if (list2 != list) {
            list2.clear();
            this.j.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void C(int i, int i2) {
        Collections.swap(this.j, i, i2);
        notifyItemMoved(i, i2);
    }

    public final void D(PersimissHolder persimissHolder, int i) throws Resources.NotFoundException {
        Context context = persimissHolder.itemView.getContext();
        String string = context.getResources().getString(R$string.watch_contactsync_contact_permission);
        SpannableString spannableString = new SpannableString(string + "\n" + context.getResources().getString(R$string.watch_contactsync_contact_permission_tip));
        spannableString.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), 12.0f), false), string.length(), spannableString.length(), 33);
        persimissHolder.j.setText(spannableString);
        persimissHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.d34
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.A(view);
            }
        });
    }

    public final void E(NoResultHolder noResultHolder, int i) throws Resources.NotFoundException {
        Context context = noResultHolder.itemView.getContext();
        String string = context.getResources().getString(R$string.watch_contactsync_contact_noresult);
        SpannableString spannableString = new SpannableString(string + "\n" + context.getResources().getString(R$string.watch_contactsync_contact_noresult_tip));
        spannableString.setSpan(new AbsoluteSizeSpan(oth.a(jf8.a(), 12.0f), false), string.length(), spannableString.length(), 33);
        noResultHolder.i.setText(spannableString);
    }

    public final void F(CommonHolder commonHolder, int i) {
        ContactItemBean contactItemBean = this.j.get(i);
        commonHolder.i.setText(contactItemBean.getName());
        commonHolder.j.setChecked(contactItemBean.isSelect());
        int i2 = x() ? 8 : 0;
        commonHolder.j.setVisibility(i2);
        commonHolder.k.setVisibility(i2);
    }

    public void H(int i) {
        this.i = i;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.j.get(i).getItemType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 1) {
            F((CommonHolder) viewHolder, i);
        } else if (itemViewType == 3) {
            D((PersimissHolder) viewHolder, i);
        } else {
            if (itemViewType != 4) {
                return;
            }
            E((NoResultHolder) viewHolder, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 3) {
            PersimissHolder persimissHolder = new PersimissHolder(layoutInflaterFrom.inflate(R$layout.watch_contactsync_item_nopermissions, viewGroup, false));
            Context context = viewGroup.getContext();
            Drawable drawable = ContextCompat.getDrawable(context, R$drawable.watch_contactsync_noresult);
            if (ml0.o(context)) {
                drawable.setAlpha(102);
            }
            persimissHolder.j.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
            return persimissHolder;
        }
        if (i != 4) {
            final CommonHolder commonHolder = new CommonHolder(layoutInflaterFrom.inflate(R$layout.watch_contactsync_item_result, viewGroup, false));
            commonHolder.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.e34
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.y(commonHolder, view);
                }
            });
            commonHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.f34
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.z(commonHolder, view);
                }
            });
            return commonHolder;
        }
        NoResultHolder noResultHolder = new NoResultHolder(layoutInflaterFrom.inflate(R$layout.watch_contactsync_item_noresult, viewGroup, false));
        Context context2 = viewGroup.getContext();
        Drawable drawable2 = ContextCompat.getDrawable(context2, R$drawable.watch_contactsync_noresult);
        if (ml0.o(context2)) {
            drawable2.setAlpha(102);
        }
        noResultHolder.i.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, drawable2, (Drawable) null, (Drawable) null);
        return noResultHolder;
    }

    public void setAdapterOnClickListener(a aVar) {
        this.l = aVar;
    }

    public List<ContactItemBean> v() {
        return this.j;
    }

    public boolean w() {
        return this.j.size() > 0 && this.j.get(0).getItemType() == 4;
    }

    public final boolean x() {
        return this.i == 1;
    }

    public final /* synthetic */ void z(RecyclerView.ViewHolder viewHolder, View view) {
        if (x()) {
            return;
        }
        COUICheckBox cOUICheckBox = ((CommonHolder) viewHolder).j;
        cOUICheckBox.setChecked(!cOUICheckBox.isChecked());
        G(viewHolder.getLayoutPosition(), cOUICheckBox.isChecked());
    }
}
