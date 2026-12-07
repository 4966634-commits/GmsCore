package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.preview;

import android.view.View;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFacePhotoPreviewSelected2Activity extends BaseAlbumPhotoPreview2Activity {
    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.preview.BaseAlbumPhotoPreview2Activity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.preview.BaseAlbumPhotoPreview2Activity
    public List<ImageItem> wa() {
        return this.v.j();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.preview.BaseAlbumPhotoPreview2Activity
    public void ya(boolean z, ImageItem imageItem) {
        imageItem.mIsGray = !z;
    }
}
