package com.heytap.health.watch.watchface.business.flexible;

import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.panel.COUIListBottomSheetDialog;
import com.heytap.health.watch.watchface.R$array;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseFlexibleActivity;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.flexible.FlexibleHomeActivity;
import com.heytap.health.watch.watchface.business.flexible.adapter.AlbumPhotoAdapter;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumPhotoBean;
import com.heytap.health.watch.watchface.business.flexible.bean.b;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.memory.AlbumWatchFaceMemory2Activity;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.cx7;
import com.oplus.aiunit.vision.dx7;
import com.oplus.aiunit.vision.hx7;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.oea;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/watch_face/main/FlexibleHomeActivity")
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u0005R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/FlexibleHomeActivity;", "Lcom/heytap/health/watch/watchface/base/BaseFlexibleActivity;", "Lcom/oplus/aiunit/vision/dx7;", "Lcom/oplus/aiunit/vision/cx7;", "<init>", "()V", "Nb", "()Lcom/oplus/aiunit/vision/cx7;", "", "xa", "()Ljava/lang/String;", "Lcom/heytap/health/watch/watchface/business/flexible/bean/b;", "itemBean", "Landroid/view/View;", "jb", "(Lcom/heytap/health/watch/watchface/business/flexible/bean/b;)Landroid/view/View;", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;", "photoBean", "", "I6", "(Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "", "source", "Qb", "(I)V", "Pb", "Landroidx/activity/result/ActivityResultLauncher;", "B", "Landroidx/activity/result/ActivityResultLauncher;", "mEditMemoryLauncher", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class FlexibleHomeActivity extends BaseFlexibleActivity<dx7, cx7<dx7>> implements dx7 {

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> mEditMemoryLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.ww7
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            FlexibleHomeActivity.Ob(this.a, (ActivityResult) obj);
        }
    });

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/watch/watchface/business/flexible/FlexibleHomeActivity$a", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter$b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "", "index", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "item", "b", "(ILcom/heytap/health/watch/watchface/business/album/bean/ImageItem;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements AlbumPhotoAdapter.b {
        public final /* synthetic */ AlbumPhotoBean b;

        public a(AlbumPhotoBean albumPhotoBean) {
            this.b = albumPhotoBean;
        }

        @Override // com.heytap.health.watch.watchface.business.flexible.adapter.AlbumPhotoAdapter.b
        public void a() {
            FlexibleHomeActivity.this.yb(this.b);
        }

        @Override // com.heytap.health.watch.watchface.business.flexible.adapter.AlbumPhotoAdapter.b
        public void b(int index, ImageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ((cx7) FlexibleHomeActivity.this.k).I0(index, item);
        }
    }

    public static final void Jb(FlexibleHomeActivity flexibleHomeActivity, AlbumPhotoBean albumPhotoBean, View view) {
        flexibleHomeActivity.Qb(albumPhotoBean.getSource());
    }

    public static final void Kb(FlexibleHomeActivity flexibleHomeActivity, View view) {
        flexibleHomeActivity.Pb();
    }

    public static final void Lb(FlexibleHomeActivity flexibleHomeActivity, View view) {
        flexibleHomeActivity.Pb();
    }

    public static final void Mb(FlexibleHomeActivity flexibleHomeActivity, AlbumPhotoBean albumPhotoBean, View view) {
        flexibleHomeActivity.zb(albumPhotoBean);
    }

    public static final void Ob(FlexibleHomeActivity flexibleHomeActivity, ActivityResult result) {
        AlbumItem albumItem;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() != -1 || (albumItem = (AlbumItem) oea.g(result.getData(), "bundle_return_album_cover")) == null) {
            return;
        }
        ((cx7) flexibleHomeActivity.k).a1(albumItem);
    }

    public static final void Rb(FlexibleHomeActivity flexibleHomeActivity, DialogInterface dialogInterface, int i) {
        ((cx7) flexibleHomeActivity.k).Z0(i);
        dialogInterface.dismiss();
    }

    @Override // com.oplus.aiunit.vision.dx7
    public void I6(@NotNull AlbumPhotoBean photoBean) {
        Intrinsics.checkNotNullParameter(photoBean, "photoBean");
        View view = ob().get("tag_album_photo");
        if (view != null) {
            View viewFindViewById = view.findViewById(R$id.group_gallery);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            Group group = (Group) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.cl_memory);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.group_memory_empty);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            Group group2 = (Group) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.group_memory_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            Group group3 = (Group) viewFindViewById4;
            TextView textView = (TextView) view.findViewById(R$id.tv_source);
            if (photoBean.getSource() == 0) {
                textView.setText(getString(R$string.watch_face_album_self_album));
            } else {
                textView.setText(getString(R$string.watch_face_album_memory_album));
            }
            if (photoBean.getSource() != 1) {
                if (photoBean.getSource() == 0) {
                    group.setVisibility(0);
                    constraintLayout.setVisibility(8);
                    group2.setVisibility(8);
                    group3.setVisibility(8);
                    AlbumPhotoAdapter albumPhotoAdapterLb = getMPhotoAdapter();
                    if (albumPhotoAdapterLb != null) {
                        albumPhotoAdapterLb.t(photoBean.getPhotos());
                        return;
                    }
                    return;
                }
                return;
            }
            constraintLayout.setVisibility(0);
            group.setVisibility(8);
            if (photoBean.getCoverPath().length() <= 0) {
                group3.setVisibility(8);
                group2.setVisibility(0);
                return;
            }
            group3.setVisibility(0);
            group2.setVisibility(8);
            ((TextView) view.findViewById(R$id.tv_name)).setText(photoBean.getName());
            ((TextView) view.findViewById(R$id.tv_date)).setText(photoBean.getDate());
            com.bumptech.glide.a.w(this).x(photoBean.getCoverPath()).I0((COUIRoundImageView) view.findViewById(R$id.iv_memory));
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    /* renamed from: Nb, reason: merged with bridge method [inline-methods] */
    public cx7<dx7> sa() {
        return new hx7();
    }

    public final void Pb() {
        if (((cx7) this.k).getMIsTransferring()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
            return;
        }
        Intent intent = new Intent(this, (Class<?>) AlbumWatchFaceMemory2Activity.class);
        intent.putExtra("bundle_device_info", ((cx7) this.k).s().toByteArray());
        this.mEditMemoryLauncher.launch(intent);
    }

    public final void Qb(int source) {
        if (((cx7) this.k).getMIsTransferring()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
        } else {
            new COUIListBottomSheetDialog.Builder(this).setTitle(R$string.watch_face_album_from).setSingleChoiceItems(R$array.watch_face_album_select_titles, source, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.bx7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    FlexibleHomeActivity.Rb(this.i, dialogInterface, i);
                }
            }).createDialog().show();
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseFlexibleActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseFlexibleActivity
    @Nullable
    public View jb(@NotNull b itemBean) {
        Intrinsics.checkNotNullParameter(itemBean, "itemBean");
        if (!Intrinsics.areEqual(itemBean.getTag(), "tag_album_photo")) {
            return null;
        }
        View viewInflate = View.inflate(this, R$layout.watch_face_flexible_album_memory, null);
        final AlbumPhotoBean albumPhotoBean = (AlbumPhotoBean) itemBean;
        View viewFindViewById = viewInflate.findViewById(R$id.group_source);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Group group = (Group) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.group_gallery);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        Group group2 = (Group) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.cl_memory);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.group_memory_empty);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        Group group3 = (Group) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.group_memory_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        Group group4 = (Group) viewFindViewById5;
        if (albumPhotoBean.getPhoneSupportMemory() && albumPhotoBean.getDeviceSupportMemory()) {
            group.setVisibility(0);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_source);
            if (albumPhotoBean.getSource() == 0) {
                textView.setText(getString(R$string.watch_face_album_self_album));
            } else {
                textView.setText(getString(R$string.watch_face_album_memory_album));
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.xw7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FlexibleHomeActivity.Jb(this.i, albumPhotoBean, view);
                }
            });
        } else {
            group.setVisibility(8);
        }
        ((TextView) viewInflate.findViewById(R$id.tv_add_memory)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.yw7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FlexibleHomeActivity.Kb(this.i, view);
            }
        });
        ((TextView) viewInflate.findViewById(R$id.tv_edit_memory)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zw7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FlexibleHomeActivity.Lb(this.i, view);
            }
        });
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.rv_gallery);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        AlbumPhotoAdapter albumPhotoAdapter = new AlbumPhotoAdapter(this, new a(albumPhotoBean));
        if (!albumPhotoBean.getPhotos().isEmpty()) {
            albumPhotoAdapter.t(albumPhotoBean.getPhotos());
        }
        Ab(albumPhotoAdapter);
        recyclerView.setAdapter(getMPhotoAdapter());
        ((TextView) viewInflate.findViewById(R$id.tv_edit_photo)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ax7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FlexibleHomeActivity.Mb(this.i, albumPhotoBean, view);
            }
        });
        ((TextView) viewInflate.findViewById(R$id.tv_tip)).setText(getResources().getQuantityString(R$plurals.watch_face_album_num_tip, albumPhotoBean.getMaxCount(), Integer.valueOf(albumPhotoBean.getMaxCount())));
        if (albumPhotoBean.getSource() != 1) {
            if (albumPhotoBean.getSource() == 0) {
                group2.setVisibility(0);
                constraintLayout.setVisibility(8);
                group3.setVisibility(8);
                group4.setVisibility(8);
            }
            return viewInflate;
        }
        constraintLayout.setVisibility(0);
        group2.setVisibility(8);
        if (albumPhotoBean.getCoverPath().length() <= 0) {
            group4.setVisibility(8);
            group3.setVisibility(0);
            return viewInflate;
        }
        group4.setVisibility(0);
        group3.setVisibility(8);
        ((TextView) viewInflate.findViewById(R$id.tv_name)).setText(albumPhotoBean.getName());
        ((TextView) viewInflate.findViewById(R$id.tv_date)).setText(albumPhotoBean.getDate());
        com.bumptech.glide.a.w(this).x(albumPhotoBean.getCoverPath()).I0((COUIRoundImageView) viewInflate.findViewById(R$id.iv_memory));
        return viewInflate;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        List<ImageItem> listE = a3a.g().e();
        Intrinsics.checkNotNullExpressionValue(listE, "getAllImages(...)");
        if (listE.isEmpty()) {
            ((cx7) this.k).G0();
            return;
        }
        cx7 cx7Var = (cx7) this.k;
        List<ImageItem> listJ = a3a.g().j();
        Intrinsics.checkNotNullExpressionValue(listJ, "getSelectedImages(...)");
        List<ImageItem> listE2 = a3a.g().e();
        Intrinsics.checkNotNullExpressionValue(listE2, "getAllImages(...)");
        cx7Var.J0(listJ, listE2);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    @NotNull
    public String xa() {
        String string = getString(R$string.watch_face_flexible_watch_face);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
