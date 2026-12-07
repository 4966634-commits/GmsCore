package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.ExpandableListView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.expandable.COUIExpandableListView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sleep.snore.day.viewmodel.SnoreDayViewModel;
import com.oplus.aiunit.vision.vmj;
import com.oplus.anim.EffectiveAnimationView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010\u0011J\u000f\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010\u0011R\u0018\u0010)\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001e\u00105\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010>R\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00020\b0@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00180D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006K"}, d2 = {"Lcom/oplus/aiunit/vision/vmj;", "Lcom/oplus/aiunit/vision/sij;", "Lcom/heytap/health/base/base/BaseFragment;", "mFragment", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Landroid/view/ViewGroup;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "view", "", "b", "(Landroid/view/View;)V", CmcdData.OBJECT_TYPE_MANIFEST, "()V", "Lcom/oplus/aiunit/vision/tij;", "curSnoreDayBean", "o", "(Lcom/oplus/aiunit/vision/tij;)V", "Lcom/oplus/aiunit/vision/ir0;", MimeTypes.BASE_TYPE_AUDIO, "", "isPlay", "K", "(Lcom/oplus/aiunit/vision/ir0;Z)V", "Lcom/oplus/aiunit/vision/ykj;", "snoreExcerptBean", "M", "(Lcom/oplus/aiunit/vision/ykj;)V", UserInfo.SEX_FEMALE, "", DBHealthReviewPlan.TITLE, "P", "(Ljava/lang/String;)V", ExifInterface.LONGITUDE_EAST, "L", "g", "Landroid/view/View;", "rootView", "Lcom/coui/appcompat/expandable/COUIExpandableListView;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/coui/appcompat/expandable/COUIExpandableListView;", "mExpandableListView", "Lcom/oplus/aiunit/vision/mmj;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/mmj;", "mAdapter", "", "j", "Ljava/util/List;", "data", "Lcom/oplus/aiunit/vision/znj;", "k", "Lcom/oplus/aiunit/vision/znj;", "mediaPlayerUtil", "Lcom/heytap/health/sleep/snore/day/viewmodel/SnoreDayViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/sleep/snore/day/viewmodel/SnoreDayViewModel;", "viewModel", "I", "lastGroupExpandPosition", "", "n", "[Ljava/lang/Integer;", "isExpandArray", "Landroidx/lifecycle/Observer;", "Landroidx/lifecycle/Observer;", "deleteResult", "Landroidx/appcompat/app/AlertDialog;", TtmlNode.TAG_P, "Landroidx/appcompat/app/AlertDialog;", "mLoadingDialog", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class vmj extends sij {

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public COUIExpandableListView mExpandableListView;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public mmj mAdapter;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public List<ykj> data;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public znj mediaPlayerUtil;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public SnoreDayViewModel viewModel;

    /* renamed from: m, reason: from kotlin metadata */
    public int lastGroupExpandPosition;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public Integer[] isExpandArray;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Observer<Boolean> deleteResult;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mLoadingDialog;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/oplus/aiunit/vision/vmj$a", "Lcom/oplus/aiunit/vision/uw9;", "", "position", "Lcom/oplus/aiunit/vision/ir0;", MimeTypes.BASE_TYPE_AUDIO, "", "c", "(ILcom/oplus/aiunit/vision/ir0;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ir0;)V", "b", "Lcom/oplus/aiunit/vision/ykj;", "snoreExcerptBean", "d", "(Lcom/oplus/aiunit/vision/ykj;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements uw9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.uw9
        public void a(ir0 audio) throws IllegalStateException {
            Intrinsics.checkNotNullParameter(audio, "audio");
            znj znjVar = vmj.this.mediaPlayerUtil;
            Intrinsics.checkNotNull(znjVar);
            znjVar.m();
            vmj.this.K(audio, false);
            pqc.a().a("moduleid", 5).a("position1", 2).b();
        }

        @Override // com.oplus.aiunit.vision.uw9
        public void b(ir0 audio) {
            Intrinsics.checkNotNullParameter(audio, "audio");
        }

        @Override // com.oplus.aiunit.vision.uw9
        public void c(int position, ir0 audio) {
            Intrinsics.checkNotNullParameter(audio, "audio");
            znj znjVar = vmj.this.mediaPlayerUtil;
            Intrinsics.checkNotNull(znjVar);
            if (znjVar.r(audio)) {
                vmj.this.K(audio, true);
            } else {
                iin.d(vmj.this.getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_start_player_error_tip));
            }
            COUIExpandableListView cOUIExpandableListView = vmj.this.mExpandableListView;
            Intrinsics.checkNotNull(cOUIExpandableListView);
            cOUIExpandableListView.expandGroup(position);
            pqc.a().a("moduleid", 5).a("position1", 1).b();
        }

        @Override // com.oplus.aiunit.vision.uw9
        public void d(ykj snoreExcerptBean) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(snoreExcerptBean, "snoreExcerptBean");
            vmj.this.M(snoreExcerptBean);
            pqc.a().a("moduleid", 5).a("position1", 3).b();
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/vmj$b", "Landroid/widget/ExpandableListView$OnGroupClickListener;", "Landroid/widget/ExpandableListView;", "parent", "Landroid/view/View;", "v", "", "groupPosition", "", "id", "", "onGroupClick", "(Landroid/widget/ExpandableListView;Landroid/view/View;IJ)Z", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ExpandableListView.OnGroupClickListener {
        public b() {
        }

        @Override // android.widget.ExpandableListView.OnGroupClickListener
        public boolean onGroupClick(ExpandableListView parent, View v, int groupPosition, long id) {
            if (vmj.this.isExpandArray[groupPosition].intValue() == 1) {
                f2b.c(vmj.this.getTAG(), "onGroupClick 1");
                return true;
            }
            f2b.c(vmj.this.getTAG(), "onGroupClick 2");
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/vmj$c", "Lcom/oplus/aiunit/vision/bpe;", "Lcom/oplus/aiunit/vision/ir0;", MimeTypes.BASE_TYPE_AUDIO, "", "progress", "", "c", "(Lcom/oplus/aiunit/vision/ir0;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ir0;)V", "b", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements bpe {
        public c() {
        }

        public static final void e(vmj vmjVar, ir0 ir0Var, int i) {
            List list = vmjVar.data;
            Intrinsics.checkNotNull(list);
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                List list2 = vmjVar.data;
                Intrinsics.checkNotNull(list2);
                ykj ykjVar = (ykj) list2.get(i2);
                if (ykjVar.a() != null && TextUtils.equals(ir0Var.j(), ykjVar.a().j())) {
                    ykjVar.a().s(i);
                    mmj mmjVar = vmjVar.mAdapter;
                    Intrinsics.checkNotNull(mmjVar);
                    mmjVar.notifyDataSetChanged();
                }
            }
        }

        @Override // com.oplus.aiunit.vision.bpe
        public void a(ir0 audio) {
            Intrinsics.checkNotNullParameter(audio, "audio");
            vmj.this.K(audio, false);
        }

        @Override // com.oplus.aiunit.vision.bpe
        public void b(ir0 audio) {
            Intrinsics.checkNotNullParameter(audio, "audio");
            vmj.this.K(audio, false);
        }

        @Override // com.oplus.aiunit.vision.bpe
        public void c(final ir0 audio, final int progress) {
            Intrinsics.checkNotNullParameter(audio, "audio");
            FragmentActivity fragmentActivity = vmj.this.getFragmentActivity();
            final vmj vmjVar = vmj.this;
            fragmentActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.wmj
                @Override // java.lang.Runnable
                public final void run() {
                    vmj.c.e(vmjVar, audio, progress);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/oplus/aiunit/vision/vmj$d", "Landroid/view/ViewTreeObserver$OnWindowAttachListener;", "", "onWindowAttached", "()V", "onWindowDetached", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements ViewTreeObserver.OnWindowAttachListener {
        public final /* synthetic */ EffectiveAnimationView a;

        public d(EffectiveAnimationView effectiveAnimationView) {
            this.a = effectiveAnimationView;
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public void onWindowAttached() {
            EffectiveAnimationView effectiveAnimationView = this.a;
            if (effectiveAnimationView != null) {
                effectiveAnimationView.u();
            }
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public void onWindowDetached() {
            EffectiveAnimationView effectiveAnimationView = this.a;
            if (effectiveAnimationView != null) {
                effectiveAnimationView.t();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vmj(@NotNull BaseFragment mFragment, @NotNull ViewGroup viewGroup) {
        super(mFragment, viewGroup);
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.lastGroupExpandPosition = -1;
        Integer[] numArr = new Integer[20];
        for (int i = 0; i < 20; i++) {
            numArr[i] = 0;
        }
        this.isExpandArray = numArr;
        this.deleteResult = new Observer() { // from class: com.oplus.aiunit.vision.pmj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                vmj.G(this.i, ((Boolean) obj).booleanValue());
            }
        };
    }

    public static final void G(vmj vmjVar, boolean z) {
        f2b.o(vmjVar.getTAG(), "deleteResult:" + z);
        vmjVar.E();
        if (!z) {
            iin.d(vmjVar.getFragmentActivity().getString(com.heytap.health.base.R$string.lib_base_record_delete_fail));
            return;
        }
        vmjVar.L();
        mmj mmjVar = vmjVar.mAdapter;
        Intrinsics.checkNotNull(mmjVar);
        mmjVar.notifyDataSetChanged();
    }

    public static final boolean H(vmj vmjVar, ExpandableListView expandableListView, View view, int i, int i2, long j) {
        f2b.c(vmjVar.getTAG(), "setOnChildClickListener groupPosition:" + i + " ,:" + i2);
        return false;
    }

    public static final void I(vmj vmjVar, int i) {
        f2b.c(vmjVar.getTAG(), "setOnGroupExpandListener groupPosition:" + i + " ,lastGroupExpandPosition:" + vmjVar.lastGroupExpandPosition);
        int i2 = vmjVar.lastGroupExpandPosition;
        if (i2 >= 0 && i2 != i) {
            COUIExpandableListView cOUIExpandableListView = vmjVar.mExpandableListView;
            Intrinsics.checkNotNull(cOUIExpandableListView);
            cOUIExpandableListView.collapseGroup(vmjVar.lastGroupExpandPosition);
        }
        vmjVar.lastGroupExpandPosition = i;
        vmjVar.isExpandArray[i] = 1;
    }

    public static final void J(vmj vmjVar, int i) {
        f2b.c(vmjVar.getTAG(), "setOnGroupCollapseListener groupPosition:" + i);
        vmjVar.isExpandArray[i] = 0;
        vmjVar.L();
    }

    public static final void N(vmj vmjVar, ykj ykjVar, DialogInterface dialog, int i) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        vmjVar.F(ykjVar);
    }

    public static final void O(DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public final void E() {
        AlertDialog alertDialog = this.mLoadingDialog;
        if (alertDialog != null) {
            Intrinsics.checkNotNull(alertDialog);
            if (alertDialog.isShowing()) {
                AlertDialog alertDialog2 = this.mLoadingDialog;
                Intrinsics.checkNotNull(alertDialog2);
                alertDialog2.dismiss();
                this.mLoadingDialog = null;
            }
        }
    }

    public final void F(ykj snoreExcerptBean) throws IllegalStateException {
        znj znjVar = this.mediaPlayerUtil;
        Intrinsics.checkNotNull(znjVar);
        znjVar.m();
        String string = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_deleteing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        P(string);
        SnoreDayViewModel snoreDayViewModel = this.viewModel;
        Intrinsics.checkNotNull(snoreDayViewModel);
        snoreDayViewModel.A(snoreExcerptBean).observe(getFragmentActivity(), this.deleteResult);
    }

    public final void K(ir0 audio, boolean isPlay) {
        List<ykj> list = this.data;
        Intrinsics.checkNotNull(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            List<ykj> list2 = this.data;
            Intrinsics.checkNotNull(list2);
            ykj ykjVar = list2.get(i);
            if (ykjVar.a() != null) {
                ykjVar.a().r(false);
                if (TextUtils.equals(audio.j(), ykjVar.a().j())) {
                    ykjVar.a().r(isPlay);
                }
            }
        }
        mmj mmjVar = this.mAdapter;
        Intrinsics.checkNotNull(mmjVar);
        mmjVar.notifyDataSetChanged();
    }

    public final void L() {
        mmj mmjVar = this.mAdapter;
        Intrinsics.checkNotNull(mmjVar);
        int groupCount = mmjVar.getGroupCount();
        int measuredHeight = 0;
        for (int i = 0; i < groupCount; i++) {
            mmj mmjVar2 = this.mAdapter;
            Intrinsics.checkNotNull(mmjVar2);
            COUIExpandableListView cOUIExpandableListView = this.mExpandableListView;
            Intrinsics.checkNotNull(cOUIExpandableListView);
            View groupView = mmjVar2.getGroupView(i, false, null, cOUIExpandableListView);
            groupView.measure(0, 0);
            measuredHeight += groupView.getMeasuredHeight();
        }
        int length = this.isExpandArray.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.isExpandArray[i2].intValue() == 1) {
                mmj mmjVar3 = this.mAdapter;
                Intrinsics.checkNotNull(mmjVar3);
                int childrenCount = mmjVar3.getChildrenCount(i2);
                for (int i3 = 0; i3 < childrenCount; i3++) {
                    mmj mmjVar4 = this.mAdapter;
                    Intrinsics.checkNotNull(mmjVar4);
                    COUIExpandableListView cOUIExpandableListView2 = this.mExpandableListView;
                    Intrinsics.checkNotNull(cOUIExpandableListView2);
                    View childView = mmjVar4.getChildView(i2, i3, false, null, cOUIExpandableListView2);
                    childView.measure(0, 0);
                    measuredHeight += childView.getMeasuredHeight();
                }
            }
        }
        COUIExpandableListView cOUIExpandableListView3 = this.mExpandableListView;
        Intrinsics.checkNotNull(cOUIExpandableListView3);
        ViewGroup.LayoutParams layoutParams = cOUIExpandableListView3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.height = measuredHeight;
        COUIExpandableListView cOUIExpandableListView4 = this.mExpandableListView;
        Intrinsics.checkNotNull(cOUIExpandableListView4);
        cOUIExpandableListView4.setLayoutParams(layoutParams);
    }

    public final void M(final ykj snoreExcerptBean) throws Resources.NotFoundException {
        new AlertDismissDialog.Builder(getFragmentActivity()).setTitle(getFragmentActivity().getResources().getString(com.heytap.health.sleep.R$string.health_sleep_snore_dialog_audio_delete_title)).setPositiveButton(getFragmentActivity().getResources().getString(com.heytap.health.sleep.R$string.health_sleep_snore_dialog_audio_delete_btn), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tmj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws IllegalStateException {
                vmj.N(this.i, snoreExcerptBean, dialogInterface, i);
            }
        }).setNegativeButton(getFragmentActivity().getResources().getString(com.heytap.health.sleep.R$string.health_sleep_snore_dialog_audio_cancel_btn), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.umj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                vmj.O(dialogInterface, i);
            }
        }).show();
    }

    public final void P(String title) {
        Window window;
        View decorView;
        AlertDialog alertDialog = this.mLoadingDialog;
        if (alertDialog != null) {
            Intrinsics.checkNotNull(alertDialog);
            if (alertDialog.isShowing()) {
                AlertDialog alertDialog2 = this.mLoadingDialog;
                Intrinsics.checkNotNull(alertDialog2);
                alertDialog2.dismiss();
            }
        }
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(getFragmentActivity(), com.support.dialog.R$style.COUIAlertDialog_Rotating).f0(17).create();
        this.mLoadingDialog = alertDialogCreate;
        if (alertDialogCreate != null) {
            alertDialogCreate.setTitle(title);
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.show();
        }
        AlertDialog alertDialog3 = this.mLoadingDialog;
        if (alertDialog3 == null || (window = alertDialog3.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) decorView.findViewById(com.support.dialog.R$id.progress);
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnWindowAttachListener(new d(effectiveAnimationView));
        }
    }

    @Override // com.oplus.aiunit.vision.ow9
    public int a() {
        return com.heytap.health.sleep.R$layout.health_sleep_frg_snore_frg_view;
    }

    @Override // com.oplus.aiunit.vision.ow9
    public void b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.data = new ArrayList();
        this.rootView = view.findViewById(com.heytap.health.sleep.R$id.rootView);
        this.mExpandableListView = (COUIExpandableListView) view.findViewById(com.heytap.health.sleep.R$id.expandable_listView);
        FragmentActivity fragmentActivity = getFragmentActivity();
        List<ykj> list = this.data;
        Intrinsics.checkNotNull(list);
        this.mAdapter = new mmj(fragmentActivity, list, new a());
        COUIExpandableListView cOUIExpandableListView = this.mExpandableListView;
        Intrinsics.checkNotNull(cOUIExpandableListView);
        cOUIExpandableListView.setAdapter(this.mAdapter);
        COUIExpandableListView cOUIExpandableListView2 = this.mExpandableListView;
        Intrinsics.checkNotNull(cOUIExpandableListView2);
        cOUIExpandableListView2.setGroupIndicator(null);
        COUIExpandableListView cOUIExpandableListView3 = this.mExpandableListView;
        Intrinsics.checkNotNull(cOUIExpandableListView3);
        cOUIExpandableListView3.setOnGroupClickListener(new b());
        COUIExpandableListView cOUIExpandableListView4 = this.mExpandableListView;
        Intrinsics.checkNotNull(cOUIExpandableListView4);
        cOUIExpandableListView4.setOnChildClickListener(new ExpandableListView.OnChildClickListener() { // from class: com.oplus.aiunit.vision.qmj
            @Override // android.widget.ExpandableListView.OnChildClickListener
            public final boolean onChildClick(ExpandableListView expandableListView, View view2, int i, int i2, long j) {
                return vmj.H(this.a, expandableListView, view2, i, i2, j);
            }
        });
        COUIExpandableListView cOUIExpandableListView5 = this.mExpandableListView;
        Intrinsics.checkNotNull(cOUIExpandableListView5);
        cOUIExpandableListView5.setOnGroupExpandListener(new ExpandableListView.OnGroupExpandListener() { // from class: com.oplus.aiunit.vision.rmj
            @Override // android.widget.ExpandableListView.OnGroupExpandListener
            public final void onGroupExpand(int i) {
                vmj.I(this.a, i);
            }
        });
        COUIExpandableListView cOUIExpandableListView6 = this.mExpandableListView;
        Intrinsics.checkNotNull(cOUIExpandableListView6);
        cOUIExpandableListView6.setOnGroupCollapseListener(new ExpandableListView.OnGroupCollapseListener() { // from class: com.oplus.aiunit.vision.smj
            @Override // android.widget.ExpandableListView.OnGroupCollapseListener
            public final void onGroupCollapse(int i) {
                vmj.J(this.a, i);
            }
        });
        znj znjVar = new znj();
        this.mediaPlayerUtil = znjVar;
        Intrinsics.checkNotNull(znjVar);
        znjVar.p(new c());
        this.viewModel = (SnoreDayViewModel) new ViewModelProvider(getFragmentActivity()).get(SnoreDayViewModel.class);
    }

    @Override // com.oplus.aiunit.vision.sij
    public void m() throws IllegalStateException {
        super.m();
        znj znjVar = this.mediaPlayerUtil;
        if (znjVar != null) {
            znjVar.o();
        }
    }

    @Override // com.oplus.aiunit.vision.sij
    public void o(@NotNull tij curSnoreDayBean) {
        Intrinsics.checkNotNullParameter(curSnoreDayBean, "curSnoreDayBean");
        super.o(curSnoreDayBean);
        List<ykj> list = this.data;
        Intrinsics.checkNotNull(list);
        list.clear();
        List<ykj> listG = curSnoreDayBean.g();
        List<ykj> list2 = listG;
        if (list2 != null && !list2.isEmpty()) {
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                ykj ykjVar = listG.get(i);
                List<TimeStampedData> listK = ykjVar.k();
                if (listK != null && !listK.isEmpty()) {
                    List<ykj> list3 = this.data;
                    Intrinsics.checkNotNull(list3);
                    list3.add(ykjVar);
                }
            }
        }
        List<ykj> list4 = this.data;
        Intrinsics.checkNotNull(list4);
        if (list4.isEmpty()) {
            View view = this.rootView;
            Intrinsics.checkNotNull(view);
            view.setVisibility(8);
            return;
        }
        View view2 = this.rootView;
        Intrinsics.checkNotNull(view2);
        view2.setVisibility(0);
        mmj mmjVar = this.mAdapter;
        Intrinsics.checkNotNull(mmjVar);
        mmjVar.notifyDataSetChanged();
        List<ykj> list5 = this.data;
        Intrinsics.checkNotNull(list5);
        if (list5.size() > 0) {
            COUIExpandableListView cOUIExpandableListView = this.mExpandableListView;
            Intrinsics.checkNotNull(cOUIExpandableListView);
            cOUIExpandableListView.expandGroup(0);
        }
        L();
    }
}
