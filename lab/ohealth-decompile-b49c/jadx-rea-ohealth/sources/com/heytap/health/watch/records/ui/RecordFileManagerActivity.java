package com.heytap.health.watch.records.ui;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.a;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.records.IRecordFileSyncListener;
import com.heytap.health.watch.records.R$id;
import com.heytap.health.watch.records.R$layout;
import com.heytap.health.watch.records.bean.RecordFileTaskInfo;
import com.heytap.health.watch.records.ipc.RecordFileTransportApi;
import com.heytap.health.watch.records.ui.RecordFileManagerActivity;
import com.heytap.health.watch.records.viewmodel.RecordChangedViewModel;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.e96;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jhm;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.rq5;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/records/RecordFileManagerActivity")
@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0007*\u0001M\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003R$\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010-R\u001b\u00101\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010!\u001a\u0004\b0\u0010-R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010!\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010!\u001a\u0004\b9\u0010:R\u001b\u0010>\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010!\u001a\u0004\b=\u0010:R\u001b\u0010A\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010!\u001a\u0004\b@\u0010:R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006S"}, d2 = {"Lcom/heytap/health/watch/records/ui/RecordFileManagerActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "Sa", "Ha", "Lkotlin/Function0;", "callback", "Za", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "selfCancel", "Ya", "(Z)V", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "onDestroy", "Ljava/util/ArrayList;", "Lcom/heytap/health/watch/records/ui/BaseFileListFragment;", "Lkotlin/collections/ArrayList;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/ArrayList;", "fragments", "Lcom/coui/appcompat/tablayout/COUITabLayout;", "j", "Lkotlin/Lazy;", "La", "()Lcom/coui/appcompat/tablayout/COUITabLayout;", "tabLayout", "Lcom/coui/appcompat/viewpager/COUIViewPager2;", "k", "Ra", "()Lcom/coui/appcompat/viewpager/COUIViewPager2;", "viewPager", "Landroidx/constraintlayout/widget/ConstraintLayout;", CmcdData.STREAM_TYPE_LIVE, "Pa", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "vContentLayout", CmcdData.OBJECT_TYPE_MANIFEST, "Qa", "vStateLayout", "Landroid/widget/ImageView;", "n", "Ka", "()Landroid/widget/ImageView;", "ivStateIcon", "Landroid/widget/TextView;", "o", "Oa", "()Landroid/widget/TextView;", "tvStateTitle", TtmlNode.TAG_P, "Na", "tvStateDesc", "q", "Ma", "tvStateBt", "Lcom/coui/appcompat/viewpager/adapter/COUIFragmentStateAdapter;", "r", "Lcom/coui/appcompat/viewpager/adapter/COUIFragmentStateAdapter;", "adapter", "Lcom/heytap/health/watch/records/viewmodel/RecordChangedViewModel;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/watch/records/viewmodel/RecordChangedViewModel;", "recordChangedViewModel", "t", "Z", "isSelfCancel", "com/heytap/health/watch/records/ui/RecordFileManagerActivity$recordFileSyncListener$1", "u", "Lcom/heytap/health/watch/records/ui/RecordFileManagerActivity$recordFileSyncListener$1;", "recordFileSyncListener", "v", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class RecordFileManagerActivity extends BaseActivity {

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public COUIFragmentStateAdapter adapter;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public RecordChangedViewModel recordChangedViewModel;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean isSelfCancel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<BaseFileListFragment> fragments = new ArrayList<>();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy tabLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rjg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecordFileManagerActivity.cb(this.i);
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewPager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sjg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecordFileManagerActivity.ib(this.i);
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy vContentLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tjg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecordFileManagerActivity.gb(this.i);
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy vStateLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ujg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecordFileManagerActivity.hb(this.i);
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivStateIcon = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vjg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecordFileManagerActivity.Ua(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvStateTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wjg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecordFileManagerActivity.fb(this.i);
        }
    });

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvStateDesc = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xjg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecordFileManagerActivity.eb(this.i);
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvStateBt = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jjg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecordFileManagerActivity.db(this.i);
        }
    });

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final RecordFileManagerActivity$recordFileSyncListener$1 recordFileSyncListener = new IRecordFileSyncListener.Stub() { // from class: com.heytap.health.watch.records.ui.RecordFileManagerActivity$recordFileSyncListener$1
        @Override // com.heytap.health.watch.records.IRecordFileSyncListener
        public void onRecordDeleted(String nodeId, String fileName, long fileId) {
            a4h.d("RecordFileManagerActivity", "onRecordDeleted fileName " + fileName + " fileId " + fileId);
            RecordChangedViewModel recordChangedViewModel = this.this$0.recordChangedViewModel;
            if (recordChangedViewModel != null) {
                recordChangedViewModel.t(nodeId, fileName, fileId);
            }
        }

        @Override // com.heytap.health.watch.records.IRecordFileSyncListener
        public void onStartAutoSync(String nodeId) {
            a4h.d("RecordFileManagerActivity", "onStartAutoSync");
            RecordChangedViewModel recordChangedViewModel = this.this$0.recordChangedViewModel;
            if (recordChangedViewModel != null) {
                recordChangedViewModel.s(nodeId);
            }
        }

        @Override // com.heytap.health.watch.records.IRecordFileSyncListener
        public void onStatusChanged(RecordFileTaskInfo taskInfo) {
            RecordChangedViewModel recordChangedViewModel;
            a4h.d("RecordFileManagerActivity", "onStatusChanged isSelfCancel " + this.this$0.isSelfCancel + " taskInfo " + taskInfo);
            if ((this.this$0.isSelfCancel && taskInfo != null && taskInfo.getErrorCode() == 9) || (recordChangedViewModel = this.this$0.recordChangedViewModel) == null) {
                return;
            }
            recordChangedViewModel.u(taskInfo);
        }
    };

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/heytap/health/watch/records/ui/RecordFileManagerActivity$b", "Lcom/coui/appcompat/tablayout/COUITabLayout$c;", "Lcom/oplus/aiunit/vision/fh2;", "p0", "", "b", "(Lcom/oplus/aiunit/vision/fh2;)V", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements COUITabLayout.c {
        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void a(fh2 p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void b(fh2 p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void c(fh2 p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
        }
    }

    private final void Ha() {
        ip4 ip4Var = lo4.managerApi;
        String currActiveMac = ip4Var.getCurrActiveMac();
        boolean zR3 = rq5.a(currActiveMac).r3(32);
        boolean zBooleanValue = ((Boolean) ur5.d(currActiveMac).a(new Function1() { // from class: com.oplus.aiunit.vision.pjg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RecordFileManagerActivity.Ja((uv5) obj));
            }
        })).booleanValue();
        boolean zIsCurrentConnected = ip4Var.isCurrentConnected();
        StringBuilder sb = new StringBuilder();
        sb.append("changeStateView  isWatchAppInstall");
        sb.append(zR3);
        sb.append("\nisWatchStubMode ");
        sb.append(zBooleanValue);
        sb.append(" isDisconnect ");
        sb.append(!zIsCurrentConnected);
        a4h.d("RecordFileManagerActivity", sb.toString());
        Pa().setVisibility(8);
        Qa().setVisibility(0);
        if (!zIsCurrentConnected) {
            Oa().setText(R$string.lib_base_disconnect_error);
            Na().setText(R$string.lib_base_disconnect_error_tips);
            Na().setVisibility(0);
            Ma().setVisibility(8);
            Ka().setImageResource(R$drawable.lib_base_device_disconnet);
            return;
        }
        if (zBooleanValue) {
            Oa().setText(R$string.lib_base_on_low_smart_module);
            Na().setText(com.heytap.health.watch.records.R$string.record_manager_stub_mode_desc);
            Na().setVisibility(0);
            Ma().setVisibility(8);
            Ka().setImageResource(R$drawable.lib_base_device_on_stub_module);
            return;
        }
        if (zR3) {
            Pa().setVisibility(0);
            Qa().setVisibility(8);
            return;
        }
        Oa().setText(com.heytap.health.watch.records.R$string.record_manager_watch_uninstalled);
        Na().setText(((Boolean) ur5.d(currActiveMac).a(new Function1() { // from class: com.oplus.aiunit.vision.qjg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RecordFileManagerActivity.Ia((uv5) obj));
            }
        })).booleanValue() ? com.heytap.health.watch.records.R$string.record_manager_watch_uninstalled_desc_columbus : com.heytap.health.watch.records.R$string.record_manager_watch_uninstalled_desc);
        Na().setVisibility(0);
        Ma().setVisibility(8);
        Ka().setImageResource(com.heytap.health.watch.records.R$drawable.record_manager_icon_uninstall_app);
    }

    public static final boolean Ia(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.e8() || applyInfo.D8(es5.BaseDevice.a.c.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Ja(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.k9();
    }

    private final void Sa() {
        La().setIndicatorBackgroundHeight(0);
        La().setTabMode(1);
        La().setEnabled(true);
        final List listListOf = CollectionsKt.listOf((Object[]) new String[]{getString(com.heytap.health.watch.records.R$string.record_manager_watch_file_list), getString(com.heytap.health.watch.records.R$string.record_manager_downloaded_file_list)});
        this.adapter = new COUIFragmentStateAdapter() { // from class: com.heytap.health.watch.records.ui.RecordFileManagerActivity$initTabLayout$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.q);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: getItemCount */
            public int getJ() {
                return listListOf.size();
            }

            @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
            /* renamed from: y, reason: merged with bridge method [inline-methods] */
            public BaseFileListFragment createFragment(int position) {
                BaseFileListFragment watchFileListFragment = (position == 0 || position != 1) ? new WatchFileListFragment() : new DownloadedFileListFragment();
                this.q.fragments.add(watchFileListFragment);
                return watchFileListFragment;
            }
        };
        Ra().setAdapter(this.adapter);
        Ra().setOverScrollEnable(false);
        new com.coui.appcompat.tablayout.a(La(), Ra(), new a.InterfaceC0183a() { // from class: com.oplus.aiunit.vision.kjg
            @Override // com.coui.appcompat.tablayout.a.InterfaceC0183a
            public final void a(fh2 fh2Var, int i) {
                RecordFileManagerActivity.Ta(listListOf, fh2Var, i);
            }
        }).a();
        La().addOnTabSelectedListener(new b());
    }

    public static final void Ta(List list, fh2 tab, int i) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        tab.g().setBackground(null);
        tab.q((CharSequence) list.get(i));
    }

    public static final ImageView Ua(RecordFileManagerActivity recordFileManagerActivity) {
        return (ImageView) recordFileManagerActivity.findViewById(R$id.iv_state);
    }

    public static final Unit Va(final RecordFileManagerActivity recordFileManagerActivity, final Boolean bool) {
        a4h.a("RecordFileManagerActivity", "isTaskIdle " + bool);
        recordFileManagerActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ljg
            @Override // java.lang.Runnable
            public final void run() {
                RecordFileManagerActivity.Wa(bool, recordFileManagerActivity);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void Wa(Boolean bool, final RecordFileManagerActivity recordFileManagerActivity) {
        if (bool == null) {
            super.onBackPressed();
        } else if (bool.booleanValue()) {
            super.onBackPressed();
        } else {
            recordFileManagerActivity.Za(new Function0() { // from class: com.oplus.aiunit.vision.mjg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RecordFileManagerActivity.Xa(this.i);
                }
            });
        }
    }

    public static final Unit Xa(RecordFileManagerActivity recordFileManagerActivity) {
        RecordFileTransportApi.INSTANCE.c();
        super.onBackPressed();
        return Unit.INSTANCE;
    }

    public static final void ab(DialogInterface dialogInterface, int i) {
        a4h.a("WatchFileListFragment", "onItemDownloadClick continue");
    }

    public static final void bb(Function0 function0, DialogInterface dialogInterface, int i) {
        function0.invoke();
    }

    public static final COUITabLayout cb(RecordFileManagerActivity recordFileManagerActivity) {
        return (COUITabLayout) recordFileManagerActivity.findViewById(R$id.tb_select_layout);
    }

    public static final TextView db(RecordFileManagerActivity recordFileManagerActivity) {
        return (TextView) recordFileManagerActivity.findViewById(R$id.tv_state_bt);
    }

    public static final TextView eb(RecordFileManagerActivity recordFileManagerActivity) {
        return (TextView) recordFileManagerActivity.findViewById(R$id.tv_state_desc);
    }

    public static final TextView fb(RecordFileManagerActivity recordFileManagerActivity) {
        return (TextView) recordFileManagerActivity.findViewById(R$id.tv_state_title);
    }

    public static final ConstraintLayout gb(RecordFileManagerActivity recordFileManagerActivity) {
        return (ConstraintLayout) recordFileManagerActivity.findViewById(R$id.cl_content);
    }

    public static final ConstraintLayout hb(RecordFileManagerActivity recordFileManagerActivity) {
        return (ConstraintLayout) recordFileManagerActivity.findViewById(R$id.layout_state);
    }

    public static final COUIViewPager2 ib(RecordFileManagerActivity recordFileManagerActivity) {
        return (COUIViewPager2) recordFileManagerActivity.findViewById(R$id.vp_content);
    }

    public final ImageView Ka() {
        Object value = this.ivStateIcon.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final COUITabLayout La() {
        Object value = this.tabLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUITabLayout) value;
    }

    public final TextView Ma() {
        Object value = this.tvStateBt.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView Na() {
        Object value = this.tvStateDesc.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView Oa() {
        Object value = this.tvStateTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final ConstraintLayout Pa() {
        Object value = this.vContentLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    public final ConstraintLayout Qa() {
        Object value = this.vStateLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    public final COUIViewPager2 Ra() {
        Object value = this.viewPager.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIViewPager2) value;
    }

    public final void Ya(boolean selfCancel) {
        this.isSelfCancel = selfCancel;
    }

    public final void Za(final Function0<Unit> callback) {
        e96.a.f(this, com.heytap.health.watch.records.R$string.record_manager_dialog_download_cancle_title, com.heytap.health.watch.records.R$string.record_manager_dialog_download_contiue, com.heytap.health.watch.records.R$string.record_manager_dialog_download_cancle, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.njg
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                RecordFileManagerActivity.ab(dialogInterface, i);
            }
        }, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ojg
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                RecordFileManagerActivity.bb(callback, dialogInterface, i);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (jhm.a.b()) {
            super.onBackPressed();
        } else {
            RecordFileTransportApi.INSTANCE.f(new Function1() { // from class: com.oplus.aiunit.vision.ijg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecordFileManagerActivity.Va(this.i, (Boolean) obj);
                }
            });
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_record_file_manager);
        initToolbar(this, (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar), true);
        setTitle(getString(com.heytap.health.watch.records.R$string.record_manager_title));
        Ha();
        Sa();
        this.recordChangedViewModel = (RecordChangedViewModel) new ViewModelProvider(this).get(RecordChangedViewModel.class);
        RecordFileTransportApi.INSTANCE.b(this.recordFileSyncListener);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        RecordFileTransportApi.INSTANCE.g(this.recordFileSyncListener);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }
}
