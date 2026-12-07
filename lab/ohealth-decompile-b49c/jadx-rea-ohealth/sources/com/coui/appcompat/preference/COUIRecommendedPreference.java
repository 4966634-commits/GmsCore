package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.oplus.aiunit.vision.zb2;
import com.support.preference.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$layout;
import com.support.preference.R$string;
import com.support.preference.R$style;
import com.support.preference.R$styleable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class COUIRecommendedPreference extends Preference {
    public List<c> i;
    public float j;
    public int k;
    public COUIRecommendedDrawable l;
    public String m;

    public interface a {
    }

    public static class b extends RecyclerView.Adapter<d> {
        public Context i;
        public float j;
        public int k;
        public List<c> l = new ArrayList();

        public class a implements View.OnClickListener {
            public final /* synthetic */ c i;

            public a(c cVar) {
                this.i = cVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.b(this.i);
            }
        }

        public b(Context context, List<c> list, String str, float f, int i) {
            this.i = context;
            this.j = f;
            this.k = i;
            u(list, str);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.l.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return i == 0 ? 0 : 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull d dVar, int i) {
            c cVar = this.l.get(i);
            dVar.i.setText(cVar.a);
            dVar.j.setRadius(this.j);
            dVar.j.setBackgroundColor(this.k);
            if (i <= 0) {
                if (i == 0) {
                    dVar.j.setClickable(false);
                    dVar.j.setPositionInGroup(1);
                    return;
                }
                return;
            }
            if (i == getItemCount() - 1) {
                dVar.j.setPositionInGroup(3);
                dVar.j.setPaddingRelative(dVar.j.getPaddingStart(), dVar.j.getPaddingTop(), dVar.j.getPaddingEnd(), this.i.getResources().getDimensionPixelOffset(R$dimen.recommended_recyclerView_padding_bottom));
            } else if (dVar.j.getPaddingBottom() == this.i.getResources().getDimensionPixelOffset(R$dimen.recommended_recyclerView_padding_bottom)) {
                dVar.j.setPaddingRelative(dVar.j.getPaddingStart(), dVar.j.getPaddingTop(), dVar.j.getPaddingEnd(), 0);
                dVar.j.setPositionInGroup(2);
            } else {
                dVar.j.setPositionInGroup(2);
            }
            dVar.j.setOnClickListener(new a(cVar));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return i == 0 ? new d(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_recommended_head_textview, viewGroup, false)) : new d(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_recommended_common_textview, viewGroup, false));
        }

        public void u(List<c> list, String str) {
            this.l.clear();
            if (list != null) {
                this.l.addAll(list);
                this.l.add(0, new c(str));
            }
            notifyDataSetChanged();
        }
    }

    public static class c {
        public String a;

        public c(String str) {
            this.a = str;
        }

        public static /* synthetic */ a b(c cVar) {
            cVar.getClass();
            return null;
        }
    }

    public static class d extends RecyclerView.ViewHolder {
        public TextView i;
        public COUICardListSelectedItemLayout j;

        public class a extends View.AccessibilityDelegate {
            public a() {
            }

            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
            }
        }

        public d(@NonNull View view) {
            super(view);
            this.j = (COUICardListSelectedItemLayout) view;
            TextView textView = (TextView) view.findViewById(R$id.txt_content);
            this.i = textView;
            textView.setAccessibilityDelegate(new a());
            this.j.setClickable(true);
        }
    }

    public COUIRecommendedPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiRecommendedPreferenceStyle);
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        RecyclerView recyclerView = (RecyclerView) preferenceViewHolder.itemView;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null) {
            recyclerView.setHasFixedSize(true);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            recyclerView.setAdapter(new b(getContext(), this.i, this.m, this.j, this.k));
        } else {
            ((b) adapter).u(this.i, this.m);
        }
        recyclerView.setFocusable(false);
    }

    public COUIRecommendedPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUIRecommendedPreference);
    }

    public COUIRecommendedPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        setLayoutResource(R$layout.coui_recommended_preference_layout);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIRecommendedPreference, i, 0);
        this.j = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIRecommendedPreference_recommendedCardBgRadius, zb2.c(getContext(), com.support.appcompat.R$attr.couiRoundCornerM));
        this.k = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIRecommendedPreference_recommendedCardBgColor, zb2.a(getContext(), com.support.appcompat.R$attr.couiColorContainer4));
        this.l = new COUIRecommendedDrawable(this.j, this.k);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUIRecommendedPreference_recommendedHeaderTitle);
        this.m = string;
        if (string == null) {
            this.m = getContext().getResources().getString(R$string.bottom_recommended_header_title);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
