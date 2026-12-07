package com.heytap.health.settings.watch.calendar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.calendar.Calendar;
import com.google.android.libraries.wear.companion.calendar.CalendarSyncModel;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.watch.calendar.CalendarSyncAdapter;
import com.oplus.aiunit.vision.CalendarSyncData;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\b\u000b\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004/012B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*¨\u00063"}, d2 = {"Lcom/heytap/health/settings/watch/calendar/CalendarSyncAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/lifecycle/LifecycleOwner;", "lifeCycle", "Lcom/google/android/libraries/wear/companion/calendar/CalendarSyncModel;", "calendarSyncModel", "Lcom/google/android/libraries/wear/companion/settings/manager/WatchSettingsModel;", "settingsModel", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Lcom/google/android/libraries/wear/companion/calendar/CalendarSyncModel;Lcom/google/android/libraries/wear/companion/settings/manager/WatchSettingsModel;)V", "", "y", "()V", "", "Lcom/oplus/aiunit/vision/en2;", "dataList", "z", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "x", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/LifecycleOwner;", "j", "Lcom/google/android/libraries/wear/companion/calendar/CalendarSyncModel;", "k", "Lcom/google/android/libraries/wear/companion/settings/manager/WatchSettingsModel;", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "mDataList", CmcdData.OBJECT_TYPE_MANIFEST, "mExpandableDataList", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "MainSwitchHolder", "AccountHolder", "CalendarHolder", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CalendarSyncAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int o = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final LifecycleOwner lifeCycle;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CalendarSyncModel calendarSyncModel;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final WatchSettingsModel settingsModel;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<CalendarSyncData> mDataList;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<CalendarSyncData> mExpandableDataList;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/heytap/health/settings/watch/calendar/CalendarSyncAdapter$AccountHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "G", "()Landroid/widget/TextView;", "tvTitle", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AccountHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccountHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final TextView getTvTitle() {
            return this.tvTitle;
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/settings/watch/calendar/CalendarSyncAdapter$CalendarHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "H", "()Landroid/widget/TextView;", "tvTitle", "Lcom/coui/appcompat/checkbox/COUICheckBox;", "j", "Lcom/coui/appcompat/checkbox/COUICheckBox;", "G", "()Lcom/coui/appcompat/checkbox/COUICheckBox;", "checkBox", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CalendarHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView tvTitle;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final COUICheckBox checkBox;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CalendarHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.check_box);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.checkBox = (COUICheckBox) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final COUICheckBox getCheckBox() {
            return this.checkBox;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final TextView getTvTitle() {
            return this.tvTitle;
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/settings/watch/calendar/CalendarSyncAdapter$MainSwitchHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "tvTitle", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "j", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "G", "()Lcom/coui/appcompat/couiswitch/COUISwitch;", "switch", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MainSwitchHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView tvTitle;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final COUISwitch switch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MainSwitchHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.loading_switch);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.switch = (COUISwitch) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final COUISwitch getSwitch() {
            return this.switch;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/settings/watch/calendar/CalendarSyncAdapter$b", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements COUISwitch.d {
        public final /* synthetic */ RecyclerView.ViewHolder b;

        public b(RecyclerView.ViewHolder viewHolder) {
            this.b = viewHolder;
        }

        public static final Unit d(RecyclerView.ViewHolder viewHolder, CalendarSyncAdapter calendarSyncAdapter, SuccessOrFailure successOrFailure) {
            MainSwitchHolder mainSwitchHolder = (MainSwitchHolder) viewHolder;
            mainSwitchHolder.getSwitch().H();
            if (successOrFailure.isSuccess()) {
                if (mainSwitchHolder.getSwitch().isChecked()) {
                    calendarSyncAdapter.y();
                } else {
                    calendarSyncAdapter.x();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            WatchSettingsModel watchSettingsModel = CalendarSyncAdapter.this.settingsModel;
            SharedSetting<Boolean> SETTING_CALENDAR_SYNC = SyncApi.SETTING_CALENDAR_SYNC;
            Intrinsics.checkNotNullExpressionValue(SETTING_CALENDAR_SYNC, "SETTING_CALENDAR_SYNC");
            LiveData<SuccessOrFailure> liveData = watchSettingsModel.set(SETTING_CALENDAR_SYNC, Boolean.valueOf(!((MainSwitchHolder) this.b).getSwitch().isChecked())).toLiveData();
            LifecycleOwner lifecycleOwner = CalendarSyncAdapter.this.lifeCycle;
            final RecyclerView.ViewHolder viewHolder = this.b;
            final CalendarSyncAdapter calendarSyncAdapter = CalendarSyncAdapter.this;
            liveData.observe(lifecycleOwner, new d(new Function1() { // from class: com.oplus.aiunit.vision.dn2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CalendarSyncAdapter.b.d(viewHolder, calendarSyncAdapter, (SuccessOrFailure) obj);
                }
            }));
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/settings/watch/calendar/CalendarSyncAdapter$c", "Lcom/coui/appcompat/checkbox/COUICheckBox$c;", "Lcom/coui/appcompat/checkbox/COUICheckBox;", "buttonView", "", "getState", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/coui/appcompat/checkbox/COUICheckBox;I)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements COUICheckBox.c {
        public final /* synthetic */ Calendar a;
        public final /* synthetic */ CalendarSyncData b;
        public final /* synthetic */ CalendarSyncAdapter c;

        public c(Calendar calendar, CalendarSyncData calendarSyncData, CalendarSyncAdapter calendarSyncAdapter) {
            this.a = calendar;
            this.b = calendarSyncData;
            this.c = calendarSyncAdapter;
        }

        @Override // com.coui.appcompat.checkbox.COUICheckBox.c
        public void a(COUICheckBox buttonView, int getState) {
            Intrinsics.checkNotNullParameter(buttonView, "buttonView");
            if (buttonView.isPressed()) {
                f2b.c("CalendarSyncAdapter", "onStateChanged calendar name " + this.a.getName() + " state " + getState);
                if (getState == 0) {
                    this.b.g(false);
                    this.c.calendarSyncModel.disable(this.a);
                } else {
                    if (getState != 2) {
                        return;
                    }
                    this.b.g(true);
                    this.c.calendarSyncModel.enable(this.a);
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public CalendarSyncAdapter(@NotNull LifecycleOwner lifeCycle, @NotNull CalendarSyncModel calendarSyncModel, @NotNull WatchSettingsModel settingsModel) {
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        Intrinsics.checkNotNullParameter(calendarSyncModel, "calendarSyncModel");
        Intrinsics.checkNotNullParameter(settingsModel, "settingsModel");
        this.lifeCycle = lifeCycle;
        this.calendarSyncModel = calendarSyncModel;
        this.settingsModel = settingsModel;
        this.mDataList = new ArrayList();
        this.mExpandableDataList = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        if (this.mDataList.size() != 1 || this.mExpandableDataList.size() <= 0) {
            return;
        }
        this.mDataList.addAll(this.mExpandableDataList);
        notifyItemRangeInserted(1, this.mExpandableDataList.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        return this.mDataList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        CalendarSyncData calendarSyncData = this.mDataList.get(position);
        if (calendarSyncData.getIsMainSwitch()) {
            return 1;
        }
        return calendarSyncData.getIsAccount() ? 2 : 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Calendar calendar;
        Intrinsics.checkNotNullParameter(holder, "holder");
        CalendarSyncData calendarSyncData = this.mDataList.get(position);
        if (holder instanceof MainSwitchHolder) {
            MainSwitchHolder mainSwitchHolder = (MainSwitchHolder) holder;
            mainSwitchHolder.getSwitch().setLoadingStyle(true);
            mainSwitchHolder.getSwitch().setChecked(calendarSyncData.getMainSwitchEnable());
            mainSwitchHolder.getSwitch().setOnLoadingStateChangedListener(new b(holder));
            return;
        }
        if (holder instanceof AccountHolder) {
            ((AccountHolder) holder).getTvTitle().setText(calendarSyncData.getAccountName());
            return;
        }
        if (!(holder instanceof CalendarHolder) || (calendar = calendarSyncData.getCalendar()) == null) {
            return;
        }
        CalendarHolder calendarHolder = (CalendarHolder) holder;
        calendarHolder.getTvTitle().setText(calendar.getName());
        calendarHolder.getCheckBox().setChecked(calendarSyncData.getIsCalendarEnable());
        calendarHolder.getCheckBox().setOnStateChangeListener(new c(calendar, calendarSyncData, this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.settings_item_calendar_main_switch, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new MainSwitchHolder(viewInflate);
        }
        if (viewType != 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.settings_item_calendar_secondary_switch, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new CalendarHolder(viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R$layout.settings_item_calendar_account_name, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
        return new AccountHolder(viewInflate3);
    }

    public final void x() {
        int size = this.mDataList.size();
        if (size > 1) {
            CalendarSyncData calendarSyncDataRemove = this.mDataList.remove(0);
            this.mDataList.clear();
            this.mDataList.add(calendarSyncDataRemove);
            notifyItemRangeRemoved(1, size - 1);
        }
    }

    public final void z(@NotNull List<CalendarSyncData> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.mExpandableDataList.clear();
        this.mDataList.clear();
        if (dataList.size() > 1) {
            this.mExpandableDataList.addAll(dataList.subList(1, dataList.size()));
            if (dataList.get(0).getMainSwitchEnable()) {
                this.mDataList.addAll(dataList);
            } else {
                this.mDataList.add(dataList.get(0));
            }
        } else {
            this.mDataList.addAll(dataList);
        }
        notifyItemRangeInserted(0, this.mDataList.size());
    }
}
