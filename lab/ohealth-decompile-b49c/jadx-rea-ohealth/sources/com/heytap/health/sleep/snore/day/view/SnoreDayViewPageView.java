package com.heytap.health.sleep.snore.day.view;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.health_base.R$style;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.heytap.health.healthbase.view.HealthBubbleView;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.snore.adapter.SnoreDayAdapter;
import com.heytap.health.sleep.snore.day.view.SnoreDayViewPageView;
import com.heytap.health.sleep.snore.day.viewmodel.SnoreDayControlModel;
import com.heytap.health.sleep.snore.day.viewmodel.SnoreDayViewModel;
import com.oplus.aiunit.vision.bmj;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.mp9;
import com.oplus.aiunit.vision.p76;
import com.oplus.aiunit.vision.quj;
import com.oplus.aiunit.vision.sij;
import com.oplus.aiunit.vision.tij;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u000eJ-\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\u000eJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\u000eJ\u000f\u0010!\u001a\u00020\nH\u0003¢\u0006\u0004\b!\u0010\u000eJ\u001f\u0010$\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001e\u00106\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010<R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0016\u0010\u001b\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010<R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\"\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0E0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020I0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010GR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lcom/heytap/health/sleep/snore/day/view/SnoreDayViewPageView;", "Lcom/oplus/aiunit/vision/sij;", "Lcom/heytap/health/base/base/BaseFragment;", "mFragment", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Landroid/view/ViewGroup;)V", "Lcom/oplus/aiunit/vision/tij;", "curSnoreDayBen", "", "D", "(Lcom/oplus/aiunit/vision/tij;)V", "C", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "view", "b", "(Landroid/view/View;)V", "w", "", "borderStartTime", "borderEndTime", "curDayStartTime", "curDayEndTime", ExifInterface.LONGITUDE_EAST, "(JJJJ)V", UserInfo.SEX_FEMALE, "u", "v", "B", "time", "dayNum", "y", "(JJ)J", "z", "Landroidx/recyclerview/widget/RecyclerView;", "g", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/sleep/snore/adapter/SnoreDayAdapter;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/sleep/snore/adapter/SnoreDayAdapter;", "adapter", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "bubbleView", "", "j", "Ljava/util/List;", "dataList", "Lcom/heytap/health/sleep/snore/day/viewmodel/SnoreDayViewModel;", "k", "Lcom/heytap/health/sleep/snore/day/viewmodel/SnoreDayViewModel;", "viewModel", CmcdData.STREAM_TYPE_LIVE, "J", CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "", TtmlNode.TAG_P, "Z", "isOsaEnable", "Landroidx/lifecycle/Observer;", "", "q", "Landroidx/lifecycle/Observer;", "dataResultObserver", "Lcom/oplus/aiunit/vision/bmj;", "r", "queryDataResultObserver", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "bottomSheetDialog", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoreDayViewPageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoreDayViewPageView.kt\ncom/heytap/health/sleep/snore/day/view/SnoreDayViewPageView\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,278:1\n106#2:279\n78#2,22:280\n106#2:302\n78#2,22:303\n106#2:325\n78#2,22:326\n106#2:348\n78#2,22:349\n*S KotlinDebug\n*F\n+ 1 SnoreDayViewPageView.kt\ncom/heytap/health/sleep/snore/day/view/SnoreDayViewPageView\n*L\n250#1:279\n250#1:280,22\n255#1:302\n255#1:303,22\n260#1:325\n260#1:326,22\n265#1:348\n265#1:349,22\n*E\n"})
/* loaded from: classes11.dex */
public final class SnoreDayViewPageView extends sij {

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recyclerView;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public SnoreDayAdapter adapter;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public List<tij> dataList;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public SnoreDayViewModel viewModel;

