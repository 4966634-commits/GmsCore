package com.heytap.sports.record.details.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.reflect.TypeToken;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.SwimExtra;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.R$color;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.bean.FitnessAction;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.sr;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002+,B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001e\u0010&\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010%¨\u0006-"}, d2 = {"Lcom/heytap/sports/record/details/adapter/ActionDetailAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/sports/record/details/adapter/ActionDetailAdapter$ViewHolder;", "Landroid/content/Context;", "context", "", "sportMode", "<init>", "(Landroid/content/Context;I)V", "", "data", "v", "(Ljava/lang/String;)I", "Landroid/view/ViewGroup;", "parent", "viewType", "u", "(Landroid/view/ViewGroup;I)Lcom/heytap/sports/record/details/adapter/ActionDetailAdapter$ViewHolder;", "holder", "position", "", "t", "(Lcom/heytap/sports/record/details/adapter/ActionDetailAdapter$ViewHolder;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "swimType", CmcdData.STREAMING_FORMAT_SS, "(I)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", "I", "", "Lcom/oplus/aiunit/vision/sr;", "k", "Ljava/util/List;", "list", "Lcom/heytap/sports/record/details/bean/FitnessAction;", CmcdData.STREAM_TYPE_LIVE, "fitnessActions", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ViewHolder", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActionDetailAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionDetailAdapter.kt\ncom/heytap/sports/record/details/adapter/ActionDetailAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
/* loaded from: classes7.dex */
public final class ActionDetailAdapter extends RecyclerView.Adapter<ViewHolder> {
    public static final int n = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: j, reason: from kotlin metadata */
    public final int sportMode;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public List<sr> list;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public List<FitnessAction> fitnessActions;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/heytap/sports/record/details/adapter/ActionDetailAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "G", "()Landroid/widget/TextView;", Constants.EXTRA_INTENT_ACTION, "j", "H", "swimType", "k", "I", "timeLong", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView action;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final TextView swimType;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final TextView timeLong;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_action_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.action = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_action_swim_type);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.swimType = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_action_traintime);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.timeLong = (TextView) viewFindViewById3;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final TextView getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final TextView getSwimType() {
            return this.swimType;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final TextView getTimeLong() {
            return this.timeLong;
        }
    }

    public ActionDetailAdapter(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.sportMode = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<FitnessAction> list = this.fitnessActions;
        if (list != null) {
            return list.size();
        }
        List<sr> list2 = this.list;
        if (list2 != null) {
            return list2.size() + 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position;
    }

    public final String s(int swimType) {
        if (swimType == 1) {
            String string = this.context.getString(R$string.sports_record_swim_stroke_freestyle);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (swimType == 2) {
            String string2 = this.context.getString(R$string.sports_record_swim_stroke_breaststroke);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (swimType == 3) {
            String string3 = this.context.getString(R$string.sports_record_swim_stroke_butterfly);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (swimType == 4) {
            String string4 = this.context.getString(R$string.sports_record_swim_stroke_backstroke);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        if (swimType != 5) {
            String string5 = this.context.getString(R$string.sports_record_swim_stroke_others);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return string5;
        }
        String string6 = this.context.getString(R$string.sports_record_swim_stroke_medley_stroke);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        return string6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        sr srVar;
        sr srVar2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getSwimType().setVisibility(8);
        if (!bfk.l(this.sportMode)) {
            List<FitnessAction> list = this.fitnessActions;
            FitnessAction fitnessAction = list != null ? list.get(position) : null;
            holder.getAction().setText(fitnessAction != null ? fitnessAction.getName() : null);
            if ((fitnessAction != null ? fitnessAction.getActionType() : 0) > 0) {
                holder.getTimeLong().setVisibility(0);
                holder.getAction().setTextColor(this.context.getColor(R$color.sports_record_action_title));
            } else {
                holder.getTimeLong().setVisibility(8);
                holder.getAction().setTextColor(this.context.getColor(R$color.sports_record_action_text));
            }
            holder.getTimeLong().setText(fitnessAction != null ? fitnessAction.m4852getDuration() : null);
            return;
        }
        if (position == 0) {
            holder.getAction().setText(this.context.getString(R$string.sports_record_swim_train_number));
            holder.getTimeLong().setText(this.context.getString(R$string.sports_record_swim_train_timelong));
            TextView action = holder.getAction();
            Context context = this.context;
            int i = R$color.sports_record_action_title;
            action.setTextColor(context.getColor(i));
            holder.getTimeLong().setTextColor(this.context.getColor(i));
            List<sr> list2 = this.list;
            if (list2 == null || (srVar2 = list2.get(position)) == null || srVar2.getSwimType() != -1) {
                holder.getSwimType().setVisibility(0);
                holder.getSwimType().setText(this.context.getString(R$string.sports_record_swim_type));
                holder.getSwimType().setTextColor(this.context.getColor(i));
                return;
            }
            return;
        }
        List<sr> list3 = this.list;
        sr srVar3 = list3 != null ? list3.get(position - 1) : null;
        holder.getAction().setText(String.valueOf(position));
        holder.getTimeLong().setText(yyk.r((int) (srVar3 != null ? srVar3.getDuration() : 0L)));
        TextView action2 = holder.getAction();
        Context context2 = this.context;
        int i2 = R$color.sports_record_action_text;
        action2.setTextColor(context2.getColor(i2));
        holder.getTimeLong().setTextColor(this.context.getColor(i2));
        List<sr> list4 = this.list;
        if (list4 == null || (srVar = list4.get(position - 1)) == null || srVar.getSwimType() != -1) {
            holder.getSwimType().setVisibility(0);
            holder.getSwimType().setText(s(srVar3 != null ? srVar3.getSwimType() : -1));
            holder.getSwimType().setTextColor(this.context.getColor(i2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0 && this.sportMode == 104) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.sports_item_record_action_title, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new ViewHolder(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.sports_item_record_action, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new ViewHolder(viewInflate2);
    }

    public final int v(@NotNull String data) {
        String lstActions;
        String runExtra;
        SwimExtra swimExtra;
        List arrayList;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!bfk.l(this.sportMode)) {
            SportMetaData sportMetaData = (SportMetaData) nk8.a(data, SportMetaData.class);
            if (sportMetaData != null && (lstActions = sportMetaData.getLstActions()) != null) {
                this.fitnessActions = (List) nk8.b(lstActions, new TypeToken<List<FitnessAction>>() { // from class: com.heytap.sports.record.details.adapter.ActionDetailAdapter$parseData$2$1$1
                }.getType());
            }
            List<FitnessAction> list = this.fitnessActions;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
        this.list = new ArrayList();
        TrackMetaData trackMetaData = (TrackMetaData) nk8.a(data, TrackMetaData.class);
        if (trackMetaData != null && (runExtra = trackMetaData.getRunExtra()) != null && (swimExtra = (SwimExtra) nk8.a(runExtra, SwimExtra.class)) != null) {
            String lapDetail = swimExtra.getLapDetail();
            Intrinsics.checkNotNullExpressionValue(lapDetail, "getLapDetail(...)");
            List<String> listSplit$default = StringsKt.split$default((CharSequence) lapDetail, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
            String swimType = swimExtra.getSwimType();
            if (swimType == null || (arrayList = StringsKt.split$default((CharSequence) swimType, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null)) == null) {
                arrayList = new ArrayList();
            }
            if (arrayList.size() == listSplit$default.size()) {
                int size = listSplit$default.size();
                for (int i = 0; i < size; i++) {
                    try {
                        List<sr> list2 = this.list;
                        if (list2 != null) {
                            sr srVar = new sr(0, null, 0L, 7, null);
                            srVar.c(Long.parseLong((String) listSplit$default.get(i)));
                            srVar.d(Integer.parseInt((String) arrayList.get(i)));
                            list2.add(srVar);
                        }
                    } catch (NumberFormatException e) {
                        f2b.c("ActionDetailAdapter", e.getMessage());
                    }
                }
            } else {
                for (String str : listSplit$default) {
                    try {
                        List<sr> list3 = this.list;
                        if (list3 != null) {
                            sr srVar2 = new sr(0, null, 0L, 7, null);
                            srVar2.c(Long.parseLong(str));
                            list3.add(srVar2);
                        }
                    } catch (NumberFormatException e2) {
                        f2b.c("ActionDetailAdapter", e2.getMessage());
                    }
                }
            }
        }
        List<sr> list4 = this.list;
        if (list4 != null) {
            return list4.size();
        }
        return 0;
    }
}
