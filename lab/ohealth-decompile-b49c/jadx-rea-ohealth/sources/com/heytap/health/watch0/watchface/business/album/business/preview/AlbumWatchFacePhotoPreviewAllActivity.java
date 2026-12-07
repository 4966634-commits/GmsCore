package com.heytap.health.watch0.watchface.business.album.business.preview;

import android.view.View;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFacePhotoPreviewAllActivity extends BaseAlbumPhotoPreviewActivity {
    @Override // com.heytap.health.watch0.watchface.business.album.business.preview.BaseAlbumPhotoPreviewActivity, com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch0.watchface.business.album.business.preview.BaseAlbumPhotoPreviewActivity
    public List<ImageItem> ta() {
        return this.u.d();
    }

    @Override // com.heytap.health.watch0.watchface.business.album.business.preview.BaseAlbumPhotoPreviewActivity
    public void va(boolean z, ImageItem imageItem) {
        if (!z) {
            this.w.remove(imageItem);
            return;
        }
        imageItem.mIsGray = false;
        this.w.add(imageItem);
        int iIndexOf = this.u.h().indexOf(imageItem);
        if (iIndexOf == -1) {
            this.r.x(null);
        } else {
            this.p.scrollToPosition(iIndexOf);
            this.r.x(imageItem);
        }
    }
}
