package com.heytap.health.photo.business.preview;

import android.view.View;
import com.heytap.health.photo.bean.ImageItem;
import java.util.List;

/* loaded from: classes10.dex */
public class AlbumWatchFacePhotoPreviewSelectedActivity extends BaseAlbumPhotoPreviewActivity {
    @Override // com.heytap.health.photo.business.preview.BaseAlbumPhotoPreviewActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.photo.business.preview.BaseAlbumPhotoPreviewActivity
    public List<ImageItem> oa() {
        return this.s.g();
    }

    @Override // com.heytap.health.photo.business.preview.BaseAlbumPhotoPreviewActivity
    public void ra(boolean z, ImageItem imageItem) {
        imageItem.mIsGray = !z;
    }
}
