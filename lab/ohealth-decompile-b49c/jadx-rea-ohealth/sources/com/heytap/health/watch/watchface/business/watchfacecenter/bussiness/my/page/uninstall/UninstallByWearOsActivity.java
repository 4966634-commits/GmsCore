package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.uninstall;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.RecyclerTopLineView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.uninstall.UninstallByWearOsActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.uninstall.UninstallWfAdapter;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pkp;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.wzn;
import com.oplus.aiunit.vision.xzn;
import com.oplus.aiunit.vision.yzn;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u0004:\u0001%B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallByWearOsActivity;", "Lcom/heytap/health/watch/watchface/base/BaseDeviceInfoActivity;", "Lcom/oplus/aiunit/vision/xzn;", "Lcom/oplus/aiunit/vision/wzn;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter$a;", "<init>", "()V", "Landroid/view/View;", "oa", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "", "ta", "(Landroid/os/Bundle;)V", "za", "()Lcom/oplus/aiunit/vision/wzn;", "", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "favorites", "updateData", "(Ljava/util/List;)V", "", "position", "bean", "H0", "(ILcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;)V", "", "Aa", "(Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;)Z", "Ba", "(Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter;", "mAdapter", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class UninstallByWearOsActivity extends BaseDeviceInfoActivity<xzn, wzn> implements xzn, UninstallWfAdapter.a {
    public static final int o = 8;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public UninstallWfAdapter mAdapter;

    public static final void Ca(UninstallByWearOsActivity uninstallByWearOsActivity, BaseWatchFaceBean baseWatchFaceBean, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        pkp pkpVarA = tkp.a(lo4.managerApi.getCurrentConnectId());
        if (pkpVarA.isConnected()) {
            ((wzn) uninstallByWearOsActivity.k).v(baseWatchFaceBean);
        } else {
            hnp.g("UninstallByWearOsActivity", "uninstallWatchFaces is not Connected");
            iin.e(jf8.a().getString(pkpVarA.b2()));
        }
    }

    public static final void Da(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final void Ea(UninstallByWearOsActivity uninstallByWearOsActivity, List list) {
        UninstallWfAdapter uninstallWfAdapter = uninstallByWearOsActivity.mAdapter;
        if (uninstallWfAdapter != null) {
            uninstallWfAdapter.x(list);
            uninstallWfAdapter.notifyDataSetChanged();
        }
    }

    public final boolean Aa(BaseWatchFaceBean bean) {
        return bean.getCompanionWatchFace() != null && StringsKt.startsWith$default(bean.getCompanionWatchFace().getPackageName(), "com.oplus.wearos.watchface.preset", false, 2, (Object) null);
    }

    public final void Ba(final BaseWatchFaceBean bean) {
        new COUIAlertDialogBuilder(this).setTitle(getString(R$string.watch_face_uninstall_wf)).setMessage(getString(R$string.watch_face_uninstall_tips)).setPositiveButton(getString(R$string.watch_face_uninstall), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.uzn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                UninstallByWearOsActivity.Ca(this.i, bean, dialogInterface, i);
            }
        }).setNegativeButton(getString(R$string.watch_face_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vzn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                UninstallByWearOsActivity.Da(dialogInterface, i);
            }
        }).create().show();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.uninstall.UninstallWfAdapter.a
    public void H0(int position, @NotNull BaseWatchFaceBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        if (((wzn) this.k).t(bean)) {
            iin.e(getString(R$string.watch_face_cannot_uninstall_album));
            return;
        }
        if (((wzn) this.k).u(bean)) {
            iin.e(getString(R$string.watch_face_cannot_uninstall_video));
        } else if (!tkp.a(lo4.managerApi.getCurrentConnectId()).L() || !Aa(bean)) {
            Ba(bean);
        } else {
            hnp.g("EditWatchFace2Presenter", "uninstallWatchFaces is Taycan BuildIn");
            iin.e(jf8.a().getString(R$string.watch_face_non_delete_buildin));
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    public View oa() {
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.watch_face_activity_edit_watch_faces, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(@Nullable Bundle savedInstanceState) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.watch_face_uninstall_wf));
        initToolbar(this.mToolbar, true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.rv_watch_theme);
        ((RecyclerTopLineView) findViewById(R$id.v_top_line)).b(this, recyclerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        UninstallWfAdapter uninstallWfAdapter = new UninstallWfAdapter(this, this);
        this.mAdapter = uninstallWfAdapter;
        recyclerView.setAdapter(uninstallWfAdapter);
    }

    @Override // com.oplus.aiunit.vision.xzn
    public void updateData(@Nullable final List<? extends BaseWatchFaceBean> favorites) {
        hnp.a("UninstallByWearOsActivity", "[updateData] favorites " + favorites);
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.tzn
            @Override // java.lang.Runnable
            public final void run() {
                UninstallByWearOsActivity.Ea(this.i, favorites);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    /* renamed from: za, reason: merged with bridge method [inline-methods] */
    public wzn sa() {
        return new yzn();
    }
}
