package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.mmj;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001:\u0002-+B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010$\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J;\u0010'\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/mmj;", "Landroid/widget/BaseExpandableListAdapter;", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "", "Lcom/oplus/aiunit/vision/ykj;", "data", "Lcom/oplus/aiunit/vision/uw9;", "controlListener", "<init>", "(Landroidx/fragment/app/FragmentActivity;Ljava/util/List;Lcom/oplus/aiunit/vision/uw9;)V", "", "getGroupCount", "()I", "groupPosition", "getChildrenCount", "(I)I", "", "getGroup", "(I)Ljava/lang/Object;", "childPosition", "getChild", "(II)Ljava/lang/Object;", "", "getGroupId", "(I)J", "getChildId", "(II)J", "", "hasStableIds", "()Z", "isExpanded", "Landroid/view/View;", "convertView", "Landroid/view/ViewGroup;", "parent", "getGroupView", "(IZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "isLastChild", "getChildView", "(IIZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "isChildSelectable", "(II)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/fragment/app/FragmentActivity;", "b", "Ljava/util/List;", "c", "Lcom/oplus/aiunit/vision/uw9;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class mmj extends BaseExpandableListAdapter {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FragmentActivity fragmentActivity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<ykj> data;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final uw9 controlListener;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0014\u0010\u0019\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\rR\u0014\u0010\u001b\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/mmj$a;", "", "Landroid/view/View;", "view", "<init>", "(Lcom/oplus/aiunit/vision/mmj;Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/ykj;", "dataItem", "", "c", "(Lcom/oplus/aiunit/vision/ykj;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/widget/TextView;", "tvSnoreNumValue", "b", "tvSnoreDbRangeValue", "tvAlreadyDeleteTips", "Landroid/widget/SeekBar;", "d", "Landroid/widget/SeekBar;", "seekBar", "e", "tvAudioStartTime", "f", "tvAudioEntTime", "g", "btnDelete", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/ykj;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final TextView tvSnoreNumValue;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final TextView tvSnoreDbRangeValue;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final TextView tvAlreadyDeleteTips;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final SeekBar seekBar;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final TextView tvAudioStartTime;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final TextView tvAudioEntTime;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final TextView btnDelete;

        /* renamed from: h, reason: from kotlin metadata */
        @Nullable
        public ykj dataItem;
        public final /* synthetic */ mmj i;

        public a(@NotNull mmj mmjVar, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.i = mmjVar;
            View viewFindViewById = view.findViewById(com.heytap.health.sleep.R$id.tv_snore_num_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvSnoreNumValue = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(com.heytap.health.sleep.R$id.tv_snore_db_range_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvSnoreDbRangeValue = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(com.heytap.health.sleep.R$id.tv_already_delete_tips);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvAlreadyDeleteTips = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(com.heytap.health.sleep.R$id.seekBar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.seekBar = (SeekBar) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(com.heytap.health.sleep.R$id.tv_audio_start_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.tvAudioStartTime = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(com.heytap.health.sleep.R$id.tv_audio_ent_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.tvAudioEntTime = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(com.heytap.health.sleep.R$id.btn_delete);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.btnDelete = (TextView) viewFindViewById7;
        }

        public static final boolean d(View view, MotionEvent motionEvent) {
            return true;
        }

        public static final void e(mmj mmjVar, ykj ykjVar, View view) {
            mmjVar.controlListener.d(ykjVar);
        }

        @SuppressLint({"SetTextI18n", "ClickableViewAccessibility"})
        public final void c(@NotNull final ykj dataItem) {
            Intrinsics.checkNotNullParameter(dataItem, "dataItem");
            this.dataItem = dataItem;
            this.tvSnoreNumValue.setText(c3d.h(dataItem.m()));
            this.tvSnoreDbRangeValue.setText(c3d.b(dataItem.i(), dataItem.h()));
            ir0 ir0VarA = dataItem.a();
            if (ir0VarA == null) {
                this.tvAlreadyDeleteTips.setVisibility(0);
                this.tvAudioStartTime.setVisibility(8);
                this.tvAudioEntTime.setVisibility(8);
                this.seekBar.setVisibility(8);
                this.btnDelete.setVisibility(8);
                return;
            }
            this.tvAlreadyDeleteTips.setVisibility(8);
            this.tvAudioStartTime.setVisibility(0);
            this.tvAudioEntTime.setVisibility(0);
            this.seekBar.setVisibility(0);
            this.btnDelete.setVisibility(0);
            this.tvAudioStartTime.setText("0:00");
            this.tvAudioEntTime.setText(op9.d(ir0VarA.e() * 1000, "mm:ss"));
            this.seekBar.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.kmj
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return mmj.a.d(view, motionEvent);
                }
            });
            this.seekBar.setProgress(ir0VarA.k());
            this.seekBar.setMax(100);
            TextView textView = this.btnDelete;
            final mmj mmjVar = this.i;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lmj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    mmj.a.e(mmjVar, dataItem, view);
                }
            });
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/mmj$b;", "", "Landroid/view/View;", "view", "<init>", "(Lcom/oplus/aiunit/vision/mmj;Landroid/view/View;)V", "", "position", "Lcom/oplus/aiunit/vision/ykj;", "dataItem", "", "b", "(ILcom/oplus/aiunit/vision/ykj;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/widget/TextView;", "tvTime", "tvDuration", "c", "tvAlreadyDelete", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "ivPlay", "e", "Lcom/oplus/aiunit/vision/ykj;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final TextView tvTime;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final TextView tvDuration;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final TextView tvAlreadyDelete;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final ImageView ivPlay;

        /* renamed from: e, reason: from kotlin metadata */
        @Nullable
        public ykj dataItem;
        public final /* synthetic */ mmj f;

        public b(@NotNull mmj mmjVar, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f = mmjVar;
            View viewFindViewById = view.findViewById(com.heytap.health.sleep.R$id.tv_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTime = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(com.heytap.health.sleep.R$id.tv_duration);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvDuration = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(com.heytap.health.sleep.R$id.tv_already_delete);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvAlreadyDelete = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(com.heytap.health.sleep.R$id.iv_play);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.ivPlay = (ImageView) viewFindViewById4;
        }

        public static final void c(ykj ykjVar, mmj mmjVar, int i, View view) {
            if (ykjVar.a().n()) {
                mmjVar.controlListener.a(ykjVar.a());
            } else {
                mmjVar.controlListener.c(i, ykjVar.a());
            }
        }

        public final void b(final int position, @NotNull final ykj dataItem) {
            Intrinsics.checkNotNullParameter(dataItem, "dataItem");
            this.dataItem = dataItem;
            this.tvTime.setText(op9.d(dataItem.o(), "HH:mm:ss"));
            int iD = dataItem.d() > 0 ? ((int) (dataItem.d() / 1000)) - 1 : 0;
            this.tvDuration.setText(this.f.fragmentActivity.getResources().getQuantityString(com.heytap.health.health_base.R$plurals.health_base_unit_second, iD, Integer.valueOf(iD)));
            if (dataItem.a() == null) {
                this.tvAlreadyDelete.setVisibility(0);
                this.ivPlay.setVisibility(8);
                if (dataItem.p()) {
                    dataItem.c();
                    return;
                }
                return;
            }
            this.tvAlreadyDelete.setVisibility(8);
            this.ivPlay.setVisibility(0);
            if (dataItem.a().n()) {
                this.ivPlay.setImageResource(com.heytap.health.sleep.R$drawable.health_sleep_ic_snore_play);
            } else {
                this.ivPlay.setImageResource(com.heytap.health.sleep.R$drawable.health_sleep_ic_black_arrow);
            }
            ImageView imageView = this.ivPlay;
            final mmj mmjVar = this.f;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nmj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    mmj.b.c(dataItem, mmjVar, position, view);
                }
            });
        }
    }

    public mmj(@NotNull FragmentActivity fragmentActivity, @NotNull List<ykj> data, @NotNull uw9 controlListener) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(controlListener, "controlListener");
        this.fragmentActivity = fragmentActivity;
        this.data = data;
        this.controlListener = controlListener;
    }

    @Override // android.widget.ExpandableListAdapter
    @NotNull
    public Object getChild(int groupPosition, int childPosition) {
        return this.data.get(groupPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int groupPosition, int childPosition) {
        return groupPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    @NotNull
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, @Nullable View convertView, @Nullable ViewGroup parent) {
        if (convertView == null) {
            convertView = this.fragmentActivity.getLayoutInflater().inflate(com.heytap.health.sleep.R$layout.health_sleep_act_snore_frg_child_item_view, (ViewGroup) null, false);
            Intrinsics.checkNotNull(convertView);
            convertView.setTag(new a(this, convertView));
        }
        Object tag = convertView.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.heytap.health.sleep.snore.adapter.SnoreFrgAdapter2.ChildViewHolder");
        a aVar = (a) tag;
        if (this.data.size() > groupPosition) {
            aVar.c(this.data.get(groupPosition));
        }
        return convertView;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int groupPosition) {
        return 1;
    }

    @Override // android.widget.ExpandableListAdapter
    @NotNull
    public Object getGroup(int groupPosition) {
        return this.data.get(groupPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.data.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    @NotNull
    public View getGroupView(int groupPosition, boolean isExpanded, @Nullable View convertView, @Nullable ViewGroup parent) {
        if (convertView == null) {
            convertView = this.fragmentActivity.getLayoutInflater().inflate(com.heytap.health.sleep.R$layout.health_sleep_act_snore_frg_group_item_view, (ViewGroup) null, false);
            Intrinsics.checkNotNull(convertView);
            convertView.setTag(new b(this, convertView));
        }
        Object tag = convertView.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.heytap.health.sleep.snore.adapter.SnoreFrgAdapter2.GroupViewHolder");
        b bVar = (b) tag;
        if (this.data.size() > groupPosition) {
            bVar.b(groupPosition, this.data.get(groupPosition));
        }
        return convertView;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return false;
    }
}