    /* renamed from: l, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: m, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: n, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: o, reason: from kotlin metadata */
    public long curDayEndTime;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean isOsaEnable;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public Observer<List<tij>> dataResultObserver;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public Observer<bmj> queryDataResultObserver;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/sleep/snore/day/view/SnoreDayViewPageView$a", "Lcom/oplus/aiunit/vision/mp9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements mp9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.mp9
        public void a() {
            hnh.m("health_sleep_share_preference").D("snore_risk_bubble_tips", true);
            SnoreDayViewPageView.this.C();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoreDayViewPageView(@NotNull BaseFragment mFragment, @NotNull ViewGroup viewGroup) {
        super(mFragment, viewGroup);
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.dataResultObserver = new Observer() { // from class: com.oplus.aiunit.vision.xij
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SnoreDayViewPageView.t(this.i, (List) obj);
            }
        };
        this.queryDataResultObserver = new Observer() { // from class: com.oplus.aiunit.vision.yij
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SnoreDayViewPageView.A(this.i, (bmj) obj);
            }
        };
    }

    public static final void A(SnoreDayViewPageView snoreDayViewPageView, bmj it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.c(snoreDayViewPageView.getTAG(), "queryResult code:" + it + ".code");
        if (it.a() == -8) {
            iin.e(snoreDayViewPageView.getFragmentActivity().getString(R$string.lib_base_network_error_and_tips));
        }
        List<tij> list = snoreDayViewPageView.dataList;
        Intrinsics.checkNotNull(list);
        for (tij tijVar : list) {
            f2b.c(snoreDayViewPageView.getTAG(), "queryResult item:" + tijVar);
        }
        snoreDayViewPageView.B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        if (this.bottomSheetDialog == null) {
            View viewInflate = getFragmentActivity().getLayoutInflater().inflate(R$layout.health_sleep_snore_risk_bubble_tips_dialog2, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_risk_level1);
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_risk_level2);
            TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_risk_level3);
            TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_risk_level4);
            quj qujVar = quj.a;
            String string = textView.getText().toString();
            int length = string.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) string.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            textView.setText(qujVar.a(string.subSequence(i, length + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar2 = quj.a;
            String string2 = textView2.getText().toString();
            int length2 = string2.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length2) {
                boolean z4 = Intrinsics.compare((int) string2.charAt(!z3 ? i2 : length2), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z4) {
                    i2++;
                } else {
                    z3 = true;
                }
            }
            textView2.setText(qujVar2.a(string2.subSequence(i2, length2 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar3 = quj.a;
            String string3 = textView3.getText().toString();
            int length3 = string3.length() - 1;
            int i3 = 0;
            boolean z5 = false;
            while (i3 <= length3) {
                boolean z6 = Intrinsics.compare((int) string3.charAt(!z5 ? i3 : length3), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    } else {
                        length3--;
                    }
                } else if (z6) {
                    i3++;
                } else {
                    z5 = true;
                }
            }
            textView3.setText(qujVar3.a(string3.subSequence(i3, length3 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar4 = quj.a;
            String string4 = textView4.getText().toString();
            int length4 = string4.length() - 1;
            int i4 = 0;
            boolean z7 = false;
            while (i4 <= length4) {
                boolean z8 = Intrinsics.compare((int) string4.charAt(!z7 ? i4 : length4), 32) <= 0;
                if (z7) {
                    if (!z8) {
                        break;
                    } else {
                        length4--;
                    }
                } else if (z8) {
                    i4++;
                } else {
                    z7 = true;
                }
            }
            textView4.setText(qujVar4.a(string4.subSequence(i4, length4 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(getFragmentActivity(), com.support.panel.R$style.DefaultBottomSheetDialog);
            this.bottomSheetDialog = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_risk_bubble_tips));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setContentView(viewInflate);
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.bottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    private final void D(tij curSnoreDayBen) {
        HealthBubbleView healthBubbleView = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setVisibility(8);
        OsaResultBean osaResultBean = curSnoreDayBen.getOsaResultBean();
        if (osaResultBean == null || osaResultBean.getOsaLevel() < 0 || hnh.m("health_sleep_share_preference").g("snore_risk_bubble_tips")) {
            return;
        }
        HealthBubbleView healthBubbleView2 = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView2);
        healthBubbleView2.setVisibility(0);
    }

    public static final void t(SnoreDayViewPageView snoreDayViewPageView, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<tij> list = snoreDayViewPageView.dataList;
        Intrinsics.checkNotNull(list);
        list.clear();
        List<tij> list2 = snoreDayViewPageView.dataList;
        Intrinsics.checkNotNull(list2);
        list2.addAll(it);
        List<tij> list3 = snoreDayViewPageView.dataList;
        Intrinsics.checkNotNull(list3);
        for (tij tijVar : list3) {
            f2b.c(snoreDayViewPageView.getTAG(), "queryResult item:" + tijVar);
        }
        snoreDayViewPageView.B();
    }

    public static final void x(SnoreDayViewPageView snoreDayViewPageView, boolean z) {
        snoreDayViewPageView.isOsaEnable = z;
        SnoreDayAdapter snoreDayAdapter = snoreDayViewPageView.adapter;
        Intrinsics.checkNotNull(snoreDayAdapter);
        snoreDayAdapter.y(snoreDayViewPageView.isOsaEnable);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void B() {
        List<tij> list = this.dataList;
        Intrinsics.checkNotNull(list);
        tij tijVar = list.get(0);
        f2b.c(getTAG(), "refreshView:" + tijVar.getCurDayStartTime() + "/" + tijVar.getCurDayEndTime());
        OsaResultBean osaResultBean = tijVar.getOsaResultBean();
        if (osaResultBean == null || osaResultBean.getOsaLevel() != -3) {
            View childView = getChildView();
            if (childView != null) {
                childView.setVisibility(0);
            }
            RecyclerView recyclerView = this.recyclerView;
            RecyclerView.Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            Intrinsics.checkNotNull(adapter);
            adapter.notifyDataSetChanged();
            D(tijVar);
        } else {
            View childView2 = getChildView();
            if (childView2 != null) {
                childView2.setVisibility(8);
            }
        }
        SnoreDayControlModel snoreDayControlModel = getSnoreDayControlModel();
        Intrinsics.checkNotNull(snoreDayControlModel);
        snoreDayControlModel.s(tijVar, this.borderStartTime, this.borderEndTime);
        SnoreDayControlModel snoreDayControlModel2 = getSnoreDayControlModel();
        Intrinsics.checkNotNull(snoreDayControlModel2);
        snoreDayControlModel2.o().postValue(Boolean.FALSE);
    }

    public final void E(long borderStartTime, long borderEndTime, long curDayStartTime, long curDayEndTime) {
        this.borderStartTime = borderStartTime;
        this.borderEndTime = borderEndTime;
        this.curDayStartTime = curDayStartTime;
        this.curDayEndTime = curDayEndTime;
        if (borderStartTime != 0 || borderEndTime != 0) {
            v();
            return;
        }
        List<tij> list = this.dataList;
        Intrinsics.checkNotNull(list);
        list.clear();
        List<tij> list2 = this.dataList;
        Intrinsics.checkNotNull(list2);
        SnoreDayViewModel snoreDayViewModel = this.viewModel;
        Intrinsics.checkNotNull(snoreDayViewModel);
        list2.add(snoreDayViewModel.E(this.curDayEndTime));
        B();
    }

    public final void F() {
        long j = this.curDayStartTime;
        if (j <= this.borderStartTime) {
            f2b.c(getTAG(), "upClick,reach the end");
            return;
        }
        this.curDayStartTime = y(j, 1L);
        this.curDayEndTime = y(this.curDayEndTime, 1L);
        v();
    }

    @Override // com.oplus.aiunit.vision.ow9
    public int a() {
        return R$layout.health_sleep_frg_snore_viewpage_view;
    }

    @Override // com.oplus.aiunit.vision.ow9
    public void b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.dataList = new ArrayList();
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.recyclerView);
        this.recyclerView = recyclerView;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.getLayoutManager();
        FragmentActivity fragmentActivity = getFragmentActivity();
        List<tij> list = this.dataList;
        Intrinsics.checkNotNull(list);
        this.adapter = new SnoreDayAdapter(fragmentActivity, list);
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView2);
        final FragmentActivity fragmentActivity2 = getFragmentActivity();
        recyclerView2.setLayoutManager(new LinearLayoutManager(fragmentActivity2) { // from class: com.heytap.health.sleep.snore.day.view.SnoreDayViewPageView$initView$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
        RecyclerView recyclerView3 = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView3);
        recyclerView3.setAdapter(this.adapter);
        HealthBubbleView healthBubbleView = (HealthBubbleView) view.findViewById(R$id.bubble_view);
        this.bubbleView = healthBubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setOnBubbleClickListener(new a());
        w();
    }

    public final void u() {
        if (this.curDayEndTime >= this.borderEndTime) {
            f2b.c(getTAG(), "downClick,reach the end");
            return;
        }
        this.curDayStartTime = z(this.curDayStartTime, 1L);
        this.curDayEndTime = z(this.curDayEndTime, 1L);
        v();
    }

    public final void v() {
        SnoreDayControlModel snoreDayControlModel = getSnoreDayControlModel();
        Intrinsics.checkNotNull(snoreDayControlModel);
        snoreDayControlModel.o().postValue(Boolean.TRUE);
        SnoreDayViewModel snoreDayViewModel = this.viewModel;
        Intrinsics.checkNotNull(snoreDayViewModel);
        snoreDayViewModel.F(this.curDayStartTime, this.curDayEndTime).observe(getFragmentActivity(), this.dataResultObserver);
    }

    public final void w() {
        p76 p76Var = new p76();
        DevicesAbilityEnum devicesAbilityEnum = DevicesAbilityEnum.SNORE;
        boolean zO = p76Var.o(devicesAbilityEnum);
        if (p76Var.o(devicesAbilityEnum)) {
            ly8.o(new ci3() { // from class: com.oplus.aiunit.vision.zij
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    SnoreDayViewPageView.x(this.a, ((Boolean) obj).booleanValue());
                }
            });
        }
        this.viewModel = (SnoreDayViewModel) new ViewModelProvider(getFragmentActivity()).get(SnoreDayViewModel.class);
        SnoreDayAdapter snoreDayAdapter = this.adapter;
        Intrinsics.checkNotNull(snoreDayAdapter);
        snoreDayAdapter.z(zO);
    }

    public final long y(long time, long dayNum) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.systemDefault()).minusDays(dayNum).withHour(20).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final long z(long time, long dayNum) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.systemDefault()).plusDays(dayNum).withHour(20).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }
}
